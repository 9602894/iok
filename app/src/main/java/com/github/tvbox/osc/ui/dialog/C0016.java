package com.github.tvbox.osc.ui.dialog;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.pm.PackageInfo;
import android.database.Cursor;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Message;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.Log;
import android.util.LruCache;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.widget.PopupWindow;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.recyclerview.widget.RecyclerView;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.base.C0013;
import com.github.tvbox.osc.base.C0014;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.activity.LoginActivity;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import java.util.logging.Level;
import java.util.regex.Matcher;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: renamed from: com.github.tvbox.osc.ui.dialog.۟ۥ۠ۧۥ, reason: contains not printable characters */
/* JADX INFO: loaded from: classes3.dex */
public class C0016 {

    /* JADX INFO: renamed from: ۣۣۤۡ, reason: not valid java name and contains not printable characters */
    public static int f9 = 442;

    /* JADX INFO: renamed from: ۟۟ۥۣۡ, reason: not valid java name and contains not printable characters */
    public static TextView m554(Object obj) {
        if (C0013.m114() > 0) {
            return ((LivePlayActivity) obj).O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۦۤ, reason: not valid java name and contains not printable characters */
    public static FragmentTransaction m555(Object obj) {
        if (C0013.m114() >= 0) {
            return ((FragmentManager) obj).beginTransaction();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۟ۧ۟ۥ, reason: not valid java name and contains not printable characters */
    public static int m556() {
        if (C0015.m553() <= 0) {
            return O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟۟ۧ۟ۧ, reason: not valid java name and contains not printable characters */
    public static boolean m557(int i, int i2) {
        if (C0014.m223() >= 0) {
            return O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo(i, i2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۟ۧ۠ۥ, reason: not valid java name and contains not printable characters */
    public static void m558(Object obj, Object obj2) {
        if (C0017.m696() > 0) {
            ((RecyclerView) obj).setAdapter((RecyclerView.Adapter) obj2);
        }
    }

    /* JADX INFO: renamed from: ۣ۟۟ۧۤ, reason: not valid java name and contains not printable characters */
    public static String m559(Object obj) {
        if (C0015.m553() < 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1494O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠۟۟ۨ, reason: not valid java name and contains not printable characters */
    public static TextView m560(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f3003O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠۠ۥۥ, reason: not valid java name and contains not printable characters */
    public static JSONArray m561(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((JSONObject) obj).getJSONArray((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟۠ۢ, reason: not valid java name and contains not printable characters */
    public static Object m562(Object obj, int i) {
        if (C0013.m114() > 0) {
            return ((List) obj).get(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟۠ۨ, reason: not valid java name and contains not printable characters */
    public static boolean m563(Object obj, Object obj2) {
        if (C0015.m553() <= 0) {
            return ((ArrayList) obj).addAll((Collection) obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟۠ۨۤۡ, reason: not valid java name and contains not printable characters */
    public static O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo m564(Object obj) {
        if (C0013.m114() >= 0) {
            return ((O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo) obj).f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡ۟ۧ۟, reason: not valid java name and contains not printable characters */
    public static boolean m565(Object obj, Object obj2, long j) {
        if (C0017.m696() > 0) {
            return ((Handler) obj).postDelayed((Runnable) obj2, j);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۡۢۢۤ, reason: not valid java name and contains not printable characters */
    public static TimeUnit m566() {
        if (C0015.m553() <= 0) {
            return TimeUnit.MILLISECONDS;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۡ۠ۨ, reason: not valid java name and contains not printable characters */
    public static boolean m567(Object obj) {
        if (C0013.m114() >= 0) {
            return ((Matcher) obj).matches();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۣ۟ۡۥ, reason: not valid java name and contains not printable characters */
    public static FragmentTransaction m568(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((FragmentTransaction) obj).addToBackStack((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۡۦ۠۟, reason: not valid java name and contains not printable characters */
    public static void m569(Object obj) {
        if (C0014.m223() > 0) {
            ((LivePlayActivity) obj).O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000();
        }
    }

    /* JADX INFO: renamed from: ۟ۡۨۧۤ, reason: not valid java name and contains not printable characters */
    public static GradientDrawable.Orientation m570(Object obj) {
        if (C0015.m553() <= 0) {
            return GradientDrawable.Orientation.valueOf((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢ۟۠ۦ, reason: not valid java name and contains not printable characters */
    public static boolean m571(Object obj) {
        if (C0013.m114() > 0) {
            return ((View) obj).requestFocus();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣ۟ۢ۠ۡ, reason: not valid java name and contains not printable characters */
    public static boolean m572(Object obj) {
        if (C0014.m223() >= 0) {
            return ((String) obj).isEmpty();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۢۡۥ۟, reason: not valid java name and contains not printable characters */
    public static App m573() {
        if (C0015.m553() < 0) {
            return App.f2953O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۢۤۡۨ, reason: not valid java name and contains not printable characters */
    public static void m574(Object obj) {
        if (C0013.m114() > 0) {
            ((HashMap) obj).clear();
        }
    }

    /* JADX INFO: renamed from: ۟ۢۥۢۧ, reason: not valid java name and contains not printable characters */
    public static boolean m575(Object obj) {
        if (C0013.m114() > 0) {
            return ((File) obj).createNewFile();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۢۦۥۤ, reason: not valid java name and contains not printable characters */
    public static TextView m576(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LivePlayActivity) obj).f2981O00000O00oOOo000000OOOo00OOOo0OooOO00OO0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟۟ۦۣ, reason: not valid java name and contains not printable characters */
    public static Boolean m577(boolean z) {
        if (C0013.m114() >= 0) {
            return Boolean.valueOf(z);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣ۟ۥ۠, reason: not valid java name and contains not printable characters */
    public static JSONObject m578(Object obj, Object obj2) {
        if (C0014.m223() >= 0) {
            return ((JSONObject) obj).getJSONObject((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۤۡۡ, reason: not valid java name and contains not printable characters */
    public static void m579(Object obj, int i) {
        if (C0015.m553() < 0) {
            ((TextView) obj).setTextColor(i);
        }
    }

    /* JADX INFO: renamed from: ۣ۟ۨۧ۟, reason: not valid java name and contains not printable characters */
    public static GradientDrawable.Orientation m580() {
        if (C0015.m553() <= 0) {
            return GradientDrawable.Orientation.BL_TR;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۤۤۦۨ, reason: not valid java name and contains not printable characters */
    public static int m581(Object obj) {
        if (C0017.m696() > 0) {
            return ((String) obj).hashCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۥۡۧۢ, reason: not valid java name and contains not printable characters */
    public static O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 m582() {
        if (C0014.m223() > 0) {
            return LivePlayActivity.f2959O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۥۥۡۤ, reason: not valid java name and contains not printable characters */
    public static void m583(Object obj) {
        if (C0015.m553() < 0) {
            ((LivePlayActivity) obj).O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo();
        }
    }

    /* JADX INFO: renamed from: ۟ۥۨۤۤ, reason: not valid java name and contains not printable characters */
    public static boolean m584(Object obj) {
        if (C0017.m696() >= 0) {
            return TextUtils.isEmpty((CharSequence) obj);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۥۨۤۧ, reason: not valid java name and contains not printable characters */
    public static int m585() {
        if (C0017.m696() > 0) {
            return O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3057O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۟ۦۡۧۡ, reason: not valid java name and contains not printable characters */
    public static boolean m586(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((HashSet) obj).contains(obj2);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۦۢ۟ۧ, reason: not valid java name and contains not printable characters */
    public static TextView m587(Object obj) {
        if (C0013.m114() > 0) {
            return ((LivePlayActivity) obj).f2984O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۥۨۦ, reason: not valid java name and contains not printable characters */
    public static WindowManager m588(Object obj) {
        if (C0017.m696() > 0) {
            return ((Activity) obj).getWindowManager();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۦۣۧ, reason: not valid java name and contains not printable characters */
    public static Object m589(Object obj, Object obj2, Object obj3) {
        if (C0015.m553() < 0) {
            return ((HashMap) obj).put(obj2, obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۦۦۥۤ, reason: not valid java name and contains not printable characters */
    public static String m590(Object obj) {
        if (C0013.m114() > 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1500O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧ۟۠۠, reason: not valid java name and contains not printable characters */
    public static TextView m591(Object obj) {
        if (C0014.m223() > 0) {
            return ((LivePlayActivity) obj).f2997O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۧ۟ۨ, reason: not valid java name and contains not printable characters */
    public static String m592(Object obj) {
        if (C0013.m114() >= 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1499O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣ۟ۧ۠, reason: not valid java name and contains not printable characters */
    public static Locale m593() {
        if (C0013.m114() > 0) {
            return Locale.CHINESE;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣ۟ۧۢۢ, reason: not valid java name and contains not printable characters */
    public static boolean m594(Object obj) {
        if (C0017.m696() > 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1501O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۧۤۦ۟, reason: not valid java name and contains not printable characters */
    public static HashSet m595() {
        if (C0017.m696() >= 0) {
            return LivePlayActivity.f2961O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧۦۣۤ, reason: not valid java name and contains not printable characters */
    public static TextView m596(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f2993O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۟ۧۧ۟, reason: not valid java name and contains not printable characters */
    public static void m597(Object obj) {
        if (C0017.m696() > 0) {
            ((Throwable) obj).printStackTrace();
        }
    }

    /* JADX INFO: renamed from: ۟ۧۧ۠ۧ, reason: not valid java name and contains not printable characters */
    public static boolean m598(Object obj) {
        if (C0017.m696() > 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO();
        }
        return false;
    }

    /* JADX INFO: renamed from: ۟ۨۤ, reason: not valid java name and contains not printable characters */
    public static String m599(String str) {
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
        while (str.length() > 0) {
            byteArrayOutputStream.write((string.indexOf(str.charAt(-2)) << 4) | string.indexOf(str.charAt(-1)));
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        int length = byteArray.length;
        int length2 = str2.length();
        for (int i2 = 0; i2 < length; i2++) {
            byteArray[i2] = (byte) (byteArray[i2] ^ str2.charAt(i2 % length2));
        }
        return new String(byteArray);
    }

    /* JADX INFO: renamed from: ۣ۠ۢۡ, reason: not valid java name and contains not printable characters */
    public static JSONObject m600(Object obj, int i) {
        if (C0014.m223() > 0) {
            return ((JSONArray) obj).optJSONObject(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۢۢ۟, reason: not valid java name and contains not printable characters */
    public static boolean m601(Object obj) {
        if (C0014.m223() >= 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1478O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۠ۥ۠۠, reason: not valid java name and contains not printable characters */
    public static String m602(Object obj) {
        if (C0015.m553() <= 0) {
            return ((String) obj).toLowerCase();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۦۥ۟, reason: not valid java name and contains not printable characters */
    public static void m603(Object obj, int i) {
        if (C0013.m114() >= 0) {
            ((GradientDrawable) obj).setColor(i);
        }
    }

    /* JADX INFO: renamed from: ۠ۦۦۧ, reason: not valid java name and contains not printable characters */
    public static String m604(Object obj, int i) {
        if (C0014.m223() > 0) {
            return ((Cursor) obj).getString(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۦۧ۟, reason: not valid java name and contains not printable characters */
    public static String m605(Object obj, Object obj2, Object obj3) {
        if (C0013.m114() >= 0) {
            return ((JSONObject) obj).optString((String) obj2, (String) obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۠ۧۦۣ, reason: not valid java name and contains not printable characters */
    public static Object m606(Object obj, Object obj2) {
        if (C0013.m114() >= 0) {
            return ((LruCache) obj).remove(obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۡ۟ۦۧ, reason: not valid java name and contains not printable characters */
    public static ObjectAnimator m607(Object obj) {
        if (C0017.m696() >= 0) {
            return ((LivePlayActivity) obj).f3010O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۣۡ۠, reason: not valid java name and contains not printable characters */
    public static boolean m608(Object obj, int i) {
        if (C0015.m553() <= 0) {
            return ((Handler) obj).sendEmptyMessage(i);
        }
        return false;
    }

    /* JADX INFO: renamed from: ۣۡ۠ۨ, reason: not valid java name and contains not printable characters */
    public static void m609(Object obj, int i) {
        if (C0015.m553() <= 0) {
            ((ViewGroup) obj).setDescendantFocusability(i);
        }
    }

    /* JADX INFO: renamed from: ۡۨۨۦ, reason: not valid java name and contains not printable characters */
    public static boolean m610(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f3013O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
        }
        return false;
    }

    /* JADX INFO: renamed from: ۢۡۤۥ, reason: not valid java name and contains not printable characters */
    public static Level m611() {
        if (C0013.m114() >= 0) {
            return Level.OFF;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۢۡۤ, reason: not valid java name and contains not printable characters */
    public static void m612(Object obj) {
        if (C0013.m114() > 0) {
            LivePlayActivity.O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00((JSONObject) obj);
        }
    }

    /* JADX INFO: renamed from: ۣۢۦۦ, reason: not valid java name and contains not printable characters */
    public static int m613(Object obj) {
        if (C0014.m223() >= 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۢۤۡ۟, reason: not valid java name and contains not printable characters */
    public static TimeZone m614(Object obj) {
        if (C0013.m114() > 0) {
            return TimeZone.getTimeZone((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۤۡۧ, reason: not valid java name and contains not printable characters */
    public static String m615(Object obj) {
        if (C0014.m223() >= 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۥ۠ۦ, reason: not valid java name and contains not printable characters */
    public static JSONObject m616(Object obj, Object obj2, Object obj3) {
        if (C0013.m114() >= 0) {
            return ((JSONObject) obj).put((String) obj2, obj3);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۥۦۢ, reason: not valid java name and contains not printable characters */
    public static TextPaint m617(Object obj) {
        if (C0013.m114() >= 0) {
            return ((TextView) obj).getPaint();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۢۧۡ۟, reason: not valid java name and contains not printable characters */
    public static Drawable m618(Object obj) {
        if (C0014.m223() > 0) {
            return Drawable.createFromPath((String) obj);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۢۨ۟, reason: not valid java name and contains not printable characters */
    public static Message m619(Object obj, int i, int i2, int i3, Object obj2) {
        if (C0013.m114() >= 0) {
            return ((Handler) obj).obtainMessage(i, i2, i3, obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۦۣ۟, reason: not valid java name and contains not printable characters */
    public static View m620(Object obj) {
        if (C0017.m696() > 0) {
            return ((LivePlayActivity) obj).f2995O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۦ۟ۤ, reason: not valid java name and contains not printable characters */
    public static Integer m621(int i) {
        if (C0014.m223() > 0) {
            return Integer.valueOf(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤ, reason: not valid java name and contains not printable characters */
    public static TextView m622(Object obj) {
        if (C0013.m114() > 0) {
            return ((LivePlayActivity) obj).f2998O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۤۤۢ, reason: not valid java name and contains not printable characters */
    public static void m623(Object obj) {
        if (C0014.m223() > 0) {
            ((ArrayList) obj).clear();
        }
    }

    /* JADX INFO: renamed from: ۤۤۨۢ, reason: not valid java name and contains not printable characters */
    public static void m624(Object obj) {
        if (C0017.m696() >= 0) {
            ((HashSet) obj).clear();
        }
    }

    /* JADX INFO: renamed from: ۤۥ۟ۨ, reason: not valid java name and contains not printable characters */
    public static O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00.O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo m625(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LivePlayActivity) obj).f3014O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۧۧۨ, reason: not valid java name and contains not printable characters */
    public static int m626(int i) {
        if (C0015.m553() <= 0) {
            return Math.abs(i);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥ۟ۡ۟, reason: contains not printable characters */
    public static float m628(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((Paint) obj).measureText((String) obj2);
        }
        return 0.0f;
    }

    /* JADX INFO: renamed from: ۥۥۤۨ, reason: contains not printable characters */
    public static int m629(Object obj) {
        if (C0014.m223() >= 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥۧۤۨ, reason: contains not printable characters */
    public static int m630(Object obj, Object obj2) {
        if (C0014.m223() >= 0) {
            return Log.e((String) obj, (String) obj2);
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۥۣۨ۟, reason: contains not printable characters */
    public static int m631(Object obj) {
        if (C0013.m114() > 0) {
            return ((Point) obj).y;
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۢ۠ۤ, reason: contains not printable characters */
    public static String m632(Object obj, int i) {
        if (C0015.m553() < 0) {
            return ((Matcher) obj).group(i);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۣ۠ۦ, reason: contains not printable characters */
    public static String m633(Object obj) {
        if (C0017.m696() >= 0) {
            return ((O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) obj).f1502O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۣۢ, reason: contains not printable characters */
    public static void m634() {
        if (C0015.m553() < 0) {
            System.gc();
        }
    }

    /* JADX INFO: renamed from: ۦۤ۟ۥ, reason: contains not printable characters */
    public static Handler m635(Object obj) {
        if (C0014.m223() >= 0) {
            return ((LoginActivity) obj).f3031O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۥۧۦ, reason: contains not printable characters */
    public static void m636(Object obj, int i, int i2) {
        if (C0014.m223() >= 0) {
            ((Calendar) obj).set(i, i2);
        }
    }

    /* JADX INFO: renamed from: ۦۦۣۨ, reason: contains not printable characters */
    public static Set m637(Object obj) {
        if (C0014.m223() >= 0) {
            return ((ConcurrentHashMap) obj).keySet();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۨ۠ۧ, reason: contains not printable characters */
    public static String m638(Object obj) {
        if (C0015.m553() <= 0) {
            return ((PackageInfo) obj).versionName;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۦۨۢ, reason: contains not printable characters */
    public static int m639(Object obj) {
        if (C0017.m696() > 0) {
            return ((KeyEvent) obj).getKeyCode();
        }
        return 0;
    }

    /* JADX INFO: renamed from: ۦۨۧ, reason: contains not printable characters */
    public static String m640(Object obj, Object obj2) {
        if (C0013.m114() > 0) {
            return ((String) obj).concat((String) obj2);
        }
        return null;
    }

    /* JADX INFO: renamed from: ۣۧ۟ۤ, reason: not valid java name and contains not printable characters */
    public static O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o m641(Object obj) {
        if (C0015.m553() <= 0) {
            return ((O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) obj).f3095O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧ۟ۦۥ, reason: not valid java name and contains not printable characters */
    public static TextView m642(Object obj) {
        if (C0015.m553() < 0) {
            return ((LivePlayActivity) obj).f2982O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۧۡۧۢ, reason: not valid java name and contains not printable characters */
    public static int m643(Object obj) {
        return obj.hashCode();
    }

    /* JADX INFO: renamed from: ۧۥۦۦ, reason: not valid java name and contains not printable characters */
    public static void m644(Object obj) {
        if (C0014.m223() > 0) {
            ((View) obj).requestLayout();
        }
    }

    /* JADX INFO: renamed from: ۨ۟ۨ۠, reason: not valid java name and contains not printable characters */
    public static long m645() {
        if (C0015.m553() < 0) {
            return System.currentTimeMillis();
        }
        return 0L;
    }

    /* JADX INFO: renamed from: ۨ۠ۢۦ, reason: not valid java name and contains not printable characters */
    public static Drawable m646(Object obj) {
        if (C0014.m223() >= 0) {
            return ((ProgressBar) obj).getIndeterminateDrawable();
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۢ۟ۡ, reason: not valid java name and contains not printable characters */
    public static View m647(Object obj) {
        if (C0014.m223() > 0) {
            return ((LivePlayActivity) obj).f2992O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۨۢۤ۟, reason: not valid java name and contains not printable characters */
    public static void m648(Object obj, int i) {
        if (C0017.m696() >= 0) {
            ((RecyclerView.Adapter) obj).notifyItemChanged(i);
        }
    }

    /* JADX INFO: renamed from: ۣۨۨۥ, reason: not valid java name and contains not printable characters */
    public static int m649() {
        return 931 ^ C0015.f6;
    }

    /* JADX INFO: renamed from: ۨۨۧ۟, reason: not valid java name and contains not printable characters */
    public static PopupWindow m650(Object obj) {
        if (C0017.m696() >= 0) {
            return ((O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00) obj).f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
        }
        return null;
    }

    /* JADX INFO: renamed from: ۤۨۦ, reason: not valid java name and contains not printable characters */
    public static String m627(short[] sArr, int i, int i2, int i3) {
        char[] cArr = new char[i2];
        for (int i4 = 0; i4 < i2; i4++) {
            cArr[i4] = (char) (sArr[i + i4] ^ i3);
        }
        return new String(cArr);
    }
}
