package com.qiufengguang.ajstudy.card.welcome;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.base.BaseCardBean;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.databinding.CardAiWelcomeBinding;

/**
 * Ai欢迎卡片的 ViewHolder
 * [架构优化]：解耦业务逻辑到 AiWelcomeCard 控制器
 *
 * @author qiufengguang
 * @since 2026/3/29 1:34
 */
public class AiWelcomeCardHolder extends BaseViewHolder<CardAiWelcomeBinding> {

    private AiWelcomeCard card;

    public AiWelcomeCardHolder(@NonNull CardAiWelcomeBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        // 基础绑定通过带 listener 的方法处理
    }

    @Override
    public void bind(LayoutData<?> data, androidx.lifecycle.LifecycleOwner lifecycleOwner, OnItemClickListener<BaseCardBean> listener) {
        if (data == null || data.getLayoutId() != AiWelcomeCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new AiWelcomeCard(binding);
        }

        card.bind(listener);
    }

    @Override
    public void onResume() {
        if (card != null) {
            card.resume();
        }
    }

    @Override
    public void onPause() {
        if (card != null) {
            card.pause();
        }
    }

    @Override
    public void onViewAttachedToWindow() {
        if (card != null) {
            card.resume();
        }
    }

    @Override
    public void onViewDetachedFromWindow() {
        if (card != null) {
            card.pause();
        }
    }

    @Override
    public void cleanup() {
        if (card != null) {
            card.release();
            card = null;
        }
        super.cleanup();
    }
}
