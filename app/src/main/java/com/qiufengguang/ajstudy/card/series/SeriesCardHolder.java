package com.qiufengguang.ajstudy.card.series;

import android.content.Context;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.SeriesCardBean;
import com.qiufengguang.ajstudy.databinding.CardSeriesBinding;
import com.qiufengguang.ajstudy.router.AppNavigator;

import java.util.List;

/**
 * 系列卡片的 ViewHolder
 * [架构优化]：解耦业务逻辑到 SeriesCard 控制器
 *
 * @author qiufengguang
 * @since 2026/1/25 17:20
 */
public class SeriesCardHolder extends BaseViewHolder<CardSeriesBinding> {

    private SeriesCard card;

    public SeriesCardHolder(@NonNull CardSeriesBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof List<?> list) || data.getLayoutId() != SeriesCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new SeriesCard(binding);
        }

        @SuppressWarnings("unchecked")
        List<SeriesCardBean> beans = (List<SeriesCardBean>) list;
        
        // 传递跳转逻辑
        card.bind(beans, data.getName(), data.getDetailId(), (context, bean) -> {
            if (bean == null) {
                // 点击“更多”
                AppNavigator.getInstance().jumpTo(context, data.getDetailId(), data.getName());
            } else {
                // 点击子项
                onCommonClickListener(context, bean);
            }
        });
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
