package com.qiufengguang.ajstudy.card.recommend;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.RecommendCardBean;
import com.qiufengguang.ajstudy.databinding.CardRecommendBinding;

/**
 * 推荐卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 RecommendCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/1 17:09
 */
public class RecommendCardHolder extends BaseViewHolder<CardRecommendBinding> {

    public RecommendCardHolder(@NonNull CardRecommendBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof RecommendCardBean bean)) {
            return;
        }

        RecommendCard.bind(binding, bean, this::onCommonClickListener);
    }

    @Override
    public void cleanup() {
        binding.btnInstall.setOnClickListener(null);
        binding.getRoot().setOnClickListener(null);
        super.cleanup();
    }
}
