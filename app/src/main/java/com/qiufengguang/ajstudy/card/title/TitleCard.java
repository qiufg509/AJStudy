package com.qiufengguang.ajstudy.card.title;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.databinding.CardTitleBinding;

/**
 * 标题卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/2/25 21:04
 */
public class TitleCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 12;

    /**
     * 静态绑定逻辑
     */
    public static void bind(@NonNull CardTitleBinding binding, String title) {
        if (TextUtils.isEmpty(title)) {
            binding.tvTitle.setText("");
            return;
        }
        binding.tvTitle.setText(title);
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardTitleBinding binding = CardTitleBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new TitleCardHolder(binding);
        }
    }
}
