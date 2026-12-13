package com.yasarnet.radius;

import android.app.Activity;
import android.os.Bundle;
import android.os.Handler;
import android.graphics.Color;
import android.graphics.Typeface;
import android.view.Gravity;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.ProgressBar;
import android.graphics.drawable.GradientDrawable;

public class MainActivity extends Activity {
    private static final String DASHBOARD_URL = "http://yasarnet.org:22132/#/dashboard";
    private WebView webView;
    private FrameLayout root;

    @Override public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        getWindow().setStatusBarColor(Color.rgb(7, 15, 32));
        getWindow().setNavigationBarColor(Color.rgb(7, 15, 32));
        root = new FrameLayout(this);
        root.setBackgroundColor(Color.rgb(7, 15, 32));
        setContentView(root);
        showSplash();
        new Handler().postDelayed(this::openDashboard, 2000);
    }

    private void showSplash() {
        LinearLayout panel = new LinearLayout(this);
        panel.setOrientation(LinearLayout.VERTICAL);
        panel.setGravity(Gravity.CENTER);
        panel.setPadding(28, 28, 28, 28);
        TextView logo = new TextView(this);
        logo.setText("YR");
        logo.setTextColor(Color.WHITE);
        logo.setTextSize(42);
        logo.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        logo.setGravity(Gravity.CENTER);
        GradientDrawable badge = new GradientDrawable(GradientDrawable.Orientation.TL_BR,
            new int[]{Color.rgb(238, 48, 70), Color.rgb(35, 117, 235)});
        badge.setCornerRadius(34);
        logo.setBackground(badge);
        LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(190, 150);
        lp.bottomMargin = 24;
        panel.addView(logo, lp);
        TextView title = new TextView(this);
        title.setText("YASAR RADIUS");
        title.setTextColor(Color.WHITE);
        title.setTextSize(27);
        title.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        panel.addView(title);
        TextView sub = new TextView(this);
        sub.setText("NETWORK MANAGEMENT");
        sub.setTextColor(Color.rgb(83, 161, 255));
        sub.setTextSize(12);
        sub.setLetterSpacing(0.15f);
        LinearLayout.LayoutParams slp = new LinearLayout.LayoutParams(-2, -2);
        slp.topMargin = 10;
        panel.addView(sub, slp);
        ProgressBar bar = new ProgressBar(this);
        bar.setIndeterminateTintList(android.content.res.ColorStateList.valueOf(Color.rgb(45, 139, 255)));
        LinearLayout.LayoutParams blp = new LinearLayout.LayoutParams(90, 4);
        blp.topMargin = 32;
        panel.addView(bar, blp);
        root.addView(panel, new FrameLayout.LayoutParams(-1, -1));
    }

    private void openDashboard() {
        if (isFinishing()) return;
        webView = new WebView(this);
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        settings.setMixedContentMode(WebSettings.MIXED_CONTENT_COMPATIBILITY_MODE);
        CookieManager.getInstance().setAcceptCookie(true);
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView, true);
        webView.setWebViewClient(new WebViewClient());
        webView.setWebChromeClient(new WebChromeClient());
        root.removeAllViews();
        root.addView(webView, new FrameLayout.LayoutParams(-1, -1));
        webView.loadUrl(DASHBOARD_URL);
    }

    @Override public void onBackPressed() {
        if (webView != null && webView.canGoBack()) webView.goBack();
        else super.onBackPressed();
    }
}
