package com.firewolf.xiaolinstudy.web;

import android.annotation.SuppressLint;
import android.content.Context;
import android.util.AttributeSet;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;

public final class StudyWebView extends WebView {
    public interface ScrollListener {
        void onScrollPositionChanged(int scrollY);
    }

    private ScrollListener scrollListener;

    public StudyWebView(Context context) {
        super(context);
        configure();
    }

    public StudyWebView(Context context, AttributeSet attrs) {
        super(context, attrs);
        configure();
    }

    public void setScrollListener(ScrollListener listener) {
        scrollListener = listener;
    }

    public void adjustLegacyNoteLayout() {
        // Without CSS variables the fixed navbar logo renders at its full image size.
        evaluateJavascript("(function(){"
                + "if(location.hostname!=='xiaolinnote.com'||!document.head"
                + "||document.getElementById('xiaolin-legacy-layout')"
                + "||(window.CSS&&CSS.supports&&CSS.supports('--test','1')))return;"
                + "var style=document.createElement('style');"
                + "style.id='xiaolin-legacy-layout';"
                + "style.textContent='header.vp-navbar{position:static!important;overflow:hidden}"
                + ".vp-nav-logo{height:32px!important;width:auto}"
                + "main.vp-page{padding:0 14px;box-sizing:border-box;word-wrap:break-word}"
                + "main.vp-page img{max-width:100%;height:auto}';"
                + "document.head.appendChild(style);"
                + "})();", null);
    }

    @SuppressLint("SetJavaScriptEnabled")
    private void configure() {
        WebSettings settings = getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
        settings.setBuiltInZoomControls(true);
        settings.setDisplayZoomControls(false);
        settings.setSupportZoom(true);
        settings.setMediaPlaybackRequiresUserGesture(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setSupportMultipleWindows(false);
        settings.setUserAgentString(settings.getUserAgentString() + " XiaolinStudy/1.0");
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(this, true);
        setVerticalScrollBarEnabled(true);
        setHorizontalScrollBarEnabled(false);
        setOverScrollMode(OVER_SCROLL_IF_CONTENT_SCROLLS);
    }

    @Override
    protected void onScrollChanged(int left, int top, int oldLeft, int oldTop) {
        super.onScrollChanged(left, top, oldLeft, oldTop);
        if (scrollListener != null && top != oldTop) {
            scrollListener.onScrollPositionChanged(top);
        }
    }

    public int scrollRange() {
        return Math.max(0, computeVerticalScrollRange() - computeVerticalScrollExtent());
    }
}
