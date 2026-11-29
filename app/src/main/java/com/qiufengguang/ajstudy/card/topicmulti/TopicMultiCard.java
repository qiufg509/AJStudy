package com.qiufengguang.ajstudy.card.topicmulti;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;

import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.bumptech.glide.Glide;
import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.base.BaseCardBean;
import com.qiufengguang.ajstudy.data.model.TopicMultiCardBean;
import com.qiufengguang.ajstudy.databinding.CardTopicMultiBinding;
import com.qiufengguang.ajstudy.global.Constant;
import com.qiufengguang.ajstudy.utils.TimeFormatter;

import java.util.List;
import java.util.Map;

/**
 * 多主题聚合卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/2/7 0:43
 */
public class TopicMultiCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 10;

    /**
     * 核心绑定逻辑
     */
    public static void bind(@NonNull CardTopicMultiBinding binding, @NonNull TopicMultiCardBean bean, OnItemClickListener<BaseCardBean> listener) {
        renderUI(binding, bean);
        renderActions(binding, bean, listener);
    }

    private static void renderUI(CardTopicMultiBinding binding, TopicMultiCardBean bean) {
        // 1. 发布者信息
        loadImage(binding.ivPublisherLogo, R.drawable.ic_avatar, bean.getAvatar());
        binding.tvPublisherName.setText(bean.getAuthor());
        binding.tvPublishTime.setText(TimeFormatter.formatTimeAgo(bean.getPublishTime()));

        // 2. 文章列表展示
        List<TopicMultiCardBean.Article> articles = bean.getArticles();
        if (articles == null || articles.isEmpty()) {
            binding.layoutThumb0.setVisibility(View.GONE);
            binding.layoutThumb1.setVisibility(View.GONE);
            binding.layoutThumb2.setVisibility(View.GONE);
            return;
        }

        // 第一个大图
        binding.layoutThumb0.setVisibility(View.VISIBLE);
        TopicMultiCardBean.Article article0 = articles.get(0);
        loadImage(binding.ivItemThumb0, R.drawable.placeholder_image_16_9, article0.getImageUrl());
        binding.tvItemTitle0.setText(article0.getTitle());

        // 第二个小图
        if (articles.size() > 1) {
            binding.layoutThumb1.setVisibility(View.VISIBLE);
            TopicMultiCardBean.Article article1 = articles.get(1);
            loadImage(binding.ivItemThumb1, R.drawable.placeholder_image_1_1, article1.getImageUrl());
            binding.tvItemTitle1.setText(article1.getTitle());
        } else {
            binding.layoutThumb1.setVisibility(View.GONE);
        }

        // 第三个小图
        if (articles.size() > 2) {
            binding.layoutThumb2.setVisibility(View.VISIBLE);
            TopicMultiCardBean.Article article2 = articles.get(2);
            loadImage(binding.ivItemThumb2, R.drawable.placeholder_image_1_1, article2.getImageUrl());
            binding.tvItemTitle2.setText(article2.getTitle());
        } else {
            binding.layoutThumb2.setVisibility(View.GONE);
        }
    }

    private static void renderActions(CardTopicMultiBinding binding, TopicMultiCardBean bean, OnItemClickListener<BaseCardBean> listener) {
        List<TopicMultiCardBean.Article> articles = bean.getArticles();

        binding.layoutUser.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(v.getContext(), bean);
        });

        if (articles != null && !articles.isEmpty()) {
            binding.layoutThumb0.setOnClickListener(v -> {
                if (listener != null) listener.onItemClick(v.getContext(), articles.get(0));
            });
            if (articles.size() > 1) {
                binding.layoutThumb1.setOnClickListener(v -> {
                    if (listener != null) listener.onItemClick(v.getContext(), articles.get(1));
                });
            }
            if (articles.size() > 2) {
                binding.layoutThumb2.setOnClickListener(v -> {
                    if (listener != null) listener.onItemClick(v.getContext(), articles.get(2));
                });
            }
        }
    }

    private static void loadImage(ImageView view, @DrawableRes int placeholderId, String imageUrl) {
        Object imageSource = TextUtils.isEmpty(imageUrl) ? placeholderId : imageUrl;
        Glide.with(view.getContext())
            .load(imageSource)
            .placeholder(placeholderId)
            .centerCrop()
            .into(view);
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardTopicMultiBinding binding = CardTopicMultiBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new TopicMultiCardCardHolder(binding);
        }

        @Override
        public Map<Integer, Integer> getSpanSizeInGridPage() {
            return getSpanSizeMap(Constant.Pln.DEF_4, Constant.Pln.DEF_8, Constant.Pln.DEF_12);
        }
    }
}
