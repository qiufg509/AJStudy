package com.qiufengguang.ajstudy.card.setting;

import android.content.Context;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.SettingCardBean;
import com.qiufengguang.ajstudy.databinding.CardSettingBinding;
import com.qiufengguang.ajstudy.global.Constant;
import com.qiufengguang.ajstudy.utils.SpUtils;

import java.util.List;

/**
 * 设置卡片的 ViewHolder
 * [架构优化]：解耦业务逻辑到 SettingCard 控制器
 *
 * @author qiufengguang
 * @since 2026/1/31 12:56
 */
public class SettingCardHolder extends BaseViewHolder<CardSettingBinding> {

    private SettingCard card;

    public SettingCardHolder(@NonNull CardSettingBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof List<?> list) || data.getLayoutId() != SettingCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new SettingCard(binding);
        }

        @SuppressWarnings("unchecked")
        List<SettingCardBean> beans = (List<SettingCardBean>) list;
        card.bind(beans, data.getName(), new OnItemClickListener<>() {
            @Override
            public void onItemClick(Context context, SettingCardBean data) {
                onCommonClickListener(context, data);
            }

            @Override
            public void onCheckChange(Context context, SettingCardBean data, boolean isChecked) {
                if (data.getId() == 4) { // 假设 4 是音效设置的 ID
                    SpUtils.getInstance().putBoolean(Constant.Sp.KEY_TICK_SOUND, isChecked);
                }
            }
        });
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
