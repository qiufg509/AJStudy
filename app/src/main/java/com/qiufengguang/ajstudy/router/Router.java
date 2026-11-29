package com.qiufengguang.ajstudy.router;

/**
 * 页面路由参数
 *
 * <p>页面分层（与 {@code assets} 资源目录对应）：
 * <ul>
 *   <li>一级页：home / knowHow / me（list / grid / staggered 三种样式）
 *       <ul><li>URI = {@code level1/home} 等，对应 {@code assets/level1/*.json}</li></ul>
 *   </li>
 *   <li>二级页：appList / articleList / studyRecord / helpFeedback / favorites
 *       <ul><li>URI = {@code appList} 等，对应 {@code assets/level2/<X>/<name>.json}</li></ul>
 *   </li>
 *   <li>三级页：appDetail（应用详情）/ articleDetail（文章详情）
 *       <ul><li>URI = {@code appDetail} / {@code articleDetail}，对应 {@code assets/level3/<X>/...}</li></ul>
 *   </li>
 *   <li>tab 子资源：comment / recommend（appDetail 内部子 tab）
 *       <ul><li>URI = {@code tab/comment/wx_comment} 等，对应 {@code assets/tab/<X>/<name>.json}</li></ul>
 *   </li>
 * </ul>
 *
 * <p>页面跳转判断用 {@code detailId} 的前面一部分（{@link PAGE_ID}），
 * 不依赖资源文件本身的额外字段。
 *
 * @author qiufengguang
 * @since 2026/3/4 2:30
 */
public interface Router {
    String EXTRA_TITLE = "pageTitle";

    String EXTRA_ID = "pageId";

    String EXTRA_URI = "pageUri";

    String EXTRA_DIRECTORY = "directory";

    String EXTRA_RESTART = "restartTheme";

    String EXTRA_DATA = "data";

    /**
     * 页面 ID（与 {@code AppNavigator.jumpTo} 的 pageId 段对应）。
     *
     * <p>客户端用 detailId 解析出的 pageId 与本接口常量比对，决定启动哪个 Activity。
     */
    interface PAGE_ID {
        // 二级页三种样式
        String SECOND_LIST = "secondList";
        String SECOND_GRID = "secondGrid";
        String SECOND_STAGGERED = "secondStaggered";

        // 三级页
        String APP_DETAIL = "appDetail";
        String ARTICLE_DETAIL = "articleDetail";
    }

    /**
     * URI 常量（与 {@code assets} 资源目录对应）。
     *
     * <p>客户端用此常量直接发 URL 给服务端。一级页 URI 已加 {@code level1/} 前缀
     * （对应 {@code assets/level1/*.json}），二级/三级页 URI 与资源目录同名前缀。
     */
    interface URI {
        // 一级页（客户端 3 个 tab 直接发 URL，不走 detailId 协议）
        String PAGE_HOME = "level1/home";
        String PAGE_KNOW_HOW = "level1/knowHow";
        String PAGE_ME = "level1/me";

        // 二级页（detailId 协议 pageId=secondXxx 时，第二段就是这里）
        String PAGE_ARTICLE_LIST = "articleList";
        String PAGE_APP_LIST = "appList";
        String PAGE_APP_DETAIL = "appDetail";
        String PAGE_ARTICLE_DETAIL = "articleDetail";
        String PAGE_STUDY_RECORD = "studyRecord";
        String PAGE_FAVORITES = "favorites";
        String PAGE_USER = "user";
        String PAGE_COLOR_SCHEME = "colorScheme";
        String PAGE_LAB = "lab";
        String PAGE_HELP_FEEDBACK = "helpFeedback";
        String PAGE_RECOMMEND = "recommend";
        String PAGE_COMMENT = "comment";

        String DEEPSEEK_CHAT = "v1/chat/completions";
    }
}
