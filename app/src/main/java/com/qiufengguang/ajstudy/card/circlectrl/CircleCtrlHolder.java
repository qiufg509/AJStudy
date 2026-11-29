package com.qiufengguang.ajstudy.card.circlectrl;

import android.content.Context;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.databinding.CardCircleCtrlBinding;

/**
 * 圆形控制器卡片的 ViewHolder
 * [架构优化]：解耦业务逻辑到 CircleCtrlCard 控制器
 *
 * @author qiufengguang
 * @since 2026/2/1 21:49
 */
public class CircleCtrlHolder extends BaseViewHolder<CardCircleCtrlBinding> {

    private CircleCtrlCard card;

    public CircleCtrlHolder(@NonNull CardCircleCtrlBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || data.getLayoutId() != CircleCtrlCard.LAYOUT_ID) {
            return;
        }

        if (card == null) {
            card = new CircleCtrlCard(binding);
        }

        card.bind(data.getName(), this::handleResult);
    }

    private void handleResult(Context context, float angleDegrees) {
        String direction;
        if (angleDegrees >= 45 && angleDegrees < 135) {
            direction = "下";
        } else if (angleDegrees >= 135 && angleDegrees < 225) {
            direction = "左";
        } else if (angleDegrees >= 225 && angleDegrees < 315) {
            direction = "上";
        } else {
            direction = "右";
        }
        Toast.makeText(context.getApplicationContext(), direction, Toast.LENGTH_SHORT).show();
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
