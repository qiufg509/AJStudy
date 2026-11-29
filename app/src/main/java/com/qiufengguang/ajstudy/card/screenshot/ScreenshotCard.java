package com.qiufengguang.ajstudy.card.screenshot;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.data.model.ScreenshotCardBean;
import com.qiufengguang.ajstudy.databinding.CardScreenshotBinding;

/**
 * 截图卡片 - 业务控制器
 * [架构优化]：控制器模式，管理横向截图列表
 *
 * @author qiufengguang
 * @since 2026/3/1 16:48
 */
public class ScreenshotCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 14;

    private final CardScreenshotBinding binding;
    private ScreenshotAdapter adapter;
    private ScreenshotDecoration decor;

    public ScreenshotCard(@NonNull CardScreenshotBinding binding) {
        this.binding = binding;
        initScreenshotList();
    }

    private void initScreenshotList() {
        RecyclerView recyclerView = binding.recyclerView;
        recyclerView.setLayoutManager(new LinearLayoutManager(
            recyclerView.getContext(),
            LinearLayoutManager.HORIZONTAL,
            false
        ));

        int margin = recyclerView.getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin_l);
        int spacing = recyclerView.getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin_s);
        decor = new ScreenshotDecoration(margin, spacing);
        recyclerView.addItemDecoration(decor);

        recyclerView.setHasFixedSize(true);
        recyclerView.setNestedScrollingEnabled(false);
    }

    /**
     * 绑定数据
     */
    public void bind(@NonNull ScreenshotCardBean bean) {
        if (adapter == null) {
            adapter = new ScreenshotAdapter(bean.getImages());
            binding.recyclerView.setAdapter(adapter);
        } else {
            adapter.updateData(bean.getImages());
        }
    }

    /**
     * 释放资源
     */
    public void release() {
        binding.recyclerView.setAdapter(null);
        adapter = null;
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardScreenshotBinding binding = CardScreenshotBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new ScreenshotHolder(binding);
        }

        @Override
        public boolean isFullSpanInStaggeredPage() {
            return true;
        }

        @Override
        public boolean isFitToMargin() {
            return true;
        }
    }
}
