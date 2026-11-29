package com.qiufengguang.ajstudy.card.chat;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.ChatMessage;
import com.qiufengguang.ajstudy.databinding.CardAiMessageBinding;

/**
 * AI对话页-AI助手消息卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 AiMessageCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/30 17:42
 */
public class AiMessageCardHolder extends BaseViewHolder<CardAiMessageBinding> {

    public AiMessageCardHolder(@NonNull CardAiMessageBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof ChatMessage bean)) {
            return;
        }

        AiMessageCard.bind(binding, bean);
    }
}
