package com.qiufengguang.ajstudy.card.graphics;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.GraphicCardBean;
import com.qiufengguang.ajstudy.databinding.CardGraphicSBinding;

/**
 * 小尺寸图文卡的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 GraphicCardS 组件
 *
 * @author qiufengguang
 * @since 2026/2/26 0:12
 */
public class GraphicCardSHolder extends BaseViewHolder<CardGraphicSBinding> {

    public GraphicCardSHolder(@NonNull CardGraphicSBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof GraphicCardBean bean)) {
            return;
        }

        GraphicCardS.bind(binding, bean, this::onCommonClickListener);
    }

    @Override
    public void cleanup() {
        binding.getRoot().setOnClickListener(null);
        super.cleanup();
    }
}
