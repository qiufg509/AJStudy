package com.qiufengguang.ajstudy.card.about;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.AboutCardBean;
import com.qiufengguang.ajstudy.databinding.CardAboutBinding;

/**
 * 详情页关于卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 AboutCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/1 16:12
 */
public class AboutCardHolder extends BaseViewHolder<CardAboutBinding> {

    public AboutCardHolder(@NonNull CardAboutBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof AboutCardBean bean)) {
            return;
        }

        AboutCard.bind(binding, bean, data.getName());
    }
}
