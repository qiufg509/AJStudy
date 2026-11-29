package com.qiufengguang.ajstudy.card.about;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.data.model.AboutCardBean;
import com.qiufengguang.ajstudy.databinding.CardAboutBinding;

/**
 * 详情页关于卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/3/1 16:12
 */
public class AboutCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 16;

    /**
     * 静态绑定逻辑
     */
    public static void bind(@NonNull CardAboutBinding binding, @NonNull AboutCardBean bean, String cardTitle) {
        binding.tvTitle.setText(cardTitle != null ? cardTitle : "");
        binding.tvTariff.setText(bean.getTariffDesc());
        binding.tvVersion.setText(bean.getVersion());
        binding.tvContent.setText(bean.getAppIntro());
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardAboutBinding binding = CardAboutBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new AboutCardHolder(binding);
        }
    }
}
