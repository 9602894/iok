package com.github.tvbox.osc.ui.dialog;

import O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.ViewModelProvider;
import androidx.media3.exoplayer.Renderer;
import com.github.tvbox.osc.base.C0013;
import com.github.tvbox.osc.base.C0014;
import com.github.tvbox.osc.bean.Appoint;
import com.github.tvbox.osc.bean.ShortcutsMenuItem;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import com.tencent.smtt.sdk.TbsCommonCode;
import com.tencent.smtt.sdk.TbsListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

/* JADX INFO: loaded from: classes3.dex */
public final class O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 implements View.OnClickListener, View.OnKeyListener, View.OnFocusChangeListener {

    /* JADX INFO: renamed from: O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0, reason: collision with root package name */
    public static boolean f3048O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = false;

    /* JADX INFO: renamed from: O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00, reason: collision with root package name */
    public static boolean f3049O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00 = false;

    /* JADX INFO: renamed from: O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO, reason: collision with root package name */
    public static boolean f3050O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO = false;

    /* JADX INFO: renamed from: O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo, reason: collision with root package name */
    public static int f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = 1;

    /* JADX INFO: renamed from: O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo, reason: collision with root package name */
    public static int f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo = 0;

    /* JADX INFO: renamed from: O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo, reason: collision with root package name */
    public static int f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo = 0;

    /* JADX INFO: renamed from: O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00, reason: collision with root package name */
    public static int f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00 = -1;

    /* JADX INFO: renamed from: O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00, reason: collision with root package name */
    public static int f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00 = 0;

    /* JADX INFO: renamed from: O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, reason: collision with root package name */
    public static int f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = 0;

    /* JADX INFO: renamed from: O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo, reason: collision with root package name */
    public static int f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = 0;

    /* JADX INFO: renamed from: O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000, reason: collision with root package name */
    public static int f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = 0;

    /* JADX INFO: renamed from: O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0, reason: collision with root package name */
    public static int f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0 = 6;

    /* JADX INFO: renamed from: O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0, reason: collision with root package name */
    public static int f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0 = 0;

    /* JADX INFO: renamed from: O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo, reason: collision with root package name */
    public static int f3061O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo = -1;

    /* JADX INFO: renamed from: O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo, reason: collision with root package name */
    public static int f3062O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo = -1;

    /* JADX INFO: renamed from: O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO, reason: collision with root package name */
    public static boolean f3063O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO;
    public static long O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo;

    /* JADX INFO: renamed from: O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO, reason: collision with root package name */
    public static long f3064O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO;

    /* JADX INFO: renamed from: O0000OoOo00O0OO0o00OO0ooOOo0ooo0O0ooooOo, reason: collision with root package name */
    public static long f3065O0000OoOo00O0OO0o00OO0ooOOo0ooo0O0ooooOo;

    /* JADX INFO: renamed from: O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o, reason: collision with root package name */
    public static long f3066O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f7short;

    /* JADX INFO: renamed from: O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO, reason: collision with root package name */
    public final LivePlayActivity f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;

    /* JADX INFO: renamed from: O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO, reason: collision with root package name */
    public final CustomRecyclerView f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;

    /* JADX INFO: renamed from: O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o, reason: collision with root package name */
    public final CustomRecyclerView f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;

    /* JADX INFO: renamed from: O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo, reason: collision with root package name */
    public final CustomRecyclerView f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;

    /* JADX INFO: renamed from: O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0, reason: collision with root package name */
    public final CustomRecyclerView f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;

    /* JADX INFO: renamed from: O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO, reason: collision with root package name */
    public final CustomRecyclerView f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;

    /* JADX INFO: renamed from: O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000, reason: collision with root package name */
    public final CustomRecyclerView f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;

    /* JADX INFO: renamed from: O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, reason: collision with root package name */
    public final LinearLayout f3074O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;

    /* JADX INFO: renamed from: O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0, reason: collision with root package name */
    public final LinearLayout f3075O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;

    /* JADX INFO: renamed from: O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO, reason: collision with root package name */
    public final LinearLayout f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;

    /* JADX INFO: renamed from: O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O, reason: collision with root package name */
    public final LinearLayout f3077O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;

    /* JADX INFO: renamed from: O000000oooOoo00ooo0O0000000o00O0Oooo0OOO, reason: collision with root package name */
    public final LinearLayout f3078O000000oooOoo00ooo0O0000000o00O0Oooo0OOO;

    /* JADX INFO: renamed from: O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo, reason: collision with root package name */
    public final LinearLayout f3079O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;

    /* JADX INFO: renamed from: O00000O00oOOo000000OOOo00OOOo0OooOO00OO0, reason: collision with root package name */
    public final LinearLayout f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0;

    /* JADX INFO: renamed from: O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00, reason: collision with root package name */
    public final LinearLayout f3081O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;

    /* JADX INFO: renamed from: O00000OOoOOO00O00o0ooooooooO000ooooO0000, reason: collision with root package name */
    public final LinearLayout f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000;

    /* JADX INFO: renamed from: O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO, reason: collision with root package name */
    public final LinearLayout f3083O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;

    /* JADX INFO: renamed from: O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o, reason: collision with root package name */
    public final LinearLayout f3084O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;

    /* JADX INFO: renamed from: O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o, reason: collision with root package name */
    public final LinearLayout f3085O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;

    /* JADX INFO: renamed from: O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0, reason: collision with root package name */
    public final TextView f3086O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0;

    /* JADX INFO: renamed from: O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0, reason: collision with root package name */
    public final TextView f3087O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0;

    /* JADX INFO: renamed from: O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O, reason: collision with root package name */
    public final TextView f3088O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O;

    /* JADX INFO: renamed from: O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000, reason: collision with root package name */
    public final PopupWindow f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;

    /* JADX INFO: renamed from: O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo, reason: collision with root package name */
    public O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00 f3090O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo;
    public final EditText O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O;

    /* JADX INFO: renamed from: O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O, reason: collision with root package name */
    public final TextView f3091O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;

    /* JADX INFO: renamed from: O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0, reason: collision with root package name */
    public final O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0;
    public final O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;

    /* JADX INFO: renamed from: O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o, reason: collision with root package name */
    public final O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;

    /* JADX INFO: renamed from: O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0, reason: collision with root package name */
    public final O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;

    /* JADX INFO: renamed from: O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000, reason: collision with root package name */
    public final O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;

    /* JADX INFO: renamed from: O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00, reason: collision with root package name */
    public final O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00;

    /* JADX INFO: renamed from: O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o, reason: collision with root package name */
    public O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;

    /* JADX INFO: renamed from: O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000, reason: collision with root package name */
    public final Handler f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000;

    /* JADX INFO: renamed from: O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o, reason: collision with root package name */
    public final View f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o;

    /* JADX INFO: renamed from: O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0, reason: collision with root package name */
    public final long f3100O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0;

    /* JADX INFO: renamed from: O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o, reason: collision with root package name */
    public TextView f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o;

    /* JADX INFO: renamed from: O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo, reason: collision with root package name */
    public final LinearLayout f3102O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;

    /* JADX INFO: renamed from: O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o, reason: collision with root package name */
    public final O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo f3103O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o;

    /* JADX INFO: renamed from: O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0, reason: collision with root package name */
    public long f3104O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0;

    /* JADX INFO: renamed from: O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0, reason: collision with root package name */
    public boolean f3105O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0;

    /* JADX INFO: renamed from: O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO, reason: collision with root package name */
    public final O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;

    /* JADX INFO: renamed from: O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo, reason: collision with root package name */
    public final O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo f3107O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo;

    /* JADX INFO: renamed from: O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00, reason: collision with root package name */
    public final O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo f3108O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00;

    /* JADX INFO: renamed from: O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo, reason: collision with root package name */
    public final O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo f3109O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo;

    /* JADX INFO: renamed from: O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00, reason: collision with root package name */
    public final O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo f3110O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00;

    /* JADX INFO: renamed from: O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000, reason: collision with root package name */
    public final O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo f3111O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000;

