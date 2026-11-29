package com.qiufengguang.ajstudy.card.topicmulti;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.TopicMultiCardBean;
import com.qiufengguang.ajstudy.databinding.CardTopicMultiBinding;

/**
 * 多主题聚合卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 TopicMultiCard 组件
 *
 * @author qiufengguang
 * @since 2026/2/7 0:42
 */
public class TopicMultiCardCardHolder extends BaseViewHolder<CardTopicMultiBinding> {

    public TopicMultiCardCardHolder(@NonNull CardTopicMultiBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof TopicMultiCardBean bean)) {
            return;
        }

        TopicMultiCard.bind(binding, bean, this::onCommonClickListener);
    }

    @Override
    public void cleanup() {
        binding.layoutUser.setOnClickListener(null);
        binding.layoutThumb0.setOnClickListener(null);
        binding.layoutThumb1.setOnClickListener(null);
        binding.layoutThumb2.setOnClickListener(null);
        super.cleanup();
    }
}
