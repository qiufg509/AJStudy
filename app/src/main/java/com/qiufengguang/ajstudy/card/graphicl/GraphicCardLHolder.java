package com.qiufengguang.ajstudy.card.graphicl;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.GraphicCardBean;
import com.qiufengguang.ajstudy.databinding.CardGraphicLBinding;

/**
 * 大尺寸图文卡的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 GraphicCardL 组件
 *
 * @author qiufengguang
 * @since 2026/2/6 23:24
 */
public class GraphicCardLHolder extends BaseViewHolder<CardGraphicLBinding> {

    public GraphicCardLHolder(@NonNull CardGraphicLBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof GraphicCardBean bean)) {
            return;
        }

        GraphicCardL.bind(binding, bean, this::onCommonClickListener);
    }

    @Override
    public void cleanup() {
        binding.getRoot().setOnClickListener(null);
        super.cleanup();
    }
}
