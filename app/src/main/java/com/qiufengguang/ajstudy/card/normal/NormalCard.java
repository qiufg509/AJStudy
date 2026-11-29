package com.qiufengguang.ajstudy.card.normal;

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
import com.qiufengguang.ajstudy.data.model.NormalCardBean;
import com.qiufengguang.ajstudy.databinding.CardNormalBinding;
import com.qiufengguang.ajstudy.global.Constant;

import java.util.Map;

/**
 * 普通卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，负责 UI 绑定与业务逻辑加工
 *
 * @author qiufengguang
 * @since 2026/1/29 19:18
 */
public class NormalCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 6;

    /**
     * 核心绑定逻辑：无状态，直接处理数据到视图的映射
     */
    public static void bind(@NonNull CardNormalBinding binding, @NonNull NormalCardBean bean, OnItemClickListener<NormalCardBean> listener) {
        // 1. 图片加载
        if (!TextUtils.isEmpty(bean.getIcon())) {
            Glide.with(binding.ivIcon.getContext())
                .load(bean.getIcon())
                .centerCrop()
                .placeholder(R.drawable.placeholder_icon_l)
                .into(binding.ivIcon);
        } else {
            binding.ivIcon.setImageResource(R.drawable.placeholder_icon_l);
        }

        // 2. 文本加工逻辑
        String title = bean.getTitle();
        String titleContent = title != null ? title.replaceAll("\\.(md|txt|json|xml)$", "") : "";
        binding.tvTitle.setText(titleContent);
        binding.tvSubtitle.setText(bean.getSubtitle());
        binding.tvBrief.setText(bean.getBrief());

        // 3. 事件绑定
        binding.getRoot().setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(v.getContext(), bean);
            }
        });
    }

    /**
     * 静态 Creator，负责实例化 ViewHolder
     */
    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardNormalBinding normalBinding = CardNormalBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new NormalCardHolder(normalBinding);
        }

        @Override
        public Map<Integer, Integer> getSpanSizeInGridPage() {
            return getSpanSizeMap(Constant.Pln.DEF_4, Constant.Pln.DEF_8, Constant.Pln.DEF_12);
        }
    }
}
