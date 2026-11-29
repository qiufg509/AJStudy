package com.qiufengguang.ajstudy.card.state;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.airbnb.lottie.LottieDrawable;
import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.base.BaseCardBean;
import com.qiufengguang.ajstudy.data.model.State;
import com.qiufengguang.ajstudy.data.model.StateCardBean;
import com.qiufengguang.ajstudy.databinding.CardStateBinding;

/**
 * 页面状态卡片 - 业务控制器
 * [架构优化]：控制器模式，统一管理 Lottie 动画与状态切换
 *
 * @author qiufengguang
 * @since 2026/3/13 18:43
 */
public class StateCard extends Card {
    public static final int LAYOUT_ID = -1;

    private final CardStateBinding binding;
    private StateCardBean bean;
    private OnItemClickListener<BaseCardBean> listener;

    public StateCard(@NonNull CardStateBinding binding) {
        this.binding = binding;
    }

    public void bind(StateCardBean bean, OnItemClickListener<BaseCardBean> listener) {
        this.bean = bean;
        this.listener = listener;
        render();
    }

    public void update(State state) {
        if (this.bean == null) {
            this.bean = new StateCardBean(state);
        } else {
            if (this.bean.getState() == state) return;
            this.bean.setState(state);
        }
        render();
    }

    private void render() {
        if (bean == null) return;

        // 1. 处理 Lottie 动画
        binding.animationView.cancelAnimation();
        binding.animationView.setAnimation(getAnimationRes(bean.getState()));
        binding.animationView.setRepeatCount(LottieDrawable.INFINITE);
        binding.animationView.playAnimation();

        // 2. 处理文字
        String message = getDefaultMessage(bean.getState());
        if (TextUtils.isEmpty(message)) {
            binding.tvMessage.setVisibility(View.GONE);
        } else {
            binding.tvMessage.setText(message);
            binding.tvMessage.setVisibility(View.VISIBLE);
        }

        // 3. 处理交互
        if (bean.getState() == State.NO_NETWORK || bean.getState() == State.ERROR) {
            binding.getRoot().setOnClickListener(v -> {
                if (listener != null) listener.onItemClick(v.getContext(), bean);
            });
        } else {
            binding.getRoot().setOnClickListener(null);
        }
    }

    private int getAnimationRes(State type) {
        return switch (type) {
            case LOADING -> R.raw.wave_loading;
            case NO_NETWORK -> R.raw.no_internet_connection;
            case ERROR -> R.raw.girl_relaxing_while_error_404;
            default -> R.raw.empty_box;
        };
    }

    private String getDefaultMessage(State type) {
        return switch (type) {
            case NO_NETWORK -> "网络未连接，请轻触重试";
            case EMPTY -> "暂无数据";
            case ERROR -> "出错了，请轻触重试";
            default -> "";
        };
    }

    public void release() {
        binding.animationView.cancelAnimation();
        binding.getRoot().setOnClickListener(null);
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardStateBinding binding = CardStateBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new StateCardHolder(binding);
        }

        @Override
        public boolean isFullSpanInStaggeredPage() {
            return true;
        }

        @Override
        public boolean isMinHeightEnable() {
            return true;
        }
    }
}
