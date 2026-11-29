package com.qiufengguang.ajstudy.card.text;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.data.model.TextCardBean;
import com.qiufengguang.ajstudy.databinding.CardTextBinding;

/**
 * 纯文字卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/3/1 16:35
 */
public class TextCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 17;

    /**
     * 静态绑定逻辑
     */
    public static void bind(@NonNull CardTextBinding binding, @NonNull TextCardBean bean, String cardTitle) {
        binding.tvTitle.setText(cardTitle != null ? cardTitle : "");
        binding.tvContent.setText(bean.getText());
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardTextBinding binding = CardTextBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new TextCardHolder(binding);
        }
    }
}
