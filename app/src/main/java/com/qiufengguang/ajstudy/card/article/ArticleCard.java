package com.qiufengguang.ajstudy.card.article;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.bumptech.glide.Glide;
import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.model.ArticleCardBean;
import com.qiufengguang.ajstudy.databinding.CardArticleBinding;
import com.qiufengguang.ajstudy.global.Constant;

import java.util.Map;

/**
 * 文章卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/3/11 17:02
 */
public class ArticleCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 23;

    /**
     * 核心绑定逻辑
     */
    public static void bind(@NonNull CardArticleBinding binding, @NonNull ArticleCardBean bean, OnItemClickListener<ArticleCardBean> listener) {
        renderUI(binding, bean);
        renderActions(binding, bean, listener);
    }

    private static void renderUI(CardArticleBinding binding, ArticleCardBean bean) {
        binding.tvTitle.setText(bean.getTitle());
        binding.tvContent.setText(bean.getContent());
        binding.tvSource.setText(bean.getAuthor());

        // 统一 Glide 处理，防止脏数据残留
        Object imageSource = TextUtils.isEmpty(bean.getImageUrl()) ? R.drawable.placeholder_image_16_9 : bean.getImageUrl();
        Glide.with(binding.ivCover.getContext())
            .load(imageSource)
            .placeholder(R.drawable.placeholder_image_16_9)
            .centerCrop()
            .into(binding.ivCover);
    }

    private static void renderActions(CardArticleBinding binding, ArticleCardBean bean, OnItemClickListener<ArticleCardBean> listener) {
        binding.getRoot().setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(v.getContext(), bean);
            }
        });
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardArticleBinding binding = CardArticleBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new ArticleCardHolder(binding);
        }

        @Override
        public Map<Integer, Integer> getSpanSizeInGridPage() {
            return getSpanSizeMap(Constant.Pln.DEF_4, Constant.Pln.DEF_8, Constant.Pln.DEF_12);
        }
    }
}
