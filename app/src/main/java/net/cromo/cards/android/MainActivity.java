package net.cromo.cards.android;

import android.app.Activity;
import android.app.ActivityManager;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import android.graphics.Insets;
import android.webkit.CookieManager;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public class MainActivity extends Activity {
    private static final String HOME_URL = "https://cromo.cards/inicio";
    private static final String TAG = "CromoCardsPerf";
    private WebView webView;

    private boolean useCompatibilityProfile() {
        ActivityManager manager = (ActivityManager) getSystemService(ACTIVITY_SERVICE);
        ActivityManager.MemoryInfo memory = new ActivityManager.MemoryInfo();
        if (manager != null) {
            manager.getMemoryInfo(memory);
        }
        long totalRamGb = memory.totalMem / (1024L * 1024L * 1024L);
        return totalRamGb <= 8 || Build.VERSION.SDK_INT <= Build.VERSION_CODES.S;
    }

    private void configureSystemBars() {
        Window window = getWindow();
        window.setStatusBarColor(android.graphics.Color.rgb(17, 24, 39));
        window.setNavigationBarColor(android.graphics.Color.rgb(17, 24, 39));
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            WindowInsetsController controller = window.getInsetsController();
            if (controller != null) {
                controller.setSystemBarsAppearance(
                        0,
                        WindowInsetsController.APPEARANCE_LIGHT_STATUS_BARS
                                | WindowInsetsController.APPEARANCE_LIGHT_NAVIGATION_BARS
                );
            }
        } else {
            window.getDecorView().setSystemUiVisibility(0);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        boolean compatibilityProfile = useCompatibilityProfile();
        Log.i(TAG, compatibilityProfile ? "Perfil compatibilidade" : "Perfil desempenho");

        webView = new WebView(this);
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            getWindow().setDecorFitsSystemWindows(true);
            webView.setWindowInsetsAnimationCallback(null);
            webView.setOnApplyWindowInsetsListener((view, insets) -> {
                Insets systemInsets = insets.getInsets(WindowInsets.Type.statusBars()
                        | WindowInsets.Type.navigationBars());
                view.setPadding(0, systemInsets.top, 0, systemInsets.bottom);
                return insets;
            });
        } else {
            webView.setSystemUiVisibility(View.SYSTEM_UI_FLAG_VISIBLE);
        }
        setContentView(webView);
        configureSystemBars();

        CookieManager cookies = CookieManager.getInstance();
        cookies.setAcceptCookie(true);
        cookies.setAcceptThirdPartyCookies(webView, true);

        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setDatabaseEnabled(true);
        settings.setCacheMode(WebSettings.LOAD_DEFAULT);
        settings.setBuiltInZoomControls(false);
        settings.setDisplayZoomControls(false);
        settings.setMediaPlaybackRequiresUserGesture(false);

        if (compatibilityProfile) {
            // No S10/Android antigo, evita otimizações que podem aumentar a carga durante o desenho.
            settings.setOffscreenPreRaster(false);
            settings.setSupportZoom(false);
        } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
            settings.setOffscreenPreRaster(true);
        }

        webView.setWebViewClient(new WebViewClient());
        if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
            webView.setRendererPriorityPolicy(
                    WebView.RENDERER_PRIORITY_IMPORTANT,
                    true
            );
        }
        if (savedInstanceState == null) {
            webView.loadUrl(HOME_URL);
        } else {
            webView.restoreState(savedInstanceState);
        }
    }

    @Override
    protected void onNewIntent(android.content.Intent intent) {
        super.onNewIntent(intent);
        // O launcher apenas traz a mesma tela para frente; não recarrega o site.
        setIntent(intent);
    }

    @Override
    protected void onPause() {
        super.onPause();
        // Persiste os cookies da sessão antes de o app ir para segundo plano.
        CookieManager.getInstance().flush();
    }

    @Override
    protected void onSaveInstanceState(Bundle outState) {
        webView.saveState(outState);
        super.onSaveInstanceState(outState);
    }

    @Override
    protected void onDestroy() {
        CookieManager.getInstance().flush();
        super.onDestroy();
    }

    @Override
    public void onBackPressed() {
        if (webView.canGoBack()) {
            webView.goBack();
        } else {
            super.onBackPressed();
        }
    }
}
