package com.qiufengguang.ajstudy.card.state;

import android.os.Bundle;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.base.BaseCardBean;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.State;
import com.qiufengguang.ajstudy.data.model.StateCardBean;
import com.qiufengguang.ajstudy.databinding.CardStateBinding;

/**
 * 页面状态卡片的 ViewHolder
 * [架构优化]：解耦业务逻辑到 StateCard 控制器
 *
 * @author qiufengguang
 * @since 2026/3/13 18:44
 */
public class StateCardHolder extends BaseViewHolder<CardStateBinding> {
    public static final String ARG_KEY = "state";

    private StateCard card;

    public StateCardHolder(@NonNull CardStateBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        // 基础绑定通过重写的带 listener 的方法处理，或者在这里调用带 null listener 的方法
    }

    @Override
    public void bind(LayoutData<?> data, androidx.lifecycle.LifecycleOwner lifecycleOwner, OnItemClickListener<BaseCardBean> listener) {
        if (data == null || !(data.getData() instanceof StateCardBean bean) || data.getLayoutId() != StateCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new StateCard(binding);
        }

        card.bind(bean, listener);
    }

    @Override
    public void update(Bundle bundle) {
        if (bundle == null) return;
        State state = bundle.getParcelable(ARG_KEY);
        if (card != null && state != null) {
            card.update(state);
        }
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
