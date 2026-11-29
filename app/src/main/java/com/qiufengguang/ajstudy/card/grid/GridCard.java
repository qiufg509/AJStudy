package com.qiufengguang.ajstudy.card.grid;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.GridDecoration;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.model.GridCardBean;
import com.qiufengguang.ajstudy.databinding.CardGridBinding;
import com.qiufengguang.ajstudy.global.Constant;

import java.util.List;
import java.util.Objects;

/**
 * 格网卡片 - 业务控制器
 * [架构优化]：控制器模式，统一管理 RecyclerView 状态
 * [UI 修复]：强制 MatchParent 宽度，确保首屏加载即对齐边距
 *
 * @author qiufengguang
 */
public class GridCard extends Card {
    public static final int LAYOUT_ID = 2;

    private final CardGridBinding binding;
    private GridCardAdapter adapter;
    private GridDecoration decor;
    private final int spanCount;

    public GridCard(@NonNull CardGridBinding binding) {
        this.binding = binding;
        
        // 计算栅格数 (4栅格5个，8栅格8个，12栅格10个)
        int column = binding.getRoot().getResources().getInteger(R.integer.ajstudy_column_count);
        this.spanCount = (column == Constant.Grid.COLUMN_DEFAULT) ? Constant.Pln.GRID_4 :
            (column == Constant.Grid.COLUMN_8) ? Constant.Pln.GRID_8 : Constant.Pln.GRID_12;
            
        initGrid();
    }

    private void initGrid() {
        RecyclerView recyclerView = binding.recyclerGrid;
        
        // 1. 强制容器占据全宽
        ViewGroup.LayoutParams lp = recyclerView.getLayoutParams();
        lp.width = ViewGroup.LayoutParams.MATCH_PARENT;
        recyclerView.setLayoutParams(lp);

        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), spanCount));
        recyclerView.setHasFixedSize(true);
        
        // 2. 间距配置：左右为0（由页面装饰器处理），内部平分 gap
        int hGap = recyclerView.getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin_s);
        
        if (decor != null) {
            recyclerView.removeItemDecoration(decor);
        }

        decor = new GridDecoration.Builder()
                .setSpanCount(spanCount)
                .horizontalSpacing(hGap)
                .startSpacing(0) 
                .endSpacing(0)
                .build();
        recyclerView.addItemDecoration(decor);
    }

    public void bind(List<GridCardBean> beans, String cardTitle, OnItemClickListener<GridCardBean> listener) {
        // 处理标题
        TextView titleView = binding.tvTitle;
        if (TextUtils.isEmpty(cardTitle)) {
            titleView.setVisibility(View.GONE);
        } else {
            titleView.setVisibility(View.VISIBLE);
            if (!Objects.equals(titleView.getText(), cardTitle)) {
                titleView.setText(cardTitle);
            }
        }

        // 处理列表
        if (adapter == null) {
            adapter = new GridCardAdapter(beans);
            binding.recyclerGrid.setAdapter(adapter);
        } else {
            adapter.setData(beans);
        }
        adapter.setOnItemClickListener(listener);
        
        // 核心修复：确保 RecyclerView 在初次绑定数据时完成宽度测量
        binding.recyclerGrid.requestLayout();
    }

    public void release() {
        binding.recyclerGrid.setAdapter(null);
        if (adapter != null) {
            adapter.setOnItemClickListener(null);
            adapter = null;
        }
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardGridBinding b = CardGridBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            return new GridCardHolder(b);
        }

        @Override
        public boolean isFullSpanInStaggeredPage() {
            return true;
        }
    }
}
