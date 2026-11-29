package com.qiufengguang.ajstudy.card.user;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.model.User;
import com.qiufengguang.ajstudy.databinding.CardSimpleUserBinding;

/**
 * 简单用户卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/1/31 1:24
 */
public class SimpleUserCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 8;

    /**
     * 核心绑定逻辑
     */
    public static void bind(@NonNull CardSimpleUserBinding binding, @NonNull User user, OnItemClickListener<User> listener) {
        renderUI(binding, user);
        renderActions(binding, user, listener);
    }

    private static void renderUI(CardSimpleUserBinding binding, User user) {
        if (user.isInvalid()) {
            binding.tvUserName.setText("未登录");
            binding.tvUserAccount.setText("");
            binding.tvUserAccount.setVisibility(View.GONE);
        } else {
            binding.tvUserName.setText("假的用户名");
            binding.tvUserAccount.setText(user.anonymizePhone());
            binding.tvUserAccount.setVisibility(View.VISIBLE);
        }
        // 此处可添加头像加载逻辑，如 Glide 加载 user.getAvatar()
    }

    private static void renderActions(CardSimpleUserBinding binding, User user, OnItemClickListener<User> listener) {
        binding.getRoot().setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(v.getContext(), user);
            }
        });
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardSimpleUserBinding binding = CardSimpleUserBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new SimpleUserCardHolder(binding);
        }
    }
}
