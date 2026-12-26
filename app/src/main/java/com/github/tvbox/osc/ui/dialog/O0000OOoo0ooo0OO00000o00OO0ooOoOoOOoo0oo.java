package com.github.tvbox.osc.ui.dialog;

import O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO;
import O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0;
import android.content.pm.PackageManager;
import android.graphics.drawable.ColorDrawable;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.core.view.InputDeviceCompat;
import androidx.media3.exoplayer.Renderer;
import androidx.media3.exoplayer.rtsp.RtspMessageChannel;
import com.github.tvbox.osc.base.C0013;
import com.github.tvbox.osc.base.C0014;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.activity.LivePlayActivity;
import com.github.tvbox.osc.ui.tv.CustomView.CustomLayoutManager;
import com.github.tvbox.osc.ui.tv.CustomView.CustomRecyclerView;
import com.orhanobut.hawk.Hawk;
import com.player.ku9pz.R;
import com.tencent.smtt.sdk.QbSdk;
import com.tencent.smtt.sdk.TbsListener;
import com.warkiz.widget.IndicatorSeekBar;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import okhttp3.HttpUrl;
import okhttp3.dnsoverhttps.DnsOverHttps;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaPlayer;
import xyz.doikki.videoplayer.player.VideoView;
import xyz.doikki.videoplayer.render.RenderViewFactory;
import xyz.doikki.videoplayer.render.TextureRenderViewFactory;

/* JADX INFO: loaded from: classes3.dex */
public final class O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo implements View.OnKeyListener, View.OnClickListener {
    public static int O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO = 0;

    /* JADX INFO: renamed from: O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o, reason: collision with root package name */
    public static int f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = 0;

    /* JADX INFO: renamed from: O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0, reason: collision with root package name */
    public static int f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = 0;

    /* JADX INFO: renamed from: O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000, reason: collision with root package name */
    public static int f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = 1;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f8short = {28286, 20880, 29483, 31884, 30061, 21222, 19572, 25594, 31088, -30176, -26682, 25894, 28468, 28327, -32729, 29943, 22830, 30547, 28809, 32558, -30827, -26062, 30614, 30769, 25716, 31600, -30220, 32036, 21099, 23385, -30310, 32074, 22974, -31807, -32745, 29895, 21593, 19449, -29039, 31297, 24560, 27664, -32112, 30272, 25646, 30755, -30106, 32438, -32727, 29131, 27763, 22213, 32355, -25542, 24716, 17619, -31224, 28283, 26863, 25885, 26226, 32096, -28142, -29695, 25699, 28034, 30250, 24026, 2951, 2945, 2950, 2949, -25649, -25722, 26928, -29257, 22010, 27719, 24122, 28743, -25231, 29522, 26922, -25981, -28141, -25903, -28545, -26435, 27890, 30156, 20776, -29865, -30563, -27334, 967, 978, 965, -30688, -27257, 2261, 2252, 2256, 2257, -32388, 28431, 553, 527, 537, 526, 573, 539, 537, 530, 520, 2731, 2694, 2690, 2695, 2694, 2705, 2704, 22423, -29208, 1508, 1509, 1523, 1507, 21142, -25365, 3175, 3174, 3184, 3168, 24704, 32644, 25416, -27830, 28249, 29021, 30518, -26504, 21642, -28939, 20579, 28314, 22032, -26515, 24187, 24706, 21685, -28629, 1411, 1430, 1409, 21910, -28408, 25043, -32470, -28103, -32410, 23078, 22366, 21710, 26414, 27159, -30250, 24248, 25124, -32113, 20998, 30677, -27252, -26641, 22900, -27965, -30049, 24760, 24860, -28197, -24903, 23143, 18933, -28972, 32566, -29561, 22769, 25834, 21624, 21573, -30492, -30304, -27583, 22094, 30771, 22352, -27698, 24037, 32290, 22031, 20977, 24078, 30870, 22699, -26785, -26816, 22202, 21908, 24251, 28514, 29551, -30572, 28322, 30365, 21206, -30207, 32726, -30242, -29176, -32640, 21750, 21034, 26016, -29496, 22718, -30557, 23006, -26814, 21641, 24085, 27039, 28431, 24339, -32283, -28494, -26821, -28209, 27581, 24211, 22192, 31346, 30925, 21309, 537, 524, 539, 24073, 31590, 24200, 24689, -31800, 30488, 27838, 30689, 27595, 21777, 26977, 28543, 21782, 17132, -29784, -27501, 22215, 26530, 32260, -25558, 17779, -27696, -29207, 22572, -30787, 29549, 28115, -27214, 26278, 24760, 2156, 2174, 2169, -28427, 24583, 20595, 23186, 3006, 2996, 2985, -31864, -27937, 25161, 28976, 23619, -31339, 28062, 22704, 22622, 19871, 19757, 25251, -32143, 20680, 17966, 27040, 407, 390, 390, 20023, 25017, 2727, 2746, 2748, 29318, -31991, 1649, 1644, 1642, -30381, -28705, 32412, 31928, -29820, 31334, 3062, 3061, 3060, 29651, -32164, 870, 869, 868, -29632, -30004, 3100, 3073, 3094, 29749, -31302, 3213, 3216, 3207, -31833, -31445, -29491, 22118, 29866, 24302, -27217, -32557, 1164, 1163, 1159, 1156, 2274, 2284, 2277, 21229, 23491, 22125, 23609, 893, 890, 828, 2276, 2279, 2212, 677, 739, 625, 624, 563, 1414, 1410, 1476, 2329, 2331, 2392, 3126, 3127, 30165, 22537, -25142, -31783, 596, 598, 31668, 22120, -27733, -29256, 22269, -28061, -27069, -30640, 2595, 29632, 24092, -25633, -31284, 1634, 32643, 21087, -26724, -30321, 2550, 28689, 24013, -26610, -31203, 2859, 2842, 2823, 2827, 2826, 2829, 2842, 3273, 3311, 3304, 3324, 3323, 3321, 3327, 797, 778, 793, 1613, 1628, 1608, 29854, 30394, 23008, 24669, 2622, 2643, 23523, 25182, 259, 309, 292, -29356, -30078, -26373, -31157, 27840, 28877, 2403, 2404, 2426, 25019, 24616, 21374, 1349, 1395, 1395, 1405, 1346, 1401, 26241, 31372, 32164, 25640, -27974, -29686, 31862, 26106, -29327, 21627, 29777, 26120, 18063, 30372, 23045, 30407, 2098, 19719, 32044, 20877, 32079, 953, 20177, 32558, 21495, 32565, 22795, -31884, 22810, 30168, 2773, 2752, 2775, 26632, 22896, 22213, 29610, 795, 782, 793, 19806, 30122, 24331, 31332, -26829, -32177, -28547, 21180, 30813, 23574, 20912, 28489, 638, 512, 614, 21709, 27188, 19755, 21371, -28510, 24656, 18028, -25487, 27779, 18995, 2248, 2285, 2254, 2300, 2280, 2299, 2285, 2307, 2343, 2355, 2358, 2411, 22437, -27845, -29872, -32383, -26728, -28565, 2502, 2499, 2501, 1199, 1159, 1159, 1167, 1156, 1165, 31947, 21115, 27075, 23789, 25442, 23877, 27699, 22813, 27692, 20565, 25795, 31687, 18894, 28986, 25072, 32500, -31895, 28407, 27825, 29621, 21887, -28794, 23358, 25348, -31276, 20497, -31235, 21916, 1539, 1562, 21060, -30816, 21093, 26049, -25184, 23866, 25539, 28227, 17714, 25814, -25417, 2706, 2691, 2691, 30144, 20875, 26222, -25073, 23164, -32765, 18016, -30954, 26994, -28397, 24667, 20551, 21856, -28897, 26001, -25104, 3025, 3012, 3027, 29831, 20684, 27852, 29640, 30115, -25875, 20566, 25526, 28303, -29362, 30996, -25779, -26322, 22453, 21588, -28470, 24289, 32038, 21179, 21829, 23226, 31778, 21943, -26045, -26020, 23462, -31136, 24662, 30825, 23586, -31438, 28901, -30995, -32453, -29545, 22753, 24125, 27063, -27539, 22438, 23866, 27312, 23568, 22335, 25660, 21536, -29994, -25727, -25430, -27704, 22294, 17540, 20687, 28214, -24665, 23910, 22324, 28430, -30242, 23579, 27765, 20542, -31583, 21696, -30594, -26811, 18679, 26489, 25856, 18715, 25145, 25623, 27762, -28939, 32535, 3283, 3266, 3266, 17267, 27901, 30543, 25131, 24973, 25289, 25244, 22702, -1949, 1907, 25282, 24966, 25043, 23521, -1236, 1084, 1031, 13367, 19416, 23867, 22980, 29651, -28200, -25426, 27574, -31755, 17004, 23392, 16916, 3310, 3323, 3313, 3323, 3325, 3327, 3316, 3235, 3235, 21402, 25098, 21001, -3178, 24432, 28490, 17153, -29504, 22674, 20687, 30112, 24069, -29593, -3178, 28378, 27539, -32290, 25098, 27647, -29328, 29643, 17040, 3254, 3258, -31755, 17004, 17047, 24408, 17044, 16993, 17359, 24236, 17350, 3254, 3258, 17040, 17338, 3254, 3258, 23602, 22466, 3254, 3258, 17041, -31769, 30675, 23839, 22307, 15512, -31755, 17004, 24023, -32349, 17038, 16991, 17153, 25041, -30897, 17381, 31154, 3254, 3258, -30867, 16916, 22291, -31649, 22676, 3240, 3246, 20629, 26988, 23839, 24250, -25858, 15512, -31755, 17004, 17381, 31154, -30867, -25361, 22290, 31330, 24041, 24655, 21265, 24655, -31394, -3178, 29979, 26616, 26784, 21180, 16993, 17359, -32290, 25098, -31935, -31530, 17338, 26679, -3178, 27052, -32349, 28300, 22964, 24524, 30675, 15512, 3216, -31755, 17004, 27002, 24193, 21088, 16993, 17359, -25107, 3235, 22679, 17107, 31262, 22274, 26915, 29502, 15515, 24054, 17293, 24429, 28300, 29643, 30275, -3178, -32590, -25944, 17040, 21449, 24397, -27123, -3173, 21784, 27539, 32427, 21991, -29537, -29328, 21088, 29278, 29277, -3178, -30867, -25361, 22290, 17040, -31894, -31394, 24195, 15512, 3216, 28361, 24479, 24220, 24395, -30867, 17223, 31171, 23904, 21918, 3216, 3314, 3310, 3310, 3306, 3305, 3232, 3253, 3253, 3325, 3315, 3310, 3314, 3311, 3320, 3252, 3321, 3317, 3319, 3253, 3289, 3323, 3310, 3276, 3317, 3326, 3278, 3276, 3285, 3324, 3324, 3315, 3321, 3315, 3323, 3318, 3253, 3278, 3276, 3288, 3317, 3298, 3285, 3273, 3289, 3216, 3314, 3310, 3310, 3306, 3305, 3232, 3253, 3253, 3325, 3315, 3310, 3314, 3311, 3320, 3252, 3321, 3317, 3319, 3253, 3310, 3323, 3313, 3323, 3325, 3327, 3316, 3235, 3235, 3253, 3288, 3317, 3298, 3216, -31755, 17004, -25486, 24220, 3315, 3321, 3317, 3316, 29114, 27594, 27647, -29328, 3315, 3321, 3317, 3316, 3324, 3317, 3316, 3310, 21225, 24426, -3178, 29114, 27594, 16991, 17153, 21221, 
    21949, 31154, 28333, 16958, 25051, 22524, 17146, 17381, 31154, -3178, 27568, 29269, 3315, 3321, 3317, 3316, 3324, 3317, 3316, 3310, 28300, 24044, 24041, -29490, 24054, 24418, 17148, -25608, 28434, 27609, -30942, 24437, -3178, 17047, 21261, 31154, 16916, 16993, 17359, 23004, 17024, 31154, -25458, 15512, -32551, -28274, 24856, 29281, 3066, 3048, 3055, 3067, 3044, 3048, 3066, 22829, -31504, 30710, 23558, 24040, -26250, 22688, 21391, -24845, -28271, 21839, 18141, -27856, -29844, 24907, 24815, 2676, 17553, 28539, 26965, 2589, 2590, 2591, -31817, 29269, -25039, -26427, 25271, 22425, 1519, 19210, 24800, 26318, 1418, 1431, 1408, -29652, 32206, 22512, 23775, 28636, 24512, -32458, -28575, -26443, 23422, 20962, 26216, -30388, 23866, -29401, 23642, 2971, 2946, 2953, 2973, 2978, 3006, 2980, 3001, 2980, 2978, 2979, -32185, 22065, 20717, 26471, -30436, 31947, -30013, -29419, -31618, 29097, -30815, -32649, 22096, 21666, 24461, -2898, -32683, 26442, 27309, 22632, 28244, 23249, -25009, -30688, 28182, 30249, 21090, 22678, 21433, 25184, 32365, 22637, -26727, -26746, 22140, 21431, 21577, 23478, 32046, 22855, -25127, 21490, 28725, -31738, -26137, 23528, 30101, 26785, 22579, 22542, -31569, -29391, 22855, -28830, 32384, 21657, -25884, 2632, 2633, 2655, 2639, 23508, -32341, 2439, 2438, 2448, 2432, 31894, -24881, -25428, 21047, 21357, 28657, -28838, 24531, 22391, 25751, 27054, -30097, -24672, -29441, 22463, 23239, 21073, -26929, 26132, -30995, 20693, -27573, 483, 502, 481, 23121, -27604, 21050, 27843, 23139, -32740, 24202, 24691, 25900, 31272, 31811, -27891, 25820, 31704, 26388, -26858, 3235, 3244, 3235, 23043, 25039, 32459, 24141, 31300, -27173, 25967, -32280, 22949, 24600, 28487, 26278, 32014, 22270, 24713, 21120, 26787, -28478, 1767, 1782, 1782, 31157, 24062, -1607, 25644, 22053, 27654, -27545, 21757, 27140, 26500, 19701, -740, 25702, 22127, 27724, -27603, 524, 537, 526, 32090, 22801, 26574, 19647, -682, 27951, 24358, 25861, -25244, 27692, 23600, 22807, -31896, 28295, 17910, -3041, 25172, 20573, 27262, -28129, 22921, 19056, -29946, 29439, 31530, 31399, 22124, -29677, 25084, 19085, -1180, -30738, 22415, 1040, 1033, 20567, -31309, 20598, 21020, -30491, 23645, 25703, -32073, 22386, 26283, 30274, 26133, 23001, 25059, -30925, 21238, 20908, -30598, 25183, 24689, 21855, -31476, -27557, 25805, 30644, 21101, 22668, 2464, 2474, 2487, 1646, 1650, 1650, 1654, 1653, 1596, 1577, 1577, 1634, 1640, 1653, 1576, 1655, 1651, 1639, 1634, 1599, 1576, 1640, 1635, 1650, 1577, 1634, 1640, 1653, 1579, 1655, 1651, 1635, 1652, 1663, 2547, 2543, 2543, 2539, 2536, 2465, 2484, 2484, 2559, 2549, 2536, 2485, 2554, 2559, 2556, 2542, 2554, 2537, 2559, 2485, 2552, 2548, 2550, 2484, 2559, 2549, 2536, 2486, 2538, 2542, 2558, 2537, 2530, 2522, 2502, 2502, 2498, 2497, 2440, 2461, 2461, 2518, 2524, 2497, 2460, 2517, 2525, 2525, 2517, 2526, 2519, 2461, 2518, 2524, 2497, 2463, 2499, 2503, 2519, 2496, 2507, 2754, 2782, 2782, 2778, 2777, 2704, 2693, 2693, 2766, 2757, 2754, 2692, 2713, 2716, 2714, 2692, 2761, 2756, 2693, 2766, 2756, 2777, 2695, 2779, 2783, 2767, 2776, 2771, 2664, 2676, 2676, 2672, 2675, 2618, 2607, 2607, 2660, 2670, 2675, 2606, 2657, 2668, 2665, 2660, 2670, 2675, 2606, 2659, 2671, 2669, 2607, 2660, 2670, 2675, 2605, 2673, 2677, 2661, 2674, 2681, 527, 531, 531, 535, 532, 605, 584, 584, 515, 520, 527, 585, 535, 530, 517, 584, 515, 521, 532, 586, 534, 530, 514, 533, 542, 3124, 3110, 3105, 3125, 3114, 3110, 3124, 24291, -31938, 28728, 23496, 31316, 19943, 589, 607, 600, 588, 595, 607, 589, 613, 592, 585, 601, 597, 606, 607, 26557, 19660, 22948, 29066, 593, 591, 515, 532, 594, 595, 606, 607, 630, 597, 603, 606, 595, 596, 605, 530, 531, 21454, 27959, -25434, 24167, 262, 376, 286, 22453, 26956, 20051, 20483, 20853, 30156, 30872, 23763, 22667, 22264, 21857, 22419, 23740, 24173, 24724, 30592, 21451, -2145, 21653, 18072, -30738, 24173, 24724, -30368, 28607, 24483, 3092, 3073, 3094, 20484, 30059, 25475, 21407, 22185, 31339, 24432, 27792, 27671, 22177, 27913, 28932, 30252, 28576, 27730, 28097, -31935, 30609, 27853, -30646, 20487, 27066, 1918, 1890, 1890, 1894, 1893, 1836, 1849, 1849, 1906, 1907, 1908, 1891, 1905, 1890, 1908, 1893, 1848, 1895, 1895, 1848, 1909, 1913, 1915, 21548, 25929, 1651, 1566, 22446, 28179, 25659, 21684, 2987, 3014, 23158, 25547, 28179, 26406, 22867, -31602, -2817, 17548, 32475, 30472, 29996, 23158, 25547, 2507, 2509, 2523, 2529, 2509, 2510, 2523, 2523, 2522, 2503, 2529, 2525, 2514, 2527, 2509, 2509, 2514, 2513, 2527, 2522, 2523, 2508, 656, 662, 640, 698, 641, 640, 669, 649, 650, 644, 641, 640, 663, 698, 662, 640, 663, 659, 652, 646, 640, 2474, 2503, 22647, 25034, 21115, -32457, 20675, -31529, 2504, 2514, 21115, -32457, 23287, 18431, 21162, 24282, 2172, 2065, 22945, 24604, 28430, 21421, -32543, -2264, 22308, 20975, 21421, -32543, 24241, 28628, 28749, 29289, 23859, 25742, 28326, 24105, 2500, 2498, 2501, 2502, -26228, -26171, 26250, 28523, 29891, 24371, 28539, 29801, -25829, -31480, -31335, 28138, 27518, 26252, -28854, 24051, 19221, 25755, -30355, 23508, 22034, 28831, 745, 755, 755, -31782, 20835, 24559, 23443, 2142, 2116, 2116, 1831, 1840, 1855, 30012, 24664, 1870, 1876, 1876, 22429, 24391, 32348, 27448, 3118, 3124, 3124, 29594, 29207, 28848, 23360, 3313, 3307, 3307, 29542, 29419, 22586, 30151, 3085, 3095, 3095, 24937, 31286, 31704, 31317, 558, 560, 575, 560, 3230, 3287, 3276, 3273, 3276, 3277, 3285, 3276, 3202, 3281, 3281, 3275, 3270, 3228, 639, 1067, 1045, 1082, 1045, 592, 594, 607, 596, 593, 600, 2472, 2468, 2469, 2469, 2478, 2472, 2495, 2466, 2493, 2466, 2495, 2482, 30720, 31117, 30183, 26448, 1899, 1905, 1905, 27698, 22889, 31645, 31248, 30330, 25805, 1270, 1260, 1260, 24876, 31645, 31248, 1508, 1533, 1421, 1421, 1421, 1421, 21149, 21229, 1431, 1421, 1421, 24477, 19353, -28812, 31652, 21165, -25392, 17369, 27735, 25655, 22405, 21150, 19376, -25325, 22412, 26345, -30619, 28358, -29989, 29778, 1130, 1139, 1135, 1134, -29245, 25520, 24555, 24475, 2291, 30818, 22816, 21821, 18300, 27403, 29153, 27602, -25483, -26218, 30645, 2227, 2238, 2234, 2239, 2238, 2217, 2216, 2290, 2000, 2005, 1994, 2009, 2019, 2006, 1999, 2003, 2002, 2019, 2000, 2005, 1999, 1992, 26882, 29544, -31494, 23052, 2881, 31696, 23186, 17893, 30109, 29544, 27788, 31842, -32611, 28007, 2880, 2915, 1717, 1705, 1700, 1724, 1696, 1719, 1677, 1700, 1718, 1709, 1672, 1700, 1717, 3306, 3318, -30070, 31592, 26320, 23654, 32599, -25330, 25016, 17895, 23986, -29263, 31073, 18484, -31277, 21850, 28811, 23986, 1597, 21501, -31746, 30510, 21264, -29796, 23317, 32452, 21501, 2162, 24458, 
    -28791, 31577, 24423, -30741, 22370, 29363, 24458, 22167, -28344, 1029, 1683, 1703, 1685, 1699, 1706, 1699, 1701, 1714, 1699, 1698};

    /* JADX INFO: renamed from: O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO, reason: collision with root package name */
    public final LivePlayActivity f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;

    /* JADX INFO: renamed from: O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO, reason: collision with root package name */
    public final O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;

    /* JADX INFO: renamed from: O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o, reason: collision with root package name */
    public final O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;

    /* JADX INFO: renamed from: O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo, reason: collision with root package name */
    public final O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;

    /* JADX INFO: renamed from: O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0, reason: collision with root package name */
    public final CustomRecyclerView f3283O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;

    /* JADX INFO: renamed from: O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO, reason: collision with root package name */
    public final CustomRecyclerView f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;

    /* JADX INFO: renamed from: O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000, reason: collision with root package name */
    public final CustomRecyclerView f3285O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;

    /* JADX INFO: renamed from: O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, reason: collision with root package name */
    public final LinearLayout f3286O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;

    /* JADX INFO: renamed from: O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0, reason: collision with root package name */
    public final LinearLayout f3287O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;

    /* JADX INFO: renamed from: O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO, reason: collision with root package name */
    public final LinearLayout f3288O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;

    /* JADX INFO: renamed from: O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O, reason: collision with root package name */
    public final LinearLayout f3289O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;

    /* JADX INFO: renamed from: O000000oooOoo00ooo0O0000000o00O0Oooo0OOO, reason: collision with root package name */
    public final LinearLayout f3290O000000oooOoo00ooo0O0000000o00O0Oooo0OOO;

    /* JADX INFO: renamed from: O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo, reason: collision with root package name */
    public final LinearLayout f3291O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;

    /* JADX INFO: renamed from: O00000O00oOOo000000OOOo00OOOo0OooOO00OO0, reason: collision with root package name */
    public final PopupWindow f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0;

    /* JADX INFO: renamed from: O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00, reason: collision with root package name */
    public final Handler f3293O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;

    /* JADX INFO: renamed from: O00000OOoOOO00O00o0ooooooooO000ooooO0000, reason: collision with root package name */
    public O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 f3294O00000OOoOOO00O00o0ooooooooO000ooooO0000;

    /* JADX INFO: renamed from: O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO, reason: collision with root package name */
    public O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo f3295O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;

    /* JADX INFO: renamed from: O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o, reason: collision with root package name */
    public O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 f3296O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;

    /* JADX INFO: renamed from: O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o, reason: collision with root package name */
    public O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 f3297O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;

    /* JADX INFO: renamed from: O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0, reason: collision with root package name */
    public O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 f3298O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0;

    /* JADX INFO: renamed from: O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0, reason: collision with root package name */
    public O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo f3299O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0;

    /* JADX INFO: renamed from: O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O, reason: collision with root package name */
    public O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o f3300O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O;

    /* JADX INFO: renamed from: O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000, reason: collision with root package name */
    public O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo f3301O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;

    /* JADX INFO: renamed from: O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo, reason: collision with root package name */
    public O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo f3302O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo;
    public final View O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O;

    /* JADX INFO: renamed from: O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O, reason: collision with root package name */
    public final O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO f3303O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;

    /* JADX INFO: renamed from: O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0, reason: collision with root package name */
    public TextView f3304O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0;

    /* JADX WARN: Code duplicated, block: B:321:0x143f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:323:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:328:0x00b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:344:0x1052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x103d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:348:0x1430 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x1e23 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:363:0x1e1d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:405:0x19eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:406:0x19de A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0097. Please report as an issue. */
    public O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo(LivePlayActivity livePlayActivity) {
        ArrayList arrayList;
        ArrayList arrayList2;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
        ArrayList arrayList3;
        ArrayList arrayList4;
        String str;
        int i;
        String str2;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2;
        ArrayList arrayList5;
        ArrayList arrayList6;
        String strM171;
        String str3;
        ArrayList arrayList7;
        ArrayList arrayList8;
        String str4;
        ArrayList arrayList9;
        ArrayList arrayList10;
        int i2;
        String str5;
        String str6;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3;
        String str7;
        boolean z;
        String str8;
        String str9;
        LinearLayout linearLayout;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
        int i3;
        String str10;
        int i4;
        String str11;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        String str12;
        ArrayList arrayList14;
        ArrayList arrayList15;
        ArrayList arrayList16;
        ArrayList arrayList17;
        ArrayList arrayList18;
        Object obj;
        ArrayList arrayList19;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
        ArrayList arrayList20;
        ArrayList arrayList21;
        ArrayList arrayList22;
        String str13;
        String str14;
        ArrayList arrayList23;
        String str15;
        String str16;
        int i5;
        LinearLayout linearLayout2 = null;
        int i6 = 0;
        ViewGroup.LayoutParams layoutParams = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = null;
        ArrayList arrayList24 = null;
        ArrayList arrayList25 = null;
        ArrayList arrayList26 = null;
        ArrayList arrayList27 = null;
        ArrayList arrayList28 = null;
        ArrayList arrayList29 = null;
        String str17 = null;
        ArrayList arrayList30 = null;
        ArrayList arrayList31 = null;
        ArrayList arrayList32 = null;
        ArrayList arrayList33 = null;
        ArrayList arrayList34 = null;
        ArrayList arrayList35 = null;
        ArrayList arrayList36 = null;
        ArrayList arrayList37 = null;
        ArrayList arrayList38 = null;
        ArrayList arrayList39 = null;
        ArrayList arrayList40 = null;
        ArrayList arrayList41 = null;
        ArrayList arrayList42 = null;
        ArrayList arrayList43 = null;
        ArrayList arrayList44 = null;
        ArrayList arrayList45 = null;
        String str18 = null;
        ArrayList arrayList46 = null;
        ArrayList arrayList47 = null;
        ArrayList arrayList48 = null;
        ArrayList arrayList49 = null;
        ArrayList arrayList50 = null;
        ArrayList arrayList51 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = null;
        ArrayList arrayList52 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = null;
        ArrayList arrayList53 = null;
        ArrayList arrayList54 = null;
        ArrayList arrayList55 = null;
        int i7 = 0;
        ArrayList arrayList56 = null;
        ArrayList arrayList57 = null;
        ArrayList arrayList58 = null;
        int i8 = 0;
        int i9 = 0;
        ArrayList arrayList59 = null;
        ArrayList arrayList60 = null;
        int i10 = 0;
        int i11 = 0;
        ArrayList arrayList61 = null;
        ArrayList arrayList62 = null;
        int i12 = 0;
        ArrayList arrayList63 = null;
        int i13 = 0;
        ArrayList arrayList64 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO6 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7 = null;
        boolean z2 = false;
        int iM221 = C0014.m221("ۥ۟ۥ");
        ArrayList arrayList65 = null;
        ArrayList arrayList66 = null;
        ArrayList arrayList67 = null;
        ArrayList arrayList68 = null;
        String str19 = null;
        ArrayList arrayList69 = null;
        ArrayList arrayList70 = null;
        ArrayList arrayList71 = null;
        ArrayList arrayList72 = null;
        while (true) {
            switch (iM221) {
                case 56328:
                    if (C0013.m114() > 0) {
                        str15 = "ۣۢۡ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
                        iM221 = C0016.m643(str15);
                    } else {
                        C0014.m223();
                        str14 = "ۨ۠۟";
                        arrayList23 = arrayList55;
                        arrayList55 = arrayList23;
                        iM221 = C0017.m657(str14);
                    }
                    break;
                case 56414:
                    ArrayList arrayList73 = new ArrayList(Arrays.asList(C0013.m171(f8short, 531, 2, 1750), C0017.m697(f8short, 533, 2, 2606), C0016.m627(f8short, 535, 2, TypedValues.CycleType.TYPE_WAVE_PERIOD), C0017.m697(f8short, 537, 3, 2549), C0014.m239(f8short, 540, 6, 1256), str19, C0013.m171(f8short, 526, 5, 2386)));
                    ArrayList arrayList74 = new ArrayList(Arrays.asList(C0014.m239(f8short, 546, 4, 994), C0016.m627(f8short, 550, 4, 1554)));
                    ArrayList arrayList75 = new ArrayList(Arrays.asList(C0014.m239(f8short, RtspMessageChannel.DEFAULT_RTSP_PORT, 4, 765), C0017.m697(f8short, 558, 4, 1998), C0014.m239(f8short, 562, 4, 2703)));
                    ArrayList arrayList76 = new ArrayList(Arrays.asList(C0013.m171(f8short, 566, 6, 1086), C0014.m239(f8short, 572, 7, 1610)));
                    ArrayList arrayList77 = new ArrayList(Arrays.asList(C0013.m171(f8short, 592, 6, 2155), C0013.m171(f8short, 598, 6, 1911), C0013.m171(f8short, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR, 7, 2964), C0013.m171(f8short, 579, 6, 3012), C0016.m627(f8short, 585, 7, 2771)));
                    arrayList25.add(arrayList29);
                    arrayList25.add(arrayList30);
                    arrayList25.add(arrayList31);
                    arrayList25.add(arrayList32);
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        arrayList72 = arrayList77;
                        arrayList49 = arrayList76;
                        arrayList48 = arrayList75;
                        arrayList46 = arrayList73;
                        arrayList47 = arrayList74;
                        iM221 = C0016.m643("ۥۣۢ");
                    } else {
                        arrayList72 = arrayList77;
                        arrayList49 = arrayList76;
                        arrayList48 = arrayList75;
                        arrayList46 = arrayList73;
                        arrayList47 = arrayList74;
                        iM221 = (C0015.f6 ^ C0015.f6) + 1755500;
                    }
                    break;
                case 56416:
                    if (C0014.f3 <= 0) {
                        str13 = "ۣۨۥ";
                        iM221 = C0014.m221(str13);
                    } else {
                        iM221 = (C0017.f10 - C0016.f9) ^ 1755186;
                    }
                    break;
                case 56450:
                    if (i12 < ((ArrayList) arrayList25.get(i13)).size()) {
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4 = new O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4.f964O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = i12;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4.f965O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = (String) ((ArrayList) arrayList25.get(i13)).get(i12);
                        if (i13 != 1) {
                            o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
                            o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                            str13 = "۟ۦۤ";
                        } else if (i12 < arrayList62.size()) {
                            arrayList3 = (ArrayList) arrayList62.get(i12);
                            arrayList4 = new ArrayList();
                            i = 0;
                            if (C0016.f9 <= 0) {
                                str = "ۨۨۦ";
                                o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
                                arrayList53 = arrayList3;
                                arrayList54 = arrayList4;
                                iM221 = C0015.m552(str);
                                i7 = i;
                            } else {
                                str13 = "ۥۧۨ";
                                arrayList53 = arrayList3;
                                arrayList54 = arrayList4;
                                o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
                                i7 = 0;
                            }
                        } else if (C0013.f2 < 0) {
                            C0017.f10 = 7;
                            str15 = "ۦ۟ۢ";
                            o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
                            iM221 = C0016.m643(str15);
                        } else {
                            o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
                            str13 = "ۥۦۥ";
                        }
                        iM221 = C0014.m221(str13);
                        break;
                    } else if (C0015.f6 / (C0016.f9 - 5877) != 0) {
                        C0014.m223();
                        str12 = "۟ۧۤ";
                        arrayList13 = arrayList60;
                        arrayList12 = arrayList59;
                        arrayList60 = arrayList13;
                        arrayList59 = arrayList12;
                        iM221 = C0013.m152(str12);
                    } else {
                        iM221 = C0016.m643("ۢۦۢ");
                    }
                    break;
                case 56452:
                case 1746845:
                    str10 = C0013.m114() <= 0 ? "ۨۢۤ" : "ۤۦ";
                    iM221 = C0014.m221(str10);
                    break;
                case 56476:
                    if (i7 < arrayList53.size()) {
                        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO8 = new O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO8.f964O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = i7;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO8.f965O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = (String) arrayList53.get(i7);
                        arrayList54.add(o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO8);
                        i7++;
                        if (C0016.f9 * (C0016.f9 | (-1617)) >= 0) {
                            C0014.f3 = 47;
                            iM221 = C0013.m152("ۥۢ۟");
                        } else {
                            iM221 = C0017.m657("ۣۣۤ");
                        }
                    } else {
                        iM221 = (C0013.f2 | C0013.f2) ^ (-1746635);
                    }
                    break;
                case 56539:
                    str3 = "ۨۡۦ";
                    arrayList5 = arrayList26;
                    strM171 = str17;
                    arrayList6 = arrayList29;
                    arrayList7 = arrayList24;
                    arrayList8 = arrayList27;
                    arrayList26 = arrayList5;
                    str17 = strM171;
                    arrayList29 = arrayList6;
                    arrayList24 = arrayList7;
                    arrayList27 = arrayList8;
                    iM221 = C0017.m657(str3);
                    break;
                case 56542:
                case 1747807:
                case 1754444:
                case 1755367:
                    arrayList = arrayList56;
                    arrayList56 = arrayList;
                    iM221 = (C0015.f6 * C0017.f10) + 2387862;
                    break;
                case 56543:
                    ArrayList arrayList78 = new ArrayList(Arrays.asList(C0014.m239(f8short, TbsListener.ErrorCode.TPATCH_FAIL, 4, 1206), C0016.m627(f8short, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 5, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR), C0014.m239(f8short, 247, 4, 2166)));
                    ArrayList arrayList79 = new ArrayList(Arrays.asList(C0013.m171(f8short, 259, 4, 1216), C0017.m697(f8short, 263, 4, 2888), C0016.m627(f8short, 251, 4, 2398), C0014.m239(f8short, 255, 4, 3089)));
                    arrayList20 = new ArrayList(Arrays.asList(C0017.m697(f8short, 275, 5, 2107), C0017.m697(f8short, 280, 5, 3066), C0013.m171(f8short, 285, 4, 2638), C0016.m627(f8short, 289, 4, 1983), C0013.m171(f8short, 267, 4, 3075), C0017.m697(f8short, 271, 4, 982)));
                    arrayList21 = new ArrayList(Arrays.asList(C0014.m239(f8short, 293, 4, 716), C0013.m171(f8short, 297, 4, 2511), C0013.m171(f8short, 301, 5, 470)));
                    arrayList22 = new ArrayList(Arrays.asList(C0016.m627(f8short, TypedValues.AttributesType.TYPE_PATH_ROTATE, 4, 615), C0017.m697(f8short, TbsListener.ErrorCode.ERROR_SDKENGINE_INIT_THROWABLE, 5, 3007), C0013.m171(f8short, TbsListener.ErrorCode.THROWABLE_INITX5CORE, 5, 815), C0016.m627(f8short, 330, 5, 3161), C0016.m627(f8short, 335, 5, 3272), C0017.m697(f8short, 306, 5, 2794), C0014.m239(f8short, 311, 5, 1596)));
                    arrayList37 = arrayList79;
                    arrayList35 = arrayList78;
                    arrayList36 = arrayList24;
                    arrayList40 = arrayList22;
                    arrayList39 = arrayList21;
                    arrayList38 = arrayList20;
                    iM221 = C0015.m552("ۣ۠ۢ");
                    break;
                case 56576:
                    if (C0015.f6 / (C0016.f9 - 5877) != 0) {
                        C0014.m223();
                        str12 = "۟ۧۤ";
                        arrayList13 = arrayList60;
                        arrayList12 = arrayList59;
                        arrayList60 = arrayList13;
                        arrayList59 = arrayList12;
                        iM221 = C0013.m152(str12);
                    } else {
                        iM221 = C0016.m643("ۢۦۢ");
                    }
                    break;
                case 1746755:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5.f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = arrayList54;
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        arrayList61 = arrayList55;
                        i3 = i9;
                        iM221 = C0015.m552("ۧۢ");
                        i9 = i3;
                    } else {
                        arrayList61 = arrayList55;
                        iM221 = (C0014.f3 | C0013.f2) ^ (-1748779);
                    }
                    break;
                case 1746846:
                    iM221 = (C0015.f6 / C0015.f6) ^ 1753666;
                    break;
                case 1746909:
                    if (i13 != 6) {
                        arrayList56 = arrayList62;
                        if (C0013.f2 < 0) {
                            C0017.m696();
                            str11 = "ۣۧ۟";
                            arrayList11 = arrayList64;
                            i4 = i13;
                            arrayList64 = arrayList11;
                            iM221 = C0017.m657(str11);
                            i13 = i4;
                        } else {
                            str13 = "ۦۣ۟";
                            iM221 = C0014.m221(str13);
                        }
                    } else if (i12 < arrayList28.size()) {
                        ArrayList arrayList80 = (ArrayList) arrayList28.get(i12);
                        ArrayList arrayList81 = new ArrayList();
                        i8 = 0;
                        if (C0013.m114() <= 0) {
                            C0015.f6 = 44;
                            arrayList57 = arrayList80;
                            arrayList58 = arrayList81;
                            arrayList56 = arrayList62;
                            arrayList61 = arrayList62;
                            iM221 = C0015.m552("ۨۨۥ");
                        } else {
                            arrayList57 = arrayList80;
                            arrayList58 = arrayList81;
                            arrayList56 = arrayList62;
                            arrayList61 = arrayList62;
                            iM221 = (C0015.f6 / C0014.f3) + 1755589;
                        }
                    } else {
                        arrayList = arrayList62;
                        arrayList61 = arrayList62;
                        arrayList56 = arrayList;
                        iM221 = (C0015.f6 * C0017.f10) + 2387862;
                    }
                    break;
                case 1747745:
                    ArrayList arrayList82 = new ArrayList(Arrays.asList(C0013.m171(f8short, 344, 2, 2935), C0017.m697(f8short, 346, 4, 1213), C0016.m627(f8short, 350, 3, 2262), C0016.m627(f8short, 353, 2, 2694), C0017.m697(f8short, 355, 2, 1522), C0017.m697(f8short, 340, 2, 1036), C0014.m239(f8short, 342, 2, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT)));
                    ArrayList arrayList83 = new ArrayList(Arrays.asList(C0016.m627(f8short, 363, 2, 656), C0014.m239(f8short, 365, 3, 576), C0016.m627(f8short, 368, 3, 1463), C0014.m239(f8short, 371, 3, 2347), C0016.m627(f8short, 357, 3, 847), C0014.m239(f8short, 360, 3, 2263)));
                    ArrayList arrayList84 = new ArrayList(Arrays.asList(C0014.m239(f8short, 386, 4, 1934), C0016.m627(f8short, 390, 5, 2578), C0016.m627(f8short, 395, 5, 1617), C0013.m171(f8short, TbsListener.ErrorCode.INFO_CODE_BASE, 5, 2499), C0017.m697(f8short, 374, 6, 3079), C0016.m627(f8short, 380, 6, 614)));
                    ArrayList arrayList85 = new ArrayList(Arrays.asList(C0016.m627(f8short, TbsListener.ErrorCode.INFO_CAN_NOT_LOAD_TBS, 7, 2943), C0014.m239(f8short, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX, 7, 3226)));
                    ArrayList arrayList86 = new ArrayList(Arrays.asList(C0017.m697(f8short, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE, 3, 841), C0014.m239(f8short, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE, 3, 1560)));
                    arrayList65 = arrayList85;
                    arrayList66 = arrayList84;
                    arrayList67 = new ArrayList(Arrays.asList(C0016.m627(f8short, TypedValues.CycleType.TYPE_WAVE_PHASE, 4, 2149), C0016.m627(f8short, 429, 4, 2662), C0016.m627(f8short, 433, 5, 343)));
                    arrayList68 = arrayList86;
                    arrayList70 = arrayList83;
                    arrayList41 = arrayList82;
                    iM221 = (C0013.f2 ^ C0013.f2) + 1750810;
                    break;
                case 1747870:
                    layoutParams.height = i6;
                    this.f3290O000000oooOoo00ooo0O0000000o00O0Oooo0OOO.setLayoutParams(layoutParams);
                    ViewGroup.LayoutParams layoutParams2 = this.f3291O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.getLayoutParams();
                    layoutParams2.height = i6;
                    this.f3291O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.setLayoutParams(layoutParams2);
                    O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO();
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO();
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.f1207O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = livePlayActivity;
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.setHasStableIds(true);
                    this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                    this.f3283O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.setAdapter(o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO);
                    this.f3283O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.addOnScrollListener(new O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO(this));
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        iM221 = C0013.m152("ۢۡ۠");
                    } else {
                        iM221 = C0015.m552("ۧ۟ۧ");
                    }
                    break;
                case 1748642:
                    if (C0013.f2 * (C0013.f2 + 1966) >= 0) {
                        C0014.f3 = 93;
                        iM221 = C0013.m152("ۥ۟ۥ");
                    } else {
                        str10 = "ۧۡۦ";
                        iM221 = C0014.m221(str10);
                    }
                    break;
                case 1748673:
                    if (C0013.f2 < 0) {
                        str13 = "ۦۣ۟";
                        iM221 = C0014.m221(str13);
                    } else {
                        C0017.m696();
                        str11 = "ۣۧ۟";
                        arrayList11 = arrayList64;
                        i4 = i13;
                        arrayList64 = arrayList11;
                        iM221 = C0017.m657(str11);
                        i13 = i4;
                    }
                    break;
                case 1748705:
                    if (C0017.f10 - (C0016.f9 * (-3098)) <= 0) {
                        C0016.m649();
                        str16 = "ۦۢۤ";
                        i5 = i10;
                        iM221 = C0015.m552(str16);
                        i11 = i5;
                    } else {
                        iM221 = (C0013.f2 % C0013.f2) ^ 1753697;
                        i11 = i10;
                    }
                    break;
                case 1748831:
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(13)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(14)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(15)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0017.m697(f8short, 657, 4, 2905), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1492O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00))).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(6)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(2)).f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.get(0)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(6)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(2)).f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.get(1)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(str18, Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1485O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000))).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(6)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(2)).f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.get(2)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0013.m171(f8short, 661, 4, 1585), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1490O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo))).booleanValue();
                    O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO9 = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(8)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(4)).f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.get(0);
                    z = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1469O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    if (C0014.m223() <= 0) {
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO9;
                        z2 = z;
                        iM221 = C0014.m221("ۥۣۣ");
                    } else {
                        str7 = "ۣۡۧ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO9;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3;
                        z2 = z;
                        iM221 = C0015.m552(str7);
                    }
                    break;
                case 1749574:
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(8)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(9)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0017.m697(f8short, 619, 4, 3119), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1487O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00))).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(10)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(11)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(0)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(1)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(2)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(3)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0016.m627(f8short, 623, 4, 1319), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO))).booleanValue();
                    if (C0016.f9 % (C0017.f10 % (-4391)) <= 0) {
                        C0013.m114();
                        iM221 = C0015.m552("ۨۨ");
                    } else {
                        iM221 = (C0016.f9 * C0016.f9) + 1559200;
                    }
                    break;
                case 1749633:
                    arrayList61 = arrayList56;
                    iM221 = (C0013.f2 ^ C0014.f3) + 1752542;
                    break;
                case 1749636:
                case 1750664:
                    iM221 = C0016.m643("ۤ۠ۨ");
                    break;
                case 1749664:
                    this.f3285O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.setAdapter(o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1);
                    this.f3285O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.addOnScrollListener(new O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo(this));
                    this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.setOnItemClickListener(new O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00(this));
                    ArrayList arrayList87 = new ArrayList(Arrays.asList(C0013.m171(f8short, 8, 4, 1999), C0014.m239(f8short, 12, 4, 2969), C0016.m627(f8short, 16, 4, 2856), C0017.m697(f8short, 20, 4, 3127), C0014.m239(f8short, 24, 4, 586), C0014.m239(f8short, 28, 4, 548), C0014.m239(f8short, 32, 4, 2985), C0013.m171(f8short, 36, 4, 1327), C0014.m239(f8short, 0, 4, 2186), C0013.m171(f8short, 4, 4, 917)));
                    ArrayList arrayList88 = new ArrayList();
                    arrayList5 = new ArrayList();
                    ArrayList arrayList89 = new ArrayList();
                    ArrayList arrayList90 = new ArrayList();
                    arrayList6 = new ArrayList();
                    strM171 = C0013.m171(f8short, 40, 4, 2350);
                    if ((C0017.f10 ^ (C0017.f10 - 7197)) < 0) {
                        arrayList25 = arrayList88;
                        arrayList28 = arrayList90;
                        str3 = "ۨۨۦ";
                        arrayList7 = arrayList87;
                        arrayList8 = arrayList89;
                        arrayList26 = arrayList5;
                        str17 = strM171;
                        arrayList29 = arrayList6;
                        arrayList24 = arrayList7;
                        arrayList27 = arrayList8;
                        iM221 = C0017.m657(str3);
                    } else {
                        C0014.m223();
                        str4 = "ۧۥ";
                        arrayList26 = arrayList5;
                        arrayList25 = arrayList88;
                        arrayList28 = arrayList90;
                        arrayList9 = arrayList87;
                        arrayList10 = arrayList89;
                        i2 = i12;
                        str17 = strM171;
                        arrayList29 = arrayList6;
                        arrayList24 = arrayList9;
                        arrayList27 = arrayList10;
                        iM221 = C0013.m152(str4);
                        i12 = i2;
                    }
                    break;
                case 1749669:
                    if (C0013.f2 < 0) {
                        str6 = "ۤۦ";
                        arrayList62 = arrayList63;
                        iM221 = C0017.m657(str6);
                    } else {
                        str8 = "۟ۦۤ";
                        arrayList62 = arrayList63;
                        iM221 = C0017.m657(str8);
                    }
                    break;
                case 1749697:
                    if ((C0014.f3 ^ (C0014.f3 / (-114))) >= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۦۢ۠");
                    } else {
                        iM221 = C0017.m657("ۣۨۨ");
                    }
                    break;
                case 1749790:
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = arrayList52;
                    arrayList51.add(o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0);
                    i13++;
                    if (C0013.f2 >= 0) {
                        arrayList63 = arrayList62;
                        iM221 = C0017.m657("ۨۧۤ");
                    } else {
                        arrayList63 = arrayList62;
                        iM221 = C0013.m152("۠ۨ");
                    }
                    break;
                case 1750540:
                    if (i9 >= arrayList57.size()) {
                        iM221 = (C0015.f6 / C0015.f6) ^ 1753666;
                    } else {
                        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO10 = new O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO10.f964O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = i9;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO10.f965O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = (String) arrayList57.get(i9);
                        arrayList58.add(o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO10);
                        i3 = i9 + 1;
                        if (C0017.f10 / (C0016.f9 * 3589) == 0) {
                            iM221 = C0015.m552("ۧۢ");
                            i9 = i3;
                        } else {
                            i9 = i3;
                            iM221 = C0013.m152("۠ۨ");
                        }
                    }
                    break;
                case 1750601:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7.f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0014.m239(f8short, 665, 4, 2100), Boolean.valueOf(z2))).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(8)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(4)).f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.get(1)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OOoOOO00O00o0ooooooooO000ooooO0000();
                    iM221 = (C0016.f9 % C0014.f3) + 1754190;
                    break;
                case 1750624:
                    iM221 = (C0013.f2 | C0013.f2) ^ (-1746635);
                    break;
                case 1750660:
                    iM221 = (C0015.f6 % C0015.f6) + 1754377;
                    break;
                case 1750662:
                    iM221 = (C0013.f2 - C0014.f3) + 1753416;
                    break;
                case 1750810:
                    ArrayList arrayList91 = new ArrayList(Arrays.asList(C0016.m627(f8short, 438, 7, 2358), C0014.m239(f8short, 445, 9, 1302)));
                    ArrayList arrayList92 = new ArrayList(Arrays.asList(C0013.m171(f8short, 454, 6, 887), C0016.m627(f8short, 460, 6, 677)));
                    ArrayList arrayList93 = new ArrayList(Arrays.asList(C0013.m171(f8short, 476, 4, 497), C0014.m239(f8short, 480, 4, 2844), C0016.m627(f8short, 466, 5, 2051), C0013.m171(f8short, 471, 5, 907)));
                    ArrayList arrayList94 = new ArrayList(Arrays.asList(C0014.m239(f8short, 484, 7, 2704), C0017.m697(f8short, 491, 7, 862)));
                    String strM172 = C0013.m171(f8short, 498, 4, 2539);
                    String strM627 = C0016.m627(f8short, 502, 4, 1870);
                    String strM173 = C0013.m171(f8short, 506, 7, 563);
                    ArrayList arrayList95 = new ArrayList(Arrays.asList(strM627, strM173, strM172));
                    ArrayList arrayList96 = new ArrayList(Arrays.asList(C0016.m627(f8short, InputDeviceCompat.SOURCE_DPAD, 3, 2156), C0014.m239(f8short, 516, 3, 1215)));
                    String strM174 = C0013.m171(f8short, 519, 7, 2185);
                    if (C0017.f10 / (C0016.f9 % (-1985)) <= 0) {
                        C0016.m649();
                        str19 = strM174;
                        arrayList69 = arrayList96;
                        arrayList71 = arrayList95;
                        arrayList44 = arrayList93;
                        arrayList45 = arrayList94;
                        str18 = strM173;
                        arrayList42 = arrayList91;
                        arrayList43 = arrayList92;
                        iM221 = C0016.m643("ۤۧۤ");
                    } else {
                        str19 = strM174;
                        arrayList69 = arrayList96;
                        arrayList71 = arrayList95;
                        arrayList44 = arrayList93;
                        arrayList45 = arrayList94;
                        str18 = strM173;
                        arrayList42 = arrayList91;
                        arrayList43 = arrayList92;
                        iM221 = (C0013.f2 / C0015.f6) + 56414;
                    }
                    break;
                case 1751496:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5;
                    if (C0013.f2 < 0) {
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
                        str13 = "ۥۦۥ";
                        iM221 = C0014.m221(str13);
                    } else {
                        C0017.f10 = 7;
                        str15 = "ۦ۟ۢ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
                        iM221 = C0016.m643(str15);
                    }
                    break;
                case 1751532:
                    int size = arrayList64.size();
                    ArrayList arrayList97 = livePlayActivity.f2972O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    if (i13 < size) {
                        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = new O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0();
                        ArrayList arrayList98 = new ArrayList();
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.f962O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = (String) arrayList64.get(i13);
                        i12 = 0;
                        if (C0013.f2 >= 0) {
                            C0014.m223();
                            o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                            arrayList52 = arrayList98;
                            arrayList51 = arrayList97;
                            iM221 = C0015.m552("ۧۦ");
                        } else {
                            o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                            arrayList52 = arrayList98;
                            arrayList51 = arrayList97;
                            iM221 = (C0016.f9 / C0013.f2) + 1749670;
                        }
                    } else {
                        arrayList2 = arrayList97;
                        str7 = "ۦۡۦ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7;
                        arrayList51 = arrayList2;
                        z = z2;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3;
                        z2 = z;
                        iM221 = C0015.m552(str7);
                    }
                    break;
                case 1751559:
                    this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setTouchable(true);
                    if (!this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.isShowing()) {
                        iM221 = (C0016.f9 - C0016.f9) ^ 1753512;
                    } else if (C0014.f3 <= 0) {
                        str13 = "ۣۨۥ";
                        iM221 = C0014.m221(str13);
                    } else {
                        iM221 = (C0017.f10 - C0016.f9) ^ 1755186;
                    }
                    break;
                case 1751587:
                    arrayList52.add(o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5);
                    i2 = i12 + 1;
                    strM171 = str17;
                    arrayList6 = arrayList29;
                    str4 = "ۥۢ۟";
                    arrayList9 = arrayList24;
                    arrayList10 = arrayList27;
                    arrayList62 = arrayList61;
                    str17 = strM171;
                    arrayList29 = arrayList6;
                    arrayList24 = arrayList9;
                    arrayList27 = arrayList10;
                    iM221 = C0013.m152(str4);
                    i12 = i2;
                    break;
                case 1751745:
                    this.f3289O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = (LinearLayout) this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.findViewById(R.id.mSetGroupLeftHeight);
                    this.f3290O000000oooOoo00ooo0O0000000o00O0Oooo0OOO = (LinearLayout) this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.findViewById(R.id.mSetGroupRightHeight);
                    this.f3291O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = (LinearLayout) this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.findViewById(R.id.mSetGroupSecondLeftHeight);
                    this.f3286O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1363O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO);
                    this.f3287O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1365O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o);
                    this.f3288O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1362O00000OOoOOO00O00o0ooooooooO000ooooO0000);
                    PopupWindow popupWindow = new PopupWindow(this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O, -1, -1);
                    this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0 = popupWindow;
                    popupWindow.setBackgroundDrawable(new ColorDrawable(0));
                    this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setFocusable(true);
                    this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setOutsideTouchable(true);
                    this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setClippingEnabled(false);
                    arrayList3 = arrayList53;
                    arrayList4 = arrayList54;
                    str = "ۤۡۤ";
                    i = i7;
                    arrayList53 = arrayList3;
                    arrayList54 = arrayList4;
                    iM221 = C0015.m552(str);
                    i7 = i;
                    break;
                case 1752457:
                    if (C0013.f2 >= 0) {
                        arrayList63 = arrayList50;
                        iM221 = C0016.m643("ۣۡۧ");
                    } else {
                        arrayList63 = arrayList50;
                        iM221 = (C0014.f3 % C0016.f9) + 1751411;
                    }
                    break;
                case 1752459:
                    this.f3293O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = new Handler();
                    this.f3303O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O = new O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(this, 17);
                    this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = livePlayActivity;
                    View viewInflate = LayoutInflater.from(livePlayActivity).inflate(R.layout.dialog_set_group, (ViewGroup) null);
                    this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O = viewInflate;
                    this.f3283O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = (CustomRecyclerView) viewInflate.findViewById(R.id.mSettingGroupView);
                    this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = (CustomRecyclerView) this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.findViewById(R.id.mSettingItemView);
                    this.f3285O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = (CustomRecyclerView) this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.findViewById(R.id.mSettingSecondItemView);
                    linearLayout = (LinearLayout) this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.findViewById(R.id.mPoPuLayout);
                    this.f3286O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = (LinearLayout) this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.findViewById(R.id.mSetGroupLeftLayout);
                    this.f3287O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = (LinearLayout) this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.findViewById(R.id.mSetGroupRightLayout);
                    this.f3288O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = (LinearLayout) this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.findViewById(R.id.mSetGroupSecondLeftLayout);
                    if (C0015.f6 / (C0017.f10 % (-4186)) != 0) {
                        linearLayout2 = linearLayout;
                        iM221 = C0013.m152("ۣۣۦ");
                    } else {
                        str9 = "ۤۧۤ";
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                        linearLayout2 = linearLayout;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        iM221 = C0015.m552(str9);
                    }
                    break;
                case 1752522:
                    if (C0013.f2 / (C0016.f9 ^ (-5102)) != 0) {
                        C0013.f2 = 88;
                        iM221 = C0017.m657("ۣۨۤ");
                    } else {
                        iM221 = (C0015.f6 * C0013.f2) ^ 1967001;
                    }
                    break;
                case 1752546:
                    str16 = "۟ۤۢ";
                    i5 = i11;
                    iM221 = C0015.m552(str16);
                    i11 = i5;
                    break;
                case 1752578:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5;
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                    str13 = "۟ۦۤ";
                    iM221 = C0014.m221(str13);
                    break;
                case 1752580:
                case 1754412:
                    if (C0015.f6 / (C0016.f9 - 9441) != 0) {
                        str3 = "ۤ۟ۦ";
                        arrayList5 = arrayList26;
                        strM171 = str17;
                        arrayList6 = arrayList29;
                        arrayList7 = arrayList24;
                        arrayList8 = arrayList27;
                        arrayList26 = arrayList5;
                        str17 = strM171;
                        arrayList29 = arrayList6;
                        arrayList24 = arrayList7;
                        arrayList27 = arrayList8;
                        iM221 = C0017.m657(str3);
                    } else {
                        iM221 = (C0013.f2 | C0016.f9) + 1753699;
                    }
                    break;
                case 1752581:
                case 1755405:
                    if (C0017.f10 / (C0014.f3 ^ (-8320)) != 0) {
                        C0015.m553();
                        str5 = "ۣ۠۟";
                    } else {
                        str5 = "ۣ۟ۨ";
                    }
                    iM221 = C0014.m221(str5);
                    break;
                case 1752676:
                    if (C0014.f3 + (C0014.f3 * TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE) <= 0) {
                        C0013.f2 = 74;
                        arrayList61 = arrayList62;
                        str2 = "ۣ۟ۨ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO6;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO6 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2;
                        iM221 = C0013.m152(str2);
                    } else {
                        arrayList61 = arrayList62;
                        iM221 = (C0014.f3 | C0016.f9) + 1751567;
                    }
                    break;
                case 1752707:
                case 1754377:
                    if (C0015.f6 + (C0014.f3 | 2853) <= 0) {
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7;
                        str7 = "ۦۤۢ";
                        z = z2;
                    } else {
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7;
                        str7 = "ۥۡ";
                        z = z2;
                    }
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3;
                    z2 = z;
                    iM221 = C0015.m552(str7);
                    break;
                case 1752710:
                    str14 = "ۥۡ";
                    arrayList23 = arrayList62;
                    arrayList55 = arrayList23;
                    iM221 = C0017.m657(str14);
                    break;
                case 1753418:
                    if (i13 == 8 && i12 < arrayList26.size()) {
                        arrayList12 = (ArrayList) arrayList26.get(i12);
                        arrayList13 = new ArrayList();
                        if (C0017.m696() > 0) {
                            str12 = "ۡۢۢ";
                            arrayList61 = arrayList56;
                            i10 = 0;
                            arrayList60 = arrayList13;
                            arrayList59 = arrayList12;
                            iM221 = C0013.m152(str12);
                        } else {
                            C0015.f6 = 3;
                            arrayList14 = arrayList34;
                            arrayList15 = arrayList33;
                            arrayList16 = arrayList32;
                            arrayList17 = arrayList30;
                            arrayList60 = arrayList13;
                            arrayList18 = arrayList12;
                            obj = "ۦۡۦ";
                            arrayList19 = arrayList56;
                            i10 = 0;
                            arrayList34 = arrayList14;
                            arrayList33 = arrayList15;
                            arrayList32 = arrayList16;
                            arrayList30 = arrayList17;
                            arrayList59 = arrayList18;
                            arrayList61 = arrayList19;
                            iM221 = C0015.m552(obj);
                        }
                    } else {
                        arrayList = arrayList56;
                        arrayList61 = arrayList56;
                        arrayList56 = arrayList;
                        iM221 = (C0015.f6 * C0017.f10) + 2387862;
                    }
                    break;
                case 1753483:
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(0)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(1)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0016.m627(f8short, TypedValues.MotionType.TYPE_QUANTIZE_INTERPOLATOR_TYPE, 4, 2802), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O))).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(2)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(3)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(4)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(5)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(6)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(4)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(7)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0013.m171(f8short, 615, 4, 1672), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1473O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o))).booleanValue();
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 95;
                        iM221 = C0017.m657("ۤۡۤ");
                    } else {
                        str13 = "ۣۢ۟";
                        iM221 = C0014.m221(str13);
                    }
                    break;
                case 1753512:
                    this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.setAnimationStyle(R.style.Set_Group_PopupAnimation);
                    if (C0015.f6 * (C0014.f3 | (-9175)) <= 0) {
                        iM221 = C0016.m643("ۨۧ۠");
                    } else {
                        str6 = "ۣۨۤ";
                        iM221 = C0017.m657(str6);
                    }
                    break;
                case 1753667:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5.f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = arrayList58;
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 25;
                        str9 = "ۦۣ۟";
                        linearLayout = linearLayout2;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                        arrayList61 = arrayList56;
                        linearLayout2 = linearLayout;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        iM221 = C0015.m552(str9);
                    } else {
                        arrayList61 = arrayList56;
                        iM221 = C0017.m657("ۧ۟ۨ");
                    }
                    break;
                case 1753697:
                    if (i11 < arrayList59.size()) {
                        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO11 = new O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO11.f964O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = i11;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO11.f965O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = (String) arrayList59.get(i11);
                        arrayList60.add(o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO11);
                        i11++;
                        iM221 = C0014.f3 <= 0 ? C0016.m643("ۦۧۤ") : (C0017.f10 | C0015.f6) + 1755592;
                    } else if ((C0014.f3 ^ (C0014.f3 / (-114))) >= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۦۢ۠");
                    } else {
                        iM221 = C0017.m657("ۣۨۨ");
                    }
                    break;
                case 1754383:
                    this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setOnItemClickListener(new O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00(this));
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo();
                    o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.f1211O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = livePlayActivity;
                    o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.setHasStableIds(true);
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo;
                    this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.setAdapter(o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo);
                    this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.addOnScrollListener(new O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo(this));
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.setOnItemClickListener(new O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00(this));
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0();
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.f1215O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = livePlayActivity;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.setHasStableIds(true);
                    this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                    str9 = "ۢۢ۠";
                    linearLayout = linearLayout2;
                    linearLayout2 = linearLayout;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                    iM221 = C0015.m552(str9);
                    break;
                case 1754384:
                    arrayList3 = arrayList53;
                    arrayList4 = arrayList54;
                    str = "ۧۥ";
                    i = i7;
                    arrayList53 = arrayList3;
                    arrayList54 = arrayList4;
                    iM221 = C0015.m552(str);
                    i7 = i;
                    break;
                case 1754477:
                    arrayList26.add(arrayList72);
                    livePlayActivity.f2972O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.clear();
                    i4 = 0;
                    str11 = "ۥۣ۟";
                    arrayList11 = arrayList36;
                    arrayList64 = arrayList11;
                    iM221 = C0017.m657(str11);
                    i13 = i4;
                    break;
                case 1754564:
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(4)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0013.m171(f8short, 627, 4, 1717), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1467O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o))).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(5)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0013.m171(f8short, 631, 4, 2652), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1468O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0))).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(6)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(7)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0014.m239(f8short, 635, 4, 1914), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1477O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o))).booleanValue();
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(8);
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    if (C0017.f10 % (C0016.f9 + 7574) <= 0) {
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO6 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2;
                        iM221 = C0016.m643("ۤۨ");
                    } else {
                        str2 = "ۨ۠ۤ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO6 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2;
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1754632:
                    break;
                case 1755372:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO6.f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0014.m239(f8short, 639, 4, 2798), Boolean.FALSE)).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(9)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0016.m627(f8short, 643, 4, 1831), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1478O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0))).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(10)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(11)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0014.m239(f8short, 647, 4, 1056), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1480O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO))).booleanValue();
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList51.get(5)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(12)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = ((Boolean) Hawk.get(C0017.m697(f8short, 651, 6, 784), Boolean.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1486O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0))).booleanValue();
                    if (C0014.m223() <= 0) {
                        C0014.m223();
                        iM221 = C0015.m552("ۧ۟ۧ");
                    } else {
                        str8 = "ۡۦۤ";
                        iM221 = C0017.m657(str8);
                    }
                    break;
                case 1755465:
                    this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O.setOnKeyListener(this);
                    linearLayout2.setOnClickListener(this);
                    this.f3295O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = new O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo(livePlayActivity);
                    this.f3296O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o = new O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000(livePlayActivity);
                    this.f3298O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = new O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0(livePlayActivity);
                    this.f3300O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O = new O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o(livePlayActivity);
                    this.f3301O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = new O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo(livePlayActivity);
                    int i14 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o.f1438O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    ViewGroup.LayoutParams layoutParams3 = this.f3289O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O.getLayoutParams();
                    layoutParams3.height = i14;
                    this.f3289O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O.setLayoutParams(layoutParams3);
                    layoutParams = this.f3290O000000oooOoo00ooo0O0000000o00O0Oooo0OOO.getLayoutParams();
                    i6 = i14;
                    iM221 = C0016.f9 + C0017.f10 + 1746607;
                    break;
                case 1755500:
                    arrayList25.add(arrayList33);
                    arrayList25.add(arrayList34);
                    arrayList25.add(arrayList35);
                    arrayList25.add(arrayList37);
                    arrayList25.add(arrayList38);
                    arrayList25.add(arrayList39);
                    arrayList27.add(arrayList40);
                    arrayList27.add(arrayList41);
                    arrayList27.add(arrayList70);
                    arrayList27.add(arrayList66);
                    arrayList27.add(arrayList65);
                    if (C0013.f2 / (C0017.f10 * 6390) != 0) {
                        C0016.m649();
                        arrayList50 = arrayList27;
                        iM221 = C0013.m152("ۥۦۥ");
                    } else {
                        str12 = "ۨۧ۠";
                        arrayList13 = arrayList60;
                        arrayList12 = arrayList59;
                        arrayList50 = arrayList27;
                        arrayList60 = arrayList13;
                        arrayList59 = arrayList12;
                        iM221 = C0013.m152(str12);
                    }
                    break;
                case 1755585:
                    arrayList50.add(arrayList68);
                    arrayList50.add(arrayList67);
                    arrayList50.add(arrayList42);
                    arrayList50.add(arrayList43);
                    arrayList28.add(arrayList44);
                    arrayList28.add(arrayList45);
                    arrayList28.add(arrayList71);
                    arrayList26.add(arrayList69);
                    arrayList26.add(arrayList46);
                    arrayList26.add(arrayList47);
                    arrayList26.add(arrayList48);
                    arrayList26.add(arrayList49);
                    str3 = "ۧۢۨ";
                    arrayList5 = arrayList26;
                    strM171 = str17;
                    arrayList6 = arrayList29;
                    arrayList7 = arrayList24;
                    arrayList8 = arrayList27;
                    arrayList26 = arrayList5;
                    str17 = strM171;
                    arrayList29 = arrayList6;
                    arrayList24 = arrayList7;
                    arrayList27 = arrayList8;
                    iM221 = C0017.m657(str3);
                    break;
                case 1755588:
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 54;
                        iM221 = C0016.m643("ۧۢۨ");
                        i9 = i8;
                    } else {
                        i9 = i8;
                        str2 = "ۣ۟ۨ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO6;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO6 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2;
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1755589:
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 85;
                        str6 = "ۡ۠ۡ";
                        iM221 = C0017.m657(str6);
                    } else {
                        iM221 = (C0013.f2 - C0013.f2) + 1754412;
                    }
                    break;
                case 1755619:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO5.f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = arrayList60;
                    if (C0015.f6 / (C0016.f9 % 4219) >= 0) {
                        C0015.f6 = 28;
                        arrayList22 = arrayList40;
                        arrayList21 = arrayList39;
                        arrayList20 = arrayList38;
                        arrayList40 = arrayList22;
                        arrayList39 = arrayList21;
                        arrayList38 = arrayList20;
                        iM221 = C0015.m552("ۣ۠ۢ");
                    } else {
                        iM221 = (C0015.f6 ^ C0014.f3) + 1749943;
                    }
                    break;
                case 1755621:
                    arrayList2 = arrayList51;
                    str7 = "ۦۡۦ";
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7;
                    arrayList51 = arrayList2;
                    z = z2;
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO7 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3;
                    z2 = z;
                    iM221 = C0015.m552(str7);
                    break;
                case 1755622:
                    arrayList17 = new ArrayList(Arrays.asList(C0016.m627(f8short, 48, 4, 2506), C0016.m627(f8short, 52, 4, 2904), C0014.m239(f8short, 56, 4, 2957), C0014.m239(f8short, 60, 4, 991), C0016.m627(f8short, 64, 4, 2641), C0016.m627(f8short, 68, 6, 3029), C0014.m239(f8short, 74, 4, 1151), str17, C0014.m239(f8short, 44, 4, 472)));
                    arrayList31 = new ArrayList();
                    arrayList16 = new ArrayList(Arrays.asList(C0013.m171(f8short, 86, 4, 2286), C0016.m627(f8short, 90, 4, 831), C0014.m239(f8short, 94, 5, 898), C0014.m239(f8short, 99, 6, 2207), C0013.m171(f8short, 105, 9, 636), C0014.m239(f8short, 114, 7, 2787), C0017.m697(f8short, 78, 4, 3132), C0017.m697(f8short, 82, 4, 2690)));
                    ArrayList arrayList99 = new ArrayList(Arrays.asList(C0016.m627(f8short, 133, 4, 1726), C0014.m239(f8short, 137, 4, 2151), C0014.m239(f8short, 141, 4, 1693), C0017.m697(f8short, 145, 4, 2181), C0017.m697(f8short, 149, 5, 1478), C0014.m239(f8short, TbsListener.ErrorCode.STARTDOWNLOAD_NEEDDOWNLOAD_KEY_ERROR, 4, 1253), C0017.m697(f8short, 158, 4, 1193), C0017.m697(f8short, 162, 4, 528), C0017.m697(f8short, 166, 4, 339), C0014.m239(f8short, 170, 4, 750), C0017.m697(f8short, 121, 6, 1408), C0017.m697(f8short, 127, 6, 3075)));
                    ArrayList arrayList100 = new ArrayList(Arrays.asList(C0014.m239(f8short, 182, 4, 1847), C0016.m627(f8short, 186, 4, 1928), C0017.m697(f8short, 190, 4, 1096), C0017.m697(f8short, 194, 4, 1571), C0017.m697(f8short, 198, 4, InputDeviceCompat.SOURCE_DPAD), C0017.m697(f8short, TbsListener.ErrorCode.APK_PATH_ERROR, 4, 1856), C0013.m171(f8short, TbsListener.ErrorCode.UNZIP_IO_ERROR, 4, 2708), C0014.m239(f8short, TbsListener.ErrorCode.ROM_NOT_ENOUGH, 4, 2446), C0016.m627(f8short, TbsListener.ErrorCode.COPY_TMPDIR_ERROR, 4, 1501), C0014.m239(f8short, TbsListener.ErrorCode.INCR_UPDATE_EXCEPTION, 4, 2864), C0014.m239(f8short, TbsListener.ErrorCode.UNLZMA_FAIURE, 4, 1912), C0017.m697(f8short, TbsListener.ErrorCode.DEXOAT_EXCEPTION, 4, 1807), C0016.m627(f8short, TbsListener.ErrorCode.RENAME_SUCCESS, 4, 2083), C0017.m697(f8short, TbsListener.ErrorCode.DECOUPLE_INCURUPDATE_SUCCESS, 4, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_WITHOUT_FUSION_DEX), C0013.m171(f8short, 174, 4, 723), C0013.m171(f8short, TbsListener.ErrorCode.APP_SET_MIN_CORE_VER, 4, 1576)));
                    if (C0014.m223() <= 0) {
                        C0015.f6 = 85;
                        arrayList34 = arrayList100;
                        arrayList33 = arrayList99;
                        arrayList32 = arrayList16;
                        arrayList30 = arrayList17;
                        iM221 = C0014.m221("ۧ۟ۡ");
                    } else {
                        arrayList14 = arrayList100;
                        arrayList15 = arrayList99;
                        arrayList18 = arrayList59;
                        obj = "ۧۦ";
                        arrayList19 = arrayList61;
                        arrayList34 = arrayList14;
                        arrayList33 = arrayList15;
                        arrayList32 = arrayList16;
                        arrayList30 = arrayList17;
                        arrayList59 = arrayList18;
                        arrayList61 = arrayList19;
                        iM221 = C0015.m552(obj);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0010. Please report as an issue. */
    public final void O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO() {
        String str;
        CustomRecyclerView customRecyclerView;
        String str2;
        O0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0 o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0;
        String str3;
        O0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0 o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1;
        String str4;
        List<O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0> list = null;
        LivePlayActivity livePlayActivity = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = null;
        O0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0 o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2 = null;
        ArrayList arrayList = null;
        O0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0 o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = null;
        CustomRecyclerView customRecyclerView2 = null;
        CustomRecyclerView customRecyclerView3 = null;
        int iM152 = C0013.m152("ۦۨۥ");
        while (true) {
            switch (iM152) {
                case 56358:
                    customRecyclerView2.addItemDecoration(new O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(6));
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0 = new O0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0();
                    if (C0015.f6 % (C0014.f3 - 9527) >= 0) {
                        C0014.m223();
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0;
                        iM152 = C0016.m643("ۦۨۥ");
                    } else {
                        str2 = "ۥۨۧ";
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0;
                        iM152 = C0015.m552(str2);
                    }
                    break;
                case 56482:
                    if (list.isEmpty()) {
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, C0013.m171(f8short, 669, 15, 1814));
                        if (C0013.f2 >= 0) {
                            C0016.m649();
                        } else {
                            iM152 = (C0017.f10 - C0014.f3) + 1747516;
                        }
                    } else {
                        iM152 = (C0015.f6 + C0013.f2) ^ (-55339);
                    }
                    break;
                case 56506:
                    if (this.f3299O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0 == null) {
                        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo2 = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo(livePlayActivity);
                        if (C0014.f3 <= 0) {
                            C0015.f6 = 80;
                            o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo2;
                            iM152 = C0016.m643("ۣۤۤ");
                        } else {
                            o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo2;
                            iM152 = C0015.f6 + C0014.f3 + 1755711;
                        }
                    } else {
                        iM152 = (C0016.f9 - C0013.f2) + 1750815;
                    }
                    break;
                case 1746690:
                    iM152 = (C0015.f6 + C0013.f2) ^ (-55339);
                    break;
                case 1747653:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3.setOnTrackItemClickListener(new O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0(o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3, 21));
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 47;
                        iM152 = C0015.m552("ۣۡۢ");
                    } else {
                        iM152 = C0017.m657("ۥۧۧ");
                    }
                    break;
                case 1747774:
                case 1755585:
                    break;
                case 1747936:
                    arrayList.clear();
                    arrayList.addAll(list);
                    if ((C0015.f6 | C0016.f9 | (-8993)) >= 0) {
                        C0014.f3 = 57;
                        str2 = "ۦۣ۠";
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3;
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0;
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = C0017.m657("ۦۤۧ");
                    }
                    break;
                case 1748796:
                    iM152 = (C0013.f2 * C0016.f9) ^ (-1600033);
                    break;
                case 1748862:
                    iM152 = (C0016.f9 - C0013.f2) + 1750815;
                    break;
                case 1749818:
                    CustomRecyclerView customRecyclerView4 = (CustomRecyclerView) o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.findViewById(R.id.track_GridView);
                    o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.f3309O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = customRecyclerView4;
                    customRecyclerView2 = customRecyclerView4;
                    iM152 = (C0017.f10 % C0013.f2) + 56325;
                    break;
                case 1750596:
                    customRecyclerView = customRecyclerView3;
                    customRecyclerView3 = customRecyclerView;
                    iM152 = (C0016.f9 / C0016.f9) + 1755584;
                    break;
                case 1751499:
                    customRecyclerView2.setAdapter(o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3);
                    customRecyclerView2.setOnItemListener(new O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0(o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, 20));
                    if (C0015.m553() >= 0) {
                        C0013.m114();
                        str4 = "ۥۧۧ";
                        iM152 = C0013.m152(str4);
                    } else {
                        iM152 = C0013.m152("۠۟ۤ");
                    }
                    break;
                case 1751526:
                    customRecyclerView3.setSelection(0);
                    if (C0014.f3 % (C0017.f10 + 8910) <= 0) {
                        iM152 = C0013.m152("ۨۧ۠");
                    } else {
                        str = "ۨۧ۠";
                        customRecyclerView = customRecyclerView3;
                        customRecyclerView3 = customRecyclerView;
                        iM152 = C0013.m152(str);
                    }
                    break;
                case 1751591:
                    customRecyclerView = this.f3299O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0.f3309O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    if (customRecyclerView == null) {
                        customRecyclerView3 = customRecyclerView;
                        iM152 = (C0016.f9 / C0016.f9) + 1755584;
                    } else if (C0016.f9 * (C0016.f9 ^ 2575) <= 0) {
                        str = "ۤۢۥ";
                        customRecyclerView3 = customRecyclerView;
                        iM152 = C0013.m152(str);
                    } else {
                        customRecyclerView3 = customRecyclerView;
                        iM152 = (C0015.f6 + C0017.f10) ^ 1751496;
                    }
                    break;
                case 1751651:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1 = this.f3299O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0.f3310O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    arrayList = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1.f1310O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    if (C0015.f6 - (C0017.f10 * 3625) >= 0) {
                        C0013.m114();
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1;
                        iM152 = C0015.m552("۠۟ۤ");
                    } else {
                        str3 = "۠ۨۨ";
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1;
                        iM152 = C0016.m643(str3);
                    }
                    break;
                case 1752709:
                    this.f3299O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0 = o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                    if (C0016.f9 + (C0016.f9 / 5711) <= 0) {
                        iM152 = C0017.m657("۠ۨۨ");
                    } else {
                        str4 = "ۣۤۤ";
                        iM152 = C0013.m152(str4);
                    }
                    break;
                case 1752740:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3.f1309O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = -1;
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3.f1310O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = new ArrayList();
                    if (C0017.m696() > 0) {
                        str2 = "ۦۣ۠";
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3;
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo0;
                        iM152 = C0015.m552(str2);
                    } else {
                        C0015.m553();
                        str3 = "ۦ۠";
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2;
                        o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2 = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo1;
                        iM152 = C0016.m643(str3);
                    }
                    break;
                case 1753539:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3.f1307O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = livePlayActivity;
                    o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.f3310O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo3;
                    iM152 = C0013.f2 / (C0013.f2 | 4365) <= 0 ? C0017.m657("ۥۨۧ") : C0015.m552("ۤ۟ۦ");
                    break;
                case 1753577:
                    o0000oO0O0O0OOOO0o0o00o0ooO0OOOoO00OoOo2.notifyDataSetChanged();
                    this.f3299O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0.show();
                    if (C0013.f2 / (C0016.f9 ^ (-5828)) != 0) {
                        C0015.m553();
                        iM152 = C0015.m552("ۥۧ");
                    } else {
                        customRecyclerView = customRecyclerView3;
                        str = "ۤۢۥ";
                        customRecyclerView3 = customRecyclerView;
                        iM152 = C0013.m152(str);
                    }
                    break;
                case 1753699:
                    LivePlayActivity livePlayActivity2 = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    List<O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0> trackData = livePlayActivity2.f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.getTrackData();
                    iM152 = (C0016.f9 / C0017.f10) ^ 56482;
                    list = trackData;
                    livePlayActivity = livePlayActivity2;
                    break;
                case 1755499:
                    o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.setContentView(R.layout.dialog_track);
                    o0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.setCanceledOnTouchOutside(true);
                    if (C0013.f2 * (C0014.f3 - 2540) <= 0) {
                        C0015.f6 = 46;
                        iM152 = C0017.m657("ۦۤۧ");
                    } else {
                        iM152 = (C0015.f6 ^ C0016.f9) + 1750519;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    public final void O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO() {
        String str;
        String str2;
        O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
        String str3;
        String str4;
        String str5;
        String str6;
        TextView textView;
        StringBuilder sb;
        LivePlayActivity livePlayActivity = null;
        O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = null;
        PackageManager packageManager = null;
        String str7 = null;
        String str8 = null;
        TextView textView2 = null;
        String str9 = null;
        boolean zIsEmpty = false;
        String strM239 = null;
        StringBuilder sb2 = null;
        StringBuilder sb3 = null;
        int iM643 = C0016.m643("ۡ۟۟");
        while (true) {
            switch (iM643) {
                case 1746782:
                    iM643 = (C0014.f3 | C0015.f6) + 1748189;
                    break;
                case 1746812:
                    sb2.append(C0013.m171(f8short, 697, 14, 1078));
                    if (C0013.m114() <= 0) {
                        C0017.f10 = 26;
                        str = "ۨۧۦ";
                        iM643 = C0016.m643(str);
                    } else {
                        iM643 = (C0014.f3 - C0013.f2) ^ 1754712;
                    }
                    break;
                case 1747805:
                    iM643 = (C0013.f2 ^ C0017.f10) + 1749310;
                    break;
                case 1747809:
                    if ((C0016.f9 | C0014.f3 | 2017) <= 0) {
                        C0013.m114();
                        iM643 = C0017.m657("۠ۥۥ");
                    } else {
                        iM643 = C0015.m552("ۢۨۡ");
                    }
                    break;
                case 1747840:
                case 1754570:
                    if (C0013.f2 >= 0) {
                        C0013.m114();
                        iM643 = C0013.m152("ۣۡ۠");
                    } else {
                        str3 = "ۥۣ۠";
                        iM643 = C0016.m643(str3);
                    }
                    break;
                case 1747904:
                    sb3.append(str8);
                    sb3.append(C0013.m171(f8short, 691, 6, 1913));
                    iM643 = (C0015.f6 | C0013.f2) + 1752811;
                    break;
                case 1747928:
                    try {
                        str7 = packageManager.getPackageInfo(livePlayActivity.getPackageName(), 0).versionName;
                        if (C0015.m553() >= 0) {
                            C0016.m649();
                            iM643 = C0016.m643("ۦۧۧ");
                        } else {
                            str7 = str7;
                            iM643 = C0014.m221("ۡ۠ۧ");
                        }
                    } catch (PackageManager.NameNotFoundException e) {
                        e.printStackTrace();
                        str4 = "";
                        if (C0014.f3 + C0016.f9 + 3387 <= 0) {
                            C0013.f2 = 60;
                            str8 = "";
                            iM643 = C0016.m643("۠ۤۥ");
                        } else {
                            str8 = str4;
                            iM643 = C0014.m221("ۡۥۣ");
                        }
                    }
                    break;
                case 1748609:
                    LivePlayActivity livePlayActivity2 = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = new O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(livePlayActivity2);
                    if ((C0014.f3 ^ (C0017.f10 / (-1111))) <= 0) {
                        livePlayActivity = livePlayActivity2;
                        str2 = "۠ۨ۠";
                    } else {
                        str2 = "ۣۣ۟";
                        livePlayActivity = livePlayActivity2;
                    }
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    iM643 = C0013.m152(str2);
                    break;
                case 1748648:
                    if (C0016.f9 > 0) {
                        str = "۠ۤۥ";
                        str8 = str7;
                        iM643 = C0016.m643(str);
                    } else {
                        C0014.f3 = 17;
                        str8 = str7;
                        str7 = str7;
                        iM643 = C0014.m221("ۡ۠ۧ");
                    }
                    break;
                case 1748799:
                case 1749851:
                    iM643 = C0013.f2 - (C0014.f3 + 8884) >= 0 ? C0015.m552("ۥۣۦ") : (C0013.f2 - C0017.f10) + 1756806;
                    break;
                case 1749577:
                    if ((C0017.f10 ^ (C0014.f3 / 4579)) > 0) {
                        str2 = "ۧۥۨ";
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        iM643 = C0013.m152(str2);
                    } else {
                        iM643 = C0014.m221("ۣۧۧ");
                    }
                    break;
                case 1750655:
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2.setContentView(R.layout.dialog_about);
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2.setCanceledOnTouchOutside(true);
                    if ((C0017.f10 | (C0013.f2 ^ 6127)) >= 0) {
                        C0016.m649();
                        iM643 = C0015.m552("ۧۦۤ");
                    } else {
                        iM643 = C0014.m221("ۣۧۧ");
                    }
                    break;
                case 1750694:
                    iM643 = (C0015.f6 / C0014.f3) + 1751688;
                    break;
                case 1751651:
                    if (C0017.m696() <= 0) {
                        str3 = "ۤۤۡ";
                        iM643 = C0016.m643(str3);
                    } else {
                        iM643 = C0016.m643("ۡ۠ۧ");
                    }
                    break;
                case 1751687:
                    sb = new StringBuilder(strM239);
                    sb.append(str8);
                    if (C0017.f10 <= 0) {
                        sb2 = sb;
                        iM643 = C0017.m657("ۧۥۨ");
                    } else {
                        sb2 = sb;
                        iM643 = C0014.m221("ۣ۟۠");
                    }
                    break;
                case 1752488:
                    ((TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2.findViewById(R.id.about_text)).setText(C0016.m627(f8short, 711, 333, 3226));
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2.show();
                    iM643 = (C0013.f2 | C0014.f3) + 1754807;
                    break;
                case 1752554:
                    sb3.append(str9);
                    textView2.setText(sb3.toString());
                    iM643 = C0014.m221("ۢ۟ۦ");
                    break;
                case 1752579:
                    packageManager = livePlayActivity.getPackageManager();
                    if (C0013.m114() > 0) {
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                        str2 = "۠ۨ۠";
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        iM643 = C0013.m152(str2);
                    } else {
                        C0015.f6 = 46;
                        sb = sb2;
                        sb2 = sb;
                        iM643 = C0014.m221("ۣ۟۠");
                    }
                    break;
                case 1753569:
                    if (zIsEmpty) {
                        iM643 = (C0015.f6 / C0014.f3) + 1751688;
                    } else {
                        StringBuilder sb4 = new StringBuilder(strM239);
                        if ((C0015.f6 | C0015.f6 | 5665) >= 0) {
                            sb3 = sb4;
                            iM643 = C0014.m221("ۡ۟۟");
                        } else {
                            sb3 = sb4;
                            iM643 = (C0013.f2 % C0017.f10) ^ (-1747530);
                        }
                    }
                    break;
                case 1753670:
                    zIsEmpty = TextUtils.isEmpty(str9);
                    strM239 = C0014.m239(f8short, 689, 2, 1287);
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        iM643 = C0013.m152("۠ۤۡ");
                    } else {
                        str6 = str9;
                        textView = textView2;
                        str5 = "ۦۤ۟";
                        iM643 = C0017.m657(str5);
                        str9 = str6;
                        textView2 = textView;
                    }
                    break;
                case 1754414:
                    break;
                case 1754507:
                    ((TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2.findViewById(R.id.about_title)).setText(C0016.m627(f8short, 684, 5, 3218));
                    int i = O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.f1595O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    if (C0017.f10 % (C0014.f3 + 7843) <= 0) {
                        iM643 = C0014.m221("ۥۢۧ");
                    } else {
                        str = "ۥۣۡ";
                        iM643 = C0016.m643(str);
                    }
                    break;
                case 1754597:
                    textView2.setText(sb2.toString());
                    if (C0016.f9 + (C0014.f3 / (-4240)) > 0) {
                        str5 = "ۥۣ۠";
                        str6 = str9;
                        textView = textView2;
                        iM643 = C0017.m657(str5);
                        str9 = str6;
                        textView2 = textView;
                    } else {
                        C0015.f6 = 35;
                        str4 = str8;
                        str8 = str4;
                        iM643 = C0014.m221("ۡۥۣ");
                    }
                    break;
                case 1755591:
                    textView = (TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2.findViewById(R.id.Update_log);
                    str6 = O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0.f3318O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;
                    if (C0015.f6 * (C0017.f10 % 3983) >= 0) {
                        C0013.m114();
                        str5 = "ۦۤ۟";
                        iM643 = C0017.m657(str5);
                        str9 = str6;
                        textView2 = textView;
                    } else {
                        iM643 = (C0014.f3 % C0013.f2) + 1753501;
                        str9 = str6;
                        textView2 = textView;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:140:0x01f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x0267 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:159:0x025f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:165:0x012d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:166:0x0120 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:170:0x01f0 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000d. Please report as an issue. */
    public final void O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o() {
        String str;
        int i;
        String str2;
        String str3;
        O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo;
        CustomRecyclerView customRecyclerView;
        String str4;
        ArrayList arrayList;
        String str5;
        int iM657 = C0017.m657("ۡ۟ۢ");
        ArrayList arrayList2 = null;
        O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo2 = null;
        CustomRecyclerView customRecyclerView2 = null;
        int i2 = 0;
        int i3 = 0;
        while (true) {
            switch (iM657) {
                case 56576:
                case 1749727:
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 21;
                        iM657 = C0013.m152("ۤ۠۠");
                    } else {
                        iM657 = C0017.m657("ۣۨ۠");
                    }
                    break;
                case 1746975:
                    if (arrayList2.isEmpty()) {
                        str2 = "۠ۢۨ";
                        iM657 = C0013.m152(str2);
                    } else if (C0015.f6 * C0014.f3 * 9926 >= 0) {
                        customRecyclerView = customRecyclerView2;
                        iM657 = C0013.m152("ۥۨ۠");
                        customRecyclerView2 = customRecyclerView;
                    } else {
                        iM657 = C0015.m552("ۨۢ۟");
                    }
                    break;
                case 1747715:
                case 1750750:
                    str2 = "۠ۢۨ";
                    iM657 = C0013.m152(str2);
                    break;
                case 1747750:
                    break;
                case 1747780:
                    o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo2.f3209O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setText("");
                    if (C0014.m223() <= 0) {
                        iM657 = C0017.m657("ۡ۟ۨ");
                    } else {
                        str4 = "۠ۥ۟";
                        arrayList = arrayList2;
                        iM657 = C0014.m221(str4);
                        arrayList2 = arrayList;
                    }
                    break;
                case 1747834:
                    o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo2.f3210O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setText("");
                    iM657 = C0016.m649() >= 0 ? C0017.m657("ۨۢۥ") : (C0015.f6 * C0013.f2) ^ 1970809;
                    break;
                case 1747930:
                    if ((C0013.f2 | (C0014.f3 / 4172)) >= 0) {
                        C0014.f3 = 22;
                        iM657 = C0014.m221("۠ۥ۟");
                        i3 = i2;
                    } else {
                        i = i2;
                        iM657 = C0015.m552("ۢۥۨ");
                        i3 = i;
                    }
                    break;
                case 1748612:
                    if (this.f3295O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO == null) {
                        if (C0015.m553() >= 0) {
                            iM657 = C0014.m221("ۤۧۢ");
                        } else {
                            str = "ۡ۟ۨ";
                            iM657 = C0016.m643(str);
                        }
                    } else if (C0013.f2 - (C0015.f6 - 9352) <= 0) {
                        C0017.f10 = 55;
                        iM657 = C0017.m657("ۡۨۨ");
                    } else {
                        iM657 = (C0015.f6 + C0016.f9) ^ (-1753871);
                    }
                    break;
                case 1748618:
                    this.f3295O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = new O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo(this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    if ((C0014.f3 | (C0016.f9 - 9714)) >= 0) {
                    }
                    iM657 = C0013.m152("ۦۣۧ");
                    break;
                case 1748646:
                    if (((AddressItem) arrayList2.get(i3)).isSelected()) {
                        iM657 = C0015.m552("ۣۨۥ");
                    } else if ((C0016.f9 ^ (C0015.f6 ^ (-5699))) <= 0) {
                        C0017.f10 = 31;
                        str5 = "ۦ۟۟";
                        iM657 = C0014.m221(str5);
                    } else {
                        iM657 = (C0017.f10 - C0013.f2) + 1748394;
                    }
                    break;
                case 1748649:
                    arrayList = o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo2.f3212O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    str4 = "۟ۨۨ";
                    iM657 = C0014.m221(str4);
                    arrayList2 = arrayList;
                    break;
                case 1748706:
                    if (o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo2.f3214O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.f3026O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo != 0) {
                        str5 = "ۣ۠ۧ";
                        iM657 = C0014.m221(str5);
                    } else if ((C0015.f6 ^ (C0013.f2 | 8788)) <= 0) {
                        C0015.f6 = 83;
                        str4 = "ۣ۠ۦ";
                        arrayList = arrayList2;
                        iM657 = C0014.m221(str4);
                        arrayList2 = arrayList;
                    } else {
                        iM657 = C0016.m643("ۤۧۢ");
                    }
                    break;
                case 1749609:
                    i2 = i3 + 1;
                    iM657 = (C0017.f10 % C0016.f9) + 1747551;
                    break;
                case 1749635:
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 54;
                        str2 = "ۥۥۣ";
                    } else {
                        str2 = "ۡ۟ۢ";
                    }
                    iM657 = C0013.m152(str2);
                    break;
                case 1749765:
                    if (C0016.f9 % (C0017.f10 + 5856) <= 0) {
                        C0014.f3 = 75;
                        iM657 = C0016.m643("ۦۧۦ");
                    } else {
                        iM657 = (C0016.f9 - C0015.f6) + 55359;
                    }
                    break;
                case 1750816:
                    customRecyclerView2.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(i3);
                    if (C0013.f2 - (C0013.f2 % (-1345)) != 0) {
                        str = "۠ۢۨ";
                        iM657 = C0016.m643(str);
                    } else {
                        iM657 = (C0014.f3 % C0016.f9) ^ 1754588;
                    }
                    break;
                case 1751743:
                    customRecyclerView = o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo2.f3213O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    iM657 = C0013.m152("ۥۨ۠");
                    customRecyclerView2 = customRecyclerView;
                    break;
                case 1752458:
                    if (C0013.f2 - (C0015.f6 - 9352) <= 0) {
                        C0017.f10 = 55;
                        iM657 = C0017.m657("ۡۨۨ");
                    } else {
                        iM657 = (C0015.f6 + C0016.f9) ^ (-1753871);
                    }
                    break;
                case 1752733:
                    if (customRecyclerView2 == null) {
                        str2 = "۠ۢۨ";
                        iM657 = C0013.m152(str2);
                    } else if (C0014.f3 - (C0015.f6 - 7730) <= 0) {
                        C0014.f3 = 32;
                        iM657 = C0014.m221("ۣۦۡ");
                    } else {
                        iM657 = (C0014.f3 * C0017.f10) + 1286426;
                    }
                    break;
                case 1753666:
                    this.f3295O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO.show();
                    if (C0017.f10 <= 0) {
                        C0014.f3 = 38;
                        iM657 = C0015.m552("ۥ۟ۤ");
                    } else {
                        iM657 = C0016.m643("ۦۧۦ");
                    }
                    break;
                case 1753669:
                    o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo = this.f3295O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;
                    if (C0017.f10 * (C0016.f9 | (-5588)) >= 0) {
                        C0014.f3 = 30;
                        str3 = "ۢۡۢ";
                    } else {
                        str3 = "ۣۡۢ";
                    }
                    iM657 = C0014.m221(str3);
                    o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo2 = o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo;
                    break;
                case 1754533:
                    customRecyclerView2.setSelection(i3);
                    if (C0014.m223() <= 0) {
                        C0014.m223();
                        i = i3;
                        iM657 = C0015.m552("ۢۥۨ");
                        i3 = i;
                    } else {
                        iM657 = (C0015.f6 % C0014.f3) + 1755830;
                    }
                    break;
                case 1754538:
                    if ((C0016.f9 ^ (C0015.f6 ^ (-5699))) <= 0) {
                        C0017.f10 = 31;
                        str5 = "ۦ۟۟";
                        iM657 = C0014.m221(str5);
                    } else {
                        iM657 = (C0017.f10 - C0013.f2) + 1748394;
                    }
                    break;
                case 1754597:
                    if (C0016.f9 * (C0017.f10 - 1080) >= 0) {
                        C0017.f10 = 57;
                        iM657 = C0016.m643("ۨۨ");
                        i3 = 0;
                    } else {
                        str3 = "ۣۨ۠";
                        o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo = o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo2;
                        i3 = 0;
                        iM657 = C0014.m221(str3);
                        o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo2 = o0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo;
                    }
                    break;
                case 1755429:
                    if (C0016.f9 + (C0013.f2 * 6093) >= 0) {
                        C0014.m223();
                        iM657 = C0017.m657("ۡ۠ۥ");
                    } else {
                        iM657 = (C0016.f9 - C0016.f9) + 1754597;
                    }
                    break;
                case 1755435:
                    if ((C0015.f6 ^ (C0013.f2 | 8788)) <= 0) {
                        C0015.f6 = 83;
                        str4 = "ۣ۠ۦ";
                        arrayList = arrayList2;
                        iM657 = C0014.m221(str4);
                        arrayList2 = arrayList;
                    } else {
                        iM657 = C0016.m643("ۤۧۢ");
                    }
                    break;
                case 1755461:
                    if (i3 < arrayList2.size()) {
                        iM657 = (C0014.f3 | C0017.f10) + 1747823;
                    } else {
                        str2 = "۠ۢۨ";
                        iM657 = C0013.m152(str2);
                    }
                    break;
                case 1755618:
                    iM657 = (C0015.f6 | C0014.f3) ^ (-1747464);
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000e. Please report as an issue. */
    public final void O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo() {
        O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
        String str;
        TextView textView;
        CustomRecyclerView customRecyclerView;
        LivePlayActivity livePlayActivity;
        String str2;
        String str3;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
        O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2 = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
        LivePlayActivity livePlayActivity2 = null;
        TextView textView2 = null;
        CustomRecyclerView customRecyclerView2 = null;
        int iM552 = C0015.m552("ۣ۟۠");
        while (true) {
            switch (iM552) {
                case 56474:
                    customRecyclerView2.setAdapter(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1);
                    if (C0014.f3 <= 0) {
                        C0013.f2 = 78;
                        iM552 = C0014.m221("ۣ۟۟");
                    } else {
                        iM552 = C0014.m221("ۣۡۢ");
                    }
                    break;
                case 56475:
                    o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2.f3034O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = customRecyclerView2;
                    if (C0017.m696() > 0) {
                        o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2;
                        o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2 = o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                        iM552 = C0015.m552("ۨ۟ۦ");
                    } else {
                        str = "ۣ۟۠";
                        textView = textView2;
                        textView2 = textView;
                        iM552 = C0013.m152(str);
                    }
                    break;
                case 1746812:
                    LivePlayActivity livePlayActivity3 = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    if (C0014.f3 <= 0) {
                        C0015.f6 = 58;
                        livePlayActivity2 = livePlayActivity3;
                        iM552 = C0017.m657("ۣۥ۠");
                    } else {
                        livePlayActivity = livePlayActivity3;
                        str2 = "ۦۤۨ";
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1746968:
                    textView2.requestFocus();
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 75;
                        o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2;
                        o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2 = o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                        iM552 = C0017.m657("ۦۤۦ");
                    } else {
                        iM552 = C0014.m221("۠ۡۢ");
                    }
                    break;
                case 1747681:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1107O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = livePlayActivity2;
                    iM552 = C0015.f6 >= 0 ? C0015.m552("۟ۨۡ") : C0015.f6 + C0016.f9 + 1749998;
                    break;
                case 1747713:
                    o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2.show();
                    if (C0017.f10 * (C0014.f3 - 6073) >= 0) {
                        C0016.m649();
                        iM552 = C0014.m221("ۦۣۢ");
                    } else {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                        iM552 = C0013.m152("ۦۣۤ");
                    }
                    break;
                case 1748804:
                    o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2.f3035O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                    if (C0015.f6 / (C0014.f3 * (-8773)) != 0) {
                        C0016.f9 = 46;
                        iM552 = C0014.m221("ۣۡۢ");
                    } else {
                        iM552 = (C0017.f10 - C0017.f10) ^ 56474;
                    }
                    break;
                case 1749665:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.setHasStableIds(true);
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 92;
                        iM552 = C0015.m552("ۡۥۨ");
                    } else {
                        str3 = "ۡۥۨ";
                        textView = textView2;
                        textView2 = textView;
                        iM552 = C0017.m657(str3);
                    }
                    break;
                case 1749727:
                    textView2.setOnClickListener(o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2);
                    iM552 = C0014.m223() <= 0 ? C0014.m221("ۢۤۡ") : (C0017.f10 ^ C0014.f3) + 1746706;
                    break;
                case 1750531:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0();
                    if (C0016.f9 <= 0) {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                        iM552 = C0013.m152("ۦۣۤ");
                    } else {
                        str2 = "ۣۥ۠";
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                        livePlayActivity = livePlayActivity2;
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1750596:
                    o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO());
                    if (C0014.f3 - (C0017.f10 - 8244) <= 0) {
                        C0015.m553();
                        customRecyclerView = customRecyclerView2;
                        str2 = "ۥ۠";
                        livePlayActivity = livePlayActivity2;
                        customRecyclerView2 = customRecyclerView;
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0016.m643(str2);
                    } else {
                        iM552 = (C0015.f6 / C0017.f10) ^ 1749727;
                    }
                    break;
                case 1750718:
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f1106O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = new ArrayList();
                    if (C0013.m114() <= 0) {
                    }
                    iM552 = C0013.m152("۠۠ۡ");
                    break;
                case 1753541:
                    customRecyclerView = (CustomRecyclerView) o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2.findViewById(R.id.mBackupGridView);
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        customRecyclerView2 = customRecyclerView;
                        iM552 = C0017.m657("ۦۤۨ");
                    } else {
                        str2 = "ۥ۠";
                        livePlayActivity = livePlayActivity2;
                        customRecyclerView2 = customRecyclerView;
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1753543:
                    break;
                case 1753576:
                    o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2.setContentView(R.layout.dialog_backup);
                    iM552 = C0014.m221("ۣۨۤ");
                    break;
                case 1753578:
                    o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = new O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(livePlayActivity2);
                    if (C0016.f9 > 0) {
                        o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2 = o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                        iM552 = C0017.m657("ۦۤۦ");
                    } else {
                        C0014.f3 = 40;
                        o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2 = o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                        iM552 = C0015.m552("ۨ۟ۦ");
                    }
                    break;
                case 1755343:
                    customRecyclerView2.addItemDecoration(new O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(6));
                    iM552 = (C0017.f10 | C0016.f9) + 1754569;
                    break;
                case 1755495:
                    o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2.setCanceledOnTouchOutside(true);
                    iM552 = (C0017.f10 / C0014.f3) + 1753540;
                    break;
                case 1755522:
                    iM552 = (C0016.f9 - C0013.f2) + 1745976;
                    break;
                case 1755528:
                    textView = (TextView) o000000O000O00O0oOOo0o0oooO0oO0oOO00OooO2.findViewById(R.id.backup);
                    if ((C0015.f6 | (C0015.f6 - 4948)) < 0) {
                        str = "ۣ۟۟";
                        textView2 = textView;
                        iM552 = C0013.m152(str);
                    } else {
                        C0017.m696();
                        str3 = "ۨۥۥ";
                        textView2 = textView;
                        iM552 = C0017.m657(str3);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    public final void O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(int i) {
        boolean z;
        boolean z2;
        int i2 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
        if (i2 == 0) {
            this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, true, true);
        }
        LivePlayActivity livePlayActivity = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
        ArrayList arrayList = ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) livePlayActivity.f2972O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.get(i2)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(i)).f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
        if (arrayList.isEmpty()) {
            this.f3288O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setVisibility(8);
            this.f3286O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1363O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO);
        } else {
            this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(i);
            O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.getClass();
            ArrayList arrayList2 = O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.f1214O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
            arrayList2.clear();
            arrayList2.addAll(arrayList);
            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.notifyDataSetChanged();
            this.f3288O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setVisibility(0);
            this.f3286O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1364O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o);
        }
        int iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = -1;
        switch (i2) {
            case 0:
                O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
                if (o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO != null) {
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.f945O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = i;
                    this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo, O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo, O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00, true, false);
                }
                break;
            case 1:
                switch (i) {
                    case 0:
                        iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.f190O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                        break;
                    case 1:
                        iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.f191O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                        break;
                    case 2:
                        iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo();
                        break;
                    case 3:
                        iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O();
                        break;
                    case 4:
                        iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = ((Integer) Hawk.get(C0016.m627(f8short, 1239, 4, 373), Integer.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1443O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o))).intValue();
                        break;
                    case 5:
                        iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000oooOoo00ooo0O0000000o00O0Oooo0OOO();
                        break;
                    case 6:
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = ((Integer) Hawk.get(C0017.m697(f8short, 1235, 4, 2080), 0)).intValue();
                        break;
                    case 7:
                        iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                        break;
                    case 8:
                        iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000O00oOOo000000OOOo00OOOo0OooOO00OO0();
                        break;
                }
                this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, true, true);
                break;
            case 2:
                boolean z3 = ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.f1210O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.get(i)).f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                ArrayList arrayList3 = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f882O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                if (i >= arrayList3.size()) {
                    return;
                }
                O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0) arrayList3.get(i);
                StringBuilder sb = new StringBuilder();
                sb.append(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.f933O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.f909O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                sb.append(C0013.m171(f8short, 1226, 3, 3203));
                sb.append(o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.f912O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO);
                sb.append(z3 ? C0013.m171(f8short, 1229, 3, 2033) : C0017.m697(f8short, 1232, 3, 959));
                O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, sb.toString());
                boolean z4 = !z3;
                String str = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.f931O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0;
                O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                Hawk.put(str, Boolean.valueOf(z4));
                o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.f915O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = z4;
                this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, z4, false);
                O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo();
                ArrayList arrayList4 = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f880O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                ArrayList arrayList5 = new ArrayList();
                int size = arrayList4.size();
                int i3 = O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                if (size > i3) {
                    arrayList5 = ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo) arrayList4.get(i3)).f910O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                }
                LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(arrayList5);
                O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO.getClass();
                ArrayList arrayList6 = O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO.f1131O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                arrayList6.clear();
                arrayList6.addAll(arrayList4);
                o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO.notifyDataSetChanged();
                break;
            case 3:
                switch (i) {
                    case 0:
                        O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00();
                        break;
                    case 1:
                        O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o();
                        break;
                    case 2:
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                        break;
                    case 3:
                        O000000oooOoo00ooo0O0000000o00O0Oooo0OOO();
                        break;
                    case 4:
                        O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0();
                        break;
                    case 5:
                        O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                        break;
                    case 6:
                        O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0();
                        break;
                    case 7:
                        O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0();
                        break;
                }
                break;
            case 4:
                switch (i) {
                    case 0:
                        z = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o();
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        Hawk.put(C0016.m627(f8short, 1222, 4, 738), Boolean.valueOf(z));
                        livePlayActivity.O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o();
                        break;
                    case 1:
                        boolean z5 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O;
                        String strM697 = C0017.m697(f8short, 1218, 4, 786);
                        z = !((Boolean) Hawk.get(strM697, Boolean.valueOf(z5))).booleanValue();
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        Hawk.put(strM697, Boolean.valueOf(z));
                        livePlayActivity.O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000();
                        break;
                    case 2:
                        z = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0014.m239(f8short, 1214, 4, 2164), z);
                        break;
                    case 3:
                        z = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo();
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        Hawk.put(C0016.m627(f8short, 1210, 4, 1220), Boolean.valueOf(z));
                        livePlayActivity.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO();
                        break;
                    case 4:
                        z = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0016.m627(f8short, 1205, 5, TypedValues.CycleType.TYPE_CUSTOM_WAVE_SHAPE), z);
                        break;
                    case 5:
                        boolean z6 = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O();
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        Hawk.put(C0014.m239(f8short, 1201, 4, 802), Boolean.valueOf(z6));
                        O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo();
                        ArrayList arrayList7 = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f880O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        ArrayList arrayList8 = new ArrayList();
                        int size2 = arrayList7.size();
                        int i4 = O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3056O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;
                        if (size2 > i4) {
                            arrayList8 = ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo) arrayList7.get(i4)).f910O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                        }
                        LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3093O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(arrayList8);
                        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2 = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                        o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2.getClass();
                        ArrayList arrayList9 = O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO.f1131O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                        arrayList9.clear();
                        arrayList9.addAll(arrayList7);
                        o00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO2.notifyDataSetChanged();
                        z = z6;
                        break;
                    case 6:
                        z = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0014.m239(f8short, 1197, 4, 2352), z);
                        break;
                    case 7:
                        boolean z7 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1473O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o;
                        String strM239 = C0014.m239(f8short, 1193, 4, TypedValues.CycleType.TYPE_WAVE_PHASE);
                        z = !((Boolean) Hawk.get(strM239, Boolean.valueOf(z7))).booleanValue();
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        Hawk.put(strM239, Boolean.valueOf(z));
                        livePlayActivity.O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000();
                        break;
                    case 8:
                        z = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0017.m697(f8short, 1189, 4, 3206), z);
                        break;
                    case 9:
                        boolean z8 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1487O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00;
                        String strM627 = C0016.m627(f8short, 1185, 4, 2477);
                        z = !((Boolean) Hawk.get(strM627, Boolean.valueOf(z8))).booleanValue();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM627, z);
                        break;
                    case 10:
                        z = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0013.m171(f8short, 1179, 6, 2499), z);
                        break;
                    case 11:
                        z = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0014.m239(f8short, 1173, 6, 2572), z);
                        break;
                    default:
                        z = false;
                        break;
                }
                this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, z, false);
                break;
            case 5:
                String strM628 = C0016.m627(f8short, 1059, 2, 3227);
                String strM2310 = C0014.m239(f8short, 1061, 2, 1952);
                switch (i) {
                    case 0:
                        z2 = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0017.m697(f8short, 1169, 4, 1665), z2);
                        break;
                    case 1:
                        z2 = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0017.m697(f8short, 1165, 4, 3011), z2);
                        break;
                    case 2:
                        z2 = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0017.m697(f8short, 1161, 4, 2542), z2);
                        break;
                    case 3:
                        boolean z9 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                        String strM698 = C0017.m697(f8short, 1157, 4, 2100);
                        z2 = !((Boolean) Hawk.get(strM698, Boolean.valueOf(z9))).booleanValue();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM698, z2);
                        break;
                    case 4:
                        boolean z10 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1467O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                        String strM2311 = C0014.m239(f8short, 1153, 4, 1977);
                        z2 = !((Boolean) Hawk.get(strM2311, Boolean.valueOf(z10))).booleanValue();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM2311, z2);
                        break;
                    case 5:
                        boolean z11 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1468O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                        String strM171 = C0013.m171(f8short, 1149, 4, 1926);
                        z2 = !((Boolean) Hawk.get(strM171, Boolean.valueOf(z11))).booleanValue();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM171, z2);
                        break;
                    case 6:
                        z2 = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0016.m627(f8short, 1145, 4, 1942), z2);
                        break;
                    case 7:
                        boolean z12 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1477O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o;
                        String strM629 = C0016.m627(f8short, 1141, 4, 2362);
                        boolean zBooleanValue = ((Boolean) Hawk.get(strM629, Boolean.valueOf(z12))).booleanValue();
                        z2 = !zBooleanValue;
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM629, z2);
                        if (zBooleanValue) {
                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f1424O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.clear();
                        }
                        break;
                    case 8:
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        Boolean bool = Boolean.FALSE;
                        String strM6210 = C0016.m627(f8short, 1122, 4, 1728);
                        boolean zBooleanValue2 = ((Boolean) Hawk.get(strM6210, bool)).booleanValue();
                        z2 = !zBooleanValue2;
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM6210, z2);
                        if (!zBooleanValue2) {
                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, C0017.m697(f8short, 1126, 15, 2978));
                        }
                        break;
                    case 9:
                        boolean z13 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1478O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0;
                        String strM6211 = C0016.m627(f8short, 1118, 4, 2551);
                        z2 = !((Boolean) Hawk.get(strM6211, Boolean.valueOf(z13))).booleanValue();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM6211, z2);
                        break;
                    case 10:
                        boolean zO0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0();
                        z2 = !zO0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0013.m171(f8short, 1103, 4, 764), z2);
                        if (zO0000O000OOOoo0o00O0000O00OoOo0000ooOOo0) {
                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                            Hawk.delete(C0014.m239(f8short, 1107, 11, 3021));
                        }
                        break;
                    case 11:
                        boolean z14 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1480O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                        String strM172 = C0013.m171(f8short, 1099, 4, 2296);
                        z2 = !((Boolean) Hawk.get(strM172, Boolean.valueOf(z14))).booleanValue();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM172, z2);
                        break;
                    case 12:
                        boolean z15 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1486O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        String strM173 = C0013.m171(f8short, 1093, 6, 2288);
                        z2 = !((Boolean) Hawk.get(strM173, Boolean.valueOf(z15))).booleanValue();
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        Hawk.put(strM173, Boolean.valueOf(z2));
                        livePlayActivity.O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0(3);
                        break;
                    case 13:
                        boolean zO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0();
                        boolean z16 = !zO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0;
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        String strM6212 = C0016.m627(f8short, 1080, 4, 2198);
                        Hawk.put(strM6212, Boolean.valueOf(z16));
                        StringBuilder sb2 = new StringBuilder(strM6212);
                        if (zO00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0) {
                            strM2310 = strM628;
                        }
                        sb2.append(strM2310);
                        sb2.append(C0017.m697(f8short, 1084, 9, 1487));
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, sb2.toString());
                        if (O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.f190O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO >= 3) {
                            livePlayActivity.f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.release();
                            livePlayActivity.f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.start();
                        }
                        z2 = z16;
                        break;
                    case 14:
                        boolean zO00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o();
                        boolean z17 = !zO00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                        String strM699 = C0017.m697(f8short, 1067, 4, 800);
                        Hawk.put(strM699, Boolean.valueOf(z17));
                        StringBuilder sb3 = new StringBuilder(strM699);
                        if (zO00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o) {
                            strM2310 = strM628;
                        }
                        sb3.append(strM2310);
                        sb3.append(C0016.m627(f8short, 1071, 9, 2644));
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, sb3.toString());
                        z2 = z17;
                        break;
                    case 15:
                        boolean z18 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1492O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;
                        String strM6213 = C0016.m627(f8short, 1063, 4, 2304);
                        z2 = !((Boolean) Hawk.get(strM6213, Boolean.valueOf(z18))).booleanValue();
                        O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM6213, z2);
                        break;
                    default:
                        z2 = false;
                        break;
                }
                this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, z2, false);
                break;
            case 6:
                if (i == 0) {
                    iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0();
                } else if (i == 1) {
                    iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo();
                }
                if (i > 1) {
                    return;
                } else {
                    this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, true, true);
                }
                break;
            case 7:
                if (i == 0) {
                    O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO();
                } else if (i == 1) {
                    O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O();
                } else if (i == 2) {
                    livePlayActivity.O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o();
                } else if (i == 3) {
                    O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo();
                }
                break;
            case 8:
                if (i == 0) {
                    iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = ((Integer) Hawk.get(C0017.m697(f8short, 1048, 11, 2957), Integer.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1463O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000))).intValue();
                } else if (i == 1) {
                    iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO();
                } else if (i == 2) {
                    iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = ((Integer) Hawk.get(C0013.m171(f8short, 1044, 4, 2335), Integer.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1458O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o))).intValue();
                } else if (i == 3) {
                    iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0();
                }
                if (i > 3) {
                    return;
                } else {
                    this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(iO000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, true, true);
                }
                break;
            case 9:
                if (i == 0) {
                    new O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo(this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO).show();
                } else if (i == 1) {
                    O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo();
                } else if (i == 2) {
                    O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO();
                }
                break;
        }
        O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o();
    }

    /* JADX WARN: Code duplicated, block: B:1001:0x02f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1006:0x03c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1010:0x03b4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1014:0x0450 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1016:0x0442 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1019:0x0496 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1021:0x0e55 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1025:0x0489 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1026:0x04c9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1027:0x08dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1036:0x04d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1041:0x0537 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1043:0x052a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1044:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1051:0x0549 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1062:0x144b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1066:0x0f6f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1067:0x0f6b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1068:0x0f99 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1069:0x0f8d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1070:0x13ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1072:0x13e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1073:0x0786 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1078:0x066d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1079:0x0661 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1080:0x07dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1088:0x0eff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1108:0x093c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1109:0x092f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1117:0x0880 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1118:0x0877 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1120:0x08e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1126:0x09a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1128:0x09a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1140:0x10c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1143:0x10b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1150:0x0c9b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1151:0x0e5e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1170:0x0c85 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1172:0x0c79 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1182:0x14c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1184:0x14b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1192:0x0ef2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1194:0x1444 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1220:0x1346 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:1231:0x133b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:369:0x0b28  */
    /* JADX WARN: Code duplicated, block: B:370:0x0b35  */
    /* JADX WARN: Code duplicated, block: B:889:0x08c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:890:0x0cd6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:895:0x0039 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:898:0x07e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:906:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:911:0x0057 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:916:0x009d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:929:0x12a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:930:0x0090 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:934:0x02a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:951:0x06a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:953:0x0698 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:954:0x0cda A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:956:0x078f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:964:0x019c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:965:0x0190 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:966:0x029c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:968:0x02c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:969:0x02b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:970:0x0398 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:972:0x038b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:973:0x0ab9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:974:0x0aad A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:976:0x0c64 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:977:0x0c5d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:978:0x0ee4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:979:0x0ca8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:981:0x0ed7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:982:0x12a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:984:0x01c1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:986:0x01b8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:988:0x0862 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:990:0x085a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:994:0x0283 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:995:0x0276 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:998:0x0300 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:190:0x05cd. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0031. Please report as an issue. */
    /* JADX WARN: Failed to find 'out' block for switch in B:57:0x0189. Please report as an issue. */
    public final void O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(int i) {
        boolean z;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
        int i2;
        LivePlayActivity livePlayActivity;
        RenderViewFactory renderViewFactory;
        HttpUrl httpUrl;
        String strM171;
        String str;
        String str2;
        HttpUrl httpUrl2;
        DnsOverHttps dnsOverHttps;
        String str3;
        String str4;
        Object obj;
        String str5;
        Object obj2;
        O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
        String str6;
        String str7;
        String str8;
        String strM627;
        String str9;
        String str10;
        String str11;
        String str12;
        com.github.tvbox.osc.base.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
        String str13;
        String str14;
        boolean z2;
        String str15;
        Object obj3;
        String strM239;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        VideoView videoView;
        String str27;
        String str28;
        O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
        RenderViewFactory renderViewFactory2;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        boolean z3;
        String str35;
        boolean z4;
        boolean z5;
        String str36;
        String str37;
        boolean z6 = false;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = null;
        int i3 = 0;
        LivePlayActivity livePlayActivity2 = null;
        RenderViewFactory renderViewFactory3 = null;
        HttpUrl httpUrl3 = null;
        boolean z7 = false;
        boolean z8 = false;
        String strM172 = null;
        DnsOverHttps dnsOverHttps2 = null;
        HttpUrl httpUrl4 = null;
        HttpUrl httpUrl5 = null;
        boolean z9 = false;
        boolean z10 = false;
        String str38 = null;
        O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = null;
        com.github.tvbox.osc.base.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = null;
        VideoView videoView2 = null;
        O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = null;
        RenderViewFactory renderViewFactoryCreate = null;
        String str39 = null;
        boolean z11 = false;
        boolean z12 = false;
        int iM221 = C0014.m221("ۧۤۦ");
        while (true) {
            switch (iM221) {
                case 56290:
                    if (C0014.f3 <= 0) {
                        C0014.m223();
                        str8 = "۠ۤۢ";
                        iM221 = C0017.m657(str8);
                    } else {
                        iM221 = (C0013.f2 - C0016.f9) + 1750501;
                    }
                    break;
                case 56292:
                    new O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO(i, livePlayActivity2, C0017.m697(f8short, 1285, 15, 1147)).show();
                    iM221 = C0017.m657("ۥۣۨ");
                    break;
                case 56297:
                    if ((C0014.f3 | C0014.f3 | 4175) <= 0) {
                        C0016.f9 = 8;
                        iM221 = C0016.m643("ۢۥۣ");
                    } else {
                        iM221 = (C0013.f2 ^ C0015.f6) ^ 1751240;
                    }
                    break;
                case 56319:
                    if ((C0014.f3 | C0016.f9 | 8159) <= 0) {
                        C0014.f3 = 9;
                        iM221 = C0015.m552("ۡۢۡ");
                    } else {
                        iM221 = (C0017.f10 / C0016.f9) + 1752452;
                    }
                    break;
                case 56321:
                    strM172 = C0016.m627(f8short, 1426, 28, 2730);
                    if (C0014.f3 - (C0015.f6 - 2444) <= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("ۣۤۦ");
                    } else {
                        iM221 = C0017.m657("ۧۤۢ");
                    }
                    break;
                case 56324:
                case 56511:
                case 56544:
                case 56572:
                case 56574:
                case 1746687:
                case 1746781:
                case 1746909:
                case 1746966:
                case 1747686:
                case 1748644:
                case 1748736:
                case 1748766:
                case 1750631:
                case 1750655:
                case 1751617:
                case 1751623:
                case 1751655:
                case 1752553:
                case 1752610:
                case 1752703:
                case 1753414:
                case 1754441:
                case 1754624:
                case 1754626:
                case 1755463:
                    iM221 = C0017.f10 <= 0 ? C0017.m657("ۥۦۡ") : (C0016.f9 * C0015.f6) + 2098165;
                    break;
                case 56326:
                    if (C0017.f10 % (C0013.f2 ^ 4015) <= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۣۧۡ");
                    } else {
                        str12 = "ۤۤۧ";
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        iM221 = C0015.m552(str12);
                    }
                    break;
                case 56352:
                    livePlayActivity = livePlayActivity2;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                    httpUrl = httpUrl3;
                    renderViewFactory = renderViewFactory3;
                    z = z6;
                    i2 = i3;
                    if (C0016.f9 <= 0) {
                        C0017.m696();
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        obj2 = "ۧۦۨ";
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    } else {
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        obj2 = "ۡۦۡ";
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    }
                    httpUrl3 = httpUrl;
                    iM221 = C0015.m552(obj2);
                    break;
                case 56420:
                    iM221 = C0015.m552("ۦۥ");
                    break;
                case 56447:
                    if (QbSdk.getTbsVersion(O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.f1605O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.f1606O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO) > 0) {
                        QbSdk.unForceSysWebView();
                        if (QbSdk.canLoadX5(livePlayActivity2.getApplicationContext())) {
                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                            Hawk.put(str38, Integer.valueOf(i));
                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, C0013.m171(f8short, 1640, 8, 1579));
                            if (C0017.f10 <= 0) {
                                iM221 = C0014.m221("۠۠ۥ");
                            } else {
                                str4 = "ۨۢ۠";
                                iM221 = C0016.m643(str4);
                            }
                        } else if (C0014.f3 <= 0) {
                            C0017.f10 = 91;
                            iM221 = C0015.m552("ۦۤۧ");
                        } else {
                            iM221 = (C0013.f2 + C0014.f3) ^ 1746827;
                        }
                    } else if (C0013.f2 + (C0014.f3 - 2941) >= 0) {
                        iM221 = C0015.m552("ۤۡۨ");
                    } else {
                        obj2 = "۟ۦۦ";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    }
                    break;
                case 56478:
                    if (C0017.f10 + (C0013.f2 - 6354) >= 0) {
                        str21 = "۟۟";
                        iM221 = C0015.m552(str21);
                    } else {
                        iM221 = (C0014.f3 ^ C0016.f9) + 1753632;
                    }
                    break;
                case 56510:
                    if (C0017.f10 > 0) {
                        C0013.f2 = 73;
                        str34 = "ۣۥ";
                        z3 = z8;
                        z8 = z3;
                        iM221 = C0013.m152(str34);
                    } else {
                        iM221 = C0015.m552("ۣۤۨ");
                    }
                    break;
                case 1746695:
                    livePlayActivity = livePlayActivity2;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                    httpUrl = httpUrl3;
                    renderViewFactory = renderViewFactory3;
                    z = z6;
                    i2 = i3;
                    if (C0014.f3 - (C0016.f9 - 8323) <= 0) {
                        C0014.f3 = 90;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        obj = "ۦۣۤ";
                        httpUrl3 = httpUrl;
                        livePlayActivity2 = livePlayActivity;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                        iM221 = C0013.m152(obj);
                    } else {
                        iM221 = (C0017.f10 % C0016.f9) ^ 1753944;
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        httpUrl3 = httpUrl;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    }
                    break;
                case 1746696:
                    if (C0014.m223() <= 0) {
                        str37 = "ۢۦۥ";
                        iM221 = C0015.m552(str37);
                    } else {
                        C0014.f3 = 89;
                        str = "ۣۤۡ";
                        iM221 = C0015.m552(str);
                    }
                    break;
                case 1746722:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, C0017.m697(f8short, 1648, 15, 3059));
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(str38, 0);
                    if (C0015.f6 + C0015.f6 + 5496 > 0) {
                        str27 = "ۣۢۢ";
                        iM221 = C0014.m221(str27);
                    } else {
                        C0017.f10 = 65;
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                        str12 = "۟ۥۦ";
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        iM221 = C0015.m552(str12);
                    }
                    break;
                case 1746725:
                    strM172 = "";
                    iM221 = (C0013.f2 ^ (C0017.f10 * (-229))) <= 0 ? C0016.m643("ۣ۠ۦ") : C0017.m657("ۥ۠ۧ");
                    break;
                case 1746749:
                    str32 = "۠ۧۦ";
                    iM221 = C0013.m152(str32);
                    break;
                case 1746757:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0013.m171(f8short, 1752, 4, 2774), Integer.valueOf(i));
                    if (C0014.f3 % (C0017.f10 ^ (-3099)) <= 0) {
                        iM221 = C0013.m152("ۢۦۥ");
                    } else {
                        str17 = "ۥۨۤ";
                        iM221 = C0015.m552(str17);
                    }
                    break;
                case 1746812:
                    boolean z13 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1485O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000;
                    String strM2310 = C0014.m239(f8short, 1563, 7, 331);
                    z10 = !((Boolean) Hawk.get(strM2310, Boolean.valueOf(z13))).booleanValue();
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM2310, z10);
                    str7 = "ۥۨۨ";
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2;
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                    iM221 = C0016.m643(str7);
                    break;
                case 1746845:
                    Hawk.put(C0013.m171(f8short, 1601, 4, 2478), Integer.valueOf(i));
                    if (C0015.f6 - (C0016.f9 - 6742) <= 0) {
                        C0017.f10 = 9;
                        iM221 = C0015.m552("ۡ۟۠");
                    } else {
                        str6 = "ۧۦۢ";
                        iM221 = C0015.m552(str6);
                    }
                    break;
                case 1746850:
                    O00000O00oOOo000000OOOo00OOOo0OooOO00OO0(i);
                    if ((C0017.f10 ^ (C0016.f9 | 9455)) <= 0) {
                        C0015.m553();
                        iM221 = C0016.m643("ۣ۟");
                    } else {
                        iM221 = C0017.m657("۠ۦ");
                    }
                    break;
                case 1746851:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    if (C0015.f6 + (C0015.f6 - 8342) >= 0) {
                        iM221 = C0014.m221("ۧۤۦ");
                    } else {
                        str20 = "۟ۤۢ";
                        iM221 = C0016.m643(str20);
                    }
                    break;
                case 1746873:
                    iM221 = (C0013.f2 ^ (C0016.f9 + 4060)) >= 0 ? C0015.m552("ۧۧ۠") : (C0015.f6 | C0014.f3) ^ (-1753256);
                    break;
                case 1746878:
                    if (i != 2) {
                        iM221 = C0015.f6 * (C0016.f9 * 6552) <= 0 ? C0017.m657("ۣۧ۠") : (C0015.f6 * C0013.f2) + 1445274;
                    } else if (C0015.f6 - (C0016.f9 / (-7613)) < 0) {
                        str = "۠۠ۥ";
                        iM221 = C0015.m552(str);
                    } else {
                        C0013.f2 = 7;
                        str2 = "ۧۡۨ";
                        httpUrl2 = httpUrl5;
                        httpUrl5 = httpUrl2;
                        iM221 = C0017.m657(str2);
                    }
                    break;
                case 1746880:
                    QbSdk.installLocalTbsCore(o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2, 46294, O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.f1341O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO);
                    if (C0015.m553() >= 0) {
                        C0013.m114();
                        iM221 = C0017.m657("۟ۦۨ");
                    }
                    break;
                case 1746911:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.f1605O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    if (QbSdk.getTbsVersion(o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.f1606O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO) <= 0) {
                        if (C0016.f9 <= 0) {
                            o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                            obj2 = "ۤۢۨ";
                            httpUrl = httpUrl3;
                            httpUrl3 = httpUrl;
                            iM221 = C0015.m552(obj2);
                        } else {
                            C0016.m649();
                            str7 = "ۤۨ";
                            o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                            iM221 = C0016.m643(str7);
                        }
                    } else if (C0016.f9 > 0) {
                        livePlayActivity = livePlayActivity2;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                        obj = "۟ۥ۟";
                        renderViewFactory = renderViewFactory3;
                        z = z6;
                        i2 = i3;
                        livePlayActivity2 = livePlayActivity;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                        iM221 = C0013.m152(obj);
                    } else {
                        str6 = "ۧ۟ۥ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                        iM221 = C0015.m552(str6);
                    }
                    break;
                case 1746913:
                    dnsOverHttps2.setUrl(httpUrl5);
                    if (i > 0) {
                        z12 = z6;
                        iM221 = (C0013.f2 - C0014.f3) + 1748610;
                    } else {
                        iM221 = C0016.m643("ۦۨۨ");
                    }
                    break;
                case 1746936:
                    iM221 = C0017.f10 + C0015.f6 + 1750647;
                    break;
                case 1746941:
                case 1754499:
                    iM221 = (C0014.f3 - C0014.f3) + 1746913;
                    break;
                case 1746942:
                case 1752516:
                    if (C0014.f3 > 0) {
                        str24 = "ۨۦ۠";
                        iM221 = C0015.m552(str24);
                    } else {
                        C0014.m223();
                        str10 = "ۣۦۤ";
                        iM221 = C0015.m552(str10);
                    }
                    break;
                case 1746943:
                    boolean zO00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O();
                    boolean z14 = !zO00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(C0017.m697(f8short, 1570, 6, 1931), z14);
                    if (!zO00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O) {
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, C0016.m627(f8short, 1576, 16, 2195));
                        if (C0013.m114() > 0) {
                            str34 = "ۡۦۥ";
                            z9 = z14;
                            z3 = z8;
                            z10 = z14;
                            z8 = z3;
                            iM221 = C0013.m152(str34);
                        } else {
                            C0016.f9 = 43;
                            z4 = z14;
                            z5 = z14;
                            z9 = z4;
                            z10 = z5;
                            iM221 = C0017.m657("ۥ۟ۢ");
                        }
                    } else {
                        z9 = z14;
                        z10 = z14;
                        iM221 = (C0017.f10 | C0016.f9) + 1746783;
                    }
                    break;
                case 1746969:
                    str19 = "ۣ۠ۤ";
                    iM221 = C0017.m657(str19);
                    break;
                case 1746975:
                case 1747809:
                case 1753507:
                    str16 = "ۢۡ۟";
                    iM221 = C0016.m643(str16);
                    break;
                case 1747649:
                    iM221 = C0016.m649() >= 0 ? C0015.m552("ۥۢۢ") : (C0014.f3 ^ C0015.f6) + 1748148;
                    break;
                case 1747653:
                    if (C0017.f10 <= 0) {
                        C0016.f9 = 27;
                        iM221 = C0017.m657("۟۟ۧ");
                    } else {
                        str10 = "۟ۧۦ";
                        iM221 = C0015.m552(str10);
                    }
                    break;
                case 1747654:
                    if (C0016.f9 * (C0016.f9 % 4212) <= 0) {
                        C0017.m696();
                        str11 = "ۤ۠ۧ";
                        iM221 = C0017.m657(str11);
                    } else {
                        iM221 = (C0016.f9 - C0016.f9) + 1752674;
                    }
                    break;
                case 1747657:
                    iM221 = C0017.m696() > 0 ? C0015.m552("ۣۧۢ") : (C0016.f9 * C0017.f10) ^ 2051215;
                    break;
                case 1747685:
                case 1749632:
                case 1749697:
                case 1751586:
                    break;
                case 1747714:
                    if (C0014.m223() > 0) {
                        C0015.m553();
                        str14 = "ۡۧۡ";
                        dnsOverHttps = dnsOverHttps2;
                        dnsOverHttps2 = dnsOverHttps;
                        iM221 = C0014.m221(str14);
                    } else {
                        iM221 = (C0013.f2 * C0015.f6) - 249029;
                    }
                    break;
                case 1747742:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, z10, false);
                    iM221 = C0014.f3 <= 0 ? C0013.m152("ۡۦۡ") : C0017.m657("ۣ۠ۨ");
                    break;
                case 1747746:
                    httpUrl4 = HttpUrl.get(strM172);
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                        iM221 = C0013.m152("ۧۧۢ");
                    } else {
                        iM221 = (C0016.f9 - C0016.f9) + 1755492;
                    }
                    break;
                case 1747748:
                    if ((C0014.f3 | (C0016.f9 / (-1711))) <= 0) {
                        str15 = "ۦۢۨ";
                        iM221 = C0017.m657(str15);
                    } else {
                        iM221 = C0017.m657("ۨۦ");
                    }
                    break;
                case 1747774:
                    iM221 = (C0015.f6 * C0017.f10) + 2386097;
                    break;
                case 1747779:
                    if (C0016.f9 * (C0014.f3 + 3575) <= 0) {
                        str8 = "ۨۡۤ";
                        iM221 = C0017.m657(str8);
                    } else {
                        str24 = "ۥۡۢ";
                        iM221 = C0015.m552(str24);
                    }
                    break;
                case 1747781:
                    iM221 = (C0014.f3 ^ C0016.f9) + 55667;
                    break;
                case 1747807:
                case 1747835:
                case 1748705:
                case 1750629:
                case 1751499:
                case 1754538:
                case 1755623:
                    if (C0016.m649() < 0) {
                        str25 = "ۢۤۨ";
                        iM221 = C0017.m657(str25);
                    } else {
                        C0016.m649();
                        str29 = "ۤۢ۟";
                        iM221 = C0014.m221(str29);
                    }
                    break;
                case 1747837:
                    if (C0017.f10 <= 0) {
                        C0015.f6 = 9;
                        str35 = "ۤ۟۠";
                        iM221 = C0016.m643(str35);
                    } else {
                        iM221 = (C0013.f2 - C0016.f9) ^ (-1751524);
                    }
                    break;
                case 1747838:
                    if (i3 == 0) {
                        if ((C0014.f3 | C0016.f9 | 8159) <= 0) {
                            C0014.f3 = 9;
                            iM221 = C0015.m552("ۡۢۡ");
                        } else {
                            iM221 = (C0017.f10 / C0016.f9) + 1752452;
                        }
                    } else if (i3 == 1) {
                        if (C0017.f10 <= 0) {
                            C0015.f6 = 9;
                            str35 = "ۤ۟۠";
                            iM221 = C0016.m643(str35);
                        } else {
                            iM221 = (C0013.f2 - C0016.f9) ^ (-1751524);
                        }
                    } else if (i3 != 2) {
                        iM221 = C0013.m152("ۦۧۦ");
                    } else if (C0013.f2 * (C0016.f9 + 9321) >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۧۨۤ");
                    } else {
                        iM221 = C0014.m221("ۥۢ۟");
                    }
                    break;
                case 1747842:
                    switch (i3) {
                        case 0:
                            if (C0014.m223() <= 0) {
                                str37 = "ۢۦۥ";
                                iM221 = C0015.m552(str37);
                            } else {
                                C0014.f3 = 89;
                                str = "ۣۤۡ";
                                iM221 = C0015.m552(str);
                            }
                            break;
                        case 1:
                            if (C0015.f6 + (C0015.f6 * 9870) < 0) {
                                iM221 = (C0013.f2 % C0016.f9) + 1747244;
                            } else {
                                C0015.m553();
                                str31 = "۟ۢۢ";
                                iM221 = C0017.m657(str31);
                            }
                            break;
                        case 2:
                            if (C0017.f10 - (C0013.f2 % 3578) > 0) {
                                iM221 = (C0015.f6 ^ C0016.f9) + 1755328;
                            } else {
                                C0013.f2 = 4;
                                str37 = "ۡۨۧ";
                                iM221 = C0015.m552(str37);
                            }
                            break;
                        case 3:
                            if (C0015.f6 % (C0016.f9 + 8760) < 0) {
                                iM221 = (C0015.f6 * C0017.f10) + 2383032;
                            } else {
                                str27 = "ۧۢۤ";
                                iM221 = C0014.m221(str27);
                            }
                            break;
                        case 4:
                            if (C0017.f10 > 0) {
                                iM221 = C0015.m552("ۣۤۨ");
                            } else {
                                C0013.f2 = 73;
                                str34 = "ۣۥ";
                                z3 = z8;
                                z8 = z3;
                                iM221 = C0013.m152(str34);
                            }
                            break;
                        case 5:
                            iM221 = (C0015.f6 + C0017.f10) ^ 1755392;
                            break;
                        case 6:
                            if (C0015.f6 < 0) {
                                str16 = "ۧۡۢ";
                                iM221 = C0016.m643(str16);
                            } else {
                                C0014.f3 = 41;
                                iM221 = C0014.m221("ۣۡۧ");
                            }
                            break;
                        case 7:
                            if (C0015.f6 / (C0016.f9 | (-9305)) == 0) {
                                iM221 = (C0017.f10 % C0015.f6) + 1746805;
                            } else {
                                C0013.m114();
                                iM221 = C0013.m152("ۣۥۨ");
                            }
                            break;
                        case 8:
                            if (C0017.f10 > 0) {
                                iM221 = (C0014.f3 % C0015.f6) + 1754032;
                            } else {
                                C0015.f6 = 50;
                                str20 = "ۣ۠ۧ";
                                iM221 = C0016.m643(str20);
                            }
                            break;
                        default:
                            if (C0016.f9 > 0) {
                                iM221 = (C0013.f2 * C0014.f3) ^ (-1690811);
                            } else {
                                C0017.m696();
                                iM221 = C0016.m643("ۨ۠ۧ");
                            }
                            break;
                    }
                    break;
                case 1747872:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("ۦۧۦ");
                    } else {
                        iM221 = (C0014.f3 | C0013.f2) + 1755019;
                    }
                    break;
                case 1747901:
                case 1753605:
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 40;
                        iM221 = C0016.m643("۠ۦۤ");
                    } else {
                        iM221 = C0014.m221("ۡۨۤ");
                    }
                    break;
                case 1747903:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, C0013.m171(f8short, 1722, 12, 2084));
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2.f1606O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    QbSdk.reset(o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    if (C0014.m223() <= 0) {
                        C0013.m114();
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        iM221 = C0015.m552("۟ۧۧ");
                    } else {
                        str12 = "۟ۥۦ";
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        iM221 = C0015.m552(str12);
                    }
                    break;
                case 1748610:
                    iM221 = C0015.m552("ۣۢۤ");
                    break;
                case 1748640:
                    if (C0017.f10 > 0) {
                        C0015.f6 = 50;
                        str20 = "ۣ۠ۧ";
                        iM221 = C0016.m643(str20);
                    } else {
                        iM221 = (C0014.f3 % C0015.f6) + 1754032;
                    }
                    break;
                case 1748679:
                    iM221 = (C0013.f2 ^ C0013.f2) + 1750631;
                    break;
                case 1748708:
                    iM221 = C0017.m657("۠ۤ");
                    break;
                case 1748771:
                    if (C0015.f6 % (C0016.f9 + 8760) < 0) {
                        str27 = "ۧۢۤ";
                        iM221 = C0014.m221(str27);
                    } else {
                        iM221 = (C0015.f6 * C0017.f10) + 2383032;
                    }
                    break;
                case 1748828:
                    if (i3 < 3) {
                        iM221 = (C0017.f10 - C0013.f2) + 1754340;
                    } else if (C0015.f6 * C0013.f2 * 9696 >= 0) {
                        C0015.f6 = 62;
                        str36 = "ۥ۟ۡ";
                        iM221 = C0017.m657(str36);
                    } else {
                        iM221 = (C0016.f9 % C0014.f3) + 1749414;
                    }
                    break;
                case 1748831:
                    str36 = "ۣۧ۟";
                    iM221 = C0017.m657(str36);
                    break;
                case 1748832:
                    z10 = z9;
                    iM221 = (C0016.f9 / C0014.f3) + 1747742;
                    break;
                case 1748860:
                    if (C0014.m223() <= 0) {
                        C0016.m649();
                        str13 = "ۦ۟ۡ";
                        iM221 = C0014.m221(str13);
                    } else {
                        iM221 = (C0015.f6 + C0015.f6) ^ (-1754121);
                    }
                    break;
                case 1748888:
                    if ((C0015.f6 | C0016.f9 | 84) < 0) {
                        obj2 = "ۥۦ۠";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    } else {
                        C0016.f9 = 99;
                        str23 = "ۣۡۢ";
                        iM221 = C0015.m552(str23);
                    }
                    break;
                case 1748893:
                    videoView2.setRenderViewFactory(renderViewFactoryCreate);
                    videoView2.initRenderView();
                    livePlayActivity2.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O();
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                        iM221 = C0013.m152("ۥۣ۠");
                    } else {
                        str33 = "۟ۨ";
                        iM221 = C0014.m221(str33);
                    }
                    break;
                case 1749571:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0014.m239(f8short, 1320, 5, 2640), Integer.valueOf(i));
                    livePlayActivity2.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O();
                    O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3063O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO = true;
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        iM221 = C0014.m221("ۥ۠ۧ");
                    } else {
                        str29 = "ۣ۠ۧ";
                        iM221 = C0014.m221(str29);
                    }
                    break;
                case 1749572:
                    strM172 = C0013.m171(f8short, 1365, 33, 2459);
                    iM221 = C0013.m114() <= 0 ? C0013.m152("ۦۤ") : (C0015.f6 - C0016.f9) + 1753771;
                    break;
                case 1749578:
                    if (C0013.f2 + (C0015.f6 ^ (-8206)) <= 0) {
                        iM221 = C0016.m643("ۣۣ۟");
                    } else {
                        str30 = "ۧۤۧ";
                        iM221 = C0014.m221(str30);
                    }
                    break;
                case 1749601:
                    iM221 = (C0015.f6 * C0017.f10) + 2391738;
                    break;
                case 1749665:
                    new O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO(i, livePlayActivity2, C0017.m697(f8short, 1253, 9, 515)).show();
                    if (C0016.f9 + (C0013.f2 * 5267) >= 0) {
                        str28 = "ۨۦۡ";
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2;
                        renderViewFactory2 = renderViewFactoryCreate;
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                        renderViewFactoryCreate = renderViewFactory2;
                        iM221 = C0017.m657(str28);
                    } else {
                        iM221 = C0017.m657("ۣۥۦ");
                    }
                    break;
                case 1749672:
                    if (C0016.m649() >= 0) {
                        C0016.m649();
                        str5 = "ۡۦۥ";
                        iM221 = C0015.m552(str5);
                    } else {
                        iM221 = C0014.m221("ۦۦ۠");
                    }
                    break;
                case 1749698:
                    if (C0013.f2 + (C0014.f3 ^ (-5952)) >= 0) {
                        C0017.f10 = 94;
                        str16 = "ۡۡۡ";
                        iM221 = C0016.m643(str16);
                    } else {
                        iM221 = (C0017.f10 * C0015.f6) ^ (-618135);
                    }
                    break;
                case 1749729:
                    if (C0013.f2 * (C0016.f9 + 9321) >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("ۧۨۤ");
                    } else {
                        iM221 = C0014.m221("ۥۢ۟");
                    }
                    break;
                case 1749734:
                    dnsOverHttps = O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f1602O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    if (strM172.isEmpty()) {
                        dnsOverHttps2 = dnsOverHttps;
                        httpUrl5 = httpUrl3;
                        iM221 = C0013.f2 + C0013.f2 + 1749619;
                    } else {
                        str14 = "۠ۢۤ";
                        dnsOverHttps2 = dnsOverHttps;
                        iM221 = C0014.m221(str14);
                    }
                    break;
                case 1749757:
                case 1750656:
                case 1755407:
                case 1755467:
                    iM221 = (C0017.f10 | C0016.f9) + 1746783;
                    break;
                case 1749760:
                    if (C0016.m649() >= 0) {
                        C0016.f9 = 93;
                        iM221 = C0017.m657("ۣۨۦ");
                    } else {
                        iM221 = (C0014.f3 % C0017.f10) + 1750092;
                    }
                    break;
                case 1749793:
                    O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo(i);
                    if (C0016.f9 * (C0015.f6 | 2463) >= 0) {
                        C0013.f2 = 17;
                        iM221 = C0017.m657("۟ۦۦ");
                    } else {
                        iM221 = C0015.m552("ۨۨ۟");
                    }
                    break;
                case 1749822:
                    boolean z15 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1469O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    String strM628 = C0016.m627(f8short, 1316, 4, 1753);
                    z2 = !((Boolean) Hawk.get(strM628, Boolean.valueOf(z15))).booleanValue();
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM628, z2);
                    if (C0016.f9 <= 0) {
                        z7 = z2;
                        iM221 = C0013.m152("ۨۢۨ");
                    } else {
                        str18 = "ۢۨ۟";
                        z7 = z2;
                        iM221 = C0017.m657(str18);
                    }
                    break;
                case 1749849:
                    if ((C0013.f2 | (C0016.f9 ^ 7352)) >= 0) {
                        C0014.f3 = 80;
                        z8 = z7;
                        iM221 = C0017.m657("ۣۨۦ");
                    } else {
                        str3 = "ۥۨۥ";
                        z8 = z7;
                        iM221 = C0014.m221(str3);
                    }
                    break;
                case 1749852:
                    if (i3 < 2) {
                        if (C0015.f6 >= 0) {
                            C0014.m223();
                            iM221 = C0016.m643("ۣۧۧ");
                        } else {
                            str11 = "ۣۨۥ";
                            iM221 = C0017.m657(str11);
                        }
                    } else if (C0016.m649() >= 0) {
                    }
                    break;
                case 1749856:
                    if (i3 != 0) {
                        if (i3 != 1) {
                            if (i3 != 2) {
                                if (i3 == 3) {
                                    iM221 = (C0014.f3 + C0016.f9) ^ 1749422;
                                } else if (i3 == 4) {
                                    iM221 = C0017.f10 + C0015.f6 + 1750647;
                                } else if (i3 != 5) {
                                    if (C0013.f2 - (C0017.f10 * (-6746)) <= 0) {
                                        C0013.m114();
                                        iM221 = C0017.m657("ۡۢۢ");
                                    } else {
                                        str30 = "ۧ۟ۨ";
                                        iM221 = C0014.m221(str30);
                                    }
                                } else if ((C0015.f6 | C0016.f9 | 84) < 0) {
                                    C0016.f9 = 99;
                                    str23 = "ۣۡۢ";
                                    iM221 = C0015.m552(str23);
                                } else {
                                    obj2 = "ۥۦ۠";
                                    httpUrl = httpUrl3;
                                    httpUrl3 = httpUrl;
                                    iM221 = C0015.m552(obj2);
                                }
                            } else if (C0014.f3 <= 0) {
                                C0016.f9 = 1;
                                iM221 = C0016.m643("ۣۨ۠");
                            } else {
                                iM221 = (C0017.f10 * C0017.f10) + 1076649;
                            }
                        } else if (C0016.f9 - (C0013.f2 / 624) <= 0) {
                            C0014.m223();
                            str26 = "ۣ۠ۥ";
                            videoView = videoView2;
                            videoView2 = videoView;
                            iM221 = C0016.m643(str26);
                        } else {
                            iM221 = (C0016.f9 | C0014.f3) + 1750818;
                        }
                    } else if (C0013.f2 + C0013.f2 + 8220 > 0) {
                        C0015.f6 = 91;
                        str32 = "ۢۧۤ";
                        iM221 = C0013.m152(str32);
                    } else {
                        str21 = "ۧۡۦ";
                        iM221 = C0015.m552(str21);
                    }
                    break;
                case 1750534:
                    livePlayActivity = livePlayActivity2;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                    httpUrl = httpUrl3;
                    renderViewFactory = renderViewFactory3;
                    z = z6;
                    i2 = i3;
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        obj3 = "ۢۤۧ";
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                        httpUrl3 = httpUrl;
                        iM221 = C0017.m657(obj3);
                    } else {
                        iM221 = (C0016.f9 * C0015.f6) ^ (-2066762);
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        httpUrl3 = httpUrl;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    }
                    break;
                case 1750570:
                    if (C0014.f3 / (C0016.f9 ^ 8326) != 0) {
                        C0016.m649();
                        str22 = "۟ۥۤ";
                        iM221 = C0013.m152(str22);
                    } else {
                        iM221 = C0016.m643("ۧۧ");
                    }
                    break;
                case 1750598:
                    String strM173 = C0013.m171(f8short, 1486, 25, 615);
                    if (C0014.f3 / (C0014.f3 | (-7524)) != 0) {
                        C0016.f9 = 3;
                        str39 = strM173;
                        iM221 = C0016.m643("ۥۨۤ");
                    } else {
                        str39 = strM173;
                        iM221 = (C0014.f3 * C0017.f10) + 1292408;
                    }
                    break;
                case 1750624:
                    this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3052O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo, O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3053O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo, O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3054O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00, true, false);
                    if (C0015.f6 % (C0013.f2 | 3198) >= 0) {
                        iM221 = C0014.m221("ۧ۠ۥ");
                    } else {
                        obj2 = "ۣۧ";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    }
                    break;
                case 1750633:
                    iM221 = (C0013.f2 / C0014.f3) + 1746725;
                    break;
                case 1750663:
                    iM221 = C0013.m152("ۣۧۡ");
                    break;
                case 1750690:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0013.m171(f8short, 1325, 4, 3274), Integer.valueOf(i));
                    iM221 = C0017.m696() <= 0 ? C0016.m643("۠ۥۢ") : (C0016.f9 ^ C0017.f10) + 1750008;
                    break;
                case 1750693:
                    if (i == 0) {
                        iM221 = (C0015.f6 * C0017.f10) + 2386097;
                    } else if (i != 1) {
                        z8 = false;
                        if (C0014.f3 <= 0) {
                            C0013.f2 = 40;
                            iM221 = C0016.m643("ۨ۟ۤ");
                        } else {
                            iM221 = (C0013.f2 % C0014.f3) ^ (-1754127);
                        }
                    } else if (C0016.f9 * (C0016.f9 % 4212) <= 0) {
                        C0017.m696();
                        str11 = "ۤ۠ۧ";
                        iM221 = C0017.m657(str11);
                    } else {
                        iM221 = (C0016.f9 - C0016.f9) + 1752674;
                    }
                    break;
                case 1750695:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0016.m627(f8short, 1748, 4, 2232), Integer.valueOf(i));
                    O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = livePlayActivity2.f2976O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                    videoView = livePlayActivity2.f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.getClass();
                    if (i == 0) {
                        renderViewFactoryCreate = TextureRenderViewFactory.create();
                        if (C0016.f9 % (C0015.f6 % (-1527)) <= 0) {
                            C0013.m114();
                            videoView2 = videoView;
                            iM221 = C0014.m221("ۥۨ۟");
                        } else {
                            videoView2 = videoView;
                            iM221 = (C0014.f3 / C0015.f6) + 1748860;
                        }
                    } else {
                        str26 = "ۤۦۦ";
                        videoView2 = videoView;
                        iM221 = C0016.m643(str26);
                    }
                    break;
                case 1750720:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, true, true);
                    if (C0016.f9 + (C0016.f9 / (-3413)) <= 0) {
                        C0015.m553();
                        z2 = z7;
                        str18 = "ۢۨ۟";
                        z7 = z2;
                        iM221 = C0017.m657(str18);
                    } else {
                        iM221 = (C0016.f9 + C0015.f6) ^ (-1747663);
                    }
                    break;
                case 1750724:
                    if (C0017.f10 - (C0016.f9 ^ 3039) >= 0) {
                        C0017.f10 = 79;
                        iM221 = C0014.m221("ۣۧ۠");
                    } else {
                        iM221 = (C0013.f2 / C0017.f10) + 1746909;
                    }
                    break;
                case 1750780:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, C0013.m171(f8short, 1734, 8, 3254));
                    str22 = "۟ۥۤ";
                    iM221 = C0013.m152(str22);
                    break;
                case 1750786:
                    if (C0016.f9 > 0) {
                        C0017.m696();
                        iM221 = C0016.m643("ۨ۠ۧ");
                    } else {
                        iM221 = (C0013.f2 * C0014.f3) ^ (-1690811);
                    }
                    break;
                case 1750817:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, true, true);
                    iM221 = C0015.m553() >= 0 ? C0013.m152("ۡۤۦ") : C0015.m552("ۥۦۨ");
                    break;
                case 1751492:
                    iM221 = (C0015.f6 + C0017.f10) ^ 1755392;
                    break;
                case 1751496:
                    if ((C0017.f10 | (C0014.f3 - 6901)) >= 0) {
                        renderViewFactoryCreate = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2;
                        iM221 = C0017.m657("ۦۨۨ");
                    } else {
                        renderViewFactoryCreate = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2;
                        iM221 = (C0015.f6 % C0016.f9) + 1749226;
                    }
                    break;
                case 1751532:
                    z12 = z11;
                    iM221 = C0017.m657("ۨۦ۠");
                    break;
                case 1751560:
                    if (C0017.f10 - (C0017.f10 | (-7272)) <= 0) {
                        C0013.m114();
                        iM221 = C0014.m221("۠ۢۦ");
                    } else {
                        str25 = "۟ۨۨ";
                        iM221 = C0017.m657(str25);
                    }
                    break;
                case 1751561:
                    if (C0013.f2 + C0013.f2 + 8220 > 0) {
                        str21 = "ۧۡۦ";
                        iM221 = C0015.m552(str21);
                    } else {
                        C0015.f6 = 91;
                        str32 = "ۢۧۤ";
                        iM221 = C0013.m152(str32);
                    }
                    break;
                case 1751594:
                    HashMap map = new HashMap();
                    Boolean bool = Boolean.TRUE;
                    map.put(C0016.m627(f8short, 1663, 22, 2494), bool);
                    map.put(C0017.m697(f8short, 1685, 21, 741), bool);
                    QbSdk.initTbsSettings(map);
                    QbSdk.setTbsListener(new O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0(22));
                    if (!new File(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.f1341O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO).exists()) {
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(1, C0013.m171(f8short, 1706, 16, 2546));
                        str26 = "ۤۡۥ";
                        videoView = videoView2;
                        videoView2 = videoView;
                        iM221 = C0016.m643(str26);
                    } else {
                        str32 = "۠ۧۦ";
                        iM221 = C0013.m152(str32);
                    }
                    break;
                case 1751618:
                case 1753571:
                case 1755496:
                case 1755593:
                    iM221 = (C0016.f9 | C0016.f9) + 1746436;
                    break;
                case 1751620:
                    if (C0016.f9 - (C0013.f2 / 624) <= 0) {
                        C0014.m223();
                        str26 = "ۣ۠ۥ";
                        videoView = videoView2;
                        videoView2 = videoView;
                        iM221 = C0016.m643(str26);
                    } else {
                        iM221 = (C0016.f9 | C0014.f3) + 1750818;
                    }
                    break;
                case 1751649:
                    if ((C0014.f3 | (C0015.f6 ^ 5568)) >= 0) {
                        iM221 = C0014.m221("ۡۢ");
                    } else {
                        str23 = "ۧۢۦ";
                        iM221 = C0015.m552(str23);
                    }
                    break;
                case 1751653:
                    strM171 = str38;
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        str38 = strM171;
                        iM221 = C0014.m221("۟۠ۢ");
                    } else {
                        str38 = strM171;
                        iM221 = (C0016.f9 | C0016.f9) + 1751334;
                    }
                    break;
                case 1751683:
                    iM221 = (C0015.f6 ^ C0017.f10) ^ (-1750646);
                    break;
                case 1751684:
                    if (C0015.f6 * C0013.f2 * 9696 >= 0) {
                        C0015.f6 = 62;
                        str36 = "ۥ۟ۡ";
                        iM221 = C0017.m657(str36);
                    } else {
                        iM221 = (C0016.f9 % C0014.f3) + 1749414;
                    }
                    break;
                case 1751712:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0016.m627(f8short, 1592, 5, 3153), Integer.valueOf(i));
                    if (C0015.f6 - (C0014.f3 % (-7676)) < 0) {
                        str5 = "ۢۥۣ";
                        iM221 = C0015.m552(str5);
                    } else {
                        str33 = "ۦۥ";
                        iM221 = C0014.m221(str33);
                    }
                    break;
                case 1751716:
                    if (i == 1) {
                        o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = new O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o();
                        if (C0016.f9 % (C0015.f6 ^ (-4594)) <= 0) {
                            C0017.m696();
                            o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                            renderViewFactoryCreate = renderViewFactory3;
                            iM221 = C0016.m643("ۢۥ۠");
                        } else {
                            str28 = "ۣۤ۟";
                            renderViewFactory2 = renderViewFactory3;
                            o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                            renderViewFactoryCreate = renderViewFactory2;
                            iM221 = C0017.m657(str28);
                        }
                    } else {
                        renderViewFactoryCreate = renderViewFactory3;
                        if (C0017.m696() <= 0) {
                            C0015.f6 = 40;
                            iM221 = C0016.m643("۠ۦۤ");
                        } else {
                            iM221 = C0014.m221("ۡۨۤ");
                        }
                    }
                    break;
                case 1751743:
                case 1752673:
                case 1753632:
                    iM221 = (C0017.f10 - C0015.f6) + 1751142;
                    break;
                case 1751773:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0013.m171(f8short, 1329, 5, 2532), Integer.valueOf(i));
                    DnsOverHttps dnsOverHttps3 = O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f1602O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۡ۠۟");
                    } else {
                        str22 = "ۨ۟ۤ";
                        iM221 = C0013.m152(str22);
                    }
                    break;
                case 1751776:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(str38, Integer.valueOf(i));
                    QbSdk.forceSysWebView();
                    if (C0017.f10 % (C0014.f3 * (-18)) <= 0) {
                        C0013.f2 = 59;
                        iM221 = C0015.m552("ۣۨۨ");
                    } else {
                        iM221 = (C0014.f3 % C0013.f2) + 1750611;
                    }
                    break;
                case 1751777:
                    dnsOverHttps = dnsOverHttps2;
                    str14 = "۠ۢۤ";
                    dnsOverHttps2 = dnsOverHttps;
                    iM221 = C0014.m221(str14);
                    break;
                case 1752453:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0016.m627(f8short, 1597, 4, 1199), Integer.valueOf(i));
                    if (C0015.m553() >= 0) {
                        C0016.m649();
                        iM221 = C0013.m152("ۣ۟۠");
                    } else {
                        z4 = z9;
                        z5 = z10;
                        z9 = z4;
                        z10 = z5;
                        iM221 = C0017.m657("ۥ۟ۢ");
                    }
                    break;
                case 1752456:
                    if (C0015.m553() >= 0) {
                        iM221 = C0016.m643("۟ۤۢ");
                    } else {
                        obj3 = "ۧۧ۠";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0017.m657(obj3);
                    }
                    break;
                case 1752460:
                    strM171 = str38;
                    if (C0013.f2 / (C0015.f6 - 629) != 0) {
                        str38 = strM171;
                        iM221 = C0015.m552("ۦ۟ۥ");
                    } else {
                        str38 = strM171;
                        iM221 = (C0015.f6 ^ C0014.f3) + 1754010;
                    }
                    break;
                case 1752491:
                    strM627 = C0016.m627(f8short, 1334, 31, 1542);
                    if (C0016.m649() < 0) {
                        str9 = "ۡ۟۠";
                        strM172 = strM627;
                        iM221 = C0013.m152(str9);
                    } else {
                        strM172 = strM627;
                        iM221 = C0016.m643("ۧۥ۠");
                    }
                    break;
                case 1752492:
                    if (C0015.f6 % (C0017.f10 + 9161) >= 0) {
                        C0016.f9 = 91;
                        iM221 = C0015.m552("ۥۤۨ");
                    } else {
                        iM221 = (C0015.f6 / C0013.f2) ^ 1747834;
                    }
                    break;
                case 1752523:
                    videoView = videoView2;
                    str26 = "ۤۦۦ";
                    videoView2 = videoView;
                    iM221 = C0016.m643(str26);
                    break;
                case 1752546:
                    if (i == 0) {
                        iM221 = (C0014.f3 / C0013.f2) + 1746944;
                    } else if (i == 1) {
                        str26 = "ۣ۟۠";
                        videoView = videoView2;
                        videoView2 = videoView;
                        iM221 = C0016.m643(str26);
                    } else if (i != 2) {
                        z10 = false;
                        iM221 = C0014.m221("ۨۤۧ");
                    } else if (C0013.f2 >= 0) {
                        C0015.f6 = 30;
                        iM221 = C0013.m152("ۡۧ۠");
                    } else {
                        str24 = "ۨۥ۠";
                        iM221 = C0015.m552(str24);
                    }
                    break;
                case 1752554:
                    if (C0013.f2 - (C0016.f9 | (-8358)) <= 0) {
                        C0015.f6 = 47;
                    } else {
                        iM221 = (C0014.f3 % C0017.f10) ^ 1748178;
                    }
                    break;
                case 1752578:
                    iM221 = C0016.m643("ۦۨۨ");
                    break;
                case 1752617:
                    if (C0015.f6 / (C0016.f9 | (-9305)) == 0) {
                        C0013.m114();
                        iM221 = C0013.m152("ۣۥۨ");
                    } else {
                        iM221 = (C0017.f10 % C0015.f6) + 1746805;
                    }
                    break;
                case 1752644:
                    new O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO(i, livePlayActivity2, C0014.m239(f8short, 1262, 12, 585)).show();
                    if (C0016.f9 - (C0017.f10 / 1021) > 0) {
                        str = "۠ۢۦ";
                        iM221 = C0015.m552(str);
                    } else {
                        C0013.f2 = 46;
                        iM221 = C0017.m657("۠ۦ");
                    }
                    break;
                case 1752670:
                    iM221 = C0015.f6 + (C0016.f9 | 3851) <= 0 ? C0014.m221("ۥۦ۟") : (C0015.f6 - C0015.f6) + 1755593;
                    break;
                case 1752671:
                    if (i == 0) {
                        if (C0013.f2 + (C0014.f3 ^ (-5952)) >= 0) {
                            C0017.f10 = 94;
                            str16 = "ۡۡۡ";
                            iM221 = C0016.m643(str16);
                        } else {
                            iM221 = (C0017.f10 * C0015.f6) ^ (-618135);
                        }
                    } else if (i == 1) {
                        if (C0016.f9 * (C0014.f3 + 3575) <= 0) {
                            str8 = "ۨۡۤ";
                            iM221 = C0017.m657(str8);
                        } else {
                            str24 = "ۥۡۢ";
                            iM221 = C0015.m552(str24);
                        }
                    } else if (i == 2) {
                        iM221 = (C0016.f9 % C0016.f9) + 1752644;
                    } else if (i == 3) {
                        if (C0014.f3 <= 0) {
                            C0014.m223();
                            str8 = "۠ۤۢ";
                            iM221 = C0017.m657(str8);
                        } else {
                            iM221 = (C0013.f2 - C0016.f9) + 1750501;
                        }
                    } else if (i == 4) {
                        if ((C0014.f3 | (C0015.f6 ^ 5568)) >= 0) {
                            iM221 = C0014.m221("ۡۢ");
                        } else {
                            str23 = "ۧۢۦ";
                            iM221 = C0015.m552(str23);
                        }
                    } else if ((C0014.f3 | (C0016.f9 % (-6888))) > 0) {
                        iM221 = C0016.m643("ۧۥ۠");
                    } else {
                        C0017.m696();
                        str19 = "۠۟ۥ";
                        iM221 = C0017.m657(str19);
                    }
                    break;
                case 1752674:
                    boolean z16 = !O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O00000OOoOOO00O00o0ooooooooO000ooooO0000();
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0014.m239(f8short, 1300, 7, 1113), Boolean.valueOf(z16));
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, C0013.m171(f8short, 1307, 9, 861));
                    str34 = "ۢۢۨ";
                    z3 = z16;
                    z8 = z3;
                    iM221 = C0013.m152(str34);
                    break;
                case 1752679:
                    strM171 = C0013.m171(f8short, 1613, 4, 386);
                    if (i == 0) {
                        if (C0017.f10 <= 0) {
                            C0016.m649();
                            str38 = strM171;
                            iM221 = C0014.m221("۟۠ۢ");
                        } else {
                            str38 = strM171;
                            iM221 = (C0016.f9 | C0016.f9) + 1751334;
                        }
                    } else if (i == 1) {
                        if (C0013.f2 / (C0014.f3 % 8509) != 0) {
                            C0017.m696();
                            str30 = "ۦۤۥ";
                            str38 = strM171;
                            iM221 = C0014.m221(str30);
                        } else {
                            str38 = strM171;
                            iM221 = C0015.m552("ۣۤ");
                        }
                    } else if (i != 2) {
                        str = "ۥۦ۟";
                        str38 = strM171;
                        iM221 = C0015.m552(str);
                    } else if (C0013.f2 / (C0015.f6 - 629) != 0) {
                        str38 = strM171;
                        iM221 = C0015.m552("ۦ۟ۥ");
                    } else {
                        str38 = strM171;
                        iM221 = (C0015.f6 ^ C0014.f3) + 1754010;
                    }
                    break;
                case 1752732:
                    if ((C0017.f10 | (C0015.f6 + 9264)) <= 0) {
                        C0017.m696();
                        str17 = "ۢۢ۠";
                        iM221 = C0015.m552(str17);
                    } else {
                        iM221 = (C0015.f6 * C0014.f3) + 2184167;
                    }
                    break;
                case 1752734:
                    if (C0013.f2 + (C0014.f3 - 2941) >= 0) {
                        iM221 = C0015.m552("ۤۡۨ");
                    } else {
                        obj2 = "۟ۦۦ";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    }
                    break;
                case 1752736:
                    iM221 = C0016.f9 <= 0 ? C0014.m221("ۣۣۢ") : (C0017.f10 % C0013.f2) + 1747653;
                    break;
                case 1752737:
                    iM221 = C0016.f9 + C0016.f9 + 1747852;
                    break;
                case 1752738:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, z8, false);
                    if (C0016.f9 <= 0) {
                        C0014.m223();
                        iM221 = C0014.m221("۟ۨ");
                    } else {
                        iM221 = C0016.m643("ۢ۠۟");
                    }
                    break;
                case 1752741:
                    iM221 = (C0016.f9 / C0013.f2) + 1755408;
                    break;
                case 1753416:
                    iM221 = C0017.m657("ۣۡ۠");
                    break;
                case 1753482:
                    iM221 = C0016.f9 <= 0 ? C0015.m552("ۣۣۧ") : (C0017.f10 | C0014.f3) ^ 1751413;
                    break;
                case 1753512:
                    str26 = "ۣ۟۠";
                    videoView = videoView2;
                    videoView2 = videoView;
                    iM221 = C0016.m643(str26);
                    break;
                case 1753515:
                    if (C0015.f6 * (C0016.f9 * 6552) <= 0) {
                    }
                    break;
                case 1753516:
                    if (C0017.f10 - (C0013.f2 % 3578) > 0) {
                        C0013.f2 = 4;
                        str37 = "ۡۨۧ";
                        iM221 = C0015.m552(str37);
                    } else {
                        iM221 = (C0015.f6 ^ C0016.f9) + 1755328;
                    }
                    break;
                case 1753539:
                    iM221 = (C0014.f3 + C0016.f9) ^ 1749422;
                    break;
                case 1753634:
                    iM221 = (C0016.f9 % C0016.f9) + 1752644;
                    break;
                case 1753635:
                    if (i3 != 6) {
                        iM221 = C0016.f9 <= 0 ? C0014.m221("ۣ۟۠") : (C0015.f6 ^ C0013.f2) + 1750065;
                    } else if ((C0017.f10 | (C0015.f6 + 9264)) <= 0) {
                        C0017.m696();
                        str17 = "ۢۢ۠";
                        iM221 = C0015.m552(str17);
                    } else {
                        iM221 = (C0015.f6 * C0014.f3) + 2184167;
                    }
                    break;
                case 1753669:
                    iM221 = C0013.f2 + C0013.f2 + 1753398;
                    break;
                case 1753696:
                    if (C0015.f6 + (C0015.f6 * 9870) < 0) {
                        C0015.m553();
                        str31 = "۟ۢۢ";
                        iM221 = C0017.m657(str31);
                    } else {
                        iM221 = (C0013.f2 % C0016.f9) + 1747244;
                    }
                    break;
                case 1753700:
                    livePlayActivity2.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o(-1, C0013.m171(f8short, 1617, 23, 1814));
                    if (C0015.m553() >= 0) {
                        str3 = "۟۠ۦ";
                        iM221 = C0014.m221(str3);
                    } else {
                        iM221 = (C0015.f6 * C0013.f2) + 1448132;
                    }
                    break;
                case 1753702:
                    z11 = false;
                    iM221 = (C0013.f2 * C0017.f10) + 2075006;
                    break;
                case 1754375:
                    iM221 = C0015.f6 - (C0015.f6 ^ (-8834)) >= 0 ? C0017.m657("ۦۢۤ") : (C0016.f9 / C0013.f2) + 1746967;
                    break;
                case 1754376:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2;
                    if (C0016.f9 <= 0) {
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                        obj2 = "ۤۢۨ";
                        httpUrl = httpUrl3;
                        httpUrl3 = httpUrl;
                        iM221 = C0015.m552(obj2);
                    } else {
                        C0016.m649();
                        str7 = "ۤۨ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                        iM221 = C0016.m643(str7);
                    }
                    break;
                case 1754378:
                    if (C0015.f6 < 0) {
                        C0014.f3 = 41;
                        iM221 = C0014.m221("ۣۡۧ");
                    } else {
                        str16 = "ۧۡۢ";
                        iM221 = C0016.m643(str16);
                    }
                    break;
                case 1754381:
                    strM172 = C0013.m171(f8short, 1454, 32, 2560);
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        iM221 = C0014.m221("۠۟ۤ");
                    } else {
                        str15 = "ۢ۟ۧ";
                        iM221 = C0017.m657(str15);
                    }
                    break;
                case 1754384:
                    str20 = "۟ۢ۠";
                    iM221 = C0016.m643(str20);
                    break;
                case 1754412:
                    if (C0013.f2 < 0) {
                        str25 = "ۦ۟ۧ";
                        iM221 = C0017.m657(str25);
                    } else {
                        iM221 = C0014.m221("ۢ۟ۡ");
                    }
                    break;
                case 1754440:
                    if (i < 2) {
                        str13 = "ۣۨۦ";
                        iM221 = C0014.m221(str13);
                    } else if (C0013.f2 >= 0) {
                        C0013.f2 = 57;
                        iM221 = C0015.m552("ۧۧ۟");
                    } else {
                        str29 = "ۥۦۨ";
                        iM221 = C0014.m221(str29);
                    }
                    break;
                case 1754444:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0014.m239(f8short, 1511, 11, 3139), Integer.valueOf(i));
                    if (i == 1) {
                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, C0013.m171(f8short, 1522, 37, 570));
                        if (C0016.f9 * (C0017.f10 ^ (-4957)) >= 0) {
                            C0013.f2 = 25;
                            iM221 = C0016.m643("ۧۤۢ");
                        } else {
                            str8 = "ۡۢۥ";
                            iM221 = C0017.m657(str8);
                        }
                    } else if (C0017.f10 <= 0) {
                    }
                    break;
                case 1754446:
                    if (C0016.f9 / (C0015.f6 ^ 5708) == 0) {
                        C0016.m649();
                        iM221 = C0014.m221("۠۟ۢ");
                    } else {
                        iM221 = C0013.m152("ۥ۠ۦ");
                    }
                    break;
                case 1754475:
                    new O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO(i, livePlayActivity2, C0016.m627(f8short, 1243, 10, 1702)).show();
                    if (C0014.f3 + (C0017.f10 / (-5701)) <= 0) {
                        C0014.f3 = 46;
                        iM221 = C0016.m643("ۣۤ۟");
                    } else {
                        iM221 = (C0017.f10 ^ C0015.f6) ^ (-1747860);
                    }
                    break;
                case 1754503:
                    if (C0013.f2 >= 0) {
                        str4 = "ۥۡۧ";
                        iM221 = C0016.m643(str4);
                    } else {
                        iM221 = (C0014.f3 ^ C0013.f2) ^ (-1752540);
                    }
                    break;
                case 1754508:
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 91;
                        iM221 = C0015.m552("ۦۤۧ");
                    } else {
                        iM221 = (C0013.f2 + C0014.f3) ^ 1746827;
                    }
                    break;
                case 1754532:
                    if (C0013.f2 - (C0014.f3 * (-9205)) <= 0) {
                        C0014.m223();
                        strM239 = strM172;
                        str9 = "۟ۨۢ";
                        strM627 = strM239;
                        strM172 = strM627;
                        iM221 = C0013.m152(str9);
                    } else {
                        iM221 = C0015.m552("۟۟۟");
                    }
                    break;
                case 1754533:
                    if (C0017.f10 % (C0013.f2 * 6731) <= 0) {
                        iM221 = C0016.m643("ۡۢۥ");
                    } else {
                        str31 = "ۤ۟ۦ";
                        iM221 = C0017.m657(str31);
                    }
                    break;
                case 1754537:
                    z = true;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    i2 = f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                    int i4 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                    livePlayActivity = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    renderViewFactory = null;
                    httpUrl = null;
                    if (i4 != 1) {
                        if (i4 != 6) {
                            if (i4 != 8) {
                                iM221 = (C0014.f3 * C0014.f3) + 1438405;
                                livePlayActivity2 = livePlayActivity;
                                o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                                httpUrl3 = null;
                                renderViewFactory3 = null;
                                z6 = true;
                                i3 = i2;
                            } else {
                                if (C0016.f9 <= 0) {
                                    C0017.m696();
                                    livePlayActivity2 = livePlayActivity;
                                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                                    obj2 = "ۧۦۨ";
                                    renderViewFactory3 = renderViewFactory;
                                    z6 = z;
                                    i3 = i2;
                                } else {
                                    livePlayActivity2 = livePlayActivity;
                                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                                    obj2 = "ۡۦۡ";
                                    renderViewFactory3 = renderViewFactory;
                                    z6 = z;
                                    i3 = i2;
                                }
                                httpUrl3 = httpUrl;
                                iM221 = C0015.m552(obj2);
                            }
                        } else if (C0013.f2 >= 0) {
                            C0014.m223();
                            livePlayActivity2 = livePlayActivity;
                            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                            obj3 = "ۢۤۧ";
                            renderViewFactory3 = renderViewFactory;
                            z6 = z;
                            i3 = i2;
                            httpUrl3 = httpUrl;
                            iM221 = C0017.m657(obj3);
                        } else {
                            iM221 = (C0016.f9 * C0015.f6) ^ (-2066762);
                            livePlayActivity2 = livePlayActivity;
                            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                            httpUrl3 = httpUrl;
                            renderViewFactory3 = renderViewFactory;
                            z6 = z;
                            i3 = i2;
                        }
                    } else if (C0014.f3 - (C0016.f9 - 8323) <= 0) {
                        C0014.f3 = 90;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        obj = "ۦۣۤ";
                        httpUrl3 = httpUrl;
                        livePlayActivity2 = livePlayActivity;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                        iM221 = C0013.m152(obj);
                    } else {
                        iM221 = (C0017.f10 % C0016.f9) ^ 1753944;
                        livePlayActivity2 = livePlayActivity;
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        httpUrl3 = httpUrl;
                        renderViewFactory3 = renderViewFactory;
                        z6 = z;
                        i3 = i2;
                    }
                    break;
                case 1754562:
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        iM221 = C0017.m657("ۤۤۥ");
                    } else {
                        iM221 = (C0016.f9 / C0015.f6) + 1751617;
                    }
                    break;
                case 1754592:
                    iM221 = (C0014.f3 / C0013.f2) + 1746944;
                    break;
                case 1754595:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0014.m239(f8short, 1605, 8, 2303), Integer.valueOf(i));
                    if (C0015.f6 + (C0013.f2 * 9362) >= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("۠ۡ");
                    } else {
                        iM221 = (C0016.f9 / C0015.f6) ^ 1754375;
                    }
                    break;
                case 1754625:
                    str11 = "ۨۥۨ";
                    iM221 = C0017.m657(str11);
                    break;
                case 1754627:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0017.m697(f8short, 1756, 4, 2076), Integer.valueOf(i));
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 15;
                        iM221 = C0016.m643("ۣ۠ۡ");
                    } else {
                        str35 = "ۧۨۥ";
                        iM221 = C0016.m643(str35);
                    }
                    break;
                case 1754630:
                    if (C0013.f2 >= 0) {
                        C0013.f2 = 57;
                        iM221 = C0015.m552("ۧۧ۟");
                    } else {
                        str29 = "ۥۦۨ";
                        iM221 = C0014.m221(str29);
                    }
                    break;
                case 1754631:
                    strM172 = str39;
                    iM221 = (C0014.f3 + C0017.f10) ^ 1750926;
                    break;
                case 1754632:
                    iM221 = C0014.m221("ۥۧۡ");
                    break;
                case 1754660:
                    iM221 = C0017.f10 <= 0 ? C0016.m643("ۤۢۨ") : (C0015.f6 + C0015.f6) ^ (-1754956);
                    break;
                case 1755341:
                    switch (i) {
                        case 1:
                            iM221 = (C0015.f6 ^ C0017.f10) ^ (-1750646);
                            break;
                        case 2:
                            if (C0017.m696() > 0) {
                            }
                            break;
                        case 3:
                            if (C0014.m223() > 0) {
                                iM221 = (C0013.f2 * C0015.f6) - 249029;
                            } else {
                                C0015.m553();
                                str14 = "ۡۧۡ";
                                dnsOverHttps = dnsOverHttps2;
                                dnsOverHttps2 = dnsOverHttps;
                                iM221 = C0014.m221(str14);
                            }
                            break;
                        case 4:
                            str11 = "ۨۥۨ";
                            iM221 = C0017.m657(str11);
                            break;
                        case 5:
                            if (C0013.f2 < 0) {
                                iM221 = C0014.m221("ۢ۟ۡ");
                            } else {
                                str25 = "ۦ۟ۧ";
                                iM221 = C0017.m657(str25);
                            }
                            break;
                        case 6:
                            if (C0016.f9 / (C0015.f6 ^ 5708) == 0) {
                                iM221 = C0013.m152("ۥ۠ۦ");
                            } else {
                                C0016.m649();
                                iM221 = C0014.m221("۠۟ۢ");
                            }
                            break;
                        default:
                            iM221 = (C0013.f2 / C0014.f3) + 1746725;
                            break;
                    }
                    break;
                case 1755374:
                    if (C0013.f2 % (C0016.f9 % (-6230)) >= 0) {
                        C0014.f3 = 29;
                        iM221 = C0016.m643("ۢۨۦ");
                    } else {
                        iM221 = (C0015.f6 % C0016.f9) + 1752886;
                    }
                    break;
                case 1755399:
                    iM221 = C0015.m552("ۣۣ۠");
                    break;
                case 1755402:
                    strM171 = str38;
                    if (C0013.f2 / (C0014.f3 % 8509) != 0) {
                        C0017.m696();
                        str30 = "ۦۤۥ";
                        str38 = strM171;
                        iM221 = C0014.m221(str30);
                    } else {
                        str38 = strM171;
                        iM221 = C0015.m552("ۣۤ");
                    }
                    break;
                case 1755403:
                    new O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO(i, livePlayActivity2, C0013.m171(f8short, 1274, 11, 2816)).show();
                    str13 = "ۦ۟ۡ";
                    iM221 = C0014.m221(str13);
                    break;
                case 1755430:
                    if (C0013.f2 >= 0) {
                        C0017.m696();
                        iM221 = C0017.m657("ۦۦ۠");
                    } else {
                        iM221 = (C0015.f6 / C0013.f2) ^ 1755497;
                    }
                    break;
                case 1755438:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0013.m171(f8short, 1742, 6, 2454), Integer.valueOf(i));
                    livePlayActivity2.f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.release();
                    livePlayActivity2.f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.start();
                    iM221 = (C0016.f9 / C0017.f10) + 1754632;
                    break;
                case 1755466:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, true, true);
                    if (C0013.f2 + (C0016.f9 / 1363) >= 0) {
                        C0016.m649();
                        iM221 = C0014.m221("ۤۤۡ");
                    } else {
                        iM221 = (C0017.f10 % C0013.f2) + 1747805;
                    }
                    break;
                case 1755469:
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 1;
                        iM221 = C0016.m643("ۣۨ۠");
                    } else {
                        iM221 = (C0017.f10 * C0017.f10) + 1076649;
                    }
                    break;
                case 1755492:
                    if (C0015.f6 * (C0013.f2 / 1041) != 0) {
                        C0015.f6 = 32;
                        httpUrl5 = httpUrl4;
                        iM221 = C0013.m152("ۧۧۧ");
                    } else {
                        str2 = "۟ۦۨ";
                        httpUrl2 = httpUrl4;
                        httpUrl5 = httpUrl2;
                        iM221 = C0017.m657(str2);
                    }
                    break;
                case 1755499:
                    if (C0017.m696() <= 0) {
                        C0016.f9 = 87;
                        iM221 = C0016.m643("۠ۢ۠");
                    } else {
                        str18 = "ۢۥ۠";
                        iM221 = C0017.m657(str18);
                    }
                    break;
                case 1755523:
                    boolean z17 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1490O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo;
                    String strM174 = C0013.m171(f8short, 1559, 4, 1328);
                    z10 = !((Boolean) Hawk.get(strM174, Boolean.valueOf(z17))).booleanValue();
                    O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0(strM174, z10);
                    if ((C0017.f10 ^ (C0013.f2 / 5894)) <= 0) {
                        C0017.m696();
                        iM221 = C0016.m643("ۣۢۨ");
                    } else {
                        iM221 = (C0013.f2 ^ C0015.f6) ^ 1756040;
                    }
                    break;
                case 1755531:
                    strM239 = C0014.m239(f8short, 1398, 28, 2482);
                    if (C0016.f9 <= 0) {
                        C0016.f9 = 21;
                        strM172 = strM239;
                        iM221 = C0016.m643("ۨ۠ۦ");
                    } else {
                        str9 = "۟ۨۢ";
                        strM627 = strM239;
                        strM172 = strM627;
                        iM221 = C0013.m152(str9);
                    }
                    break;
                case 1755554:
                    IjkMediaPlayer.toggleDotPort(z12);
                    iM221 = C0017.f10 - (C0015.f6 * (-5321)) >= 0 ? C0014.m221("ۢۡ۟") : (C0015.f6 ^ C0017.f10) + 1754584;
                    break;
                case 1755555:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i, true, true);
                    if (C0014.f3 / (C0017.f10 * 6054) != 0) {
                        C0015.f6 = 97;
                        iM221 = C0014.m221("ۣۢۢ");
                    } else {
                        iM221 = (C0013.f2 | C0014.f3) + 1750249;
                    }
                    break;
                case 1755558:
                    if (C0013.f2 >= 0) {
                        C0015.f6 = 30;
                        iM221 = C0013.m152("ۡۧ۠");
                    } else {
                        str24 = "ۨۥ۠";
                        iM221 = C0015.m552(str24);
                    }
                    break;
                case 1755615:
                    O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o();
                    iM221 = C0016.f9 + (C0017.f10 + 1592) <= 0 ? C0016.m643("ۣۣۤ") : C0015.m552("ۤۢ۠");
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:144:0x00cf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:148:0x00c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:167:0x00f8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:169:0x00eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x01bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x01b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:185:0x02ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:187:0x02a4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000e. Please report as an issue. */
    public final void O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000() {
        O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
        String str;
        int i;
        String str2;
        String str3;
        String str4;
        CustomRecyclerView customRecyclerView;
        String str5;
        ArrayList arrayList;
        String str6;
        O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = null;
        CustomRecyclerView customRecyclerView2 = null;
        ArrayList arrayList2 = null;
        int i2 = 0;
        int iM152 = C0013.m152("ۧۦۧ");
        int i3 = 0;
        while (true) {
            switch (iM152) {
                case 56382:
                    if (!arrayList2.isEmpty()) {
                        iM152 = C0017.m657("ۢۨ۟");
                    } else if (C0016.f9 <= 0) {
                        C0013.f2 = 17;
                        iM152 = C0014.m221("ۣ۟۟");
                    } else {
                        iM152 = C0013.m152("ۣۨۡ");
                    }
                    break;
                case 56452:
                    if (i3 < arrayList2.size()) {
                        if (C0016.f9 - (C0017.f10 % (-3200)) >= 0) {
                            C0016.m649();
                            iM152 = C0013.m152("۟۟ۤ");
                        } else {
                            iM152 = (C0017.f10 ^ C0016.f9) ^ 1748006;
                        }
                    } else if (C0016.f9 <= 0) {
                        C0013.f2 = 17;
                        iM152 = C0014.m221("ۣ۟۟");
                    } else {
                        iM152 = C0013.m152("ۣۨۡ");
                    }
                    break;
                case 56507:
                    if (customRecyclerView2 != null) {
                        if (C0015.f6 * C0015.f6 * (-199) >= 0) {
                            C0015.m553();
                            iM152 = C0017.m657("ۢۨ۟");
                        } else {
                            iM152 = (C0017.f10 % C0013.f2) + 1750630;
                        }
                    } else if (C0016.f9 <= 0) {
                        C0013.f2 = 17;
                        iM152 = C0014.m221("ۣ۟۟");
                    } else {
                        iM152 = C0013.m152("ۣۨۡ");
                    }
                    break;
                case 1746692:
                    if (C0014.m223() <= 0) {
                        str4 = "ۣۤ۟";
                        customRecyclerView = customRecyclerView2;
                        customRecyclerView2 = customRecyclerView;
                        iM152 = C0015.m552(str4);
                    } else {
                        iM152 = (C0017.f10 ^ C0017.f10) + 1748613;
                    }
                    break;
                case 1746718:
                    customRecyclerView2.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(i3);
                    if (C0017.f10 + (C0015.f6 / (-2254)) <= 0) {
                        C0014.m223();
                        iM152 = C0013.m152("ۨۤۥ");
                    } else {
                        iM152 = C0014.m221("ۧۥۨ");
                    }
                    break;
                case 1746757:
                    this.f3296O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o = new O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000(this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    str2 = "ۡۤۨ";
                    iM152 = C0015.m552(str2);
                    break;
                case 1746820:
                    str3 = "۟۟ۤ";
                    i3 = i2;
                    iM152 = C0015.m552(str3);
                    break;
                case 1746940:
                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = this.f3296O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                        iM152 = C0016.m643("۟ۧۨ");
                    } else {
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                        iM152 = C0013.m152("ۤ۟ۨ");
                    }
                    break;
                case 1746944:
                    if ((C0017.f10 ^ (C0014.f3 | (-7934))) >= 0) {
                        C0014.m223();
                        str5 = "ۢۨۨ";
                        arrayList = arrayList2;
                        arrayList2 = arrayList;
                        iM152 = C0013.m152(str5);
                    } else {
                        iM152 = (C0013.f2 | C0017.f10) + 1747847;
                    }
                    break;
                case 1746971:
                case 1748613:
                    if (C0013.m114() <= 0) {
                        C0013.m114();
                        iM152 = C0015.m552("ۦۧ۟");
                    } else {
                        iM152 = (C0013.f2 / C0016.f9) ^ 56452;
                    }
                    break;
                case 1747653:
                    iM152 = C0017.f10 + C0017.f10 + 1746134;
                    break;
                case 1747710:
                    customRecyclerView = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3164O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                    str4 = "ۦۡ";
                    customRecyclerView2 = customRecyclerView;
                    iM152 = C0015.m552(str4);
                    break;
                case 1747776:
                case 1749663:
                    if (C0016.f9 <= 0) {
                        C0013.f2 = 17;
                        iM152 = C0014.m221("ۣ۟۟");
                    } else {
                        iM152 = C0013.m152("ۣۨۡ");
                    }
                    break;
                case 1748649:
                    if (!((AddressItem) arrayList2.get(i3)).isSelected()) {
                        if (C0016.f9 + (C0014.f3 * (-4286)) >= 0) {
                            C0016.f9 = 10;
                            iM152 = C0013.m152("ۢۥۦ");
                        } else {
                            iM152 = (C0016.f9 + C0017.f10) ^ 1749584;
                        }
                    } else if (C0017.f10 > 0) {
                        str3 = "۟۠۟";
                        iM152 = C0015.m552(str3);
                    } else {
                        i = i2;
                        str6 = "ۣ۟ۨ";
                        i2 = i;
                        iM152 = C0017.m657(str6);
                    }
                    break;
                case 1748773:
                    this.f3296O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o.show();
                    if (C0015.f6 >= 0) {
                        C0016.m649();
                        iM152 = C0017.m657("۠ۡ۟");
                    } else {
                        str6 = "۟ۧۤ";
                        iM152 = C0017.m657(str6);
                    }
                    break;
                case 1749668:
                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3157O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setText("");
                    if (C0016.f9 <= 0) {
                        C0017.m696();
                        iM152 = C0014.m221("ۣۣۧ");
                    } else {
                        iM152 = (C0014.f3 % C0014.f3) ^ 1755497;
                    }
                    break;
                case 1749849:
                    if (C0013.f2 >= 0) {
                        C0015.m553();
                        iM152 = C0015.m552("۟ۨۤ");
                    } else {
                        iM152 = (C0017.f10 | C0013.f2) ^ (-1753815);
                    }
                    break;
                case 1750663:
                    arrayList = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3160O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    str5 = "ۢ۠";
                    arrayList2 = arrayList;
                    iM152 = C0013.m152(str5);
                    break;
                case 1750719:
                    i = i3 + 1;
                    if (C0014.m223() > 0) {
                        str6 = "ۣ۟ۨ";
                        i2 = i;
                        iM152 = C0017.m657(str6);
                    } else {
                        str = "ۢۢۤ";
                        i2 = i;
                        iM152 = C0015.m552(str);
                    }
                    break;
                case 1750783:
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        str3 = "ۣۧ۟";
                        iM152 = C0015.m552(str3);
                    } else {
                        iM152 = C0014.m221("ۧۦۧ");
                    }
                    break;
                case 1751501:
                    if (o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3163O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.f3026O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo != 1) {
                        if ((C0016.f9 ^ (C0017.f10 % (-4141))) <= 0) {
                            C0015.f6 = 72;
                            iM152 = C0013.m152("۟ۡۧ");
                        } else {
                            iM152 = (C0016.f9 | C0017.f10) + 1748709;
                        }
                    } else if ((C0017.f10 ^ (C0014.f3 | (-7934))) >= 0) {
                        C0014.m223();
                        str5 = "ۢۨۨ";
                        arrayList = arrayList2;
                        arrayList2 = arrayList;
                        iM152 = C0013.m152(str5);
                    } else {
                        iM152 = (C0013.f2 | C0017.f10) + 1747847;
                    }
                    break;
                case 1751616:
                    if (C0016.f9 + (C0014.f3 * (-4286)) >= 0) {
                        C0016.f9 = 10;
                        iM152 = C0013.m152("ۢۥۦ");
                    } else {
                        iM152 = (C0016.f9 + C0017.f10) ^ 1749584;
                    }
                    break;
                case 1753694:
                    if (C0014.f3 <= 0) {
                        iM152 = C0014.m221("۠۟ۤ");
                        i3 = 0;
                    } else {
                        str = "ۤۨ";
                        i = i2;
                        i3 = 0;
                        i2 = i;
                        iM152 = C0015.m552(str);
                    }
                    break;
                case 1754570:
                    customRecyclerView2.setSelection(i3);
                    if ((C0017.f10 ^ (C0014.f3 | (-4656))) >= 0) {
                        C0015.m553();
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001;
                        o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001 = o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                        iM152 = C0013.m152("ۤ۟ۨ");
                    } else {
                        iM152 = (C0016.f9 - C0013.f2) + 1746817;
                    }
                    break;
                case 1754600:
                    if (this.f3296O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o == null) {
                        if (C0017.m696() <= 0) {
                            C0014.m223();
                            iM152 = C0015.m552("ۣۣ۠");
                        } else {
                            iM152 = C0013.m152("۟ۡۧ");
                        }
                    } else if ((C0015.f6 ^ (C0014.f3 / (-7518))) >= 0) {
                        C0016.f9 = 33;
                        str2 = "ۧۤۤ";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = (C0013.f2 / C0013.f2) + 1748772;
                    }
                    break;
                case 1755402:
                    break;
                case 1755497:
                    o0000O00o00ooooOOoOo0oOo00o0o0o00oO0o001.f3158O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setText("");
                    if (C0015.m553() >= 0) {
                        C0016.f9 = 86;
                        iM152 = C0015.m552("ۢۢ۟");
                    } else {
                        iM152 = (C0017.f10 * C0013.f2) + 2071184;
                    }
                    break;
                case 1755590:
                    if ((C0015.f6 ^ (C0014.f3 / (-7518))) >= 0) {
                        C0016.f9 = 33;
                        str2 = "ۧۤۤ";
                        iM152 = C0015.m552(str2);
                    } else {
                        iM152 = (C0013.f2 / C0013.f2) + 1748772;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:182:0x0361 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0359 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:212:0x02af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x02a2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:219:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:223:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x03b9  */
    /* JADX WARN: Code duplicated, block: B:97:0x03ca  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0026. Please report as an issue. */
    public final void O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo() {
        TextView textView;
        StringBuilder sb;
        TextView textView2;
        String str;
        String str2;
        String strM239;
        String str3;
        WifiInfo connectionInfo;
        String str4;
        String ssid;
        TextView textView3;
        Object obj;
        String str5;
        String str6;
        String str7;
        String str8;
        String strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
        LivePlayActivity livePlayActivity = null;
        TextView textView4 = null;
        TextView textView5 = null;
        StringBuilder sb2 = null;
        StringBuilder sb3 = null;
        TextView textView6 = null;
        TextView textView7 = null;
        String str9 = null;
        WifiInfo wifiInfo = null;
        String str10 = null;
        String str11 = null;
        String strM627 = null;
        TextView textView8 = null;
        TextView textView9 = null;
        StringBuilder sb4 = null;
        int iM657 = C0017.m657("ۢۦۢ");
        String str12 = null;
        StringBuilder sb5 = null;
        O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = null;
        TextView textView10 = null;
        while (true) {
            switch (iM657) {
                case 56417:
                    strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(1, 1, str10);
                    if (C0015.f6 / (C0014.f3 + 8870) != 0) {
                        C0016.m649();
                        strM627 = strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                        iM657 = C0013.m152("ۥۣ۠");
                    } else {
                        str8 = "ۥۣۢ";
                        strM627 = strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                        iM657 = C0013.m152(str8);
                    }
                    break;
                case 56574:
                    TextView textView11 = (TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.findViewById(R.id.about_Models);
                    StringBuilder sb6 = new StringBuilder(C0013.m171(f8short, 1771, 7, 2148));
                    sb6.append(Build.MODEL);
                    if ((C0017.f10 | (C0016.f9 - 4636)) >= 0) {
                        sb2 = sb6;
                        textView5 = textView11;
                        iM657 = C0017.m657("ۢ۠ۥ");
                    } else {
                        sb2 = sb6;
                        textView5 = textView11;
                        iM657 = (C0017.f10 / C0013.f2) + 1754501;
                    }
                    break;
                case 1747679:
                case 1749788:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        str6 = "ۦۡۨ";
                        iM657 = C0016.m643(str6);
                    } else {
                        iM657 = (C0014.f3 - C0017.f10) + 1749926;
                    }
                    break;
                case 1747688:
                    TextView textView12 = (TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.findViewById(R.id.about_Network_name);
                    StringBuilder sb7 = new StringBuilder(C0013.m171(f8short, 1800, 7, 3127));
                    String strO000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(livePlayActivity);
                    if (C0014.f3 <= 0) {
                        C0016.m649();
                        sb5 = sb7;
                        textView7 = textView12;
                        str9 = strO000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM657 = C0017.m657("ۢۢۤ");
                    } else {
                        sb5 = sb7;
                        textView7 = textView12;
                        str9 = strO000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM657 = (C0017.f10 - C0015.f6) ^ 1754966;
                    }
                    break;
                case 1747717:
                    str3 = "۠ۦۡ";
                    strM627 = str11;
                    iM657 = C0013.m152(str3);
                    break;
                case 1747745:
                    break;
                case 1747778:
                    NetworkInfo activeNetworkInfo = ((ConnectivityManager) livePlayActivity.getSystemService(C0016.m627(f8short, 1840, 12, 2507))).getActiveNetworkInfo();
                    if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                        if (C0016.m649() >= 0) {
                            C0014.m223();
                            iM657 = C0016.m643("ۣۥۢ");
                        } else {
                            iM657 = (C0016.f9 ^ C0017.f10) ^ 1753225;
                        }
                    } else if (C0013.f2 - (C0017.f10 | 1016) >= 0) {
                        C0017.m696();
                        iM657 = C0013.m152("۠ۦۡ");
                    } else {
                        iM657 = C0015.m552("ۣۧ۠");
                    }
                    break;
                case 1747780:
                    ((TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.findViewById(R.id.about_Network_type)).setText(C0013.m171(f8short, 1793, 7, 3275).concat(O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(livePlayActivity)));
                    if (C0017.f10 <= 0) {
                        C0016.f9 = 89;
                        iM657 = C0016.m643("ۦۥۥ");
                    } else {
                        iM657 = C0013.m152("۠۠ۨ");
                    }
                    break;
                case 1747808:
                    if (!str10.startsWith(str12)) {
                        str7 = strM627;
                        if (C0016.f9 + (C0015.f6 / (-3836)) <= 0) {
                            C0016.f9 = 54;
                            str8 = "ۤۡ";
                            strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = str7;
                            strM627 = strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                            iM657 = C0013.m152(str8);
                        } else {
                            strM627 = str7;
                            iM657 = (C0016.f9 ^ C0015.f6) ^ (-1747240);
                        }
                    } else if (str10.endsWith(str12)) {
                        strM627 = str10;
                        iM657 = (C0016.f9 / C0013.f2) + 56418;
                    } else {
                        str7 = str10;
                        if (C0016.f9 + (C0015.f6 / (-3836)) <= 0) {
                            C0016.f9 = 54;
                            str8 = "ۤۡ";
                            strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = str7;
                            strM627 = strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                            iM657 = C0013.m152(str8);
                        } else {
                            strM627 = str7;
                            iM657 = (C0016.f9 ^ C0015.f6) ^ (-1747240);
                        }
                    }
                    break;
                case 1747867:
                    sb5.append(strM627);
                    textView7.setText(sb5.toString());
                    textView2 = (TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.findViewById(R.id.about_Network_status);
                    if (C0017.f10 > 0) {
                        str2 = "ۣ۠ۥ";
                        textView8 = textView2;
                        strM239 = str11;
                        str11 = strM239;
                        iM657 = C0014.m221(str2);
                    } else {
                        str = "ۨۤۢ";
                        textView8 = textView2;
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1747874:
                case 1748888:
                case 1750816:
                    str7 = strM627;
                    if (C0016.f9 + (C0015.f6 / (-3836)) <= 0) {
                        C0016.f9 = 54;
                        str8 = "ۤۡ";
                        strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = str7;
                        strM627 = strO000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                        iM657 = C0013.m152(str8);
                    } else {
                        strM627 = str7;
                        iM657 = (C0016.f9 ^ C0015.f6) ^ (-1747240);
                    }
                    break;
                case 1748835:
                    strM239 = C0014.m239(f8short, 1834, 6, 541);
                    str2 = "۠ۡۦ";
                    str11 = strM239;
                    iM657 = C0014.m221(str2);
                    break;
                case 1748894:
                    connectionInfo = wifiInfo;
                    ssid = str10;
                    if (C0015.f6 - (C0016.f9 | 9441) >= 0) {
                        wifiInfo = connectionInfo;
                        str10 = ssid;
                        iM657 = C0014.m221("ۢۧ۠");
                    } else {
                        wifiInfo = connectionInfo;
                        str10 = ssid;
                        iM657 = (C0016.f9 | C0015.f6) + 1753095;
                    }
                    break;
                case 1749607:
                    ssid = wifiInfo.getSSID();
                    if (ssid == null || ssid.isEmpty()) {
                        connectionInfo = wifiInfo;
                        if (C0015.f6 - (C0016.f9 | 9441) >= 0) {
                            wifiInfo = connectionInfo;
                            str10 = ssid;
                            iM657 = C0014.m221("ۢۧ۠");
                        } else {
                            wifiInfo = connectionInfo;
                            str10 = ssid;
                            iM657 = (C0016.f9 | C0015.f6) + 1753095;
                        }
                    } else {
                        textView3 = textView6;
                        obj = "ۥۧۦ";
                        str5 = ssid;
                        textView6 = textView3;
                        str10 = str5;
                        iM657 = C0014.m221(obj);
                    }
                    break;
                case 1749668:
                    textView = (TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.findViewById(R.id.about_IP_address);
                    sb = new StringBuilder(C0013.m171(f8short, 1871, 11, 1453));
                    sb.append(O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0(livePlayActivity));
                    if ((C0015.f6 ^ (C0015.f6 ^ 9953)) <= 0) {
                        textView9 = textView;
                        sb4 = sb;
                        iM657 = C0014.m221("ۥۣۢ");
                    } else {
                        str3 = "ۨۧۡ";
                        textView9 = textView;
                        sb4 = sb;
                        iM657 = C0013.m152(str3);
                    }
                    break;
                case 1749790:
                    LivePlayActivity livePlayActivity2 = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = new O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(livePlayActivity2);
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2.setContentView(R.layout.dialog_system_information);
                    if (C0013.f2 % (C0017.f10 ^ 3996) >= 0) {
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                        livePlayActivity = livePlayActivity2;
                        iM657 = C0016.m643("ۡۨ۟");
                    } else {
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                        livePlayActivity = livePlayActivity2;
                        iM657 = (C0017.f10 / C0013.f2) ^ (-1752588);
                    }
                    break;
                case 1750562:
                    str = "ۣۨۥ";
                    textView2 = textView8;
                    textView8 = textView2;
                    iM657 = C0017.m657(str);
                    break;
                case 1750780:
                    textView8.setText(C0013.m171(f8short, 1852, 9, 1873));
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        iM657 = C0015.m552("ۥۡۡ");
                    } else {
                        iM657 = (C0013.f2 * C0016.f9) + 1926633;
                    }
                    break;
                case 1751494:
                    if (C0013.f2 / (C0013.f2 % 8491) <= 0) {
                        C0016.f9 = 76;
                        iM657 = C0016.m643("ۨۡۦ");
                    } else {
                        iM657 = (C0014.f3 - C0013.f2) + 1748833;
                    }
                    break;
                case 1752485:
                    if (C0017.f10 > 0) {
                        str6 = "۠۠۟";
                        iM657 = C0016.m643(str6);
                    } else {
                        str4 = "ۣ۠ۥ";
                        iM657 = C0016.m643(str4);
                    }
                    break;
                case 1752517:
                    sb3.append(Build.VERSION.SDK_INT);
                    textView10.setText(sb3.toString());
                    textView3 = (TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.findViewById(R.id.about_System_version);
                    if (C0017.f10 - (C0016.f9 % (-9954)) <= 0) {
                        C0013.f2 = 92;
                        obj = "ۤ۟ۡ";
                        str5 = str10;
                        textView6 = textView3;
                        str10 = str5;
                        iM657 = C0014.m221(obj);
                    } else {
                        textView6 = textView3;
                        iM657 = (C0013.f2 ^ C0017.f10) + 1756192;
                    }
                    break;
                case 1752578:
                    strM627 = C0016.m627(f8short, 1830, 4, 1148);
                    if (C0015.f6 + (C0013.f2 / (-7496)) >= 0) {
                        C0013.f2 = 90;
                        textView = textView9;
                        sb = sb4;
                        str3 = "ۨۧۡ";
                        textView9 = textView;
                        sb4 = sb;
                        iM657 = C0013.m152(str3);
                    } else {
                        iM657 = C0017.m657("ۣ۠۟");
                    }
                    break;
                case 1752580:
                    iM657 = (C0017.f10 + C0016.f9) ^ 1748813;
                    break;
                case 1752586:
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setCanceledOnTouchOutside(true);
                    ((TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.findViewById(R.id.about_title)).setText(C0017.m697(f8short, 1760, 4, 1268));
                    TextView textView13 = (TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.findViewById(R.id.about_Brand);
                    if (C0013.f2 >= 0) {
                        C0014.f3 = 33;
                        textView4 = textView13;
                        iM657 = C0013.m152("ۨۦ");
                    } else {
                        textView4 = textView13;
                        iM657 = C0017.m657("ۨ۠ۥ");
                    }
                    break;
                case 1752708:
                    if (str10.equals(C0017.m697(f8short, 1815, 14, 3234))) {
                        connectionInfo = wifiInfo;
                        ssid = str10;
                        if (C0015.f6 - (C0016.f9 | 9441) >= 0) {
                            wifiInfo = connectionInfo;
                            str10 = ssid;
                            iM657 = C0014.m221("ۢۧ۠");
                        } else {
                            wifiInfo = connectionInfo;
                            str10 = ssid;
                            iM657 = (C0016.f9 | C0015.f6) + 1753095;
                        }
                    } else {
                        String strM2310 = C0014.m239(f8short, 1829, 1, TypedValues.MotionType.TYPE_ANIMATE_RELATIVE_TO);
                        if (C0013.f2 + (C0017.f10 % (-3546)) <= 0) {
                            str12 = strM2310;
                            strM627 = str10;
                            iM657 = C0017.m657("ۨۤ۟");
                        } else {
                            str12 = strM2310;
                            strM627 = str10;
                            iM657 = (C0016.f9 | C0014.f3) + 1746853;
                        }
                    }
                    break;
                case 1753450:
                    if (C0013.m171(f8short, 1807, 4, 1161).equals(str9)) {
                        connectionInfo = ((WifiManager) livePlayActivity.getApplicationContext().getSystemService(C0013.m171(f8short, 1811, 4, 601))).getConnectionInfo();
                        if (connectionInfo == null) {
                            ssid = str10;
                            if (C0015.f6 - (C0016.f9 | 9441) >= 0) {
                                wifiInfo = connectionInfo;
                                str10 = ssid;
                                iM657 = C0014.m221("ۢۧ۠");
                            } else {
                                wifiInfo = connectionInfo;
                                str10 = ssid;
                                iM657 = (C0016.f9 | C0015.f6) + 1753095;
                            }
                        } else if (C0016.m649() >= 0) {
                            C0014.m223();
                            wifiInfo = connectionInfo;
                            iM657 = C0017.m657("ۡۦۨ");
                        } else {
                            str4 = "ۢ۠ۥ";
                            wifiInfo = connectionInfo;
                            iM657 = C0016.m643(str4);
                        }
                    } else {
                        if ((C0014.f3 ^ (C0015.f6 * (-8366))) <= 0) {
                            C0017.f10 = 81;
                            str2 = "ۣ۠۠";
                            strM239 = str11;
                        } else {
                            str2 = "ۡۦۨ";
                            strM239 = str11;
                        }
                        str11 = strM239;
                        iM657 = C0014.m221(str2);
                    }
                    break;
                case 1753606:
                    textView8.setText(C0014.m239(f8short, 1861, 10, 1228));
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 45;
                        iM657 = C0014.m221("ۣۧۡ");
                    } else {
                        iM657 = (C0015.f6 + C0013.f2) ^ (-1750581);
                    }
                    break;
                case 1754499:
                    textView5.setText(sb2.toString());
                    TextView textView14 = (TextView) o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.findViewById(R.id.about_SDK_version);
                    StringBuilder sb8 = new StringBuilder(C0013.m171(f8short, 1778, 8, 1908));
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 45;
                        textView10 = textView14;
                        sb3 = sb8;
                        iM657 = C0015.m552("ۣۧ۟");
                    } else {
                        textView10 = textView14;
                        sb3 = sb8;
                        iM657 = C0017.m657("ۥۡۡ");
                    }
                    break;
                case 1754501:
                    if (C0016.m649() >= 0) {
                        C0014.m223();
                        iM657 = C0016.m643("ۣۥۢ");
                    } else {
                        iM657 = (C0016.f9 ^ C0017.f10) ^ 1753225;
                    }
                    break;
                case 1755373:
                    textView4.setText(C0017.m697(f8short, 1764, 7, 723) + Build.BRAND);
                    if (C0016.f9 <= 0) {
                        C0016.m649();
                        iM657 = C0017.m657("ۣ۠ۢ");
                    } else {
                        iM657 = (C0014.f3 | C0015.f6) + 56835;
                    }
                    break;
                case 1755491:
                    textView6.setText(C0013.m171(f8short, 1786, 7, 3092) + Build.VERSION.RELEASE);
                    if (C0013.f2 - (C0016.f9 ^ 793) >= 0) {
                        C0013.f2 = 54;
                        iM657 = C0013.m152("۠۠ۨ");
                    } else {
                        iM657 = (C0016.f9 * C0016.f9) + 1552416;
                    }
                    break;
                case 1755494:
                    if ((C0014.f3 ^ (C0015.f6 * (-8366))) <= 0) {
                        C0017.f10 = 81;
                        str2 = "ۣ۠۠";
                        strM239 = str11;
                    } else {
                        str2 = "ۡۦۨ";
                        strM239 = str11;
                    }
                    str11 = strM239;
                    iM657 = C0014.m221(str2);
                    break;
                case 1755586:
                    textView9.setText(sb4.toString());
                    o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.show();
                    if (C0015.f6 % (C0016.f9 + 1994) >= 0) {
                        C0013.f2 = 66;
                        iM657 = C0015.m552("ۡۨۥ");
                    } else {
                        iM657 = C0017.m657("ۣ۠ۢ");
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:110:0x00a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:112:0x0099 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:114:0x01b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x01a9 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000a. Please report as an issue. */
    public final void O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0() {
        ArrayList arrayList;
        String str;
        String str2;
        O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        int iM657 = C0017.m657("ۡ۠ۤ");
        Iterator it = null;
        ArrayList arrayList2 = null;
        O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo2 = null;
        while (true) {
            switch (iM657) {
                case 56382:
                    iM657 = (C0016.f9 % C0017.f10) + 1750374;
                    break;
                case 56415:
                    arrayList2.addAll(((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo) it.next()).f910O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO);
                    if (C0014.f3 * (C0013.f2 | (-3564)) < 0) {
                        str5 = "ۤۢ";
                        iM657 = C0015.m552(str5);
                    } else {
                        C0016.m649();
                        str3 = "ۣۧۡ";
                        iM657 = C0014.m221(str3);
                    }
                    break;
                case 56420:
                    break;
                case 56446:
                    if (C0013.f2 * (C0016.f9 ^ (-1878)) <= 0) {
                        C0016.m649();
                        o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo = o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo2;
                        str7 = "ۦ۠ۤ";
                        o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo2 = o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo;
                        iM657 = C0017.m657(str7);
                    } else {
                        iM657 = (C0013.f2 % C0013.f2) + 1754439;
                    }
                    break;
                case 1746755:
                    o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo2.f3128O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setText("");
                    if (C0016.f9 <= 0) {
                        iM657 = C0015.m552("ۦۣۤ");
                    } else {
                        str3 = "۟ۨۡ";
                        iM657 = C0014.m221(str3);
                    }
                    break;
                case 1746968:
                    o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo2.f3129O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setText("");
                    if ((C0016.f9 ^ (C0013.f2 % (-5121))) < 0) {
                        str6 = "ۣۧ";
                        iM657 = C0015.m552(str6);
                    } else {
                        C0016.f9 = 8;
                        str = "ۣۨۥ";
                        iM657 = C0017.m657(str);
                    }
                    break;
                case 1747680:
                    if (!it.hasNext()) {
                        if (C0016.f9 <= 0) {
                            C0014.f3 = 35;
                            str4 = "ۤ۟";
                            iM657 = C0017.m657(str4);
                        } else {
                            iM657 = (C0014.f3 % C0013.f2) + 1748631;
                        }
                    } else if (C0013.f2 < 0) {
                        str = "ۣۢ";
                        iM657 = C0017.m657(str);
                    } else {
                        C0017.f10 = 91;
                        str5 = "ۡ۠ۤ";
                        iM657 = C0015.m552(str5);
                    }
                    break;
                case 1748645:
                    if (this.f3301O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 != null) {
                        iM657 = (C0016.f9 % C0017.f10) + 1750374;
                    } else if (C0017.f10 - (C0016.f9 + 873) >= 0) {
                        C0015.m553();
                        iM657 = C0014.m221("ۧۡۡ");
                    } else {
                        str2 = "ۣ۟ۤ";
                        arrayList = arrayList2;
                        iM657 = C0013.m152(str2);
                        arrayList2 = arrayList;
                    }
                    break;
                case 1748800:
                    this.f3301O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.show();
                    str4 = "ۣ۠۠";
                    iM657 = C0017.m657(str4);
                    break;
                case 1749670:
                    arrayList2.clear();
                    if (C0013.m114() <= 0) {
                        C0014.f3 = 0;
                        iM657 = C0017.m657("ۡۥۤ");
                    } else {
                        str7 = "ۥۣۤ";
                        iM657 = C0017.m657(str7);
                    }
                    break;
                case 1750536:
                    this.f3301O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = new O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo(this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    if (C0015.f6 >= 0) {
                        iM657 = C0017.m657("ۣۨ۠");
                    } else {
                        str4 = "ۣۨۥ";
                        iM657 = C0017.m657(str4);
                    }
                    break;
                case 1750563:
                    o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo = this.f3301O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                    str7 = "ۦ۠ۤ";
                    o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo2 = o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo;
                    iM657 = C0017.m657(str7);
                    break;
                case 1750811:
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 35;
                        str4 = "ۤ۟";
                        iM657 = C0017.m657(str4);
                    } else {
                        iM657 = (C0014.f3 % C0013.f2) + 1748631;
                    }
                    break;
                case 1750816:
                    arrayList = this.f3301O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000.f3130O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.f1127O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    if (C0015.f6 < 0) {
                        str = "ۢۢۦ";
                        arrayList2 = arrayList;
                        iM657 = C0017.m657(str);
                    } else {
                        C0015.f6 = 59;
                        str2 = "ۣۧ";
                        iM657 = C0013.m152(str2);
                        arrayList2 = arrayList;
                    }
                    break;
                case 1751780:
                    if (C0015.f6 / (C0013.f2 - 556) != 0) {
                        C0017.m696();
                        str6 = "ۨۦۤ";
                    } else {
                        str6 = "ۡ۠ۤ";
                    }
                    iM657 = C0015.m552(str6);
                    break;
                case 1752582:
                    Iterator it2 = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f880O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.iterator();
                    if (C0013.f2 * (C0016.f9 - 4279) <= 0) {
                        iM657 = C0016.m643("ۣ۠۠");
                        it = it2;
                    } else {
                        iM657 = (C0016.f9 / C0016.f9) + 1747679;
                        it = it2;
                    }
                    break;
                case 1753450:
                    if (o00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo2.f3132O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.f3026O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo != 4) {
                        iM657 = C0017.f10 * (C0017.f10 / TbsListener.ErrorCode.APK_VERSION_ERROR) <= 0 ? C0014.m221("ۥۣۤ") : (C0016.f9 - C0016.f9) + 1746755;
                    } else if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM657 = C0015.m552("ۨۡۦ");
                    } else {
                        iM657 = (C0016.f9 | C0015.f6) + 56937;
                    }
                    break;
                case 1753573:
                    if (C0013.m114() <= 0) {
                        C0015.m553();
                        iM657 = C0015.m552("ۨۡۦ");
                    } else {
                        iM657 = (C0016.f9 | C0015.f6) + 56937;
                    }
                    break;
                case 1754439:
                case 1754501:
                    iM657 = (C0015.f6 * C0016.f9) + 2090230;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:103:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x00d1 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000b. Please report as an issue. */
    public final void O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO() {
        String str;
        ArrayList arrayList;
        O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
        String str2;
        String str3;
        String str4;
        int iIndexOf = 0;
        int iM643 = C0016.m643("ۣ۠۠");
        CustomRecyclerView customRecyclerView = null;
        ArrayList arrayList2 = null;
        O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2 = null;
        while (true) {
            switch (iM643) {
                case 56576:
                    iIndexOf = arrayList2.indexOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO());
                    if (C0013.f2 - (C0016.f9 + 2526) < 0) {
                        str3 = "ۣۨ۠";
                        iM643 = C0015.m552(str3);
                    } else {
                        C0016.f9 = 74;
                        o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o = o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2;
                        iM643 = C0017.m657("ۥ۟ۥ");
                        o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2 = o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
                    }
                    break;
                case 1746787:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    iM643 = C0017.f10 <= 0 ? C0015.m552("ۣ۠۠") : (C0015.f6 - C0015.f6) + 56576;
                    break;
                case 1746878:
                    if (arrayList2.isEmpty()) {
                        iM643 = (C0014.f3 ^ C0017.f10) ^ 1755299;
                    } else if (C0013.f2 - (C0015.f6 / 7081) >= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("۠ۥ۠");
                    } else {
                        iM643 = (C0017.f10 ^ C0014.f3) + 1746525;
                    }
                    break;
                case 1746943:
                    o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2.f3169O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setText("");
                    if (C0017.m696() <= 0) {
                        C0017.m696();
                        iM643 = C0016.m643("ۦۡ۠");
                    } else {
                        iM643 = C0015.m552("ۨۥۥ");
                    }
                    break;
                case 1747773:
                    if (this.f3300O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O == null) {
                        if (C0015.m553() >= 0) {
                            C0017.f10 = 24;
                            iM643 = C0016.m643("ۦ۟ۦ");
                        } else {
                            iM643 = (C0017.f10 | C0015.f6) + 1748705;
                        }
                    } else if (C0017.f10 * (C0015.f6 ^ 1620) >= 0) {
                        C0013.m114();
                        str3 = "ۡۢۢ";
                        iM643 = C0015.m552(str3);
                    } else {
                        iM643 = C0015.m552("ۢۢۨ");
                    }
                    break;
                case 1747835:
                    o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o = this.f3300O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O;
                    if (C0014.f3 / (C0017.f10 ^ (-8672)) != 0) {
                        C0016.m649();
                        iM643 = C0015.m552("ۨۥۥ");
                        o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2 = o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
                    } else {
                        iM643 = C0017.m657("ۥ۟ۥ");
                        o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2 = o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
                    }
                    break;
                case 1748702:
                    this.f3300O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O = new O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o(this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    iM643 = C0014.f3 + (C0017.f10 / 1019) <= 0 ? C0015.m552("ۢۡۧ") : (C0016.f9 / C0015.f6) + 1749672;
                    break;
                case 1748737:
                    iM643 = (C0013.f2 | C0013.f2) ^ (-1754091);
                    break;
                case 1749640:
                    iM643 = (C0014.f3 ^ C0017.f10) ^ 1755299;
                    break;
                case 1749672:
                    this.f3300O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O.show();
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        iM643 = C0013.m152("ۤۥۡ");
                    } else {
                        str4 = "۠ۥ۠";
                        iM643 = C0017.m657(str4);
                    }
                    break;
                case 1749850:
                    if (customRecyclerView == null) {
                        iM643 = (C0014.f3 ^ C0017.f10) ^ 1755299;
                    } else if (C0015.f6 % (C0017.f10 ^ (-4859)) >= 0) {
                        C0015.m553();
                        iM643 = C0016.m643("ۦۨۥ");
                    } else {
                        str = "ۦۡ۠";
                        arrayList = arrayList2;
                        iM643 = C0017.m657(str);
                        arrayList2 = arrayList;
                    }
                    break;
                case 1751525:
                    customRecyclerView.setSelection(iIndexOf);
                    if (C0016.m649() >= 0) {
                        C0013.m114();
                        str4 = "۟ۧۧ";
                        iM643 = C0017.m657(str4);
                    } else {
                        iM643 = (C0015.f6 / C0014.f3) + 1755558;
                    }
                    break;
                case 1751680:
                    if (C0017.f10 * (C0015.f6 ^ 1620) >= 0) {
                        C0013.m114();
                        str3 = "ۡۢۢ";
                        iM643 = C0015.m552(str3);
                    } else {
                        iM643 = C0015.m552("ۢۢۨ");
                    }
                    break;
                case 1752459:
                    if (o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2.f3174O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.f3026O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo == 3) {
                        iM643 = (C0013.f2 | C0013.f2) ^ (-1754091);
                    } else if ((C0014.f3 ^ (C0016.f9 | 2810)) > 0) {
                        str3 = "۟ۧۧ";
                        iM643 = C0015.m552(str3);
                    } else {
                        C0014.m223();
                        str2 = "ۤ۠ۡ";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1753421:
                    if (C0014.f3 - (C0017.f10 % (-4401)) >= 0) {
                        C0014.f3 = 57;
                        str = "ۧ۟ۡ";
                        arrayList = arrayList2;
                    } else {
                        str = "ۣ۠۠";
                        arrayList = arrayList2;
                    }
                    iM643 = C0017.m657(str);
                    arrayList2 = arrayList;
                    break;
                case 1753477:
                    arrayList = o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2.f3172O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    str = "۟ۥۤ";
                    iM643 = C0017.m657(str);
                    arrayList2 = arrayList;
                    break;
                case 1753699:
                    CustomRecyclerView customRecyclerView2 = o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2.f3173O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    iM643 = (C0013.f2 / C0014.f3) + 1749850;
                    customRecyclerView = customRecyclerView2;
                    break;
                case 1755371:
                    customRecyclerView.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(iIndexOf);
                    if (C0015.f6 >= 0) {
                        C0013.f2 = 6;
                        iM643 = C0015.m552("ۡۢ۟");
                    } else {
                        str2 = "ۤ۠ۡ";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1755528:
                    o0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o2.f3170O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setText("");
                    if (C0016.f9 + (C0013.f2 ^ 271) <= 0) {
                        iM643 = C0014.m221("۟ۢۦ");
                    } else {
                        str2 = "ۦۨۥ";
                        iM643 = C0015.m552(str2);
                    }
                    break;
                case 1755557:
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:131:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x0263 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x0257 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0038. Please report as an issue. */
    public final void O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O() {
        int i;
        CustomRecyclerView customRecyclerView;
        int iIntValue;
        O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
        LivePlayActivity livePlayActivity;
        String str;
        IndicatorSeekBar indicatorSeekBar;
        TextView textView;
        IndicatorSeekBar indicatorSeekBar2;
        int iIntValue2;
        String str2;
        float f;
        float f2;
        O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2;
        String str3;
        int i2;
        int iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
        String str4;
        IndicatorSeekBar indicatorSeekBar3;
        TextView textView2;
        String str5;
        O0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO;
        StringBuilder sb;
        String str6;
        String str7;
        int i3 = 0;
        LivePlayActivity livePlayActivity2 = null;
        O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3 = null;
        IndicatorSeekBar indicatorSeekBar4 = null;
        TextView textView3 = null;
        IndicatorSeekBar indicatorSeekBar5 = null;
        TextView textView4 = null;
        IndicatorSeekBar indicatorSeekBar6 = null;
        TextView textView5 = null;
        O0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO2 = null;
        CustomRecyclerView customRecyclerView2 = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = null;
        float f3 = 0.0f;
        float f4 = 0.0f;
        int i4 = 0;
        int i5 = 0;
        int iIntValue3 = 0;
        StringBuilder sb2 = null;
        int iIntValue4 = 0;
        int i6 = 0;
        int i7 = 0;
        int i8 = 0;
        int iM552 = C0015.m552("ۣ۟ۡ");
        LinearLayout linearLayout = null;
        CustomRecyclerView customRecyclerView3 = null;
        TextView textView6 = null;
        TextView textView7 = null;
        TextView textView8 = null;
        while (true) {
            switch (iM552) {
                case 56386:
                    if (f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 == 0) {
                        i8 = i3;
                        if (C0015.f6 + (C0013.f2 * (-2682)) <= 0) {
                            C0015.m553();
                            o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3;
                            str3 = "۠ۧ";
                            i2 = i3;
                            o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2;
                            i3 = i2;
                            iM552 = C0016.m643(str3);
                        } else {
                            iM552 = C0016.f9 + C0013.f2 + 1752596;
                        }
                    } else if (O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.f3051O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo != 4) {
                        i = i3;
                        if (C0016.f9 + (C0017.f10 % 964) <= 0) {
                            iM552 = C0014.m221("ۧۢۥ");
                            i8 = i;
                        } else {
                            iM552 = (C0017.f10 / C0014.f3) ^ 1753579;
                            i8 = i;
                        }
                    } else {
                        str6 = "ۦۦۧ";
                        i8 = i3;
                        iM552 = C0013.m152(str6);
                    }
                    break;
                case 1746813:
                    livePlayActivity = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O4 = new O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O(livePlayActivity);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O4.setContentView(R.layout.dialog_interface_setting);
                    if (C0016.f9 / (C0014.f3 * (-451)) == 0) {
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O4;
                        livePlayActivity2 = livePlayActivity;
                        str3 = "ۣۦ۟";
                        i2 = 0;
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2;
                        i3 = i2;
                        iM552 = C0016.m643(str3);
                    } else {
                        C0017.f10 = 1;
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O4;
                        i3 = 0;
                        str2 = "ۦۡ۠";
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
                        livePlayActivity2 = livePlayActivity;
                        f = f4;
                        f2 = f3;
                        iM552 = C0016.m643(str2);
                        f4 = f;
                        f3 = f2;
                    }
                    break;
                case 1746879:
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3148O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = customRecyclerView3;
                    customRecyclerView3.setLayoutManager(new CustomLayoutManager(livePlayActivity2, 0));
                    o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO = new O0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO(livePlayActivity2, O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1370O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3149O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO;
                    if (C0015.f6 % (C0014.f3 | 1965) >= 0) {
                        C0014.f3 = 46;
                        o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO2 = o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO;
                        iM552 = C0017.m657("ۦۡۥ");
                    } else {
                        str5 = "ۢۦۨ";
                        sb = sb2;
                        o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO2 = o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO;
                        sb2 = sb;
                        iM552 = C0014.m221(str5);
                    }
                    break;
                case 1747654:
                case 1754595:
                    if (C0015.f6 + (C0013.f2 * (-2682)) <= 0) {
                        C0015.m553();
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3;
                        str3 = "۠ۧ";
                        i2 = i3;
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2;
                        i3 = i2;
                        iM552 = C0016.m643(str3);
                    } else {
                        iM552 = C0016.f9 + C0013.f2 + 1752596;
                    }
                    break;
                case 1748711:
                    indicatorSeekBar6.setProgress(iIntValue3);
                    sb = new StringBuilder();
                    sb.append(iIntValue3);
                    sb.append("");
                    if (C0015.f6 >= 0) {
                        C0013.m114();
                    }
                    str5 = "ۤۤۡ";
                    o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO = o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO2;
                    o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO2 = o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO;
                    sb2 = sb;
                    iM552 = C0014.m221(str5);
                    break;
                case 1748737:
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3141O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = indicatorSeekBar5;
                    textView2 = (TextView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.bottomWidth);
                    indicatorSeekBar3 = (IndicatorSeekBar) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.bottomWidthSeekBar);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3142O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = indicatorSeekBar3;
                    if (C0017.f10 * (C0015.f6 | 1817) < 0) {
                        str3 = "ۨۥۧ";
                        indicatorSeekBar6 = indicatorSeekBar3;
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3;
                        textView4 = textView2;
                        i2 = i3;
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O2;
                        i3 = i2;
                        iM552 = C0016.m643(str3);
                    } else {
                        C0017.f10 = 67;
                        str4 = "ۥ۠ۡ";
                        indicatorSeekBar6 = indicatorSeekBar3;
                        textView4 = textView2;
                        iM552 = C0013.m152(str4);
                    }
                    break;
                case 1748795:
                    indicatorSeekBar2 = (IndicatorSeekBar) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.textSizeSeekBar);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3140O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = indicatorSeekBar2;
                    textView = (TextView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.ListWidth);
                    indicatorSeekBar = (IndicatorSeekBar) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.listWidthSeekBar);
                    str = "ۣۣۡ";
                    iIntValue2 = i6;
                    indicatorSeekBar5 = indicatorSeekBar;
                    textView3 = textView;
                    indicatorSeekBar4 = indicatorSeekBar2;
                    i6 = iIntValue2;
                    iM552 = C0017.m657(str);
                    break;
                case 1748802:
                    o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.setOnSelectListener(new O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O(o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3));
                    float f5 = -12;
                    indicatorSeekBar4.setMin(f5);
                    str2 = "ۤ۠ۧ";
                    f = 12;
                    f2 = f5;
                    iM552 = C0016.m643(str2);
                    f4 = f;
                    f3 = f2;
                    break;
                case 1748863:
                    TextView textView9 = (TextView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.bottomWidthTick);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3145O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = textView9;
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3150O000000oooOoo00ooo0O0000000o00O0Oooo0OOO = new TextView[]{(TextView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.textTheme), (TextView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.textBackgroundTheme), textView8, textView3, textView4};
                    customRecyclerView3 = (CustomRecyclerView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.textTheme_GridView);
                    textView7 = textView9;
                    iM552 = (C0015.f6 | C0016.f9) + 1747396;
                    break;
                case 1749731:
                    indicatorSeekBar6.setMin(f3);
                    indicatorSeekBar6.setMax(f4);
                    iIntValue3 = ((Integer) Hawk.get(C0014.m239(f8short, 1886, 7, 3128), Integer.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1462O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O))).intValue();
                    if (C0013.f2 >= 0) {
                        C0013.m114();
                        iM552 = C0014.m221("ۦۤۨ");
                    } else {
                        str4 = "ۡۢۨ";
                        indicatorSeekBar3 = indicatorSeekBar6;
                        textView2 = textView4;
                        indicatorSeekBar6 = indicatorSeekBar3;
                        textView4 = textView2;
                        iM552 = C0013.m152(str4);
                    }
                    break;
                case 1749796:
                    customRecyclerView3.setAdapter(o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO2);
                    o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO2.setOnSelectListener(new O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O(o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3));
                    customRecyclerView = (CustomRecyclerView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.backgroundTheme_GridView);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3146O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = customRecyclerView;
                    if ((C0014.f3 | (C0017.f10 + 1541)) > 0) {
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3;
                        customRecyclerView2 = customRecyclerView;
                        livePlayActivity = livePlayActivity2;
                        str2 = "ۦۡ۠";
                        o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3 = o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
                        livePlayActivity2 = livePlayActivity;
                        f = f4;
                        f2 = f3;
                        iM552 = C0016.m643(str2);
                        f4 = f;
                        f3 = f2;
                    } else {
                        iIntValue = i4;
                        customRecyclerView2 = customRecyclerView;
                        i4 = iIntValue;
                        iM552 = C0017.m657("ۨ۠ۨ");
                    }
                    break;
                case 1750537:
                    customRecyclerView3.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, iIntValue4 - 2));
                    iIntValue2 = ((Integer) Hawk.get(C0013.m171(f8short, 1897, 4, 2217), Integer.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1446O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO))).intValue();
                    customRecyclerView2.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, iIntValue2 - 2));
                    if (C0014.f3 + (C0014.f3 | 3552) <= 0) {
                        C0016.m649();
                        str = "ۣۦ۟";
                        indicatorSeekBar = indicatorSeekBar5;
                        textView = textView3;
                        indicatorSeekBar2 = indicatorSeekBar4;
                        indicatorSeekBar5 = indicatorSeekBar;
                        textView3 = textView;
                        indicatorSeekBar4 = indicatorSeekBar2;
                        i6 = iIntValue2;
                        iM552 = C0017.m657(str);
                    } else {
                        i6 = iIntValue2;
                        iM552 = (C0016.f9 % C0016.f9) + 56386;
                    }
                    break;
                case 1750748:
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.setCanceledOnTouchOutside(true);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3139O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = livePlayActivity2;
                    linearLayout = (LinearLayout) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.interface_layout);
                    textView8 = (TextView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.textSize);
                    iM552 = (C0013.f2 / C0014.f3) ^ 1748795;
                    break;
                case 1751531:
                    indicatorSeekBar4.setMax(f4);
                    iIntValue = ((Integer) Hawk.get(C0013.m171(f8short, 1882, 4, 1226), Integer.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1460O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0))).intValue();
                    indicatorSeekBar4.setProgress(iIntValue);
                    customRecyclerView = customRecyclerView2;
                    customRecyclerView2 = customRecyclerView;
                    i4 = iIntValue;
                    iM552 = C0017.m657("ۨ۠ۨ");
                    break;
                case 1751594:
                    if (C0014.f3 <= 0) {
                        C0017.m696();
                        iM552 = C0017.m657("ۣ۟ۥ");
                        i8 = i7;
                    } else {
                        iM552 = (C0015.f6 % C0017.f10) + 1753419;
                        i8 = i7;
                    }
                    break;
                case 1751621:
                    i = i8;
                    if (C0016.f9 + (C0017.f10 % 964) <= 0) {
                        iM552 = C0014.m221("ۧۢۥ");
                        i8 = i;
                    } else {
                        iM552 = (C0017.f10 / C0014.f3) ^ 1753579;
                        i8 = i;
                    }
                    break;
                case 1751649:
                    textView7.setText(sb2.toString());
                    indicatorSeekBar4.setOnSeekChangeListener(o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3);
                    indicatorSeekBar5.setOnSeekChangeListener(o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3);
                    indicatorSeekBar6.setOnSeekChangeListener(o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3);
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        iM552 = C0013.m152("ۣ۟ۡ");
                    } else {
                        iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = i5;
                        str6 = "ۨ۟۟";
                        i5 = iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
                        iM552 = C0013.m152(str6);
                    }
                    break;
                case 1752486:
                    if (C0013.f2 + (C0017.f10 % 5561) <= 0) {
                        str7 = "ۥ۠ۦ";
                        iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = i5;
                    } else {
                        str7 = "ۣ۟ۡ";
                        iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = i5;
                    }
                    i5 = iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
                    iM552 = C0016.m643(str7);
                    break;
                case 1752644:
                    O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.f3136O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = i8;
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(i8);
                    O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.f3138O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = iIntValue4;
                    O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.f3137O00000OOoOOO00O00o0ooooooooO000ooooO0000 = i6;
                    str5 = "ۦۡۥ";
                    o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO = o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO2;
                    sb = sb2;
                    o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO2 = o0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO;
                    sb2 = sb;
                    iM552 = C0014.m221(str5);
                    break;
                case 1752677:
                    indicatorSeekBar5.setMin(f3);
                    indicatorSeekBar5.setMax(f4);
                    iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                    indicatorSeekBar5.setProgress(iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000);
                    if (C0013.f2 < 0) {
                        str7 = "ۥۨۥ";
                        i5 = iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
                        iM552 = C0016.m643(str7);
                    } else {
                        C0015.f6 = 35;
                        str6 = "ۨ۟۟";
                        i5 = iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
                        iM552 = C0013.m152(str6);
                    }
                    break;
                case 1752738:
                    textView6.setText(i5 + "");
                    str = "ۢۤۥ";
                    indicatorSeekBar = indicatorSeekBar5;
                    textView = textView3;
                    indicatorSeekBar2 = indicatorSeekBar4;
                    iIntValue2 = i6;
                    indicatorSeekBar5 = indicatorSeekBar;
                    textView3 = textView;
                    indicatorSeekBar4 = indicatorSeekBar2;
                    i6 = iIntValue2;
                    iM552 = C0017.m657(str);
                    break;
                case 1753477:
                    customRecyclerView2.setLayoutManager(new CustomLayoutManager(livePlayActivity2, 0));
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2 = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3147O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2;
                    customRecyclerView2.setAdapter(o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2);
                    o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o2;
                    iM552 = C0016.m643("ۡۥۦ");
                    break;
                case 1753482:
                    break;
                case 1753578:
                    if (C0016.f9 / (C0017.f10 | (-9064)) != 0) {
                        i7 = -1;
                        iM552 = C0016.m643("ۥۥۤ");
                    } else {
                        i7 = -1;
                        iM552 = (C0017.f10 % C0015.f6) + 1751548;
                    }
                    break;
                case 1753639:
                    if ((C0017.f10 | (C0013.f2 - 4443)) >= 0) {
                        C0016.m649();
                        iM552 = C0017.m657("ۢۦۨ");
                    } else {
                        iM552 = (C0014.f3 - C0015.f6) ^ 1753305;
                    }
                    break;
                case 1755336:
                    linearLayout.setOnKeyListener(o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.show();
                    iIntValue4 = ((Integer) Hawk.get(C0016.m627(f8short, 1893, 4, 1419), Integer.valueOf(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().f1445O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0))).intValue();
                    iM552 = (C0016.f9 * C0014.f3) + 1501691;
                    break;
                case 1755376:
                    textView5.setText(i4 + "");
                    if (C0017.m696() <= 0) {
                        C0013.f2 = 33;
                        iM552 = C0013.m152("ۥۨۥ");
                    } else {
                        str = "ۥۦۦ";
                        indicatorSeekBar = indicatorSeekBar5;
                        textView = textView3;
                        indicatorSeekBar2 = indicatorSeekBar4;
                        iIntValue2 = i6;
                        indicatorSeekBar5 = indicatorSeekBar;
                        textView3 = textView;
                        indicatorSeekBar4 = indicatorSeekBar2;
                        i6 = iIntValue2;
                        iM552 = C0017.m657(str);
                    }
                    break;
                case 1755530:
                    TextView textView10 = (TextView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.textSizeTick);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3143O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = textView10;
                    TextView textView11 = (TextView) o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.findViewById(R.id.listWidthTick);
                    o00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O3.f3144O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = textView11;
                    textView6 = textView11;
                    textView5 = textView10;
                    iM552 = C0013.m152("ۡۧۥ");
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:157:0x0052 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:161:0x0046 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:181:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:183:0x01af A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x001d. Please report as an issue. */
    public final void O000000oooOoo00ooo0O0000000o00O0Oooo0OOO() {
        String str;
        LivePlayActivity livePlayActivity;
        EditText editText;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
        CustomRecyclerView customRecyclerView;
        O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0;
        TextView textView;
        ImageView imageView;
        Object obj;
        ImageView imageView2;
        String str2;
        TextView textView2;
        String str3;
        LivePlayActivity livePlayActivity2 = null;
        final O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = null;
        ImageView imageView3 = null;
        TextView textView3 = null;
        EditText editText2 = null;
        CustomRecyclerView customRecyclerView2 = null;
        ImageView imageView4 = null;
        ImageView imageView5 = null;
        TextView textView4 = null;
        TextView textView5 = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2 = null;
        int iM552 = C0015.m552("۟ۢۤ");
        ArrayList arrayList = null;
        StringBuilder sb = null;
        ArrayList arrayList2 = null;
        String str4 = null;
        while (true) {
            switch (iM552) {
                case 56320:
                    textView2 = (TextView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.jsonButton);
                    textView2.setVisibility(0);
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 64;
                        textView5 = textView2;
                        iM552 = C0014.m221("ۣۥۥ");
                    } else {
                        textView5 = textView2;
                        iM552 = C0013.m152("ۤۥۣ");
                    }
                    break;
                case 1746721:
                    imageView5.requestFocus();
                    TextView textView6 = (TextView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.okButton);
                    if (C0017.f10 * (C0015.f6 ^ (-3358)) <= 0) {
                        C0017.m696();
                        textView4 = textView6;
                        iM552 = C0016.m643("ۧۥۥ");
                    } else {
                        textView = textView6;
                        imageView = imageView3;
                        obj = "۠۠";
                        textView4 = textView;
                        imageView3 = imageView;
                        iM552 = C0016.m643(obj);
                    }
                    break;
                case 1746752:
                    customRecyclerView2.setAdapter(o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2);
                    textView5.setOnClickListener(new O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000(o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1, livePlayActivity2, 0));
                    if (C0015.m553() >= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("ۣۤۦ");
                    } else {
                        str3 = "ۣۢ۠";
                        iM552 = C0017.m657(str3);
                    }
                    break;
                case 1746785:
                    if (this.f3297O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o == null) {
                        LivePlayActivity livePlayActivity3 = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        if (C0015.f6 / (C0015.f6 - 1797) != 0) {
                            C0017.f10 = 24;
                            livePlayActivity2 = livePlayActivity3;
                            iM552 = C0015.m552("ۣۢ۠");
                        } else {
                            livePlayActivity = livePlayActivity3;
                            str = "ۦ۠ۢ";
                            livePlayActivity2 = livePlayActivity;
                            iM552 = C0015.m552(str);
                        }
                    } else {
                        iM552 = C0014.m223() <= 0 ? C0015.m552("ۦۨۤ") : (C0014.f3 % C0013.f2) ^ 1750540;
                    }
                    break;
                case 1746874:
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.setContentView(R.layout.dialog_url_edit);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.setCanceledOnTouchOutside(true);
                    iM552 = (C0015.f6 / C0013.f2) + 1755555;
                    break;
                case 1746940:
                    textView3.setText(sb.toString());
                    imageView3.setImageBitmap(LivePlayActivity.f2962O0000Ooo0Oo0ooOOOO0OoooOO000OoOOO0oOO0oO);
                    if (C0014.f3 * (C0015.f6 ^ (-8277)) <= 0) {
                        C0016.f9 = 4;
                    }
                    iM552 = C0014.m221("ۡۦ۠");
                    break;
                case 1747657:
                    if (C0014.m223() <= 0) {
                    }
                    break;
                case 1747716:
                    editText = (EditText) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.input_live);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3181O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = editText;
                    if (C0016.f9 + (C0014.f3 / 6493) <= 0) {
                        C0016.f9 = 87;
                        editText2 = editText;
                        iM552 = C0013.m152("۠ۡۥ");
                    } else {
                        editText2 = editText;
                        iM552 = C0015.m552("ۧۤۥ");
                    }
                    break;
                case 1747779:
                    o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2.f1198O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                    o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2.f1200O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = arrayList2;
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 22;
                    }
                    iM552 = C0014.m221("ۢۤۦ");
                    break;
                case 1748612:
                    customRecyclerView2.addItemDecoration(new O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(6));
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo3 = new O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo();
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 93;
                        o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo3;
                        customRecyclerView = customRecyclerView2;
                        o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2 = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
                        customRecyclerView2 = customRecyclerView;
                        iM552 = C0014.m221("ۥۨۧ");
                    } else {
                        o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2 = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo3;
                        iM552 = C0017.m657("ۧۥۥ");
                    }
                    break;
                case 1748649:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 58;
                        str3 = "۟ۥۡ";
                    } else {
                        str3 = "۟ۢۤ";
                    }
                    iM552 = C0017.m657(str3);
                    break;
                case 1748827:
                    final int i = 2;
                    imageView3.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i) {
                                case 0:
                                    O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    String strTrim = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3180O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.getText().toString().trim();
                                    String strTrim2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3181O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.getText().toString().trim();
                                    AddressItem addressItem = new AddressItem();
                                    if (TextUtils.isEmpty(strTrim2)) {
                                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, "请输入地址后保存");
                                    } else {
                                        if (strTrim.isEmpty()) {
                                            strTrim = strTrim2;
                                        }
                                        addressItem.setLiveUrl(strTrim2);
                                        addressItem.setLiveUrlName(strTrim);
                                        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3182O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                                        boolean z = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                                        ArrayList<AddressItem> arrayList3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3183O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                                        if (!z && arrayList3.contains(addressItem)) {
                                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, "列表已存在相同名称");
                                        } else if (o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo) {
                                            AddressItem addressItem2 = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1201O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                                            int iIndexOf = arrayList3.indexOf(addressItem2);
                                            if (iIndexOf != -1) {
                                                for (AddressItem addressItem3 : arrayList3) {
                                                    if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, "列表已存在相同名称");
                                                        break;
                                                    }
                                                }
                                                arrayList3.set(iIndexOf, addressItem);
                                                o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.notifyItemChanged(iIndexOf);
                                                o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = false;
                                                O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                                                Hawk.put("live_json_list", arrayList3);
                                            } else {
                                                o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(addressItem);
                                            }
                                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, "修改成功");
                                        } else {
                                            o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(addressItem);
                                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, "已添加");
                                        }
                                    }
                                    break;
                                case 1:
                                    O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3180O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3181O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3182O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = false;
                                    break;
                                default:
                                    O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.getClass();
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.f3185O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o(6, LivePlayActivity.f2963O0000Ooo0o00000O000OOoO00Oo0o0o0OooO0oOO);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.dismiss();
                                    break;
                            }
                        }
                    });
                    if (O000O00oOo0OO000Oo00o0oo0OO0oO000Oo0OOO0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1)) {
                        if (C0017.f10 <= 0) {
                            livePlayActivity = livePlayActivity2;
                            str = "۟ۨ۟";
                            livePlayActivity2 = livePlayActivity;
                            iM552 = C0015.m552(str);
                        } else {
                            iM552 = (C0014.f3 / C0015.f6) + 1751563;
                        }
                    } else if (C0013.f2 - (C0013.f2 ^ 5543) <= 0) {
                        C0016.f9 = 79;
                        iM552 = C0013.m152("ۣ۠۠");
                    } else {
                        iM552 = (C0017.f10 % C0015.f6) ^ 1750765;
                    }
                    break;
                case 1748866:
                    imageView4.setVisibility(0);
                    imageView2 = (ImageView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.urlClearButton);
                    if (C0013.f2 + (C0013.f2 ^ (-6313)) <= 0) {
                        C0014.f3 = 89;
                        imageView5 = imageView2;
                        iM552 = C0013.m152("۟ۢۤ");
                    } else {
                        str2 = "۟۠ۢ";
                        imageView5 = imageView2;
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1749605:
                    final int i2 = 0;
                    textView4.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i2) {
                                case 0:
                                    O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    String strTrim = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3180O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.getText().toString().trim();
                                    String strTrim2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3181O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.getText().toString().trim();
                                    AddressItem addressItem = new AddressItem();
                                    if (TextUtils.isEmpty(strTrim2)) {
                                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, "请输入地址后保存");
                                    } else {
                                        if (strTrim.isEmpty()) {
                                            strTrim = strTrim2;
                                        }
                                        addressItem.setLiveUrl(strTrim2);
                                        addressItem.setLiveUrlName(strTrim);
                                        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3182O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                                        boolean z = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                                        ArrayList<AddressItem> arrayList3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3183O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                                        if (!z && arrayList3.contains(addressItem)) {
                                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, "列表已存在相同名称");
                                        } else if (o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo) {
                                            AddressItem addressItem2 = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1201O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                                            int iIndexOf = arrayList3.indexOf(addressItem2);
                                            if (iIndexOf != -1) {
                                                for (AddressItem addressItem3 : arrayList3) {
                                                    if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, "列表已存在相同名称");
                                                        break;
                                                    }
                                                }
                                                arrayList3.set(iIndexOf, addressItem);
                                                o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.notifyItemChanged(iIndexOf);
                                                o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = false;
                                                O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                                                Hawk.put("live_json_list", arrayList3);
                                            } else {
                                                o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(addressItem);
                                            }
                                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, "修改成功");
                                        } else {
                                            o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(addressItem);
                                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, "已添加");
                                        }
                                    }
                                    break;
                                case 1:
                                    O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3180O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3181O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3182O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = false;
                                    break;
                                default:
                                    O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.getClass();
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.f3185O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o(6, LivePlayActivity.f2963O0000Ooo0o00000O000OOoO00Oo0o0o0OooO0oOO);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.dismiss();
                                    break;
                            }
                        }
                    });
                    final int i3 = 1;
                    imageView5.setOnClickListener(new View.OnClickListener() { // from class: com.github.tvbox.osc.ui.dialog.O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view) {
                            switch (i3) {
                                case 0:
                                    O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    String strTrim = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3180O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.getText().toString().trim();
                                    String strTrim2 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3181O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.getText().toString().trim();
                                    AddressItem addressItem = new AddressItem();
                                    if (TextUtils.isEmpty(strTrim2)) {
                                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, "请输入地址后保存");
                                    } else {
                                        if (strTrim.isEmpty()) {
                                            strTrim = strTrim2;
                                        }
                                        addressItem.setLiveUrl(strTrim2);
                                        addressItem.setLiveUrlName(strTrim);
                                        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3182O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                                        boolean z = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                                        ArrayList<AddressItem> arrayList3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.f3183O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                                        if (!z && arrayList3.contains(addressItem)) {
                                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, "列表已存在相同名称");
                                        } else if (o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo) {
                                            AddressItem addressItem2 = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1201O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                                            int iIndexOf = arrayList3.indexOf(addressItem2);
                                            if (iIndexOf != -1) {
                                                for (AddressItem addressItem3 : arrayList3) {
                                                    if (!addressItem3.equals(addressItem2) && addressItem3.getLiveUrlName().equals(strTrim)) {
                                                        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(2, "列表已存在相同名称");
                                                        break;
                                                    }
                                                }
                                                arrayList3.set(iIndexOf, addressItem);
                                                o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.notifyItemChanged(iIndexOf);
                                                o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo4.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = false;
                                                O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                                                Hawk.put("live_json_list", arrayList3);
                                            } else {
                                                o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(addressItem);
                                            }
                                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, "修改成功");
                                        } else {
                                            o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO2.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(addressItem);
                                            O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O00000OOoOOO00O00o0ooooooooO000ooooO0000(0, "已添加");
                                        }
                                    }
                                    break;
                                case 1:
                                    O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3180O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3181O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setText("");
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO3.f3182O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.f1199O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = false;
                                    break;
                                default:
                                    O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.getClass();
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.f3185O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o(6, LivePlayActivity.f2963O0000Ooo0o00000O000OOoO00Oo0o0o0OooO0oOO);
                                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO4.dismiss();
                                    break;
                            }
                        }
                    });
                    if (C0015.f6 * (C0013.f2 % 3716) <= 0) {
                        C0014.m223();
                        editText = editText2;
                        editText2 = editText;
                        iM552 = C0015.m552("ۧۤۥ");
                    } else {
                        iM552 = (C0017.f10 + C0015.f6) ^ 1755533;
                    }
                    break;
                case 1749732:
                    o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2.setHasStableIds(true);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3182O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2;
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 91;
                        iM552 = C0014.m221("ۤۡۨ");
                    } else {
                        o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                        o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0;
                        iM552 = C0017.m657("۟ۡۢ");
                    }
                    break;
                case 1750563:
                    TextView textView7 = (TextView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.tvAddress);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3180O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = (EditText) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.input_liveName);
                    if ((C0014.f3 ^ (C0014.f3 + 7416)) <= 0) {
                        C0016.m649();
                        textView3 = textView7;
                        iM552 = C0013.m152("۠۠");
                    } else {
                        textView3 = textView7;
                        iM552 = (C0017.f10 - C0014.f3) + 1747458;
                    }
                    break;
                case 1750693:
                    this.f3297O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.show();
                    if (C0017.f10 % (C0013.f2 - 5712) <= 0) {
                        C0017.f10 = 42;
                        iM552 = C0015.m552("ۧۦ۠");
                    } else {
                        iM552 = (C0014.f3 / C0017.f10) + 1754663;
                    }
                    break;
                case 1750723:
                    O000O00oOo0OO000Oo00o0oo0OO0oO000Oo0OOO0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO(o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1);
                    if (C0014.f3 - (C0017.f10 - 904) > 0) {
                        str3 = "ۤۡۨ";
                        iM552 = C0017.m657(str3);
                    } else {
                        C0014.f3 = 96;
                        textView2 = textView5;
                        textView5 = textView2;
                        iM552 = C0013.m152("ۤۥۣ");
                    }
                    break;
                case 1751563:
                    this.f3297O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1;
                    iM552 = (C0014.f3 ^ (C0015.f6 / 5886)) <= 0 ? C0014.m221("ۨۦۡ") : C0017.m657("ۣۤۦ");
                    break;
                case 1751682:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    arrayList = new ArrayList();
                    iM552 = (C0013.f2 % C0017.f10) + 1754987;
                    break;
                case 1752740:
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3184O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = customRecyclerView2;
                    ImageView imageView6 = (ImageView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.urlTypeButton);
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        imageView4 = imageView6;
                        iM552 = C0016.m643("ۦ۠ۢ");
                    } else {
                        str = "ۡۧۨ";
                        livePlayActivity = livePlayActivity2;
                        imageView4 = imageView6;
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1753448:
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 = new O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0(livePlayActivity2);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0.f3185O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = livePlayActivity2;
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 71;
                        o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0;
                        iM552 = C0017.m657("۟ۡۢ");
                    } else {
                        o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1 = o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0;
                        iM552 = (C0015.f6 % C0016.f9) + 1747207;
                    }
                    break;
                case 1754380:
                    StringBuilder sb2 = new StringBuilder(C0016.m627(f8short, 1942, 16, 2921));
                    sb2.append(str4);
                    sb = sb2;
                    iM552 = (C0016.f9 - C0014.f3) + 1747061;
                    break;
                case 1754536:
                    editText2.setHint(C0013.m171(f8short, 1907, 21, 2267));
                    CustomRecyclerView customRecyclerView3 = (CustomRecyclerView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.mLiveUrlGridView);
                    if (C0013.f2 + (C0013.f2 % (-2336)) >= 0) {
                        C0017.f10 = 10;
                        customRecyclerView2 = customRecyclerView3;
                        iM552 = C0014.m221("ۨۢۨ");
                    } else {
                        o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2;
                        customRecyclerView = customRecyclerView3;
                        o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2 = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
                        customRecyclerView2 = customRecyclerView;
                        iM552 = C0014.m221("ۥۨۧ");
                    }
                    break;
                case 1754567:
                    o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2.f1196O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = -1;
                    o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2.f1197O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = livePlayActivity2;
                    if (C0017.m696() <= 0) {
                        C0013.f2 = 25;
                        str2 = "ۨۦۢ";
                        imageView2 = imageView5;
                        imageView5 = imageView2;
                        iM552 = C0016.m643(str2);
                    } else {
                        iM552 = (C0014.f3 | C0013.f2) + 1748172;
                    }
                    break;
                case 1754593:
                    ArrayList arrayList3 = (ArrayList) Hawk.get(C0013.m171(f8short, 1928, 14, 1980), arrayList);
                    o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.f3183O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = arrayList3;
                    if ((C0016.f9 ^ (C0017.f10 % (-5879))) <= 0) {
                        C0015.f6 = 15;
                        arrayList2 = arrayList3;
                        iM552 = C0016.m643("ۡ۠ۨ");
                    } else {
                        arrayList2 = arrayList3;
                        iM552 = (C0016.f9 + C0016.f9) ^ 1748464;
                    }
                    break;
                case 1754663:
                    break;
                case 1755438:
                    if (C0017.f10 <= 0) {
                        livePlayActivity = livePlayActivity2;
                        str = "۟ۨ۟";
                        livePlayActivity2 = livePlayActivity;
                        iM552 = C0015.m552(str);
                    } else {
                        iM552 = (C0014.f3 / C0015.f6) + 1751563;
                    }
                    break;
                case 1755555:
                    imageView4.setOnClickListener(new O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0(o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1, 1));
                    String str5 = LivePlayActivity.f2963O0000Ooo0o00000O000OOoO00Oo0o0o0OooO0oOO;
                    if (C0016.f9 <= 0) {
                        C0013.m114();
                        str4 = str5;
                        iM552 = C0017.m657("۟ۥ۠");
                    } else {
                        str4 = str5;
                        iM552 = C0014.m221("ۧ۟ۤ");
                    }
                    break;
                case 1755556:
                    ((TextView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.title)).setText(C0014.m239(f8short, 1901, 6, 1056));
                    ImageView imageView7 = (ImageView) o0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO1.findViewById(R.id.ivQRCode);
                    if (C0013.m114() <= 0) {
                        textView = textView4;
                        imageView = imageView7;
                        obj = "۟ۧۤ";
                        textView4 = textView;
                        imageView3 = imageView;
                        iM552 = C0016.m643(obj);
                    } else {
                        imageView3 = imageView7;
                        iM552 = (C0016.f9 * C0016.f9) + 1555199;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0086 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:138:0x007b A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0013. Please report as an issue. */
    public final void O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo(int i) {
        String str;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
        String str2;
        String strM171;
        HashMap map;
        O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
        LivePlayActivity livePlayActivity;
        String str3;
        String str4;
        String strO000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
        String str5;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = null;
        LivePlayActivity livePlayActivity2 = null;
        O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = null;
        String str6 = null;
        String str7 = null;
        HashMap map2 = null;
        HashMap map3 = null;
        boolean z = false;
        JSONException e = null;
        int iM221 = C0014.m221("ۧۥۧ");
        JSONObject jSONObject = null;
        O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = null;
        while (true) {
            switch (iM221) {
                case 56290:
                    strM171 = C0013.m171(f8short, 1958, 13, 1733);
                    if (C0017.f10 - (C0015.f6 - 4693) > 0) {
                        str5 = "ۦۨۨ";
                        str7 = strM171;
                        iM221 = C0014.m221(str5);
                    } else {
                        C0015.m553();
                        str2 = "ۦۡۥ";
                        str7 = strM171;
                        iM221 = C0015.m552(str2);
                    }
                    break;
                case 56322:
                    if (C0017.m696() <= 0) {
                        C0016.m649();
                        iM221 = C0014.m221("۟ۡۢ");
                    } else {
                        iM221 = C0014.m221("ۥۢۡ");
                    }
                    break;
                case 56356:
                    iM221 = (C0015.f6 + C0014.f3) ^ (-1752440);
                    break;
                case 56415:
                    Hawk.put(str7, map3);
                    iM221 = C0013.m114() <= 0 ? C0016.m643("ۤۦۦ") : C0014.m221("ۥۢۡ");
                    break;
                case 56482:
                case 1748739:
                    break;
                case 56483:
                    map3.clear();
                    if (C0015.f6 / (C0016.f9 ^ (-1744)) != 0) {
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                        livePlayActivity = livePlayActivity2;
                        iM221 = C0013.m152("۠ۨ۠");
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        iM221 = (C0014.f3 - C0013.f2) ^ 1751545;
                    }
                    break;
                case 1747710:
                case 1751716:
                    if (C0015.f6 >= 0) {
                        str3 = "ۦۣ";
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                    } else {
                        str3 = "ۢۥ۠";
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                    }
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                    iM221 = C0017.m657(str3);
                    break;
                case 1747928:
                    strO000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO();
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1.getClass();
                    str4 = "۟ۡ";
                    str6 = strO000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    iM221 = C0016.m643(str4);
                    break;
                case 1748892:
                    iM221 = (C0013.f2 ^ C0016.f9) + 1754621;
                    break;
                case 1749640:
                    try {
                        map3.put(str6, jSONObject);
                        if (C0013.f2 - (C0014.f3 | (-2991)) <= 0) {
                            C0014.m223();
                            iM221 = C0017.m657("ۢۥ۠");
                        } else {
                            iM221 = (C0014.f3 / C0016.f9) ^ 56357;
                        }
                    } catch (JSONException e2) {
                        e = e2;
                        str2 = "۠ۡ۟";
                        strM171 = str7;
                        str7 = strM171;
                        iM221 = C0015.m552(str2);
                    }
                    break;
                case 1749757:
                    e.printStackTrace();
                    iM221 = (C0013.f2 - C0013.f2) + 1754661;
                    break;
                case 1749818:
                case 1752484:
                    iM221 = (C0016.f9 * C0017.f10) ^ 2044870;
                    break;
                case 1749857:
                    boolean zO0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000();
                    JSONObject jSONObject2 = new JSONObject();
                    if (C0016.f9 <= 0) {
                        C0015.m553();
                        iM221 = C0014.m221("ۤ۟ۢ");
                        jSONObject = jSONObject2;
                        z = zO0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    } else {
                        iM221 = (C0014.f3 % C0013.f2) + 1753531;
                        jSONObject = jSONObject2;
                        z = zO0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    }
                    break;
                case 1751492:
                    Hawk.put(C0014.m239(f8short, 1973, 4, 873), Integer.valueOf(i));
                    iM221 = (C0016.f9 - C0017.f10) ^ (-56794);
                    break;
                case 1751495:
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                    iM221 = (C0014.f3 ^ C0015.f6) + 1751904;
                    break;
                case 1751589:
                    if (C0015.m553() >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("۟ۡۨ");
                    } else {
                        iM221 = C0015.m552("ۧۧۢ");
                    }
                    break;
                case 1751594:
                    livePlayActivity = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = livePlayActivity.f2976O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                    if (C0017.f10 <= 0) {
                        iM221 = C0015.m552("ۦۨۦ");
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        iM221 = C0013.m152("۠ۨ۠");
                        o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                        livePlayActivity2 = livePlayActivity;
                    }
                    break;
                case 1751620:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    if (C0015.f6 % (C0014.f3 - 7404) >= 0) {
                        C0015.f6 = 48;
                    } else {
                        iM221 = (C0014.f3 + C0016.f9) ^ 57266;
                    }
                    break;
                case 1752548:
                    if (C0017.f10 <= 0) {
                        C0015.m553();
                        iM221 = C0013.m152("ۣۢ");
                    } else {
                        iM221 = (C0013.f2 * C0016.f9) + 1927725;
                    }
                    break;
                case 1752617:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.getClass();
                    map = (HashMap) Hawk.get(str7, map2);
                    map3 = map;
                    iM221 = C0016.m643("ۢۨۧ");
                    break;
                case 1752673:
                    jSONObject.put(C0017.m697(f8short, 1971, 2, 3226), i);
                    if ((C0016.f9 | (C0017.f10 + 2728)) <= 0) {
                        C0017.f10 = 41;
                        strM171 = str7;
                        str5 = "ۦۨۨ";
                        str7 = strM171;
                    } else {
                        str5 = "ۢۡۧ";
                    }
                    iM221 = C0014.m221(str5);
                    break;
                case 1753482:
                    if (C0014.f3 + (C0014.f3 - 3062) >= 0) {
                        C0014.m223();
                        str4 = "ۧۥ۠";
                        strO000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = str6;
                        str6 = strO000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                        iM221 = C0016.m643(str4);
                    } else {
                        iM221 = C0013.m152("ۦۨۨ");
                    }
                    break;
                case 1753577:
                case 1753664:
                    if (C0013.f2 >= 0) {
                        str = "۠۟ۡ";
                        iM221 = C0015.m552(str);
                    } else {
                        iM221 = (C0013.f2 % C0016.f9) + 1755055;
                    }
                    break;
                case 1753700:
                    if (z) {
                        str3 = "ۥۦۢ";
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM221 = C0017.m657(str3);
                    } else if (C0015.m553() >= 0) {
                        C0014.m223();
                        iM221 = C0013.m152("۟ۡۨ");
                    } else {
                        iM221 = C0015.m552("ۧۧۢ");
                    }
                    break;
                case 1753702:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo();
                    HashMap map4 = new HashMap();
                    iM221 = (C0017.f10 * C0013.f2) + 2076091;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                    map2 = map4;
                    break;
                case 1754569:
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
                    if (o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO != null) {
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM221 = (C0014.f3 ^ C0015.f6) + 1751904;
                    } else {
                        str3 = "ۥۧ";
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM221 = C0017.m657(str3);
                    }
                    break;
                case 1754626:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    str = "ۤ۟۟";
                    iM221 = C0015.m552(str);
                    break;
                case 1754661:
                    livePlayActivity2.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O();
                    LivePlayActivity.f2960O0000OoOo00O0OO0o00OO0ooOOo0ooo0O0ooooOo.setVisibility(8);
                    if (C0016.f9 % (C0013.f2 ^ 4547) > 0) {
                        str2 = "ۣۡۥ";
                        strM171 = str7;
                        str7 = strM171;
                        iM221 = C0015.m552(str2);
                    } else {
                        C0014.m223();
                        map = map3;
                        map3 = map;
                        iM221 = C0016.m643("ۢۨۧ");
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x01b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x01b5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x010f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x0103 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0014. Please report as an issue. */
    public final void O00000O00oOOo000000OOOo00OOOo0OooOO00OO0(int i) {
        String str;
        Object obj;
        int i2;
        int i3;
        int i4;
        int i5;
        VideoView videoView;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
        String str2;
        int i6 = 0;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = null;
        VideoView videoView2 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
        int i7 = 0;
        int i8 = 0;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        int iM221 = C0014.m221("ۤۢ۠");
        LivePlayActivity livePlayActivity = null;
        O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = null;
        while (true) {
            switch (iM221) {
                case 56352:
                    if (i9 != -1) {
                        iM221 = (C0014.f3 * C0017.f10) + 1291193;
                    } else {
                        str2 = "ۢۢۧ";
                        i11 = i6;
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 56390:
                    if ((C0016.f9 ^ (C0014.f3 | 2717)) <= 0) {
                        str = "ۧۥ۟";
                        iM221 = C0014.m221(str);
                    } else {
                        iM221 = C0015.m552("ۢۦۢ");
                    }
                    break;
                case 56475:
                    i9 = i8;
                    iM221 = C0014.m221("ۡۡ");
                    break;
                case 1747840:
                    videoView = livePlayActivity.f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.f954O00000OOoOOO00O00o0ooooooooO000ooooO0000;
                    if (C0015.m553() >= 0) {
                        C0014.f3 = 43;
                        iM221 = C0017.m657("ۡۡۧ");
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                        videoView2 = videoView;
                    } else {
                        iM221 = C0017.m657("ۦۨۥ");
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                        videoView2 = videoView;
                    }
                    break;
                case 1747898:
                    if (C0014.f3 % (C0014.f3 - 9990) <= 0) {
                        C0014.m223();
                        iM221 = C0016.m643("ۨ۠ۡ");
                    } else {
                        iM221 = (C0017.f10 ^ C0016.f9) + 1747280;
                    }
                    break;
                case 1747935:
                    LivePlayActivity livePlayActivity2 = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1 = livePlayActivity2.f2976O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                    iM221 = (C0017.f10 | C0015.f6) ^ (-1747843);
                    livePlayActivity = livePlayActivity2;
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = o000000ooO00OO0OoOO0OO0o00000oo000oo0oO1;
                    break;
                case 1748679:
                    videoView2.setScreenScaleType(i11);
                    O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.f191O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = i11;
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        iM221 = C0015.m552("ۣۤۧ");
                    } else {
                        str = "ۧ۟ۢ";
                        iM221 = C0014.m221(str);
                    }
                    break;
                case 1748802:
                    iM221 = (C0014.f3 * C0017.f10) + 1291193;
                    break;
                case 1748826:
                case 1752705:
                    if (C0017.f10 > 0) {
                        str = "ۡۡ";
                        iM221 = C0014.m221(str);
                    } else {
                        C0017.f10 = 13;
                        str2 = "ۡۡ۠";
                        iM221 = C0013.m152(str2);
                    }
                    break;
                case 1749671:
                    if ((C0016.f9 | (C0015.f6 % 2191)) >= 0) {
                        C0014.f3 = 59;
                        iM221 = C0014.m221("ۡۡ");
                    } else {
                        iM221 = (C0017.f10 - C0016.f9) ^ 1751995;
                    }
                    break;
                case 1749790:
                    i8 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f919O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                    iM221 = (C0016.f9 - C0017.f10) + 56854;
                    break;
                case 1751586:
                    O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
                    if (C0016.f9 <= 0) {
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                        iM221 = C0013.m152("ۦ۟ۡ");
                        i6 = i;
                    } else {
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                        obj = "ۣۧۧ";
                        i2 = i;
                        i3 = i10;
                        i4 = i9;
                        iM221 = C0017.m657(obj);
                        i6 = i2;
                        i10 = i3;
                        i9 = i4;
                    }
                    break;
                case 1751744:
                case 1755400:
                    if (C0017.f10 + (C0013.f2 | 8172) <= 0) {
                        C0016.f9 = 21;
                        iM221 = C0014.m221("ۦۣ");
                    } else {
                        iM221 = (C0017.f10 ^ C0013.f2) ^ (-1748092);
                    }
                    break;
                case 1752454:
                    if (i7 != -1) {
                        if (C0016.f9 % (C0013.f2 - 5952) <= 0) {
                            i5 = i10;
                            i4 = i7;
                            obj = "ۥۣ۟";
                            i2 = i6;
                            i3 = i5;
                            iM221 = C0017.m657(obj);
                            i6 = i2;
                            i10 = i3;
                            i9 = i4;
                        } else {
                            iM221 = (C0015.f6 % C0017.f10) + 1756391;
                            i9 = i7;
                        }
                    } else if ((C0016.f9 ^ (C0014.f3 | 2717)) <= 0) {
                        str = "ۧۥ۟";
                        iM221 = C0014.m221(str);
                    } else {
                        iM221 = C0015.m552("ۢۦۢ");
                    }
                    break;
                case 1752577:
                    if ((C0017.f10 | (C0013.f2 / 7527)) <= 0) {
                        iM221 = C0013.m152("ۨۨ۠");
                        i11 = i10;
                    } else {
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        videoView = videoView2;
                        i11 = i10;
                        iM221 = C0017.m657("ۡۡۧ");
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                        videoView2 = videoView;
                    }
                    break;
                case 1752677:
                case 1754378:
                    break;
                case 1753416:
                    i5 = i9;
                    i4 = i9;
                    obj = "ۥۣ۟";
                    i2 = i6;
                    i3 = i5;
                    iM221 = C0017.m657(obj);
                    i6 = i2;
                    i10 = i3;
                    i9 = i4;
                    break;
                case 1753603:
                    Hawk.put(C0017.m697(f8short, 1977, 4, 2668), Integer.valueOf(i6));
                    i7 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O;
                    iM221 = C0016.m643("ۥ۟۠");
                    break;
                case 1753699:
                    o000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.getClass();
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    if (C0015.f6 - (C0017.f10 * (-7662)) <= 0) {
                        C0016.m649();
                        iM221 = C0015.m552("ۢۨ");
                    } else {
                        str = "ۦۥۢ";
                        iM221 = C0014.m221(str);
                    }
                    break;
                case 1754376:
                    iM221 = C0015.m552("ۤۢ۠");
                    break;
                case 1754627:
                    if (o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO == null) {
                        if (C0016.f9 <= 0) {
                            C0017.f10 = 64;
                            iM221 = C0016.m643("ۥ۟۠");
                        } else {
                            iM221 = (C0017.f10 - C0013.f2) + 1751462;
                        }
                    } else if (C0014.f3 % (C0014.f3 - 9990) <= 0) {
                        C0014.m223();
                        iM221 = C0016.m643("ۨ۠ۡ");
                    } else {
                        iM221 = (C0017.f10 ^ C0016.f9) + 1747280;
                    }
                    break;
                case 1755616:
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 38;
                        iM221 = C0014.m221("ۢۢۧ");
                    } else {
                        iM221 = (C0017.f10 | C0013.f2) + 1752842;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0044  */
    /* JADX WARN: Code duplicated, block: B:17:0x004c  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000d. Please report as an issue. */
    public final void O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00() {
        String str;
        LivePlayActivity livePlayActivity;
        String str2;
        String str3;
        O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00;
        String str4;
        String str5;
        int iM643 = C0016.m643("ۢۧۥ");
        O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01 = null;
        O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = null;
        LivePlayActivity livePlayActivity2 = null;
        O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02 = null;
        O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O03 = null;
        O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = null;
        while (true) {
            switch (iM643) {
                case 56293:
                    break;
                case 56483:
                    this.f3294O00000OOoOOO00O00o0ooooooooO000ooooO0000.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o();
                    if (C0016.f9 <= 0) {
                        C0017.f10 = 40;
                        iM643 = C0016.m643("۠ۤۦ");
                    } else {
                        str3 = "ۧۢۧ";
                        iM643 = C0014.m221(str3);
                    }
                    break;
                case 1747657:
                    this.f3294O00000OOoOOO00O00o0ooooooooO000ooooO0000 = o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O03;
                    str3 = "ۥۦۣ";
                    iM643 = C0014.m221(str3);
                    break;
                case 1747684:
                    O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = this.f3303O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
                    if (C0015.f6 >= 0) {
                        iM643 = C0016.m643("ۧۢۧ");
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                    } else {
                        iM643 = (C0014.f3 ^ C0014.f3) + 1752705;
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                    }
                    break;
                case 1747745:
                    O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O04 = new O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00(livePlayActivity2);
                    iM643 = C0017.f10 + C0014.f3 + 1746273;
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O03 = o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O04;
                    break;
                case 1747810:
                    O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001 = livePlayActivity2.f3007O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                    if ((C0015.f6 | (C0015.f6 ^ 5884)) >= 0) {
                        iM643 = C0014.m221("ۥۦۦ");
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                    } else {
                        iM643 = C0013.m152("۠۠ۤ");
                        o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo001;
                    }
                    break;
                case 1747932:
                    if (o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02 != null) {
                        if (C0016.m649() >= 0) {
                            str5 = "ۧ۠ۧ";
                        } else {
                            str5 = "ۥۨ";
                        }
                        iM643 = C0015.m552(str5);
                    } else if (C0015.f6 - (C0013.f2 + 2885) >= 0) {
                        C0017.m696();
                        iM643 = C0017.m657("ۥۣۧ");
                    } else {
                        iM643 = C0015.f6 + C0015.f6 + 1749295;
                    }
                    break;
                case 1749824:
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 = this.f3294O00000OOoOOO00O00o0ooooooooO000ooooO0000;
                    iM643 = C0015.m552("ۤۤۨ");
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02 = o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00;
                    break;
                case 1750630:
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01.getClass();
                    if (C0013.f2 / (C0013.f2 + 9857) != 0) {
                        C0013.m114();
                    }
                    str4 = "ۦۣۥ";
                    iM643 = C0013.m152(str4);
                    break;
                case 1751656:
                    livePlayActivity = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    if (C0014.f3 - (C0013.f2 | (-6943)) <= 0) {
                        C0014.m223();
                        iM643 = C0015.m552("۠ۨۤ");
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        str2 = "۠ۨۤ";
                        iM643 = C0015.m552(str2);
                        livePlayActivity2 = livePlayActivity;
                    }
                    break;
                case 1752674:
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O03.f3229O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.requestFocus();
                    if (C0016.f9 % (C0016.f9 ^ (-7387)) > 0) {
                        str4 = "ۥۨ";
                        iM643 = C0013.m152(str4);
                    } else {
                        C0017.m696();
                        o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 = o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02;
                        iM643 = C0015.m552("ۤۤۨ");
                        o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O02 = o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00;
                    }
                    break;
                case 1752677:
                    livePlayActivity2.f3007O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.post(o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    if (C0016.m649() >= 0) {
                        str2 = "۠۟ۨ";
                        livePlayActivity = livePlayActivity2;
                        iM643 = C0015.m552(str2);
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        iM643 = C0016.f9 + C0016.f9 + 55409;
                    }
                    break;
                case 1752705:
                    o000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.removeCallbacks(o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    iM643 = C0017.f10 + C0017.f10 + 1751035;
                    break;
                case 1753544:
                    O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O(new O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01, 13));
                    if (C0014.m223() <= 0) {
                        iM643 = C0016.m643("ۢۧۥ");
                    } else {
                        str = "۠ۤۦ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1754437:
                    if (C0017.f10 - (C0014.f3 * 7235) >= 0) {
                        C0016.m649();
                        str3 = "ۢۡ۠";
                        iM643 = C0014.m221(str3);
                    } else {
                        iM643 = (C0013.f2 / C0015.f6) + 1749824;
                    }
                    break;
                case 1754476:
                    o0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O01 = this.f3294O00000OOoOOO00O00o0ooooooooO000ooooO0000;
                    if (C0013.f2 - (C0016.f9 ^ 1803) >= 0) {
                        C0016.f9 = 48;
                        str = "۟ۤ";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = (C0013.f2 * C0013.f2) ^ 1632258;
                    }
                    break;
                case 1755495:
                    if (C0016.m649() >= 0) {
                        str5 = "ۧ۠ۧ";
                    } else {
                        str5 = "ۥۨ";
                    }
                    iM643 = C0015.m552(str5);
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:197:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:198:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:208:0x009a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:211:0x01ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:213:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:214:0x0237 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:221:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:224:0x00fb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:233:0x01d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:249:0x0230 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x02be A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:255:0x02b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:95:0x025e  */
    /* JADX WARN: Code duplicated, block: B:96:0x0263  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0014. Please report as an issue. */
    public final void O00000OOoOOO00O00o0ooooooooO000ooooO0000(int i) {
        String str;
        int i2;
        LivePlayActivity livePlayActivity;
        String str2;
        String str3;
        String str4;
        String str5;
        int i3;
        String str6;
        String str7;
        String str8;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
        String str9;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2 = null;
        LivePlayActivity livePlayActivity2 = null;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo = null;
        ArrayList arrayList = null;
        int i4 = 0;
        int i5 = 0;
        int iM643 = C0016.m643("۟ۢۥ");
        int i6 = 0;
        while (true) {
            switch (iM643) {
                case 56381:
                    iM643 = C0014.f3 * (C0017.f10 / (-489)) >= 0 ? C0013.m152("ۨۡ") : (C0015.f6 % C0013.f2) + 1755750;
                    break;
                case 56388:
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        iM643 = C0013.m152("ۤ۠ۨ");
                    } else {
                        str8 = "ۥۨ۟";
                        iM643 = C0013.m152(str8);
                    }
                    break;
                case 56575:
                    i2 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                    if (i2 == -1) {
                        i4 = i2;
                        iM643 = (C0013.f2 * C0015.f6) ^ 1994112;
                    } else if (C0016.m649() >= 0) {
                        i4 = i2;
                        iM643 = C0016.m643("ۤۧۦ");
                    } else {
                        i4 = i2;
                        iM643 = (C0014.f3 / C0015.f6) ^ 1755337;
                    }
                    break;
                case 56576:
                    if (C0015.f6 * C0013.f2 * 8923 >= 0) {
                        C0013.m114();
                        str8 = "ۢۧۤ";
                        iM643 = C0013.m152(str8);
                    } else {
                        iM643 = (C0014.f3 % C0017.f10) + 1754002;
                    }
                    break;
                case 1746786:
                    if (i != -1) {
                        livePlayActivity = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        if (i < livePlayActivity.f2972O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.size()) {
                            if (C0016.f9 - (C0013.f2 - 7178) <= 0) {
                                str6 = "ۨۦۢ";
                                livePlayActivity2 = livePlayActivity;
                            } else {
                                str6 = "ۥۨۢ";
                                livePlayActivity2 = livePlayActivity;
                            }
                            iM643 = C0017.m657(str6);
                        } else if (C0013.f2 * (C0013.f2 - 3824) <= 0) {
                            str3 = "ۧ۠ۤ";
                            livePlayActivity2 = livePlayActivity;
                            iM643 = C0017.m657(str3);
                        } else {
                            livePlayActivity2 = livePlayActivity;
                            iM643 = 1752160 + (C0015.f6 % C0013.f2);
                        }
                    } else if ((C0015.f6 ^ (C0015.f6 / 4544)) >= 0) {
                        iM643 = C0013.m152("ۦۢۦ");
                    } else {
                        str6 = "ۡۦۣ";
                        iM643 = C0017.m657(str6);
                    }
                    break;
                case 1746815:
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 75;
                        str5 = "ۢۧۥ";
                        i3 = i5;
                    } else {
                        str5 = "۟ۢۥ";
                        i3 = i5;
                    }
                    i5 = i3;
                    iM643 = C0014.m221(str5);
                    break;
                case 1746847:
                    if (C0013.f2 < 0) {
                        str8 = "ۢۦ";
                        iM643 = C0013.m152(str8);
                    } else {
                        C0017.f10 = 38;
                        str7 = "ۡۧۤ";
                        iM643 = C0017.m657(str7);
                    }
                    break;
                case 1746876:
                case 1748702:
                case 1750754:
                case 1752551:
                case 1752675:
                    if ((C0015.f6 ^ (C0015.f6 / 4544)) >= 0) {
                        iM643 = C0013.m152("ۦۢۦ");
                    } else {
                        str6 = "ۡۦۣ";
                        iM643 = C0017.m657(str6);
                    }
                    break;
                case 1747714:
                    if (C0016.m649() < 0) {
                        str8 = "ۢ۠۟";
                        iM643 = C0013.m152(str8);
                    } else {
                        str4 = "ۦۥۣ";
                        iM643 = C0017.m657(str4);
                    }
                    break;
                case 1747781:
                    this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(Math.max(0, LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f945O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 - 4));
                    if (C0017.m696() <= 0) {
                        C0016.f9 = 25;
                        iM643 = C0016.m643("ۡ۠ۡ");
                    } else {
                        str5 = "ۡ۠ۡ";
                        i3 = i5;
                        i5 = i3;
                        iM643 = C0014.m221(str5);
                    }
                    break;
                case 1747811:
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2.getClass();
                    i3 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                    O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO = i;
                    if ((C0015.f6 ^ (C0014.f3 / 5552)) >= 0) {
                        C0013.m114();
                        i5 = i3;
                        iM643 = C0016.m643("ۨۡۨ");
                    } else {
                        str5 = "۠ۨۧ";
                        i5 = i3;
                        iM643 = C0014.m221(str5);
                    }
                    break;
                case 1747929:
                    i2 = i4;
                    i4 = i2;
                    iM643 = (C0013.f2 * C0015.f6) ^ 1994112;
                    break;
                case 1747935:
                    if (i5 != -1) {
                        if ((C0017.f10 ^ (C0016.f9 | (-9265))) >= 0) {
                            C0016.f9 = 85;
                            iM643 = C0015.m552("ۢۦ");
                        } else {
                            iM643 = (C0015.f6 * C0014.f3) + 2184973;
                        }
                    } else if (C0017.f10 - (C0017.f10 % (-8094)) != 0) {
                        C0017.f10 = 36;
                        str2 = "ۣۢۧ";
                        iM643 = C0017.m657(str2);
                    } else {
                        iM643 = C0017.m657("ۨۧ");
                    }
                    break;
                case 1748641:
                    f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = -1;
                    if (C0016.f9 % (C0015.f6 ^ 618) <= 0) {
                        C0015.m553();
                        iM643 = C0015.m552("۠ۤۧ");
                    } else {
                        str3 = "ۤۤۢ";
                        livePlayActivity = livePlayActivity2;
                        livePlayActivity2 = livePlayActivity;
                        iM643 = C0017.m657(str3);
                    }
                    break;
                case 1748642:
                    f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f945O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
                    iM643 = C0017.m657("ۡۦۣ");
                    break;
                case 1748648:
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2.notifyItemChanged(i5);
                    iM643 = (C0013.f2 * C0014.f3) + 278397;
                    break;
                case 1748671:
                    livePlayActivity = livePlayActivity2;
                    if (C0016.f9 - (C0013.f2 - 7178) <= 0) {
                        str6 = "ۨۦۢ";
                        livePlayActivity2 = livePlayActivity;
                    } else {
                        str6 = "ۥۨۢ";
                        livePlayActivity2 = livePlayActivity;
                    }
                    iM643 = C0017.m657(str6);
                    break;
                case 1748704:
                    if (C0013.m114() <= 0) {
                        C0014.m223();
                        iM643 = C0015.m552("۠ۨۡ");
                    } else {
                        iM643 = (C0014.f3 | C0013.f2) ^ (-1750891);
                    }
                    break;
                case 1748830:
                    break;
                case 1749601:
                    O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
                    if (o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO != null) {
                        this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.f945O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000, true, true);
                        str7 = "ۣ۠ۨ";
                        iM643 = C0017.m657(str7);
                    } else if ((C0015.f6 ^ (C0015.f6 / 4544)) >= 0) {
                        iM643 = C0013.m152("ۦۢۦ");
                    } else {
                        str6 = "ۡۦۣ";
                        iM643 = C0017.m657(str6);
                    }
                    break;
                case 1749727:
                    o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.notifyDataSetChanged();
                    if (i != 0) {
                        if (i != 2) {
                            iM643 = C0013.m114() <= 0 ? C0014.m221("ۨۧۥ") : (C0013.f2 | C0017.f10) + 1753653;
                        } else if (C0013.f2 < 0) {
                            C0017.f10 = 38;
                            str7 = "ۡۧۤ";
                            iM643 = C0017.m657(str7);
                        } else {
                            str8 = "ۢۦ";
                            iM643 = C0013.m152(str8);
                        }
                    } else if (C0016.m649() < 0) {
                        str4 = "ۦۥۣ";
                        iM643 = C0017.m657(str4);
                    } else {
                        str8 = "ۢ۠۟";
                        iM643 = C0013.m152(str8);
                    }
                    break;
                case 1751495:
                case 1753445:
                    if (C0016.f9 - (C0014.f3 - 1748) <= 0) {
                        C0016.f9 = 31;
                        iM643 = C0017.m657("ۧۦۡ");
                    } else {
                        str2 = "ۣۤۨ";
                        iM643 = C0017.m657(str2);
                    }
                    break;
                case 1751532:
                    if (C0013.f2 >= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("۟ۢۥ");
                    } else {
                        iM643 = (C0013.f2 + C0015.f6) ^ (-1754453);
                    }
                    break;
                case 1751650:
                    if (C0013.f2 + (C0014.f3 * 3458) <= 0) {
                        str = "ۢۤۡ";
                        iM643 = C0015.m552(str);
                    } else {
                        iM643 = C0016.m643("ۡۢ۟");
                    }
                    break;
                case 1751747:
                    if (C0017.f10 - (C0017.f10 % (-8094)) != 0) {
                        C0017.f10 = 36;
                        str2 = "ۣۢۧ";
                        iM643 = C0017.m657(str2);
                    } else {
                        iM643 = C0017.m657("ۨۧ");
                    }
                    break;
                case 1751775:
                    if (i6 < O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f882O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.size()) {
                        this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(i6, ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0) O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f882O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.get(i6)).f915O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0, false);
                        if (C0013.m114() <= 0) {
                            C0017.f10 = 72;
                            iM643 = C0017.m657("ۡۦۣ");
                        } else {
                            iM643 = C0017.f10 + C0013.f2 + 1752152;
                        }
                    } else if (C0014.f3 * (C0017.f10 / (-489)) >= 0) {
                    }
                    break;
                case 1751779:
                    iM643 = (C0017.f10 / C0017.f10) ^ 1746877;
                    break;
                case 1752579:
                    i6++;
                    iM643 = C0014.f3 % (C0017.f10 % (-5271)) <= 0 ? C0014.m221("ۥۢۤ") : (C0017.f10 * C0014.f3) + 1293184;
                    break;
                case 1752732:
                    str6 = "ۣۤۨ";
                    i6 = 0;
                    iM643 = C0017.m657(str6);
                    break;
                case 1752735:
                    this.f3288O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setVisibility(8);
                    this.f3286O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1363O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO);
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO = this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    if ((C0016.f9 | (C0014.f3 % 5904)) <= 0) {
                        str9 = "ۨ۟۟";
                        o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2 = o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                        iM643 = C0015.m552(str9);
                    } else {
                        o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2 = o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                        iM643 = C0013.f2 + C0014.f3 + 1747642;
                    }
                    break;
                case 1753516:
                    this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(0);
                    if (i == 1 || i == 6) {
                        iM643 = C0014.m221("ۡ۠۠");
                    } else if (C0016.m649() >= 0) {
                        C0016.m649();
                        iM643 = C0015.m552("ۡۢۡ");
                    } else {
                        str4 = "ۣۨ۟";
                        iM643 = C0017.m657(str4);
                    }
                    break;
                case 1753540:
                case 1755336:
                    iM643 = C0014.m221("ۡ۠۠");
                    break;
                case 1754411:
                    ArrayList arrayList2 = O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.f1210O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    arrayList2.clear();
                    arrayList2.addAll(arrayList);
                    if (C0015.f6 / (C0014.f3 % 5935) >= 0) {
                        C0017.m696();
                        iM643 = C0015.m552("۠ۨۧ");
                    } else {
                        str = "ۢۤۡ";
                        iM643 = C0015.m552(str);
                    }
                    break;
                case 1754438:
                    o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo = this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    arrayList = ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) livePlayActivity2.f2972O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.get(i)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.getClass();
                    livePlayActivity = livePlayActivity2;
                    str3 = "ۧ۠ۤ";
                    livePlayActivity2 = livePlayActivity;
                    iM643 = C0017.m657(str3);
                    break;
                case 1754565:
                    f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = 0;
                    str9 = "ۡۢۡ";
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO = o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2;
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2 = o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                    iM643 = C0015.m552(str9);
                    break;
                case 1755337:
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2.notifyItemChanged(i4);
                    str = "ۧۡ۠";
                    iM643 = C0015.m552(str);
                    break;
                case 1755369:
                    this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(0);
                    f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = 0;
                    str = "ۨۧۥ";
                    iM643 = C0015.m552(str);
                    break;
                case 1755407:
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        iM643 = C0016.m643("ۥۨ۟");
                    } else {
                        iM643 = (C0013.f2 / C0017.f10) + 1753445;
                    }
                    break;
                case 1755460:
                    if (i == 8) {
                        str7 = "ۤ۠ۨ";
                        iM643 = C0017.m657(str7);
                    } else if (C0015.f6 * C0013.f2 * 8923 >= 0) {
                        C0013.m114();
                        str8 = "ۢۧۤ";
                        iM643 = C0013.m152(str8);
                    } else {
                        iM643 = (C0014.f3 % C0017.f10) + 1754002;
                    }
                    break;
                case 1755590:
                    if (C0016.f9 % (C0016.f9 * 2678) <= 0) {
                        C0015.m553();
                        iM643 = C0015.m552("ۣ۠ۨ");
                    } else {
                        iM643 = (C0013.f2 * C0014.f3) + 1974497;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0048  */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000f. Please report as an issue. */
    public final void O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO() {
        ViewGroup.LayoutParams layoutParams;
        String str;
        String str2;
        ViewGroup.LayoutParams layoutParams2;
        String str3;
        String str4;
        String str5;
        int iM152 = C0013.m152("ۥۡۦ");
        TextPaint paint = null;
        ViewGroup.LayoutParams layoutParams3 = null;
        ViewGroup.LayoutParams layoutParams4 = null;
        ViewGroup.LayoutParams layoutParams5 = null;
        int i = 0;
        while (true) {
            switch (iM152) {
                case 56291:
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 14;
                        str4 = "۠ۧۡ";
                    } else {
                        str4 = "ۨ۠ۧ";
                    }
                    iM152 = C0016.m643(str4);
                    break;
                case 56506:
                    this.f3304O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0 = new TextView(this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    iM152 = (C0013.f2 ^ C0016.f9) + 1755427;
                    break;
                case 1746695:
                    layoutParams3.width = (int) paint.measureText(C0016.m627(f8short, 1981, 9, 1551));
                    if (C0016.m649() >= 0) {
                        iM152 = C0014.m221("۟۟ۧ");
                    } else {
                        str = "ۣۢۦ";
                        iM152 = C0016.m643(str);
                    }
                    break;
                case 1747749:
                    layoutParams2 = this.f3288O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.getLayoutParams();
                    str2 = "ۦۤۡ";
                    iM152 = C0014.m221(str2);
                    layoutParams4 = layoutParams2;
                    break;
                case 1749850:
                    if (C0015.f6 % (C0017.f10 % (-1911)) >= 0) {
                        str2 = "ۢۢ";
                        layoutParams2 = layoutParams4;
                        iM152 = C0014.m221(str2);
                        layoutParams4 = layoutParams2;
                    } else {
                        iM152 = (C0017.f10 % C0013.f2) + 1752489;
                    }
                    break;
                case 1750631:
                    this.f3287O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.setLayoutParams(layoutParams3);
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 91;
                        iM152 = C0017.m657("ۥۡۦ");
                    } else {
                        str3 = "ۨۢۦ";
                        layoutParams = layoutParams5;
                        iM152 = C0014.m221(str3);
                        layoutParams5 = layoutParams;
                    }
                    break;
                case 1750819:
                    layoutParams5.width = (int) paint.measureText(C0017.m697(f8short, 1990, 9, 2112));
                    iM152 = (C0016.f9 ^ C0014.f3) + 1752547;
                    break;
                case 1752521:
                    paint = this.f3304O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.getPaint();
                    if (C0016.m649() < 0) {
                        str4 = "ۥۤۥ";
                        iM152 = C0016.m643(str4);
                    } else {
                        str5 = "ۦۤۡ";
                        iM152 = C0015.m552(str5);
                    }
                    break;
                case 1752522:
                    if (this.f3304O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0 != null) {
                        if (C0016.f9 <= 0) {
                            C0015.f6 = 14;
                            str4 = "۠ۧۡ";
                        } else {
                            str4 = "ۨ۠ۧ";
                        }
                        iM152 = C0016.m643(str4);
                    } else if ((C0014.f3 ^ (C0016.f9 % 1351)) <= 0) {
                        C0013.m114();
                        iM152 = C0013.m152("ۨۤۢ");
                    } else {
                        iM152 = (C0014.f3 - C0014.f3) + 56506;
                    }
                    break;
                case 1752614:
                    layoutParams3 = this.f3287O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0.getLayoutParams();
                    if (C0013.f2 - (C0016.f9 / 7839) >= 0) {
                        C0016.f9 = 80;
                        iM152 = C0016.m643("ۣۢۦ");
                    } else {
                        str5 = "۟۟ۧ";
                        iM152 = C0015.m552(str5);
                    }
                    break;
                case 1753452:
                    this.f3286O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setLayoutParams(layoutParams5);
                    if (C0015.f6 < 0) {
                        str4 = "۠ۢۧ";
                        iM152 = C0016.m643(str4);
                    } else {
                        C0013.f2 = 88;
                        layoutParams = layoutParams5;
                        str3 = "ۣۨۨ";
                        iM152 = C0014.m221(str3);
                        layoutParams5 = layoutParams;
                    }
                    break;
                case 1753481:
                    this.f3304O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0.setTextSize(0, O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o.f1435O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO + i);
                    if (C0014.f3 / (C0013.f2 | 7644) >= 0) {
                        C0017.f10 = 26;
                        str = "ۨۢۦ";
                        iM152 = C0016.m643(str);
                    } else {
                        iM152 = (C0015.f6 % C0017.f10) + 1753296;
                    }
                    break;
                case 1753571:
                    layoutParams4.width = (int) paint.measureText(C0013.m171(f8short, 1999, 11, 1079));
                    iM152 = C0017.f10 % (C0015.f6 ^ 9664) <= 0 ? C0014.m221("ۦ۠ۦ") : C0017.m657("ۦۤۤ");
                    break;
                case 1753574:
                    this.f3288O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setLayoutParams(layoutParams4);
                    iM152 = C0013.f2 >= 0 ? C0016.m643("ۥۤۥ") : (C0017.f10 * C0014.f3) ^ 1950953;
                    break;
                case 1755375:
                    int iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000();
                    if (C0013.m114() <= 0) {
                        C0017.f10 = 84;
                        iM152 = C0013.m152("ۦۤۤ");
                        i = iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
                    } else {
                        iM152 = C0015.f6 + C0014.f3 + 1753693;
                        i = iO000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
                    }
                    break;
                case 1755436:
                    layoutParams = this.f3286O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.getLayoutParams();
                    if (C0015.m553() >= 0) {
                        C0017.f10 = 74;
                        iM152 = C0014.m221("ۥۡۥ");
                        layoutParams5 = layoutParams;
                    } else {
                        str3 = "ۣۨۨ";
                        iM152 = C0014.m221(str3);
                        layoutParams5 = layoutParams;
                    }
                    break;
                case 1755494:
                    break;
                default:
                    break;
            }
            return;
        }
    }

    public final void O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o() {
        int iM552 = C0015.m552("ۡۧۡ");
        O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = null;
        Handler handler = null;
        while (true) {
            switch (iM552) {
                case 56575:
                    return;
                case 1748614:
                    iM552 = (C0014.f3 % C0014.f3) ^ 1748859;
                    continue;
                case 1748677:
                    handler.removeCallbacks(o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    if (C0015.m553() >= 0) {
                        C0015.f6 = 33;
                        iM552 = C0017.m657("ۡۧۡ");
                    }
                    break;
                case 1748859:
                    Handler handler2 = this.f3293O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
                    if (C0013.m114() <= 0) {
                        iM552 = C0013.m152("ۨۧ");
                        handler = handler2;
                    } else {
                        iM552 = 1752855 + (C0013.f2 | C0013.f2);
                        handler = handler2;
                        continue;
                    }
                    break;
                case 1752461:
                    O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2 = this.f3303O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
                    if (C0014.f3 * (C0014.f3 - 534) <= 0) {
                        iM552 = C0013.m152("ۡ۟ۤ");
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                    } else {
                        iM552 = C0013.m152("ۡۡۥ");
                        o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO2;
                        continue;
                    }
                    break;
                case 1755558:
                    handler.postDelayed(o0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO, Renderer.DEFAULT_DURATION_TO_PROGRESS_US);
                    if (C0015.f6 / (C0016.f9 - 184) >= 0) {
                        C0014.f3 = 22;
                    } else {
                        iM552 = (C0017.f10 | C0015.f6) + 56578;
                    }
                    break;
                default:
                    continue;
            }
            iM552 = C0017.m657("ۨۦۤ");
        }
    }

    /* JADX WARN: Code duplicated, block: B:234:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:235:0x0089 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:240:0x03c4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:251:0x0146 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:252:0x013c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:259:0x01cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:261:0x01c2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:279:0x03bd A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0030. Please report as an issue. */
    public final void O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o(int i) {
        int i2;
        ArrayList arrayList;
        ArrayList arrayList2;
        String str;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i3;
        int i4;
        LivePlayActivity livePlayActivity;
        String str2;
        int i5;
        String str3;
        Object obj;
        int i6;
        String str4;
        int i7;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
        String str5;
        PopupWindow popupWindow;
        String str6;
        String str7;
        ArrayList arrayList5;
        String str8;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
        String str9;
        String str10;
        ArrayList arrayList6;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
        String str11;
        int i8 = 0;
        LivePlayActivity livePlayActivity2 = null;
        PopupWindow popupWindow2 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = null;
        ArrayList arrayList7 = null;
        ArrayList arrayList8 = null;
        ArrayList arrayList9 = null;
        int i9 = 0;
        int i10 = 0;
        int i11 = 0;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo = null;
        ArrayList arrayList10 = null;
        ArrayList arrayList11 = null;
        ArrayList arrayList12 = null;
        ArrayList arrayList13 = null;
        int i12 = 0;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = null;
        int i13 = 0;
        int i14 = 0;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2 = null;
        Handler handler = null;
        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3 = null;
        int i15 = 0;
        int iM657 = C0017.m657("ۣ۠۠");
        while (true) {
            switch (iM657) {
                case 56322:
                    if (C0013.f2 >= 0) {
                        C0017.f10 = 34;
                        str = "ۨ۟ۥ";
                        arrayList3 = arrayList12;
                        arrayList4 = arrayList13;
                        i3 = i12;
                        i4 = i13;
                        arrayList12 = arrayList3;
                        arrayList13 = arrayList4;
                        i12 = i3;
                        iM657 = C0014.m221(str);
                        i14 = i4;
                    } else {
                        iM657 = C0014.f3 + C0016.f9 + 1748759;
                        i14 = i13;
                    }
                    break;
                case 56359:
                case 1752580:
                    str10 = "ۡ۟ۤ";
                    iM657 = C0017.m657(str10);
                    break;
                case 56390:
                case 1748616:
                    if (C0017.m696() <= 0) {
                        C0016.f9 = 48;
                        str3 = "ۥۧ۠";
                        iM657 = C0016.m643(str3);
                    } else {
                        iM657 = (C0013.f2 - C0017.f10) + 1753919;
                    }
                    break;
                case 56416:
                    this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.update();
                    int visibility = livePlayActivity2.f2978O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O.getVisibility();
                    Handler handler2 = this.f3293O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
                    if ((C0013.f2 | (C0016.f9 % (-146))) >= 0) {
                        C0015.m553();
                        handler = handler2;
                        i15 = visibility;
                        iM657 = C0016.m643("ۤۢۦ");
                    } else {
                        handler = handler2;
                        i15 = visibility;
                        iM657 = (C0016.f9 - C0014.f3) + 1748053;
                    }
                    break;
                case 56545:
                    iM657 = (C0017.f10 ^ (C0015.f6 ^ (-7013))) <= 0 ? C0013.m152("ۢۢۢ") : C0016.m643("ۣۨ");
                    break;
                case 56571:
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList7.get(2)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = arrayList13;
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO = this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.getClass();
                    if (C0017.f10 <= 0) {
                        str8 = "ۣۣ";
                        arrayList5 = arrayList11;
                        o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2 = o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                        arrayList11 = arrayList5;
                        iM657 = C0017.m657(str8);
                    } else {
                        o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2 = o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                        iM657 = (C0014.f3 ^ C0013.f2) + 1748608;
                    }
                    break;
                case 56572:
                    arrayList11.addAll(arrayList10);
                    o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.notifyDataSetChanged();
                    iM657 = (C0017.f10 | C0013.f2) + 1749708;
                    break;
                case 1746817:
                case 1750787:
                    if (C0015.m553() >= 0) {
                        C0017.f10 = 83;
                        iM657 = C0014.m221("ۡۨۤ");
                    } else {
                        str2 = "ۥۣۥ";
                        livePlayActivity = livePlayActivity2;
                        i5 = i8;
                        livePlayActivity2 = livePlayActivity;
                        i8 = i5;
                        iM657 = C0017.m657(str2);
                    }
                    break;
                case 1746849:
                    break;
                case 1746905:
                    handler.post(livePlayActivity2.f3021O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo);
                    if ((C0016.f9 | (C0014.f3 / 8506)) <= 0) {
                        C0014.f3 = 25;
                        popupWindow = popupWindow2;
                        popupWindow2 = popupWindow;
                        iM657 = C0013.m152("ۢۡۢ");
                    } else {
                        iM657 = (C0014.f3 / C0017.f10) + 1749791;
                    }
                    break;
                case 1746909:
                    livePlayActivity2.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO(true, this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.getContentView());
                    if ((C0014.f3 ^ (C0016.f9 - 3407)) < 0) {
                        str11 = "ۣۣ";
                        iM657 = C0014.m221(str11);
                    } else {
                        C0015.m553();
                        str5 = "ۣۥۥ";
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                        iM657 = C0016.m643(str5);
                    }
                    break;
                case 1747648:
                    if (C0017.m696() <= 0) {
                        C0015.m553();
                        iM657 = C0015.m552("۠۠ۨ");
                    } else {
                        str9 = "ۣۧۧ";
                        iM657 = C0013.m152(str9);
                    }
                    break;
                case 1747649:
                    if (C0017.f10 * (C0017.f10 | (-7034)) >= 0) {
                        iM657 = C0013.m152("ۣۢۧ");
                        i14 = i12;
                    } else {
                        iM657 = (C0017.f10 - C0014.f3) + 1748356;
                        i14 = i12;
                    }
                    break;
                case 1747653:
                    ArrayList arrayList14 = O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.f1206O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    arrayList14.clear();
                    arrayList14.addAll(arrayList7);
                    if (C0015.m553() < 0) {
                        str6 = "ۥۥ۟";
                        iM657 = C0015.m552(str6);
                    } else {
                        C0016.f9 = 56;
                        str9 = "ۣ۟ۥ";
                        iM657 = C0013.m152(str9);
                    }
                    break;
                case 1747683:
                    f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = i;
                    int iO000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0();
                    livePlayActivity = this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                    if (C0014.f3 > 0) {
                        str2 = "ۡۦۥ";
                        i5 = iO000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                        livePlayActivity2 = livePlayActivity;
                        i8 = i5;
                        iM657 = C0017.m657(str2);
                    } else {
                        C0015.m553();
                        i8 = iO000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                        str7 = "ۥۢۤ";
                        livePlayActivity2 = livePlayActivity;
                        iM657 = C0013.m152(str7);
                    }
                    break;
                case 1747688:
                    iM657 = (C0015.f6 ^ C0016.f9) + 1754402;
                    break;
                case 1747932:
                    if (i15 == 0 && livePlayActivity2.f3001O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0) {
                        if (C0016.f9 <= 0) {
                            C0013.m114();
                            iM657 = C0015.m552("۟ۤۦ");
                        } else {
                            iM657 = (C0016.f9 | C0017.f10) + 1745946;
                        }
                    } else if ((C0016.f9 ^ (C0015.f6 - 1865)) >= 0) {
                        str10 = "ۤۧۦ";
                        iM657 = C0017.m657(str10);
                    } else {
                        iM657 = (C0013.f2 % C0013.f2) ^ 1749791;
                    }
                    break;
                case 1748614:
                    if (i14 < arrayList12.size()) {
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = new O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                        o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = (O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0) arrayList12.get(i14);
                        if ((C0016.f9 ^ (C0015.f6 - 1289)) >= 0) {
                            o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                            iM657 = C0017.m657("ۤۥۧ");
                        } else {
                            str5 = "ۦۦۤ";
                            o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                            o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                            iM657 = C0016.m643(str5);
                        }
                    } else if ((C0017.f10 ^ (C0015.f6 ^ (-7013))) <= 0) {
                    }
                    break;
                case 1748615:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3.f965O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = (String) arrayList8.get(i11);
                    arrayList9.add(o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3);
                    i2 = i11 + 1;
                    if (C0016.f9 % (C0015.f6 * 5394) <= 0) {
                        C0017.m696();
                        i10 = i2;
                        iM657 = C0013.m152("ۢۥۧ");
                    } else {
                        arrayList = arrayList8;
                        arrayList2 = arrayList9;
                        arrayList8 = arrayList;
                        arrayList9 = arrayList2;
                        obj = "ۤۨ۟";
                        i6 = i2;
                        i10 = i6;
                        iM657 = C0015.m552(obj);
                    }
                    break;
                case 1748706:
                    if (C0017.m696() <= 0) {
                        C0014.m223();
                        str2 = "ۧ۠ۥ";
                        livePlayActivity = livePlayActivity2;
                        i5 = i8;
                        livePlayActivity2 = livePlayActivity;
                        i8 = i5;
                        iM657 = C0017.m657(str2);
                    } else {
                        iM657 = (C0015.f6 % C0015.f6) ^ 1747683;
                    }
                    break;
                case 1748832:
                    if (i8 != 2) {
                        if (C0013.f2 - (C0017.f10 - 6121) <= 0) {
                            C0014.m223();
                            iM657 = C0015.m552("۠ۢ");
                        } else {
                            str7 = "۟ۦۤ";
                            livePlayActivity = livePlayActivity2;
                            livePlayActivity2 = livePlayActivity;
                            iM657 = C0013.m152(str7);
                        }
                    } else if ((C0014.f3 | (C0017.f10 % (-1352))) <= 0) {
                        C0013.m114();
                        str6 = "ۥۣۦ";
                        iM657 = C0015.m552(str6);
                    } else {
                        iM657 = (C0013.f2 | C0015.f6) + 56673;
                    }
                    break;
                case 1749571:
                    LivePlayActivity.O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o.f945O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000, true, true);
                    if (C0013.f2 >= 0) {
                        C0013.f2 = 68;
                        iM657 = C0013.m152("۟ۦ۠");
                    } else {
                        str = "ۥۣۥ";
                        arrayList3 = arrayList12;
                        arrayList4 = arrayList13;
                        i3 = i12;
                        i4 = i14;
                        arrayList12 = arrayList3;
                        arrayList13 = arrayList4;
                        i12 = i3;
                        iM657 = C0014.m221(str);
                        i14 = i4;
                    }
                    break;
                case 1749635:
                    if (popupWindow2.isShowing()) {
                        iM657 = C0016.f9 <= 0 ? C0015.m552("ۡۦۥ") : C0017.m657("ۦۣۤ");
                    } else {
                        popupWindow = popupWindow2;
                        if (C0017.f10 <= 0) {
                            C0016.f9 = 89;
                            str11 = "ۣۣۡ";
                            popupWindow2 = popupWindow;
                            iM657 = C0014.m221(str11);
                        } else {
                            popupWindow2 = popupWindow;
                            iM657 = (C0014.f3 - C0013.f2) ^ 1755895;
                        }
                    }
                    break;
                case 1749641:
                    arrayList = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2.f943O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    arrayList2 = new ArrayList();
                    i9 = 0;
                    if (C0017.m696() <= 0) {
                        C0013.m114();
                        i2 = i10;
                        arrayList8 = arrayList;
                        arrayList9 = arrayList2;
                        obj = "ۤۨ۟";
                        i6 = i2;
                        i10 = i6;
                        iM657 = C0015.m552(obj);
                    } else {
                        arrayList8 = arrayList;
                        arrayList9 = arrayList2;
                        iM657 = (C0015.f6 / C0016.f9) + 1751687;
                    }
                    break;
                case 1749764:
                    if (C0013.f2 - (C0013.f2 - 9253) <= 0) {
                        str4 = "ۨۤ";
                        i7 = i11;
                        iM657 = C0015.m552(str4);
                        i11 = i7;
                    } else {
                        iM657 = (C0017.f10 % C0017.f10) ^ 1752580;
                    }
                    break;
                case 1749791:
                    this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.showAtLocation(livePlayActivity2.f2970O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o, 8388629, 0, 0);
                    popupWindow = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3089O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;
                    if (popupWindow != null) {
                        popupWindow2 = popupWindow;
                        iM657 = C0013.m152("ۢۡۢ");
                    } else if (C0017.f10 <= 0) {
                        C0016.f9 = 89;
                        str11 = "ۣۣۡ";
                        popupWindow2 = popupWindow;
                        iM657 = C0014.m221(str11);
                    } else {
                        popupWindow2 = popupWindow;
                        iM657 = (C0014.f3 - C0013.f2) ^ 1755895;
                    }
                    break;
                case 1750632:
                    if ((C0016.f9 ^ (C0015.f6 - 1865)) >= 0) {
                        str10 = "ۤۧۦ";
                        iM657 = C0017.m657(str10);
                    } else {
                        iM657 = (C0013.f2 % C0013.f2) ^ 1749791;
                    }
                    break;
                case 1750692:
                    if ((C0016.f9 | (C0014.f3 ^ (-8143))) >= 0) {
                        C0014.f3 = 48;
                    } else {
                        iM657 = (C0013.f2 + C0014.f3) ^ 56559;
                    }
                    break;
                case 1750723:
                    if ((C0014.f3 | (C0017.f10 % (-1352))) <= 0) {
                        C0013.m114();
                        str6 = "ۥۣۦ";
                        iM657 = C0015.m552(str6);
                    } else {
                        iM657 = (C0013.f2 | C0015.f6) + 56673;
                    }
                    break;
                case 1751592:
                    o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.getClass();
                    arrayList5 = O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.f1210O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    arrayList5.clear();
                    str8 = "ۨۤ";
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO = o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2;
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2 = o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;
                    arrayList11 = arrayList5;
                    iM657 = C0017.m657(str8);
                    break;
                case 1751686:
                    if (C0017.f10 + C0015.f6 + 6019 > 0) {
                        str4 = "ۥۧۢ";
                        i7 = i9;
                        iM657 = C0015.m552(str4);
                        i11 = i7;
                    } else {
                        C0017.f10 = 88;
                        i11 = i9;
                        iM657 = C0016.m643("ۣۨۥ");
                    }
                    break;
                case 1751771:
                    if ((C0014.f3 ^ (C0015.f6 / 5763)) <= 0) {
                        iM657 = C0014.m221("ۣۨ");
                        i11 = i10;
                    } else {
                        iM657 = (C0013.f2 - C0014.f3) ^ (-1750297);
                        i11 = i10;
                    }
                    break;
                case 1752551:
                    O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o();
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        iM657 = C0013.m152("ۥۧۢ");
                    } else {
                        str3 = "۟ۤۦ";
                        iM657 = C0016.m643(str3);
                    }
                    break;
                case 1752583:
                    arrayList3 = O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f882O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    arrayList4 = new ArrayList();
                    i3 = 0;
                    if (C0013.f2 >= 0) {
                        C0014.m223();
                        arrayList12 = arrayList3;
                        arrayList13 = arrayList4;
                        i12 = 0;
                        iM657 = C0016.m643("ۨۤ۠");
                    } else {
                        str = "۠۟۠";
                        i4 = i14;
                        arrayList12 = arrayList3;
                        arrayList13 = arrayList4;
                        i12 = i3;
                        iM657 = C0014.m221(str);
                        i14 = i4;
                    }
                    break;
                case 1752639:
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO2.notifyDataSetChanged();
                    O00000OOoOOO00O00o0ooooooooO000ooooO0000(0);
                    this.f3283O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(0);
                    if ((C0015.f6 ^ (C0017.f10 ^ (-3410))) <= 0) {
                        C0013.m114();
                        iM657 = C0014.m221("ۣۤۥ");
                    } else {
                        livePlayActivity = livePlayActivity2;
                        str7 = "ۥۢۤ";
                        livePlayActivity2 = livePlayActivity;
                        iM657 = C0013.m152(str7);
                    }
                    break;
                case 1752704:
                    if (i11 < arrayList8.size()) {
                        O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4 = new O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO();
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4.f964O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = i11;
                        o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO3 = o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO4;
                        iM657 = C0014.f3 + C0015.f6 + 1748827;
                    } else {
                        iM657 = (C0015.f6 ^ C0016.f9) + 1754402;
                    }
                    break;
                case 1753448:
                    arrayList6 = arrayList7;
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2;
                    arrayList7 = arrayList6;
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                    iM657 = (C0017.f10 * C0015.f6) ^ (-1247228);
                    break;
                case 1753543:
                    handler.post(LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3106O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO);
                    if ((C0015.f6 ^ (C0015.f6 | (-1772))) <= 0) {
                        C0014.f3 = 34;
                        iM657 = C0014.m221("ۢۡۨ");
                    } else {
                        iM657 = C0016.m643("ۣۨۥ");
                    }
                    break;
                case 1753636:
                    String str12 = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f912O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2.f964O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = i14;
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2.f965O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = str12;
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 71;
                        iM657 = C0015.m552("ۡۨ");
                    } else {
                        iM657 = (C0017.f10 % C0013.f2) + 1755459;
                    }
                    break;
                case 1753701:
                    ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList7.get(0)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = arrayList9;
                    o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo = LivePlayActivity.O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    arrayList10 = ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) arrayList7.get(0)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    obj = "ۤۢۦ";
                    i6 = i10;
                    i10 = i6;
                    iM657 = C0015.m552(obj);
                    break;
                case 1755342:
                    popupWindow = popupWindow2;
                    if (C0017.f10 <= 0) {
                        C0016.f9 = 89;
                        str11 = "ۣۣۡ";
                        popupWindow2 = popupWindow;
                        iM657 = C0014.m221(str11);
                    } else {
                        popupWindow2 = popupWindow;
                        iM657 = (C0014.f3 - C0013.f2) ^ 1755895;
                    }
                    break;
                case 1755466:
                    o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = LivePlayActivity.f2958O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO.f3097O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
                    arrayList6 = livePlayActivity2.f2972O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    if (o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO != null) {
                        arrayList7 = arrayList6;
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM657 = (C0017.f10 * C0015.f6) ^ (-1247228);
                    } else if (C0017.m696() <= 0) {
                        arrayList7 = arrayList6;
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM657 = C0014.m221("۟ۦۤ");
                    } else {
                        arrayList7 = arrayList6;
                        o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO2 = o000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;
                        iM657 = (C0013.f2 % C0017.f10) + 1748042;
                    }
                    break;
                case 1755492:
                    o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2.f966O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = o000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo1.f915O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    arrayList13.add(o000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO2);
                    i13 = i14 + 1;
                    if ((C0015.f6 | (C0017.f10 / (-8761))) >= 0) {
                        C0017.f10 = 3;
                        iM657 = C0014.m221("ۦ۠ۢ");
                    } else {
                        iM657 = (C0017.f10 % C0017.f10) ^ 56322;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x0029 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00f4 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0008. Please report as an issue. */
    public final void O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0() {
        String str;
        O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
        O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2 = null;
        int iM643 = C0016.m643("۠ۡۥ");
        while (true) {
            switch (iM643) {
                case 1746942:
                    o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo = this.f3302O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo;
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("۠۠ۡ");
                        o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2 = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
                    } else {
                        iM643 = C0017.m657("ۣ۠ۧ");
                        o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2 = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
                    }
                    break;
                case 1747681:
                    this.f3302O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo.f3191O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00.O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO().f883O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo);
                    if (C0013.m114() <= 0) {
                        C0014.m223();
                        iM643 = C0016.m643("ۡۢۢ");
                    } else {
                        iM643 = C0013.m152("ۤۦۢ");
                    }
                    break;
                case 1747716:
                    if (this.f3302O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo != null) {
                        if ((C0016.f9 ^ (C0013.f2 * 7931)) >= 0) {
                            C0013.m114();
                            iM643 = C0014.m221("۠ۥ");
                        } else {
                            iM643 = (C0017.f10 % C0013.f2) + 1747648;
                        }
                    } else if (C0017.f10 > 0) {
                        str = "ۤۦۨ";
                        iM643 = C0014.m221(str);
                    } else {
                        C0017.f10 = 2;
                        iM643 = C0014.m221("۟ۧۦ");
                    }
                    break;
                case 1747900:
                    if (o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2.f3194O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.f3026O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo == 5) {
                        if (C0013.f2 >= 0) {
                            str = "ۤۧۤ";
                            iM643 = C0014.m221(str);
                        } else {
                            iM643 = (C0014.f3 * C0017.f10) + 1291354;
                        }
                    } else if (C0017.f10 * (C0013.f2 % (-3100)) < 0) {
                        iM643 = C0016.m643("ۡۢۢ");
                    } else {
                        C0017.m696();
                        o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2;
                        iM643 = C0017.m657("ۣ۠ۧ");
                        o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2 = o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
                    }
                    break;
                case 1748705:
                    o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2.f3189O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setText("");
                    iM643 = (C0017.f10 / C0016.f9) ^ 1755587;
                    break;
                case 1748797:
                    if (C0013.f2 >= 0) {
                        str = "ۤۧۤ";
                        iM643 = C0014.m221(str);
                    } else {
                        iM643 = (C0014.f3 * C0017.f10) + 1291354;
                    }
                    break;
                case 1751712:
                    this.f3302O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo.show();
                    iM643 = C0014.m221("۟ۧۦ");
                    break;
                case 1751718:
                    this.f3302O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo = new O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo(this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    if (C0013.f2 / (C0013.f2 - 5440) != 0) {
                        C0017.f10 = 21;
                        iM643 = C0014.m221("ۨۡۤ");
                    } else {
                        str = "۠۠ۡ";
                        iM643 = C0014.m221(str);
                    }
                    break;
                case 1751779:
                    iM643 = C0016.m649() >= 0 ? C0015.m552("ۦۢ") : (C0014.f3 / C0015.f6) ^ 1747716;
                    break;
                case 1753577:
                    break;
                case 1755403:
                    if ((C0016.f9 ^ (C0013.f2 * 7931)) >= 0) {
                        C0013.m114();
                        iM643 = C0014.m221("۠ۥ");
                    } else {
                        iM643 = (C0017.f10 % C0013.f2) + 1747648;
                    }
                    break;
                case 1755586:
                    o0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo2.f3190O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setText("");
                    iM643 = C0015.m553() >= 0 ? C0017.m657("۠ۡۥ") : (C0016.f9 % C0017.f10) + 1753135;
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:105:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0108 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x000c. Please report as an issue. */
    public final void O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0() {
        String str;
        O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0;
        String str2;
        CustomRecyclerView customRecyclerView;
        String str3;
        CustomRecyclerView customRecyclerView2 = null;
        O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = null;
        int i = 0;
        int iM221 = C0014.m221("ۢۤۢ");
        while (true) {
            switch (iM221) {
                case 1746752:
                    if (o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3202O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.f3026O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo == 2) {
                        iM221 = (C0016.f9 | C0016.f9) ^ 1746655;
                    } else {
                        if (C0015.f6 * (C0015.f6 - 8015) <= 0) {
                            C0013.f2 = 67;
                            str3 = "ۥ۟ۧ";
                        } else {
                            str3 = "ۣۨۡ";
                        }
                        iM221 = C0013.m152(str3);
                    }
                    break;
                case 1746787:
                    customRecyclerView2.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(i);
                    if ((C0017.f10 ^ (C0015.f6 / (-1874))) <= 0) {
                        iM221 = C0015.m552("ۢۥۣ");
                    } else {
                        str3 = "ۥ۟ۧ";
                        iM221 = C0013.m152(str3);
                    }
                    break;
                case 1746789:
                    O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    if ((C0013.f2 | (C0014.f3 + 267)) >= 0) {
                        C0013.m114();
                        iM221 = C0017.m657("ۨۨ۟");
                    } else {
                        iM221 = C0014.m221("ۥۡۡ");
                    }
                    break;
                case 1746938:
                    o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 = this.f3298O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0;
                    str = "۟ۡۢ";
                    o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0;
                    iM221 = C0015.m552(str);
                    break;
                case 1747713:
                    this.f3298O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0.show();
                    if (C0014.m223() <= 0) {
                        C0016.f9 = 65;
                        iM221 = C0015.m552("ۨ۟ۥ");
                    } else {
                        customRecyclerView = customRecyclerView2;
                        customRecyclerView2 = customRecyclerView;
                        iM221 = C0017.m657("۟ۧۢ");
                    }
                    break;
                case 1749571:
                    this.f3298O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = new O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0(this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO);
                    if ((C0017.f10 | (C0017.f10 * 7754)) <= 0) {
                        C0015.m553();
                        iM221 = C0017.m657("ۧۤۦ");
                    } else {
                        str2 = "۠ۡۢ";
                        iM221 = C0015.m552(str2);
                    }
                    break;
                case 1749728:
                    if (this.f3298O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 == null) {
                        if (C0015.f6 + (C0014.f3 / (-1673)) >= 0) {
                            C0017.m696();
                            iM221 = C0013.m152("ۣ۠ۢ");
                        } else {
                            iM221 = C0014.f3 + C0013.f2 + 1749402;
                        }
                    } else if (C0016.f9 <= 0) {
                        str2 = "ۡۥۣ";
                        iM221 = C0015.m552(str2);
                    } else {
                        iM221 = (C0014.f3 ^ C0016.f9) + 1746808;
                    }
                    break;
                case 1749760:
                    break;
                case 1750565:
                    break;
                case 1750568:
                    customRecyclerView = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3201O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;
                    if (C0015.f6 * (C0017.f10 | 795) >= 0) {
                        customRecyclerView2 = customRecyclerView;
                        iM221 = C0017.m657("۟ۧۢ");
                    } else {
                        customRecyclerView2 = customRecyclerView;
                        iM221 = (C0014.f3 * C0015.f6) + 2190862;
                    }
                    break;
                case 1750780:
                    if ((C0017.f10 ^ (C0014.f3 ^ 5316)) <= 0) {
                        C0016.m649();
                        str = "ۦۣۡ";
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1;
                    } else {
                        str = "ۢۤۢ";
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1;
                    }
                    o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0;
                    iM221 = C0015.m552(str);
                    break;
                case 1752461:
                    customRecyclerView2.setSelection(i);
                    if ((C0014.f3 | (C0017.f10 ^ 1856)) <= 0) {
                        C0013.m114();
                        iM221 = C0016.m643("۟ۢۦ");
                    } else {
                        iM221 = (C0017.f10 | C0016.f9) + 1748801;
                    }
                    break;
                case 1752517:
                    int iIntValue = ((Integer) Hawk.get(C0013.m171(f8short, 2010, 10, 1734), 0)).intValue();
                    if (C0015.f6 / (C0016.f9 % (-7391)) >= 0) {
                    }
                    i = iIntValue;
                    iM221 = C0017.m657("ۣ۠ۥ");
                    break;
                case 1754537:
                    iM221 = customRecyclerView2 != null ? C0017.f10 + C0015.f6 + 1755569 : (C0017.f10 * C0015.f6) + 2386035;
                    break;
                case 1754662:
                    o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3198O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.setText("");
                    str2 = "۟ۢۨ";
                    iM221 = C0015.m552(str2);
                    break;
                case 1755342:
                    if (C0016.f9 <= 0) {
                        str2 = "ۡۥۣ";
                        iM221 = C0015.m552(str2);
                    } else {
                        iM221 = (C0014.f3 ^ C0016.f9) + 1746808;
                    }
                    break;
                case 1755402:
                    o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3197O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.setText("");
                    if (C0015.f6 + (C0013.f2 * (-7662)) <= 0) {
                        C0014.f3 = 25;
                        iM221 = C0014.m221("ۧۨۧ");
                    } else {
                        str = "ۧۨۧ";
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1;
                        o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1 = o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0;
                        iM221 = C0015.m552(str);
                    }
                    break;
                case 1755435:
                    iM221 = (C0016.f9 | C0016.f9) ^ 1746655;
                    break;
                case 1755615:
                    if (!o0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O1.f3200O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.isEmpty()) {
                        iM221 = (C0017.f10 - C0017.f10) ^ 1746787;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String str;
        String str2;
        PopupWindow popupWindow = null;
        int iM657 = C0017.m657("ۦۨ");
        while (true) {
            switch (iM657) {
                case 56327:
                    iM657 = C0017.m657("ۥۤ");
                    break;
                case 56479:
                    break;
                case 56514:
                    if (view.getId() != R.id.mPoPuLayout) {
                        iM657 = C0017.m657("ۥۤ");
                    } else {
                        str2 = "ۨۨۡ";
                        iM657 = C0015.m552(str2);
                    }
                    break;
                case 1747685:
                    iM657 = (C0017.f10 % C0014.f3) + 56256;
                    break;
                case 1748892:
                    if (!popupWindow.isShowing()) {
                        iM657 = C0017.m657("ۥۤ");
                    } else {
                        if (C0016.f9 - (C0016.f9 - 3527) <= 0) {
                            C0014.m223();
                            str2 = "ۧۦۣ";
                        } else {
                            str2 = "ۣۨۦ";
                        }
                        iM657 = C0015.m552(str2);
                    }
                    break;
                case 1750817:
                    this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.dismiss();
                    if (C0017.f10 / (C0014.f3 + 1426) != 0) {
                        C0015.f6 = 67;
                        str = "ۣۡۨ";
                    } else {
                        str = "ۥۤ";
                    }
                    iM657 = C0015.m552(str);
                    break;
                case 1754596:
                    if (popupWindow == null) {
                        iM657 = C0017.m657("ۥۤ");
                    } else if (C0015.f6 % (C0016.f9 / TbsListener.ErrorCode.INCRUPDATE_INSTALL_SUCCESS) >= 0) {
                        C0017.f10 = 66;
                        iM657 = C0015.m552("ۥۤ");
                    } else {
                        str = "ۣۡۨ";
                        iM657 = C0015.m552(str);
                    }
                    break;
                case 1755617:
                    popupWindow = this.f3292O00000O00oOOo000000OOOo00OOOo0OooOO00OO0;
                    if (C0015.f6 - (C0014.f3 + 7321) >= 0) {
                        C0017.m696();
                        iM657 = C0017.m657("ۦۨ");
                    } else {
                        str2 = "ۧۦۣ";
                        iM657 = C0015.m552(str2);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:571:0x0b1c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:577:0x09c7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x0023 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x0058 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x004b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x0a06 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:594:0x018c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:595:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:599:0x0552 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:600:0x0543 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:601:0x0b37 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:609:0x00d6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:610:0x00c8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:611:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:615:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:617:0x0123 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:618:0x04b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:622:0x0114 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:624:0x0777 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:625:0x01f7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:637:0x08ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:640:0x0b61 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:643:0x0201 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:644:0x021b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:647:0x020f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:655:0x0516 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:661:0x09fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:678:0x0b58 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:679:0x049b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:687:0x0b01 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:689:0x04a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:690:0x0af3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:691:0x0426 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:692:0x0419 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:693:0x076e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:698:0x08c6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:702:0x04c0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:709:0x050d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:715:0x0aa9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:716:0x0a99 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:718:0x05dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:719:0x05ce A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:728:0x06ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:730:0x069e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:742:0x07eb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:743:0x07dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:744:0x0b2f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:746:0x0808 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:748:0x07fe A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:761:0x09d6 A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:270:0x07d1. Please report as an issue. */
    @Override // android.view.View.OnKeyListener
    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        int i2;
        int i3;
        String str;
        String str2;
        String str3;
        int i4;
        int i5;
        int i6;
        String str4;
        String str5;
        String str6;
        int i7;
        int i8;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        int i9;
        String str16;
        String str17;
        int i10;
        int i11;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        int i17 = 0;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = null;
        int i18 = 0;
        int i19 = 0;
        int i20 = 0;
        int i21 = 0;
        O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2 = null;
        int i22 = 0;
        int i23 = 0;
        int i24 = 0;
        int iM552 = C0015.m552("ۢۦ۠");
        while (true) {
            switch (iM552) {
                case 56296:
                    if (C0016.m649() < 0) {
                        str12 = "ۥۥۦ";
                        iM552 = C0016.m643(str12);
                    } else {
                        iM552 = (C0014.f3 / C0013.f2) + 1748617;
                    }
                    break;
                case 56328:
                    if ((C0016.f9 ^ (C0015.f6 % (-9275))) >= 0) {
                        C0014.m223();
                        str20 = "ۤۨۧ";
                        iM552 = C0014.m221(str20);
                    } else {
                        iM552 = (C0015.f6 ^ C0016.f9) ^ (-1749409);
                    }
                    break;
                case 56357:
                    i4 = i16;
                    if (C0016.f9 > 0) {
                        str12 = "ۨ۟ۡ";
                        i16 = i4;
                        iM552 = C0016.m643(str12);
                    } else {
                        C0016.m649();
                        str3 = "ۦۧۢ";
                        i16 = i4;
                        iM552 = C0017.m657(str3);
                    }
                    break;
                case 56542:
                    i3 = i12;
                    if (C0014.f3 - (C0015.f6 | 638) <= 0) {
                        C0017.f10 = 82;
                        str19 = "۠ۦ۠";
                        i12 = i3;
                        iM552 = C0013.m152(str19);
                    } else {
                        i12 = i3;
                        iM552 = 1748736 ^ (C0016.f9 / C0015.f6);
                    }
                    break;
                case 1746688:
                case 1747904:
                    if (C0015.f6 - (C0014.f3 + 9813) < 0) {
                        str19 = "۟ۢۥ";
                        iM552 = C0013.m152(str19);
                    } else {
                        C0014.f3 = 98;
                        str = "ۤۥۧ";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1746718:
                    if (C0015.m553() < 0) {
                        C0014.f3 = 35;
                        str14 = "ۥۨۧ";
                        iM552 = C0015.m552(str14);
                    } else {
                        iM552 = (C0014.f3 * C0016.f9) ^ 1667658;
                    }
                    break;
                case 1746786:
                    return true;
                case 1746811:
                    if (i13 == 6) {
                        i2 = i13;
                        if (C0014.f3 + (C0015.f6 % (-434)) <= 0) {
                            C0017.m696();
                            str7 = "ۣ۟ۡ";
                            i13 = i2;
                            iM552 = C0017.m657(str7);
                        } else {
                            i13 = i2;
                            iM552 = (C0013.f2 ^ C0013.f2) ^ 1751771;
                        }
                    } else {
                        str2 = "ۨۢ۠";
                        iM552 = C0016.m643(str2);
                    }
                    break;
                case 1746820:
                case 1747927:
                    if ((C0014.f3 ^ (C0017.f10 ^ 8069)) <= 0) {
                        C0016.f9 = 17;
                        iM552 = C0015.m552("ۢ۠ۥ");
                    } else {
                        iM552 = C0014.f3 + C0014.f3 + 1746523;
                    }
                    break;
                case 1746845:
                    i9 = f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                    if (i9 != -1) {
                        str16 = C0014.f3 <= 0 ? "ۣۦۤ" : "۠۠ۢ";
                        i23 = i9;
                        iM552 = C0013.m152(str16);
                    } else if (C0015.f6 - (C0017.f10 - 9304) <= 0) {
                        C0014.f3 = 57;
                        i23 = i9;
                        iM552 = C0016.m643("۟ۤۦ");
                    } else {
                        i23 = i9;
                        iM552 = 1754190 + (C0016.f9 % C0015.f6);
                    }
                    break;
                case 1746851:
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.notifyItemChanged(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    i8 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                    if (i8 == 1 || i8 == 6) {
                        if (C0014.m223() <= 0) {
                            C0014.f3 = 92;
                            i21 = i8;
                            iM552 = C0014.m221("ۤۡ");
                        } else {
                            i21 = i8;
                            iM552 = (C0015.f6 ^ C0017.f10) ^ (-1750646);
                        }
                    } else if ((C0015.f6 | (C0017.f10 ^ (-3793))) >= 0) {
                        C0017.f10 = 47;
                        i21 = i8;
                        iM552 = C0017.m657("ۦۦ۟");
                    } else {
                        i21 = i8;
                        iM552 = (C0014.f3 / C0017.f10) + 1748896;
                    }
                    break;
                case 1746879:
                    return true;
                case 1746937:
                    O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO = 0;
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO = this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;
                    o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.notifyItemChanged(o0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO.getItemCount() - 1);
                    str6 = "ۢۧۥ";
                    iM552 = C0017.m657(str6);
                    break;
                case 1746938:
                    if (C0017.m696() <= 0) {
                        C0015.f6 = 90;
                        iM552 = C0013.m152("ۣۥ۠");
                    } else {
                        iM552 = (C0015.f6 / C0015.f6) + 1751711;
                    }
                    break;
                case 1746943:
                    f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = 2;
                    f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = 0;
                    this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.notifyItemChanged(0);
                    iM552 = C0013.f2 + C0013.f2 + 1755197;
                    break;
                case 1746974:
                    f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = 0;
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO3 = this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO3.notifyItemChanged(o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO3.getItemCount() - 1);
                    iM552 = C0014.m221("ۣۦۨ");
                    break;
                case 1747649:
                    this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.notifyItemChanged(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                    O00000OOoOOO00O00o0ooooooooO000ooooO0000(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                    iM552 = (C0014.f3 ^ C0017.f10) + 1755201;
                    break;
                case 1747654:
                    switch (i) {
                        case 19:
                            if (C0015.f6 / (C0017.f10 * (-2901)) == 0) {
                                iM552 = (C0015.f6 | C0016.f9) + 1748359;
                            } else {
                                C0016.m649();
                                iM552 = C0017.m657("ۣ۠۠");
                            }
                            break;
                        case 20:
                            if (C0013.f2 % (C0014.f3 * (-604)) >= 0) {
                                str20 = "ۢ۟ۥ";
                                iM552 = C0014.m221(str20);
                            } else {
                                str15 = "ۣۢ۟";
                                iM552 = C0014.m221(str15);
                            }
                            break;
                        case 21:
                            if (C0016.m649() < 0) {
                                iM552 = (C0014.f3 / C0013.f2) + 1748617;
                            } else {
                                str12 = "ۥۥۦ";
                                iM552 = C0016.m643(str12);
                            }
                            break;
                        case 22:
                            iM552 = (C0014.f3 - C0013.f2) + 1750791;
                            break;
                        case 23:
                            if (C0015.m553() < 0) {
                                iM552 = (C0014.f3 * C0016.f9) ^ 1667658;
                            } else {
                                C0014.f3 = 35;
                                str14 = "ۥۨۧ";
                                iM552 = C0015.m552(str14);
                            }
                            break;
                        default:
                            if (C0013.f2 + (C0016.f9 * 3642) > 0) {
                                iM552 = (C0013.f2 | C0015.f6) + 1754759;
                            } else {
                                C0016.f9 = 63;
                                iM552 = C0016.m643("ۦۤۨ");
                            }
                            break;
                    }
                    break;
                case 1747655:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.notifyItemChanged(i18);
                    iM552 = C0017.f10 + C0017.f10 + 1751772;
                    break;
                case 1747681:
                    i6 = i24;
                    i24 = i6;
                    iM552 = (-1750781) ^ (C0017.f10 / C0015.f6);
                    break;
                case 1747682:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2.notifyItemChanged(i23);
                    if (C0015.f6 >= 0) {
                        C0014.m223();
                        iM552 = C0015.m552("ۤۨ۟");
                    } else {
                        iM552 = (C0015.f6 | C0014.f3) ^ (-1754893);
                    }
                    break;
                case 1747749:
                    return true;
                case 1747842:
                    i7 = f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    if (i7 == 0) {
                        int i25 = f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                        if (i25 <= 0) {
                            i20 = i7;
                            iM552 = 1749310 + (C0015.f6 ^ C0016.f9);
                        } else {
                            f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = i25 - 1;
                            this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.notifyItemChanged(i25);
                            this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                            if ((C0015.f6 ^ (C0016.f9 + 14)) < 0) {
                                str9 = "۟ۧۢ";
                                i20 = i7;
                                iM552 = C0014.m221(str9);
                            } else {
                                C0013.f2 = 71;
                                i20 = i7;
                                iM552 = C0014.m221("ۦۨۨ");
                            }
                        }
                    } else if (C0014.f3 * (C0015.f6 | (-7275)) >= 0) {
                        C0015.m553();
                        str21 = "ۦ۠ۧ";
                        i20 = i7;
                        iM552 = C0017.m657(str21);
                    } else {
                        i20 = i7;
                        iM552 = 1748487 + (C0014.f3 - C0015.f6);
                    }
                    break;
                case 1747865:
                    if (C0015.f6 - (C0016.f9 ^ 5140) >= 0) {
                        C0013.m114();
                        str13 = "ۤۨ";
                        iM552 = C0014.m221(str13);
                    } else {
                        iM552 = (C0017.f10 - C0017.f10) + 1746974;
                    }
                    break;
                case 1748609:
                    f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.getItemCount() - 1;
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.notifyItemChanged(0);
                    iM552 = (C0013.f2 * C0013.f2) ^ 1632448;
                    break;
                case 1748616:
                    i5 = f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    if (i5 == 1) {
                        f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = i5 - 1;
                        i15 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                        if (i15 == 1 || i15 == 6) {
                            if (C0017.f10 / (C0016.f9 ^ 3418) != 0) {
                                C0016.f9 = 23;
                                str22 = "۠۠ۥ";
                                i14 = i5;
                                iM552 = C0015.m552(str22);
                            } else {
                                i14 = i5;
                                iM552 = 1755588 ^ (C0015.f6 / C0017.f10);
                            }
                        } else if (C0017.m696() <= 0) {
                            i14 = i5;
                            iM552 = C0013.m152("ۢۡۥ");
                        } else {
                            i14 = i5;
                            iM552 = 1754622 + (C0014.f3 ^ C0016.f9);
                        }
                    } else {
                        str19 = "ۨ۠ۡ";
                        i14 = i5;
                        iM552 = C0013.m152(str19);
                    }
                    break;
                case 1748617:
                    i5 = i14;
                    str19 = "ۨ۠ۡ";
                    i14 = i5;
                    iM552 = C0013.m152(str19);
                    break;
                case 1748642:
                    str15 = "ۨۧۨ";
                    iM552 = C0014.m221(str15);
                    break;
                case 1748643:
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.notifyItemChanged(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    iM552 = (C0015.f6 / C0016.f9) + 1746787;
                    break;
                case 1748736:
                    if (i12 == 2) {
                        f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = 0;
                        this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.notifyItemChanged(f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0);
                        if (C0016.f9 <= 0) {
                            C0015.m553();
                            iM552 = C0014.m221("ۦۣۨ");
                        } else {
                            iM552 = (C0013.f2 / C0014.f3) + 1748643;
                        }
                    } else if (C0015.f6 - (C0014.f3 + 9813) < 0) {
                        C0014.f3 = 98;
                        str = "ۤۥۧ";
                        iM552 = C0015.m552(str);
                    } else {
                        str19 = "۟ۢۥ";
                        iM552 = C0013.m152(str19);
                    }
                    break;
                case 1748737:
                    if (C0013.f2 % (C0014.f3 * (-604)) >= 0) {
                        str20 = "ۢ۟ۥ";
                        iM552 = C0014.m221(str20);
                    } else {
                        str15 = "ۣۢ۟";
                        iM552 = C0014.m221(str15);
                    }
                    break;
                case 1748740:
                    O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    if (C0017.f10 / (C0017.f10 - 6980) != 0) {
                        C0016.f9 = 13;
                        iM552 = C0016.m643("ۥۥۢ");
                    } else {
                        iM552 = C0013.m152("ۡ۠ۡ");
                    }
                    break;
                case 1748770:
                case 1749579:
                case 1755468:
                    i9 = i23;
                    if (C0015.f6 - (C0017.f10 - 9304) <= 0) {
                        C0014.f3 = 57;
                        i23 = i9;
                        iM552 = C0016.m643("۟ۤۦ");
                    } else {
                        i23 = i9;
                        iM552 = 1754190 + (C0016.f9 % C0015.f6);
                    }
                    break;
                case 1748773:
                    iM552 = C0013.m152("۟ۧۧ");
                    break;
                case 1748835:
                    str12 = "ۤۥۥ";
                    iM552 = C0016.m643(str12);
                    break;
                case 1748858:
                case 1754445:
                    if (C0015.f6 >= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("ۣۥۨ");
                    } else {
                        iM552 = (C0014.f3 - C0013.f2) + 1750784;
                    }
                    break;
                case 1748896:
                    if (i21 != 8) {
                        i9 = i23;
                        if (C0015.f6 - (C0017.f10 - 9304) <= 0) {
                            C0014.f3 = 57;
                            i23 = i9;
                            iM552 = C0016.m643("۟ۤۦ");
                        } else {
                            i23 = i9;
                            iM552 = 1754190 + (C0016.f9 % C0015.f6);
                        }
                    } else if (C0015.f6 - (C0017.f10 / 3545) >= 0) {
                        str10 = "ۣ۠ۡ";
                        iM552 = C0013.m152(str10);
                    } else {
                        iM552 = (C0015.f6 | C0013.f2) + 1750855;
                    }
                    break;
                case 1749576:
                    i4 = f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    if (i4 == 0) {
                        int i26 = f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;
                        if (i26 < this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.getItemCount() - 1) {
                            f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o++;
                            this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.notifyItemChanged(i26);
                            this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                            if (C0015.f6 * (C0014.f3 | (-66)) <= 0) {
                                C0017.m696();
                                i16 = i4;
                                iM552 = C0016.m643("ۨۧۨ");
                            } else {
                                str2 = "ۢۡ۠";
                                i16 = i4;
                                iM552 = C0016.m643(str2);
                            }
                        } else if (C0016.f9 > 0) {
                            C0016.m649();
                            str3 = "ۦۧۢ";
                            i16 = i4;
                            iM552 = C0017.m657(str3);
                        } else {
                            str12 = "ۨ۟ۡ";
                            i16 = i4;
                            iM552 = C0016.m643(str12);
                        }
                    } else if (C0017.f10 - (C0014.f3 - 9162) <= 0) {
                        C0017.f10 = 19;
                        str18 = "ۦۤۢ";
                        i16 = i4;
                        iM552 = C0015.m552(str18);
                    } else {
                        i16 = i4;
                        iM552 = 2191787 + (C0015.f6 * C0014.f3);
                    }
                    break;
                case 1749633:
                    if (C0015.m553() >= 0) {
                        iM552 = C0016.m643("ۧ۟ۦ");
                    } else {
                        str18 = "ۣۨۨ";
                        iM552 = C0015.m552(str18);
                    }
                    break;
                case 1749638:
                    this.f3285O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0);
                    iM552 = C0013.f2 >= 0 ? C0014.m221("ۧۡۧ") : (C0016.f9 ^ C0017.f10) + 1753729;
                    break;
                case 1749640:
                    return true;
                case 1749671:
                case 1755498:
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 40;
                        str23 = "ۤۢۤ";
                        iM552 = C0017.m657(str23);
                    } else {
                        iM552 = C0017.f10 + C0016.f9 + 1750393;
                    }
                    break;
                case 1749763:
                case 1753605:
                    iM552 = (C0015.f6 ^ C0013.f2) ^ 1753326;
                    break;
                case 1749787:
                    f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.getItemCount() - 1;
                    this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.notifyItemChanged(0);
                    if (C0013.m114() <= 0) {
                        C0015.f6 = 63;
                        iM552 = C0017.m657("ۣۨۧ");
                    } else {
                        i5 = i14;
                        i14 = i5;
                        iM552 = C0013.m152("ۢۡۥ");
                    }
                    break;
                case 1749788:
                    if (keyEvent.getAction() == 0) {
                        if (i != 66) {
                            iM552 = (C0014.f3 / C0014.f3) + 1747653;
                        } else if (C0015.m553() < 0) {
                            C0014.f3 = 35;
                            str14 = "ۥۨۧ";
                            iM552 = C0015.m552(str14);
                        } else {
                            iM552 = (C0014.f3 * C0016.f9) ^ 1667658;
                        }
                    } else if (C0015.f6 >= 0) {
                        C0016.m649();
                        iM552 = C0015.m552("ۣۥۨ");
                    } else {
                        iM552 = (C0014.f3 - C0013.f2) + 1750784;
                    }
                    break;
                case 1749823:
                case 1751557:
                    if (C0014.f3 <= 0) {
                        str4 = "ۣۡ۠";
                        iM552 = C0016.m643(str4);
                    } else {
                        iM552 = (C0013.f2 - C0014.f3) + 1755341;
                    }
                    break;
                case 1749824:
                    this.f3283O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                    str22 = "ۥۨۨ";
                    iM552 = C0015.m552(str22);
                    break;
                case 1749825:
                    if (i20 == 1) {
                        int i27 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                        if (i27 > 0) {
                            O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO = i27 - 1;
                            this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.notifyItemChanged(i27);
                            this.f3283O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                            if (C0017.m696() <= 0) {
                                C0017.m696();
                                iM552 = C0017.m657("ۥۥۤ");
                            } else {
                                iM552 = C0016.m643("ۥۥۢ");
                            }
                        } else if (C0013.f2 >= 0) {
                            C0016.f9 = 33;
                            str6 = "ۡ۠ۦ";
                            iM552 = C0017.m657(str6);
                        } else {
                            iM552 = (C0014.f3 - C0017.f10) + 1750794;
                        }
                    } else {
                        str12 = "ۤۥۥ";
                        iM552 = C0016.m643(str12);
                    }
                    break;
                case 1749826:
                    iM552 = (C0014.f3 | C0016.f9) + 1749763;
                    break;
                case 1749851:
                    iM552 = (C0014.f3 - C0013.f2) + 1750791;
                    break;
                case 1750536:
                    O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO = this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.getItemCount() - 1;
                    this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.notifyItemChanged(0);
                    iM552 = (C0016.f9 / C0014.f3) + 1754598;
                    break;
                case 1750539:
                    iM552 = (C0016.f9 ^ C0014.f3) + 1745783;
                    break;
                case 1750564:
                    if (i16 == 2) {
                        int i28 = f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                        if (i28 < this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.getItemCount() - 1) {
                            f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0++;
                            this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.notifyItemChanged(i28);
                            this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0);
                            iM552 = (C0015.f6 / C0014.f3) ^ (-1751741);
                        } else if (C0015.f6 - (C0016.f9 ^ 5140) >= 0) {
                            C0013.m114();
                            str13 = "ۤۨ";
                            iM552 = C0014.m221(str13);
                        } else {
                            iM552 = (C0017.f10 - C0017.f10) + 1746974;
                        }
                    } else {
                        i11 = i19;
                        if (C0016.f9 <= 0) {
                            C0014.f3 = 74;
                            i19 = i11;
                            iM552 = C0016.m643("۟ۦۦ");
                        } else {
                            i19 = i11;
                            iM552 = (C0015.f6 / C0015.f6) + 1754381;
                        }
                    }
                    break;
                case 1750598:
                    O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    iM552 = C0016.f9 + C0017.f10 + 1752246;
                    break;
                case 1750602:
                case 1753510:
                    str4 = "ۥۣۤ";
                    iM552 = C0016.m643(str4);
                    break;
                case 1750660:
                case 1753538:
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        iM552 = C0013.m152("ۦۦۣ");
                    } else {
                        iM552 = (C0014.f3 * C0016.f9) + 1503895;
                    }
                    break;
                case 1750661:
                case 1751712:
                    if (C0014.m223() <= 0) {
                        C0017.m696();
                        str24 = "۠۠ۦ";
                    } else {
                        str24 = "۟ۤۨ";
                    }
                    iM552 = C0015.m552(str24);
                    break;
                case 1750692:
                    this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    iM552 = (C0014.f3 + C0013.f2) ^ 1746698;
                    break;
                case 1750718:
                case 1754626:
                case 1755593:
                    i11 = i19;
                    if (C0016.f9 <= 0) {
                        C0014.f3 = 74;
                        i19 = i11;
                        iM552 = C0016.m643("۟ۦۦ");
                    } else {
                        i19 = i11;
                        iM552 = (C0015.f6 / C0015.f6) + 1754381;
                    }
                    break;
                case 1750750:
                    i10 = i17;
                    if (C0016.f9 - (C0016.f9 % 9509) != 0) {
                        str17 = "ۡۡۦ";
                        i17 = i10;
                        iM552 = C0014.m221(str17);
                    } else {
                        i17 = i10;
                        iM552 = (-1748409) ^ (C0015.f6 ^ C0016.f9);
                    }
                    break;
                case 1750751:
                    if (C0016.m649() >= 0) {
                        str11 = "ۡۤۢ";
                        iM552 = C0017.m657(str11);
                    } else {
                        iM552 = (C0017.f10 % C0016.f9) + 1750185;
                    }
                    break;
                case 1750753:
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 99;
                        iM552 = C0013.m152("ۦ۟ۦ");
                    } else {
                        str23 = "۟ۧۡ";
                        iM552 = C0017.m657(str23);
                    }
                    break;
                case 1750757:
                    this.f3285O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0);
                    if (C0017.f10 <= 0) {
                        iM552 = C0014.m221("ۤۧۧ");
                    } else {
                        str8 = "ۦۣۨ";
                        iM552 = C0015.m552(str8);
                    }
                    break;
                case 1750780:
                    if (i24 != 2) {
                        str4 = "ۥۣۤ";
                        iM552 = C0016.m643(str4);
                    } else if (C0013.f2 >= 0) {
                        C0015.m553();
                        iM552 = C0017.m657("ۣ۟ۤ");
                    } else {
                        str16 = "ۥۤۧ";
                        i9 = i23;
                        i23 = i9;
                        iM552 = C0013.m152(str16);
                    }
                    break;
                case 1750819:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1;
                    if (C0014.f3 - (C0015.f6 ^ (-7903)) >= 0) {
                        C0014.m223();
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        iM552 = C0013.m152("ۣۧۦ");
                    } else {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        iM552 = 1752509 + (C0016.f9 ^ C0014.f3);
                    }
                    break;
                case 1751532:
                    i7 = i20;
                    i20 = i7;
                    iM552 = 1749310 + (C0015.f6 ^ C0016.f9);
                    break;
                case 1751561:
                    if (C0013.f2 >= 0) {
                        C0016.f9 = 33;
                        str6 = "ۡ۠ۦ";
                        iM552 = C0017.m657(str6);
                    } else {
                        iM552 = (C0014.f3 - C0017.f10) + 1750794;
                    }
                    break;
                case 1751563:
                    O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(0);
                    if (C0017.m696() > 0) {
                        str7 = "ۧۥۨ";
                        iM552 = C0017.m657(str7);
                    } else {
                        C0013.f2 = 16;
                        iM552 = C0015.m552("ۥۣۤ");
                    }
                    break;
                case 1751649:
                    i7 = i20;
                    if (C0014.f3 * (C0015.f6 | (-7275)) >= 0) {
                        C0015.m553();
                        str21 = "ۦ۠ۧ";
                        i20 = i7;
                        iM552 = C0017.m657(str21);
                    } else {
                        i20 = i7;
                        iM552 = 1748487 + (C0014.f3 - C0015.f6);
                    }
                    break;
                case 1751656:
                    return true;
                case 1751684:
                    if (i20 != 2) {
                        i9 = i23;
                        if (C0015.f6 - (C0017.f10 - 9304) <= 0) {
                            C0014.f3 = 57;
                            i23 = i9;
                            iM552 = C0016.m643("۟ۤۦ");
                        } else {
                            i23 = i9;
                            iM552 = 1754190 + (C0016.f9 % C0015.f6);
                        }
                    } else {
                        int i29 = f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                        if (i29 > 0) {
                            f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = i29 - 1;
                            this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.notifyItemChanged(i29);
                            this.f3285O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0);
                            str11 = "ۦۣۨ";
                            iM552 = C0017.m657(str11);
                        } else if ((C0017.f10 ^ (C0014.f3 ^ (-942))) >= 0) {
                            iM552 = C0013.m152("ۣۤۥ");
                        } else {
                            str7 = "ۢۦ۟";
                            iM552 = C0017.m657(str7);
                        }
                    }
                    break;
                case 1751740:
                    if (C0015.m553() >= 0) {
                        i7 = i20;
                        str9 = "۟ۧۢ";
                        i20 = i7;
                        iM552 = C0014.m221(str9);
                    } else {
                        iM552 = (C0015.f6 * C0013.f2) + 1448255;
                    }
                    break;
                case 1751741:
                    return false;
                case 1751748:
                    i3 = f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    if (i3 == 0) {
                        f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = i3 + 1;
                        this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.notifyItemChanged(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                        this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.notifyItemChanged(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                        i2 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                        if (i2 == 1) {
                            i12 = i3;
                            if (C0014.f3 + (C0015.f6 % (-434)) <= 0) {
                                C0017.m696();
                                str7 = "ۣ۟ۡ";
                                i13 = i2;
                                iM552 = C0017.m657(str7);
                            } else {
                                i13 = i2;
                                iM552 = (C0013.f2 ^ C0013.f2) ^ 1751771;
                            }
                        } else if (C0016.m649() >= 0) {
                            C0016.m649();
                            iM552 = C0013.m152("ۨۧۧ");
                            i13 = i2;
                            i12 = i3;
                        } else {
                            iM552 = C0016.m643("ۣ۟۟");
                            i13 = i2;
                            i12 = i3;
                        }
                    } else if (C0014.f3 - (C0015.f6 | 638) <= 0) {
                        C0017.f10 = 82;
                        str19 = "۠ۦ۠";
                        i12 = i3;
                        iM552 = C0013.m152(str19);
                    } else {
                        i12 = i3;
                        iM552 = 1748736 ^ (C0016.f9 / C0015.f6);
                    }
                    break;
                case 1751771:
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(-1);
                    this.f3288O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO.setVisibility(8);
                    this.f3286O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo.setBackground(O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.f1363O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO);
                    iM552 = (C0013.f2 / C0015.f6) ^ 1750539;
                    break;
                case 1752456:
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.notifyItemChanged(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    i10 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                    if (i10 == 1 || i10 == 6) {
                        if (C0016.f9 - (C0016.f9 % 9509) != 0) {
                            str17 = "ۡۡۦ";
                            i17 = i10;
                            iM552 = C0014.m221(str17);
                        } else {
                            i17 = i10;
                            iM552 = (-1748409) ^ (C0015.f6 ^ C0016.f9);
                        }
                    } else if (C0013.f2 % (C0015.f6 - 8394) >= 0) {
                        C0016.m649();
                        i17 = i10;
                        iM552 = C0017.m657("ۨ۟۟");
                    } else {
                        i17 = i10;
                        iM552 = C0014.m221("ۨۤ۟");
                    }
                    break;
                case 1752486:
                    break;
                case 1752518:
                    i5 = i14;
                    if (C0017.f10 / (C0016.f9 ^ 3418) != 0) {
                        C0016.f9 = 23;
                        str22 = "۠۠ۥ";
                        i14 = i5;
                        iM552 = C0015.m552(str22);
                    } else {
                        i14 = i5;
                        iM552 = 1755588 ^ (C0015.f6 / C0017.f10);
                    }
                    break;
                case 1752612:
                    return true;
                case 1752616:
                    O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO(f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0);
                    iM552 = C0015.m552("ۥۣۤ");
                    break;
                case 1752641:
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        iM552 = C0017.m657("ۢۡۧ");
                    } else {
                        str21 = "ۢۢۧ";
                        iM552 = C0017.m657(str21);
                    }
                    break;
                case 1752642:
                    iM552 = (C0013.f2 ^ C0014.f3) ^ (-1747054);
                    break;
                case 1752644:
                    i6 = f3278O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;
                    if (i6 == 0) {
                        O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                        if (C0013.f2 * (C0014.f3 ^ (-1533)) <= 0) {
                            C0013.m114();
                            i24 = i6;
                            iM552 = C0017.m657("ۢۥۦ");
                        } else {
                            i24 = i6;
                            iM552 = C0013.m152("ۧۧ۟");
                        }
                    } else {
                        i24 = i6;
                        iM552 = (-1750781) ^ (C0017.f10 / C0015.f6);
                    }
                    break;
                case 1752708:
                    if (C0017.m696() <= 0) {
                        C0014.f3 = 46;
                        iM552 = C0017.m657("۠ۦۡ");
                    } else {
                        str15 = "۟ۤۢ";
                        iM552 = C0014.m221(str15);
                    }
                    break;
                case 1752741:
                    this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.notifyItemChanged(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                    O00000OOoOOO00O00o0ooooooooO000ooooO0000(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                    if (C0015.f6 >= 0) {
                        C0016.f9 = 35;
                        iM552 = C0015.m552("ۢۧۥ");
                    } else {
                        iM552 = (C0015.f6 | C0016.f9) + 1750343;
                    }
                    break;
                case 1753414:
                    i11 = f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                    if (i11 != -1) {
                        if (C0015.f6 + C0013.f2 + 5610 <= 0) {
                            C0016.m649();
                            i19 = i11;
                            iM552 = C0017.m657("ۡ۟ۧ");
                        } else {
                            i19 = i11;
                            iM552 = C0015.m552("ۦۤۧ");
                        }
                    } else if (C0016.f9 <= 0) {
                        C0014.f3 = 74;
                        i19 = i11;
                        iM552 = C0016.m643("۟ۦۦ");
                    } else {
                        i19 = i11;
                        iM552 = (C0015.f6 / C0015.f6) + 1754381;
                    }
                    break;
                case 1753422:
                    i4 = i16;
                    if (C0017.f10 - (C0014.f3 - 9162) <= 0) {
                        C0017.f10 = 19;
                        str18 = "ۦۤۢ";
                        i16 = i4;
                        iM552 = C0015.m552(str18);
                    } else {
                        i16 = i4;
                        iM552 = 2191787 + (C0015.f6 * C0014.f3);
                    }
                    break;
                case 1753509:
                    iM552 = C0016.f9 / (C0013.f2 * 1866) != 0 ? C0013.m152("ۣۨۢ") : (C0017.f10 - C0015.f6) + 1747174;
                    break;
                case 1753546:
                case 1755619:
                    if (C0015.f6 >= 0) {
                        str2 = "ۤۡ۠";
                        iM552 = C0016.m643(str2);
                    } else {
                        iM552 = C0016.m643("ۥ۟ۢ");
                    }
                    break;
                case 1753547:
                    if (C0015.f6 < 0) {
                        str9 = "ۢۧۤ";
                        iM552 = C0014.m221(str9);
                    } else {
                        C0014.m223();
                        str8 = "ۣۦۨ";
                        iM552 = C0015.m552(str8);
                    }
                    break;
                case 1753577:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1.notifyItemChanged(i19);
                    if ((C0013.f2 ^ (C0013.f2 / 6469)) >= 0) {
                        C0017.f10 = 65;
                        i2 = i13;
                        i3 = i12;
                        iM552 = C0016.m643("ۣ۟۟");
                        i13 = i2;
                        i12 = i3;
                    } else {
                        iM552 = (C0015.f6 / C0017.f10) + 1754382;
                    }
                    break;
                case 1753631:
                    if (C0015.f6 / (C0017.f10 * (-2901)) == 0) {
                        C0016.m649();
                        iM552 = C0017.m657("ۣ۠۠");
                    } else {
                        iM552 = (C0015.f6 | C0016.f9) + 1748359;
                    }
                    break;
                case 1753695:
                    this.f3284O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    str = "ۥ۟ۢ";
                    iM552 = C0015.m552(str);
                    break;
                case 1753697:
                    this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.notifyItemChanged(f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0);
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    int i30 = f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.getClass();
                    i18 = f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                    f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = i30;
                    if (i18 != -1) {
                        if (C0016.m649() >= 0) {
                            C0015.f6 = 94;
                            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                            iM552 = C0014.m221("ۥۨۨ");
                        } else {
                            o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                            iM552 = 1747486 + C0014.f3 + C0013.f2;
                        }
                    } else if (C0014.f3 - (C0015.f6 ^ (-7903)) >= 0) {
                        C0014.m223();
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        iM552 = C0013.m152("ۣۧۦ");
                    } else {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO1 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;
                        iM552 = 1752509 + (C0016.f9 ^ C0014.f3);
                    }
                    break;
                case 1753702:
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2.notifyItemChanged(i22);
                    if (C0016.f9 + (C0017.f10 | 4051) <= 0) {
                        C0017.m696();
                        iM552 = C0016.m643("ۣۣۥ");
                    } else {
                        str7 = "۟ۤۢ";
                        iM552 = C0017.m657(str7);
                    }
                    break;
                case 1754382:
                    O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o();
                    if (C0015.f6 >= 0) {
                        iM552 = C0013.m152("ۦۥۤ");
                    } else {
                        str = "۟ۥۥ";
                        iM552 = C0015.m552(str);
                    }
                    break;
                case 1754384:
                    this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.notifyItemChanged(f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0);
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4 = this.f3282O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    int i31 = f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                    o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4.getClass();
                    i22 = f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;
                    f3277O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = i31;
                    if (i22 == -1) {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4;
                        if (C0017.m696() <= 0) {
                            C0014.f3 = 46;
                            iM552 = C0017.m657("۠ۦۡ");
                        } else {
                            str15 = "۟ۤۢ";
                            iM552 = C0014.m221(str15);
                        }
                    } else if ((C0015.f6 ^ (C0014.f3 % 9578)) >= 0) {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4;
                        iM552 = C0013.m152("ۣۧ۠");
                    } else {
                        o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO2 = o0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO4;
                        iM552 = C0014.m221("ۦۨۨ");
                    }
                    break;
                case 1754409:
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.notifyItemChanged(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    str14 = "ۤۤۨ";
                    iM552 = C0015.m552(str14);
                    break;
                case 1754502:
                    if (C0017.m696() <= 0) {
                        iM552 = C0013.m152("ۣۣۤ");
                    } else {
                        str5 = "ۡۧ۠";
                        iM552 = C0017.m657(str5);
                    }
                    break;
                case 1754570:
                    this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.notifyItemChanged(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                    this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o.notifyItemChanged(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o);
                    iM552 = C0014.f3 * (C0013.f2 + 5773) <= 0 ? C0013.m152("۠ۨ") : C0016.f9 + C0013.f2 + 1752593;
                    break;
                case 1754598:
                    this.f3283O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                    iM552 = (C0013.f2 | C0016.f9) ^ (-1747649);
                    break;
                case 1754623:
                    str3 = "ۣۡۨ";
                    i4 = i16;
                    i16 = i4;
                    iM552 = C0017.m657(str3);
                    break;
                case 1754632:
                    O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o();
                    str13 = "ۢۡۧ";
                    iM552 = C0014.m221(str13);
                    break;
                case 1755336:
                    if (C0013.f2 + (C0016.f9 * 3642) > 0) {
                        C0016.f9 = 63;
                        iM552 = C0016.m643("ۦۤۨ");
                    } else {
                        iM552 = (C0013.f2 | C0015.f6) + 1754759;
                    }
                    break;
                case 1755338:
                    f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = 0;
                    O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo.O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo = this.f3281O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;
                    o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.notifyItemChanged(o0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo.getItemCount() - 1);
                    if (C0016.f9 % (C0017.f10 - 4749) > 0) {
                        str4 = "ۦۨۡ";
                        iM552 = C0016.m643(str4);
                    } else {
                        C0014.f3 = 72;
                        str5 = "۟ۥۥ";
                        iM552 = C0017.m657(str5);
                    }
                    break;
                case 1755369:
                    if (i14 == 0) {
                        if (!((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO) ((O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0) this.f3279O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.f2972O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.get(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO)).f963O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.get(f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o)).f967O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo.isEmpty()) {
                            iM552 = C0013.m152("۟ۧۧ");
                        } else if (C0013.f2 % (C0015.f6 + 6251) >= 0) {
                            C0014.f3 = 79;
                            iM552 = C0016.m643("ۥۧۦ");
                        } else {
                            str23 = "۠ۢۧ";
                            iM552 = C0017.m657(str23);
                        }
                    } else if (C0016.m649() >= 0) {
                        C0017.f10 = 40;
                        str23 = "ۤۢۤ";
                        iM552 = C0017.m657(str23);
                    } else {
                        iM552 = C0017.f10 + C0016.f9 + 1750393;
                    }
                    break;
                case 1755406:
                    if ((C0017.f10 ^ (C0014.f3 ^ (-942))) >= 0) {
                        iM552 = C0013.m152("ۣۤۥ");
                    } else {
                        str7 = "ۢۦ۟";
                        iM552 = C0017.m657(str7);
                    }
                    break;
                case 1755430:
                    if (i13 == 8) {
                        if (C0013.f2 + (C0015.f6 % (-5438)) >= 0) {
                            C0016.f9 = 46;
                            iM552 = C0014.m221("ۤۥۥ");
                        } else {
                            iM552 = (C0014.f3 ^ C0013.f2) + 1752726;
                        }
                    } else if (C0015.f6 - (C0014.f3 + 9813) < 0) {
                        C0014.f3 = 98;
                        str = "ۤۥۧ";
                        iM552 = C0015.m552(str);
                    } else {
                        str19 = "۟ۢۥ";
                        iM552 = C0013.m152(str19);
                    }
                    break;
                case 1755462:
                    if (i16 == 1) {
                        int i32 = O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;
                        if (i32 < this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.getItemCount() - 1) {
                            O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO++;
                            this.f3280O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO.notifyItemChanged(i32);
                            this.f3283O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0.O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o(O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO);
                            if (C0015.f6 >= 0) {
                                C0015.m553();
                                iM552 = C0015.m552("۟ۧۡ");
                            } else {
                                str12 = "ۨۤۨ";
                                iM552 = C0016.m643(str12);
                            }
                        } else if (C0014.f3 <= 0) {
                            C0017.f10 = 99;
                            iM552 = C0013.m152("ۦ۟ۦ");
                        } else {
                            str23 = "۟ۧۡ";
                            iM552 = C0017.m657(str23);
                        }
                    } else if (C0016.m649() >= 0) {
                        str11 = "ۡۤۢ";
                        iM552 = C0017.m657(str11);
                    } else {
                        iM552 = (C0017.f10 % C0016.f9) + 1750185;
                    }
                    break;
                case 1755463:
                    if ((C0015.f6 | C0014.f3 | 4468) >= 0) {
                        C0015.m553();
                        iM552 = C0013.m152("ۧ۟ۨ");
                    } else {
                        str17 = "ۣۨۧ";
                        i10 = i17;
                        i17 = i10;
                        iM552 = C0014.m221(str17);
                    }
                    break;
                case 1755491:
                    if (i17 != 8) {
                        i11 = i19;
                        if (C0016.f9 <= 0) {
                            C0014.f3 = 74;
                            i19 = i11;
                            iM552 = C0016.m643("۟ۦۦ");
                        } else {
                            i19 = i11;
                            iM552 = (C0015.f6 / C0015.f6) + 1754381;
                        }
                    } else if (C0014.f3 * C0017.f10 * 3071 <= 0) {
                        C0016.f9 = 76;
                        iM552 = C0016.m643("۟ۧۧ");
                    } else {
                        str6 = "ۣۡۦ";
                        iM552 = C0017.m657(str6);
                    }
                    break;
                case 1755500:
                    if ((C0015.f6 ^ (C0013.f2 / (-4449))) >= 0) {
                        C0014.m223();
                        iM552 = C0017.m657("۟ۤۢ");
                    } else {
                        iM552 = C0017.m657("ۣۣۤ");
                    }
                    break;
                case 1755527:
                    iM552 = i15 == 8 ? C0013.m114() <= 0 ? C0013.m152("۟ۨۧ") : (C0014.f3 - C0016.f9) ^ 1755581 : (C0013.f2 * C0015.f6) + 1449220;
                    break;
                case 1755531:
                    i2 = i13;
                    if (C0014.f3 + (C0015.f6 % (-434)) <= 0) {
                        C0017.m696();
                        str7 = "ۣ۟ۡ";
                        i13 = i2;
                        iM552 = C0017.m657(str7);
                    } else {
                        i13 = i2;
                        iM552 = (C0013.f2 ^ C0013.f2) ^ 1751771;
                    }
                    break;
                case 1755588:
                    f3276O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = 0;
                    str10 = "ۤۡۨ";
                    iM552 = C0013.m152(str10);
                    break;
                case 1755592:
                    i8 = i21;
                    if (C0014.m223() <= 0) {
                        C0014.f3 = 92;
                        i21 = i8;
                        iM552 = C0014.m221("ۤۡ");
                    } else {
                        i21 = i8;
                        iM552 = (C0015.f6 ^ C0017.f10) ^ (-1750646);
                    }
                    break;
                default:
                    break;
            }
        }
    }
}
