package com.qiufengguang.ajstudy.card.empty;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.databinding.CardEmptyBinding;

/**
 * 空卡 - 业务组件
 * [架构优化]：移除冗余实例，仅保留 Creator
 *
 * @author qiufengguang
 * @since 2026/2/24 18:12
 */
public class EmptyCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 0;

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardEmptyBinding binding = CardEmptyBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new EmptyCardHolder(binding);
        }

        @Override
        public boolean isFullSpanInStaggeredPage() {
            return true;
        }
    }
}
