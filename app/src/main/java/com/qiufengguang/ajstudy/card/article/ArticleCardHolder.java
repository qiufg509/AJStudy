package com.qiufengguang.ajstudy.card.article;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.ArticleCardBean;
import com.qiufengguang.ajstudy.databinding.CardArticleBinding;

/**
 * 文章卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 ArticleCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/11 16:57
 */
public class ArticleCardHolder extends BaseViewHolder<CardArticleBinding> {

    public ArticleCardHolder(@NonNull CardArticleBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof ArticleCardBean bean)) {
            return;
        }

        // 委托给 ArticleCard 的静态方法进行绑定
        ArticleCard.bind(binding, bean, this::onCommonClickListener);
    }

    @Override
    public void cleanup() {
        binding.getRoot().setOnClickListener(null);
        super.cleanup();
    }
}
