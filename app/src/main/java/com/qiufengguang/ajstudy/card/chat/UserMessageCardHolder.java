package com.qiufengguang.ajstudy.card.chat;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.ChatMessage;
import com.qiufengguang.ajstudy.databinding.CardUserMessageBinding;

/**
 * AI对话页-用户消息卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 UserMessageCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/30 17:42
 */
public class UserMessageCardHolder extends BaseViewHolder<CardUserMessageBinding> {

    public UserMessageCardHolder(@NonNull CardUserMessageBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof ChatMessage bean)) {
            return;
        }

        UserMessageCard.bind(binding, bean);
    }
}
