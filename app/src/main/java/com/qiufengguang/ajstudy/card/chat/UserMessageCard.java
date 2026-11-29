package com.qiufengguang.ajstudy.card.chat;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.data.model.ChatMessage;
import com.qiufengguang.ajstudy.databinding.CardUserMessageBinding;

/**
 * AI对话页-用户消息卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/3/30 17:41
 */
public class UserMessageCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 25;

    /**
     * 静态绑定逻辑
     */
    public static void bind(@NonNull CardUserMessageBinding binding, @NonNull ChatMessage bean) {
        binding.tvContent.setText(bean.getContent());
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardUserMessageBinding binding = CardUserMessageBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new UserMessageCardHolder(binding);
        }
    }
}
