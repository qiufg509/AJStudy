package com.qiufengguang.ajstudy.card.recommend;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.bumptech.glide.Glide;
import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.model.RecommendCardBean;
import com.qiufengguang.ajstudy.databinding.CardRecommendBinding;
import com.qiufengguang.ajstudy.global.Constant;

import java.util.Map;

/**
 * 推荐卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 */
public class RecommendCard extends Card {
    public static final int LAYOUT_ID = 18;

    public static void bind(@NonNull CardRecommendBinding binding, @NonNull RecommendCardBean bean, OnItemClickListener<RecommendCardBean> listener) {
        renderUI(binding, bean);
        renderActions(binding, bean, listener);
    }

    private static void renderUI(CardRecommendBinding binding, RecommendCardBean bean) {
        binding.tvAppName.setText(bean.getName());
        binding.tvDescription.setText(bean.getMemo());
        binding.tvRating.setText(bean.getScore());
        binding.rbRating.setRating(bean.getStars());

        Object iconSource = TextUtils.isEmpty(bean.getIcon()) ? R.drawable.placeholder_icon_m : bean.getIcon();
        Glide.with(binding.ivAppIcon.getContext())
            .load(iconSource)
            .centerCrop()
            .placeholder(R.drawable.placeholder_icon_m)
            .into(binding.ivAppIcon);
    }

    private static void renderActions(CardRecommendBinding binding, RecommendCardBean bean, OnItemClickListener<RecommendCardBean> listener) {
        View.OnClickListener clickListener = v -> {
            if (listener != null) {
                listener.onItemClick(v.getContext(), bean);
            }
        };
        binding.getRoot().setOnClickListener(clickListener);
        binding.btnInstall.setOnClickListener(clickListener);
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardRecommendBinding binding = CardRecommendBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new RecommendCardHolder(binding);
        }

        @Override
        public Map<Integer, Integer> getSpanSizeInGridPage() {
            return getSpanSizeMap(Constant.Pln.DEF_4, Constant.Pln.DEF_8, Constant.Pln.DEF_12);
        }
    }
}
