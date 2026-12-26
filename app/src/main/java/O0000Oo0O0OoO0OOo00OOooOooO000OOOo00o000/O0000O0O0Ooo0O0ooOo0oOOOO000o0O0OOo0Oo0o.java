package O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;

import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import com.tencent.smtt.sdk.CookieManager;
import com.tencent.smtt.sdk.WebSettings;
import com.tencent.smtt.sdk.WebView;
import java.util.Map;
import java.util.regex.Pattern;

/* JADX INFO: loaded from: classes.dex */
public final class O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o extends WebView {

    /* JADX INFO: renamed from: O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO, reason: collision with root package name */
    public String f1547O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;

    /* JADX INFO: renamed from: O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO, reason: collision with root package name */
    public long f1548O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;

    /* JADX INFO: renamed from: O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o, reason: collision with root package name */
    public final CookieManager f1549O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;

    /* JADX INFO: renamed from: O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo, reason: collision with root package name */
    public O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 f1550O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;

    /* JADX INFO: renamed from: O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0, reason: collision with root package name */
    public Handler f1551O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;

    /* JADX INFO: renamed from: O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO, reason: collision with root package name */
    public final long f1552O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;

    /* JADX INFO: renamed from: O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000, reason: collision with root package name */
    public final View f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;

    /* JADX INFO: renamed from: O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, reason: collision with root package name */
    public final TextView f1554O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;

    /* JADX INFO: renamed from: O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0, reason: collision with root package name */
    public final TextView f1555O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;

    /* JADX INFO: renamed from: O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO, reason: collision with root package name */
    public final TextView f1556O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;

    /* JADX INFO: renamed from: O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O, reason: collision with root package name */
    public final TextView f1557O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;

    /* JADX INFO: renamed from: O000000oooOoo00ooo0O0000000o00O0Oooo0OOO, reason: collision with root package name */
    public final TextView f1558O000000oooOoo00ooo0O0000000o00O0Oooo0OOO;

    /* JADX INFO: renamed from: O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo, reason: collision with root package name */
    public final Pattern f1559O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;

    /* JADX INFO: renamed from: O00000O00oOOo000000OOOo00OOOo0OooOO00OO0, reason: collision with root package name */
    public final O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO f1560O00000O00oOOo000000OOOo00OOOo0OooOO00OO0;

    public O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o(com.github.tvbox.osc.base.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO) {
        super(o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
        this.f1548O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = 0L;
        this.f1552O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = 600000L;
        this.f1559O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = Pattern.compile(".*\\.(png|jpe?g|gif|webp|bmp|svg|ico)$", 2);
        this.f1560O00000O00oOOo000000OOOo00OOOo0OooOO00OO0 = new O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(this, 3);
        try {
            this.f1549O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = CookieManager.getInstance();
            setWebViewClient(new O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0(this));
            setWebChromeClient(new O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000(this));
            setLayerType(2, null);
            setClickable(false);
            setLongClickable(false);
            setFocusable(false);
            setEnabled(false);
            setFocusableInTouchMode(false);
            clearFocus();
            setBackgroundColor(-16777216);
            WebSettings settings = getSettings();
            settings.setDatabaseEnabled(true);
            settings.setDomStorageEnabled(true);
            settings.setJavaScriptEnabled(true);
            settings.setUseWideViewPort(true);
            settings.setLoadWithOverviewMode(true);
            settings.setSupportZoom(false);
            settings.setBuiltInZoomControls(false);
            settings.setDisplayZoomControls(false);
            settings.setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36");
            settings.setMediaPlaybackRequiresUserGesture(false);
            settings.setLoadsImagesAutomatically(false);
            settings.setBlockNetworkImage(true);
            this.f1549O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.setAcceptCookie(true);
            if (getSettingsExtension() != null) {
                getSettingsExtension().setPicModel(2);
            }
            settings.setCacheMode(2);
            settings.setAppCacheEnabled(false);
            settings.setMixedContentMode(0);
            settings.setRenderPriority(WebSettings.RenderPriority.HIGH);
        } catch (Exception e) {
            O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O(e, new StringBuilder("webview初始化出错 "), 1);
        }
        O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO();
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.webview_video_loading, (ViewGroup) null);
        this.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = viewInflate;
        this.f1554O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = (TextView) viewInflate.findViewById(R.id.tv_index);
        this.f1555O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = (TextView) this.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.findViewById(R.id.tv_channel_name);
        this.f1556O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = (TextView) this.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.findViewById(R.id.tv_title);
        this.f1557O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = (TextView) this.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.findViewById(R.id.tv_progress_percent);
        this.f1558O000000oooOoo00ooo0O0000000o00O0Oooo0OOO = (TextView) this.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.findViewById(R.id.tv_url);
        addView(this.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000, new FrameLayout.LayoutParams(-1, -1));
        this.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.setVisibility(8);
    }

