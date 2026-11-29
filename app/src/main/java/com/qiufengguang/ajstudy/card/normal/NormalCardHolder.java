package com.qiufengguang.ajstudy.card.normal;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.NormalCardBean;
import com.qiufengguang.ajstudy.databinding.CardNormalBinding;

/**
 * 普通卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 NormalCard 组件
 *
 * @author qiufengguang
 * @since 2026/1/29 19:40
 */
public class NormalCardHolder extends BaseViewHolder<CardNormalBinding> {

    public NormalCardHolder(@NonNull CardNormalBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof NormalCardBean bean)) {
            return;
        }

        // 委托给 NormalCard 的静态方法进行绑定
        NormalCard.bind(binding, bean, this::onCommonClickListener);
    }

    @Override
    public void cleanup() {
        // 解绑点击事件，防止内存泄漏或意外触发
        binding.getRoot().setOnClickListener(null);
        super.cleanup();
    }
}
