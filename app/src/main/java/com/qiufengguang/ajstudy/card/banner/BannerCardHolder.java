package com.qiufengguang.ajstudy.card.banner;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.BannerBean;
import com.qiufengguang.ajstudy.databinding.CardBannerBinding;

import java.util.List;

/**
 * 轮播 Banner 的 ViewHolder
 * [架构优化]：解耦业务逻辑到 BannerCard 控制器
 *
 * @author qiufengguang
 * @since 2026/1/19 14:03
 */
public class BannerCardHolder extends BaseViewHolder<CardBannerBinding> {

    private BannerCard card;

    public BannerCardHolder(@NonNull CardBannerBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof List<?> list) || data.getLayoutId() != BannerCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new BannerCard(binding);
        }

        @SuppressWarnings("unchecked")
        List<BannerBean> beans = (List<BannerBean>) list;
        card.bind(beans, this::onCommonClickListener);
    }

    @Override
    public void onResume() {
        if (card != null) {
            card.resume();
        }
    }

    @Override
    public void onPause() {
        if (card != null) {
            card.pause();
        }
    }

    @Override
    public void onViewAttachedToWindow() {
        if (card != null) {
            card.resume();
        }
    }

    @Override
    public void onViewDetachedFromWindow() {
        if (card != null) {
            card.pause();
        }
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
