package com.qiufengguang.ajstudy.card.graphicm;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.GraphicCardBean;
import com.qiufengguang.ajstudy.databinding.CardGraphicMBinding;

/**
 * 中尺寸图文卡的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 GraphicCardM 组件
 *
 * @author qiufengguang
 * @since 2026/2/25 20:38
 */
public class GraphicCardMHolder extends BaseViewHolder<CardGraphicMBinding> {

    public GraphicCardMHolder(@NonNull CardGraphicMBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof GraphicCardBean bean)) {
            return;
        }

        GraphicCardM.bind(binding, bean, this::onCommonClickListener);
    }

    @Override
    public void cleanup() {
        binding.getRoot().setOnClickListener(null);
        super.cleanup();
    }
}