    public final void O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO() {
        Handler handler = this.f1551O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
        if (handler != null) {
            handler.removeCallbacks(this.f1560O00000O00oOOo000000OOOo00OOOo0OooOO00OO0);
        }
        removeJavascriptInterface("ku9");
        this.f1550O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = null;
        this.f1548O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = 0L;
        stopLoading();
        loadUrl("about:blank");
        clearHistory();
        clearCache(true);
        clearFormData();
        this.f1549O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.removeAllCookies(null);
        this.f1549O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.flush();
        getSettings().setUserAgentString("Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/133.0.0.0 Safari/537.36");
    }

    public final void O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(String str, Map map) {
        Uri uri = Uri.parse(str);
        String fragment = uri.getFragment();
        String query = uri.getQuery();
        if (fragment != null) {
            String str2 = fragment.contains("?") ? "&" : "?";
            str = query != null ? str.substring(0, str.indexOf("#")) + "&time=" + System.currentTimeMillis() + "#" + fragment + str2 : str.substring(0, str.indexOf("#")) + "?time=" + System.currentTimeMillis() + "#" + fragment + str2;
        }
        if (map != null) {
            for (String str3 : map.keySet()) {
                if ("User-Agent".equalsIgnoreCase(str3)) {
                    getSettings().setUserAgentString((String) map.get(str3));
                }
                if (O0000o000OO0OoOo0o00oO0OOo0O00o000000OOo.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.HEAD_KEY_COOKIE.equalsIgnoreCase(str3)) {
                    try {
                        for (String str4 : ((String) map.get(str3)).split(";")) {
                            this.f1549O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.setCookie(str, str4);
                        }
                        this.f1549O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.flush();
                    } catch (Exception e) {
                        Log.e("SimpleWebView", "Failed to set cookie: " + e.getMessage());
                    }
                }
            }
        }
        loadUrl(str, map);
        this.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.setVisibility(((Integer) Hawk.get("webview加载类型", Integer.valueOf(O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1463O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000))).intValue() != 1 ? 8 : 0);
        com.github.tvbox.osc.ui.dialog.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO;
        if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 != null && o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o != null) {
            this.f1554O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setText(LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f941O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o + "");
            this.f1555O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setText(LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f942O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo);
            this.f1558O000000oooOoo00ooo0O0000000o00O0Oooo0OOO.setText(getUrl());
        }
        Log.e("SimpleWebView", "showLoading");
        Log.e("SimpleWebView", "start url：" + str);
        O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f1550O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
        if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 != null) {
            o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o();
        }
        if (this.f1551O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 == null) {
            this.f1551O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = new Handler();
        }
        Handler handler = this.f1551O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
        O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = this.f1560O00000O00oOOo000000OOOo00OOOo0OooOO00OO0;
        if (handler != null) {
            handler.removeCallbacks(o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
        }
        this.f1551O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.postDelayed(o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO, this.f1552O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO);
    }

    @Override // com.tencent.smtt.sdk.WebView
    public final void destroy() {
        Handler handler = this.f1551O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
        if (handler != null) {
            handler.removeCallbacks(this.f1560O00000O00oOOo000000OOOo00OOOo0OooOO00OO0);
        }
        Handler handler2 = this.f1551O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
        if (handler2 != null) {
            handler2.removeCallbacksAndMessages(null);
            this.f1551O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = null;
        }
        super.destroy();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        if (keyEvent.getAction() == 0 && (keyEvent.getKeyCode() == 23 || keyEvent.getKeyCode() == 66)) {
            return true;
        }
        return super.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        return true;
    }

    @Override // com.tencent.smtt.sdk.WebView
    public final void onPause() {
        super.onPause();
        resumeTimers();
    }

    @Override // com.tencent.smtt.sdk.WebView
    public final void onResume() {
        super.onResume();
        resumeTimers();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return false;
    }

    public void setJscode(String str) {
        this.f1547O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = str;
    }

    public void setPlayer(O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) {
        this.f1550O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
    }

    public synchronized void setSnifferListener(O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0) {
        addJavascriptInterface(new O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00(this), "ku9");
    }

    public void setTimeout(long j) {
        if (j >= 0) {
            this.f1548O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = j;
        } else {
            this.f1548O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = 0L;
        }
    }

    public void setRegex(String str) {
    }
}
