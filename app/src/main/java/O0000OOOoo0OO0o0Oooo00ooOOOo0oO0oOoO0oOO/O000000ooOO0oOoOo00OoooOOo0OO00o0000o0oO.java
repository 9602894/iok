package O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO;

import O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
import android.util.Log;
import com.tencent.smtt.sdk.ValueCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO implements Runnable {

    /* JADX INFO: renamed from: O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO, reason: collision with root package name */
    public final /* synthetic */ int f999O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;

    /* JADX INFO: renamed from: O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO, reason: collision with root package name */
    public final /* synthetic */ O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 f1000O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;

    public /* synthetic */ O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO(O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00, int i) {
        this.f999O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = i;
        this.f1000O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f999O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO) {
            case 0:
                final O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = this.f1000O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                final int i = 1;
                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f1015O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.evaluateJavascript("javascript: play()", new ValueCallback() { // from class: O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo
                    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        switch (i) {
                            case 0:
                                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f1018O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = false;
                                break;
                            default:
                                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f1018O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = true;
                                break;
                        }
                    }
                });
                break;
            case 1:
                O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o = this.f1000O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1015O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                if (o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.getProgress() >= 20) {
                    if (o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.getVisibility() == 0) {
                        o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f1553O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.setVisibility(8);
                    }
                    o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f1554O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setText("");
                    o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f1555O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setText("");
                    o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f1558O000000oooOoo00ooo0O0000000o00O0Oooo0OOO.setText("");
                    o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f1557O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O.setText("");
                    o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f1556O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setText("");
                    Log.e("SimpleWebView", "hideLoading");
                    break;
                }
                break;
            default:
                final O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = this.f1000O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                final int i2 = 0;
                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f1015O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.evaluateJavascript("javascript: pause()", new ValueCallback() { // from class: O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo
                    @Override // com.tencent.smtt.sdk.ValueCallback, android.webkit.ValueCallback
                    public final void onReceiveValue(Object obj) {
                        switch (i2) {
                            case 0:
                                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f1018O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = false;
                                break;
                            default:
                                o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01.f1018O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = true;
                                break;
                        }
                    }
                });
                break;
        }
    }
}
