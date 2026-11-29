package com.qiufengguang.ajstudy.card.grid;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.GridCardBean;
import com.qiufengguang.ajstudy.databinding.CardGridBinding;

import java.util.List;

/**
 * 格网卡片的 ViewHolder
 * [架构优化]：解耦业务逻辑到 GridCard 控制器
 *
 * @author qiufengguang
 * @since 2026/1/19 14:03
 */
public class GridCardHolder extends BaseViewHolder<CardGridBinding> {

    private GridCard card;

    public GridCardHolder(@NonNull CardGridBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof List<?> list) || data.getLayoutId() != GridCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new GridCard(binding);
        }

        @SuppressWarnings("unchecked")
        List<GridCardBean> beans = (List<GridCardBean>) list;
        card.bind(beans, data.getName(), this::onCommonClickListener);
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
