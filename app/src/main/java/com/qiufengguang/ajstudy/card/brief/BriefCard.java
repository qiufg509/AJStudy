package com.qiufengguang.ajstudy.card.brief;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.data.model.BriefCardBean;
import com.qiufengguang.ajstudy.databinding.CardBriefBinding;

/**
 * 详情页一句话卡片 - 业务逻辑组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/3/1 15:54
 */
public class BriefCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 15;

    /**
     * 静态绑定逻辑
     */
    public static void bind(@NonNull CardBriefBinding binding, @NonNull BriefCardBean bean) {
        TextView view = binding.tvContent;
        view.setCompoundDrawablesWithIntrinsicBounds(
            R.drawable.ic_quotation_start,
            0,
            R.drawable.ic_quotation_end,
            0
        );
        view.setCompoundDrawablePadding(
            view.getResources().getDimensionPixelSize(R.dimen.activity_horizontal_margin_xs));
        view.setText(bean.getBody());
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardBriefBinding binding = CardBriefBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new BriefCardHolder(binding);
        }
    }
}
