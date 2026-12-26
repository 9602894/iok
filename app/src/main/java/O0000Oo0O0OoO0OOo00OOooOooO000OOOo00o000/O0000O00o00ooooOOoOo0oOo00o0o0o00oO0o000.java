package O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;

import com.tencent.smtt.sdk.WebChromeClient;
import com.tencent.smtt.sdk.WebView;

/* JADX INFO: loaded from: classes.dex */
public final class O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 extends WebChromeClient {

    /* JADX INFO: renamed from: O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO, reason: collision with root package name */
    public final /* synthetic */ O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o f1545O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;

    public O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000(O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o) {
        this.f1545O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient
    public final void onProgressChanged(WebView webView, int i) {
        super.onProgressChanged(webView, i);
        this.f1545O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.f1557O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O.setText(i + "%");
    }

    @Override // com.tencent.smtt.sdk.WebChromeClient
    public final void onReceivedTitle(WebView webView, String str) {
        super.onReceivedTitle(webView, str);
        this.f1545O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.f1556O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setText(str);
    }
}
