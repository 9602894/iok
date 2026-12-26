package com.github.tvbox.osc.base;

import O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
import O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
import O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
import O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Environment;
import android.os.Handler;
import android.os.Message;
import android.os.Process;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.android.cast.dlna.dmr.DLNARendererService;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import com.github.tvbox.osc.ui.dialog.C0017;
import com.github.tvbox.osc.ui.dialog.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
import com.github.tvbox.osc.ui.dialog.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
import com.github.tvbox.osc.ui.dialog.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;
import com.github.tvbox.osc.ui.dialog.O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.logging.Level;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.github.tvbox.osc.base.ۣ۟ۡۦۨ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public class C0014 {

    /* JADX INFO: renamed from: ۡۦۣۦ, reason: not valid java name and contains not printable characters */
    public static int f3 = 563;

    /* JADX INFO: renamed from: ۣۣ۟۟۠, reason: not valid java name and contains not printable characters */
    public static boolean m186(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            return ((Handler) obj).sendMessage((Message) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۟ۢ۠۠, reason: not valid java name and contains not printable characters */
    public static boolean m187(Object obj) {
        if (C0015.m553() <= 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟۟ۤ۠, reason: not valid java name and contains not printable characters */
    public static Bitmap.Config m188() {
        if (C0013.m114() > 0) {
            return Bitmap.Config.RGB_565;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۥۤ, reason: not valid java name and contains not printable characters */
    public static String m189(Object obj) {
        if (C0017.m696() > 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1509O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۥۤ۟, reason: not valid java name and contains not printable characters */
    public static void m190(Object obj, int i) {
        if (m223() >= 0) {
            ((Handler) obj).removeMessages(i);
        }
    }

    /* JADX INFO: renamed from: ۟۠۟۟ۥ, reason: not valid java name and contains not printable characters */
    public static Pattern m191(Object obj) {
        if (C0017.m696() > 0) {
            return Pattern.compile((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠۠ۥ۟, reason: not valid java name and contains not printable characters */
    public static TextClock m192(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f2991O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠۠ۦ۠, reason: not valid java name and contains not printable characters */
    public static int m193() {
        if (C0013.m114() > 0) {
            return O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۟۠۟ۢ, reason: not valid java name and contains not printable characters */
    public static boolean m194(Object obj, Object obj2) {
        if (m223() > 0) {
            return ((String) obj).endsWith((String) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۠ۦۤ۠, reason: not valid java name and contains not printable characters */
    public static String m195(Object obj) {
        if (C0015.m553() < 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1504O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡ۟۠ۧ, reason: not valid java name and contains not printable characters */
    public static void m196(Object obj) {
        if (C0013.m114() > 0) {
            ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0();
        }
    }

    /* JADX INFO: renamed from: ۟ۡ۠ۢ۠, reason: not valid java name and contains not printable characters */
    public static O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o m197(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f3005O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣ۟ۡۧ, reason: not valid java name and contains not printable characters */
    public static void m198(Object obj) {
        if (C0015.m553() <= 0) {
            ((O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) obj).O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O();
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۢ۟ۦ, reason: not valid java name and contains not printable characters */
    public static DisplayMetrics m199(Object obj) {
        if (m223() > 0) {
            return ((Resources) obj).getDisplayMetrics();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۡ۟ۤ, reason: not valid java name and contains not printable characters */
    public static int m200() {
        if (C0013.m114() > 0) {
            return Build.VERSION.SDK_INT;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣ۟ۢۡۡ, reason: not valid java name and contains not printable characters */
    public static String m201(Object obj, Object obj2) {
        if (m223() >= 0) {
            return ((JSONObject) obj).getString((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۥۣۢ, reason: not valid java name and contains not printable characters */
    public static void m202(Object obj, Object obj2) {
        if (m223() > 0) {
            ((Handler) obj).removeCallbacksAndMessages(obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۢۦۨ۟, reason: not valid java name and contains not printable characters */
    public static Date m203(Object obj) {
        if (C0015.m553() < 0) {
            return ((Calendar) obj).getTime();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۧۡۨ, reason: not valid java name and contains not printable characters */
    public static RelativeLayout m204(Object obj) {
        if (m223() > 0) {
            return ((LoginActivity) obj).f3032O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۧۦۥ, reason: not valid java name and contains not printable characters */
    public static O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O m205(Object obj) {
        if (m223() >= 0) {
            return ((O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) obj).f3096O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۢۨ۠, reason: not valid java name and contains not printable characters */
    public static boolean m206(Object obj) {
        if (C0013.m114() > 0) {
            return ((Activity) obj).isTaskRoot();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟۠۟, reason: not valid java name and contains not printable characters */
    public static DisplayMetrics m207(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f3002O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۡۧۤ, reason: not valid java name and contains not printable characters */
    public static Display m208(Object obj) {
        if (C0015.m553() < 0) {
            return ((WindowManager) obj).getDefaultDisplay();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۤۧۨ, reason: not valid java name and contains not printable characters */
    public static void m209(Object obj) {
        if (C0015.m553() <= 0) {
            ((LivePlayActivity) obj).O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O();
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۧۡۨ, reason: not valid java name and contains not printable characters */
    public static boolean m210(Object obj) {
        if (m223() > 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟ۧۦ۟, reason: not valid java name and contains not printable characters */
    public static TextView m211(Object obj) {
        if (C0017.m696() >= 0) {
            return ((LoginActivity) obj).f3029O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤ۟۠۟, reason: not valid java name and contains not printable characters */
    public static String m212(Object obj) {
        if (C0017.m696() > 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1506O0000Ooo0o00000O000OOoO00Oo0o0o0OooO0oOO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤ۠ۥۥ, reason: not valid java name and contains not printable characters */
    public static void m213(Object obj, int i, Object obj2) {
        if (C0013.m114() > 0) {
            ((Drawable) obj).setColorFilter(i, (PorterDuff.Mode) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۤۢ۟ۤ, reason: not valid java name and contains not printable characters */
    public static String m214() {
        if (C0013.m114() >= 0) {
            return LivePlayActivity.f2957O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۢۡۤ, reason: not valid java name and contains not printable characters */
    public static Integer[] m215(int i) {
        if (C0015.m553() < 0) {
            return LivePlayActivity.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۥ۟ۢۧ, reason: not valid java name and contains not printable characters */
    public static boolean m216(Object obj, Object obj2) {
        if (C0017.m696() > 0) {
            return ((String) obj).equals(obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۥۡ۠ۦ, reason: not valid java name and contains not printable characters */
    public static void m217(Object obj, boolean z) {
        if (C0017.m696() >= 0) {
            ((ProgressBar) obj).setIndeterminate(z);
        }
    }

    /* JADX INFO: renamed from: ۟ۥۣۡۡ, reason: not valid java name and contains not printable characters */
    public static Object m218(Object obj) {
        if (C0015.m553() < 0) {
            return ((Iterator) obj).next();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۥۡۧۦ, reason: not valid java name and contains not printable characters */
    public static O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo m219() {
        if (C0015.m553() < 0) {
            return LivePlayActivity.O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦ۟ۤۡ, reason: not valid java name and contains not printable characters */
    public static int m220(Object obj) {
        if (C0015.m553() < 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1505O0000Ooo0Oo0ooOOOO0OoooOO000OoOOO0oOO0oO;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۦۣۡۢ, reason: not valid java name and contains not printable characters */
    public static int m221(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: ۟ۦۡۨۢ, reason: not valid java name and contains not printable characters */
    public static File m222(Object obj, Object obj2) {
        if (C0015.m553() < 0) {
            return ((Context) obj).getExternalFilesDir((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۣۤۧ, reason: not valid java name and contains not printable characters */
    public static int m223() {
        return (-576) ^ C0015.f6;
    }

    /* JADX INFO: renamed from: ۟ۦۤۦ۟, reason: not valid java name and contains not printable characters */
    public static void m224(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            ((Display) obj).getSize((Point) obj2);
        }
    }

    /* JADX INFO: renamed from: ۟ۦۥۤ۠, reason: not valid java name and contains not printable characters */
    public static ViewGroup.LayoutParams m225(Object obj) {
        if (C0015.m553() < 0) {
            return ((View) obj).getLayoutParams();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۥۧۡ, reason: not valid java name and contains not printable characters */
    public static File m226(Object obj) {
        if (C0017.m696() > 0) {
            return ((Context) obj).getCacheDir();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۧۨ۠, reason: not valid java name and contains not printable characters */
    public static boolean m227(Object obj) {
        if (C0015.m553() <= 0) {
            return ((SQLiteDatabase) obj).isOpen();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟ۧ۠ۡ, reason: not valid java name and contains not printable characters */
    public static O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo m228(Object obj) {
        if (m223() > 0) {
            return ((O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) obj).f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧۢۨۢ, reason: not valid java name and contains not printable characters */
    public static int m229() {
        if (C0013.m114() >= 0) {
            return Process.myPid();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۧۤۦۧ, reason: not valid java name and contains not printable characters */
    public static boolean m230(Object obj) {
        if (m223() >= 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1468O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۧۦۨۢ, reason: not valid java name and contains not printable characters */
    public static String m231(Object obj) {
        if (C0013.m114() >= 0) {
            return ((StringBuilder) obj).toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۨۥ۟, reason: not valid java name and contains not printable characters */
    public static String m232(Object obj, Object obj2, Object obj3) {
        if (m223() > 0) {
            return ((String) obj).replace((CharSequence) obj2, (CharSequence) obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۢ۟۠, reason: not valid java name and contains not printable characters */
    public static String m233(String str) {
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

    /* JADX INFO: renamed from: ۣ۠ۡۧ, reason: not valid java name and contains not printable characters */
    public static void m234(Object obj) {
        if (m223() > 0) {
            ((LivePlayActivity) obj).O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0();
        }
    }

    /* JADX INFO: renamed from: ۣ۠ۧۥ, reason: not valid java name and contains not printable characters */
    public static DLNARendererService m235(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f3006O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۥۡۧ, reason: not valid java name and contains not printable characters */
    public static long m236(Object obj, Object obj2, long j) {
        if (C0017.m696() > 0) {
            return ((JSONObject) obj).optLong((String) obj2, j);
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ۠ۨۥۥ, reason: not valid java name and contains not printable characters */
    public static boolean m237(Object obj, Object obj2) {
        if (C0013.m114() >= 0) {
            return ((HashSet) obj).add(obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۠ۨۧۥ, reason: not valid java name and contains not printable characters */
    public static int m238(Object obj) {
        if (C0013.m114() >= 0) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۣۡۡۤ, reason: not valid java name and contains not printable characters */
    public static Matcher m240(Object obj, Object obj2) {
        if (C0017.m696() >= 0) {
            return ((Pattern) obj).matcher((CharSequence) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۡۥۡ, reason: not valid java name and contains not printable characters */
    public static TextView m241(Object obj) {
        if (C0013.m114() > 0) {
            return ((LivePlayActivity) obj).f2975O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۡۥ۠۠, reason: not valid java name and contains not printable characters */
    public static void m242(Object obj) {
        if (m223() > 0) {
            ((LivePlayActivity) obj).finish();
        }
    }

    /* JADX INFO: renamed from: ۣۡۧۢ, reason: not valid java name and contains not printable characters */
    public static String m243() {
        if (C0015.m553() <= 0) {
            return Environment.DIRECTORY_DOCUMENTS;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۡۨۥ۟, reason: not valid java name and contains not printable characters */
    public static void m244(int i) {
        if (m223() >= 0) {
            Process.killProcess(i);
        }
    }

    /* JADX INFO: renamed from: ۢ۟ۡۤ, reason: not valid java name and contains not printable characters */
    public static void m245(Object obj, boolean z) {
        if (C0017.m696() > 0) {
            ((Dialog) obj).setCancelable(z);
        }
    }

    /* JADX INFO: renamed from: ۣۢ۟ۤ, reason: not valid java name and contains not printable characters */
    public static String m246() {
        if (m223() > 0) {
            return "";
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۢۡۢ, reason: not valid java name and contains not printable characters */
    public static PackageManager m247(Object obj) {
        if (C0017.m696() >= 0) {
            return ((Context) obj).getPackageManager();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۤۤ, reason: not valid java name and contains not printable characters */
    public static View m248(Object obj, int i) {
        if (C0013.m114() >= 0) {
            return ((Dialog) obj).findViewById(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۤۧۥ, reason: not valid java name and contains not printable characters */
    public static int m249(Object obj, int i) {
        if (C0017.m696() >= 0) {
            return ((Resources) obj).getColor(i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۢۦ۟ۧ, reason: not valid java name and contains not printable characters */
    public static LinearLayout m250(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f2979O000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۦۣۧ, reason: not valid java name and contains not printable characters */
    public static O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO m251(Object obj) {
        if (C0015.m553() <= 0) {
            return ((LivePlayActivity) obj).f3023O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۥۢ, reason: not valid java name and contains not printable characters */
    public static void m252(Object obj, int i) {
        if (m223() >= 0) {
            ((O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo) obj).O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(i);
        }
    }

    /* JADX INFO: renamed from: ۣۣۡۥ, reason: not valid java name and contains not printable characters */
    public static ProgressBar m253(Object obj) {
        if (m223() > 0) {
            return ((LoginActivity) obj).f3030O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۦۨ۟, reason: not valid java name and contains not printable characters */
    public static boolean m254(Object obj) {
        if (C0017.m696() >= 0) {
            return ((ArrayList) obj).isEmpty();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۧۡ, reason: not valid java name and contains not printable characters */
    public static O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO m255(Object obj) {
        if (m223() > 0) {
            return ((O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo) obj).f3303O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۧۧ۠, reason: not valid java name and contains not printable characters */
    public static HashMap m256(Object obj) {
        if (C0017.m696() >= 0) {
            return ((LivePlayActivity) obj).f3017O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۨۡ, reason: not valid java name and contains not printable characters */
    public static String m257(Object obj) {
        if (C0013.m114() >= 0) {
            return ((File) obj).getAbsolutePath();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۢۧ, reason: not valid java name and contains not printable characters */
    public static void m258(Object obj, int i) {
        if (m223() >= 0) {
            ((ImageView) obj).setVisibility(i);
        }
    }

    /* JADX INFO: renamed from: ۤۥۣۢ, reason: not valid java name and contains not printable characters */
    public static int m259() {
        if (C0017.m696() > 0) {
            return O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥۣۣۧ, reason: contains not printable characters */
    public static O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO m260(Object obj) {
        if (C0015.m553() < 0) {
            return ((O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) obj).f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۥۣۧۦ, reason: contains not printable characters */
    public static int m261() {
        if (m223() >= 0) {
            return O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۣ۟ۨ, reason: contains not printable characters */
    public static String m262(Object obj) {
        if (C0017.m696() > 0) {
            return ((O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1507O0000OooO000O0OO0OO0O0oO00OoOOo0Oo0O000O;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦ۠ۧۥ, reason: contains not printable characters */
    public static Object m263(Object obj, Object obj2) {
        if (C0017.m696() >= 0) {
            return ((HashMap) obj).remove(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۢ۟ۥ, reason: contains not printable characters */
    public static String m264(Object obj) {
        if (C0013.m114() >= 0) {
            return ((JSONObject) obj).toString();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۣۢۨ, reason: contains not printable characters */
    public static Context m265(Object obj) {
        if (C0013.m114() >= 0) {
            return ((Context) obj).getApplicationContext();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۣۤۥ, reason: contains not printable characters */
    public static int m266(Object obj, Object obj2, Object obj3, Object obj4) {
        if (m223() >= 0) {
            return ((SQLiteDatabase) obj).delete((String) obj2, (String) obj3, (String[]) obj4);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۨۢۨ, reason: contains not printable characters */
    public static void m267(Object obj, int i, float f) {
        if (m223() > 0) {
            ((TextView) obj).setTextSize(i, f);
        }
    }

    /* JADX INFO: renamed from: ۣۧ۠۠, reason: not valid java name and contains not printable characters */
    public static void m268(int i) {
        if (C0013.m114() >= 0) {
            System.exit(i);
        }
    }

    /* JADX INFO: renamed from: ۧۥۢ۠, reason: not valid java name and contains not printable characters */
    public static Level m269() {
        if (C0015.m553() < 0) {
            return Level.WARNING;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧۨۥۦ, reason: not valid java name and contains not printable characters */
    public static Boolean m270() {
        if (C0015.m553() <= 0) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨ۠ۧۡ, reason: not valid java name and contains not printable characters */
    public static void m271(Object obj, int i) {
        if (C0015.m553() <= 0) {
            ((Dialog) obj).setContentView(i);
        }
    }

    /* JADX INFO: renamed from: ۨۦ۠ۡ, reason: not valid java name and contains not printable characters */
    public static void m272(Object obj, Object obj2) {
        if (C0013.m114() >= 0) {
            ((RecyclerView) obj).addItemDecoration((RecyclerView.ItemDecoration) obj2);
        }
    }

    /* JADX INFO: renamed from: ۨۦۦ۠, reason: not valid java name and contains not printable characters */
    public static O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o m273(Object obj) {
        if (m223() > 0) {
            return ((LoginActivity) obj).f3033O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۧۧۧ, reason: not valid java name and contains not printable characters */
    public static boolean m274(Object obj) {
        if (C0015.m553() < 0) {
            return ((HashSet) obj).isEmpty();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۡۡۧۨ, reason: not valid java name and contains not printable characters */
    public static String m239(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }
}
