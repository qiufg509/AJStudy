package com.qiufengguang.ajstudy.card.selecttheme;

import android.content.res.ColorStateList;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.widget.ImageViewCompat;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.data.model.SelectThemeCardBean;
import com.qiufengguang.ajstudy.databinding.CardSelectThemeBinding;
import com.qiufengguang.ajstudy.router.AppNavigator;
import com.qiufengguang.ajstudy.router.Router;
import com.qiufengguang.ajstudy.utils.ThemeUtils;

/**
 * 选择主题卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/3/9 23:41
 */
public class SelectThemeCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 22;

    /**
     * 核心绑定逻辑
     */
    public static void bind(@NonNull CardSelectThemeBinding binding, @NonNull SelectThemeCardBean bean) {
        renderUI(binding, bean);
        renderActions(binding, bean);
    }

    private static void renderUI(CardSelectThemeBinding binding, SelectThemeCardBean bean) {
        binding.tvTitle.setText(bean.getTitle());
        binding.tvColor.setBackgroundResource(bean.getColor());
        
        ColorStateList tintList = ColorStateList.valueOf(ContextCompat.getColor(
                binding.getRoot().getContext(), bean.getColor()));
        ImageViewCompat.setImageTintList(binding.tvIndicator, tintList);
        binding.tvIndicator.setVisibility(bean.isSelected() ? View.VISIBLE : View.GONE);
    }

    private static void renderActions(CardSelectThemeBinding binding, SelectThemeCardBean bean) {
        binding.getRoot().setOnClickListener(v -> {
            bean.setSelected(true);
            binding.tvIndicator.setVisibility(View.VISIBLE);
            ThemeUtils.setSelectedThemeIndex(bean.getThemeIndex());
            AppNavigator.getInstance().restart(v.getContext(), Router.EXTRA_RESTART);
            if (v.getContext() instanceof AppCompatActivity activity) {
                activity.finish();
            }
        });
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardSelectThemeBinding binding = CardSelectThemeBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new SelectThemeCardHolder(binding);
        }
    }
}
