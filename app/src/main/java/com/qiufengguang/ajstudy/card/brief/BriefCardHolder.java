package com.qiufengguang.ajstudy.card.brief;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.BriefCardBean;
import com.qiufengguang.ajstudy.databinding.CardBriefBinding;

/**
 * 详情页一句话卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 BriefCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/1 15:54
 */
public class BriefCardHolder extends BaseViewHolder<CardBriefBinding> {

    public BriefCardHolder(@NonNull CardBriefBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof BriefCardBean bean)) {
            return;
        }

        BriefCard.bind(binding, bean);
    }
}
