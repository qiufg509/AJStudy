package com.qiufengguang.ajstudy.card.graphiclgrid;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.GraphicCardBean;
import com.qiufengguang.ajstudy.databinding.CardGraphicLGridBinding;

import java.util.List;

/**
 * 大图文格网卡的 ViewHolder
 * [架构优化]：解耦业务逻辑到 GraphicLGridCard 控制器
 *
 * @author qiufengguang
 * @since 2026/1/24 23:31
 */
public class GraphicLGridCardHolder extends BaseViewHolder<CardGraphicLGridBinding> {

    private GraphicLGridCard card;

    public GraphicLGridCardHolder(@NonNull CardGraphicLGridBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof List<?> list) || data.getLayoutId() != GraphicLGridCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new GraphicLGridCard(binding);
        }

        @SuppressWarnings("unchecked")
        List<GraphicCardBean> beans = (List<GraphicCardBean>) list;
        card.bind(beans, data.getName());
    }

    @Override
    public void cleanup() {
        if (card != null) {
            card.release();
            card = null;
        }
        super.cleanup();
    }
}
