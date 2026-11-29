package com.qiufengguang.ajstudy.card.topicheader;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.resource.drawable.DrawableTransitionOptions;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.data.model.TopicHeaderCardBean;
import com.qiufengguang.ajstudy.databinding.CardTopicHeaderBinding;
import com.qiufengguang.ajstudy.global.GlobalApp;
import com.qiufengguang.ajstudy.utils.DisplayMetricsHelper;

/**
 * 专题头卡 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/3/7 17:56
 */
public class TopicHeaderCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 20;

    /**
     * 核心绑定逻辑
     */
    public static void bind(@NonNull CardTopicHeaderBinding binding, @NonNull TopicHeaderCardBean bean) {
        binding.tvTitle.setText(bean.getTitle());
        binding.tvSubtitle.setText(bean.getSubtitle());
        
        String description = bean.getBrief();
        if (TextUtils.isEmpty(description)) {
            binding.tvBrief.setVisibility(View.GONE);
        } else {
            binding.tvBrief.setText(description);
            binding.tvBrief.setVisibility(View.VISIBLE);
        }

        // 统一 Glide 处理，解决复用残留问题
        if (!TextUtils.isEmpty(bean.getIconUrl())) {
            int iconSize = DisplayMetricsHelper.dp2px(binding.getRoot().getContext(), 136);
            Glide.with(binding.ivImage.getContext())
                .load(bean.getIconUrl())
                .override(iconSize, iconSize)
                .transition(DrawableTransitionOptions.withCrossFade(300))
                .into(binding.ivImage);
        } else {
            // 显式清理，防止脏数据
            Glide.with(binding.ivImage.getContext()).clear(binding.ivImage);
            binding.ivImage.setImageDrawable(null);
        }
        
        binding.ivImage.setBackgroundColor(bean.getBackground());
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardTopicHeaderBinding binding = CardTopicHeaderBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new TopicHeaderCardHolder(binding);
        }

        @Override
        public boolean isFullSpanInStaggeredPage() {
            return true;
        }

        @Override
        public boolean isFitToMargin() {
            return true;
        }
    }
}
