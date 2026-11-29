package com.qiufengguang.ajstudy.card.graphics;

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
import com.qiufengguang.ajstudy.data.model.GraphicCardBean;
import com.qiufengguang.ajstudy.databinding.CardGraphicSBinding;
import com.qiufengguang.ajstudy.global.Constant;

import java.util.Map;

/**
 * 小尺寸图文卡 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/2/26 0:12
 */
public class GraphicCardS extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 13;

    /**
     * 核心绑定逻辑
     */
    public static void bind(@NonNull CardGraphicSBinding binding, @NonNull GraphicCardBean bean, OnItemClickListener<GraphicCardBean> listener) {
        renderUI(binding, bean);
        renderActions(binding, bean, listener);
    }

    private static void renderUI(CardGraphicSBinding binding, GraphicCardBean bean) {
        binding.tvTitle.setText(bean.getTitle());
        binding.tvSubtitle.setText(bean.getSubtitle());

        // 统一 Glide 处理，解决复用残留问题
        Object imageSource = TextUtils.isEmpty(bean.getImageUrl()) ? R.drawable.placeholder_image_1_1 : bean.getImageUrl();
        Glide.with(binding.ivImage.getContext())
            .load(imageSource)
            .placeholder(R.drawable.placeholder_image_1_1)
            .into(binding.ivImage);
    }

    private static void renderActions(CardGraphicSBinding binding, GraphicCardBean bean, OnItemClickListener<GraphicCardBean> listener) {
        binding.getRoot().setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(v.getContext(), bean);
            }
        });
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardGraphicSBinding binding = CardGraphicSBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new GraphicCardSHolder(binding);
        }

        @Override
        public Map<Integer, Integer> getSpanSizeInGridPage() {
            return getSpanSizeMap(
                Constant.Pln.GRAPHIC_M_4,
                Constant.Pln.GRAPHIC_M_8,
                Constant.Pln.GRAPHIC_M_12
            );
        }
    }
}
