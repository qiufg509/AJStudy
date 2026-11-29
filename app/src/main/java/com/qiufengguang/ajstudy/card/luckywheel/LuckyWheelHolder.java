package com.qiufengguang.ajstudy.card.luckywheel;

import android.widget.Toast;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.model.LuckyWheelCardBean;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.databinding.CardLuckyWheelBinding;

import java.util.List;

/**
 * 幸运转盘卡片的 ViewHolder
 * [架构优化]：解耦业务逻辑到 LuckyWheelCard 控制器
 *
 * @author qiufengguang
 * @since 2026/2/1 21:49
 */
public class LuckyWheelHolder extends BaseViewHolder<CardLuckyWheelBinding> {

    private LuckyWheelCard card;

    public LuckyWheelHolder(@NonNull CardLuckyWheelBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof List<?> list) || data.getLayoutId() != LuckyWheelCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new LuckyWheelCard(binding);
        }

        @SuppressWarnings("unchecked")
        List<LuckyWheelCardBean> beans = (List<LuckyWheelCardBean>) list;
        card.bind(beans, data.getName(), (context, bean) ->
                Toast.makeText(context.getApplicationContext(), bean.getContent(), Toast.LENGTH_SHORT).show());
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
