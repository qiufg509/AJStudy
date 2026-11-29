package com.qiufengguang.ajstudy.card.welcome;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.airbnb.lottie.LottieDrawable;
import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.base.BaseCardBean;
import com.qiufengguang.ajstudy.data.model.ChatMessage;
import com.qiufengguang.ajstudy.databinding.CardAiWelcomeBinding;

/**
 * Ai欢迎卡片 - 业务控制器
 * [架构优化]：控制器模式，处理 Lottie 动画与预设消息点击
 *
 * @author qiufengguang
 * @since 2026/3/29 1:34
 */
public class AiWelcomeCard extends Card {
    public static final int LAYOUT_ID = 24;

    private final CardAiWelcomeBinding binding;
    private OnItemClickListener<BaseCardBean> listener;

    public AiWelcomeCard(@NonNull CardAiWelcomeBinding binding) {
        this.binding = binding;
        initWelcome();
    }

    private void initWelcome() {
        binding.animationView.setAnimation(R.raw.triz_animation);
        binding.animationView.setRepeatCount(LottieDrawable.INFINITE);
        
        View.OnClickListener onClickListener = v -> {
            if (listener != null && v instanceof TextView textView) {
                ChatMessage message = new ChatMessage(0, ChatMessage.ROLE_USER, textView.getText().toString());
                listener.onItemClick(v.getContext(), message);
            }
        };
        binding.tvMessage1.setOnClickListener(onClickListener);
        binding.tvMessage2.setOnClickListener(onClickListener);
        binding.tvMessage3.setOnClickListener(onClickListener);
    }

    public void bind(OnItemClickListener<BaseCardBean> listener) {
        this.listener = listener;
        resume();
    }

    public void resume() {
        if (!binding.animationView.isAnimating()) {
            binding.animationView.playAnimation();
        }
    }

    public void pause() {
        if (binding.animationView.isAnimating()) {
            binding.animationView.cancelAnimation();
        }
    }

    public void release() {
        pause();
        binding.tvMessage1.setOnClickListener(null);
        binding.tvMessage2.setOnClickListener(null);
        binding.tvMessage3.setOnClickListener(null);
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardAiWelcomeBinding binding = CardAiWelcomeBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new AiWelcomeCardHolder(binding);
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
