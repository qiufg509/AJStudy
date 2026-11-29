package com.qiufengguang.ajstudy.card.setting;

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
import com.qiufengguang.ajstudy.data.model.SettingCardBean;
import com.qiufengguang.ajstudy.databinding.CardSettingBinding;
import com.qiufengguang.ajstudy.global.Constant;

import java.util.List;

/**
 * 设置卡片 - 业务控制器
 * [架构优化]：控制器模式，统一管理设置列表的网格布局与状态
 *
 * @author qiufengguang
 * @since 2026/1/31 12:50
 */
public class SettingCard extends Card {
    public static final int LAYOUT_ID = 9;

    private final CardSettingBinding binding;
    private SettingCardAdapter adapter;
    private GridDecoration decor;
    private final int spanCount;

    public SettingCard(@NonNull CardSettingBinding binding) {
        this.binding = binding;
        
        int column = binding.getRoot().getResources().getInteger(R.integer.ajstudy_column_count);
        this.spanCount = (column == Constant.Grid.COLUMN_8) ? Constant.Pln.DEF_8 : Constant.Pln.DEF_4;
        
        initSettingList();
    }

    private void initSettingList() {
        RecyclerView recyclerView = binding.recyclerLgc;
        recyclerView.setLayoutManager(new GridLayoutManager(recyclerView.getContext(), spanCount));
        recyclerView.setHasFixedSize(true);

        int horizontalSpacing = recyclerView.getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin_s);
        decor = new GridDecoration.Builder()
                .setSpanCount(spanCount)
                .horizontalSpacing(horizontalSpacing)
                .build();
        recyclerView.addItemDecoration(decor);
    }

    public void bind(List<SettingCardBean> beans, String cardTitle, OnItemClickListener<SettingCardBean> listener) {
        // 标题处理
        TextView titleView = binding.tvTitle;
        if (TextUtils.isEmpty(cardTitle)) {
            titleView.setVisibility(View.GONE);
        } else {
            titleView.setVisibility(View.VISIBLE);
            titleView.setText(cardTitle);
        }

        // 适配器处理
        if (adapter == null) {
            adapter = new SettingCardAdapter(beans);
            adapter.setSpanCount(spanCount);
            binding.recyclerLgc.setAdapter(adapter);
        } else {
            adapter.setData(beans);
        }
        adapter.setOnItemClickListener(listener);
    }

    public void release() {
        binding.recyclerLgc.setAdapter(null);
        if (adapter != null) {
            adapter.setOnItemClickListener(null);
            adapter = null;
        }
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardSettingBinding b = CardSettingBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            return new SettingCardHolder(b);
        }
    }
}
