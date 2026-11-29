package com.qiufengguang.ajstudy.card.title;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.databinding.CardTitleBinding;

/**
 * 标题卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 TitleCard 组件
 *
 * @author qiufengguang
 * @since 2026/2/25 21:04
 */
public class TitleCardHolder extends BaseViewHolder<CardTitleBinding> {

    public TitleCardHolder(@NonNull CardTitleBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || data.getLayoutId() != TitleCard.LAYOUT_ID) {
            return;
        }

        TitleCard.bind(binding, data.getName());
    }
}
