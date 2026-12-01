package com.dominion.ludomasters;

import android.app.Activity;
import android.os.Bundle;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
  private WebView game;
  @Override public void onCreate(Bundle savedInstanceState) {
    super.onCreate(savedInstanceState);
    game = new WebView(this);
    game.setWebViewClient(new WebViewClient());
    WebSettings settings = game.getSettings();
    settings.setJavaScriptEnabled(true);
    settings.setAllowFileAccess(true);
    settings.setDomStorageEnabled(false);
    setContentView(game);
    game.loadUrl("file:///android_asset/index.html");
  }
  @Override public void onBackPressed() {
    if (game != null && game.canGoBack()) game.goBack(); else super.onBackPressed();
  }
  @Override protected void onDestroy() {
    if (game != null) { game.destroy(); game = null; }
    super.onDestroy();
  }
}