    /* JADX WARN: Code duplicated, block: B:62:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0008. Please report as an issue. */
    static {
        String str;
        String str2;
        String str3;
        int iM552 = C0015.m552("ۨۨ۠");
        while (true) {
            switch (iM552) {
                case 56327:
                    f3064O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO = 0L;
                    str = "ۤۧۢ";
                    iM552 = C0015.m552(str);
                    break;
                case 56480:
                    iM552 = C0016.f9 + C0015.f6 + 1747989;
                    break;
                case 1747656:
                case 1749853:
                    if (C0014.f3 - (C0015.f6 + 2182) >= 0) {
                        C0014.m223();
                        str2 = "ۣۨۡ";
                    } else {
                        str2 = "ۧۡۦ";
                    }
                    iM552 = C0013.m152(str2);
                    break;
                case 1748858:
                    break;
                case 1751743:
                    f3065O0000OoOo00O0OO0o00OO0ooOOo0ooo0O0ooooOo = 0L;
                    iM552 = (C0016.f9 ^ (C0013.f2 ^ (-8595))) <= 0 ? C0017.m657("ۥۣ۟") : C0015.m552("ۥۢۧ");
                    break;
                case 1752457:
                    if (C0015.m553() >= 0) {
                        str3 = "ۡۨۦ";
                        iM552 = C0015.m552(str3);
                    } else {
                        iM552 = (C0017.f10 / C0015.f6) + 1755617;
                    }
                    break;
                case 1752554:
                    f3066O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o = 0L;
                    iM552 = C0014.f3 - (C0017.f10 + (-240)) >= 0 ? C0015.m552("۠ۧ") : (C0013.f2 % C0013.f2) + 1748858;
                    break;
                case 1752577:
                    if (C0014.f3 % (C0013.f2 * 7056) > 0) {
                        str3 = "ۦۣ۟";
                        iM552 = C0015.m552(str3);
                    } else {
                        str = "ۥ۟ۨ";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1753418:
                    f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = 1;
                    if (C0013.f2 * (C0017.f10 ^ 2740) >= 0) {
                        C0014.m223();
                        iM552 = C0014.m221("ۡۧ۠");
                    } else {
                        iM552 = (C0017.f10 - C0014.f3) ^ 1754190;
                    }
                    break;
                case 1753545:
                    if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O()) {
                        iM552 = C0014.m221("ۧۦۥ");
                    } else if (C0014.f3 % (C0013.f2 * 7056) > 0) {
                        str = "ۥ۟ۨ";
                        iM552 = C0015.m552(str);
                    } else {
                        str3 = "ۦۣ۟";
                        iM552 = C0015.m552(str3);
                    }
                    break;
                case 1754444:
                    O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo = 0L;
                    if (C0014.f3 <= 0) {
                        C0013.f2 = 62;
                        iM552 = C0017.m657("ۨۨ۠");
                    } else {
                        str = "۠ۧ";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1754598:
                    f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = 0;
                    iM552 = C0015.m552("ۥۥ");
                    break;
                case 1755616:
                    f7short = new short[]{1126, 1117, 1114, 1095, 1089, 1110, 1088, 1089, 1094, 1130, 1136, 1147, 1120, 1130, 1113, 1116, 1094, 1089, 2131, 2131, 1449, 1449, 1481, 1408, 1408, 17594, 21337, 24830, 24537, 21989, 22722, 21542, -28488, 24211, 32084, 3296, 3313, 3313, 3310, 3304, 3311, 3317, 3308, 3300, 3311, 3317, 2895, 18683, 25561, 26103, 28050, -24985, -26971, 26726, 20520, 29181, 21244, 29481, 29181, 25508, 943, 936, 959, 934, 955, 966, 1984, -25012, -26994, 23343, 21771, 27477, 25579, -31982, -25220, -27202, 22559, 24795, -32734, 24680, -28566, -1404, 731, 21905, 26893, -30298, 22831, 19011, 31460, 22085, 31367, 29383, 24574, 23269, -28505, -26523, 23088, 30450, 32434, 21387, 22160, 1608, 1608, 1608, 1609, 1621, -24855, -27093, -31494, 28822, 21615, -29168, 28924, 24005, 22750, 27443, -26697, 20614, 28287, 791, 791, 791, 790, 778, -25674, -27788, -32347, 30153, 20784, -29873, 30115, 22682, 23937, 28268, -27928, 835, 834, 330, 330, 330, 331, 343, -26133, -28375, -31752, 30612, 21357, -30446, 30718, 23239, 24540, 27697, -28491, 2454, 2454, 2454, 2455, 2443, -28361, -26123, -29916, 32584, 23473, -32306, 32546, 21019, 22272, 623, 623, 623, 622, 22937, 31326, 27161, 23010, 26559, 26303, 30500, 23069, 1151, 1151, 1151, 1150, 1122, 1034, 1055, 1032, 19374, 25632, 22104, -29657, 29387, 24562, 23273, 26884, -27264, 2438, 2439, 2449, 2433, 2498, 2486, 2443, 2447, 2439, -2312, 2514, 2514, 2514, 2514, 2498, 2511, 2498, 2514, 2514, 2514, 2514, 2715, 2720, 2727, 2746, 2748, 2731, 2749, 2748, 2747, 2711, 2701, 2694, 2717, 2711, 2724, 2721, 2747, 2748, 24902, 25618, 21596, 1612, 2165, 23242, -30552, 20548, 29571, -24933, -32659, 2638, 2633, 2647, 2642, 2643, 2680, 2634, 2626, 2643, 2639, 2632, 2627};
                    if (C0017.f10 + (C0014.f3 - 960) <= 0) {
                        C0013.f2 = 55;
                    } else {
                        iM552 = C0016.f9 + C0015.f6 + 1753878;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:222:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:225:0x042c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x01e6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x05a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:236:0x05a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x027f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:247:0x0271 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:254:0x0350 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:256:0x0342 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:264:0x043a A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x001d. Please report as an issue. */
    public O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00(LivePlayActivity livePlayActivity) {
        String str;
        String str2;
        String str3;
        ViewGroup.LayoutParams layoutParams;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
        ViewGroup.LayoutParams layoutParams2;
        String str4;
        String str5;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
        String str6;
        ArrayList arrayList;
        String strM697;
        String str7;
        Calendar calendar;
        String str8;
        String str9;
        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
        String str10;
        String str11;
        String str12;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
        String str13;
        String str14;
        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo2 = null;
        int i = 0;
        ViewGroup.LayoutParams layoutParams3 = null;
        ViewGroup.LayoutParams layoutParams4 = null;
        String str15 = null;
        ArrayList arrayList2 = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2 = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2 = null;
        Calendar calendar2 = null;
        int iM552 = C0015.m552("ۨۧ");
        ViewGroup.LayoutParams layoutParams5 = null;
        O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = null;
        while (true) {
            switch (iM552) {
                case 56358:
                    View viewInflate = LayoutInflater.from(livePlayActivity).inflate(R.layout.dialog_channel_group, (ViewGroup) null);
                    this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o = viewInflate;
                    this.f3102O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo = (LinearLayout) viewInflate.findViewById(R.id.mPoPuLayout);
                    this.f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = (CustomRecyclerView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mShortcutsMenuGridView);
                    this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = (CustomRecyclerView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mFirstGroupGridView);
                    this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = (CustomRecyclerView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mGroupGridView);
                    if (C0016.f9 - (C0014.f3 % (-6784)) >= 0) {
                        C0013.m114();
                        iM552 = C0014.m221("ۧۥ۟");
                    } else {
                        iM552 = C0014.m221("ۤۤۥ");
                    }
                    break;
                case 56412:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.setHasStableIds(true);
                    if (o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.f1147O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o == null) {
                        iM552 = C0015.m553() >= 0 ? C0016.m643("ۦۧۡ") : (C0013.f2 / C0014.f3) + 1755561;
                    } else if (C0017.f10 % (C0015.f6 % (-4979)) <= 0) {
                        C0017.m696();
                        str12 = "ۤۨۤ";
                        iM552 = C0013.m152(str12);
                    } else {
                        iM552 = (C0016.f9 ^ C0016.f9) + 1747779;
                    }
                    break;
                case 56509:
                    if (C0014.f3 <= 0) {
                        C0015.m553();
                        str13 = "ۣۡ۠";
                        iM552 = C0016.m643(str13);
                    } else {
                        iM552 = (C0014.f3 | C0016.f9) + 55620;
                    }
                    break;
                case 56575:
                    this.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o = null;
                    this.f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000 = new Handler();
                    this.f3104O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 = 0L;
                    this.f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO = new O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo(this, 0);
                    this.f3107O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo = new O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo(this, 1);
                    this.f3108O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00 = new O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo(this, 2);
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 7;
                        layoutParams = layoutParams4;
                        str14 = "ۤ۟ۢ";
                        layoutParams4 = layoutParams;
                        iM552 = C0013.m152(str14);
                    } else {
                        iM552 = (C0016.f9 * C0017.f10) + 1390563;
                    }
                    break;
                case 1746720:
                    layoutParams3.height = i;
                    this.f3078O000000oooOoo00ooo0O0000000o00O0Oooo0OOO.setLayoutParams(layoutParams3);
                    ViewGroup.LayoutParams layoutParams6 = this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.getLayoutParams();
                    layoutParams6.height = i;
                    this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.setLayoutParams(layoutParams6);
                    layoutParams = this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.getLayoutParams();
                    if (C0016.m649() >= 0) {
                        C0015.m553();
                        layoutParams4 = layoutParams;
                        iM552 = C0014.m221("۟ۨ۠");
                    } else {
                        str14 = "ۤ۟ۢ";
                        layoutParams4 = layoutParams;
                        iM552 = C0013.m152(str14);
                    }
                    break;
                case 1746815:
                    o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo2.f1375O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.observe(livePlayActivity, new O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo(this));
                    if (this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 == null) {
                        if (C0016.f9 / (C0017.f10 ^ (-7609)) != 0) {
                            C0013.f2 = 59;
                            iM552 = C0017.m657("۟ۨۧ");
                        } else {
                            str3 = "ۢۨۦ";
                            iM552 = C0013.m152(str3);
                        }
                    } else if (C0016.f9 + (C0016.f9 | 2772) <= 0) {
                        C0017.f10 = 18;
                        iM552 = C0014.m221("ۣۣۣ");
                    } else {
                        iM552 = (C0016.f9 / C0014.f3) + 1755493;
                    }
                    break;
                case 1746874:
                    layoutParams5.height = i;
                    this.f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.setLayoutParams(layoutParams5);
                    ViewGroup.LayoutParams layoutParams7 = this.f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.getLayoutParams();
                    layoutParams7.height = i;
                    this.f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.setLayoutParams(layoutParams7);
                    O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0();
                    if (C0017.f10 - (C0015.f6 ^ 6103) > 0) {
                        str12 = "ۤۤۤ";
                        iM552 = C0013.m152(str12);
                    } else {
                        C0015.m553();
                        str8 = "ۨۤۡ";
                        iM552 = C0013.m152(str8);
                    }
                    break;
                case 1746882:
                    this.f3083O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mEmptyChannelLayout);
                    this.f3084O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mPasswordLayout);
                    this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O = (EditText) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mPasswordEdit);
                    this.f3091O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O = (TextView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.passwordOkButton);
                    this.f3085O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mDescChannelLayout);
                    this.f3086O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = (TextView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mDescText);
                    if (C0014.f3 * C0013.f2 * 2192 >= 0) {
                        C0014.m223();
                        iM552 = C0014.m221("ۡۢ۟");
                    } else {
                        str4 = "ۣۢ۟";
                        o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2;
                        layoutParams2 = layoutParams3;
                        o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2 = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                        layoutParams3 = layoutParams2;
                        iM552 = C0017.m657(str4);
                    }
                    break;
                case 1746939:
                    this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0 = o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO;
                    if ((C0014.f3 | (C0015.f6 + 3677)) <= 0) {
                        C0015.m553();
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        iM552 = C0013.m152("ۣ۟");
                    } else {
                        iM552 = (C0014.f3 / C0015.f6) + 1749695;
                    }
                    break;
                case 1746967:
                    this.f3078O000000oooOoo00ooo0O0000000o00O0Oooo0OOO = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mShortcutsMenuHeight);
                    this.f3079O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mLargeChannelGroupLeftLayout);
                    this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0 = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mChannelGroupLeftLayout);
                    this.f3081O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mChannelLayout);
                    this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mGroupEpgLayout);
                    this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000 = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mGroupEPGtext);
                    if (C0017.f10 * (C0016.f9 | 9340) <= 0) {
                        C0013.f2 = 57;
                        str2 = "ۣۨۨ";
                        iM552 = C0016.m643(str2);
                    } else {
                        iM552 = C0017.m657("۟ۥۨ");
                    }
                    break;
                case 1746974:
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.setAnimationStyle(R.style.Channel_Group_PopupAnimation);
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 18;
                        iM552 = C0013.m152("۟ۥ۠");
                    } else {
                        iM552 = (C0013.f2 ^ C0017.f10) + 1749472;
                    }
                    break;
                case 1747681:
                    if (C0016.f9 + (C0016.f9 | 2772) <= 0) {
                        C0017.f10 = 18;
                        iM552 = C0014.m221("ۣۣۣ");
                    } else {
                        iM552 = (C0016.f9 / C0014.f3) + 1755493;
                    }
                    break;
                case 1747683:
                    o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2.notifyDataSetChanged();
                    this.f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.addOnScrollListener(new O00000O00oOOo000000OOOo00OOOo0OooOO00OO0(this));
                    this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.setOnItemClickListener(new O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(this));
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O();
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.f1155O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = new ArrayList();
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.f1157O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = -1;
                    str5 = "ۢۨۨ";
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
                    iM552 = C0015.m552(str5);
                    break;
                case 1747779:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.f1147O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.setTextSize(0, O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000() + O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o.f1435O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO);
                    this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
                    this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.setAdapter(o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001);
                    this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.addOnScrollListener(new O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(this));
                    this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.setOnItemClickListener(new O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(this));
                    if ((C0013.f2 | (C0014.f3 - 2569)) < 0) {
                        str8 = "ۣۣ۟";
                        iM552 = C0013.m152(str8);
                    } else {
                        C0014.f3 = 10;
                        str4 = "ۣۢ۟";
                        o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2;
                        layoutParams2 = layoutParams3;
                        o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2 = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                        layoutParams3 = layoutParams2;
                        iM552 = C0017.m657(str4);
                    }
                    break;
                case 1747928:
                    if (C0017.f10 % (C0015.f6 % (-4979)) <= 0) {
                        C0017.m696();
                        str12 = "ۤۨۤ";
                        iM552 = C0013.m152(str12);
                    } else {
                        iM552 = (C0016.f9 ^ C0016.f9) + 1747779;
                    }
                    break;
                case 1748647:
                    this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.setAdapter(o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0);
                    this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.addOnScrollListener(new O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O(this));
                    this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.setOnItemClickListener(new O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(this, 11));
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000();
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.f1145O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = new ArrayList();
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.f1148O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = -1;
                    if (C0015.f6 < 0) {
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        iM552 = C0013.m152("ۣ۟");
                    } else {
                        C0015.m553();
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        iM552 = C0014.m221("ۤۤۥ");
                    }
                    break;
                case 1748702:
                    if ((C0015.f6 | (C0016.f9 ^ TbsCommonCode.DOWNLOAD_FLOW_CANCEL)) >= 0) {
                        C0014.f3 = 28;
                        str10 = "ۡۢۦ";
                        iM552 = C0015.m552(str10);
                    } else {
                        iM552 = (C0013.f2 / C0017.f10) + 1748771;
                    }
                    break;
                case 1748771:
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.setOnDismissListener(new PopupWindow.OnDismissListener() { // from class: com.github.tvbox.osc.ui.dialog.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo
                        @Override // android.widget.PopupWindow.OnDismissListener
                        public final void onDismiss() {
                            O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = this.f3036O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                            o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.getClass();
                            if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o()) {
                                return;
                            }
                            PopupWindow popupWindow = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                            if (popupWindow == null || !popupWindow.isShowing()) {
                                LivePlayActivity livePlayActivity2 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                                livePlayActivity2.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.setVisibility(8);
                                LinearLayout linearLayout = livePlayActivity2.f2978O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
                                if (linearLayout == null || linearLayout.getVisibility() != 0) {
                                    livePlayActivity2.f2993O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.setVisibility(8);
                                    livePlayActivity2.f2992O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.setVisibility(8);
                                    livePlayActivity2.f2990O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.setVisibility(8);
                                } else {
                                    livePlayActivity2.f2993O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.setVisibility(0);
                                    livePlayActivity2.f2992O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.setVisibility(livePlayActivity2.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.getVisibility() == 0 ? 0 : 8);
                                    livePlayActivity2.f2990O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.setVisibility(0);
                                }
                            }
                        }
                    });
                    this.f3075O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setOnClickListener(this);
                    this.f3074O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setOnClickListener(this);
                    this.f3091O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.setOnClickListener(this);
                    this.f3102O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo.setOnClickListener(this);
                    this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.setOnKeyListener(this);
                    if (C0016.f9 <= 0) {
                    }
                    iM552 = C0017.m657("ۣۨۤ");
                    break;
                case 1748803:
                    Hawk.put(str15, arrayList2);
                    str5 = "ۣۧۧ";
                    iM552 = C0015.m552(str5);
                    break;
                case 1749695:
                    this.f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setAdapter(this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0);
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo();
                    ArrayList arrayList3 = new ArrayList();
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.getClass();
                    strM697 = C0017.m697(f7short, 0, 18, 1077);
                    arrayList = (ArrayList) Hawk.get(strM697, arrayList3);
                    if (C0017.f10 <= 0) {
                        arrayList2 = arrayList;
                        str15 = strM697;
                        iM552 = C0017.m657("ۢۨۥ");
                    } else {
                        str6 = "ۦۧۡ";
                        arrayList2 = arrayList;
                        str15 = strM697;
                        iM552 = C0014.m221(str6);
                    }
                    break;
                case 1749855:
                    this.f3090O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo = new O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00(livePlayActivity);
                    if (C0013.f2 % (C0016.f9 % (-3797)) >= 0) {
                        C0014.f3 = 68;
                        iM552 = C0016.m643("۟۠ۡ");
                    } else {
                        str2 = "ۣۨۨ";
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1749856:
                    this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o();
                    if (C0017.f10 * (C0016.f9 % 2672) <= 0) {
                        C0016.f9 = 44;
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2;
                        str5 = "ۢۨۨ";
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
                    } else {
                        str5 = "ۨۤۡ";
                    }
                    iM552 = C0015.m552(str5);
                    break;
                case 1749858:
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2.f1158O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = -1;
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2.f1156O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = livePlayActivity;
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2.setHasStableIds(true);
                    this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2;
                    this.f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.setAdapter(o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2);
                    this.f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.addOnScrollListener(new O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(this));
                    if ((C0017.f10 ^ (C0013.f2 / 4927)) <= 0) {
                        C0015.f6 = 89;
                        iM552 = C0017.m657("ۢۨۦ");
                    } else {
                        str9 = "ۤۦۥ";
                        o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo2;
                        o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo2 = o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                        iM552 = C0015.m552(str9);
                    }
                    break;
                case 1750540:
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.setTouchable(true);
                    if (!this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.isShowing()) {
                        str12 = "۟ۨۧ";
                        iM552 = C0013.m152(str12);
                    } else if ((C0015.f6 | (C0016.f9 ^ TbsCommonCode.DOWNLOAD_FLOW_CANCEL)) >= 0) {
                        C0014.f3 = 28;
                        str10 = "ۡۢۦ";
                        iM552 = C0015.m552(str10);
                    } else {
                        iM552 = (C0013.f2 / C0017.f10) + 1748771;
                    }
                    break;
                case 1750624:
                    this.f3087O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0 = (TextView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.epgText);
                    this.f3088O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O = (TextView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.epgTime);
                    this.f3075O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1355O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0);
                    this.f3074O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1352O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO);
                    this.f3077O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1347O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    this.f3085O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1366O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0);
                    str2 = "ۣۤۤ";
                    iM552 = C0016.m643(str2);
                    break;
                case 1750815:
                    this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.setOnKeyListener(this);
                    this.f3091O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.setOnKeyListener(this);
                    this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.setOnFocusChangeListener(this);
                    this.f3091O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.setOnFocusChangeListener(this);
                    i = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o.f1438O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    layoutParams2 = this.f3078O000000oooOoo00ooo0O0000000o00O0Oooo0OOO.getLayoutParams();
                    o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2;
                    str4 = "۟۠ۡ";
                    o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2 = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                    layoutParams3 = layoutParams2;
                    iM552 = C0017.m657(str4);
                    break;
                case 1750819:
                    break;
                case 1751495:
                    layoutParams4.height = i;
                    this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.setLayoutParams(layoutParams4);
                    ViewGroup.LayoutParams layoutParams8 = this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.getLayoutParams();
                    layoutParams8.height = i;
                    this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.setLayoutParams(layoutParams8);
                    ViewGroup.LayoutParams layoutParams9 = this.f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.getLayoutParams();
                    if (C0015.f6 - (C0017.f10 - 7949) <= 0) {
                        C0017.m696();
                        str = "ۣۧۧ";
                    } else {
                        str = "۟ۥ۠";
                    }
                    layoutParams5 = layoutParams9;
                    iM552 = C0016.m643(str);
                    break;
                case 1751651:
                    PopupWindow popupWindow = new PopupWindow(this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o, -1, -1);
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = popupWindow;
                    popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.setFocusable(true);
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.setOutsideTouchable(true);
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.setClippingEnabled(false);
                    if (C0015.f6 % (C0013.f2 ^ 1790) >= 0) {
                        C0013.f2 = 89;
                        iM552 = C0016.m643("ۤۦۥ");
                    } else {
                        iM552 = C0014.m221("ۣ۟ۨ");
                    }
                    break;
                case 1751652:
                    if (this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0 == null) {
                        O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO2 = new O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO();
                        o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO2.setHasStableIds(true);
                        o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO = o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO2;
                        iM552 = (C0016.f9 * C0016.f9) ^ 1596639;
                    } else if (C0013.f2 * (C0016.f9 / (-8952)) == 0) {
                        str11 = "ۨۢ۠";
                        iM552 = C0016.m643(str11);
                    } else {
                        str13 = "ۣۢ۠";
                        iM552 = C0016.m643(str13);
                    }
                    break;
                case 1751653:
                    this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = (CustomRecyclerView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mChannelGridView);
                    this.f3075O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mDivRight);
                    this.f3074O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mDivLeft);
                    this.f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = (CustomRecyclerView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mEpgDateGridView);
                    this.f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = (CustomRecyclerView) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mEpgInfoGridView);
                    this.f3077O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = (LinearLayout) this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.findViewById(R.id.mShortcutsMenuLayout);
                    iM552 = C0015.m552("۟ۨ۠");
                    break;
                case 1751715:
                    this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.setOnItemClickListener(new O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(this));
                    calendar = Calendar.getInstance();
                    calendar.set(11, 23);
                    calendar.set(12, 59);
                    calendar.set(13, 59);
                    calendar.set(14, 999);
                    if (C0017.f10 > 0) {
                        str14 = "ۧۥ۟";
                        calendar2 = calendar;
                        iM552 = C0013.m152(str14);
                    } else {
                        C0016.f9 = 86;
                        str7 = "ۡۧ";
                        calendar2 = calendar;
                        iM552 = C0016.m643(str7);
                    }
                    break;
                case 1753445:
                    this.f3109O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo = new O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo(this, 3);
                    this.f3110O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 = new O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo(this, 4);
                    this.f3111O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000 = new O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo(this, 5);
                    this.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = livePlayActivity;
                    o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo) new ViewModelProvider(livePlayActivity).get(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.class);
                    this.f3103O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o = o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 90;
                        str9 = "ۨۧۦ";
                        o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo2 = o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                        iM552 = C0015.m552(str9);
                    } else {
                        o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo2 = o000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                        iM552 = (C0017.f10 * C0015.f6) + 692633;
                    }
                    break;
                case 1753450:
                    if (C0013.f2 * (C0016.f9 / (-8952)) == 0) {
                        str13 = "ۣۢ۠";
                        iM552 = C0016.m643(str13);
                    } else {
                        str11 = "ۨۢ۠";
                        iM552 = C0016.m643(str11);
                    }
                    break;
                case 1753546:
                    this.f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.addOnScrollListener(new O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0(this));
                    this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.setOnItemClickListener(new O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(this));
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO();
                    o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO.setHasStableIds(true);
                    this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO = o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;
                    this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.setAdapter(o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO);
                    if (C0013.m114() > 0) {
                        str5 = "ۧۧۦ";
                        iM552 = C0015.m552(str5);
                    } else {
                        str3 = "۠ۨ۠";
                        iM552 = C0013.m152(str3);
                    }
                    break;
                case 1753664:
                    if (arrayList2.isEmpty()) {
                        arrayList2.add(0, ShortcutsMenuItem.MENU);
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        if (C0017.m696() <= 0) {
                            C0017.m696();
                            iM552 = C0017.m657("ۣۤۤ");
                        } else {
                            iM552 = C0015.m552("ۡۥۧ");
                        }
                    } else if (C0017.f10 + (C0014.f3 - 6013) >= 0) {
                        C0017.f10 = 24;
                        iM552 = C0016.m643("ۥۣ۠");
                    } else {
                        str11 = "ۣۧۧ";
                        iM552 = C0016.m643(str11);
                    }
                    break;
                case 1754507:
                    O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO3 = this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0;
                    o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO3.getClass();
                    ArrayList arrayList4 = O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO.f1290O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    arrayList4.clear();
                    arrayList4.addAll(arrayList2);
                    o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO3.notifyDataSetChanged();
                    iM552 = C0015.m552("ۦۣۧ");
                    break;
                case 1754561:
                    this.f3100O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 = calendar2.getTimeInMillis() / 1000;
                    if (this.f3090O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo != null) {
                        str10 = "ۣۨۨ";
                        iM552 = C0015.m552(str10);
                    } else if ((C0013.f2 | C0014.f3 | (-3872)) < 0) {
                        str7 = "ۢۨۥ";
                        calendar = calendar2;
                        calendar2 = calendar;
                        iM552 = C0016.m643(str7);
                    } else {
                        iM552 = C0015.m552("ۡۥۧ");
                    }
                    break;
                case 1754630:
                    this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.addOnScrollListener(new O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO(this));
                    this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.setOnItemClickListener(new O000O00oOo0OO000Oo00o0oo0OO0oO000Oo0OOO0.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo(this, 9));
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0();
                    o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1.f1135O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = new ArrayList();
                    o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1.setHasStableIds(true);
                    this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1;
                    o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1;
                    iM552 = C0013.m152("ۡ۠ۦ");
                    break;
                case 1755493:
                    this.f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.setAdapter(this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000);
                    o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    ArrayList arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O();
                    ArrayList arrayList5 = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.f1163O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    arrayList5.clear();
                    arrayList5.addAll(arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O);
                    if ((C0017.f10 ^ (C0016.f9 / 6552)) <= 0) {
                        C0014.m223();
                        o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2 = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                        iM552 = C0017.m657("ۣۣ۟");
                    } else {
                        layoutParams2 = layoutParams3;
                        str4 = "ۣ۠۠";
                        o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2 = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                        layoutParams3 = layoutParams2;
                        iM552 = C0017.m657(str4);
                    }
                    break;
                case 1755529:
                    str10 = "ۣۨۨ";
                    iM552 = C0015.m552(str10);
                    break;
                case 1755561:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.f1147O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = new TextView(livePlayActivity);
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 41;
                        str6 = "ۣ۟ۨ";
                        arrayList = arrayList2;
                        strM697 = str15;
                        arrayList2 = arrayList;
                        str15 = strM697;
                        iM552 = C0014.m221(str6);
                    } else {
                        iM552 = (C0017.f10 * C0013.f2) + 2071253;
                    }
                    break;
                case 1755591:
                    if (C0017.f10 + (C0014.f3 - 6013) >= 0) {
                        C0017.f10 = 24;
                        iM552 = C0016.m643("ۥۣ۠");
                    } else {
                        str11 = "ۣۧۧ";
                        iM552 = C0016.m643(str11);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x004a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:106:0x0040 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:107:0x006c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0077 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0010. Please report as an issue. */
    public static void O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00, int i) {
        String str;
        String str2;
        int i2;
        int i3;
        String str3;
        String str4;
        String str5;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
        String str6;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = null;
        Integer num = null;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        int iM657 = C0017.m657("ۦۥ۠");
        while (true) {
            switch (iM657) {
                case 56351:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000.post(o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO);
                    if (C0015.f6 < 0) {
                        str4 = "ۨۡۦ";
                        iM657 = C0017.m657(str4);
                    } else {
                        C0015.m553();
                        str2 = "ۢۦۦ";
                        iM657 = C0014.m221(str2);
                    }
                    break;
                case 1748644:
                    if (i4 != -1) {
                        iM657 = C0015.m553() >= 0 ? C0014.m221("ۧۨۢ") : (C0017.f10 | C0017.f10) + 1750919;
                    } else if (C0016.m649() >= 0) {
                        C0016.m649();
                        str4 = "ۤۡۧ";
                        iM657 = C0017.m657(str4);
                    } else {
                        iM657 = C0017.m657("ۢۦۦ");
                    }
                    break;
                case 1748897:
                    num = 0;
                    iM657 = (C0017.f10 - C0013.f2) + 1747429;
                    break;
                case 1749727:
                    i6 = f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo;
                    if (C0015.f6 - (C0017.f10 ^ 3536) >= 0) {
                        str3 = "ۤۢۧ";
                        i3 = i4;
                        i4 = i3;
                        iM657 = C0016.m643(str3);
                    } else {
                        iM657 = (C0016.f9 / C0017.f10) ^ 1753415;
                    }
                    break;
                case 1749794:
                    i2 = f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;
                    if (C0013.f2 - (C0017.f10 ^ (-3039)) > 0) {
                        i7 = i2;
                        iM657 = C0016.m643("ۣۧۡ");
                    } else {
                        str5 = "ۨ۟ۥ";
                        i7 = i2;
                        iM657 = C0014.m221(str5);
                    }
                    break;
                case 1749851:
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                        iM657 = C0014.m221("ۦۣۡ");
                    } else {
                        iM657 = (C0013.f2 * C0013.f2) ^ 1612901;
                    }
                    break;
                case 1750632:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO();
                    iM657 = C0013.m152("ۧ۟ۡ");
                    break;
                case 1751531:
                    if (C0015.f6 + (C0014.f3 / 4851) >= 0) {
                        str6 = "ۧۤۡ";
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        iM657 = C0016.m643(str6);
                    } else {
                        iM657 = (C0017.f10 - C0014.f3) ^ 56605;
                    }
                    break;
                case 1751592:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.notifyItemChanged(i7, num);
                    if (C0014.f3 * (C0016.f9 + 9193) <= 0) {
                        C0014.f3 = 93;
                        iM657 = C0013.m152("ۧ۟ۡ");
                    } else {
                        iM657 = (C0013.f2 * C0015.f6) - 248999;
                    }
                    break;
                case 1751593:
                    i3 = f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;
                    if (C0013.f2 >= 0) {
                        C0017.m696();
                        i4 = i3;
                        iM657 = C0013.m152("ۡ۠");
                    } else {
                        str3 = "ۣۨ۟";
                        i4 = i3;
                        iM657 = C0016.m643(str3);
                    }
                    break;
                case 1751740:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.notifyItemChanged(i4, num);
                    if (C0015.f6 - (C0017.f10 % (-7578)) < 0) {
                        str2 = "ۢۦۦ";
                        iM657 = C0014.m221(str2);
                    } else {
                        C0017.m696();
                        str = "ۢۤۡ";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1753415:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(i5, i6, i, false, false);
                    if (C0015.m553() < 0) {
                        str2 = "ۣۢۧ";
                        iM657 = C0014.m221(str2);
                    } else {
                        C0014.m223();
                        i2 = i7;
                        i7 = i2;
                        iM657 = C0016.m643("ۣۧۡ");
                    }
                    break;
                case 1753601:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                    if (C0015.f6 >= 0) {
                        C0016.m649();
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        iM657 = C0014.m221("ۦۥ۠");
                    } else {
                        str6 = "ۧۨۢ";
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        iM657 = C0016.m643(str6);
                    }
                    break;
                case 1754377:
                    break;
                case 1754441:
                    if (i7 != -1) {
                        str = "ۤۢۦ";
                        iM657 = C0017.m657(str);
                    } else if (C0015.f6 + (C0014.f3 / 4851) >= 0) {
                        str6 = "ۧۤۡ";
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        iM657 = C0016.m643(str6);
                    } else {
                        iM657 = (C0017.f10 - C0014.f3) ^ 56605;
                    }
                    break;
                case 1754657:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.getClass();
                    str5 = "ۤۢۧ";
                    i2 = i7;
                    i7 = i2;
                    iM657 = C0014.m221(str5);
                    break;
                case 1755340:
                    f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = i;
                    if (C0016.f9 / (C0014.f3 | 5514) != 0) {
                        C0015.m553();
                        iM657 = C0016.m643("ۣۨ۟");
                    } else {
                        str4 = "ۡۨۨ";
                        iM657 = C0017.m657(str4);
                    }
                    break;
                case 1755342:
                    if (C0016.m649() >= 0) {
                        C0016.m649();
                        str4 = "ۤۡۧ";
                        iM657 = C0017.m657(str4);
                    } else {
                        iM657 = C0017.m657("ۢۦۦ");
                    }
                    break;
                case 1755405:
                    i5 = f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                    iM657 = C0013.m152(C0017.f10 <= 0 ? "ۨۡۦ" : "ۢۤۡ");
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x0117 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x007e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:140:0x01c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x01b7 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000c. Please report as an issue. */
    public static void O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00, int i) {
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int iM657 = C0017.m657("ۤۡۦ");
        ArrayList arrayList = null;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            switch (iM657) {
                case 56413:
                    f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;
                    str6 = "ۧۦ۠";
                    iM657 = C0014.m221(str6);
                    break;
                case 56444:
                    if (i3 != -1) {
                        if (C0017.f10 * C0016.f9 * 3817 <= 0) {
                            C0017.m696();
                            iM657 = C0016.m643("ۣۢ۟");
                        } else {
                            str3 = "ۢۦ۠";
                            iM657 = C0016.m643(str3);
                        }
                    } else if (C0016.f9 % (C0013.f2 % 9973) <= 0) {
                        C0017.f10 = 2;
                        str5 = "ۨۨۨ";
                        iM657 = C0017.m657(str5);
                    } else {
                        iM657 = (C0017.f10 ^ C0014.f3) ^ 1749977;
                    }
                    break;
                case 56482:
                    if (C0014.f3 * (C0014.f3 / 4536) != 0) {
                        C0013.f2 = 40;
                        iM657 = C0015.m552("ۣۣ۠");
                    } else {
                        iM657 = C0013.m152("ۡ۠ۢ");
                    }
                    break;
                case 1746757:
                    f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = 0;
                    if (C0017.m696() <= 0) {
                    }
                    iM657 = C0015.m552("ۣۥۧ");
                    break;
                case 1746787:
                    ArrayList arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(i);
                    if (C0015.f6 % (C0015.f6 % 3996) != 0) {
                        C0016.f9 = 65;
                        iM657 = C0016.m643("۟ۢۦ");
                        arrayList = arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    } else {
                        iM657 = 1753604 + (C0016.f9 / C0015.f6);
                        arrayList = arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    }
                    break;
                case 1747866:
                    iM657 = (C0013.f2 - C0013.f2) + 1751561;
                    break;
                case 1747902:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O00000OOoOOO00O00o0ooooooooO000ooooO0000(O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo(i, f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo), O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(i, f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo));
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 81;
                        str = "ۦۥ۠";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = C0016.f9 + C0014.f3 + 1749774;
                    }
                    break;
                case 1748643:
                case 1750656:
                    str5 = "۠ۧۥ";
                    iM657 = C0017.m657(str5);
                    break;
                case 1748647:
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        str3 = "ۦۧ";
                        iM657 = C0016.m643(str3);
                    } else {
                        iM657 = (C0014.f3 / C0016.f9) ^ 1755552;
                    }
                    break;
                case 1749574:
                    if (i == f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo) {
                        if (C0016.f9 <= 0) {
                            C0016.f9 = 25;
                            iM657 = C0017.m657("ۣۨۧ");
                        } else {
                            iM657 = (C0016.f9 / C0016.f9) + 1749577;
                        }
                    } else if (C0016.f9 <= 0) {
                        C0015.m553();
                        str3 = "ۦۧ";
                        iM657 = C0016.m643(str3);
                    } else {
                        iM657 = (C0014.f3 / C0016.f9) ^ 1755552;
                    }
                    break;
                case 1749578:
                    i2 = f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;
                    if (C0016.f9 > 0) {
                        iM657 = C0014.m221("ۥۢ۠");
                    } else {
                        str2 = "ۤ۠";
                        iM657 = C0016.m643(str2);
                    }
                    break;
                case 1749638:
                    if (C0015.f6 >= 0) {
                        str4 = "۟۠۠";
                        iM657 = C0014.m221(str4);
                    } else {
                        iM657 = (C0016.f9 * C0017.f10) - 306469;
                    }
                    break;
                case 1749727:
                    f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo;
                    iM657 = C0013.f2 % (C0015.f6 + 3018) >= 0 ? C0016.m643("ۦۥۣ") : C0016.m643("ۥۧ");
                    break;
                case 1749788:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, i3 - 4));
                    if (C0015.f6 * C0014.f3 * 440 >= 0) {
                        iM657 = C0016.m643("۠ۦ۠");
                    } else {
                        str6 = "ۢۤۡ";
                        iM657 = C0014.m221(str6);
                    }
                    break;
                case 1750725:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(0);
                    if (C0016.f9 / (C0017.f10 % (-3484)) != 0) {
                        str6 = "ۢۤۡ";
                        iM657 = C0014.m221(str6);
                    } else {
                        iM657 = C0013.m152("ۤۡۥ");
                    }
                    break;
                case 1750779:
                    break;
                case 1750818:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, i2 - 4));
                    if (C0015.f6 * (C0013.f2 - 8871) <= 0) {
                    }
                    iM657 = C0017.m657("ۣ۠");
                    break;
                case 1751560:
                    f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = -1;
                    if ((C0016.f9 | (C0016.f9 + 7234)) > 0) {
                        iM657 = C0016.m643("۠ۧۥ");
                    }
                    break;
                case 1751561:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.getClass();
                    if (C0015.f6 / (C0017.f10 * (-4019)) != 0) {
                        C0014.m223();
                        iM657 = C0013.m152("ۡ۠ۦ");
                    } else {
                        iM657 = (C0016.f9 - C0015.f6) + 1745570;
                    }
                    break;
                case 1752547:
                    if (i2 != -1) {
                        if ((C0015.f6 | (C0017.f10 + 711)) >= 0) {
                            C0016.f9 = 44;
                            iM657 = C0014.m221("ۥۢ۠");
                        } else {
                            iM657 = (C0015.f6 - C0015.f6) + 1750818;
                        }
                    } else if (C0015.f6 >= 0) {
                        str4 = "۟۠۠";
                        iM657 = C0014.m221(str4);
                    } else {
                        iM657 = (C0016.f9 * C0017.f10) - 306469;
                    }
                    break;
                case 1753601:
                    if (C0016.f9 % (C0013.f2 % 9973) <= 0) {
                        C0017.f10 = 2;
                        str5 = "ۨۨۨ";
                        iM657 = C0017.m657(str5);
                    } else {
                        iM657 = (C0017.f10 ^ C0014.f3) ^ 1749977;
                    }
                    break;
                case 1753604:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(arrayList);
                    if (C0017.m696() > 0) {
                        str4 = "ۣۢ۟";
                        iM657 = C0014.m221(str4);
                    } else {
                        C0013.f2 = 47;
                        iM657 = C0016.m643("۠ۧۥ");
                    }
                    break;
                case 1754593:
                    i3 = f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo;
                    if (C0016.f9 / (C0017.f10 | 4112) != 0) {
                        C0016.f9 = 75;
                        iM657 = C0015.m552("ۤۡۦ");
                    } else {
                        str = "ۤ۠";
                        iM657 = C0016.m643(str);
                    }
                    break;
                case 1755553:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(0);
                    if (C0016.f9 <= 0) {
                        iM657 = C0014.m221("ۢۦ۠");
                    } else {
                        str2 = "۟ۡۧ";
                        iM657 = C0016.m643(str2);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x00a7 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    public static void O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00, TextView textView) {
        TextUtils.TruncateAt truncateAt;
        String str;
        String str2;
        String str3;
        int iM643 = C0016.m643("ۣۣۡ");
        TextUtils.TruncateAt truncateAt2 = null;
        TextUtils.TruncateAt ellipsize = null;
        while (true) {
            switch (iM643) {
                case 56290:
                    if (ellipsize != truncateAt2) {
                        iM643 = C0016.m643("ۤ۟ۧ");
                    } else if ((C0015.f6 ^ (C0014.f3 ^ 8673)) >= 0) {
                        C0017.f10 = 76;
                        iM643 = C0013.m152("۟ۧۧ");
                    } else {
                        iM643 = (C0015.f6 % C0017.f10) + 1749452;
                    }
                    break;
                case 56352:
                    if (C0014.m223() <= 0) {
                        C0013.m114();
                        str3 = "ۧۢۦ";
                        iM643 = C0013.m152(str3);
                    } else {
                        iM643 = (C0017.f10 | C0013.f2) + 1748874;
                    }
                    break;
                case 1748677:
                    break;
                case 1748737:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.getClass();
                    iM643 = C0017.f10 % (C0016.f9 ^ 1404) <= 0 ? C0015.m552("ۡۡۥ") : (C0014.f3 | C0016.f9) ^ 1753683;
                    break;
                case 1749634:
                    truncateAt = TextUtils.TruncateAt.MARQUEE;
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        iM643 = C0016.m643("ۣۣۡ");
                        truncateAt2 = truncateAt;
                    } else {
                        str = "۟ۡ";
                        iM643 = C0017.m657(str);
                        truncateAt2 = truncateAt;
                    }
                    break;
                case 1751500:
                    textView.setEllipsize(truncateAt2);
                    if ((C0015.f6 | (C0015.f6 ^ (-7487))) >= 0) {
                        C0016.f9 = 23;
                        str2 = "ۤ۟ۧ";
                    } else {
                        str2 = "ۡۡۥ";
                    }
                    iM643 = C0016.m643(str2);
                    break;
                case 1751651:
                    if ((C0015.f6 ^ (C0014.f3 ^ 8673)) >= 0) {
                        C0017.f10 = 76;
                        iM643 = C0013.m152("۟ۧۧ");
                    } else {
                        iM643 = (C0015.f6 % C0017.f10) + 1749452;
                    }
                    break;
                case 1753576:
                    ellipsize = textView.getEllipsize();
                    if (C0016.f9 / (C0013.f2 + 3813) == 0) {
                        str3 = "ۢۡۡ";
                        iM643 = C0013.m152(str3);
                    } else {
                        str = "ۢۡۡ";
                        truncateAt = truncateAt2;
                        iM643 = C0017.m657(str);
                        truncateAt2 = truncateAt;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:81:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    public static void O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00, View view, boolean z) {
        String str;
        String str2;
        String str3;
        int iM552 = C0015.m552("ۡۨۥ");
        ColorDrawable colorDrawable = null;
        Drawable drawable = null;
        Drawable drawable2 = null;
        while (true) {
            switch (iM552) {
                case 56293:
                    iM552 = C0015.f6 * (C0014.f3 * (-516)) <= 0 ? C0016.m643("ۥۥ۠") : C0013.f2 + C0016.f9 + 1752594;
                    break;
                case 56476:
                    if (view.getBackground() != drawable2) {
                        if ((C0014.f3 ^ (C0017.f10 | (-7702))) >= 0) {
                            C0016.m649();
                            iM552 = C0013.m152("ۣ۟۟");
                        } else {
                            str3 = "ۡۥۤ";
                            iM552 = C0016.m643(str3);
                        }
                    } else if ((C0015.f6 ^ (C0014.f3 / (-6023))) >= 0) {
                        str2 = "۟ۦ۠";
                        iM552 = C0017.m657(str2);
                    } else {
                        iM552 = (C0017.f10 / C0015.f6) ^ (-1752740);
                    }
                    break;
                case 56576:
                case 1752642:
                    iM552 = C0014.f3 <= 0 ? C0014.m221("ۥ۟ۥ") : C0014.m221("ۥۡ");
                    break;
                case 1746691:
                    if ((C0015.f6 ^ (C0014.f3 / (-6023))) >= 0) {
                        str2 = "۟ۦ۠";
                        iM552 = C0017.m657(str2);
                    } else {
                        iM552 = (C0017.f10 / C0015.f6) ^ (-1752740);
                    }
                    break;
                case 1748800:
                    view.setBackground(drawable2);
                    if (C0016.f9 - (C0017.f10 + 9578) >= 0) {
                        C0017.f10 = 74;
                        iM552 = C0013.m152("ۡۨۥ");
                    } else {
                        str = "ۥۨۦ";
                        iM552 = C0016.m643(str);
                    }
                    break;
                case 1748894:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.getClass();
                    if (C0017.f10 <= 0) {
                        C0016.f9 = 95;
                        str = "ۧۨۤ";
                        iM552 = C0016.m643(str);
                    } else {
                        iM552 = (C0015.f6 - C0015.f6) + 1755437;
                    }
                    break;
                case 1749856:
                    iM552 = (C0013.f2 * C0015.f6) ^ 1971846;
                    break;
                case 1752614:
                    drawable = LivePlayActivity.f2964O0000OooO000O0OO0OO0O0oO00OoOOo0Oo0O000O;
                    if (C0017.f10 * (C0017.f10 / 6206) != 0) {
                        C0013.f2 = 3;
                        iM552 = C0013.m152("ۧۥۢ");
                    } else {
                        str = "ۧۨۤ";
                        iM552 = C0016.m643(str);
                    }
                    break;
                case 1752640:
                    colorDrawable = LivePlayActivity.f2965O0000OooO00Ooo00ooOoOO0O000o0oOo0o0o0OoO;
                    iM552 = C0014.f3 <= 0 ? C0015.m552("ۨۨ") : C0016.f9 + C0017.f10 + 1753301;
                    break;
                case 1752739:
                    break;
                case 1754564:
                    if (C0013.f2 + (C0017.f10 / 635) >= 0) {
                        C0016.m649();
                        drawable2 = colorDrawable;
                        iM552 = C0013.m152("ۥۥۢ");
                    } else {
                        str2 = "ۥۡ";
                        drawable2 = colorDrawable;
                        iM552 = C0017.m657(str2);
                    }
                    break;
                case 1754592:
                    if (C0015.f6 / (C0017.f10 * 938) != 0) {
                        C0016.f9 = 56;
                        iM552 = C0017.m657("ۦۤۨ");
                    } else {
                        iM552 = (C0013.f2 | C0015.f6) + 1749151;
                    }
                    break;
                case 1754659:
                    if (C0015.m553() >= 0) {
                    }
                    str3 = "۟ۤ";
                    drawable2 = drawable;
                    iM552 = C0016.m643(str3);
                    break;
                case 1755437:
                    if (z) {
                        iM552 = C0013.f2 * (C0013.f2 + 9830) >= 0 ? C0016.m643("ۨۢۧ") : (C0015.f6 / C0013.f2) ^ 1752615;
                    } else {
                        iM552 = (C0013.f2 * C0015.f6) ^ 1971846;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:31:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:33:0x0072 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    public static void O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00, TextView textView, int i) {
        String str;
        int iM221 = C0014.m221("ۦۣۤ");
        while (true) {
            switch (iM221) {
                case 56536:
                    if (C0015.f6 * (C0014.f3 % 5928) >= 0) {
                        str = "ۦۧۡ";
                        iM221 = C0013.m152(str);
                    } else {
                        iM221 = C0016.f9 + C0014.f3 + 1752568;
                    }
                    break;
                case 1750661:
                    break;
                case 1751590:
                    textView.setTextColor(i);
                    iM221 = C0016.f9 + C0017.f10 + 1749398;
                    break;
                case 1753573:
                    o00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.getClass();
                    iM221 = C0017.f10 + C0015.f6 + 1755483;
                    break;
                case 1753662:
                    if (C0014.m223() <= 0) {
                        C0016.f9 = 60;
                        iM221 = C0013.m152("ۣ۟ۨ");
                    } else {
                        str = "ۣۣۥ";
                        iM221 = C0013.m152(str);
                    }
                    break;
                case 1755529:
                    if (textView.getCurrentTextColor() != i) {
                        if (C0015.f6 + (C0017.f10 | 3290) <= 0) {
                            C0014.m223();
                            iM221 = C0014.m221("ۦۧ۟");
                        } else {
                            iM221 = (C0014.f3 - C0013.f2) ^ 1751451;
                        }
                    } else if (C0014.m223() <= 0) {
                        C0016.f9 = 60;
                        iM221 = C0013.m152("ۣ۟ۨ");
                    } else {
                        str = "ۣۣۥ";
                        iM221 = C0013.m152(str);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:135:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x0076 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0061  */
    /* JADX WARN: Code duplicated, block: B:21:0x006d  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0014. Please report as an issue. */
    public static ArrayList O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O() {
        SimpleDateFormat simpleDateFormat;
        String str;
        String str2;
        String str3;
        Date time;
        String str4;
        String str5;
        String str6;
        String str7;
        int iM152 = C0013.m152("ۨۡ۟");
        ArrayList arrayList = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = null;
        Calendar calendar = null;
        Date date = null;
        SimpleDateFormat simpleDateFormat2 = null;
        SimpleDateFormat simpleDateFormat3 = null;
        Locale locale = null;
        int i = 0;
        while (true) {
            switch (iM152) {
                case 56322:
                    str2 = "ۧ۠ۨ";
                    iM152 = C0017.m657(str2);
                    break;
                case 56507:
                    if (i != 7) {
                        str5 = "ۤۧۨ";
                        iM152 = C0017.m657(str5);
                    } else {
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f957O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = C0016.m627(f7short, 27, 2, 1776);
                        str6 = "ۢۨۦ";
                        iM152 = C0016.m643(str6);
                    }
                    break;
                case 1746689:
                    if (i == 6) {
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f957O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = C0017.m697(f7short, 25, 2, 2672);
                        iM152 = C0015.m552("ۧۨۦ");
                    } else if (C0017.m696() <= 0) {
                        C0014.m223();
                        str5 = "۠ۦ۠";
                        iM152 = C0017.m657(str5);
                    } else {
                        iM152 = C0017.f10 + C0014.f3 + 55123;
                    }
                    break;
                case 1746722:
                    iM152 = C0013.m152("ۨۤۢ");
                    break;
                case 1746847:
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = new O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f956O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = i;
                    if ((C0017.f10 | C0015.f6 | (-7436)) >= 0) {
                        C0016.f9 = 50;
                        iM152 = C0016.m643("ۣ۠ۥ");
                    } else {
                        iM152 = (C0013.f2 / C0016.f9) + 1746689;
                    }
                    break;
                case 1746912:
                    i++;
                    if ((C0013.f2 | (C0016.f9 / (-1301))) >= 0) {
                        C0013.f2 = 13;
                        iM152 = C0016.m643("ۤ۟ۥ");
                    } else {
                        str3 = "ۦ۠ۧ";
                        time = date;
                        iM152 = C0017.m657(str3);
                        date = time;
                    }
                    break;
                case 1747714:
                    calendar.setTime(new Date());
                    locale = Locale.SIMPLIFIED_CHINESE;
                    if ((C0014.f3 ^ (C0015.f6 * 3651)) >= 0) {
                        C0015.f6 = 11;
                        iM152 = C0016.m643("ۦۡ");
                    } else {
                        iM152 = C0016.m643("ۣ۠ۥ");
                    }
                    break;
                case 1747805:
                case 1750571:
                case 1751623:
                case 1755494:
                    iM152 = C0016.m649() >= 0 ? C0015.m552("ۡۨۥ") : (C0014.f3 - C0015.f6) ^ 1749810;
                    break;
                case 1747809:
                    calendar.add(5, -6);
                    iM152 = (C0015.f6 | (C0016.f9 ^ (-2144))) >= 0 ? C0013.m152("۠ۤۥ") : (C0013.f2 / C0014.f3) + 1752612;
                    break;
                case 1748643:
                    if (C0017.m696() <= 0) {
                        C0014.m223();
                        str5 = "۠ۦ۠";
                        iM152 = C0017.m657(str5);
                    } else {
                        iM152 = C0017.f10 + C0014.f3 + 55123;
                    }
                    break;
                case 1749578:
                    str5 = "ۤۧۨ";
                    iM152 = C0017.m657(str5);
                    break;
                case 1749856:
                    if ((C0013.f2 ^ (C0015.f6 / 4160)) >= 0) {
                        C0016.f9 = 50;
                        str3 = "ۦ۠ۧ";
                        time = date;
                        iM152 = C0017.m657(str3);
                        date = time;
                    } else {
                        iM152 = C0017.f10 + C0017.f10 + 1749981;
                    }
                    break;
                case 1750536:
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f958O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = simpleDateFormat2.format(date);
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f959O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = date;
                    if ((C0016.f9 | C0017.f10 | (-8206)) >= 0) {
                        C0013.m114();
                        iM152 = C0015.m552("ۣ۟۠");
                    } else {
                        iM152 = (C0016.f9 - C0017.f10) ^ (-1753312);
                    }
                    break;
                case 1750566:
                    if (C0016.f9 - (C0017.f10 % 7051) >= 0) {
                        C0014.m223();
                        str2 = "ۤ۟ۧ";
                        iM152 = C0017.m657(str2);
                    } else {
                        iM152 = (C0017.f10 % C0016.f9) + 1755019;
                    }
                    break;
                case 1750568:
                    simpleDateFormat3 = new SimpleDateFormat(C0014.m239(f7short, 18, 2, 2070), locale);
                    simpleDateFormat = new SimpleDateFormat(C0013.m171(f7short, 20, 5, 1508), locale);
                    if ((C0014.f3 ^ (C0016.f9 + 3099)) <= 0) {
                        iM152 = C0016.m643("ۣۡۦ");
                        simpleDateFormat2 = simpleDateFormat;
                    } else {
                        str = "۠ۤۥ";
                        iM152 = C0013.m152(str);
                        simpleDateFormat2 = simpleDateFormat;
                    }
                    break;
                case 1750595:
                case 1750600:
                    iM152 = (C0016.f9 | C0015.f6) + 1754924;
                    break;
                case 1751498:
                    break;
                case 1751749:
                    if (i == 8) {
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f957O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = C0017.m697(f7short, 29, 2, 491);
                        if (C0014.m223() <= 0) {
                            str6 = "ۨۡ۟";
                            iM152 = C0016.m643(str6);
                        } else {
                            iM152 = (C0013.f2 | C0014.f3) + 1747115;
                        }
                    } else {
                        str2 = "ۧ۠ۨ";
                        iM152 = C0017.m657(str2);
                    }
                    break;
                case 1752612:
                    if (C0013.m114() > 0) {
                        i = 0;
                        iM152 = C0014.m221("ۧ۠۠");
                    } else {
                        C0013.m114();
                        str4 = "ۣ۠ۡ";
                        i = 0;
                        iM152 = C0017.m657(str4);
                    }
                    break;
                case 1753453:
                    if (C0017.f10 <= 0) {
                        C0017.f10 = 63;
                        iM152 = C0014.m221("ۧ۠۠");
                    } else {
                        iM152 = (C0013.f2 | C0014.f3) + 1750988;
                    }
                    break;
                case 1753509:
                    arrayList.add(o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000);
                    calendar.add(5, 1);
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 57;
                        iM152 = C0015.m552("ۡ۠ۢ");
                    } else {
                        iM152 = C0017.f10 + C0015.f6 + 1746866;
                    }
                    break;
                case 1754377:
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 64;
                        str7 = "ۣۥ۠";
                    } else {
                        str7 = "ۤ۟ۥ";
                    }
                    iM152 = C0016.m643(str7);
                    break;
                case 1754407:
                    if (i >= 9) {
                        if (C0015.m553() >= 0) {
                            C0014.f3 = 64;
                            str7 = "ۣۥ۠";
                        } else {
                            str7 = "ۤ۟ۥ";
                        }
                        iM152 = C0016.m643(str7);
                    } else {
                        time = calendar.getTime();
                        str3 = "۟ۤۤ";
                        iM152 = C0017.m657(str3);
                        date = time;
                    }
                    break;
                case 1754415:
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f957O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = simpleDateFormat3.format(date);
                    str5 = "ۣ۟ۤ";
                    iM152 = C0017.m657(str5);
                    break;
                case 1754661:
                    if (C0015.f6 * C0014.f3 * 5349 <= 0) {
                        C0016.m649();
                        str = "۟ۦۧ";
                        simpleDateFormat = simpleDateFormat2;
                        iM152 = C0013.m152(str);
                        simpleDateFormat2 = simpleDateFormat;
                    } else {
                        iM152 = (C0016.f9 / C0017.f10) ^ 1747805;
                    }
                    break;
                case 1755398:
                    arrayList = new ArrayList();
                    calendar = Calendar.getInstance();
                    if (C0016.f9 / (C0013.f2 + 1268) != 0) {
                        C0013.f2 = 22;
                        iM152 = C0015.m552("ۥۣۤ");
                    } else {
                        str4 = "ۣ۠ۡ";
                        iM152 = C0017.m657(str4);
                    }
                    break;
                default:
                    break;
            }
            return arrayList;
        }
    }

    public static ArrayList O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(int i, int i2) {
        int iM221 = C0014.m221("۠۠۠");
        while (true) {
            switch (iM221) {
                case 1746820:
                    return O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(i, i2);
                case 1747680:
                    if (O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo(i, i2)) {
                        iM221 = (C0016.f9 * C0014.f3) ^ 1641858;
                    }
                    break;
                case 1750626:
                    if (C0014.m223() <= 0) {
                        iM221 = C0016.m643("۟ۥۢ");
                    } else {
                        iM221 = (C0015.f6 / C0017.f10) + 1747680;
                        continue;
                    }
                    break;
                case 1752491:
                    break;
                case 1753484:
                    return new ArrayList();
                default:
                    continue;
            }
            iM221 = (C0015.f6 - C0016.f9) ^ (-1745733);
        }
    }

    /* JADX WARN: Code duplicated, block: B:154:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0248 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:163:0x0240 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0010. Please report as an issue. */
    public static boolean O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo(int i, int i2) {
        String str;
        boolean z;
        String str2;
        String str3;
        String str4;
        String str5;
        ArrayList arrayList = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
        boolean z2 = false;
        boolean z3 = false;
        boolean z4 = false;
        int iM552 = C0015.m552("۠ۢۥ");
        while (true) {
            switch (iM552) {
                case 56416:
                    if (C0017.f10 + (C0017.f10 / 8624) <= 0) {
                        C0016.f9 = 5;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
                        iM552 = C0014.m221("ۤۢۡ");
                    } else {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
                        iM552 = C0015.m552("۠ۧۥ");
                    }
                    break;
                case 1746688:
                case 1749578:
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 88;
                        iM552 = C0016.m643("۟ۤۦ");
                    } else {
                        iM552 = (C0017.f10 / C0015.f6) + 1753570;
                    }
                    break;
                case 1746842:
                    break;
                case 1746913:
                    iM552 = (C0015.f6 | C0016.f9) + 1749219;
                    break;
                case 1747649:
                    str = "ۦۤۧ";
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    iM552 = C0017.m657(str);
                    break;
                case 1747747:
                    ArrayList arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(i);
                    if (C0013.f2 - (C0017.f10 * (-9711)) <= 0) {
                        C0013.m114();
                        iM552 = C0016.m643("ۢ۠ۡ");
                        arrayList = arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    } else {
                        iM552 = C0014.m221("ۡ۟ۥ");
                        arrayList = arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    }
                    break;
                case 1747778:
                    if (o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f930O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0) {
                        str4 = "ۨۢۥ";
                    } else if ((C0015.f6 | C0016.f9 | TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING) >= 0) {
                        C0015.f6 = 34;
                        str4 = "۟۟";
                    } else {
                        iM552 = (C0015.f6 | C0016.f9) + 1749224;
                    }
                    iM552 = C0017.m657(str4);
                    break;
                case 1747902:
                    if (o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 != null) {
                        if (C0016.f9 <= 0) {
                            C0013.f2 = 53;
                            iM552 = C0016.m643("ۡ۟ۥ");
                        } else {
                            iM552 = (C0016.f9 - C0013.f2) + 1751871;
                        }
                    } else if (C0016.m649() >= 0) {
                        C0017.f10 = 88;
                        iM552 = C0016.m643("۟ۤۦ");
                    } else {
                        iM552 = (C0017.f10 / C0015.f6) + 1753570;
                    }
                    break;
                case 1747931:
                    O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0) arrayList.get(i2);
                    if (C0014.m223() > 0) {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
                        str3 = "۠۟۠";
                        iM552 = C0016.m643(str3);
                    } else {
                        C0013.f2 = 21;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
                        iM552 = C0013.m152("ۡۥۦ");
                    }
                    break;
                case 1748615:
                    if (i == -1) {
                        iM552 = (C0015.f6 | C0016.f9) + 1749219;
                    } else if ((C0013.f2 ^ (C0017.f10 - 9677)) <= 0) {
                        iM552 = C0016.m643("ۣۣۨ");
                    } else {
                        z = z4;
                        iM552 = C0014.m221("ۨ۟ۡ");
                        z4 = z;
                    }
                    break;
                case 1748678:
                    if ((C0015.f6 | C0016.f9 | TbsListener.ErrorCode.NONEEDDOWNLOAD_OTHER_PROCESS_DOWNLOADING) >= 0) {
                        C0015.f6 = 34;
                        str4 = "۟۟";
                        iM552 = C0017.m657(str4);
                    } else {
                        iM552 = (C0015.f6 | C0016.f9) + 1749224;
                    }
                    break;
                case 1748702:
                    if (C0015.m553() < 0) {
                        iM552 = C0016.m643("ۣۣ");
                    } else {
                        C0013.m114();
                        iM552 = C0017.m657("ۣ۠ۨ");
                    }
                    break;
                case 1748707:
                    z3 = true;
                    str3 = "ۢ۠ۡ";
                    iM552 = C0016.m643(str3);
                    break;
                case 1748801:
                    if (!((Boolean) Hawk.get(C0016.m627(f7short, 31, 4, 1365), Boolean.valueOf(z2))).booleanValue()) {
                        if (C0016.f9 <= 0) {
                            C0015.f6 = 64;
                            str3 = "۠۟۠";
                        } else {
                            str3 = "ۣ۠ۥ";
                        }
                        iM552 = C0016.m643(str3);
                    } else if (C0016.m649() >= 0) {
                        C0017.f10 = 88;
                        iM552 = C0016.m643("۟ۤۦ");
                    } else {
                        iM552 = (C0017.f10 / C0015.f6) + 1753570;
                    }
                    break;
                case 1748802:
                    if (arrayList.size() <= i2) {
                        iM552 = (C0015.f6 | C0016.f9) + 1749219;
                    } else if (C0017.f10 > 0) {
                        iM552 = C0017.m657("ۣ۠ۨ");
                    } else {
                        C0017.m696();
                        iM552 = C0015.m552("۠ۧۥ");
                    }
                    break;
                case 1748827:
                case 1751777:
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        iM552 = C0016.m643("ۥۦۨ");
                    } else {
                        iM552 = (C0014.f3 * C0015.f6) + 2183167;
                    }
                    break;
                case 1749603:
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 16;
                        z = z3;
                        iM552 = C0014.m221("ۨ۟ۡ");
                        z4 = z;
                    } else {
                        z4 = z3;
                        iM552 = (C0017.f10 | C0013.f2) + 1755599;
                    }
                    break;
                case 1749794:
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 41;
                        z4 = false;
                        iM552 = C0016.m643("۟۟۠");
                    } else {
                        z4 = false;
                        iM552 = (C0014.f3 / C0015.f6) + 1746842;
                    }
                    break;
                case 1750814:
                case 1752584:
                    if (C0017.f10 * (C0017.f10 | 9264) <= 0) {
                        C0017.f10 = 70;
                        str2 = "ۡۤۥ";
                        iM552 = C0016.m643(str2);
                    } else {
                        iM552 = C0014.m221("۠ۧۥ");
                    }
                    break;
                case 1751587:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        str5 = "ۣ۟ۤ";
                    } else {
                        str5 = "۠ۢۥ";
                    }
                    iM552 = C0013.m152(str5);
                    break;
                case 1751771:
                    boolean z5 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                    if (C0016.f9 <= 0) {
                        C0017.m696();
                        iM552 = C0017.m657("ۦۤ۟");
                        z2 = z5;
                    } else {
                        iM552 = 1748801 ^ (C0013.f2 / C0014.f3);
                        z2 = z5;
                    }
                    break;
                case 1752707:
                    if (TextUtils.isEmpty(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f913O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o)) {
                        if (C0016.m649() >= 0) {
                            C0017.f10 = 88;
                            iM552 = C0016.m643("۟ۤۦ");
                        } else {
                            iM552 = (C0017.f10 / C0015.f6) + 1753570;
                        }
                    } else if (C0015.f6 >= 0) {
                        C0016.m649();
                        iM552 = C0013.m152("ۣ۠ۥ");
                    } else {
                        iM552 = (C0014.f3 * C0013.f2) + 1973593;
                    }
                    break;
                case 1753569:
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 24;
                        iM552 = C0014.m221("ۣۨۡ");
                    } else {
                        str2 = "ۢۦۦ";
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1753577:
                    str2 = "ۣۣۨ";
                    iM552 = C0016.m643(str2);
                    break;
                case 1755338:
                    if (i2 == -1) {
                        iM552 = (C0015.f6 | C0016.f9) + 1749219;
                    } else if (C0013.m114() <= 0) {
                        C0015.f6 = 28;
                        iM552 = C0014.m221("۟ۤ۟");
                    } else {
                        iM552 = C0013.m152("ۡۥۦ");
                    }
                    break;
                case 1755435:
                    if (C0017.f10 > 0) {
                        str2 = "۟۟۠";
                        iM552 = C0016.m643(str2);
                    } else {
                        C0013.m114();
                        str = "ۦۤۧ";
                        iM552 = C0017.m657(str);
                    }
                    break;
                case 1755462:
                    if ((C0013.f2 ^ (C0017.f10 % 455)) < 0) {
                        str4 = "ۡۦ۠";
                        iM552 = C0017.m657(str4);
                    } else {
                        C0014.f3 = 26;
                        iM552 = C0016.m643("ۣۣ");
                    }
                    break;
                default:
                    break;
            }
            return z4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:28:0x0055 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    public static void O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo(View view, int i) {
        String str;
        int iM552 = C0015.m552("ۢۢ۠");
        while (true) {
            switch (iM552) {
                case 1749632:
                    break;
                case 1749664:
                    if (view.getVisibility() != i) {
                        str = "ۧۥۨ";
                    } else if (C0016.f9 * (C0015.f6 + 2239) <= 0) {
                        C0013.m114();
                        str = "ۤۤۦ";
                    } else {
                        iM552 = C0013.f2 + C0013.f2 + 1750420;
                    }
                    iM552 = C0017.m657(str);
                    break;
                case 1751780:
                    iM552 = C0016.m649() >= 0 ? C0017.m657("ۤۧ۟") : (C0015.f6 / C0014.f3) + 1749665;
                    break;
                case 1752704:
                    if (C0016.f9 * (C0015.f6 + 2239) <= 0) {
                        C0013.m114();
                        str = "ۤۤۦ";
                        iM552 = C0017.m657(str);
                    } else {
                        iM552 = C0013.f2 + C0013.f2 + 1750420;
                    }
                    break;
                case 1754570:
                    view.setVisibility(i);
                    iM552 = C0017.f10 + (C0017.f10 + 4019) <= 0 ? C0016.m643("ۤۨۨ") : (C0014.f3 - C0013.f2) + 1748675;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x056c  */
    /* JADX WARN: Code duplicated, block: B:133:0x057c  */
    /* JADX WARN: Code duplicated, block: B:291:0x0595 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:293:0x0585 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:301:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:304:0x0073 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x017d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:318:0x0170 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x04c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x050f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:342:0x04aa A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x02d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x02c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x053b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:360:0x052d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x051d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x0782 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x0775 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0042. Please report as an issue. */
    public final void O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(int i, int i2, int i3, int i4, int i5) {
        ArrayList arrayList;
        String str;
        String str2;
        StringBuilder sb;
        String strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
        String str3;
        String string;
        String str4;
        ArrayList arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
        String str5;
        int i6;
        String str6;
        String str7;
        String str8;
        int i7;
        int i8;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
        LivePlayActivity livePlayActivity;
        int i9;
        String str9;
        String strM239;
        Appoint appoint;
        long j;
        String str10;
        Appoint appoint2;
        long jCurrentTimeMillis;
        int groupIndex;
        int itemIndex;
        String str11;
        String str12;
        ArrayList arrayList2 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = null;
        int i10 = 0;
        LivePlayActivity livePlayActivity2 = null;
        long j2 = 0;
        Appoint appoint3 = null;
        String str13 = null;
        Appoint appoint4 = null;
        long j3 = 0;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        int epgDateIndex = 0;
        int epgIndex = 0;
        int i14 = 0;
        String str14 = null;
        String str15 = null;
        String str16 = null;
        ArrayList arrayList3 = null;
        StringBuilder sb2 = null;
        String str17 = null;
        String str18 = null;
        String str19 = null;
        int iM221 = C0014.m221("ۣۣۤ");
        ArrayList arrayList4 = null;
        String str20 = null;
        O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = null;
        String str21 = null;
        Handler handler = null;
        boolean zIsEmpty = false;
        while (true) {
            switch (iM221) {
                case 56322:
                case 1753540:
                    if (C0014.m223() <= 0) {
                        C0015.m553();
                        iM221 = C0015.m552("۠ۥۤ");
                    } else {
                        iM221 = C0016.m643("۠ۤۥ");
                    }
                    break;
                case 56510:
                case 1747681:
                case 1751620:
                case 1754378:
                case 1755398:
                case 1755500:
                case 1755618:
                    if (C0016.m649() >= 0) {
                        C0013.m114();
                        str3 = "ۢۤۡ";
                        iM221 = C0015.m552(str3);
                    } else {
                        iM221 = (C0015.f6 * C0015.f6) + 1148139;
                    }
                    break;
                case 56541:
                    if (C0016.f9 <= 0) {
                        C0017.m696();
                        str10 = "ۣۤ۟";
                        iM221 = C0014.m221(str10);
                    } else {
                        iM221 = (C0015.f6 % C0016.f9) + 1750966;
                    }
                    break;
                case 56572:
                case 1750754:
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 96;
                        iM221 = C0014.m221("۟ۡۢ");
                    } else {
                        str5 = "ۦۧۡ";
                        i6 = epgDateIndex;
                        epgDateIndex = i6;
                        iM221 = C0016.m643(str5);
                    }
                    break;
                case 56576:
                    iM221 = (C0015.f6 * C0016.f9) + 2091409;
                    break;
                case 1746690:
                    iM221 = (C0013.f2 / C0016.f9) + 1750690;
                    break;
                case 1746720:
                    appoint4.setTime(j2);
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    int i15 = f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0;
                    ArrayList arrayList5 = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.f1163O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    arrayList4 = arrayList5;
                    zIsEmpty = arrayList5.isEmpty();
                    i14 = i15;
                    iM221 = (C0017.f10 ^ C0013.f2) + 1751457;
                    break;
                case 1746724:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, str20);
                    iM221 = C0017.f10 % (C0014.f3 + 8587) <= 0 ? C0016.m643("۟۠ۡ") : (C0015.f6 * C0015.f6) + 1148172;
                    break;
                case 1746843:
                    this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(i2);
                    O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO = this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(i2);
                    O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.f3243O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(i2);
                    handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2, O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo, true);
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 40;
                        str19 = strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
                        iM221 = C0014.m221("ۡ۟۠");
                    } else {
                        sb = sb2;
                        arrayList = arrayList3;
                        str2 = "ۡۧۢ";
                        sb2 = sb;
                        arrayList3 = arrayList;
                        str19 = strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
                        iM221 = C0016.m643(str2);
                    }
                    break;
                case 1747648:
                    iM221 = C0015.f6 - (C0016.f9 * (-7375)) <= 0 ? C0013.m152("۠ۨۧ") : C0014.m221("۠ۢ");
                    break;
                case 1747651:
                    iM221 = (C0015.f6 ^ C0017.f10) ^ (-1747667);
                    break;
                case 1747803:
                    if (i != 6) {
                        iM221 = (C0017.f10 % C0013.f2) + 1752675;
                    } else if (i10 <= i2) {
                        if (C0015.f6 >= 0) {
                            C0013.f2 = 34;
                            iM221 = C0014.m221("ۧ۟ۨ");
                        } else {
                            iM221 = (C0016.f9 * C0016.f9) ^ 1590713;
                        }
                    } else if (o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 != null && o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO()) {
                        LivePlayActivity.f2957O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo = str21;
                        str10 = "۟ۤ۠";
                        iM221 = C0014.m221(str10);
                    } else if ((C0017.f10 | (C0015.f6 % 2015)) >= 0) {
                        C0014.f3 = 67;
                        str9 = "ۡ۟ۡ";
                        strM239 = str13;
                        appoint = appoint3;
                        j = j2;
                        str13 = strM239;
                        appoint3 = appoint;
                        j2 = j;
                        iM221 = C0017.m657(str9);
                    } else {
                        iM221 = (C0014.f3 % C0016.f9) + 1746603;
                    }
                    break;
                case 1747809:
                    appoint4.setDateStr(str16);
                    arrayList = this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.f1155O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    if (arrayList.isEmpty()) {
                        str = str14;
                        if ((C0016.f9 ^ (C0017.f10 / TbsListener.ErrorCode.STATIC_TBS_INSTALL_ROM_NOT_ENOUGH)) <= 0) {
                            C0013.m114();
                            str4 = "ۨۢ۠";
                            string = str17;
                            str18 = str;
                            arrayList3 = arrayList;
                            str17 = string;
                            iM221 = C0017.m657(str4);
                        } else {
                            arrayList3 = arrayList;
                            str18 = str;
                            iM221 = (C0014.f3 - C0013.f2) + 1753451;
                        }
                    } else {
                        sb = new StringBuilder();
                        if (C0016.f9 <= 0) {
                            C0016.f9 = 37;
                            strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = str19;
                            str18 = str14;
                            str2 = "ۡۧۢ";
                            sb2 = sb;
                            arrayList3 = arrayList;
                            str19 = strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
                            iM221 = C0016.m643(str2);
                        } else {
                            sb2 = sb;
                            arrayList3 = arrayList;
                            str18 = str14;
                            iM221 = (C0017.f10 * C0016.f9) + 1391528;
                        }
                    }
                    break;
                case 1747930:
                case 1748764:
                    break;
                case 1747935:
                    j = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2.f902O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo / 1000;
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo();
                    appoint = new Appoint();
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.getClass();
                    strM239 = C0014.m239(f7short, 35, 11, 3201);
                    if (C0015.f6 / (C0016.f9 % (-8526)) >= 0) {
                        C0013.f2 = 73;
                        str13 = strM239;
                        appoint3 = appoint;
                        j2 = j;
                        iM221 = C0016.m643("ۨۨ");
                    } else {
                        str9 = "ۢۦۨ";
                        str13 = strM239;
                        appoint3 = appoint;
                        j2 = j;
                        iM221 = C0017.m657(str9);
                    }
                    break;
                case 1748610:
                    arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO = O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(i3, i4);
                    if (arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO.isEmpty()) {
                        arrayList2 = arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
                        if (C0016.m649() >= 0) {
                            C0013.m114();
                            str3 = "ۢۤۡ";
                            iM221 = C0015.m552(str3);
                        } else {
                            iM221 = (C0015.f6 * C0015.f6) + 1148139;
                        }
                    } else if (i5 < arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO.size()) {
                        if ((C0016.f9 ^ (C0014.f3 ^ 3351)) <= 0) {
                            C0015.f6 = 55;
                            str8 = "ۣۤۥ";
                        } else {
                            str8 = "ۢۡ۠";
                        }
                        arrayList2 = arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
                        iM221 = C0017.m657(str8);
                    } else if ((C0017.f10 ^ (C0017.f10 / 5404)) <= 0) {
                        C0016.m649();
                        arrayList2 = arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
                        iM221 = C0014.m221("ۦۣۤ");
                    } else {
                        arrayList2 = arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
                        iM221 = C0015.f6 + C0016.f9 + 1749004;
                    }
                    break;
                case 1748671:
                    iM221 = (C0014.f3 | C0016.f9) + 1750665;
                    break;
                case 1748676:
                    if (C0015.f6 >= 0) {
                        C0013.f2 = 34;
                        iM221 = C0014.m221("ۧ۟ۨ");
                    } else {
                        iM221 = (C0016.f9 * C0016.f9) ^ 1590713;
                    }
                    break;
                case 1748710:
                    if (i > 6) {
                        iM221 = (C0017.f10 % C0015.f6) + 1747889;
                    } else if (C0013.m114() <= 0) {
                        C0013.f2 = 19;
                        str11 = "ۦۡ";
                        appoint2 = appoint4;
                        jCurrentTimeMillis = j3;
                        itemIndex = i13;
                        groupIndex = i12;
                        appoint4 = appoint2;
                        j3 = jCurrentTimeMillis;
                        i13 = itemIndex;
                        i12 = groupIndex;
                        iM221 = C0017.m657(str11);
                    } else {
                        iM221 = C0016.m643("ۥۤۦ");
                    }
                    break;
                case 1748797:
                    iM221 = (C0013.f2 % C0016.f9) + 1754772;
                    break;
                case 1748830:
                    livePlayActivity2.f3007O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.sendEmptyMessageDelayed(26248, (j2 - j3) * 1000);
                    if (C0017.m696() <= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۤۡۥ");
                    } else {
                        iM221 = C0015.f6 + C0014.f3 + 1753876;
                    }
                    break;
                case 1748835:
                    arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO = arrayList2;
                    if ((C0016.f9 ^ (C0014.f3 ^ 3351)) <= 0) {
                        C0015.f6 = 55;
                        str8 = "ۣۤۥ";
                    } else {
                        str8 = "ۢۡ۠";
                    }
                    arrayList2 = arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
                    iM221 = C0017.m657(str8);
                    break;
                case 1748858:
                    if (C0017.f10 / (C0014.f3 % 2898) <= 0) {
                        C0015.f6 = 62;
                        iM221 = C0015.m552("ۢۥۥ");
                    } else {
                        iM221 = C0017.f10 + C0013.f2 + 1755191;
                    }
                    break;
                case 1748859:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, str20);
                    iM221 = (C0015.f6 / C0015.f6) ^ 1748765;
                    break;
                case 1748860:
                    this.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(i3, i4, i5, false, true);
                    livePlayActivity2.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(str19);
                    if ((C0015.f6 ^ (C0016.f9 * (-5146))) <= 0) {
                        C0013.f2 = 59;
                        iM221 = C0014.m221("ۡۢۧ");
                    } else {
                        str6 = "ۡۧ۠";
                        str7 = str16;
                        str16 = str7;
                        iM221 = C0017.m657(str6);
                    }
                    break;
                case 1749633:
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO) arrayList2.get(i5);
                    o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o) this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.f1155O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(i2);
                    i9 = this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.f1157O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    livePlayActivity = this.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    if (i == 6) {
                        if (C0014.f3 - (C0015.f6 % 6181) <= 0) {
                            C0013.f2 = 15;
                            o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                            o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                            livePlayActivity2 = livePlayActivity;
                            i10 = i9;
                            iM221 = C0017.m657("۟ۤ۠");
                        } else {
                            o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                            o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                            livePlayActivity2 = livePlayActivity;
                            i10 = i9;
                            iM221 = (C0013.f2 % C0013.f2) + 1753605;
                        }
                    } else if (C0013.f2 * (C0017.f10 - 825) <= 0) {
                        C0016.m649();
                        str5 = "ۣۢۧ";
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                        livePlayActivity2 = livePlayActivity;
                        i6 = epgDateIndex;
                        i10 = i9;
                        epgDateIndex = i6;
                        iM221 = C0016.m643(str5);
                    } else {
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                        livePlayActivity2 = livePlayActivity;
                        i10 = i9;
                        iM221 = C0015.m552("ۡۢۧ");
                    }
                    break;
                case 1749762:
                    arrayList = arrayList3;
                    str = str18;
                    if ((C0016.f9 ^ (C0017.f10 / TbsListener.ErrorCode.STATIC_TBS_INSTALL_ROM_NOT_ENOUGH)) <= 0) {
                        C0013.m114();
                        str4 = "ۨۢ۠";
                        string = str17;
                        str18 = str;
                        arrayList3 = arrayList;
                        str17 = string;
                        iM221 = C0017.m657(str4);
                    } else {
                        arrayList3 = arrayList;
                        str18 = str;
                        iM221 = (C0014.f3 - C0013.f2) + 1753451;
                    }
                    break;
                case 1749796:
                    appoint2 = (Appoint) Hawk.get(str13, appoint3);
                    jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                    int largeGroupIndex = appoint2.getLargeGroupIndex();
                    groupIndex = appoint2.getGroupIndex();
                    itemIndex = appoint2.getItemIndex();
                    str11 = "ۤۥۡ";
                    i11 = largeGroupIndex;
                    appoint4 = appoint2;
                    j3 = jCurrentTimeMillis;
                    i13 = itemIndex;
                    i12 = groupIndex;
                    iM221 = C0017.m657(str11);
                    break;
                case 1749819:
                    this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(i2, false);
                    livePlayActivity2.f3007O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.removeMessages(26248);
                    str3 = "ۣۥۨ";
                    iM221 = C0015.m552(str3);
                    break;
                case 1750563:
                    if ((C0017.f10 | (C0015.f6 % 2015)) >= 0) {
                        C0014.f3 = 67;
                        str9 = "ۡ۟ۡ";
                        strM239 = str13;
                        appoint = appoint3;
                        j = j2;
                        str13 = strM239;
                        appoint3 = appoint;
                        j2 = j;
                        iM221 = C0017.m657(str9);
                    } else {
                        iM221 = (C0014.f3 % C0016.f9) + 1746603;
                    }
                    break;
                case 1750631:
                    iM221 = (C0014.f3 ^ (C0015.f6 * 4831)) >= 0 ? C0017.m657("ۥۤۦ") : (C0017.f10 / C0015.f6) ^ (-1755399);
                    break;
                case 1750633:
                    str15 = null;
                    if (C0016.m649() >= 0) {
                        C0015.f6 = 13;
                        str12 = "ۢۡ۠";
                    } else {
                        str12 = "ۥ۟ۢ";
                    }
                    iM221 = C0014.m221(str12);
                    break;
                case 1750686:
                    iM221 = C0013.f2 + C0016.f9 + 1747887;
                    break;
                case 1750690:
                    if (i != -1 && i2 != -1 && i4 != -1) {
                        iM221 = i5 != -1 ? (C0015.f6 ^ C0014.f3) + 1748920 : C0017.m657("۠۟ۢ");
                    } else if (C0016.m649() >= 0) {
                        C0013.m114();
                        str3 = "ۢۤۡ";
                        iM221 = C0015.m552(str3);
                    } else {
                        iM221 = (C0015.f6 * C0015.f6) + 1148139;
                    }
                    break;
                case 1750726:
                    if (C0013.f2 - (C0015.f6 + 1011) >= 0) {
                        C0017.f10 = 85;
                        iM221 = C0017.m657("ۥۨ۠");
                    } else {
                        iM221 = (C0015.f6 | C0013.f2) + 56829;
                    }
                    break;
                case 1750756:
                    str14 = null;
                    if (!zIsEmpty) {
                        str16 = ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000) arrayList4.get(i14)).f958O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                        iM221 = (C0014.f3 % C0014.f3) + 1747648;
                    } else if (C0016.f9 <= 0) {
                        C0017.m696();
                        str10 = "ۣۤ۟";
                        iM221 = C0014.m221(str10);
                    } else {
                        iM221 = (C0015.f6 % C0016.f9) + 1750966;
                    }
                    break;
                case 1750816:
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                    o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2;
                    livePlayActivity = livePlayActivity2;
                    i9 = i10;
                    if (C0013.f2 * (C0017.f10 - 825) <= 0) {
                        C0016.m649();
                        str5 = "ۣۢۧ";
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                        livePlayActivity2 = livePlayActivity;
                        i6 = epgDateIndex;
                        i10 = i9;
                        epgDateIndex = i6;
                        iM221 = C0016.m643(str5);
                    } else {
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                        livePlayActivity2 = livePlayActivity;
                        i10 = i9;
                        iM221 = C0015.m552("ۡۢۧ");
                    }
                    break;
                case 1751500:
                    if (C0017.f10 <= 0) {
                        C0015.f6 = 78;
                        str18 = str17;
                        iM221 = C0017.m657("۠۟۟");
                    } else {
                        str18 = str17;
                        iM221 = (C0016.f9 - C0017.f10) ^ (-1754195);
                    }
                    break;
                case 1751560:
                    break;
                case 1751680:
                    epgDateIndex = appoint4.getEpgDateIndex();
                    epgIndex = appoint4.getEpgIndex();
                    if (appoint4.getTime() != -1 && appoint4.getTime() > j3 && i11 == f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo) {
                        str2 = "ۦۨ۠";
                        sb = sb2;
                        arrayList = arrayList3;
                        strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = str19;
                        sb2 = sb;
                        arrayList3 = arrayList;
                        str19 = strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
                        iM221 = C0016.m643(str2);
                    } else {
                        i7 = epgDateIndex;
                        i8 = epgIndex;
                        if ((C0014.f3 ^ (C0016.f9 % (-6691))) <= 0) {
                            epgDateIndex = i7;
                            epgIndex = i8;
                            iM221 = C0013.m152("ۢۥۤ");
                        } else {
                            str5 = "ۧ۟۟";
                            i6 = i7;
                            epgIndex = i8;
                            epgDateIndex = i6;
                            iM221 = C0016.m643(str5);
                        }
                    }
                    break;
                case 1752456:
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                        str16 = str15;
                        iM221 = C0015.m552("ۤۥۡ");
                    } else {
                        str6 = "۠ۤۥ";
                        str7 = str15;
                        str16 = str7;
                        iM221 = C0017.m657(str6);
                    }
                    break;
                case 1752486:
                    iM221 = (C0017.f10 % C0013.f2) + 1752675;
                    break;
                case 1752615:
                    O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2.f902O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo / 1000;
                    f3064O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2.f903O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 / 1000;
                    f3066O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o = 0L;
                    LivePlayActivity.f2959O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO.f3255O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setMin(0.0f);
                    LivePlayActivity.f2959O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO.f3255O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setMax(f3064O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO - O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo);
                    if (C0017.m696() <= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۥ۠ۡ");
                    } else {
                        iM221 = C0014.m221("ۦۣۤ");
                    }
                    break;
                case 1752708:
                    if (o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 == null || !o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO()) {
                        iM221 = (C0015.f6 * C0016.f9) + 2091409;
                    } else {
                        LivePlayActivity.f2957O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo = str21;
                        this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(i2);
                        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO = this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(i2);
                        if (C0013.f2 / (C0014.f3 | (-6846)) != 0) {
                            C0014.f3 = 7;
                            iM221 = C0014.m221("ۨ۠۟");
                        } else {
                            iM221 = C0016.m643("ۧۥۤ");
                        }
                    }
                    break;
                case 1752733:
                    this.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(i3, i4, i5, false, false);
                    this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.getClass();
                    this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO();
                    handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    LivePlayActivity.f2957O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo = C0016.m627(f7short, 58, 2, 1801);
                    iM221 = C0015.f6 % (C0014.f3 ^ (-5983)) >= 0 ? C0015.m552("ۣۦۥ") : C0016.m643("ۣۢۦ");
                    break;
                case 1753543:
                    LivePlayActivity.f2959O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO.f3255O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setProgress(f3066O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o);
                    Handler handler2 = this.f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000;
                    String strM171 = C0013.m171(f7short, 47, 9, 1782);
                    String strM697 = C0017.m697(f7short, 56, 2, 1058);
                    O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = this.f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                    if ((C0013.f2 ^ (C0016.f9 + 8776)) >= 0) {
                        C0013.m114();
                        str20 = strM171;
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2;
                        str21 = strM697;
                        handler = handler2;
                        iM221 = C0015.m552("ۡۡۤ");
                    } else {
                        str20 = strM171;
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2;
                        str21 = strM697;
                        handler = handler2;
                        iM221 = (C0017.f10 / C0013.f2) ^ (-1747803);
                    }
                    break;
                case 1753604:
                    if (C0014.f3 <= 0) {
                        C0013.f2 = 64;
                        iM221 = C0013.m152("ۣۣۤ");
                    } else {
                        iM221 = (C0016.f9 ^ C0014.f3) + 55605;
                    }
                    break;
                case 1753605:
                    if (i10 < i2) {
                        iM221 = C0013.f2 + C0016.f9 + 1747887;
                    } else if (C0016.f9 <= 0) {
                        C0016.f9 = 90;
                    } else {
                        iM221 = (C0017.f10 % C0014.f3) + 1748452;
                    }
                    break;
                case 1753640:
                    i7 = epgDateIndex;
                    i8 = epgIndex;
                    if ((C0014.f3 ^ (C0016.f9 % (-6691))) <= 0) {
                        epgDateIndex = i7;
                        epgIndex = i8;
                        iM221 = C0013.m152("ۢۥۤ");
                    } else {
                        str5 = "ۧ۟۟";
                        i6 = i7;
                        epgIndex = i8;
                        epgDateIndex = i6;
                        iM221 = C0016.m643(str5);
                    }
                    break;
                case 1753664:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(str13, appoint4);
                    if (C0013.f2 >= 0) {
                        C0015.m553();
                        str6 = "ۣۢۨ";
                        str7 = str16;
                        str16 = str7;
                        iM221 = C0017.m657(str6);
                    } else {
                        iM221 = (C0017.f10 - C0015.f6) + 1746334;
                    }
                    break;
                case 1753694:
                    if (i12 == f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo && i13 == f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 && epgDateIndex == f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0 && i2 == epgIndex) {
                        appoint4.setTime(-1L);
                        iM221 = C0017.f10 + C0017.f10 + 1748177;
                    } else {
                        i7 = epgDateIndex;
                        i8 = epgIndex;
                        if ((C0014.f3 ^ (C0016.f9 % (-6691))) <= 0) {
                            epgDateIndex = i7;
                            epgIndex = i8;
                            iM221 = C0013.m152("ۢۥۤ");
                        } else {
                            str5 = "ۧ۟۟";
                            i6 = i7;
                            epgIndex = i8;
                            epgDateIndex = i6;
                            iM221 = C0016.m643(str5);
                        }
                    }
                    break;
                case 1754375:
                    appoint4.setLargeGroupIndex(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo);
                    appoint4.setGroupIndex(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo);
                    appoint4.setItemIndex(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000);
                    appoint4.setEpgDateIndex(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0);
                    appoint4.setEpgIndex(i2);
                    iM221 = (C0017.f10 * C0016.f9) ^ 2043554;
                    break;
                case 1754408:
                    appoint4.setTimeStr(str18);
                    this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(i2, true);
                    livePlayActivity2.f3007O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.removeMessages(26248);
                    if (C0014.f3 % (C0014.f3 + 194) <= 0) {
                        C0017.f10 = 45;
                    } else {
                        iM221 = (C0014.f3 / C0017.f10) + 1748830;
                    }
                    break;
                case 1754410:
                    sb2.append(((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o) arrayList3.get(i2)).f898O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo);
                    sb2.append(C0013.m171(f7short, 46, 1, 2914));
                    sb2.append(((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o) arrayList3.get(i2)).f899O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0);
                    string = sb2.toString();
                    if ((C0016.f9 ^ (C0014.f3 ^ 5891)) <= 0) {
                        str17 = string;
                        iM221 = C0017.m657("ۤ۟ۧ");
                    } else {
                        arrayList = arrayList3;
                        str4 = "ۤ۟ۧ";
                        arrayList3 = arrayList;
                        str17 = string;
                        iM221 = C0017.m657(str4);
                    }
                    break;
                case 1754566:
                    O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.f3243O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(i2);
                    handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    String strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2, O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo, true);
                    this.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(i3, i4, i5, false, true);
                    livePlayActivity2.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strO00000OO000O000Oo0000oOOo0OO0oOoo0o0oo01);
                    if (C0017.f10 - (C0014.f3 * (-6450)) <= 0) {
                        C0017.f10 = 29;
                        iM221 = C0015.m552("ۧ۟۟");
                    } else {
                        iM221 = (C0017.f10 ^ C0017.f10) + 1753604;
                    }
                    break;
                case 1755367:
                    if (C0013.m114() <= 0) {
                        C0013.f2 = 19;
                        str11 = "ۦۡ";
                        appoint2 = appoint4;
                        jCurrentTimeMillis = j3;
                        itemIndex = i13;
                        groupIndex = i12;
                        appoint4 = appoint2;
                        j3 = jCurrentTimeMillis;
                        i13 = itemIndex;
                        i12 = groupIndex;
                        iM221 = C0017.m657(str11);
                    } else {
                        iM221 = C0016.m643("ۥۤۦ");
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    public final void O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000() {
        String str;
        int iM552 = C0015.m552("ۦۥۡ");
        Handler handler = null;
        O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = null;
        while (true) {
            switch (iM552) {
                case 56414:
                    return;
                case 1747812:
                    iM552 = (C0015.f6 / C0013.f2) + 1753601;
                    continue;
                case 1749726:
                    o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = this.f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                    if (C0014.f3 > 0) {
                        str = "ۥ۠ۧ";
                    } else {
                        C0015.f6 = 12;
                        iM552 = C0013.m152("ۢۤ۠");
                    }
                    break;
                case 1749825:
                    handler.postDelayed(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
                    if (C0014.f3 <= 0) {
                        C0015.m553();
                        iM552 = C0015.m552("۠ۤۨ");
                    } else {
                        iM552 = C0014.m221("ۣۡ");
                        continue;
                    }
                    break;
                case 1752492:
                    handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    if (C0016.m649() >= 0) {
                        C0013.m114();
                    }
                    str = "ۢۧۦ";
                    break;
                case 1753602:
                    Handler handler2 = this.f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000;
                    if ((C0017.f10 ^ (C0016.f9 / (-7474))) <= 0) {
                        C0013.m114();
                        iM552 = C0016.m643("ۦۥۡ");
                        handler = handler2;
                    } else {
                        iM552 = 1749605 + (C0014.f3 - C0016.f9);
                        handler = handler2;
                        continue;
                    }
                    break;
                default:
                    continue;
            }
            iM552 = C0013.m152(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:142:0x03ea  */
    /* JADX WARN: Code duplicated, block: B:143:0x03f2  */
    /* JADX WARN: Code duplicated, block: B:225:0x045a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x044c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:237:0x020e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x0112 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:243:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:244:0x038c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x0253 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:253:0x024a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:262:0x0204 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:268:0x0439 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:269:0x0436 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x0266  */
    /* JADX WARN: Code duplicated, block: B:89:0x0271  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0024. Please report as an issue. */
    public final void O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo() {
        String str;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
        int i;
        String str2;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0;
        int i2;
        int i3;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;
        String str3;
        Integer num;
        String str4;
        String str5;
        int i4;
        String str6;
        int i5;
        Integer num2;
        String str7;
        String str8;
        int i6;
        int i7;
        Object obj;
        int i8;
        int i9;
        String str9;
        String str10;
        String str11;
        int i10;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2 = null;
        Integer num3 = null;
        int i11 = 0;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = null;
        int i12 = 0;
        int i13 = 0;
        Integer num4 = null;
        int i14 = 0;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = null;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        int i19 = 0;
        int iM657 = C0017.m657("ۥۢۡ");
        Integer num5 = null;
        int i20 = 0;
        int i21 = 0;
        int i22 = 0;
        while (true) {
            switch (iM657) {
                case 56294:
                    iM657 = (C0014.f3 + C0017.f10) ^ 1756549;
                    break;
                case 56296:
                    i7 = f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo;
                    if (i7 > -1) {
                        i19 = i7;
                        iM657 = (C0014.f3 * C0014.f3) ^ 1997032;
                    } else if (C0016.f9 <= 0) {
                        C0017.f10 = 60;
                        str11 = "۠ۦ";
                        i19 = i7;
                        iM657 = C0013.m152(str11);
                    } else {
                        i19 = i7;
                        iM657 = (C0015.f6 ^ C0014.f3) + 56758;
                    }
                    break;
                case 56357:
                    if ((C0016.f9 ^ (C0016.f9 * (-803))) >= 0) {
                        str4 = "ۣۡۧ";
                        iM657 = C0013.m152(str4);
                    } else {
                        iM657 = C0017.m657("ۡۥ۠");
                    }
                    break;
                case 56358:
                    o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2.notifyItemChanged(i22, num3);
                    str = "ۦۦۢ";
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
                    i = i15;
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                    i15 = i;
                    iM657 = C0014.m221(str);
                    break;
                case 56448:
                    if (f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00 <= -1 || !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00()) {
                        iM657 = (C0014.f3 + C0017.f10) ^ 1756549;
                    } else if (C0016.m649() >= 0) {
                        C0016.f9 = 41;
                        iM657 = C0016.m643("ۧۢۦ");
                    } else {
                        iM657 = (C0015.f6 * C0017.f10) + 2389853;
                    }
                    break;
                case 1746789:
                    i7 = i19;
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 60;
                        str11 = "۠ۦ";
                        i19 = i7;
                        iM657 = C0013.m152(str11);
                    } else {
                        i19 = i7;
                        iM657 = (C0015.f6 ^ C0014.f3) + 56758;
                    }
                    break;
                case 1746910:
                    i5 = f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo;
                    if (i5 != -1) {
                        if (C0014.m223() <= 0) {
                            C0016.f9 = 8;
                            i14 = i5;
                            iM657 = C0016.m643("ۡۡۤ");
                        } else {
                            i14 = i5;
                            iM657 = 1749108 + (C0014.f3 ^ C0015.f6);
                        }
                    } else if (C0017.m696() <= 0) {
                        C0014.f3 = 7;
                        obj = "۠۠ۧ";
                        i8 = i5;
                        i9 = i17;
                        i14 = i8;
                        i17 = i9;
                        iM657 = C0013.m152(obj);
                    } else {
                        i14 = i5;
                        iM657 = (-1748161) ^ (C0016.f9 | C0015.f6);
                    }
                    break;
                case 1747713:
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2 = this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                    i12 = f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo;
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 5;
                        o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2;
                        iM657 = C0013.m152("ۦۦۢ");
                    } else {
                        str2 = "ۥۣۧ";
                        o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o2;
                        i2 = i11;
                        o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0;
                        i11 = i2;
                        iM657 = C0016.m643(str2);
                    }
                    break;
                case 1747896:
                    num = num3;
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 60;
                        str6 = "ۨۨۡ";
                    } else {
                        str6 = "ۦۦۢ";
                    }
                    num3 = num;
                    iM657 = C0017.m657(str6);
                    break;
                case 1747933:
                    num = 0;
                    if (i22 == -1) {
                        if (C0014.f3 <= 0) {
                            C0017.f10 = 60;
                            str6 = "ۨۨۡ";
                        } else {
                            str6 = "ۦۦۢ";
                        }
                        num3 = num;
                        iM657 = C0017.m657(str6);
                    } else if ((C0015.f6 ^ (C0015.f6 - 9044)) <= 0) {
                        num3 = num;
                        iM657 = C0015.m552("ۥۢۤ");
                    } else {
                        num3 = num;
                        iM657 = (C0015.f6 ^ C0014.f3) + 56668;
                    }
                    break;
                case 1748673:
                    this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, i19 - 4));
                    if ((C0014.f3 | C0015.f6 | 4593) >= 0) {
                        C0013.f2 = 2;
                        iM657 = C0014.m221("ۥۢ۟");
                    } else {
                        str7 = "ۤۤ";
                        num2 = num4;
                        i4 = i18;
                        num4 = num2;
                        i18 = i4;
                        iM657 = C0013.m152(str7);
                    }
                    break;
                case 1748676:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                    int i23 = f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;
                    if (C0016.f9 <= 0) {
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        i15 = i23;
                        iM657 = C0013.m152("ۣۥ۟");
                    } else {
                        str = "ۥۢۤ";
                        i = i23;
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        i15 = i;
                        iM657 = C0014.m221(str);
                    }
                    break;
                case 1748796:
                    i6 = f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;
                    if (i6 == -1) {
                        if (C0015.f6 >= 0) {
                            str10 = "ۧ۟ۢ";
                        } else {
                            str10 = "ۢ۠۠";
                        }
                        i16 = i6;
                        iM657 = C0014.m221(str10);
                    } else if (C0013.f2 - (C0016.f9 | 2629) >= 0) {
                        C0015.m553();
                        i16 = i6;
                        iM657 = C0016.m643("ۦ۠ۤ");
                    } else {
                        i16 = i6;
                        iM657 = (C0014.f3 * C0013.f2) + 1974561;
                    }
                    break;
                case 1748798:
                    o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1.notifyItemChanged(i14, num4);
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        str5 = "ۣۥۦ";
                    } else {
                        str5 = "ۡۡۤ";
                    }
                    iM657 = C0015.m552(str5);
                    break;
                case 1748833:
                    i10 = i17;
                    obj = "ۦۨۤ";
                    i8 = i14;
                    i9 = i10;
                    i14 = i8;
                    i17 = i9;
                    iM657 = C0013.m152(obj);
                    break;
                case 1748891:
                    f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = i12;
                    num2 = 0;
                    if (C0013.m114() <= 0) {
                    }
                    str7 = "ۣ۠ۡ";
                    i4 = i18;
                    num4 = num2;
                    i18 = i4;
                    iM657 = C0013.m152(str7);
                    break;
                case 1749602:
                    i10 = f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;
                    if (i10 <= -1) {
                        obj = "ۦۨۤ";
                        i8 = i14;
                        i9 = i10;
                        i14 = i8;
                        i17 = i9;
                        iM657 = C0013.m152(obj);
                    } else if (C0015.f6 + (C0015.f6 ^ (-709)) >= 0) {
                        i17 = i10;
                        iM657 = C0017.m657("۠ۨۥ");
                    } else {
                        i17 = i10;
                        iM657 = 2073298 + (C0017.f10 * C0013.f2);
                    }
                    break;
                case 1749824:
                    this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, i17 - 4));
                    iM657 = (C0016.f9 ^ (C0016.f9 * (-4279))) >= 0 ? C0014.m221("ۤۤ") : C0014.m221("ۦۨۤ");
                    break;
                case 1750564:
                    if (i13 != -1) {
                        if ((C0014.f3 ^ (C0014.f3 * 3646)) <= 0) {
                            C0015.f6 = 77;
                            iM657 = C0013.m152("۟ۦۥ");
                        } else {
                            iM657 = (C0016.f9 * C0014.f3) ^ 1667564;
                        }
                    } else if ((C0016.f9 ^ (C0013.f2 / 1563)) <= 0) {
                        C0014.f3 = 36;
                        iM657 = C0016.m643("ۣۦ۟");
                    } else {
                        iM657 = C0014.m221("۟ۦۥ");
                    }
                    break;
                case 1750594:
                    if ((C0016.f9 ^ (C0013.f2 / 1563)) <= 0) {
                        C0014.f3 = 36;
                        iM657 = C0016.m643("ۣۦ۟");
                    } else {
                        iM657 = C0014.m221("۟ۦۥ");
                    }
                    break;
                case 1750717:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.notifyItemChanged(i20, num5);
                    if (C0016.m649() >= 0) {
                        C0013.f2 = 92;
                        iM657 = C0014.m221("۟ۢۨ");
                    } else {
                        iM657 = (C0015.f6 % C0016.f9) ^ (-1748593);
                    }
                    break;
                case 1750724:
                    iM657 = C0016.f9 + C0014.f3 + 1751543;
                    break;
                case 1751679:
                    i5 = i14;
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 7;
                        obj = "۠۠ۧ";
                        i8 = i5;
                        i9 = i17;
                        i14 = i8;
                        i17 = i9;
                        iM657 = C0013.m152(obj);
                    } else {
                        i14 = i5;
                        iM657 = (-1748161) ^ (C0016.f9 | C0015.f6);
                    }
                    break;
                case 1751712:
                    i4 = i18;
                    if (C0016.f9 - (C0013.f2 - 4558) <= 0) {
                        C0014.f3 = 98;
                        str = "ۢۧۨ";
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
                        i18 = i4;
                        i = i15;
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        i15 = i;
                        iM657 = C0014.m221(str);
                    } else {
                        i18 = i4;
                        iM657 = (C0015.f6 - C0016.f9) + 57513;
                    }
                    break;
                case 1752546:
                    o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1.notifyItemChanged(i13, num4);
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 58;
                        iM657 = C0015.m552("ۡۦ");
                    } else {
                        str11 = "۟ۦۥ";
                        iM657 = C0013.m152(str11);
                    }
                    break;
                case 1752548:
                    O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o(f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo, f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo);
                    o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                    if (C0016.f9 <= 0) {
                        C0013.f2 = 4;
                        o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2 = o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;
                        iM657 = C0014.m221("ۡۧ");
                    } else {
                        str3 = "ۦۤۢ";
                        o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2 = o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;
                        iM657 = C0015.m552(str3);
                    }
                    break;
                case 1752551:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.getClass();
                    int i24 = f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;
                    if (C0014.m223() <= 0) {
                        C0017.f10 = 27;
                        i20 = i24;
                        iM657 = C0014.m221("ۥۢۡ");
                    } else {
                        i20 = i24;
                        iM657 = (C0014.f3 ^ C0013.f2) + 1754405;
                    }
                    break;
                case 1752705:
                    o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1.getClass();
                    i13 = f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo;
                    if ((C0016.f9 ^ (C0017.f10 - 8955)) >= 0) {
                        iM657 = C0016.m643("۟ۥ");
                    } else {
                        str9 = "ۡۨۢ";
                        iM657 = C0014.m221(str9);
                    }
                    break;
                case 1752739:
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001.notifyItemChanged(i16, num5);
                    iM657 = C0014.m221("ۢ۠۠");
                    break;
                case 1753450:
                    f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = i15;
                    num5 = 0;
                    iM657 = (C0015.f6 | C0016.f9) ^ (-1755021);
                    break;
                case 1753507:
                    this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, i18 - 4));
                    if (C0013.f2 - (C0017.f10 ^ (-4314)) <= 0) {
                        str9 = "۠ۡۢ";
                        iM657 = C0014.m221(str9);
                    } else {
                        iM657 = (C0016.f9 | C0013.f2) + 56298;
                    }
                    break;
                case 1753572:
                    int i25 = f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo;
                    o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2.getClass();
                    i21 = i25;
                    iM657 = C0015.f6 + C0016.f9 + 1754958;
                    break;
                case 1753578:
                    this.f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00 - 4));
                    if (C0016.f9 > 0) {
                        str6 = "ۨ۠ۥ";
                        num = num3;
                        num3 = num;
                        iM657 = C0017.m657(str6);
                    } else {
                        C0017.f10 = 41;
                        str3 = "ۥۣۧ";
                        o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2;
                        o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2 = o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;
                        iM657 = C0015.m552(str3);
                    }
                    break;
                case 1753600:
                    i6 = i16;
                    if (C0015.f6 >= 0) {
                        str10 = "ۧ۟ۢ";
                    } else {
                        str10 = "ۢ۠۠";
                    }
                    i16 = i6;
                    iM657 = C0014.m221(str10);
                    break;
                case 1753634:
                    i3 = f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                    if (i3 != -1) {
                        i11 = i3;
                        iM657 = C0015.m552("ۨ۠۟");
                    } else if (C0015.f6 % (C0014.f3 ^ 5653) >= 0) {
                        C0017.f10 = 97;
                        o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1;
                        str2 = "ۦۤۦ";
                        i2 = i3;
                        o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0;
                        i11 = i2;
                        iM657 = C0016.m643(str2);
                    } else {
                        i11 = i3;
                        iM657 = 1748107 + (C0013.f2 | C0013.f2);
                    }
                    break;
                case 1753698:
                    i4 = f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo;
                    if (i4 > -1) {
                        if (C0017.m696() <= 0) {
                            C0016.f9 = 87;
                            i18 = i4;
                            iM657 = C0013.m152("ۤۦۢ");
                        } else {
                            str7 = "ۦۢ۟";
                            num2 = num4;
                            num4 = num2;
                            i18 = i4;
                            iM657 = C0013.m152(str7);
                        }
                    } else if (C0016.f9 - (C0013.f2 - 4558) <= 0) {
                        C0014.f3 = 98;
                        str = "ۢۧۨ";
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001;
                        i18 = i4;
                        i = i15;
                        o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0001 = o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                        i15 = i;
                        iM657 = C0014.m221(str);
                    } else {
                        i18 = i4;
                        iM657 = (C0015.f6 - C0016.f9) + 57513;
                    }
                    break;
                case 1754475:
                    i3 = i11;
                    if (C0015.f6 % (C0014.f3 ^ 5653) >= 0) {
                        C0017.f10 = 97;
                        o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1;
                        str2 = "ۦۤۦ";
                        i2 = i3;
                        o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o1 = o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0;
                        i11 = i2;
                        iM657 = C0016.m643(str2);
                    } else {
                        i11 = i3;
                        iM657 = 1748107 + (C0013.f2 | C0013.f2);
                    }
                    break;
                case 1754504:
                    if (i20 != -1) {
                        if (C0014.f3 + (C0017.f10 * 6916) <= 0) {
                            C0014.f3 = 75;
                            iM657 = C0017.m657("ۦۤۨ");
                        } else {
                            iM657 = (C0014.f3 % C0016.f9) ^ 1750724;
                        }
                    } else if ((C0016.f9 ^ (C0016.f9 * (-803))) >= 0) {
                        str4 = "ۣۡۧ";
                        iM657 = C0013.m152(str4);
                    } else {
                        iM657 = C0017.m657("ۡۥ۠");
                    }
                    break;
                case 1754625:
                    int i26 = f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                    f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = i21;
                    if (C0014.f3 % (C0014.f3 | 6196) <= 0) {
                        C0016.f9 = 95;
                        str8 = "ۡۨۢ";
                    } else {
                        str8 = "۠ۨۥ";
                    }
                    i22 = i26;
                    iM657 = C0014.m221(str8);
                    break;
                case 1755367:
                    o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2.notifyItemChanged(i11, num3);
                    if (C0017.f10 * (C0017.f10 ^ 4601) <= 0) {
                        C0014.m223();
                        iM657 = C0015.m552("ۣۧۤ");
                    } else {
                        str4 = "۠ۡۢ";
                        iM657 = C0013.m152(str4);
                    }
                    break;
                case 1755373:
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    public final void O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0() {
        String str;
        String str2;
        int iM643 = C0016.m643("ۦۢۦ");
        while (true) {
            switch (iM643) {
                case 1747717:
                    str = "ۢ۠ۧ";
                    iM643 = C0013.m152(str);
                    break;
                case 1747812:
                    if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0() != 2) {
                        iM643 = C0015.f6 + (C0014.f3 | (-1424)) >= 0 ? C0017.m657("ۣۥۨ") : C0017.m657("ۢۥۣ");
                    } else {
                        iM643 = C0016.f9 + C0014.f3 + 1749721;
                    }
                    break;
                case 1749609:
                case 1754445:
                    if (C0016.f9 / (C0013.f2 % (-8627)) >= 0) {
                        C0014.m223();
                        str = "ۦۨۡ";
                        iM643 = C0013.m152(str);
                    } else {
                        iM643 = C0017.f10 + C0014.f3 + 1751317;
                    }
                    break;
                case 1749636:
                    if (this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.f1135O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.size() == 1) {
                        iM643 = C0017.f10 - (C0013.f2 % 5180) <= 0 ? C0017.m657("ۢۥۣ") : C0015.m552("۠ۤۨ");
                    } else {
                        iM643 = C0016.f9 + C0014.f3 + 1749721;
                    }
                    break;
                case 1749760:
                    this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setVisibility(8);
                    iM643 = (C0017.f10 - C0017.f10) ^ 1747717;
                    break;
                case 1749826:
                    iM643 = C0016.f9 + C0014.f3 + 1749721;
                    break;
                case 1750726:
                    this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setVisibility(0);
                    if (C0016.m649() >= 0) {
                        C0013.f2 = 38;
                        str2 = "ۧۡۧ";
                    } else {
                        str2 = "ۥۧ۟";
                    }
                    iM643 = C0013.m152(str2);
                    break;
                case 1752701:
                    break;
                case 1753514:
                    O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O();
                    iM643 = C0017.m696() <= 0 ? C0015.m552("ۧۤۨ") : (C0017.f10 ^ C0013.f2) ^ (-1749049);
                    break;
                case 1754539:
                    iM643 = (C0017.f10 - C0014.f3) + 1753256;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    public final void O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO() {
        String str;
        String str2;
        int iM152 = C0013.m152("ۦۥۡ");
        while (true) {
            switch (iM152) {
                case 56328:
                    this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1351O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0);
                    str2 = "۟ۧۦ";
                    iM152 = C0014.m221(str2);
                    break;
                case 56358:
                    this.f3079O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.setVisibility(8);
                    if (C0016.f9 <= 0) {
                        C0016.f9 = 3;
                        str2 = "ۦۣۡ";
                        iM152 = C0014.m221(str2);
                    } else {
                        iM152 = C0015.f6 + C0013.f2 + 1753784;
                    }
                    break;
                case 56420:
                    this.f3075O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setVisibility(8);
                    if (C0014.f3 > 0) {
                        str2 = "ۨۦۥ";
                        iM152 = C0014.m221(str2);
                    } else {
                        C0017.m696();
                        iM152 = C0015.m552("ۡۤۥ");
                    }
                    break;
                case 1746942:
                    this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1360O00000O00oOOo000000OOOo00OOOo0OooOO00OO0);
                    if (C0015.f6 + C0016.f9 + 6609 > 0) {
                        str2 = "ۧۧۦ";
                        iM152 = C0014.m221(str2);
                    } else {
                        C0017.m696();
                    }
                    break;
                case 1748770:
                    this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setVisibility(0);
                    str2 = "ۦۣۡ";
                    iM152 = C0014.m221(str2);
                    break;
                case 1752615:
                    this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000.setVisibility(0);
                    iM152 = C0015.m552("ۡۤۥ");
                    break;
                case 1753480:
                    this.f3074O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setVisibility(0);
                    iM152 = (C0017.f10 * C0017.f10) ^ 693405;
                    break;
                case 1753602:
                    this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setVisibility(8);
                    if (C0015.f6 % (C0017.f10 | 626) >= 0) {
                        str = "۟ۧۦ";
                        iM152 = C0014.m221(str);
                    } else {
                        iM152 = (C0016.f9 | C0017.f10) ^ 57241;
                    }
                    break;
                case 1754410:
                    iM152 = (C0013.f2 % C0015.f6) + 1753996;
                    break;
                case 1754446:
                    break;
                case 1754630:
                    f3048O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = true;
                    str = "ۧۡۨ";
                    iM152 = C0014.m221(str);
                    break;
                case 1755559:
                    this.f3081O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1361O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00);
                    iM152 = C0017.f10 - (C0016.f9 ^ (-2227)) <= 0 ? C0015.m552("ۦۥۡ") : C0014.m221("۠ۨ");
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:72:0x004d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x0017 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:90:0x012e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    public final void O00000O00oOOo000000OOOo00OOOo0OooOO00OO0(int i, int i2, int i3) {
        String str;
        String str2;
        String str3;
        LivePlayActivity livePlayActivity;
        int iM552 = C0015.m552("ۣۤۡ");
        ArrayList arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO = null;
        LivePlayActivity livePlayActivity2 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = null;
        while (true) {
            switch (iM552) {
                case 1746941:
                case 1753512:
                    if (C0015.f6 / (C0015.f6 | (-5006)) <= 0) {
                        str = "ۨۢ۠";
                        iM552 = C0017.m657(str);
                    } else {
                        iM552 = (C0017.f10 | C0013.f2) + 1752590;
                    }
                    break;
                case 1746944:
                    O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO) arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO.get(i3);
                    if (C0015.m553() >= 0) {
                    }
                    iM552 = C0016.m643("ۦۣ۟");
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                    break;
                case 1750662:
                    if (arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO.isEmpty()) {
                        if (C0015.f6 / (C0015.f6 | (-5006)) <= 0) {
                            str = "ۨۢ۠";
                            iM552 = C0017.m657(str);
                        } else {
                            iM552 = (C0017.f10 | C0013.f2) + 1752590;
                        }
                    } else if (C0014.m223() <= 0) {
                        C0017.f10 = 45;
                        iM552 = C0016.m643("ۤ۟ۧ");
                    } else {
                        iM552 = (C0014.f3 % C0014.f3) + 1750752;
                    }
                    break;
                case 1750723:
                    if (arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO.size() <= i3) {
                        if (C0015.f6 / (C0015.f6 | (-5006)) <= 0) {
                            str = "ۨۢ۠";
                        } else {
                            iM552 = (C0017.f10 | C0013.f2) + 1752590;
                        }
                    } else if (C0015.m553() >= 0) {
                        iM552 = C0017.m657("ۥ۟۟");
                    } else {
                        str = "۟ۧۨ";
                    }
                    iM552 = C0017.m657(str);
                    break;
                case 1750752:
                    if (i3 != -1) {
                        iM552 = C0014.f3 - (C0017.f10 | 6504) >= 0 ? C0015.m552("ۣۤۡ") : (C0013.f2 ^ C0017.f10) + 1751424;
                    } else if (C0015.f6 / (C0015.f6 | (-5006)) <= 0) {
                        str = "ۨۢ۠";
                        iM552 = C0017.m657(str);
                    } else {
                        iM552 = (C0017.f10 | C0013.f2) + 1752590;
                    }
                    break;
                case 1751500:
                    iM552 = (C0015.f6 * C0014.f3) + 2189837;
                    break;
                case 1751557:
                    livePlayActivity2.getClass();
                    if (C0014.f3 <= 0) {
                        C0016.m649();
                        iM552 = C0014.m221("ۥۢۧ");
                    } else {
                        str3 = "ۥۢۧ";
                        iM552 = C0017.m657(str3);
                    }
                    break;
                case 1751618:
                    str2 = "ۣۣۦ";
                    arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO = O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(i, i2);
                    iM552 = C0016.m643(str2);
                    break;
                case 1752453:
                    break;
                case 1752554:
                    if (o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO != null) {
                        if (C0014.f3 <= 0) {
                            C0013.f2 = 21;
                            iM552 = C0016.m643("۠۟۠");
                        } else {
                            str3 = "ۨۨۢ";
                            iM552 = C0017.m657(str3);
                        }
                    } else if (C0013.m114() > 0) {
                        iM552 = C0016.m643("ۤ۟ۧ");
                    } else {
                        C0016.f9 = 56;
                        livePlayActivity = livePlayActivity2;
                        str2 = "ۤۡۢ";
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1753538:
                    livePlayActivity = this.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    str2 = "ۤۡۢ";
                    livePlayActivity2 = livePlayActivity;
                    iM552 = C0016.m643(str2);
                    break;
                case 1754567:
                    if ((C0016.f9 | (C0015.f6 - 1311)) >= 0) {
                        C0015.m553();
                        str3 = "ۥۤۧ";
                        iM552 = C0017.m657(str3);
                    } else {
                        iM552 = C0014.f3 + C0016.f9 + 1750613;
                    }
                    break;
                case 1755585:
                    if (C0014.f3 <= 0) {
                        C0013.f2 = 21;
                        iM552 = C0016.m643("۠۟۠");
                    } else {
                        str3 = "ۨۨۢ";
                        iM552 = C0017.m657(str3);
                    }
                    break;
                case 1755618:
                    O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO(new O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(livePlayActivity2, o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO, 1, 0));
                    if (C0017.f10 * (C0013.f2 | 5450) >= 0) {
                        C0015.f6 = 62;
                        iM552 = C0015.m552("ۧۥۥ");
                    } else {
                        iM552 = C0017.m657("ۥ۟۟");
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x032a  */
    /* JADX WARN: Code duplicated, block: B:145:0x007a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x006f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x016a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x0163 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:38:0x0124  */
    /* JADX WARN: Code duplicated, block: B:40:0x0130  */
    /* JADX WARN: Code duplicated, block: B:99:0x0326  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0012. Please report as an issue. */
    public final void O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00(int i) {
        String string;
        String str;
        boolean zBooleanValue;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String strM627;
        ArrayList arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = null;
        String strM239 = null;
        StringBuilder sb = null;
        String str7 = null;
        String str8 = null;
        Boolean bool = null;
        boolean z = false;
        int iM657 = C0017.m657("ۡۡۦ");
        StringBuilder sb2 = null;
        boolean z2 = false;
        while (true) {
            switch (iM657) {
                case 56321:
                    this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemRemoved(i);
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                    o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.notifyItemRangeChanged(i, o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.f1145O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.size());
                    iM657 = C0014.f3 + C0016.f9 + 1750768;
                    break;
                case 56388:
                    iM657 = (C0016.f9 * C0013.f2) + 1922826;
                    break;
                case 56480:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, C0017.m697(f7short, 67, 7, 1757));
                    if (C0015.f6 / (C0014.f3 * (-2426)) == 0) {
                        str6 = "۟ۦۧ";
                        iM657 = C0017.m657(str6);
                    } else {
                        C0013.f2 = 48;
                        str2 = "ۥۢ۠";
                        iM657 = C0017.m657(str2);
                    }
                    break;
                case 56540:
                    sb.append(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f954O00000OOoOOO00O00o0ooooooooO000ooooO0000.f933O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.f909O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    sb.append(str7);
                    sb.append(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f954O00000OOoOOO00O00o0ooooooooO000ooooO0000.f912O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO);
                    if (C0014.f3 - (C0015.f6 - 3652) <= 0) {
                        C0014.f3 = 11;
                        iM657 = C0013.m152("ۡۤۡ");
                    } else {
                        iM657 = (C0016.f9 | C0017.f10) + 1750726;
                    }
                    break;
                case 1746692:
                    if (C0017.f10 - (C0016.f9 | 3556) >= 0) {
                        str6 = "ۧۡۡ";
                        iM657 = C0017.m657(str6);
                    } else {
                        C0015.m553();
                        str5 = "ۣۡۤ";
                        iM657 = C0013.m152(str5);
                    }
                    break;
                case 1746693:
                case 1748866:
                case 1750781:
                case 1751496:
                    break;
                case 1746848:
                case 1749820:
                    iM657 = (C0017.f10 * C0015.f6) + 2384055;
                    break;
                case 1746912:
                    iM657 = (C0015.f6 * C0016.f9) + 2092370;
                    break;
                case 1746972:
                    sb.append(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f954O00000OOoOOO00O00o0ooooooooO000ooooO0000.f932O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O);
                    strM627 = C0016.m627(f7short, 66, 1, 2029);
                    sb.append(strM627);
                    if (C0016.f9 <= 0) {
                        C0017.m696();
                        str7 = strM627;
                        iM657 = C0016.m643("ۣۤ۟");
                    } else {
                        str7 = strM627;
                        iM657 = 55156 + C0014.f3 + C0017.f10;
                    }
                    break;
                case 1747780:
                    boolean z3 = !z;
                    StringBuilder sb3 = new StringBuilder(strM239);
                    sb3.append(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f954O00000OOoOOO00O00o0ooooooooO000ooooO0000.f932O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O);
                    if ((C0015.f6 ^ (C0015.f6 ^ 7706)) <= 0) {
                        C0016.f9 = 95;
                        iM657 = C0014.m221("۠ۧۢ");
                        sb2 = sb3;
                        z2 = z3;
                    } else {
                        iM657 = C0016.m643("ۧۥۢ");
                        sb2 = sb3;
                        z2 = z3;
                    }
                    break;
                case 1747805:
                    if (i == -1) {
                        str3 = "ۣۧۡ";
                        iM657 = C0016.m643(str3);
                    } else if (C0017.f10 - (C0016.f9 | 3556) >= 0) {
                        str6 = "ۧۡۡ";
                        iM657 = C0017.m657(str6);
                    } else {
                        C0015.m553();
                        str5 = "ۣۡۤ";
                        iM657 = C0013.m152(str5);
                    }
                    break;
                case 1747899:
                    O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o(0, 0);
                    if (C0013.f2 >= 0) {
                    }
                    iM657 = C0015.m552("ۥۥ");
                    break;
                case 1748678:
                    if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O()) {
                        if ((C0015.f6 | (C0013.f2 + 3310)) >= 0) {
                            C0015.f6 = 45;
                            iM657 = C0013.m152("۟۟ۤ");
                        } else {
                            str = "ۡۧۨ";
                            iM657 = C0017.m657(str);
                        }
                    } else if (C0013.m114() <= 0) {
                        C0016.m649();
                        str6 = "ۢۡ۠";
                        iM657 = C0017.m657(str6);
                    } else {
                        iM657 = (C0016.f9 / C0014.f3) + 1747805;
                    }
                    break;
                case 1748766:
                    sb2.append(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f954O00000OOoOOO00O00o0ooooooooO000ooooO0000.f912O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO);
                    sb2.append(str7);
                    sb2.append(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f942O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo);
                    str4 = "ۦۤۡ";
                    iM657 = C0015.m552(str4);
                    break;
                case 1749764:
                    zBooleanValue = z;
                    z = zBooleanValue;
                    iM657 = (-1752296) ^ (C0015.f6 | C0014.f3);
                    break;
                case 1749796:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo();
                    bool = Boolean.FALSE;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.getClass();
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                    iM657 = C0013.m152("ۤۦۦ");
                    break;
                case 1750536:
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f947O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = z2;
                    this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(i, 0);
                    O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f881O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo) O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f880O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.get(0)).f910O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 78;
                        iM657 = C0015.m552("ۢۦۨ");
                    } else {
                        string = str8;
                        str = "۟۟ۥ";
                        str8 = string;
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1750688:
                    if (C0013.m114() <= 0) {
                        C0016.m649();
                        str3 = "ۣۦۦ";
                    } else {
                        str3 = "ۥۥ";
                    }
                    iM657 = C0016.m643(str3);
                    break;
                case 1750719:
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO) arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO.get(i);
                    strM239 = C0014.m239(f7short, 60, 6, 1001);
                    sb = new StringBuilder(strM239);
                    if (C0015.f6 / (C0014.f3 + 1643) == 0) {
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM657 = (-2069002) ^ (C0016.f9 * C0015.f6);
                    } else {
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM657 = C0013.m152("ۤۦۦ");
                    }
                    break;
                case 1751685:
                    sb.append(str7);
                    sb.append(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f942O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo);
                    string = sb.toString();
                    if ((C0015.f6 | (C0017.f10 * 7534)) >= 0) {
                        str = "۟۟ۥ";
                        str8 = string;
                        iM657 = C0017.m657(str);
                    } else {
                        str8 = string;
                        iM657 = 1749796 + (C0016.f9 - C0016.f9);
                    }
                    break;
                case 1751715:
                    if (f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo != 0 || this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.f1145O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.size() <= i) {
                        if (C0013.m114() <= 0) {
                            C0016.m649();
                            str3 = "ۣۦۦ";
                        } else {
                            str3 = "ۥۥ";
                        }
                        iM657 = C0016.m643(str3);
                    } else {
                        this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.f1145O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.remove(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2);
                        iM657 = C0014.f3 * (C0013.f2 ^ 1587) >= 0 ? C0016.m643("ۣۧۡ") : C0013.m152("۠ۡ");
                    }
                    break;
                case 1751716:
                    zBooleanValue = ((Boolean) Hawk.get(str8, bool)).booleanValue();
                    if (zBooleanValue) {
                        O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(0, 0).remove(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2);
                        z = zBooleanValue;
                        iM657 = C0017.m657(C0016.f9 % (C0017.f10 + 90) <= 0 ? "ۥۧۧ" : "ۤۦۥ");
                    } else {
                        z = zBooleanValue;
                        iM657 = (-1752296) ^ (C0015.f6 | C0014.f3);
                    }
                    break;
                case 1751773:
                    if (!this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.f1145O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.isEmpty()) {
                        if (C0013.m114() <= 0) {
                            C0016.m649();
                            str3 = "ۣۦۦ";
                        } else {
                            str3 = "ۥۥ";
                        }
                        iM657 = C0016.m643(str3);
                    } else if ((C0014.f3 | C0014.f3 | 6519) <= 0) {
                        C0017.m696();
                        iM657 = C0017.m657("ۨۡۥ");
                    } else {
                        iM657 = (C0014.f3 / C0014.f3) + 1747898;
                    }
                    break;
                case 1752547:
                    if (f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo == 0) {
                        iM657 = (C0017.f10 * C0015.f6) + 2384055;
                    } else {
                        O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(0, 0).add(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2);
                        str2 = "ۨۡۥ";
                        iM657 = C0017.m657(str2);
                    }
                    break;
                case 1752709:
                    if (C0013.m114() <= 0) {
                        C0016.m649();
                        str6 = "ۢۡ۠";
                        iM657 = C0017.m657(str6);
                    } else {
                        iM657 = (C0016.f9 / C0014.f3) + 1747805;
                    }
                    break;
                case 1753571:
                    String string2 = sb2.toString();
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(string2, Boolean.valueOf(z2));
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                    } else {
                        iM657 = (C0016.f9 * C0013.f2) + 1924684;
                    }
                    break;
                case 1754439:
                    arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO = O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo);
                    if (i < arrayListO000000oooOoo00ooo0O0000000o00O0Oooo0OOO.size()) {
                        if (C0013.f2 >= 0) {
                            str4 = "ۦۣۧ";
                        } else {
                            str4 = "ۣۥۡ";
                        }
                        iM657 = C0015.m552(str4);
                    } else {
                        strM627 = str7;
                        str7 = strM627;
                        iM657 = C0016.m643("ۣۤ۟");
                    }
                    break;
                case 1754564:
                    sb2.append(str7);
                    sb2.append(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f954O00000OOoOOO00O00o0ooooooooO000ooooO0000.f933O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.f909O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    sb2.append(str7);
                    str5 = "ۡۤۡ";
                    iM657 = C0013.m152(str5);
                    break;
                case 1754569:
                    if (C0013.f2 >= 0) {
                        str4 = "ۦۣۧ";
                    } else {
                        str4 = "ۣۥۡ";
                    }
                    iM657 = C0015.m552(str4);
                    break;
                case 1755404:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, C0017.m697(f7short, 74, 5, 1517));
                    iM657 = C0015.m553() >= 0 ? C0014.m221("ۧۥۢ") : (C0013.f2 % C0017.f10) + 1748174;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:197:0x036f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:199:0x0369 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x0156 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:215:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:216:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:217:0x025e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:220:0x026e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0021. Please report as an issue. */
    public final void O00000OOoOOO00O00o0ooooooooO000ooooO0000(boolean z, ArrayList arrayList) {
        int i;
        String str;
        String str2;
        String str3;
        String str4;
        int i2;
        boolean z2;
        String str5;
        LinearLayout linearLayout;
        LinearLayout linearLayout2;
        int i3;
        String str6;
        int i4;
        String str7;
        boolean z3;
        String str8;
        Object obj;
        int i5;
        String str9;
        int i6;
        boolean z4 = false;
        boolean z5 = false;
        LinearLayout linearLayout3 = null;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        CustomRecyclerView customRecyclerView = null;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        LinearLayout linearLayout4 = null;
        int i14 = 0;
        int i15 = 0;
        boolean z6 = false;
        int iM657 = C0017.m657("ۨ۠ۦ");
        boolean z7 = false;
        boolean z8 = false;
        boolean z9 = false;
        while (true) {
            switch (iM657) {
                case 56447:
                    i9 = 8;
                    iM657 = (C0014.f3 ^ C0015.f6) ^ (-1750963);
                    break;
                case 56451:
                    if (C0016.f9 % (C0015.f6 * 2705) <= 0) {
                        str7 = "ۧ۟ۧ";
                        iM657 = C0017.m657(str7);
                    } else {
                        C0017.f10 = 55;
                        str4 = "ۢۡۥ";
                        i2 = i10;
                        iM657 = C0015.m552(str4);
                        i10 = i2;
                    }
                    break;
                case 56567:
                    z9 = z8;
                    iM657 = (C0016.f9 / C0016.f9) + 1752678;
                    break;
                case 1746757:
                case 1752647:
                    if (C0017.f10 <= 0) {
                        str8 = "ۡۡۢ";
                        iM657 = C0013.m152(str8);
                    } else {
                        iM657 = (C0016.f9 / C0014.f3) ^ 1752484;
                    }
                    break;
                case 1746906:
                case 1752709:
                    iM657 = (C0014.f3 / C0013.f2) ^ (-1754478);
                    break;
                case 1746936:
                case 1753476:
                    if (C0016.f9 % (C0013.f2 % 4598) <= 0) {
                        C0017.m696();
                        str = "ۤۨۧ";
                        iM657 = C0017.m657(str);
                    } else {
                        iM657 = (C0014.f3 | C0013.f2) ^ (-1750890);
                    }
                    break;
                case 1747839:
                    if (z) {
                        i8 = 0;
                        iM657 = (C0015.f6 ^ C0016.f9) ^ (-1755927);
                    } else if (C0016.f9 > 0) {
                        C0013.m114();
                        str7 = "ۥۧ";
                        iM657 = C0017.m657(str7);
                    } else {
                        str = "ۣۤ";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1747866:
                case 1755372:
                    if (C0015.f6 / (C0017.f10 ^ (-9068)) != 0) {
                        C0016.f9 = 54;
                        str3 = "ۡ۟ۧ";
                        iM657 = C0016.m643(str3);
                    } else {
                        iM657 = (C0016.f9 ^ C0017.f10) ^ 1749394;
                    }
                    break;
                case 1747932:
                    if (z7) {
                        iM657 = C0014.f3 + C0017.f10 + 1748288;
                        i15 = i7;
                    } else {
                        i = i7;
                        if ((C0015.f6 | (C0013.f2 * (-2240))) >= 0) {
                            str6 = "ۥۣۨ";
                            i15 = i;
                            iM657 = C0017.m657(str6);
                        } else {
                            iM657 = (C0013.f2 - C0016.f9) + 1750632;
                            i15 = i;
                        }
                    }
                    break;
                case 1749639:
                    iM657 = (C0014.f3 / C0015.f6) + 1749796;
                    i15 = i14;
                    break;
                case 1749672:
                    if (z) {
                        i = i7;
                        if ((C0015.f6 | (C0013.f2 * (-2240))) >= 0) {
                            str6 = "ۥۣۨ";
                            i15 = i;
                        } else {
                            iM657 = (C0013.f2 - C0016.f9) + 1750632;
                            i15 = i;
                        }
                    } else {
                        str6 = "ۦۨۥ";
                        i15 = i7;
                    }
                    iM657 = C0017.m657(str6);
                    break;
                case 1749729:
                    if (C0015.f6 >= 0) {
                        z9 = z6;
                        iM657 = C0016.m643("ۨ۟ۦ");
                    } else {
                        z9 = z6;
                        iM657 = (C0017.f10 % C0013.f2) + 1754444;
                    }
                    break;
                case 1749789:
                    linearLayout3.setVisibility(i10);
                    customRecyclerView = this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    str = "ۦۤۨ";
                    iM657 = C0017.m657(str);
                    break;
                case 1749796:
                    linearLayout4.setVisibility(i15);
                    f3049O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00 = z;
                    iM657 = (C0017.f10 - C0016.f9) + 1750369;
                    break;
                case 1749823:
                    z4 = false;
                    if (C0015.f6 + (C0016.f9 ^ 6107) <= 0) {
                        C0017.f10 = 47;
                        iM657 = C0014.m221("۠ۨۤ");
                    } else {
                        str2 = "ۣ۟۟";
                        iM657 = C0014.m221(str2);
                    }
                    break;
                case 1750531:
                    if (C0013.f2 / (C0017.f10 - 7765) != 0) {
                        iM657 = C0016.m643("۟ۡۧ");
                        z5 = z4;
                    } else {
                        z3 = z4;
                        str9 = "ۣۦۤ";
                        i6 = i14;
                        z5 = z3;
                        i14 = i6;
                        iM657 = C0013.m152(str9);
                    }
                    break;
                case 1750628:
                    if (z7 || z) {
                        iM657 = (C0013.f2 * C0016.f9) + 1923971;
                    } else if (C0017.f10 - (C0013.f2 ^ 2590) <= 0) {
                        C0015.m553();
                        iM657 = C0014.m221("ۦۣ۠");
                    } else {
                        iM657 = C0015.f6 + C0017.f10 + 1752508;
                    }
                    break;
                case 1750663:
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 76;
                        iM657 = C0017.m657("ۦۤۨ");
                        i10 = i9;
                    } else {
                        str4 = "ۢۦۡ";
                        i2 = i9;
                        iM657 = C0015.m552(str4);
                        i10 = i2;
                    }
                    break;
                case 1750748:
                    if (!z7 || z) {
                        if (C0013.f2 - (C0013.f2 / (-8866)) >= 0) {
                            C0014.f3 = 13;
                            str2 = "ۣۤۥ";
                            iM657 = C0014.m221(str2);
                        } else {
                            iM657 = (C0015.f6 % C0014.f3) + 1754593;
                        }
                    } else if (C0013.f2 >= 0) {
                        C0013.m114();
                        iM657 = C0016.m643("ۦۥۥ");
                    } else {
                        str2 = "ۨ۟";
                        iM657 = C0014.m221(str2);
                    }
                    break;
                case 1750753:
                    linearLayout2 = this.f3084O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;
                    i3 = 8;
                    if (C0013.f2 >= 0) {
                        linearLayout3 = linearLayout2;
                        i7 = 8;
                        iM657 = C0016.m643("ۥۤۦ");
                    } else {
                        linearLayout3 = linearLayout2;
                        i7 = i3;
                        iM657 = C0013.m152("۠ۥۤ");
                    }
                    break;
                case 1750756:
                    this.f3103O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o.f1375O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setValue(arrayList);
                    iM657 = (C0013.f2 / C0017.f10) + 1755343;
                    break;
                case 1751494:
                    i = i15;
                    if ((C0015.f6 | (C0013.f2 * (-2240))) >= 0) {
                        str6 = "ۥۣۨ";
                        i15 = i;
                        iM657 = C0017.m657(str6);
                    } else {
                        iM657 = (C0013.f2 - C0016.f9) + 1750632;
                        i15 = i;
                    }
                    break;
                case 1752484:
                    customRecyclerView.setVisibility(i13);
                    linearLayout = this.f3083O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;
                    str5 = "۠ۨۤ";
                    z2 = z6;
                    linearLayout4 = linearLayout;
                    z6 = z2;
                    iM657 = C0013.m152(str5);
                    break;
                case 1752485:
                    str6 = "ۦۣ۠";
                    i13 = i11;
                    iM657 = C0017.m657(str6);
                    break;
                case 1752554:
                    z5 = true;
                    if (C0013.f2 % (C0016.f9 | 8519) >= 0) {
                        C0014.m223();
                        iM657 = C0016.m643("ۢۦۨ");
                    } else {
                        str3 = "ۦۦۤ";
                        iM657 = C0016.m643(str3);
                    }
                    break;
                case 1752615:
                    if (C0013.f2 - (C0013.f2 / (-8866)) >= 0) {
                        C0014.f3 = 13;
                        str2 = "ۣۤۥ";
                        iM657 = C0014.m221(str2);
                    } else {
                        iM657 = (C0015.f6 % C0014.f3) + 1754593;
                    }
                    break;
                case 1752679:
                    if (C0017.f10 * (C0015.f6 - 3611) >= 0) {
                        C0017.m696();
                        iM657 = C0015.m552("۟ۦۡ");
                    } else {
                        str2 = "ۥۧۧ";
                        iM657 = C0014.m221(str2);
                    }
                    break;
                case 1752704:
                    iM657 = (C0014.f3 * C0017.f10) + 1293151;
                    break;
                case 1753449:
                    obj = "ۥۥۧ";
                    i5 = i14;
                    i14 = i5;
                    iM657 = C0013.m152(obj);
                    break;
                case 1753578:
                    if (z5) {
                        i11 = 0;
                        if (C0013.f2 * (C0013.f2 - 9787) > 0) {
                            str8 = "ۥ۠۠";
                            iM657 = C0013.m152(str8);
                        } else {
                            C0017.m696();
                            z3 = z5;
                            str9 = "ۣۦۤ";
                            i6 = i14;
                            z5 = z3;
                            i14 = i6;
                            iM657 = C0013.m152(str9);
                        }
                    } else if (C0016.f9 % (C0015.f6 * 2705) <= 0) {
                        str7 = "ۧ۟ۧ";
                        iM657 = C0017.m657(str7);
                    } else {
                        C0017.f10 = 55;
                        str4 = "ۢۡۥ";
                        i2 = i10;
                        iM657 = C0015.m552(str4);
                        i10 = i2;
                    }
                    break;
                case 1753606:
                    iM657 = (C0014.f3 / C0015.f6) + 1755372;
                    break;
                case 1753609:
                    if (C0015.f6 < 0) {
                        i4 = i14;
                        i13 = i12;
                        obj = "ۥ۠۟";
                        i5 = i4;
                        i14 = i5;
                        iM657 = C0013.m152(obj);
                    } else {
                        C0015.m553();
                        linearLayout2 = linearLayout3;
                        i3 = i7;
                        i13 = i12;
                        linearLayout3 = linearLayout2;
                        i7 = i3;
                        iM657 = C0013.m152("۠ۥۤ");
                    }
                    break;
                case 1753631:
                    if (C0016.f9 > 0) {
                        str = "ۣۤ";
                        iM657 = C0017.m657(str);
                    } else {
                        C0013.m114();
                        str7 = "ۥۧ";
                        iM657 = C0017.m657(str7);
                    }
                    break;
                case 1753636:
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 4;
                        iM657 = C0017.m657("ۤۧ");
                    } else {
                        iM657 = (C0014.f3 | C0013.f2) ^ (-1746545);
                    }
                    break;
                case 1753699:
                    i4 = 0;
                    if (C0015.m553() < 0) {
                        str9 = "ۢۡۦ";
                        i6 = 0;
                        i14 = i6;
                        iM657 = C0013.m152(str9);
                    } else {
                        C0017.f10 = 1;
                        obj = "ۥ۠۟";
                        i5 = i4;
                        i14 = i5;
                        iM657 = C0013.m152(obj);
                    }
                    break;
                case 1754381:
                    z2 = false;
                    if ((C0016.f9 ^ (C0014.f3 % (-6025))) <= 0) {
                        C0017.m696();
                        str5 = "ۢۧۤ";
                        linearLayout = linearLayout4;
                        linearLayout4 = linearLayout;
                        z6 = z2;
                        iM657 = C0013.m152(str5);
                    } else {
                        z6 = false;
                        iM657 = (C0017.f10 | C0013.f2) ^ (-1749610);
                    }
                    break;
                case 1754383:
                    i12 = 8;
                    if (C0016.f9 % (C0013.f2 + 2466) <= 0) {
                        C0013.m114();
                        iM657 = C0016.m643("ۣۢۤ");
                    } else {
                        iM657 = C0013.m152("ۦۥۨ");
                    }
                    break;
                case 1754477:
                    f3050O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO = z9;
                    iM657 = z5 ? (C0017.f10 | C0014.f3) + 1749933 : (C0015.f6 % C0017.f10) ^ (-1756106);
                    break;
                case 1755343:
                    break;
                case 1755374:
                    boolean zIsEmpty = arrayList.isEmpty();
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                        z7 = zIsEmpty;
                        z8 = true;
                        iM657 = C0013.m152("ۧۢۨ");
                    } else {
                        z7 = zIsEmpty;
                        z8 = true;
                        iM657 = C0014.m221("ۣۣۢ");
                    }
                    break;
                case 1755433:
                    break;
                case 1755497:
                    iM657 = (C0013.f2 * C0016.f9) + 1923971;
                    break;
                case 1755562:
                    iM657 = (C0017.f10 | C0016.f9) ^ 1753529;
                    i10 = i8;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:86:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    public final void O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO(int i, int i2) {
        String str;
        String str2;
        String str3;
        String str4;
        int iM152 = C0013.m152("۠ۥۧ");
        int i3 = 0;
        while (true) {
            switch (iM152) {
                case 56359:
                    if (i == f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo) {
                        str4 = "ۤ۟ۦ";
                        iM152 = C0015.m552(str4);
                    } else if (C0016.f9 <= 0) {
                        C0014.m223();
                        str3 = "ۥۥۣ";
                        iM152 = C0013.m152(str3);
                    } else {
                        iM152 = (C0016.f9 ^ C0015.f6) ^ (-1750431);
                    }
                    break;
                case 56447:
                    f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = -1;
                    iM152 = C0016.m643(C0013.f2 >= 0 ? "ۧ۠" : "ۡ۟ۦ");
                    break;
                case 56477:
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 98;
                        str4 = "۠ۡۥ";
                        iM152 = C0015.m552(str4);
                    } else {
                        iM152 = (C0017.f10 / C0016.f9) + 1747841;
                    }
                    break;
                case 56537:
                case 1747897:
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 65;
                        str2 = "ۦۤۢ";
                        iM152 = C0016.m643(str2);
                    } else {
                        iM152 = C0016.f9 + C0015.f6 + 1748949;
                    }
                    break;
                case 1747842:
                    if (i2 < 0) {
                        iM152 = C0016.f9 % (C0015.f6 % 6525) <= 0 ? C0013.m152("ۤۡ۟") : (C0013.f2 / C0013.f2) + 1748794;
                    } else if ((C0016.f9 | (C0014.f3 / 5736)) <= 0) {
                        C0013.m114();
                        iM152 = C0017.m657("ۣۢۤ");
                    } else {
                        iM152 = C0014.m221("ۤۡ۟");
                    }
                    break;
                case 1748616:
                case 1748795:
                    break;
                case 1748735:
                    iM152 = i3 != -1 ? (C0014.f3 % C0015.f6) + 1750251 : C0017.m657("ۤ۟ۧ");
                    break;
                case 1750564:
                    break;
                case 1750814:
                    this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, i3 - 4));
                    iM152 = C0013.m114() <= 0 ? C0017.m657("ۣۤ") : (C0013.f2 - C0015.f6) + 1751119;
                    break;
                case 1750818:
                    this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(0);
                    str3 = "ۣۤ";
                    iM152 = C0013.m152(str3);
                    break;
                case 1751495:
                    if (C0016.f9 <= 0) {
                        C0014.m223();
                        str3 = "ۥۥۣ";
                        iM152 = C0013.m152(str3);
                    } else {
                        iM152 = (C0016.f9 ^ C0015.f6) ^ (-1750431);
                    }
                    break;
                case 1751499:
                    if (i2 == f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo) {
                        iM152 = C0015.m553() >= 0 ? C0013.m152("ۣۡۡ") : C0016.m643("ۦۡۡ");
                    } else if (C0016.f9 <= 0) {
                        C0014.m223();
                        str3 = "ۥۥۣ";
                        iM152 = C0013.m152(str3);
                    } else {
                        iM152 = (C0016.f9 ^ C0015.f6) ^ (-1750431);
                    }
                    break;
                case 1751500:
                    f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;
                    iM152 = (C0013.f2 ^ (C0014.f3 * (-123))) <= 0 ? C0016.m643("ۤ۟ۢ") : (C0015.f6 * C0017.f10) + 2389881;
                    break;
                case 1751554:
                    O00000OOoOOO00O00o0ooooooooO000ooooO0000(O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo(i, i2), O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(i, i2));
                    if (C0013.f2 / (C0014.f3 * (-8761)) == 0) {
                        str2 = "ۡۨ";
                        iM152 = C0016.m643(str2);
                    } else {
                        str = "ۡۥ۟";
                        iM152 = C0016.m643(str);
                    }
                    break;
                case 1752489:
                    if ((C0016.f9 | (C0014.f3 / 5736)) <= 0) {
                        C0013.m114();
                        iM152 = C0017.m657("ۣۢۤ");
                    } else {
                        iM152 = C0014.m221("ۤۡ۟");
                    }
                    break;
                case 1753478:
                    i3 = f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;
                    str = "ۣۡۡ";
                    iM152 = C0016.m643(str);
                    break;
                case 1753606:
                    if (C0015.f6 < 0) {
                        str3 = "ۧ۠";
                        iM152 = C0013.m152(str3);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    public final void O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o(int i, int i2) {
        boolean z = false;
        int iM643 = C0016.m643("ۢ۟ۦ");
        ArrayList arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = null;
        ArrayList arrayList = null;
        while (true) {
            switch (iM643) {
                case 1747650:
                    this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo);
                    if (C0013.f2 + (C0013.f2 % 5307) >= 0) {
                        C0016.m649();
                    } else {
                        iM643 = (C0013.f2 - C0017.f10) ^ (-1747584);
                    }
                    break;
                case 1747933:
                    boolean zO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo(i, i2);
                    iM643 = 1747602 + C0013.f2 + C0016.f9;
                    z = zO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                    continue;
                case 1748641:
                    return;
                case 1748673:
                    O00000OOoOOO00O00o0ooooooooO000ooooO0000(z, arrayList);
                    iM643 = (C0015.f6 | C0016.f9) ^ (-1748134);
                    continue;
                case 1749577:
                    arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(i);
                    if (C0014.f3 * C0014.f3 * (-5056) >= 0) {
                        C0014.f3 = 6;
                        iM643 = C0016.m643("ۡۡۡ");
                    }
                    break;
                case 1749609:
                    if (C0014.f3 * (C0014.f3 | (-2971)) >= 0) {
                        iM643 = C0014.m221("ۦۢۨ");
                    } else {
                        iM643 = (C0013.f2 % C0015.f6) ^ (-1749953);
                        continue;
                    }
                    break;
                case 1755526:
                    ArrayList arrayListO000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(i, i2);
                    if ((C0017.f10 ^ (C0014.f3 + 4000)) <= 0) {
                        C0015.m553();
                    }
                    iM643 = C0016.m643("۠ۨۥ");
                    arrayList = arrayListO000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    continue;
                default:
                    continue;
            }
            iM643 = C0014.m221("ۨۥۣ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x00b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x01bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01b4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000f. Please report as an issue. */
    public final void O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(int i) {
        String str;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
        String str2;
        String str3;
        Handler handler;
        O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
        int iM221 = C0014.m221("ۢۦۨ");
        TextView textView = null;
        O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = null;
        Handler handler2 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = null;
        StringBuilder sb = null;
        while (true) {
            switch (iM221) {
                case 56326:
                    this.f3085O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.setVisibility(0);
                    if (C0017.f10 - (C0014.f3 % 5248) <= 0) {
                        C0015.f6 = 56;
                        iM221 = C0017.m657("ۦۤۦ");
                    } else {
                        iM221 = (C0017.f10 % C0015.f6) + 1746771;
                    }
                    break;
                case 56413:
                    sb = new StringBuilder(C0014.m239(f7short, 79, 3, 1438));
                    o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2;
                    iM221 = C0013.m152("ۣۥ۟");
                    o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                    break;
                case 56448:
                    break;
                case 1746817:
                    if ((C0016.f9 | (C0015.f6 / 5112)) > 0) {
                        iM221 = (C0016.f9 / C0013.f2) + 1751774;
                    } else {
                        str3 = "ۤۦۤ";
                        iM221 = C0016.m643(str3);
                    }
                    break;
                case 1746845:
                    sb.append(C0017.m697(f7short, 82, 1, 758));
                    iM221 = C0016.m643("ۢۨ۠");
                    break;
                case 1746971:
                    handler2.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2);
                    if (C0015.f6 * (C0015.f6 | 9756) <= 0) {
                        C0014.m223();
                        iM221 = C0015.m552("ۤۨۡ");
                    } else {
                        iM221 = (C0015.f6 ^ C0014.f3) + 1751029;
                    }
                    break;
                case 1747836:
                    this.f3087O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0.setText(o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2.f897O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o);
                    str2 = "ۥۦۨ";
                    iM221 = C0014.m221(str2);
                    break;
                case 1747869:
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                        iM221 = C0017.m657("ۨۦۣ");
                    } else {
                        iM221 = (C0013.f2 - C0016.f9) ^ (-1752743);
                    }
                    break;
                case 1748889:
                    handler = this.f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000;
                    iM221 = C0013.m152("ۨۤۡ");
                    handler2 = handler;
                    break;
                case 1749796:
                    if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0()) {
                        if (C0014.f3 + (C0016.f9 - 1650) >= 0) {
                            handler = handler2;
                            iM221 = C0013.m152("ۨۤۡ");
                            handler2 = handler;
                        } else {
                            iM221 = (C0015.f6 - C0017.f10) + 1753245;
                        }
                    } else if (C0017.f10 <= 0) {
                        C0015.m553();
                        iM221 = C0017.m657("ۨۦۣ");
                    } else {
                        iM221 = (C0013.f2 - C0016.f9) ^ (-1752743);
                    }
                    break;
                case 1749850:
                    sb.append(o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2.f899O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0);
                    iM221 = C0017.f10 - (C0017.f10 + (-7620)) <= 0 ? C0014.m221("ۨۢۤ") : C0017.m657("ۧۦۦ");
                    break;
                case 1750717:
                    sb.append(o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2.f898O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo);
                    if (C0015.f6 < 0) {
                        str2 = "۟ۤۢ";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                case 1750719:
                    handler2.postDelayed(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2, 5000L);
                    if (C0017.f10 % (C0013.f2 - 5032) <= 0) {
                        C0013.f2 = 80;
                        iM221 = C0015.m552("ۤۤۡ");
                    } else {
                        str3 = "ۤۤ";
                        iM221 = C0016.m643(str3);
                    }
                    break;
                case 1751649:
                    o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o) this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.f1155O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(i);
                    if (C0015.f6 + (C0015.f6 | (-5220)) < 0) {
                        str2 = "۠ۥۡ";
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                        iM221 = C0014.m221(str2);
                    } else {
                        C0017.f10 = 81;
                        str = "۠ۦ";
                        iM221 = C0014.m221(str);
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    }
                    break;
                case 1751711:
                    if (this.f3085O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.getVisibility() != 0) {
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2;
                        str = "۠ۦ";
                        iM221 = C0014.m221(str);
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    } else if (C0014.f3 <= 0) {
                        C0017.f10 = 3;
                        str2 = "ۣ۟ۡ";
                        iM221 = C0014.m221(str2);
                    } else {
                        iM221 = (C0015.f6 + C0013.f2) ^ (-1747722);
                    }
                    break;
                case 1751714:
                    this.f3086O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0.setText(o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2.f900O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO);
                    if (C0016.f9 <= 0) {
                        C0016.m649();
                        iM221 = C0013.m152("ۡۨ۠");
                    } else {
                        iM221 = (C0016.f9 / C0015.f6) ^ 1751711;
                    }
                    break;
                case 1751773:
                case 1755434:
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 3;
                        str2 = "ۣ۟ۡ";
                        iM221 = C0014.m221(str2);
                    } else {
                        iM221 = (C0015.f6 + C0013.f2) ^ (-1747722);
                    }
                    break;
                case 1752549:
                    if (this.f3085O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.getVisibility() != 8) {
                        if (C0014.f3 / (C0014.f3 * (-5396)) != 0) {
                            C0017.f10 = 21;
                            iM221 = C0017.m657("ۥۦۨ");
                        } else {
                            iM221 = C0017.m657("ۦۤۦ");
                        }
                    } else if (C0014.f3 <= 0) {
                        C0017.f10 = 3;
                        str2 = "ۣ۟ۡ";
                        iM221 = C0014.m221(str2);
                    } else {
                        iM221 = (C0015.f6 + C0013.f2) ^ (-1747722);
                    }
                    break;
                case 1752679:
                    TextView textView2 = this.f3088O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O;
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                    }
                    iM221 = C0016.m643("ۣ۠");
                    textView = textView2;
                    break;
                case 1753576:
                    this.f3085O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.setVisibility(8);
                    if (C0013.f2 - (C0013.f2 % 6803) != 0) {
                        C0016.f9 = 33;
                        iM221 = C0016.m643("۟ۤۢ");
                    } else {
                        str = "ۡۨ۠";
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2;
                        iM221 = C0014.m221(str);
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    }
                    break;
                case 1753631:
                    iM221 = (C0016.f9 ^ C0013.f2) ^ (-1749784);
                    break;
                case 1754599:
                    textView.setText(sb.toString());
                    str3 = "ۤۦۤ";
                    iM221 = C0016.m643(str3);
                    break;
                case 1755493:
                    o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = this.f3109O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo;
                    if (C0016.m649() < 0) {
                        str2 = "۟ۨۤ";
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                        iM221 = C0014.m221(str2);
                    } else {
                        iM221 = C0013.m152("ۣۥ۟");
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x00f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:192:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x03ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x0356 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x03a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:226:0x033c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:227:0x0330 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:228:0x034e A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000f. Please report as an issue. */
    public final void O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0() {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        String str;
        String str2;
        ViewGroup.LayoutParams layoutParams3;
        String str3;
        String str4;
        String str5;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5 = null;
        ViewGroup.LayoutParams layoutParams6 = null;
        ViewGroup.LayoutParams layoutParams7 = null;
        ViewGroup.LayoutParams layoutParams8 = null;
        ViewGroup.LayoutParams layoutParams9 = null;
        ViewGroup.LayoutParams layoutParams10 = null;
        ViewGroup.LayoutParams layoutParams11 = null;
        int iM221 = C0014.m221("ۤ۠ۢ");
        ViewGroup.LayoutParams layoutParams12 = null;
        while (true) {
            switch (iM221) {
                case 56386:
                    this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setLayoutParams(layoutParams7);
                    layoutParams8 = this.f3081O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.getLayoutParams();
                    if (C0014.f3 / (C0014.f3 * (-1174)) != 0) {
                        layoutParams = layoutParams5;
                        iM221 = C0017.m657("ۦۢۧ");
                        layoutParams5 = layoutParams;
                    } else {
                        iM221 = (C0014.f3 + C0013.f2) ^ 1748968;
                    }
                    break;
                case 56416:
                case 1747717:
                case 1749699:
                case 1752734:
                    str4 = "ۣۧۧ";
                    iM221 = C0017.m657(str4);
                    break;
                case 1746935:
                    layoutParams4 = this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.getLayoutParams();
                    layoutParams4.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0013.m171(f7short, 175, 4, 416));
                    if (C0017.f10 - (C0016.f9 % 8283) > 0) {
                        str5 = "ۥۡۦ";
                        iM221 = C0014.m221(str5);
                        layoutParams10 = layoutParams4;
                    } else {
                        C0016.m649();
                        iM221 = C0016.m643("ۣ۠ۦ");
                        layoutParams10 = layoutParams4;
                    }
                    break;
                case 1746938:
                    layoutParams7 = this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.getLayoutParams();
                    layoutParams7.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0014.m239(f7short, 94, 7, 2102));
                    iM221 = (C0017.f10 ^ (C0016.f9 / 4735)) <= 0 ? C0015.m552("ۦۧ۟") : (C0016.f9 | C0015.f6) + 56903;
                    break;
                case 1746969:
                    this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o = new TextView(this.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    if (C0017.f10 > 0) {
                        str = "ۢ۠ۥ";
                        iM221 = C0017.m657(str);
                    } else {
                        C0015.m553();
                        layoutParams2 = layoutParams9;
                        iM221 = C0016.m643("ۨۨ۠");
                        layoutParams9 = layoutParams2;
                    }
                    break;
                case 1747651:
                    layoutParams8.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0017.m697(f7short, 119, 18, 807));
                    iM221 = C0015.m552("ۣ۠ۤ");
                    break;
                case 1747777:
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 12;
                        iM221 = C0014.m221("۟ۧ۟");
                    } else {
                        iM221 = C0015.m552("ۥۨۡ");
                    }
                    break;
                case 1747779:
                    if (C0017.f10 * C0017.f10 * (-6246) <= 0) {
                        iM221 = C0017.m657("ۢۤ");
                    } else {
                        str3 = "۠ۡۦ";
                        layoutParams3 = layoutParams11;
                        iM221 = C0014.m221(str3);
                        layoutParams11 = layoutParams3;
                    }
                    break;
                case 1747843:
                    break;
                case 1748709:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        str = "۠۟ۦ";
                        iM221 = C0017.m657(str);
                    } else {
                        iM221 = C0014.f3 + C0016.f9 + 1750521;
                    }
                    break;
                case 1748801:
                    if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O() && !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000()) {
                        iM221 = (C0013.f2 | C0016.f9) ^ (-1755432);
                    } else if ((C0017.f10 ^ (C0013.f2 / 807)) <= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۨۡ۟");
                    } else {
                        iM221 = C0017.m657("ۦ۟ۢ");
                    }
                    break;
                case 1748866:
                    if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O() || !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000()) {
                        str4 = "ۣۧۧ";
                        iM221 = C0017.m657(str4);
                    } else {
                        iM221 = C0016.f9 / (C0013.f2 ^ 1128) != 0 ? C0015.m552("ۣۣ") : (C0016.f9 / C0013.f2) + 1753703;
                    }
                    break;
                case 1749607:
                    this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.setTextSize(0, O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000() + O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o.f1435O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO);
                    if (C0013.f2 - (C0014.f3 + 6817) >= 0) {
                        C0013.f2 = 87;
                        iM221 = C0015.m552("ۨ۠ۦ");
                    } else {
                        str2 = "ۧ۠ۨ";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                case 1749703:
                    if (C0017.f10 - (C0017.f10 ^ (-387)) <= 0) {
                        C0015.m553();
                        str2 = "ۣۤۡ";
                        iM221 = C0014.m221(str2);
                    } else {
                        iM221 = (C0013.f2 / C0015.f6) ^ 1755342;
                    }
                    break;
                case 1750537:
                    if ((C0015.f6 | (C0014.f3 * (-651))) >= 0) {
                        C0013.m114();
                        str3 = "ۦ۟ۡ";
                        layoutParams3 = layoutParams11;
                        iM221 = C0014.m221(str3);
                        layoutParams11 = layoutParams3;
                    } else {
                        iM221 = C0016.f9 + C0017.f10 + 1747603;
                    }
                    break;
                case 1750567:
                    if (C0017.f10 - (C0013.f2 % (-8001)) <= 0) {
                        C0017.f10 = 35;
                        str4 = "ۡۦۣ";
                        iM221 = C0017.m657(str4);
                    } else {
                        iM221 = (C0016.f9 / C0016.f9) + 1749606;
                    }
                    break;
                case 1751526:
                    if (this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o == null) {
                        iM221 = (C0016.f9 ^ C0013.f2) + 1747021;
                    } else if (C0017.f10 - (C0013.f2 % (-8001)) <= 0) {
                        C0017.f10 = 35;
                        str4 = "ۡۦۣ";
                        iM221 = C0017.m657(str4);
                    } else {
                        iM221 = (C0016.f9 / C0016.f9) + 1749606;
                    }
                    break;
                case 1751713:
                    if (C0017.f10 + (C0014.f3 * 4052) <= 0) {
                        iM221 = C0015.m552("ۥۨۡ");
                    } else {
                        str = "ۣۢۤ";
                        iM221 = C0017.m657(str);
                    }
                    break;
                case 1751748:
                    if ((C0017.f10 ^ (C0013.f2 / 807)) <= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۨۡ۟");
                    } else {
                        iM221 = C0017.m657("ۦ۟ۢ");
                    }
                    break;
                case 1751772:
                    layoutParams8.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0013.m171(f7short, 137, 16, 378));
                    if (C0016.f9 + (C0016.f9 | (-910)) >= 0) {
                        C0013.f2 = 63;
                        iM221 = C0015.m552("ۣۢۨ");
                    } else {
                        iM221 = C0014.m221("ۤۦۣ");
                    }
                    break;
                case 1752522:
                    this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setLayoutParams(layoutParams10);
                    layoutParams3 = this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000.getLayoutParams();
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        iM221 = C0015.m552("۠ۡۦ");
                        layoutParams11 = layoutParams3;
                    } else {
                        str3 = "ۨ۠ۦ";
                        iM221 = C0014.m221(str3);
                        layoutParams11 = layoutParams3;
                    }
                    break;
                case 1753417:
                    if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O() && O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000()) {
                        if (C0017.f10 / (C0013.f2 % 3351) >= 0) {
                            C0015.m553();
                            str5 = "ۦ۟ۢ";
                            layoutParams4 = layoutParams10;
                            iM221 = C0014.m221(str5);
                            layoutParams10 = layoutParams4;
                        } else {
                            iM221 = (C0015.f6 | C0016.f9) + 1748168;
                        }
                    } else if (C0017.f10 - (C0017.f10 ^ (-387)) <= 0) {
                        C0015.m553();
                        str2 = "ۣۤۡ";
                        iM221 = C0014.m221(str2);
                    } else {
                        iM221 = (C0013.f2 / C0015.f6) ^ 1755342;
                    }
                    break;
                case 1753515:
                    this.f3077O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O.setLayoutParams(layoutParams5);
                    layoutParams6 = this.f3079O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.getLayoutParams();
                    if (C0013.f2 / (C0013.f2 ^ 5704) != 0) {
                        C0016.f9 = 71;
                        iM221 = C0013.m152("ۤۧۧ");
                    }
                    break;
                case 1753662:
                    layoutParams6.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0016.m627(f7short, 87, 7, 1091));
                    this.f3079O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.setLayoutParams(layoutParams6);
                    String str6 = C0015.m553() >= 0 ? "ۣۧۧ" : "۟ۧۢ";
                    iM221 = C0017.m657(str6);
                    break;
                case 1753702:
                    layoutParams8.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0014.m239(f7short, TbsListener.ErrorCode.STARTDOWNLOAD_LOCKED_IO_FAILED, 14, 2470));
                    if ((C0014.f3 | C0015.f6 | (-4867)) >= 0) {
                        C0015.m553();
                        iM221 = C0016.m643("ۧ۠ۨ");
                    } else {
                        iM221 = C0017.m657(str6);
                    }
                    break;
                case 1754408:
                    this.f3085O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.setLayoutParams(layoutParams12);
                    iM221 = (C0016.f9 ^ C0016.f9) + 1747843;
                    break;
                case 1754415:
                    layoutParams = this.f3077O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O.getLayoutParams();
                    layoutParams.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0017.m697(f7short, 83, 4, 2682));
                    if ((C0017.f10 ^ (C0017.f10 - 2175)) >= 0) {
                        C0014.f3 = 41;
                        iM221 = C0013.m152("۠۟ۢ");
                        layoutParams5 = layoutParams;
                    } else {
                        iM221 = C0017.m657("ۦۢۧ");
                        layoutParams5 = layoutParams;
                    }
                    break;
                case 1754476:
                    ViewGroup.LayoutParams layoutParams13 = this.f3085O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.getLayoutParams();
                    layoutParams13.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0013.m171(f7short, 196, 21, 2530));
                    if ((C0015.f6 ^ (C0014.f3 % 5559)) >= 0) {
                        C0014.m223();
                        iM221 = C0016.m643("۟ۧۢ");
                        layoutParams12 = layoutParams13;
                    } else {
                        iM221 = (C0017.f10 % C0014.f3) ^ 1754154;
                        layoutParams12 = layoutParams13;
                    }
                    break;
                case 1754627:
                    this.f3081O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.setLayoutParams(layoutParams8);
                    layoutParams2 = this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.getLayoutParams();
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۨۢ۠");
                        layoutParams9 = layoutParams2;
                    } else {
                        iM221 = C0016.m643("ۨۨ۠");
                        layoutParams9 = layoutParams2;
                    }
                    break;
                case 1755342:
                    if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O() || O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000()) {
                        if ((C0015.f6 | (C0014.f3 * (-651))) >= 0) {
                            C0013.m114();
                            str3 = "ۦ۟ۡ";
                            layoutParams3 = layoutParams11;
                            iM221 = C0014.m221(str3);
                            layoutParams11 = layoutParams3;
                        } else {
                            iM221 = C0016.f9 + C0017.f10 + 1747603;
                        }
                    } else if (C0013.m114() <= 0) {
                        iM221 = C0013.m152("ۡۢۦ");
                    } else {
                        str2 = "ۤۨ۠";
                        iM221 = C0014.m221(str2);
                    }
                    break;
                case 1755374:
                    layoutParams11.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0014.m239(f7short, 179, 17, 1103));
                    this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000.setLayoutParams(layoutParams11);
                    if ((C0016.f9 | (C0017.f10 % 7203)) <= 0) {
                        C0014.m223();
                        iM221 = C0016.m643("ۤۦۣ");
                    } else {
                        iM221 = (C0016.f9 ^ C0017.f10) + 1753821;
                    }
                    break;
                case 1755430:
                    layoutParams8.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0013.m171(f7short, 101, 18, 1656));
                    if (C0013.f2 - (C0015.f6 % 9467) <= 0) {
                        C0014.m223();
                        iM221 = C0014.m221("ۣ۟ۥ");
                    } else {
                        layoutParams4 = layoutParams10;
                        iM221 = C0016.m643("ۣ۠ۦ");
                        layoutParams10 = layoutParams4;
                    }
                    break;
                case 1755616:
                    layoutParams9.width = (int) this.f3101O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o.getPaint().measureText(C0014.m239(f7short, 167, 8, TypedValues.MotionType.TYPE_PATHMOTION_ARC));
                    this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.setLayoutParams(layoutParams9);
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM221 = C0017.m657("ۢ۠ۥ");
                    } else {
                        iM221 = (C0013.f2 * C0014.f3) ^ (-1688971);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x010e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:145:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:48:0x011b  */
    /* JADX WARN: Code duplicated, block: B:50:0x0128  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000c. Please report as an issue. */
    public final void O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0(int i) {
        String str;
        Runnable runnable;
        String str2;
        ArrayList arrayList;
        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
        String str3;
        int iM552 = C0015.m552("ۧ۟ۡ");
        Runnable runnable2 = null;
        StringBuilder sb = null;
        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        while (true) {
            switch (iM552) {
                case 56289:
                    iM552 = (C0014.f3 % C0014.f3) ^ 1746721;
                    break;
                case 56508:
                    if (i != 0) {
                        if (C0015.f6 >= 0) {
                            C0014.f3 = 42;
                            str3 = "ۣۤۡ";
                        } else {
                            str3 = "ۣ۟۟";
                        }
                        iM552 = C0015.m552(str3);
                    } else if (C0016.f9 % (C0016.f9 + 308) <= 0) {
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
                        iM552 = C0015.m552("ۣۨ۠");
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                    } else {
                        iM552 = (C0017.f10 / C0013.f2) ^ (-1748892);
                    }
                    break;
                case 1746691:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo();
                    iM552 = C0015.m552("ۣۨ۠");
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                    break;
                case 1746721:
                    this.f3090O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo.show();
                    if (C0017.f10 % (C0016.f9 + 3375) > 0) {
                        arrayList = arrayList3;
                        iM552 = C0015.m552("ۣۣۡ");
                        arrayList3 = arrayList;
                    } else {
                        C0016.m649();
                        iM552 = C0017.m657("ۣۧۤ");
                    }
                    break;
                case 1746787:
                    iM552 = (C0016.f9 - C0015.f6) + 1753160;
                    break;
                case 1746819:
                case 1751492:
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 84;
                        iM552 = C0016.m643("ۤۥۨ");
                    } else {
                        str2 = "۟ۤۤ";
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1746847:
                case 1753448:
                case 1754439:
                    break;
                case 1747681:
                    sb.append((String) arrayList3.get(i));
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM552 = C0014.m221("ۦ۠ۢ");
                    } else {
                        iM552 = C0017.f10 + C0017.f10 + 1753887;
                    }
                    break;
                case 1747869:
                    arrayList = (ArrayList) Hawk.get(C0014.m239(f7short, TbsListener.ErrorCode.INCR_UPDATE_FAIL, 18, 2760), arrayList2);
                    if (C0014.f3 / (C0014.f3 | 5575) == 0) {
                        str2 = "ۣۦۢ";
                        arrayList3 = arrayList;
                        iM552 = C0015.m552(str2);
                    } else {
                        iM552 = C0015.m552("ۣۣۡ");
                        arrayList3 = arrayList;
                    }
                    break;
                case 1747904:
                    runnable = ShortcutsMenuItem.functionMap.get(arrayList3.get(i));
                    if (C0014.f3 * (C0014.f3 | (-8609)) >= 0) {
                        C0015.m553();
                        iM552 = C0016.m643("۠ۦۣ");
                        runnable2 = runnable;
                    } else {
                        str = "ۦۣۡ";
                        iM552 = C0013.m152(str);
                        runnable2 = runnable;
                    }
                    break;
                case 1748890:
                    if (this.f3090O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo != null) {
                        iM552 = (C0014.f3 % C0014.f3) ^ 1746721;
                    } else if (C0016.m649() >= 0) {
                        C0014.f3 = 30;
                        iM552 = C0013.m152("ۦۢ");
                    }
                    break;
                case 1749578:
                    this.f3090O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo = new O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00(this.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    iM552 = C0016.m649() >= 0 ? C0016.m643("ۣۦۧ") : (C0014.f3 / C0013.f2) ^ (-1746722);
                    break;
                case 1750597:
                    this.f3090O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo.f3215O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setSelection(0);
                    if (C0017.m696() <= 0) {
                        C0014.m223();
                    }
                    iM552 = C0015.m552("ۧۡۡ");
                    break;
                case 1750628:
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        str2 = "ۦۥۧ";
                        iM552 = C0015.m552(str2);
                    } else {
                        iM552 = C0013.m152("ۣۣۨ");
                    }
                    break;
                case 1750751:
                    if (i < arrayList3.size()) {
                        iM552 = (C0017.f10 % C0014.f3) ^ 1747650;
                    } else if (C0016.m649() >= 0) {
                        C0013.m114();
                        iM552 = C0016.m643("ۧۧۤ");
                    } else {
                        iM552 = (C0013.f2 % C0013.f2) + 1753448;
                    }
                    break;
                case 1750756:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.getClass();
                    iM552 = C0014.m223() <= 0 ? C0014.m221("ۣۦۢ") : (C0016.f9 * C0017.f10) ^ 2040351;
                    break;
                case 1750811:
                    ArrayList arrayList4 = new ArrayList();
                    if ((C0013.f2 ^ (C0017.f10 / (-234))) <= 0) {
                        iM552 = C0017.m657("۠ۧۧ");
                        arrayList2 = arrayList4;
                    } else {
                        iM552 = (C0014.f3 * C0015.f6) + 2187081;
                        arrayList2 = arrayList4;
                    }
                    break;
                case 1751557:
                    if (C0015.f6 >= 0) {
                        C0014.f3 = 42;
                        str3 = "ۣۤۡ";
                    } else {
                        str3 = "ۣ۟۟";
                    }
                    iM552 = C0015.m552(str3);
                    break;
                case 1753480:
                    if (runnable2 != null) {
                        iM552 = C0013.m152((C0017.f10 | (C0016.f9 * 4850)) <= 0 ? "ۣ۟۟" : "ۧۤۨ");
                    } else if (C0016.f9 <= 0) {
                        C0015.m553();
                        str2 = "ۦۥۧ";
                        iM552 = C0015.m552(str2);
                    } else {
                        iM552 = C0013.m152("ۣۣۨ");
                    }
                    break;
                case 1753664:
                    if (C0015.f6 >= 0) {
                        C0014.f3 = 83;
                        iM552 = C0017.m657("ۦۣۡ");
                    } else {
                        iM552 = C0016.m643("ۤ۟۟");
                    }
                    break;
                case 1754377:
                    this.f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000.post(this.f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO);
                    iM552 = C0016.f9 % (C0016.f9 % (-8051)) != 0 ? C0017.m657("ۣۣۨ") : C0016.m643("ۦۢ");
                    break;
                case 1754534:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(1, sb.toString());
                    if (C0017.f10 + (C0016.f9 | (-5331)) < 0) {
                        str2 = "۟ۤۤ";
                        iM552 = C0015.m552(str2);
                    } else {
                        C0017.f10 = 69;
                        str = "ۤۡۢ";
                        runnable = runnable2;
                        iM552 = C0013.m152(str);
                        runnable2 = runnable;
                    }
                    break;
                case 1754539:
                    runnable2.run();
                    iM552 = C0013.m114() <= 0 ? C0014.m221("ۢ۟ۧ") : (C0015.f6 * C0017.f10) ^ (-1275699);
                    break;
                case 1754628:
                    iM552 = (C0017.f10 % C0014.f3) ^ 1747650;
                    break;
                case 1755464:
                    StringBuilder sb2 = new StringBuilder(C0013.m171(f7short, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_FAIL, 4, 1644));
                    if (C0016.f9 - (C0016.f9 + TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED) >= 0) {
                        C0014.m223();
                        iM552 = C0016.m643("۟۠");
                        sb = sb2;
                    } else {
                        str2 = "۠۠ۡ";
                        sb = sb2;
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1755529:
                    sb.append(C0014.m239(f7short, TbsListener.ErrorCode.DECOUPLE_TPATCH_FAIL, 3, 2133));
                    iM552 = C0017.m657("ۣۧۤ");
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:288:0x0043 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:290:0x003a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:292:0x0247 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:295:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:297:0x00e1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:302:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:305:0x015e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x02ad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:314:0x02a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x023f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:330:0x05c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x05d1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x05ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x059f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:356:0x0451 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:358:0x0443 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:370:0x0589 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:383:0x0583 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0026. Please report as an issue. */
    public final void O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O() {
        boolean zO00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;
        int iO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
        String str;
        Handler handler;
        String str2;
        String str3;
        O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
        String str4;
        String str5;
        int i;
        String str6;
        ArrayList arrayList;
        ArrayList arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
        String str7;
        String str8;
        String str9;
        String str10;
        int i2;
        String str11;
        Integer num;
        LivePlayActivity livePlayActivity = null;
        int visibility = 0;
        Handler handler2 = null;
        int i3 = 0;
        boolean z = false;
        LinearLayout linearLayout = null;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        Integer num2 = null;
        int i10 = 0;
        int iM657 = C0017.m657("۠ۦۧ");
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2 = null;
        int i11 = 0;
        while (true) {
            switch (iM657) {
                case 56326:
                    break;
                case 56382:
                    if ((C0014.f3 | (C0013.f2 + 6281)) <= 0) {
                        str = "ۢۤۨ";
                        handler = handler2;
                        handler2 = handler;
                        iM657 = C0015.m552(str);
                    } else {
                        iM657 = (C0016.f9 * C0016.f9) + 1557152;
                    }
                    break;
                case 56385:
                    if (C0015.m553() >= 0) {
                        str7 = "ۤۥۧ";
                        iM657 = C0015.m552(str7);
                    } else {
                        iM657 = (C0013.f2 % C0016.f9) ^ (-1755492);
                    }
                    break;
                case 56416:
                    i2 = i10;
                    if ((C0016.f9 ^ (C0014.f3 - 3147)) >= 0) {
                        C0015.m553();
                        str11 = "ۣۡۤ";
                        i10 = i2;
                        iM657 = C0017.m657(str11);
                    } else {
                        i10 = i2;
                        iM657 = C0017.m657("۠ۦ");
                    }
                    break;
                case 56447:
                    if (C0016.m649() >= 0) {
                        str9 = "ۡ۠ۡ";
                        iM657 = C0014.m221(str9);
                    } else {
                        iM657 = C0013.f2 + C0015.f6 + 1748136;
                    }
                    break;
                case 56449:
                    num = num2;
                    num2 = num;
                    iM657 = C0013.m152("ۢۤ۠");
                    break;
                case 56506:
                    iM657 = (C0014.f3 ^ C0017.f10) ^ 1748480;
                    break;
                case 56514:
                    boolean zO0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00();
                    linearLayout = this.f3077O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
                    if (zO0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00) {
                        i4 = 0;
                        if (C0015.f6 / (C0015.f6 + 9432) != 0) {
                            C0017.m696();
                            iM657 = C0017.m657("ۤۥ");
                        } else {
                            iM657 = (C0015.f6 ^ C0014.f3) + 1747276;
                        }
                    } else {
                        str9 = "ۢۧۥ";
                        iM657 = C0014.m221(str9);
                    }
                    break;
                case 56576:
                    livePlayActivity.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO(true, this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.getContentView());
                    iM657 = (C0016.f9 ^ (C0014.f3 | (-5490))) >= 0 ? C0017.m657("ۢ۟ۨ") : C0016.f9 + C0014.f3 + 1745962;
                    break;
                case 1746693:
                    this.f3075O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setVisibility(8);
                    this.f3081O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1359O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo);
                    str7 = "ۨ۟۠";
                    iM657 = C0015.m552(str7);
                    break;
                case 1746755:
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 98;
                        iM657 = C0013.m152("ۣۧ");
                    } else {
                        str5 = "۠ۤۥ";
                        i = i5;
                        i5 = i;
                        iM657 = C0017.m657(str5);
                    }
                    break;
                case 1746842:
                    this.f3081O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1350O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo);
                    this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1353O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000);
                    this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1354O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    f3048O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = false;
                    if (C0013.f2 - (C0016.f9 ^ 9852) >= 0) {
                        C0016.f9 = 18;
                        iM657 = C0017.m657("ۢۤ۠");
                    } else {
                        iM657 = (C0017.f10 * C0016.f9) + 1391650;
                    }
                    break;
                case 1746878:
                    linearLayout.setVisibility(i6);
                    if (z) {
                        this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000.setVisibility(8);
                        this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setVisibility(8);
                        if (C0014.m223() <= 0) {
                            C0016.m649();
                            iM657 = C0014.m221("ۣۡۨ");
                        } else {
                            str2 = "۟۟ۥ";
                            iM657 = C0014.m221(str2);
                        }
                    } else if ((C0014.f3 | (C0013.f2 + 6281)) <= 0) {
                        str = "ۢۤۨ";
                        handler = handler2;
                        handler2 = handler;
                        iM657 = C0015.m552(str);
                    } else {
                        iM657 = (C0016.f9 * C0016.f9) + 1557152;
                    }
                    break;
                case 1746966:
                    if (C0013.f2 >= 0) {
                        C0015.m553();
                        i6 = i4;
                        iM657 = C0014.m221("ۢۡۦ");
                    } else {
                        iM657 = (C0016.f9 ^ C0015.f6) + 57207;
                        i6 = i4;
                    }
                    break;
                case 1746967:
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.update();
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.showAtLocation(livePlayActivity.f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o, 8388627, 0, 0);
                    visibility = livePlayActivity.f2978O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O.getVisibility();
                    handler = this.f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000;
                    if ((C0016.f9 ^ (C0017.f10 / 3629)) <= 0) {
                        C0017.m696();
                        handler2 = handler;
                        iM657 = C0017.m657("ۤۧۢ");
                    } else {
                        str = "ۢۤ۟";
                        handler2 = handler;
                        iM657 = C0015.m552(str);
                    }
                    break;
                case 1747809:
                    if (O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.f1153O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 && f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo == f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo && f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00 == f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000) {
                        i7 = f3062O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo;
                        if (C0015.f6 < 0) {
                            str4 = "ۨۡۨ";
                            iM657 = C0015.m552(str4);
                        } else {
                            arrayList = arrayList3;
                            arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = arrayList2;
                            iM657 = C0013.m152("ۥ۠ۤ");
                            arrayList3 = arrayList;
                            arrayList2 = arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
                        }
                    } else if (C0013.f2 + (C0016.f9 / 1290) >= 0) {
                        C0015.m553();
                        iM657 = C0016.m643("ۣۢۤ");
                    } else {
                        iM657 = (C0015.f6 % C0014.f3) ^ (-1749970);
                    }
                    break;
                case 1747866:
                    if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0()) {
                        if (C0017.f10 <= 0) {
                            C0014.m223();
                            iM657 = C0015.m552("ۣۢ");
                        } else {
                            iM657 = (C0016.f9 ^ C0017.f10) + 1751085;
                        }
                    } else if (C0017.m696() <= 0) {
                        C0014.f3 = 35;
                        str6 = "ۦۡۥ";
                        iM657 = C0014.m221(str6);
                    } else {
                        iM657 = (C0013.f2 + C0015.f6) ^ (-1749587);
                    }
                    break;
                case 1747873:
                    int iO000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0();
                    livePlayActivity = this.f3067O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    if (iO000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 != 2) {
                        if (C0016.f9 / (C0017.f10 | (-9544)) != 0) {
                            C0016.m649();
                        }
                        iM657 = C0013.m152("ۨۨ");
                    } else if (C0016.m649() >= 0) {
                        str9 = "ۡ۠ۡ";
                        iM657 = C0014.m221(str9);
                    } else {
                        iM657 = C0013.f2 + C0015.f6 + 1748136;
                    }
                    break;
                case 1748618:
                    if (C0014.f3 - (C0015.f6 % (-3244)) <= 0) {
                        str10 = "ۢۡۦ";
                        iM657 = C0015.m552(str10);
                    } else {
                        C0013.m114();
                        str8 = "ۥۣ۟";
                        iM657 = C0013.m152(str8);
                    }
                    break;
                case 1748648:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 35;
                        str6 = "ۦۡۥ";
                        iM657 = C0014.m221(str6);
                    } else {
                        iM657 = (C0013.f2 + C0015.f6) ^ (-1749587);
                    }
                    break;
                case 1748742:
                case 1755618:
                    if (C0016.m649() >= 0) {
                        C0014.f3 = 45;
                        iM657 = C0016.m643("ۡۡ۟");
                    } else {
                        iM657 = (C0015.f6 % C0013.f2) + 1747259;
                    }
                    break;
                case 1749579:
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o3 = this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o3.getClass();
                    int i12 = f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0;
                    f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0 = i9;
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        iM657 = C0013.m152("ۦۣۧ");
                        o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2 = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o3;
                        i11 = i12;
                    } else {
                        iM657 = (C0016.f9 | C0014.f3) ^ 1753560;
                        o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2 = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o3;
                        i11 = i12;
                    }
                    break;
                case 1749639:
                    handler2.postDelayed(new O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(this, 11), 150L);
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                    iO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo();
                    zO00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o();
                    iM657 = C0015.m552("ۦۨ");
                    z = zO00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;
                    i3 = iO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    break;
                case 1749725:
                    if (visibility == 0 && livePlayActivity.f3001O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0) {
                        if (C0013.f2 * (C0014.f3 / 6783) == 0) {
                            arrayList = arrayList3;
                            arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = arrayList2;
                            iM657 = C0014.m221("ۦ۟ۤ");
                            arrayList3 = arrayList;
                            arrayList2 = arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
                        } else {
                            str2 = "ۢۤ۟";
                            iM657 = C0014.m221(str2);
                        }
                    } else if (C0014.f3 - (C0015.f6 % (-3244)) <= 0) {
                        str10 = "ۢۡۦ";
                        iM657 = C0015.m552(str10);
                    } else {
                        C0013.m114();
                        str8 = "ۥۣ۟";
                        iM657 = C0013.m152(str8);
                    }
                    break;
                case 1749726:
                    i2 = f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0;
                    if (i2 != -1) {
                        if ((C0014.f3 | (C0013.f2 ^ (-7333))) <= 0) {
                            i10 = i2;
                            iM657 = C0014.m221("ۢۦ۟");
                        } else {
                            str11 = "ۢۦ۠";
                            i10 = i2;
                            iM657 = C0017.m657(str11);
                        }
                    } else if ((C0016.f9 ^ (C0014.f3 - 3147)) >= 0) {
                        C0015.m553();
                        str11 = "ۣۡۤ";
                        i10 = i2;
                        iM657 = C0017.m657(str11);
                    } else {
                        i10 = i2;
                        iM657 = C0017.m657("۠ۦ");
                    }
                    break;
                case 1749762:
                    i8 = 6;
                    if ((C0015.f6 | C0016.f9 | 8564) < 0) {
                        str3 = "ۧ۠۠";
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2;
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                        iM657 = C0017.m657(str3);
                    } else {
                        C0014.m223();
                    }
                    break;
                case 1749787:
                    iM657 = C0014.f3 + (C0015.f6 + 9452) <= 0 ? C0014.m221("ۤۧ۟") : (C0017.f10 - C0014.f3) + 1751485;
                    break;
                case 1749788:
                    o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2.notifyItemChanged(i10, num2);
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        iM657 = C0014.m221("ۨۨۢ");
                    } else {
                        iM657 = (C0016.f9 * C0013.f2) ^ (-160838);
                    }
                    break;
                case 1749824:
                    i = 8;
                    if (C0017.f10 <= 0) {
                        i5 = 8;
                        iM657 = C0014.m221("ۢۧۥ");
                    } else {
                        str5 = "ۦۡۨ";
                        i5 = i;
                        iM657 = C0017.m657(str5);
                    }
                    break;
                case 1750599:
                    str9 = "ۢۧۥ";
                    iM657 = C0014.m221(str9);
                    break;
                case 1750719:
                    handler2.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2);
                    if (C0016.f9 * (C0014.f3 ^ (-4393)) >= 0) {
                        C0014.f3 = 8;
                        iM657 = C0015.m552("ۦۨۥ");
                    } else {
                        str8 = "ۣۨۧ";
                        iM657 = C0013.m152(str8);
                    }
                    break;
                case 1750722:
                    o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = this.f3109O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo;
                    handler2.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 34;
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                        iM657 = C0013.m152("ۢۥۥ");
                    } else {
                        str3 = "ۣۥۡ";
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                        iM657 = C0017.m657(str3);
                    }
                    break;
                case 1751709:
                    o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o2.notifyItemChanged(i11, num2);
                    if (C0016.f9 <= 0) {
                        str4 = "ۣۨ۟";
                        iM657 = C0015.m552(str4);
                    } else {
                        iM657 = (C0015.f6 - C0016.f9) + 1750943;
                    }
                    break;
                case 1751715:
                    this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1353O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000);
                    if (C0015.f6 % (C0017.f10 - 948) >= 0) {
                        C0014.f3 = 85;
                        iM657 = C0015.m552("ۣۧۢ");
                    } else {
                        str6 = "ۥۦۧ";
                        iM657 = C0014.m221(str6);
                    }
                    break;
                case 1751740:
                    iM657 = this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.getVisibility() == 8 ? (C0014.f3 - C0016.f9) ^ 1750715 : C0015.f6 >= 0 ? C0016.m643("۟ۡ۟") : (C0017.f10 - C0013.f2) ^ 1756539;
                    break;
                case 1751743:
                case 1753422:
                    if ((C0017.f10 | (C0017.f10 + 3424)) <= 0) {
                        C0017.m696();
                        iM657 = C0014.m221("ۨۧۧ");
                    } else {
                        iM657 = (C0014.f3 ^ C0015.f6) ^ (-1749887);
                    }
                    break;
                case 1752489:
                    arrayList3.clear();
                    arrayList3.addAll(arrayList2);
                    o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyDataSetChanged();
                    iM657 = C0013.m152("ۦۣۧ");
                    break;
                case 1752516:
                    if (i3 == 0) {
                        this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000.setVisibility(8);
                        this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setVisibility(8);
                        this.f3075O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setVisibility(0);
                        if ((C0017.f10 | (C0015.f6 / 8497)) <= 0) {
                            C0013.f2 = 3;
                            str3 = "ۢۦ۠";
                            o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2;
                            o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                            iM657 = C0017.m657(str3);
                        } else {
                            iM657 = (C0017.f10 / C0014.f3) + 1746841;
                        }
                    } else if (C0015.m553() >= 0) {
                        str7 = "ۤۥۧ";
                        iM657 = C0015.m552(str7);
                    } else {
                        iM657 = (C0013.f2 % C0016.f9) ^ (-1755492);
                    }
                    break;
                case 1752546:
                    if (C0013.f2 + (C0016.f9 / 1290) >= 0) {
                        C0015.m553();
                        iM657 = C0016.m643("ۣۢۤ");
                    } else {
                        iM657 = (C0015.f6 % C0014.f3) ^ (-1749970);
                    }
                    break;
                case 1752582:
                case 1752584:
                case 1755340:
                    if (C0014.f3 * (C0016.f9 / (-419)) >= 0) {
                        str5 = "۠ۧ۟";
                        i = i5;
                        i5 = i;
                        iM657 = C0017.m657(str5);
                    } else {
                        iM657 = C0015.f6 + C0017.f10 + 1755383;
                    }
                    break;
                case 1752678:
                    this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1354O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    iM657 = (C0014.f3 ^ (C0015.f6 | 9663)) >= 0 ? C0013.m152("ۥۢ۟") : C0015.m552("ۨۢ۟");
                    break;
                case 1753419:
                    handler2.post(livePlayActivity.f3021O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo);
                    if (C0016.f9 <= 0) {
                        C0014.m223();
                        iM657 = C0017.m657("ۥۡ۠");
                    } else {
                        iM657 = C0014.m221("ۢۡۦ");
                    }
                    break;
                case 1753485:
                    if (C0017.f10 + (C0015.f6 % (-3064)) <= 0) {
                        C0016.f9 = 98;
                        iM657 = C0015.m552("ۣۣ");
                        i6 = i5;
                    } else {
                        str5 = "۟ۥۤ";
                        i = i5;
                        i6 = i5;
                        i5 = i;
                        iM657 = C0017.m657(str5);
                    }
                    break;
                case 1753547:
                    if (C0014.f3 / (C0017.f10 - 1711) != 0) {
                        C0017.f10 = 91;
                        str10 = "ۣ۠ۨ";
                    } else {
                        str10 = "۠ۦۧ";
                    }
                    iM657 = C0015.m552(str10);
                    break;
                case 1753666:
                    LivePlayActivity.f2961O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o.clear();
                    if (C0016.f9 * (C0013.f2 ^ (-9401)) <= 0) {
                        C0013.m114();
                        iM657 = C0013.m152("ۣۨۧ");
                    } else {
                        iM657 = (C0014.f3 * C0017.f10) ^ 1943278;
                    }
                    break;
                case 1753699:
                    num = 0;
                    if (i11 == -1) {
                        num2 = num;
                        iM657 = C0013.m152("ۢۤ۠");
                    } else if ((C0013.f2 ^ (C0013.f2 / 5751)) >= 0) {
                        C0016.f9 = 73;
                        num2 = num;
                        iM657 = C0014.m221("ۥۣۦ");
                    } else {
                        num2 = num;
                        iM657 = C0013.m152("ۤۦ۟");
                    }
                    break;
                case 1754407:
                    if (C0015.f6 < 0) {
                        str = "ۢ۟ۨ";
                        handler = handler2;
                        i9 = i8;
                        handler2 = handler;
                        iM657 = C0015.m552(str);
                    } else {
                        C0013.f2 = 69;
                        zO00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o = z;
                        iO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = i3;
                        i9 = i8;
                        iM657 = C0015.m552("ۦۨ");
                        z = zO00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;
                        i3 = iO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    }
                    break;
                case 1754502:
                    if (C0015.f6 >= 0) {
                    }
                    break;
                case 1754532:
                    iM657 = (C0016.f9 % C0013.f2) + 1752536;
                    break;
                case 1755337:
                    str11 = "ۥۣۤ";
                    iM657 = C0017.m657(str11);
                    break;
                case 1755370:
                    this.f3082O00000OOoOOO00O00o0ooooooooO000ooooO0000.setVisibility(0);
                    this.f3076O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setVisibility(0);
                    this.f3075O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setVisibility(8);
                    this.f3081O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1351O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0);
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                    }
                    iM657 = C0015.m552("ۤۦۥ");
                    break;
                case 1755407:
                    if (C0014.f3 + (C0014.f3 ^ 729) <= 0) {
                        C0017.f10 = 17;
                        iM657 = C0014.m221("ۨ۟۠");
                        i9 = i7;
                    } else {
                        str3 = "ۢۦ۟";
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2;
                        i9 = i7;
                        o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                        iM657 = C0017.m657(str3);
                    }
                    break;
                case 1755429:
                    this.f3079O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.setVisibility(0);
                    this.f3079O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1348O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO);
                    this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1349O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o);
                    this.f3074O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setVisibility(8);
                    if ((C0017.f10 | C0014.f3 | (-2508)) >= 0) {
                        C0017.f10 = 17;
                    }
                    iM657 = C0015.m552("۠ۦ۠");
                    break;
                case 1755588:
                    if (System.currentTimeMillis() / 1000 > this.f3100O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0) {
                        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o4 = this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                        arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O();
                        arrayList = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o4.f1163O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        if (C0017.f10 > 0) {
                            o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o4;
                            iM657 = C0013.m152("ۥ۠ۤ");
                            arrayList3 = arrayList;
                            arrayList2 = arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
                        } else {
                            C0017.f10 = 12;
                            o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o4;
                            iM657 = C0014.m221("ۦ۟ۤ");
                            arrayList3 = arrayList;
                            arrayList2 = arrayListO000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
                        }
                    } else if (C0013.m114() <= 0) {
                        C0016.f9 = 98;
                        iM657 = C0013.m152("ۣۧ");
                    } else {
                        str5 = "۠ۤۥ";
                        i = i5;
                        i5 = i;
                        iM657 = C0017.m657(str5);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:108:0x00e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:109:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0011. Please report as an issue. */
    public final void O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000() {
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
        String str;
        String str2;
        String str3;
        Object obj;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
        int iM221 = C0014.m221("ۣۨۧ");
        String str4 = null;
        ArrayList arrayList = null;
        O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3 = null;
        int i = 0;
        int i2 = 0;
        while (true) {
            switch (iM221) {
                case 56326:
                    if (i != -1) {
                        if (C0017.f10 * C0017.f10 * (-2257) >= 0) {
                            C0016.f9 = 21;
                            iM221 = C0016.m643("۟۟۟");
                        } else {
                            str3 = "۟۟۟";
                            iM221 = C0013.m152(str3);
                        }
                    }
                    break;
                case 56567:
                    if ((C0013.f2 ^ (C0015.f6 | (-3927))) <= 0) {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
                        iM221 = C0017.m657("ۣۢۨ");
                    } else {
                        obj = "ۥۥ۠";
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        iM221 = C0013.m152(obj);
                    }
                    break;
                case 1746687:
                    iM221 = arrayList.size() > i ? (C0016.f9 * C0016.f9) + 1551574 : C0017.m657("۟ۦۡ");
                    break;
                case 1746718:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3.f930O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = true;
                    if (C0014.f3 <= 0) {
                        str2 = "ۢۢۤ";
                        iM221 = C0013.m152(str2);
                    } else {
                        iM221 = C0014.m221("ۣۢۨ");
                    }
                    break;
                case 1746757:
                    break;
                case 1746782:
                    iM221 = C0014.f3 + C0017.f10 + 1754084;
                    break;
                case 1746873:
                    break;
                case 1746906:
                    str3 = "ۥۤۨ";
                    iM221 = C0013.m152(str3);
                    break;
                case 1746938:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0) arrayList.get(i);
                    if (C0015.f6 - (C0015.f6 - 4224) <= 0) {
                        C0017.f10 = 14;
                        iM221 = C0013.m152("ۡ۠۟");
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    } else {
                        obj = "ۨ۟";
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        iM221 = C0013.m152(obj);
                    }
                    break;
                case 1747806:
                case 1754663:
                    if ((C0015.f6 ^ (C0014.f3 / (-3760))) >= 0) {
                        C0014.f3 = 63;
                        str3 = "۠ۨۢ";
                    } else {
                        str3 = "ۥۤۧ";
                    }
                    iM221 = C0013.m152(str3);
                    break;
                case 1747904:
                case 1748640:
                    str = "۟ۥ۟";
                    iM221 = C0015.m552(str);
                    break;
                case 1747931:
                    ArrayList arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(i2);
                    iM221 = (C0016.f9 ^ C0017.f10) + 1748049;
                    arrayList = arrayListO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    break;
                case 1748704:
                    if (i2 != -1) {
                        if ((C0013.f2 | C0017.f10 | 5975) >= 0) {
                            C0015.f6 = 42;
                            iM221 = C0014.m221("ۧۨۨ");
                        } else {
                            iM221 = (C0017.f10 / C0014.f3) + 56325;
                        }
                    }
                    break;
                case 1749577:
                    i2 = f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                    str2 = "ۦۥۥ";
                    iM221 = C0013.m152(str2);
                    break;
                case 1749668:
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        str = "ۣۨ۟";
                        iM221 = C0015.m552(str);
                    } else {
                        iM221 = (C0017.f10 - C0014.f3) + 1749499;
                    }
                    break;
                case 1749757:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(1, C0016.m627(f7short, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 4, 2946));
                    iM221 = C0017.m657("۟ۥ۟");
                    break;
                case 1750633:
                    O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo);
                    iM221 = C0016.m643("ۣۧۨ");
                    break;
                case 1752461:
                    O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oOO000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO();
                    iM221 = (C0017.f10 % C0017.f10) + 1749577;
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oOO000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    break;
                case 1752616:
                    if (str4.equals(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3.f913O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o)) {
                        if (C0014.m223() <= 0) {
                            C0016.f9 = 51;
                            iM221 = C0014.m221("ۥۤۧ");
                        } else {
                            iM221 = (C0015.f6 / C0016.f9) + 1746719;
                        }
                    } else if (C0013.f2 >= 0) {
                        C0014.m223();
                        str = "ۣۨ۟";
                        iM221 = C0015.m552(str);
                    } else {
                        iM221 = (C0017.f10 - C0014.f3) + 1749499;
                    }
                    break;
                case 1752617:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo3 = null;
                    iM221 = (C0013.f2 | C0017.f10) + 1752753;
                    break;
                case 1752640:
                    if (C0017.f10 - (C0015.f6 | 4418) <= 0) {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2;
                        obj = "ۨ۟";
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo2 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        iM221 = C0013.m152(obj);
                    } else {
                        iM221 = (C0013.f2 + C0013.f2) ^ (-1754421);
                    }
                    break;
                case 1753606:
                    int i3 = f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo;
                    iM221 = (C0016.f9 - C0015.f6) ^ 1748762;
                    i = i3;
                    break;
                case 1754658:
                    f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = -1;
                    if ((C0016.f9 ^ (C0013.f2 + 8108)) <= 0) {
                        iM221 = C0017.m657("۟ۥ۟");
                    } else {
                        str3 = "ۨ۟ۥ";
                        iM221 = C0013.m152(str3);
                    }
                    break;
                case 1755342:
                    iM221 = (C0014.f3 / C0016.f9) + 1747903;
                    break;
                case 1755468:
                    String strTrim = this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.getText().toString().trim();
                    iM221 = (C0014.f3 * C0017.f10) + 1290238;
                    str4 = strTrim;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x01a3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:104:0x0011 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0009. Please report as an issue. */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        int i = 0;
        int iM221 = C0014.m221("ۢۥۣ");
        PopupWindow popupWindow = null;
        while (true) {
            switch (iM221) {
                case 56416:
                case 1746819:
                case 1746943:
                case 1750786:
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        str = "ۣۢ۟";
                        iM221 = C0017.m657(str);
                    } else {
                        iM221 = (C0016.f9 ^ C0015.f6) ^ (-1750268);
                    }
                    break;
                case 1746754:
                    if (popupWindow != null) {
                        iM221 = (C0014.f3 ^ C0014.f3) + 1751681;
                    } else if (C0017.f10 <= 0) {
                        C0014.m223();
                        str = "ۣۢ۟";
                        iM221 = C0017.m657(str);
                    } else {
                        iM221 = (C0016.f9 ^ C0015.f6) ^ (-1750268);
                    }
                    break;
                case 1746881:
                    iM221 = C0013.f2 + (C0017.f10 + (-146)) <= 0 ? C0016.m643("ۣۡۥ") : (C0015.f6 % C0016.f9) ^ (-56621);
                    break;
                case 1747810:
                    if (i == R.id.passwordOkButton) {
                        iM221 = C0017.f10 > 0 ? (C0013.f2 % C0014.f3) + 1750124 : C0015.m552("۟ۥۧ");
                    } else if (C0017.f10 <= 0) {
                        C0014.m223();
                        str = "ۣۢ۟";
                        iM221 = C0017.m657(str);
                    } else {
                        iM221 = (C0016.f9 ^ C0015.f6) ^ (-1750268);
                    }
                    break;
                case 1748764:
                    O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                    if (C0014.f3 % (C0015.f6 ^ (-2038)) <= 0) {
                        C0013.f2 = 95;
                        iM221 = C0013.m152("ۡۤ۟");
                    } else {
                        iM221 = C0016.m643("ۤۡ۟");
                    }
                    break;
                case 1748897:
                    iM221 = i == R.id.mPoPuLayout ? (C0016.f9 | C0014.f3) ^ 1751322 : (C0017.f10 ^ C0017.f10) ^ 1747810;
                    break;
                case 1749610:
                    break;
                case 1749730:
                    O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000();
                    str = "ۣۡۥ";
                    iM221 = C0017.m657(str);
                    break;
                case 1749756:
                    this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.dismiss();
                    if (C0014.f3 - (C0015.f6 * 2258) <= 0) {
                        C0014.m223();
                    } else {
                        iM221 = (C0017.f10 * C0014.f3) ^ 1952648;
                    }
                    break;
                case 1749760:
                    int id = view.getId();
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۢۦ۟");
                        i = id;
                    } else {
                        iM221 = 1754686 + (C0014.f3 ^ C0015.f6);
                        i = id;
                    }
                    break;
                case 1749787:
                    O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0();
                    iM221 = C0017.f10 / (C0015.f6 * (-2175)) != 0 ? C0017.m657("ۤۦۣ") : C0016.m643("ۦۤۦ");
                    break;
                case 1750599:
                    break;
                case 1750626:
                    iM221 = C0017.m657("ۧۤ۠");
                    break;
                case 1751554:
                    iM221 = C0016.f9 + (C0017.f10 | (-6258)) >= 0 ? C0013.m152("ۧۤ۠") : (C0016.f9 - C0015.f6) ^ 1745726;
                    break;
                case 1751651:
                    iM221 = (C0017.f10 ^ C0015.f6) + 1748949;
                    break;
                case 1751681:
                    if (popupWindow.isShowing()) {
                        if (C0014.f3 * (C0016.f9 - 1568) >= 0) {
                            C0015.m553();
                            iM221 = C0016.m643("ۢۤۤ");
                        } else {
                            iM221 = C0016.f9 + C0016.f9 + 1748872;
                        }
                    } else if (C0017.f10 <= 0) {
                        C0014.m223();
                        str = "ۣۢ۟";
                        iM221 = C0017.m657(str);
                    } else {
                        iM221 = (C0016.f9 ^ C0015.f6) ^ (-1750268);
                    }
                    break;
                case 1751713:
                    PopupWindow popupWindow2 = this.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                    iM221 = 1748304 + C0015.f6 + C0015.f6;
                    popupWindow = popupWindow2;
                    break;
                case 1753576:
                    O00000O00oOOo000000OOOo00OOOo0OooOO00OO0(f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo, f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo, f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00);
                    break;
                case 1754376:
                    if (i != R.id.mDivRight) {
                        iM221 = C0017.m657("ۧۤ۠");
                    } else if (C0015.f6 * (C0013.f2 + 6140) >= 0) {
                        C0016.f9 = 87;
                        str2 = "ۣ۟ۧ";
                        iM221 = C0016.m643(str2);
                    } else {
                        iM221 = (C0017.f10 ^ C0017.f10) + 1748764;
                    }
                    break;
                case 1754531:
                    if (i != R.id.mDivLeft) {
                        iM221 = (C0017.f10 ^ C0015.f6) + 1748949;
                    } else if (C0013.f2 - (C0017.f10 * (-4335)) > 0) {
                        str = "ۢۦ۟";
                        iM221 = C0017.m657(str);
                    } else {
                        C0014.m223();
                        iM221 = C0016.m643("ۤۡ۟");
                    }
                    break;
                case 1754631:
                    if ((C0014.f3 ^ (C0016.f9 % 8348)) <= 0) {
                        C0017.m696();
                        iM221 = C0016.m643("ۨۡۦ");
                    } else {
                        str2 = "ۣۧۦ";
                        iM221 = C0016.m643(str2);
                    }
                    break;
                case 1755405:
                    iM221 = (C0013.f2 * C0014.f3) + 1971582;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:48:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:57:0x0083 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x007c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0006. Please report as an issue. */
    @Override // android.view.View.OnFocusChangeListener
    public final void onFocusChange(View view, boolean z) {
        String str;
        int iM552 = C0015.m552("۟ۧۡ");
        while (true) {
            switch (iM552) {
                case 1746937:
                    iM552 = view != this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O ? C0013.f2 % (C0017.f10 % 7101) >= 0 ? C0016.m643("ۢۤۨ") : C0014.m221("ۤۡۢ") : C0014.f3 <= 0 ? C0016.m643("۠ۥۤ") : C0016.m643("ۧ۟ۡ");
                    break;
                case 1747837:
                    if (C0013.f2 % (C0016.f9 ^ 5592) >= 0) {
                        str = "ۨۢۥ";
                        iM552 = C0014.m221(str);
                    } else {
                        iM552 = (C0014.f3 * C0014.f3) ^ 1995216;
                    }
                    break;
                case 1748646:
                    if (C0014.f3 <= 0) {
                    }
                    break;
                case 1749603:
                    if (C0013.f2 >= 0) {
                        iM552 = C0017.m657("۠ۢۨ");
                    } else {
                        str = "ۢۤۨ";
                        iM552 = C0014.m221(str);
                    }
                    break;
                case 1749604:
                    this.f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000.removeCallbacks(this.f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO);
                    if ((C0014.f3 | (C0015.f6 + 6932)) <= 0) {
                        C0016.m649();
                    }
                    break;
                case 1749734:
                    break;
                case 1751557:
                    if (view == this.f3091O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O) {
                        str = "ۧ۟ۡ";
                    } else if (C0013.f2 >= 0) {
                        iM552 = C0017.m657("۠ۢۨ");
                    } else {
                        str = "ۢۤۨ";
                    }
                    iM552 = C0014.m221(str);
                    break;
                case 1754377:
                    if (z) {
                        iM552 = C0013.f2 >= 0 ? C0016.m643("ۡ۠ۥ") : C0014.m221("ۢ۠ۢ");
                    } else if (C0013.f2 >= 0) {
                        iM552 = C0017.m657("۠ۢۨ");
                    } else {
                        str = "ۢۤۨ";
                        iM552 = C0014.m221(str);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        TextView textView = this.f3091O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
        Handler handler = this.f3098O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000;
        if (view == textView || view == this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O) {
            if (keyEvent.getAction() != 0) {
                return false;
            }
            if (i != 66) {
                switch (i) {
                    case 19:
                    case 20:
                        EditText editText = this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O;
                        if (view == editText) {
                            this.f3091O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.requestFocus();
                        } else {
                            editText.requestFocus();
                        }
                        return true;
                    case 21:
                        this.f3102O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo.setDescendantFocusability(393216);
                        this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o.requestFocus();
                        if (this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.getVisibility() == 8) {
                            f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = 5;
                            this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo);
                        } else {
                            f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo--;
                            this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo);
                        }
                        return true;
                    case 22:
                        return true;
                    case 23:
                        break;
                    default:
                        return false;
                }
            }
            if (view == this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O) {
                InputMethodManager inputMethodManager = (InputMethodManager) view.getContext().getSystemService(C0017.m697(f7short, 246, 12, 2599));
                if (inputMethodManager != null) {
                    inputMethodManager.showSoftInput(this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O, 1);
                }
            } else {
                O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000();
            }
            handler.removeCallbacks(this.f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO);
            return true;
        }
        if (view != this.f3099O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o) {
            return false;
        }
        int action = keyEvent.getAction();
        O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = this.f3110O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00;
        if (action != 0) {
            if (keyEvent.getAction() != 1) {
                return false;
            }
            if (i != 22) {
                if (i != 23 && i != 66) {
                    return false;
                }
                this.f3105O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0 = false;
                return true;
            }
            int i2 = f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo;
            if (i2 == 1 || i2 == 2) {
                handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
            }
            O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
            return true;
        }
        if (i != 66) {
            if (i == 82) {
                if (f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo == 1) {
                    O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000);
                }
                O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                return true;
            }
            O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2 = this.f3108O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00;
            O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo3 = this.f3107O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo;
            switch (i) {
                case 19:
                    int i3 = f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo;
                    if (i3 == 5) {
                        int i4 = f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                        if (i4 > 0) {
                            f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = i4 - 1;
                            this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(i4, 0);
                            this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo);
                        } else {
                            f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.getItemCount() - 1;
                            this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(0, 0);
                            this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo);
                        }
                        this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, 0);
                        handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo3);
                        handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo3);
                    } else if (i3 == 0) {
                        int i5 = f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo;
                        if (i5 > 0) {
                            f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = i5 - 1;
                            this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(i5, 0);
                            this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo);
                        } else {
                            f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.getItemCount() - 1;
                            this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(0, 0);
                            this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo);
                        }
                        this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo, 0);
                        handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2);
                        handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2);
                    } else if (i3 == 1) {
                        int i6 = f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;
                        if (i6 > 0) {
                            f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = i6 - 1;
                            this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(i6, 0);
                            this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000);
                        } else {
                            f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.getItemCount() - 1;
                            this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(0, 0);
                            this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000);
                        }
                        this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000, 0);
                        handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                        handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    } else if (i3 == 2) {
                        int i7 = f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0;
                        if (i7 > 0) {
                            f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0 = i7 - 1;
                            this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.notifyItemChanged(i7, 0);
                            this.f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0);
                        } else {
                            f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0 = this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.getItemCount() - 1;
                            this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.notifyItemChanged(0, 0);
                            this.f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0);
                        }
                        this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.notifyItemChanged(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0, 0);
                        handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                        handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    } else if (i3 == 3) {
                        int i8 = f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0;
                        if (i8 > 0) {
                            f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0 = i8 - 1;
                            this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.notifyItemChanged(i8, 0);
                            this.f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0);
                        } else {
                            f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0 = this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.getItemCount() - 1;
                            this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.notifyItemChanged(0, 0);
                            this.f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0);
                        }
                        this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.notifyItemChanged(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0, 0);
                        O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0);
                    } else if (i3 == 4) {
                        int i9 = f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00;
                        if (i9 > 0) {
                            f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00 = i9 - 1;
                            this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.notifyItemChanged(i9, 0);
                            this.f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00);
                        } else {
                            f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00 = this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.getItemCount() - 1;
                            this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.notifyItemChanged(0, 0);
                            this.f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00);
                        }
                        this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.notifyItemChanged(f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00, 0);
                    }
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                    return true;
                case 20:
                    int i10 = f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo;
                    if (i10 == 5) {
                        int i11 = f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                        if (i11 < this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.getItemCount() - 1) {
                            f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo++;
                            this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(i11, 0);
                            this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo);
                        } else {
                            f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = 0;
                            O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                            o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO.notifyItemChanged(o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO.getItemCount() - 1, 0);
                            this.f3069O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo);
                        }
                        this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, 0);
                        handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo3);
                        handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo3);
                    } else if (i10 == 0) {
                        int i12 = f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo;
                        if (i12 < this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.getItemCount() - 1) {
                            f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo++;
                            this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(i12, 0);
                            this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo);
                        } else {
                            f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = 0;
                            O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                            o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0.notifyItemChanged(o00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0.getItemCount() - 1, 0);
                            this.f3070O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo);
                        }
                        this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo, 0);
                        handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2);
                        handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo2);
                    } else if (i10 == 1) {
                        int i13 = f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;
                        if (i13 < this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.getItemCount() - 1) {
                            f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000++;
                            this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(i13, 0);
                            this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000);
                        } else {
                            f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = 0;
                            O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                            o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.notifyItemChanged(o00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.getItemCount() - 1, 0);
                            this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000);
                        }
                        this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000, 0);
                        handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                        handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    } else if (i10 == 2) {
                        int i14 = f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0;
                        if (i14 < this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.getItemCount() - 1) {
                            f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0++;
                            this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.notifyItemChanged(i14, 0);
                            this.f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0);
                        } else {
                            f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0 = 0;
                            O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                            o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(o0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.getItemCount() - 1, 0);
                            this.f3072O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0);
                        }
                        this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.notifyItemChanged(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0, 0);
                        handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                        handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo);
                    } else if (i10 == 3) {
                        int i15 = f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0;
                        if (i15 < this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.getItemCount() - 1) {
                            f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0++;
                            this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.notifyItemChanged(i15, 0);
                            this.f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0);
                        } else {
                            f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0 = 0;
                            O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O = this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00;
                            o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.notifyItemChanged(o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.getItemCount() - 1, 0);
                            this.f3073O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0);
                        }
                        this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.notifyItemChanged(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0, 0);
                        O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0);
                    } else if (i10 == 4) {
                        int i16 = f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00;
                        if (i16 < this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.getItemCount() - 1) {
                            f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00++;
                            this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.notifyItemChanged(i16, 0);
                            this.f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00);
                        } else {
                            f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00 = 0;
                            O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO = this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0;
                            o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO.notifyItemChanged(o0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO.getItemCount() - 1, 0);
                            this.f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00);
                        }
                        this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.notifyItemChanged(f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00, 0);
                    }
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                    return true;
                case 21:
                    int i17 = f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo;
                    if (i17 == 5) {
                        if (O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00()) {
                            if (this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.getItemCount() != 0) {
                                f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo--;
                                int i18 = f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00;
                                if (i18 < 0 || i18 >= this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.getItemCount()) {
                                    f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00 = 0;
                                }
                            }
                            this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, 0);
                            this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.notifyItemChanged(f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00, 0);
                            this.f3068O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00);
                        }
                    } else if (i17 == 0) {
                        f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = 5;
                        this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo, 0);
                        this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, 0);
                    } else if (i17 == 1) {
                        if (f3048O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 && O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo() == 0) {
                            O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0();
                        } else {
                            if (this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.getVisibility() == 8) {
                                f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = 5;
                                this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, 0);
                            } else {
                                f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo--;
                                this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo, 0);
                            }
                            this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000, 0);
                        }
                    } else if (i17 == 2) {
                        f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = i17 - 1;
                        this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.notifyItemChanged(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0, 0);
                        this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000, 0);
                    } else if (i17 == 3) {
                        f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = i17 - 1;
                        this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.notifyItemChanged(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0, 0);
                        this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.notifyItemChanged(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0, 0);
                        O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo4 = this.f3109O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo;
                        handler.removeCallbacks(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo4);
                        handler.post(o000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo4);
                    }
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                    return true;
                case 22:
                    int i19 = f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo;
                    if (i19 == 4) {
                        if (this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.getItemCount() > 0) {
                            f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo++;
                            int i20 = f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                            if (i20 < 0 || i20 >= this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.getItemCount()) {
                                f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = 0;
                            }
                        }
                        this.f3092O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.notifyItemChanged(f3055O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00, 0);
                        this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, 0);
                    } else if (i19 == 5) {
                        if (this.f3080O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.getVisibility() == 8) {
                            if (f3049O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00) {
                                this.f3102O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo.setDescendantFocusability(131072);
                                this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.requestFocus();
                                f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = 1;
                            } else if (!f3050O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO && this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.getItemCount() > 0) {
                                f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = 1;
                                int i21 = f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;
                                if (i21 < 0 || i21 >= this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.getItemCount()) {
                                    f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = 0;
                                }
                            }
                            this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, 0);
                            this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000, 0);
                            this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000);
                        } else {
                            f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = 0;
                            int i22 = f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo;
                            if (i22 < 0 || i22 >= this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.getItemCount()) {
                                f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = 0;
                            }
                            this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO.notifyItemChanged(f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, 0);
                            this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo, 0);
                        }
                    } else if (i19 == 0) {
                        if (f3049O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00) {
                            this.f3102O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo.setDescendantFocusability(131072);
                            this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.requestFocus();
                            f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo++;
                        } else if (!f3050O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO && this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.getItemCount() > 0) {
                            f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo++;
                            int i23 = f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;
                            if (i23 < 0 || i23 >= this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.getItemCount()) {
                                f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = 0;
                            }
                        }
                        this.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.notifyItemChanged(f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo, 0);
                        this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000, 0);
                        this.f3071O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000);
                    } else if (i19 == 1) {
                        if (!f3049O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00 && !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o()) {
                            if (f3048O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 || O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo() == 1) {
                                f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo++;
                                this.f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0.notifyItemChanged(f3058O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000, 0);
                                this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.notifyItemChanged(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0, 0);
                            } else {
                                O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                            }
                        }
                    } else if (i19 == 2 && this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.getItemCount() > 0) {
                        f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo++;
                        int i24 = f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0;
                        if (i24 < 0 || i24 >= this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.getItemCount()) {
                            f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0 = 0;
                        }
                        this.f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000.notifyItemChanged(f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0, 0);
                        this.f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00.notifyItemChanged(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0, 0);
                        O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(f3060O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0);
                    }
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                    return true;
                case 23:
                    break;
                default:
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                    return false;
            }
        }
        if (!this.f3105O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0) {
            this.f3105O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0 = true;
            handler.post(this.f3111O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000);
        }
        return true;
    }
}
