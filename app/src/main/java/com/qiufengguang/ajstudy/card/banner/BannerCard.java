package com.qiufengguang.ajstudy.card.banner;

import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.model.BannerBean;
import com.qiufengguang.ajstudy.databinding.CardBannerBinding;
import com.qiufengguang.ajstudy.global.Constant;
import com.qiufengguang.ajstudy.global.GlobalApp;
import com.qiufengguang.ajstudy.utils.DisplayMetricsHelper;
import com.qiufengguang.ajstudy.view.RoundedFrameLayout;

import java.util.List;

/**
 * 轮播 Banner 控制器
 * [架构优化]：解耦业务逻辑与生命周期管理，提升复用性能
 *
 * @author qiufengguang
 */
public class BannerCard extends Card {
    public static final int LAYOUT_ID = 1;
    private static final long AUTO_SCROLL_DELAY = 4000L;
    private static final int GAP = DisplayMetricsHelper.dp2px(GlobalApp.getContext(), 8);

    private final CardBannerBinding binding;
    private BannerAdapter adapter;
    private final Handler handler = new Handler(Looper.getMainLooper());
    private final Runnable autoScrollTask = this::autoScroll;

    private boolean isAutoScrolling = false;
    private boolean isUserScrolling = false;
    private int currentPosition = Integer.MAX_VALUE / 2;
    private final int column;
    private BannerDecoration decor;

    public BannerCard(@NonNull CardBannerBinding binding) {
        this.binding = binding;
        this.column = binding.getRoot().getContext().getResources().getInteger(R.integer.ajstudy_column_count);
        initBanner();
    }

    private void initBanner() {
        RecyclerView recyclerView = binding.recyclerBanner;
        int horizontalMargin = recyclerView.getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin_l);
        int screenWidth = DisplayMetricsHelper.getScreenWidth(recyclerView.getContext());
        
        int perLineNumber = switch (column) {
            case Constant.Grid.COLUMN_8 -> Constant.Pln.DEF_8;
            case Constant.Grid.COLUMN_12 -> Constant.Pln.DEF_12;
            default -> Constant.Pln.DEF_4;
        };

        float bannerWidth = screenWidth - horizontalMargin * 2;
        int itemWidth = (int) (bannerWidth - GAP * (perLineNumber - 1)) / perLineNumber;
        int itemHeight = (int) (itemWidth * (9.0f / 16.0f));
        int cornerRadius = recyclerView.getResources().getDimensionPixelSize(R.dimen.radius_l);

        setupRecyclerView(recyclerView, itemWidth, itemHeight, cornerRadius);
        setRootMargin(recyclerView, horizontalMargin);
    }

    private void setupRecyclerView(RecyclerView recyclerView, int itemWidth, int itemHeight, int cornerRadius) {
        if (recyclerView.getOnFlingListener() != null) {
            recyclerView.setOnFlingListener(null);
        }

        setBannerRootRadius(recyclerView.getParent(), cornerRadius);
        
        if (decor == null) {
            decor = new BannerDecoration(this.column == Constant.Grid.COLUMN_DEFAULT ? 0 : GAP);
        }
        recyclerView.removeItemDecoration(decor);
        recyclerView.addItemDecoration(decor);

        LinearLayoutManager layoutManager = new LinearLayoutManager(recyclerView.getContext(), LinearLayoutManager.HORIZONTAL, false);
        recyclerView.setLayoutManager(layoutManager);

        int snapDistancePx = (column == Constant.Grid.COLUMN_DEFAULT ? itemWidth : (itemWidth + GAP)) / 2;
        new BannerItemSnapHelper(snapDistancePx).attachToRecyclerView(recyclerView);

        adapter = new BannerAdapter(itemWidth, itemHeight, column == Constant.Grid.COLUMN_DEFAULT ? 0 : cornerRadius);
        recyclerView.setAdapter(adapter);
        
        recyclerView.setRecycledViewPool(new RecyclerView.RecycledViewPool());
        recyclerView.setItemViewCacheSize(5);
        recyclerView.setHasFixedSize(true);
        layoutManager.setItemPrefetchEnabled(true);
        
        setupScrollListener(recyclerView);
    }

    private void setRootMargin(RecyclerView recyclerView, int horizontalMargin) {
        ViewParent parent = recyclerView.getParent();
        if (parent instanceof View view && view.getLayoutParams() instanceof ViewGroup.MarginLayoutParams params) {
            int margin = column == Constant.Grid.COLUMN_DEFAULT ? horizontalMargin : (horizontalMargin - GAP / 2);
            params.leftMargin = margin;
            params.rightMargin = margin;
            view.setLayoutParams(params);
        }
    }

    private void setupScrollListener(RecyclerView recyclerView) {
        recyclerView.addOnItemTouchListener(new RecyclerView.SimpleOnItemTouchListener() {
            @Override
            public boolean onInterceptTouchEvent(@NonNull RecyclerView rv, @NonNull MotionEvent e) {
                if (e.getAction() == MotionEvent.ACTION_DOWN) pause();
                else if (e.getAction() == MotionEvent.ACTION_UP || e.getAction() == MotionEvent.ACTION_CANCEL) resume();
                return false;
            }
        });

        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                isUserScrolling = newState != RecyclerView.SCROLL_STATE_IDLE;
                if (!isUserScrolling) resume(); else pause();
            }
        });
    }

    public void bind(List<BannerBean> beans, OnItemClickListener<BannerBean> listener) {
        if (beans == null || beans.isEmpty()) return;
        adapter.setBannerBeans(beans);
        adapter.setOnBannerClickListener(listener);
        
        // 重置位置到中间
        currentPosition = (Integer.MAX_VALUE / 2) - ((Integer.MAX_VALUE / 2) % beans.size());
        binding.recyclerBanner.scrollToPosition(currentPosition);
        
        resume();
    }

    public void resume() {
        if (!isAutoScrolling) {
            isAutoScrolling = true;
            handler.postDelayed(autoScrollTask, AUTO_SCROLL_DELAY);
        }
    }

    public void pause() {
        isAutoScrolling = false;
        handler.removeCallbacks(autoScrollTask);
    }

    public void release() {
        pause();
        binding.recyclerBanner.setAdapter(null);
        if (adapter != null) adapter.setOnBannerClickListener(null);
    }

    private void autoScroll() {
        if (!isAutoScrolling || isUserScrolling) return;
        int count = adapter.getRealItemCount();
        if (count > 0) {
            currentPosition++;
            binding.recyclerBanner.smoothScrollToPosition(currentPosition);
            handler.postDelayed(autoScrollTask, AUTO_SCROLL_DELAY);
        }
    }

    private void setBannerRootRadius(ViewParent parent, int radius) {
        if (radius >= 0 && parent instanceof RoundedFrameLayout) {
            ((RoundedFrameLayout) parent).setCornerRadius(radius);
        }
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardBannerBinding b = CardBannerBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            return new BannerCardHolder(b);
        }

        @Override
        public boolean isFitToMargin() {
            return true;
        }
    }
}
