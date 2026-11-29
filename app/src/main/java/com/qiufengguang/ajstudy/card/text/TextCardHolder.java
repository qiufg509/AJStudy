package com.qiufengguang.ajstudy.card.text;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.TextCardBean;
import com.qiufengguang.ajstudy.databinding.CardTextBinding;

/**
 * 纯文字卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 TextCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/1 16:36
 */
public class TextCardHolder extends BaseViewHolder<CardTextBinding> {

    public TextCardHolder(@NonNull CardTextBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof TextCardBean bean)) {
            return;
        }

        TextCard.bind(binding, bean, data.getName());
    }
}
