package O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo;

import O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
import O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
import O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import xyz.doikki.videoplayer.player.AbstractPlayer;
import xyz.doikki.videoplayer.render.IRenderView;
import xyz.doikki.videoplayer.render.RenderViewFactory;

/* JADX INFO: loaded from: classes.dex */
public final class O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo extends RenderViewFactory implements IRenderView {

    /* JADX INFO: renamed from: O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o, reason: collision with root package name */
    public static O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo f1049O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;

    /* JADX INFO: renamed from: O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO, reason: collision with root package name */
    public O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o f1050O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;

    /* JADX INFO: renamed from: O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO, reason: collision with root package name */
    public O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 f1051O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void attachToPlayer(AbstractPlayer abstractPlayer) {
        if (abstractPlayer instanceof O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) {
            this.f1051O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = (O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) abstractPlayer;
        }
    }

    @Override // xyz.doikki.videoplayer.render.RenderViewFactory
    public final IRenderView createRenderView(Context context) {
        O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.f1605O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
        if (o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.f1607O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO == null) {
            o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.f1607O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = new O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o(o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.f1606O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
        }
        this.f1050O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.f1607O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
        return this;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final Bitmap doScreenShot() {
        return null;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final View getView() {
        return this.f1050O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void release() {
        this.f1051O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = null;
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void setScaleType(int i) {
        O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = this.f1051O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
        if (o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 != null) {
            o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.setScaleType(i);
        }
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void setVideoRotation(int i) {
    }

    @Override // xyz.doikki.videoplayer.render.IRenderView
    public final void setVideoSize(int i, int i2) {
    }
}
