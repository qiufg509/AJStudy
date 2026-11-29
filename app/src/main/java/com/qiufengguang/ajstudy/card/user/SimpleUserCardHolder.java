package com.qiufengguang.ajstudy.card.user;

import android.content.Context;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.activity.login.LoginActivity;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.User;
import com.qiufengguang.ajstudy.databinding.CardSimpleUserBinding;
import com.qiufengguang.ajstudy.global.GlobalApp;
import com.qiufengguang.ajstudy.router.AppNavigator;

/**
 * 简单用户卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 SimpleUserCard 组件
 *
 * @author qiufengguang
 * @since 2026/1/31 1:24
 */
public class SimpleUserCardHolder extends BaseViewHolder<CardSimpleUserBinding> {

    public SimpleUserCardHolder(@NonNull CardSimpleUserBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof User user)) {
            return;
        }

        SimpleUserCard.bind(binding, user, this::onItemClick);
    }

    private void onItemClick(Context context, User user) {
        if (user == null || user.isInvalid()) {
            AppNavigator.getInstance().startActivity(context, LoginActivity.class);
        } else {
            Toast.makeText(GlobalApp.getContext(), "用户详情页待完善", Toast.LENGTH_SHORT).show();
        }
    }

    @Override
    public void cleanup() {
        binding.getRoot().setOnClickListener(null);
        super.cleanup();
    }
}
