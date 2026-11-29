package com.qiufengguang.ajstudy.card.base;

import android.graphics.Rect;
import android.view.View;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

/**
 * 格网列表间距工具
 * [架构修复]：采用等分间距算法，确保所有 item 宽度一致且两侧对齐
 */
public class GridDecoration extends RecyclerView.ItemDecoration {
    private final int spanCount;
    private final int horizontalSpacing;
    private final int verticalSpacing;
    private final int startSpacing;
    private final int endSpacing;
    private final int topSpacing;
    private final int bottomSpacing;

    private GridDecoration(Builder builder) {
        this.spanCount = builder.spanCount;
        this.horizontalSpacing = builder.horizontalSpacing;
        this.verticalSpacing = builder.verticalSpacing;
        this.startSpacing = builder.startSpacing;
        this.endSpacing = builder.endSpacing;
        this.topSpacing = builder.topSpacing;
        this.bottomSpacing = builder.bottomSpacing;
    }

    @Override
    public void getItemOffsets(@NonNull Rect outRect, @NonNull View view, RecyclerView parent, @NonNull RecyclerView.State state) {
        int position = parent.getChildAdapterPosition(view);
        if (position == RecyclerView.NO_POSITION || !(parent.getLayoutManager() instanceof GridLayoutManager)) {
            return;
        }

        int column = position % spanCount;
        
        // --- 水平间距等分算法 (核心修复) ---
        // 每一列减去的间距总额是一样的，从而保证 item 物理宽度一致
        if (horizontalSpacing > 0) {
            outRect.left = column * horizontalSpacing / spanCount;
            outRect.right = horizontalSpacing - (column + 1) * horizontalSpacing / spanCount;
        }
        
        // 补偿边缘边距 (GridCard 场景下 start/end 通常为 0)
        if (column == 0) outRect.left += startSpacing;
        if (column == spanCount - 1) outRect.right += endSpacing;

        // --- 垂直间距 ---
        int currentRow = position / spanCount;
        int rowCount = (state.getItemCount() + spanCount - 1) / spanCount;
        
        if (rowCount == 1) {
            outRect.top = topSpacing;
            outRect.bottom = bottomSpacing;
        } else {
            outRect.top = (currentRow == 0) ? topSpacing : verticalSpacing / 2;
            outRect.bottom = (currentRow == rowCount - 1) ? bottomSpacing : verticalSpacing / 2;
            if (currentRow > 0 && currentRow < rowCount - 1) {
                outRect.top = verticalSpacing / 2;
                outRect.bottom = verticalSpacing / 2;
            }
        }
    }

    public static class Builder {
        private int spanCount;
        private int horizontalSpacing = 0;
        private int verticalSpacing = 0;
        private int startSpacing = 0;
        private int endSpacing = 0;
        private int topSpacing = 0;
        private int bottomSpacing = 0;

        public Builder() {}
        public Builder(int spanCount) { this.spanCount = spanCount; }

        public Builder setSpanCount(int spanCount) { this.spanCount = spanCount; return this; }
        public Builder horizontalSpacing(int h) { this.horizontalSpacing = h; return this; }
        public Builder verticalSpacing(int v) { this.verticalSpacing = v; return this; }
        public Builder startSpacing(int s) { this.startSpacing = s; return this; }
        public Builder endSpacing(int e) { this.endSpacing = e; return this; }
        public Builder sideSpacing(int s) { this.startSpacing = s; this.endSpacing = s; return this; }
        public Builder topSpacing(int t) { this.topSpacing = t; return this; }
        public Builder bottomSpacing(int b) { this.bottomSpacing = b; return this; }
        public Builder verticalEdgeSpacing(int v) { this.topSpacing = v; this.bottomSpacing = v; return this; }

        public GridDecoration build() { return new GridDecoration(this); }
    }
}
