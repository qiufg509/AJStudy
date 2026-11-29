package com.qiufengguang.ajstudy.card.empty;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.databinding.CardEmptyBinding;

/**
 * 空卡（高度自适应）的 ViewHolder
 * [架构优化]：仅作为视图持有者，无状态逻辑
 *
 * @author qiufengguang
 * @since 2026/2/24 18:53
 */
public class EmptyCardHolder extends BaseViewHolder<CardEmptyBinding> {

    public EmptyCardHolder(@NonNull CardEmptyBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        // 空卡无需绑定逻辑
    }
}
