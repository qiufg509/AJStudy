package com.qiufengguang.ajstudy.card.screenshot;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.data.model.ScreenshotCardBean;
import com.qiufengguang.ajstudy.databinding.CardScreenshotBinding;

/**
 * 截图卡片的 ViewHolder
 * [架构优化]：解耦业务逻辑到 ScreenshotCard 控制器
 *
 * @author qiufengguang
 * @since 2026/3/1 16:48
 */
public class ScreenshotHolder extends BaseViewHolder<CardScreenshotBinding> {

    private ScreenshotCard card;

    public ScreenshotHolder(@NonNull CardScreenshotBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || !(data.getData() instanceof ScreenshotCardBean bean) || data.getLayoutId() != ScreenshotCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new ScreenshotCard(binding);
        }

        card.bind(bean);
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
