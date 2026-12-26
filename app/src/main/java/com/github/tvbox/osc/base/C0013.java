package com.github.tvbox.osc.base;

import O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
import O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
import O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
import O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
import O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
import O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
import android.animation.Animator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.ServiceConnection;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.DisplayMetrics;
import android.util.LruCache;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.east.android.zlive.ZLives;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.dialog.C0017;
import com.github.tvbox.osc.ui.dialog.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.TimeZone;
import java.util.concurrent.locks.ReentrantLock;
import org.json.JSONArray;
import org.json.JSONObject;
import xyz.doikki.videoplayer.player.VideoView;

/* JADX INFO: renamed from: com.github.tvbox.osc.base.۟۟ۥۤۡ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public class C0013 {

    /* JADX INFO: renamed from: ۣ۟ۡ۠ۦ, reason: not valid java name and contains not printable characters */
    public static int f2 = -394;

    /* JADX INFO: renamed from: ۟۟۠ۥۦ, reason: not valid java name and contains not printable characters */
    public static void m93(Object obj) {
        if (m114() > 0) {
            ((ReentrantLock) obj).lock();
        }
    }

    /* JADX INFO: renamed from: ۟۟۠ۧۥ, reason: not valid java name and contains not printable characters */
    public static String m94(Object obj) {
        if (m114() > 0) {
            return obj.toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۡ۟ۡ, reason: not valid java name and contains not printable characters */
    public static int m95(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f2974O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟۟ۡ۟ۧ, reason: not valid java name and contains not printable characters */
    public static float m96(Object obj) {
        if (C0017.m696() >= 0) {
            return ((DisplayMetrics) obj).density;
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ۟۟ۢۤۢ, reason: not valid java name and contains not printable characters */
    public static O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo m97(Object obj) {
        if (C0017.m696() >= 0) {
            return ((LivePlayActivity) obj).f3015O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟۟۠ۡ, reason: not valid java name and contains not printable characters */
    public static int m98(Object obj) {
        if (C0015.m553() <= 0) {
            return ((ArrayList) obj).size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۣ۟۟ۤ, reason: not valid java name and contains not printable characters */
    public static O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 m99(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f3008O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۥۣۥ, reason: not valid java name and contains not printable characters */
    public static File m100(Object obj) {
        if (C0015.m553() < 0) {
            return ((Context) obj).getFilesDir();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۧ۟ۨ, reason: not valid java name and contains not printable characters */
    public static VideoView m101(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۧۧۨ, reason: not valid java name and contains not printable characters */
    public static Looper m102() {
        if (C0014.m223() >= 0) {
            return Looper.getMainLooper();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠ۡۥۥ, reason: not valid java name and contains not printable characters */
    public static void m103(Object obj, boolean z) {
        if (m114() >= 0) {
            ((Dialog) obj).setCanceledOnTouchOutside(z);
        }
    }

    /* JADX INFO: renamed from: ۣ۟۠۟۟, reason: not valid java name and contains not printable characters */
    public static String m104(Object obj, Object obj2) {
        if (C0017.m696() >= 0) {
            return ((DateFormat) obj).format((Date) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟۠۟ۡ, reason: not valid java name and contains not printable characters */
    public static View m105(Object obj, int i) {
        if (C0015.m553() <= 0) {
            return ((AppCompatActivity) obj).findViewById(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠ۨۥ, reason: not valid java name and contains not printable characters */
    public static void m106(Object obj, Object obj2) {
        if (m114() > 0) {
            ((LivePlayActivity) obj).O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0((String) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۡ۠۟ۤ, reason: not valid java name and contains not printable characters */
    public static void m107(Object obj, int i) {
        if (m114() >= 0) {
            ((View) obj).setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: ۟ۡۡۢ۟, reason: not valid java name and contains not printable characters */
    public static boolean m108(Object obj) {
        if (C0017.m696() > 0) {
            return ((Cursor) obj).moveToNext();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۡۢ۠ۢ, reason: not valid java name and contains not printable characters */
    public static int m109(Object obj) {
        if (C0017.m696() > 0) {
            return ((Message) obj).what;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۡۤ۟, reason: not valid java name and contains not printable characters */
    public static ArrayList m110(int i, int i2) {
        if (C0017.m696() > 0) {
            return O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O000000oooOoo00ooo0O0000000o00O0Oooo0OOO(i, i2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡۤۡۥ, reason: not valid java name and contains not printable characters */
    public static boolean m111(Object obj) {
        if (m114() >= 0) {
            return ((File) obj).exists();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۡۤۢۥ, reason: not valid java name and contains not printable characters */
    public static Context m112(Object obj) {
        if (m114() >= 0) {
            return ((View) obj).getContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡۧ۠ۥ, reason: not valid java name and contains not printable characters */
    public static boolean m113(Object obj) {
        if (C0017.m696() > 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۢ۟ۤ۠, reason: not valid java name and contains not printable characters */
    public static int m114() {
        return (-931) ^ C0015.f6;
    }

    /* JADX INFO: renamed from: ۣ۟ۢ۠ۧ, reason: not valid java name and contains not printable characters */
    public static ZLives m115(Object obj) {
        if (C0014.m223() > 0) {
            return ((LivePlayActivity) obj).f3019O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۢ۠۠, reason: not valid java name and contains not printable characters */
    public static LinearLayout m116(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f2990O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۢۢۡ, reason: not valid java name and contains not printable characters */
    public static void m117(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            ((LivePlayActivity) obj).O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0((String) obj2);
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۢۢۤ, reason: not valid java name and contains not printable characters */
    public static LinearLayout m118(Object obj) {
        if (C0014.m223() >= 0) {
            return ((O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) obj).f3102O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۧ۟ۧ, reason: not valid java name and contains not printable characters */
    public static StringBuilder m119(Object obj, int i) {
        if (C0017.m696() > 0) {
            return ((StringBuilder) obj).append(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۧۦۡ, reason: not valid java name and contains not printable characters */
    public static int m120(Object obj) {
        if (m114() >= 0) {
            return ((TimeZone) obj).getRawOffset();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۢۨۦ۟, reason: not valid java name and contains not printable characters */
    public static void m121(Object obj) {
        if (C0014.m223() >= 0) {
            ((LivePlayActivity) obj).O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO();
        }
    }

    /* JADX INFO: renamed from: ۣ۟۠۠۠, reason: not valid java name and contains not printable characters */
    public static int m122(Object obj) {
        if (C0017.m696() > 0) {
            return ((Point) obj).x;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۟۠ۡۤ, reason: not valid java name and contains not printable characters */
    public static JSONArray m123(Object obj, Object obj2) {
        if (m114() >= 0) {
            return ((JSONArray) obj).put(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۧ۠ۦ, reason: not valid java name and contains not printable characters */
    public static Bitmap m124(Object obj, int i, int i2, int i3, int i4, Object obj2) {
        if (C0017.m696() > 0) {
            return Bitmap.createBitmap((int[]) obj, i, i2, i3, i4, (Bitmap.Config) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤ۠ۢ, reason: not valid java name and contains not printable characters */
    public static boolean m125(Object obj) {
        if (m114() > 0) {
            return ((Boolean) obj).booleanValue();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۤ۠ۨ, reason: not valid java name and contains not printable characters */
    public static void m126(Object obj, Object obj2) {
        if (C0014.m223() > 0) {
            ((LivePlayActivity) obj).setTimeAbdSpeedColor((View) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۤۢۦۨ, reason: not valid java name and contains not printable characters */
    public static LinearLayout m127(Object obj) {
        if (m114() >= 0) {
            return ((LivePlayActivity) obj).f2978O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۤۥۤ, reason: not valid java name and contains not printable characters */
    public static String m128(Object obj) {
        if (m114() > 0) {
            return ((Context) obj).getPackageName();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۤۥۨ, reason: not valid java name and contains not printable characters */
    public static View m129(Object obj) {
        if (C0017.m696() > 0) {
            return ((Window) obj).getDecorView();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۦۡۡ, reason: not valid java name and contains not printable characters */
    public static O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo m130(Object obj) {
        if (m114() > 0) {
            return ((LivePlayActivity) obj).f3012O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۧ۟ۨ, reason: not valid java name and contains not printable characters */
    public static void m131(Object obj, Object obj2) {
        if (C0017.m696() > 0) {
            ((TextView) obj).setText((CharSequence) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۤۧۤ, reason: not valid java name and contains not printable characters */
    public static PackageInfo m132(Object obj, Object obj2, int i) {
        if (m114() > 0) {
            return ((PackageManager) obj).getPackageInfo((String) obj2, i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۨۦۨ, reason: not valid java name and contains not printable characters */
    public static Cursor m133(Object obj, Object obj2, Object obj3) {
        if (C0014.m223() >= 0) {
            return ((SQLiteDatabase) obj).rawQuery((String) obj2, (String[]) obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۥۡۤ۟, reason: not valid java name and contains not printable characters */
    public static boolean m134(Object obj, int i, long j) {
        if (C0014.m223() > 0) {
            return ((Handler) obj).sendEmptyMessageDelayed(i, j);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۦۣ۟ۢ, reason: not valid java name and contains not printable characters */
    public static void m135(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            ((TextClock) obj).setFormat24Hour((CharSequence) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۦ۟ۦ, reason: not valid java name and contains not printable characters */
    public static boolean m136(Object obj, Object obj2) {
        if (C0017.m696() > 0) {
            return ((String) obj).contains((CharSequence) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۦ۠ۡۨ, reason: not valid java name and contains not printable characters */
    public static Window m137(Object obj) {
        if (m114() >= 0) {
            return ((Activity) obj).getWindow();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦ۠ۦۢ, reason: not valid java name and contains not printable characters */
    public static Object m138(Object obj, Object obj2) {
        if (C0014.m223() >= 0) {
            return ((LruCache) obj).get(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۢۨ, reason: not valid java name and contains not printable characters */
    public static int m139(Object obj) {
        if (C0015.m553() <= 0) {
            return ((FragmentTransaction) obj).commit();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۦۥۣۡ, reason: not valid java name and contains not printable characters */
    public static boolean m140(Object obj) {
        if (m114() > 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۦۦۨۤ, reason: not valid java name and contains not printable characters */
    public static void m141(Object obj, int i, int i2, int i3, boolean z, boolean z2) {
        if (C0014.m223() >= 0) {
            ((LivePlayActivity) obj).O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(i, i2, i3, z, z2);
        }
    }

    /* JADX INFO: renamed from: ۟ۧ۟ۥۦ, reason: not valid java name and contains not printable characters */
    public static O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 m142() {
        if (m114() >= 0) {
            return LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧ۠ۥ, reason: not valid java name and contains not printable characters */
    public static boolean m143(Object obj) {
        if (C0017.m696() >= 0) {
            return ((PopupWindow) obj).isShowing();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟ۧۨۡ, reason: not valid java name and contains not printable characters */
    public static void m144(Object obj, Object obj2) {
        if (C0014.m223() > 0) {
            ((View) obj).setLayoutParams((ViewGroup.LayoutParams) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۧۥۣ۠, reason: not valid java name and contains not printable characters */
    public static void m145(Object obj, Object obj2) {
        if (m114() > 0) {
            ((Activity) obj).runOnUiThread((Runnable) obj2);
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۨ۟, reason: not valid java name and contains not printable characters */
    public static boolean m146(Object obj) {
        if (C0017.m696() >= 0) {
            return ((File) obj).canWrite();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۠ۥۣۢ, reason: not valid java name and contains not printable characters */
    public static void m147(Object obj, int i, int i2) {
        if (C0014.m223() > 0) {
            ((Calendar) obj).add(i, i2);
        }
    }

    /* JADX INFO: renamed from: ۠ۦ۟۟, reason: not valid java name and contains not printable characters */
    public static O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 m148(Object obj) {
        if (C0015.m553() < 0) {
            return ((O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) obj).f3094O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۦۦۦ, reason: not valid java name and contains not printable characters */
    public static int m149(Object obj, Object obj2) {
        if (m114() >= 0) {
            return ((Context) obj).checkCallingOrSelfPermission((String) obj2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۠ۧۦۡ, reason: not valid java name and contains not printable characters */
    public static int m150(Object obj) {
        if (C0017.m696() > 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1462O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۠ۨۦۥ, reason: not valid java name and contains not printable characters */
    public static void m151(Object obj) {
        if (C0017.m696() > 0) {
            Thread.setDefaultUncaughtExceptionHandler((Thread.UncaughtExceptionHandler) obj);
        }
    }

    /* JADX INFO: renamed from: ۣ۠ۨۧ, reason: not valid java name and contains not printable characters */
    public static int m152(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: ۡۡۤۦ, reason: not valid java name and contains not printable characters */
    public static boolean m153(Object obj, Object obj2) {
        if (C0015.m553() <= 0) {
            return ((String) obj).startsWith((String) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۡۤۥۨ, reason: not valid java name and contains not printable characters */
    public static void m154(Object obj, int i, int i2) {
        if (C0017.m696() >= 0) {
            ((Activity) obj).overridePendingTransition(i, i2);
        }
    }

    /* JADX INFO: renamed from: ۡۧۥۤ, reason: not valid java name and contains not printable characters */
    public static String m155(Object obj) {
        if (C0017.m696() >= 0) {
            return ((File) obj).getPath();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۥۣۢ, reason: not valid java name and contains not printable characters */
    public static int m156(Object obj) {
        if (C0014.m223() >= 0) {
            return ((List) obj).size();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۠۠ۥ, reason: not valid java name and contains not printable characters */
    public static boolean m157(Object obj) {
        if (m114() > 0) {
            return ((Iterator) obj).hasNext();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۣۧ۟, reason: not valid java name and contains not printable characters */
    public static int m158() {
        if (m114() > 0) {
            return O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۤۤۧ, reason: not valid java name and contains not printable characters */
    public static O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 m159(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f3020O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۥۡ, reason: not valid java name and contains not printable characters */
    public static Thread.UncaughtExceptionHandler m160() {
        if (C0015.m553() < 0) {
            return Thread.getDefaultUncaughtExceptionHandler();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۥۣۡ, reason: not valid java name and contains not printable characters */
    public static int m161(Object obj) {
        if (C0017.m696() >= 0) {
            return ((Configuration) obj).orientation;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۧۡۧ, reason: not valid java name and contains not printable characters */
    public static Object m162(Object obj) {
        if (m114() > 0) {
            return Objects.requireNonNull(obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۢۤ۟, reason: not valid java name and contains not printable characters */
    public static Object m163(Object obj, int i) {
        if (C0014.m223() > 0) {
            return ((List) obj).remove(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۢۨۥ, reason: not valid java name and contains not printable characters */
    public static void m164(Object obj) {
        if (C0015.m553() < 0) {
            ((Cursor) obj).close();
        }
    }

    /* JADX INFO: renamed from: ۣۤۡ, reason: not valid java name and contains not printable characters */
    public static void m165(Object obj) {
        if (C0015.m553() < 0) {
            ((LivePlayActivity) obj).O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o();
        }
    }

    /* JADX INFO: renamed from: ۣۤۨ۟, reason: not valid java name and contains not printable characters */
    public static int m166(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f2973O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۤۧ۠ۦ, reason: not valid java name and contains not printable characters */
    public static boolean m167(Object obj) {
        if (C0017.m696() >= 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۥ۟۠, reason: contains not printable characters */
    public static void m168(Object obj) {
        if (m114() >= 0) {
            ((O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) obj).O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo();
        }
    }

    /* JADX INFO: renamed from: ۥۣ۟ۢ, reason: contains not printable characters */
    public static Iterator m169(Object obj) {
        if (C0015.m553() < 0) {
            return ((JSONObject) obj).keys();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۥۢۨۧ, reason: contains not printable characters */
    public static int m170() {
        if (m114() >= 0) {
            return O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3059O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥۤۢۧ, reason: contains not printable characters */
    public static O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o m172(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LivePlayActivity) obj).f2971O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۡۢ۟, reason: contains not printable characters */
    public static int m173(Object obj) {
        if (m114() > 0) {
            return ((View) obj).getVisibility();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۡۢۢ, reason: contains not printable characters */
    public static StringBuilder m174(Object obj, Object obj2) {
        if (C0014.m223() >= 0) {
            return ((StringBuilder) obj).append(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧ۟۟ۦ, reason: not valid java name and contains not printable characters */
    public static FragmentTransaction m175(Object obj, int i, Object obj2) {
        if (C0014.m223() > 0) {
            return ((FragmentTransaction) obj).replace(i, (Fragment) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧ۠۟ۢ, reason: not valid java name and contains not printable characters */
    public static void m176(Object obj, Object obj2) {
        if (m114() > 0) {
            ((Context) obj).unbindService((ServiceConnection) obj2);
        }
    }

    /* JADX INFO: renamed from: ۧ۠ۥۣ, reason: not valid java name and contains not printable characters */
    public static O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o m177() {
        if (C0014.m223() > 0) {
            return O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣۧۤ, reason: not valid java name and contains not printable characters */
    public static O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO m178(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f3024O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨ۟ۤۤ, reason: not valid java name and contains not printable characters */
    public static String m179(int i) {
        if (C0017.m696() >= 0) {
            return Integer.toString(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۢۢ۠, reason: not valid java name and contains not printable characters */
    public static String m180(String str) {
        String string = "";
        int i = 0;
        String str2 = "";
        while (i < 15) {
            string = new StringBuffer().append(string).append(Integer.toHexString(i)).toString();
            String string2 = new StringBuffer().append(str2).append(((int) (Math.random() * ((double) 10))) ^ i).toString();
            i++;
            str2 = string2;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(str.length() / 2);
        for (int i2 = 0; i2 < str.length(); i2 += 2) {
            byteArrayOutputStream.write((string.indexOf(str.charAt(i2)) << 4) | string.indexOf(str.charAt(i2 + 1)));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        int length2 = str2.length();
        for (int i3 = 0; i3 < length; i3++) {
            byteArray[i3] = (byte) (byteArray[i3] ^ str2.charAt(i3 % length2));
        }
        for (int length3 = 0; length3 < byteArray.length; length3 = "".length() + 1) {
        }
        return new String(byteArray);
    }

    /* JADX INFO: renamed from: ۨۢۤۧ, reason: not valid java name and contains not printable characters */
    public static Drawable m181(Object obj, int i) {
        if (C0014.m223() >= 0) {
            return ((Context) obj).getDrawable(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۢۨۦ, reason: not valid java name and contains not printable characters */
    public static Class m182(Object obj) {
        if (C0017.m696() >= 0) {
            return obj.getClass();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۨۢۤ, reason: not valid java name and contains not printable characters */
    public static int m183(Object obj) {
        if (C0017.m696() > 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1442O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۨۤۡ, reason: not valid java name and contains not printable characters */
    public static void m184(Object obj) {
        if (C0017.m696() > 0) {
            ((Animator) obj).cancel();
        }
    }

    /* JADX INFO: renamed from: ۨۥۣۤ, reason: not valid java name and contains not printable characters */
    public static void m185(Object obj, Object obj2) {
        if (C0017.m696() >= 0) {
            ((Calendar) obj).setTime((Date) obj2);
        }
    }

    /* JADX INFO: renamed from: ۥۣۢۨ, reason: contains not printable characters */
    public static String m171(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }
}
