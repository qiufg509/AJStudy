package com.qiufengguang.ajstudy.card.serverip;

import androidx.annotation.NonNull;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.data.base.LayoutData;
import com.qiufengguang.ajstudy.databinding.CardServerIpBinding;

/**
 * 服务器 IP 配置卡片的 ViewHolder
 * [架构优化]：仅作为视图持有者，逻辑委托给 ServerIpCard 组件
 *
 * @author qiufengguang
 * @since 2026/3/9 16:26
 */
public class ServerIpCardHolder extends BaseViewHolder<CardServerIpBinding> {

    public ServerIpCardHolder(@NonNull CardServerIpBinding binding) {
        super(binding);
    }

    @Override
    public void bind(LayoutData<?> data) {
        if (data == null || data.getLayoutId() != ServerIpCard.LAYOUT_ID) {
            return;
        }

        ServerIpCard.bind(binding);
    }

    @Override
    public void cleanup() {
        binding.btnSaveConfig.setOnClickListener(null);
        super.cleanup();
    }
}
