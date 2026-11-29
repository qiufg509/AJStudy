package com.qiufengguang.ajstudy.card.serverip;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.databinding.CardServerIpBinding;
import com.qiufengguang.ajstudy.global.Constant;
import com.qiufengguang.ajstudy.utils.SpUtils;

import java.util.regex.Pattern;

/**
 * 服务器 IP 配置卡片 - 业务组件
 * [架构优化]：转为无状态组件，提升绑定性能
 *
 * @author qiufengguang
 * @since 2026/3/9 16:27
 */
public class ServerIpCard extends Card {
    /**
     * 卡片唯一id
     */
    public static final int LAYOUT_ID = 21;

    private static final String IPV4_REGEX =
        "^(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\."
            + "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\."
            + "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)\\."
            + "(25[0-5]|2[0-4][0-9]|[01]?[0-9][0-9]?)$";
    private static final Pattern IPV4_PATTERN = Pattern.compile(IPV4_REGEX);

    /**
     * 静态绑定逻辑
     */
    public static void bind(@NonNull CardServerIpBinding binding) {
        String ip = SpUtils.getInstance().getString(Constant.Sp.KEY_SERVER_IP, "");
        binding.etServerIp.setText(ip);
        binding.btnSaveConfig.setOnClickListener(v -> {
            String serverIp = binding.etServerIp.getText().toString().trim();
            if (serverIp.isEmpty() || !IPV4_PATTERN.matcher(serverIp).matches()) {
                Toast.makeText(v.getContext().getApplicationContext(), "请输入有效的ip", Toast.LENGTH_SHORT).show();
                return;
            }
            SpUtils.getInstance().putString(Constant.Sp.KEY_SERVER_IP, serverIp);
            Toast.makeText(v.getContext().getApplicationContext(), "已保存，重启应用后生效。", Toast.LENGTH_SHORT).show();
        });
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardServerIpBinding binding = CardServerIpBinding.inflate(
                LayoutInflater.from(parent.getContext()), parent, false);
            return new ServerIpCardHolder(binding);
        }
    }
}
