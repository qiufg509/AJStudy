package com.qiufengguang.ajstudy.card.topicheader;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.TopicHeaderCardBean;
import com.qiufengguang.ajstudy.databinding.CardTopicHeaderBinding;

/**
 * 专题头卡的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 TopicHeaderCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/7 17:57
 */
public class TopicHeaderCardHolder extends BaseViewHolder<CardTopicHeaderBinding> {

    public TopicHeaderCardHolder(@NonNull CardTopicHeaderBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof TopicHeaderCardBean bean)) {
            return;
        }

        TopicHeaderCard.bind(binding, bean);
    }
}
