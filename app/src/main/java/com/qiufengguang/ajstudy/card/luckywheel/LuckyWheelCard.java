package com.qiufengguang.ajstudy.card.luckywheel;

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.data.model.LuckyWheelCardBean;
import com.qiufengguang.ajstudy.databinding.CardLuckyWheelBinding;
import com.qiufengguang.ajstudy.global.Constant;
import com.qiufengguang.ajstudy.view.LuckyWheel;

import java.util.List;
import java.util.Map;

/**
 * 幸运转盘卡片 - 业务控制器
 * [架构优化]：解耦 ViewBinding 的直接持有，强化生命周期管理
 *
 * @author qiufengguang
 * @since 2026/2/1 21:49
 */
public class LuckyWheelCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 3;

    private final CardLuckyWheelBinding binding;

    public LuckyWheelCard(@NonNull CardLuckyWheelBinding binding) {
        this.binding = binding;
    }

    /**
     * 绑定数据与逻辑
     */
    public void bind(List<LuckyWheelCardBean> beans, String cardTitle, LuckyWheel.AnimationEndListener listener) {
        if (beans == null || beans.isEmpty()) {
            return;
        }
        
        // 渲染 UI
        binding.tvTitle.setText(cardTitle != null ? cardTitle : "");
        binding.luckyWheel.setBeans(beans);
        binding.luckyWheel.setAnimationEndListener(listener);
    }

    /**
     * 释放资源
     * 在 ViewHolder 销毁或解绑时由 Holder 调用
     */
    public void release() {
        // 显式停止动画和清理 Glide 任务
        binding.luckyWheel.release();
    }

    /**
     * Creator 负责实例化生命周期内唯一的 ViewHolder
     */
    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardLuckyWheelBinding binding = CardLuckyWheelBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new LuckyWheelHolder(binding);
        }

        @Override
        public Map<Integer, Integer> getSpanSizeInGridPage() {
            return getSpanSizeMap(Constant.Pln.DEF_4, Constant.Pln.DEF_8, Constant.Pln.DEF_12);
        }
    }
}
