package com.qiufengguang.ajstudy.card.series;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.lifecycle.LifecycleOwner;

import com.bumptech.glide.Glide;
import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.model.SeriesCardBean;
import com.qiufengguang.ajstudy.databinding.CardSeriesBinding;

import java.util.List;
import java.util.Objects;

/**
 * 系列卡片 - 业务控制器
 * [架构优化]：控制器模式，处理“换一换”状态与局部逻辑
 *
 * @author qiufengguang
 */
public class SeriesCard extends Card {
    public static final int LAYOUT_ID = 5;

    private final CardSeriesBinding binding;
    private List<SeriesCardBean> beans;
    private OnItemClickListener<SeriesCardBean> listener;
    private String moreUri;
    private String cardTitle;
    private int showIndex = -1;

    public SeriesCard(@NonNull CardSeriesBinding binding) {
        this.binding = binding;
        initListeners();
    }

    private void initListeners() {
        binding.tvMore.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(v.getContext(), null);
            }
        });
        binding.tvChange.setOnClickListener(v -> renderNextBatch());
    }

    public void bind(List<SeriesCardBean> beans, String cardTitle, String moreUri, OnItemClickListener<SeriesCardBean> listener) {
        this.beans = beans;
        this.cardTitle = cardTitle;
        this.moreUri = moreUri;
        this.listener = listener;

        binding.tvTitle.setText(cardTitle);
        renderNextBatch();
    }

    private void renderNextBatch() {
        if (beans == null || beans.isEmpty()) return;

        fillItem(binding.ivCover1, binding.tvTitle1, binding.tvTag1, binding.tvCount1, binding.tvDuration1);
        fillItem(binding.ivCover2, binding.tvTitle2, binding.tvTag2, binding.tvCount2, binding.tvDuration2);
        fillItem(binding.ivCover3, binding.tvTitle3, binding.tvTag3, binding.tvCount3, binding.tvDuration3);
        fillItem(binding.ivCover4, binding.tvTitle4, binding.tvTag4, binding.tvCount4, binding.tvDuration4);
        fillItem(binding.ivCover5, binding.tvTitle5, binding.tvTag5, binding.tvCount5, binding.tvDuration5);
    }

    private void fillItem(ImageView ivCover, TextView tvTitle, TextView tvTag, TextView tvCount, TextView tvDuration) {
        SeriesCardBean bean = getNextData();

        // 1. 文字渲染
        tvTitle.setText(bean.getTitle());
        updateTextVisibility(tvTag, bean.getTag());
        updateTextVisibility(tvCount, bean.getViewCount());
        updateTextVisibility(tvDuration, bean.getTotalDuration());

        // 2. 图片渲染 (防止脏数据)
        Object imageSource = TextUtils.isEmpty(bean.getImageUrl()) ? R.drawable.placeholder_image_20_8 : bean.getImageUrl();
        Glide.with(ivCover.getContext())
                .load(imageSource)
                .centerCrop()
                .placeholder(R.drawable.placeholder_image_20_8)
                .into(ivCover);

        // 3. 点击事件
        View.OnClickListener itemClick = v -> {
            if (listener != null) listener.onItemClick(v.getContext(), bean);
        };
        ivCover.setOnClickListener(itemClick);
        tvTitle.setOnClickListener(itemClick);
    }

    private SeriesCardBean getNextData() {
        showIndex++;
        if (showIndex >= beans.size()) showIndex = 0;
        return beans.get(showIndex);
    }

    private void updateTextVisibility(TextView tv, String text) {
        if (TextUtils.isEmpty(text)) {
            tv.setVisibility(View.GONE);
        } else {
            tv.setVisibility(View.VISIBLE);
            tv.setText(text);
        }
    }

    public void release() {
        binding.tvMore.setOnClickListener(null);
        binding.tvChange.setOnClickListener(null);
        // 清理子项点击
        View.OnClickListener nullClick = null;
        binding.ivCover1.setOnClickListener(nullClick);
        binding.tvTitle1.setOnClickListener(nullClick);
        binding.ivCover2.setOnClickListener(nullClick);
        binding.tvTitle2.setOnClickListener(nullClick);
        binding.ivCover3.setOnClickListener(nullClick);
        binding.tvTitle3.setOnClickListener(nullClick);
        binding.ivCover4.setOnClickListener(nullClick);
        binding.tvTitle4.setOnClickListener(nullClick);
        binding.ivCover5.setOnClickListener(nullClick);
        binding.tvTitle5.setOnClickListener(nullClick);
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardSeriesBinding b = CardSeriesBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            return new SeriesCardHolder(b);
        }
    }
}
