package com.qiufengguang.ajstudy.card.base;

import android.content.Context;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewbinding.ViewBinding;

import com.qiufengguang.ajstudy.data.base.BaseCardBean;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.router.AppNavigator;

/**
 * 卡片基类ViewHolder
 * [架构优化]：强化视图容器属性，解耦业务逻辑
 *
 * @author qiufengguang
 * @since 2026/1/24 16:23
 */
public abstract class BaseViewHolder<B extends ViewBinding> extends RecyclerView.ViewHolder {

    protected final B binding;

    /**
     * 是否监听 onResume 和 onPause
     */
    public boolean isObserveResumePause = false;

    public BaseViewHolder(@NonNull B binding) {
        super(binding.getRoot());
        this.binding = binding;
    }

    /**
     * 绑定数据到视图
     * 子类应在此调用对应 Card 组件的静态 bind 方法
     *
     * @param data 布局数据
     */
    public abstract void bind(LayoutData<?> data);

    /**
     * 绑定数据（支持生命周期和监听器）
     */
    public void bind(LayoutData<?> data, LifecycleOwner lifecycleOwner, OnItemClickListener<BaseCardBean> listener) {
        // 默认实现调用基础 bind，复杂卡片可重写此方法
        bind(data);
    }

    /**
     * 通用点击跳转处理
     */
    protected void onCommonClickListener(Context context, BaseCardBean bean) {
        if (bean != null) {
            AppNavigator.getInstance().jumpTo(context, bean.getDetailId(), bean.getTitle());
        }
    }

    /**
     * 清理资源，在 ViewHolder 销毁或解绑时调用
     */
    public void cleanup() {
        // 清理通用的点击监听或动画
        binding.getRoot().setOnClickListener(null);
    }

    public void onViewAttachedToWindow() {}

    public void onViewDetachedFromWindow() {}

    public void onResume() {}

    public void onPause() {}

    public void update(Bundle bundle) {}
}
