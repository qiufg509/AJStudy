package com.qiufengguang.ajstudy.card.circlectrl;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.databinding.CardCircleCtrlBinding;
import com.qiufengguang.ajstudy.global.Constant;
import com.qiufengguang.ajstudy.view.CircleCtrl;

import java.util.Map;

/**
 * 圆形控制器卡片 - 业务控制器
 * [架构优化]：控制器模式，处理摇杆/方向键交互
 *
 * @author qiufengguang
 * @since 2026/2/1 21:49
 */
public class CircleCtrlCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 27;

    private final CardCircleCtrlBinding binding;

    public CircleCtrlCard(@NonNull CardCircleCtrlBinding binding) {
        this.binding = binding;
    }

    /**
     * 绑定数据与逻辑
     */
    public void bind(String cardTitle, CircleCtrl.OnDirectionPadListener listener) {
        binding.tvTitle.setText(cardTitle != null ? cardTitle : "");
        binding.circleCtrl.setListener(listener);
        // 确保 UI 刷新
        binding.circleCtrl.invalidate();
    }

    /**
     * 释放资源
     */
    public void release() {
        // 显式释放 View 内部持有的缓存位图
        binding.circleCtrl.release();
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardCircleCtrlBinding binding = CardCircleCtrlBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new CircleCtrlHolder(binding);
        }

        @Override
        public Map<Integer, Integer> getSpanSizeInGridPage() {
            return getSpanSizeMap(Constant.Pln.DEF_4, Constant.Pln.DEF_8, Constant.Pln.DEF_12);
        }
    }
}
