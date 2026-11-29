package com.qiufengguang.ajstudy.card.selecttheme;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.SelectThemeCardBean;
import com.qiufengguang.ajstudy.databinding.CardSelectThemeBinding;

/**
 * 选择主题卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 SelectThemeCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/9 23:41
 */
public class SelectThemeCardHolder extends BaseViewHolder<CardSelectThemeBinding> {

    public SelectThemeCardHolder(@NonNull CardSelectThemeBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof SelectThemeCardBean bean)) {
            return;
        }

        SelectThemeCard.bind(binding, bean);
    }

    @Override
    public void cleanup() {
        binding.getRoot().setOnClickListener(null);
        super.cleanup();
    }
}
