package com.qiufengguang.ajstudy.card.comment;

import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.LifecycleOwner;

import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.DiskCacheStrategy;
import com.qiufengguang.ajstudy.R;
import com.qiufengguang.ajstudy.card.base.BaseViewHolder;
import com.qiufengguang.ajstudy.card.base.Card;
import com.qiufengguang.ajstudy.card.base.CardCreator;
import com.qiufengguang.ajstudy.card.base.OnItemClickListener;
import com.qiufengguang.ajstudy.data.model.CommentCardBean;
import com.qiufengguang.ajstudy.databinding.CardCommentBinding;

/**
 * 评论卡片 - 业务控制器
 * [架构优化]：控制器模式，处理评论点赞/点踩交互逻辑
 *
 * @author qiufengguang
 * @since 2026/3/1 17:31
 */
public class CommentCard extends Card {
    public static final int LAYOUT_ID = 19;

    private final CardCommentBinding binding;
    private final Drawable likeDrawable;
    private final Drawable likeFillDrawable;
    private final Drawable dislikeDrawable;
    private final Drawable dislikeFillDrawable;

    public CommentCard(@NonNull CardCommentBinding binding) {
        this.binding = binding;
        this.likeDrawable = ContextCompat.getDrawable(binding.getRoot().getContext(), R.drawable.ic_likes);
        this.likeFillDrawable = ContextCompat.getDrawable(binding.getRoot().getContext(), R.drawable.ic_likes_fill);
        this.dislikeDrawable = ContextCompat.getDrawable(binding.getRoot().getContext(), R.drawable.ic_dislikes);
        this.dislikeFillDrawable = ContextCompat.getDrawable(binding.getRoot().getContext(), R.drawable.ic_dislikes_fill);
    }

    public void bind(@NonNull CommentCardBean bean, OnItemClickListener<CommentCardBean> listener) {
        renderUI(bean);
        renderActions(bean, listener);
    }

    private void renderUI(CommentCardBean bean) {
        binding.tvUserName.setText(bean.getNickName());
        binding.tvDate.setText(bean.getCommentTime());
        binding.rbRating.setRating(bean.getStars());
        binding.tvContent.setText(bean.getCommentInfo());
        
        updateLikeStatus(bean);

        Glide.with(binding.ivAvatar.getContext())
            .load(bean.getAvatar())
            .diskCacheStrategy(DiskCacheStrategy.DATA)
            .placeholder(R.drawable.ic_avatar)
            .circleCrop()
            .into(binding.ivAvatar);
    }

    private void renderActions(CommentCardBean bean, OnItemClickListener<CommentCardBean> listener) {
        binding.tvLikes.setOnClickListener(v -> {
            handleLikeClick(bean);
            if (listener != null) listener.onItemClick(v.getContext(), bean);
        });

        binding.tvDislikes.setOnClickListener(v -> {
            handleDislikeClick(bean);
            if (listener != null) listener.onItemClick(v.getContext(), bean);
        });
    }

    private void handleLikeClick(CommentCardBean bean) {
        int likeType = bean.getLikeType();
        int likes = bean.getLikes();
        int dislikes = bean.getDislikes();

        if (likeType == CommentCardBean.TYPE_LIKE) {
            likes--;
            bean.setLikeType(CommentCardBean.TYPE_DEFAULT);
        } else {
            if (likeType == CommentCardBean.TYPE_DISLIKE) dislikes--;
            likes++;
            bean.setLikeType(CommentCardBean.TYPE_LIKE);
        }
        
        bean.setLikes(Math.max(0, likes));
        bean.setDislikes(Math.max(0, dislikes));
        updateLikeStatus(bean);
    }

    private void handleDislikeClick(CommentCardBean bean) {
        int likeType = bean.getLikeType();
        int likes = bean.getLikes();
        int dislikes = bean.getDislikes();

        if (likeType == CommentCardBean.TYPE_DISLIKE) {
            dislikes--;
            bean.setLikeType(CommentCardBean.TYPE_DEFAULT);
        } else {
            if (likeType == CommentCardBean.TYPE_LIKE) likes--;
            dislikes++;
            bean.setLikeType(CommentCardBean.TYPE_DISLIKE);
        }

        bean.setLikes(Math.max(0, likes));
        bean.setDislikes(Math.max(0, dislikes));
        updateLikeStatus(bean);
    }

    private void updateLikeStatus(CommentCardBean bean) {
        binding.tvLikes.setText(String.valueOf(bean.getLikes()));
        binding.tvDislikes.setText(String.valueOf(bean.getDislikes()));

        int likeType = bean.getLikeType();
        Drawable likeIcon = (likeType == CommentCardBean.TYPE_LIKE) ? likeFillDrawable : likeDrawable;
        binding.tvLikes.setCompoundDrawablesRelativeWithIntrinsicBounds(likeIcon, null, null, null);
        
        Drawable dislikeIcon = (likeType == CommentCardBean.TYPE_DISLIKE) ? dislikeFillDrawable : dislikeDrawable;
        binding.tvDislikes.setCompoundDrawablesRelativeWithIntrinsicBounds(dislikeIcon, null, null, null);
    }

    public void release() {
        binding.tvLikes.setOnClickListener(null);
        binding.tvDislikes.setOnClickListener(null);
    }

    public static class Creator implements CardCreator {
        @Override
        public BaseViewHolder<?> create(@NonNull ViewGroup parent, LifecycleOwner lifecycleOwner) {
            CardCommentBinding b = CardCommentBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
            return new CommentCardHolder(b);
        }
    }
}
