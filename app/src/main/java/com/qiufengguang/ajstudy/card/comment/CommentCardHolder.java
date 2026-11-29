package com.qiufengguang.ajstudy.card.comment;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.CommentCardBean;
import com.qiufengguang.ajstudy.databinding.CardCommentBinding;

/**
 * 评论卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 CommentCard 控制器
 *
 * @author qiufengguang
 * @since 2026/3/1 17:31
 */
public class CommentCardHolder extends BaseViewHolder<CardCommentBinding> {

    private CommentCard card;

    public CommentCardHolder(@NonNull CardCommentBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof CommentCardBean bean)) {
            return;
        }

        if (card == null) {
            card = new CommentCard(binding);
        }

        card.bind(bean, this::onCommonClickListener);
    }

    @Override
    public void cleanup() {
        if (card != null) {
            card.release();
            card = null;
        }
        super.cleanup();
    }
}
