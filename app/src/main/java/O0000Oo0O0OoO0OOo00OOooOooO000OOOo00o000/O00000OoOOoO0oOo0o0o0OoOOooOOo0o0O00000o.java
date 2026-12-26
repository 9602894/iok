package O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;

import android.text.TextUtils;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.media3.common.PlaybackException;
import androidx.media3.exoplayer.analytics.AnalyticsListener;
import androidx.media3.exoplayer.audio.SilenceSkippingAudioProcessor;
import androidx.recyclerview.widget.ItemTouchHelper;
import com.github.tvbox.osc.base.App;
import com.github.tvbox.osc.base.C0013;
import com.github.tvbox.osc.base.C0014;
import com.github.tvbox.osc.bean.AddressItem;
import com.github.tvbox.osc.bean.ShortcutsMenuItem;
import com.github.tvbox.osc.ui.activity.C0015;
import com.github.tvbox.osc.ui.dialog.C0016;
import com.github.tvbox.osc.ui.dialog.C0017;
import com.github.tvbox.osc.ui.dialog.O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo;
import com.orhanobut.hawk.Hawk;
import com.tencent.smtt.sdk.TbsListener;
import com.tencent.smtt.sdk.TbsMediaPlayer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import tv.danmaku.ijk.media.player.IjkMediaMeta;

/* JADX INFO: loaded from: classes3.dex */
public final class O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o {

    /* JADX INFO: renamed from: O0000o0oO000o0OO00oOoOOO0OOOO0ooOO000oOO, reason: collision with root package name */
    public static O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o f1440O0000o0oO000o0OO00oOoOOO0OOOO0ooOO000oOO;

    /* JADX INFO: renamed from: short, reason: not valid java name */
    private static final short[] f0short = {2339, 2350, 2346, 2351, 2350, 2361, 2360, 24155, 24107, 1988, 1988, 1974, 2017, 2017, 1974, 2047, 2047, 1916, 1900, 1901, 1817, 1817, 1817, 1817, 1817, 1817, 2012, 1991, 2014, 2014, 3062, 3021, 3018, 3031, 3025, 3014, 3024, 3025, 3030, 3066, 3040, 3051, 3056, 3066, 3017, 3020, 3030, 3025, 1965, 910, 917, 908, 908, 417, 385, 417, 385, 1066, 1106, 2023, 2018, 2045, 2030, 2004, 2046, 2041, 2023, 2004, 2023, 2018, 2040, 2047, 1767, 1049, 1040, 1121, 3117, 3112, 3127, 3108, 3102, 3108, 3121, 3110, 3102, 3117, 3112, 3122, 3125, 2554, 2559, 2528, 2547, 2505, 2558, 2547, 2551, 2546, 2547, 2532, 2533, 2505, 2554, 2559, 2533, 2530, 1156, 1161, 1165, 1160, 1161, 1182, 1183, 21500, 21388, 892, 889, 870, 885, 847, 869, 881, 847, 892, 889, 867, 868, 2703, 2690, 2690, 2737, 2694, 2699, 2703, 2698, 2699, 2716, 2717, 2737, 2694, 2703, 2717, 2694, 2691, 2703, 2718, 2074, 2108, 2090, 2109, 2146, 2062, 2088, 2090, 2081, 2107, 547, 535, 549, 531, 538, 531, 533, 514, 531, 530, 2819, 2822, 2841, 2826, 2864, 2821, 2844, 2816, 2817, 2864, 2819, 2822, 2844, 2843, 23862, -27829, 19522, 25548, 27564, 22558, 23813, 22864, -31953, 20730, 21985, 2250, 2255, 2256, 2243, 2297, 2259, 2260, 2250, 2297, 2250, 2255, 2261, 2258, 23205, 20129, -30132, 32412, 21493, 22804, 2104, 2098, 2095, 1395, 1382, 1393, 31269, 24174, -29048, 31320, 1238, 1219, 1236, 22726, 32169, 24918, 20810, 21628, 30910, 23049, -32650, 21411, 22200, -31534, 27809, 27189, 26567, 21015, -29759, 25060, 25546, 22244, 24419, 27779, 27652, 22194, 26514, 31872, -27662, -29215, 3012, 3010, 3013, 3014, -25716, -25659, 26975, 30034, 29306, 27638, 26628, 27031, -30953, 29639, 2303, 2282, 2283, 27985, 23453, -28918, 24427, 3316, 3309, 22707, -29353, 22674, 1088, 21986, -25697, 2867, 2866, 2852, 2868, 22011, -28315, 1229, 1240, 1231, -28010, -30006, 24813, 24905, 23070, -32671, 2125, 2124, 2138, 2122, -24626, -26310, 25416, 22118, 1014, 23413, -24597, 28464, -28727, -27456, -30817, 23775, 20903, 23902, -27869, 21813, 27596, 21931, -28716, 20802, 28603, 23124, 32493, 29625, 22514, 21418, 24025, 850, 26184, 22234, 22247, -30138, -29119, -27744, 20911, 32722, 25385, 31789, 24801, -28445, -32163, 22059, -31178, 22347, -30862, 21252, -31455, 29891, 21806, 27058, -30439, 22928, 23375, 20576, 25017, 32180, 1247, 1226, 1227, 24945, 22461, 1746, 1743, 1739, 1731, 1753, 1756, 1737, 1736, 1731, 1753, 1749, 1731, 1738, 1731, 1733, 1746, -32614, -28211, 24923, 29218, 24929, 20861, 21579, 30857, -29841, 23310, 2193, 2184, 23766, -30414, 23799, 1034, 1055, 1032, 22554, 32117, 22951, -32655, 27220, 26746, 23892, 2013, 2011, 2012, 2015, -26731, -26660, -24911, -26555, 25143, 22297, 23906, 31195, 29839, 20676, 21660, 23279, 2530, 2551, 2528, 30388, 21247, -32231, 30409, 26223, 32125, -28145, -29668, 21177, 22616, 2420, 2430, 2403, 2536, 2454, 2544, 24411, 24994, 18109, 22765, 28033, 29068, 30372, 28456, 27866, 27977, -31799, 30489, 23769, 28473, 28606, 21768, -29504, 27235, -29058, 28919, 19697, -26030, 20685, 25000, -31183, 28226, 26838, 25892, 25903, 27854, 30566, 23702, -31756, 29206, 28590, 21784, 28826, -27965, 28277, 18986, 839, 848, 838, 858, 857, 832, 833, 860, 858, 859, 842, 856, 858, 849, 848, 842, 838, 848, 857, 848, 854, 833, 2366, 2347, 2358, 2348, 2345, 2342, 2345, 2360, 2347, 2346, 2342, 2346, 2364, 2349, 2342, 2346, 2364, 2357, 2364, 2362, 2349, 2561, 2572, 2572, 2583, 2577, 2566, 2560, 2566, 2570, 2581, 2566, 2577, 2588, 2576, 2566, 2583, 2588, 2576, 2566, 2575, 2566, 2560, 2583, 474, 463, 472, 448, 460, 471, 464, 456, 448, 459, 454, 463, 474, 448, 460, 474, 467, 474, 476, 459, 2654, 2641, 2630, 2649, 2647, 2641, 2628, 2649, 2655, 2654, 2639, 2627, 2645, 2652, 2645, 2643, 2628, 3172, 3170, 3173, 3174, 3177, 3170, 3189, 3174, 3177, 3173, 3187, 3194, 3187, 3189, 3170, 1964, 1969, 1958, 1974, 1981, 1980, 1959, 1959, 1964, 1957, 1952, 1959, 1966, 1974, 1978, 1964, 1957, 1964, 1962, 1981, 3304, 3308, 3296, 3302, 3300, 3298, 3296, 3298, 3305, 3300, 3326, 3314, 3300, 3309, 3300, 3298, 3317, 2706, 2695, 2704, 2708, 2710, 2708, 2719, 2706, 2696, 2692, 2706, 2715, 2706, 2708, 2691, 945, 934, 928, 940, 941, 941, 934, 928, 951, 956, 938, 941, 935, 934, 955, 2188, 2183, 2176, 2199, 2205, 2202, 2180, 1462, 1480, 1454, 1444, 1463, 1460, 1468, 1460, 1444, 1451, 1449, 1458, 1460, 1449, 1458, 1455, 1442, 2380, 2385, 2389, 2397, 2375, 2379, 2384, 2385, 2398, 2380, 2375, 2389, 2391, 2396, 2397, 744, 756, 761, 737, 743, 762, 761, 763, 755, 743, 748, 737, 744, 765, 1933, 1934, 1932, 1924, 1928, 1949, 1920, 1946, 1921, 1931, 1936, 1947, 1927, 1930, 1922, 1930, 1936, 1948, 1930, 1923, 1930, 1932, 1947, 2713, 2693, 2696, 2688, 2696, 2706, 2718, 2696, 2689, 2696, 2702, 2713, 3189, 3184, 3183, 3196, 3174, 3194, 3190, 3191, 3191, 3196, 3194, 3181, 3174, 3181, 3184, 3188, 3196, 3190, 3180, 3181, 961, 989, 976, 968, 974, 963, 980, 991, 981, 980, 963, 1733, 1753, 1748, 1740, 1738, 1729, 1740, 1733, 1744, 626, 622, 611, 635, 637, 625, 609, 611, 622, 615, 2436, 2457, 2461, 2453, 2479, 2454, 2463, 2434, 2461, 2449, 2436, 1537, 1565, 1537, 1563, 1556, 1558, 1547, 1552, 1537, 1543, 1552, 1549, 1547, 1546, 1072, 1068, 1072, 1066, 1061, 1063, 1082, 1057, 1072, 1078, 1057, 1084, 1082, 1083, 29383, -28514, -27907, 23654, 28763, -28158, -28575, 24314, 2242, 2263, 2240, 2264, 2243, 2242, 2260, 2244, 2264, 2260, 2242, 2259, 1922, 1943, 1920, 1944, 1923, 1922, 1940, 1924, 1944, 1940, 1922, 1939, 23159, -32760, 2084, 2085, 2099, 2083, 21525, -29078, 1606, 1607, 1617, 1601, 610, 623, 628, 628, 623, 621, 639, 612, 613, 627, 611, 639, 627, 613, 628, 3150, 3139, 3160, 3160, 3139, 3137, 3155, 3144, 3145, 3167, 3151, 3155, 3167, 3145, 3160, 21979, -25690, 2826, 2827, 2845, 2829, 21651, -25874, 2626, 2627, 2645, 2629, 1418, 1408, 1420, 1421, 1436, 1418, 1421, 1418, 1431, 1418, 1410, 1423, 1436, 1424, 1414, 1431, 2330, 2320, 2332, 2333, 2316, 2330, 2333, 2330, 2311, 2330, 2322, 2335, 2316, 2304, 2326, 2311, 24065, 24824, -28311, 21416, 22349, 27060, -26587, 23268, 419, 438, 417, 441, 421, 423, 421, 430, 419, 441, 438, 423, 434, 430, 441, 437, 419, 434, 1005, 1016, 1007, 1015, 1003, 1001, 1003, 992, 1005, 1015, 1016, 1001, 1020, 992, 1015, 1019, 1005, 1020, 2812, 
    2793, 2814, 30122, 20961, -30890, 21821, 1967, 1978, 1965, 30969, 23730, -30203, 22638, 1668, 1680, 1665, 1676, 1674, 1690, 1682, 1668, 1678, 1678, 1685, 1668, 1685, 1664, 1687, 2674, 2662, 2679, 2682, 2684, 2668, 2660, 2674, 2680, 2680, 2659, 2674, 2659, 2678, 2657, -27801, -25595, 22747, 19273, -24647, -28453, 21509, 18327, 1461, 1460, 1454, 1464, 1471, 1445, 1460, 1443, 1469, 1456, 1458, 1464, 1471, 1462, 2577, 2576, 2570, 2588, 2587, 2561, 2576, 2567, 2585, 2580, 2582, 2588, 2587, 2578, -27611, -29575, 26206, 26618, -28292, -30432, 25351, 25251, 2338, 2355, 2350, 2338, 2345, 2341, 2367, 2348, 2355, 1871, 1886, 1859, 1871, 1860, 1864, 1874, 1857, 1886, 22801, 19733, -30216, 32040, 3298, 3303, 3325, 3322, 3313, 3321, 3303, 3306, 3322, 3302, 2685, 2680, 2658, 2661, 2670, 2662, 2680, 2677, 2661, 2681, 20728, -30073, 22866, 23625, 1853, 1840, 1835, 1835, 1840, 1842, 1824, 1832, 1846, 1851, 1835, 1847, 1440, 1453, 1462, 1462, 1453, 1455, 1469, 1461, 1451, 1446, 1462, 1450, 23943, -27654, 19699, 25469, 27421, 22703, 23988, 2309, 2327, 2320, 2308, 2331, 2327, 2309, 2317, 2334, 2333, 2323, 2326, 2331, 2332, 2325, 2752, 2770, 2773, 2753, 2782, 2770, 2752, 2760, 2779, 2776, 2774, 2771, 2782, 2777, 2768, 2012, 1998, 1993, 2013, 1986, 1998, 2012, 21771, -30506, 31696, 20512, 2141, 2127, 2120, 2140, 2115, 2127, 2141, 23178, -30889, 29777, 24481, 2295, 2290, 2285, 2302, 2276, 2280, 2291, 2292, 2284, 2276, 2287, 2290, 2294, 2302, 1866, 1871, 1872, 1859, 1881, 1877, 1870, 1865, 1873, 1881, 1874, 1871, 1867, 1859, 28148, 29424, 28220, -25026, 27296, 30116, 26984, -26262, 1028, 1025, 1054, 1037, 1047, 1051, SilenceSkippingAudioProcessor.DEFAULT_SILENCE_THRESHOLD_LEVEL, 1031, 1055, 1047, 1030, 1037, 1052, 1047, 1051, 1048, 1037, 1037, 1036, 2949, 2944, 2975, 2956, 2966, 2970, 2945, 2950, 2974, 2966, 2951, 2956, 2973, 2966, 2970, 2969, 2956, 2956, 2957, 27269, 30081, 29674, -25436, 24738, 32678, 31181, -27005, 3109, 3104, 3135, 3116, 3126, 3114, 3105, 3112, 3111, 3111, 3116, 3109, 3126, 3131, 3116, 3135, 3116, 3131, 3130, 3116, 1565, 1560, 1543, 1556, 1550, 1554, 1561, 1552, 1567, 1567, 1556, 1565, 1550, 1539, 1556, 1543, 1556, 1539, 1538, 1556, 25880, 21898, 21943, -30442, 25067, 20857, 20804, -29211, 2857, 2860, 2867, 2848, 2874, 2854, 2871, 2858, 2870, 2870, 2874, 2850, 2871, 2858, 2864, 2869, 1320, 1325, 1330, 1313, 1339, 1319, 1334, 1323, 1335, 1335, 1339, 1315, 1334, 1323, 1329, 1332, -32442, -25433, 24232, 28885, -31376, -26479, 23198, 29923, 500, 497, 494, 509, 487, 491, 499, 497, 488, 487, 488, 505, 491, 491, 495, 503, 490, 508, 3063, 3058, 3053, 3070, 3044, 3048, 3056, 3058, 3051, 3044, 3051, 3066, 3048, 3048, 3052, 3060, 3049, 3071, 23543, -24727, 20802, 29317, 22383, -27663, 24026, 32285, 1193, 1200, 1210, 1190, 1200, 1207, 1190, 1193, 1200, 1210, 552, 561, 571, 551, 561, 566, 551, 552, 561, 571, 20818, 22188, 22867, 32715, 22318, 20688, 24367, 31159, 2128, 2132, 2120, 2114, 2122, 2142, 2116, 2137, 2120, 2133, 1191, 1187, 1215, 1205, 1213, 1193, 1203, 1198, 1215, 1186, 22009, -26099, -26094, 23528, 23161, -27251, -27246, 21608, 1177, 1172, 1172, 1167, 1156, 1160, 1167, 1178, 1161, 1167, 282, 279, 279, 268, 263, 267, 268, 281, 266, 268, 24141, 26231, -32601, 21858, 23742, 25732, -32172, 22417, 1398, 1401, 1402, 1382, 1392, 1386, 1392, 1381, 1394, 1366, 1369, 1370, 1350, 1360, 1354, 1360, 1349, 1362, 22311, -27719, 1553, 1540, 1555, 21747, -28563, 1477, 1488, 1479, 2257, 2256, 2269, 2268, 2246, 2271, 2264, 2255, 2262, 2251, 3045, 3044, 3049, 3048, 3058, 3051, 3052, 3067, 3042, 3071, 21779, -28275, 24918, -32337, 20688, -27570, 25749, -31636, 2294, 2282, 2279, 2303, 2276, 2279, 2277, 2285, 2297, 2287, 2274, 1914, 1894, 1899, 1907, 1896, 1899, 1897, 1889, 1909, 1891, 1902, 24271, 27951, 24598, -31785, 21419, 24651, 28018, -29005, 1742, 1749, 1746, 1743, 1737, 1758, 1736, 1737, 1742, 1730, 1744, 1752, 1747, 1736, 1832, 1843, 1844, 1833, 1839, 1848, 1838, 1839, 1832, 1828, 1846, 1854, 1845, 1838, 21602, 26878, -30635, 22748, 22125, 27377, -30118, 23251, 2199, 2196, 2197, 2177, 2239, 2224, 2239, 2226, 2215, 2212, 2235, 2234, 2219, 2220, 2239, 2218, 2231, 2225, 2224, 565, 566, 567, 547, 541, 530, 541, 528, 517, 518, 537, 536, 521, 526, 541, 520, 533, 531, 530, 2092, 2095, 2094, 2106, 2069, 2071, 2058, 2055, 2048, 2070, 2060, 2079, 2048, 2485, 2486, 2487, 2467, 2444, 2446, 2451, 2462, 2457, 2447, 2453, 2438, 2457, 1603, 1630, 1609, 1625, 1636, 1651, 1632, 1632, 1635, 1652, 1600, 1641, 1652, 1622, 1642, 1639, 1663, 1636, 1639, 1637, 1645, 1611, 1653, 716, 721, 710, 726, 747, 764, 751, 751, 748, 763, 719, 742, 763, 729, 741, 744, 752, 747, 744, 746, 738, 708, 762, 2971, 2950, 2944, 2953, 2999, 3000, 2999, 3002, 2991, 2988, 2995, 2994, 2979, 2980, 2999, 2978, 3007, 3001, 3000, 1501, 1472, 1478, 1487, 1521, 1534, 1521, 1532, 1513, 1514, 1525, 1524, 1509, 1506, 1521, 1508, 1529, 1535, 1534, 867, 864, 872, 870, 865, 863, 865, 872, 3152, 3155, 3163, 3157, 3154, 3180, 3154, 3163, 2108, 2111, 2103, 2105, 2110, 2052, 2101, 2088, 2084, 1075, 1072, 1080, 1078, 1073, 1035, 1082, 1063, 1067, 768, 769, 780, 781, 804, 775, 783, 769, 774, 828, 781, 784, 796, 520, 521, 516, 517, 556, 527, 519, 521, 526, 564, 517, 536, 532, 2700, 2703, 2695, 2697, 2702, 2740, 2693, 2712, 2708, 2723, 2703, 2700, 2703, 2706, 1640, 1643, 1635, 1645, 1642, 1616, 1633, 1660, 1648, 1607, 1643, 1640, 1643, 1654, 518, 516, 537, 529, 516, 531, 517, 517, 564, 535, 516, 565, 537, 538, 537, 516, 2511, 2509, 2512, 2520, 2509, 2522, 2508, 2508, 2557, 2526, 2509, 2556, 2512, 2515, 2512, 2509, 898, 897, 905, 903, 896, 958, 896, 905, 945, 938, 921, 907, 898, 898, 945, 922, 903, 899, 907, 498, 497, 505, 503, 496, 462, 496, 505, 449, 474, 489, 507, 498, 498, 449, 490, 503, 499, 507, 734, 733, 712, 712, 713, 754, 729, 708, 704, 712, 750, 706, 705, 706, 735, 1370, 1369, 1356, 1356, 1357, 1398, 1373, 1344, 1348, 1356, 1386, 1350, 1349, 1350, 1371, 1276, 1279, 1258, 1258, 1259, 1232, 1275, 1254, 1250, 1258, 1245, 1262, 1259, 1254, 1274, 1276, 3157, 3158, 3139, 3139, 3138, 3193, 3154, 3151, 3147, 3139, 3188, 3143, 
    3138, 3151, 3155, 3157, 1559, 1537, 1543, 1536, 1563, 1561, 1547, 1558, 1557, 1559, 1567, 1555, 1542, 1563, 1537, 1562, 1552, 1547, 1559, 1563, 1560, 1563, 1542, 1969, 1959, 1953, 1958, 1981, 1983, 1965, 1968, 1971, 1969, 1977, 1973, 1952, 1981, 1959, 1980, 1974, 1965, 1969, 1981, 1982, 1981, 1952, 3156, 3166, 3154, 3155, 3170, 3167, 3164, 3166, 3158, 3162, 3151, 3154, 3144, 3155, 3161, 3170, 3166, 3154, 3153, 3154, 3151, 1930, 1920, 1932, 1933, 1980, 1921, 1922, 1920, 1928, 1924, 1937, 1932, 1942, 1933, 1927, 1980, 1920, 1932, 1935, 1932, 1937, 2608, 2605, 2620, 2593, 2565, 2619, 2610, 2451, 2446, 2463, 2434, 2470, 2456, 2449, 1504, 1509, 1521, 1524, 1505, 1520, 1472, 1511, 1529, 1209, 1212, 1192, 1197, 1208, 1193, 1177, 1214, 1184, 2814, 2815, 2802, 2803, 2793, 2808, 2787, 2811, 2804, 2803, 2788, 2277, 2276, 2281, 2280, 2290, 2275, 2296, 2272, 2287, 2280, 2303, -27502, -30771, 23693, 20981, -25100, -29013, 21995, 22675, 631, 619, 632, 618, 610, 618, 616, 629, 638, 628, 632, 610, 627, 632, 628, 610, 619, 610, 612, 627, 1357, 1361, 1346, 1360, 1368, 1360, 1362, 1359, 1348, 1358, 1346, 1368, 1353, 1346, 1358, 1368, 1361, 1368, 1374, 1353, -32476, 21842, -31881, 29333, -32277, 21917, -31816, 29274, 2314, 2327, 2323, 2331, 2305, 2317, 2326, 2327, 2328, 2314, 2305, 2321, 2320, 484, 505, 509, 501, 495, 483, 504, 505, 502, 484, 495, 511, 510, 24181, 21850, 25731, 30862, 23214, 20865, 24664, 31829, 2438, 2446, 2438, 2436, 2457, 2450, 2456, 2452, 2456, 2436, 2462, 2457, 2440, 2446, 2364, 2356, 2364, 2366, 2339, 2344, 2338, 2350, 2338, 2366, 2340, 2339, 2354, 2356, -30619, 23571, 23247, 27973, -32582, 21708, 21008, 26010, 867, 883, 866, 889, 864, 868, 879, 883, 881, 883, 888, 885, 2809, 2793, 2808, 2787, 2810, 2814, 2805, 2793, 2795, 2793, 2786, 2799, -31750, 26060, 32243, 22968, -31529, 25313, 31454, 24213, 1449, 1448, 1445, 1444, 1470, 1442, 1417, 1408, 1423, 1423, 1412, 1421, 1470, 1453, 1454, 1446, 1454, 2954, 2955, 2950, 2951, 2973, 2945, 2986, 2979, 2988, 2988, 2983, 2990, 2973, 2958, 2957, 2949, 2957, 24089, -31642, 23280, 25609, 23222, -32567, 24159, 24742, 1170, 1171, 1182, 1183, 1157, 1176, 1205, 1198, 1198, 1205, 1207, 1157, 1174, 1173, 1181, 1173, 1183, 1182, 1171, 1170, 1160, 1173, 1208, 1187, 1187, 1208, 1210, 1160, 1179, 1176, 1168, 1176, 21628, -26111, 23575, 25326, 23239, -27462, 21164, 27733, 1279, 1271, 1279, 1277, 1248, 1259, 1249, 1261, 1250, 1277, 1249, 1275, 1254, 1275, 1277, 1276, 2239, 2231, 2239, 2237, 2208, 2219, 2209, 2221, 2210, 2237, 2209, 2235, 2214, 2235, 2237, 2236, -30680, 23646, -29629, 23870, -31869, 22517, -30744, 22165, 1242, 1222, 1227, 1235, 1237, 1227, 1222, 1222, 1237, 1241, 1221, 1247, 1240, 1225, 1231, 1687, 1675, 1670, 1694, 1688, 1670, 1675, 1675, 1688, 1684, 1672, 1682, 1685, 1668, 1666, -25772, 22687, 20995, 25993, -27043, 21910, 24330, 26752, 503, 508, 499, 496, 510, 503, 493, 510, 509, 497, 499, 510, 493, 484, 507, 502, 503, 509, 1116, 1111, 1112, 1115, 1109, 1116, 1094, 1109, 1110, 1114, 1112, 1109, 1094, 1103, 1104, 1117, 1116, 1110, 21421, 22658, 27521, 23453, -31381, -27588, 24290, 21965, 26318, 22226, -30684, -26253, 2011, 2014, 1985, 2002, 1992, 1986, 1989, 2011, 1988, 3071, 3066, 3045, 3062, 3052, 3046, 3041, 3071, 3040, 906, 911, 912, 899, 953, 915, 916, 906, 953, 906, 911, 917, 914, 1716, 1697, 1718, 1710, 1700, 1699, 1725, 1698, 2428, 2409, 2430, 2406, 2412, 2411, 2421, 2410, 734, 731, 708, 727, 749, 727, 706, 725, 749, 734, 731, 705, 710, 1121, 1132, 1128, 1133, 1132, 1147, 1146, 1142, 1148, 1147, 1125, 1146, 2616, 2613, 2609, 2612, 2613, 2594, 2595, 2607, 2597, 2594, 2620, 2595, 2776, 2781, 2754, 2769, 2795, 2780, 2769, 2773, 2768, 2769, 2758, 2759, 2795, 2776, 2781, 2759, 2752, 2352, 2358, 2336, 2359, 2362, 2340, 2338, 2336, 2347, 2353, 2358, 3055, 3049, 3071, 3048, 3045, 3067, 3069, 3071, 3060, 3054, 3049, 936, 941, 946, 929, 923, 945, 933, 923, 936, 941, 951, 944, 1647, 1642, 1653, 1638, 1660, 1641, 1648, 1644, 1645, 1648, 558, 555, 564, 551, 573, 552, 561, 557, 556, 561, 2517, 2512, 2511, 2524, 2534, 2515, 2506, 2518, 2519, 2534, 2517, 2512, 2506, 2509, 602, 577, 582, 603, 605, 586, 604, 605, 602, 598, 580, 588, 583, 604, 598, 602, 588, 581, 588, 586, 605, 1322, 1329, 1334, 1323, 1325, 1338, 1324, 1325, 1322, 1318, 1332, 1340, 1335, 1324, 1318, 1322, 1340, 1333, 1340, 1338, 1325, 2723, 2741, 2748, 2741, 2739, 2724, 2741, 2740, 2703, 2707, 2744, 2737, 2750, 2750, 2741, 2748, 2718, 2725, 2749, 2738, 2741, 2722, 2703, 2707, 2751, 2748, 2751, 2722, 668, 650, 643, 650, 652, 667, 650, 651, 688, 684, 647, 654, 641, 641, 650, 643, 673, 666, 642, 653, 650, 669, 688, 684, 640, 643, 640, 669, 2179, 2208, 2229, 2229, 2228, 2191, 2214, 2225, 2236, 2213, 2229, 3087, 3116, 3129, 3129, 3128, 3075, 3114, 3133, 3120, 3113, 3129, 1499, 1220, 1245, 1217, 1216, -27165, 31680, 21844, -28233};

    /* JADX INFO: renamed from: O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO, reason: collision with root package name */
    public int f1441O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;

    /* JADX INFO: renamed from: O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO, reason: collision with root package name */
    public int f1442O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO;

    /* JADX INFO: renamed from: O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o, reason: collision with root package name */
    public int f1443O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o;

    /* JADX INFO: renamed from: O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo, reason: collision with root package name */
    public int f1444O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;

    /* JADX INFO: renamed from: O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0, reason: collision with root package name */
    public int f1445O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0;

    /* JADX INFO: renamed from: O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO, reason: collision with root package name */
    public int f1446O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO;

    /* JADX INFO: renamed from: O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000, reason: collision with root package name */
    public int f1447O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;

    /* JADX INFO: renamed from: O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo, reason: collision with root package name */
    public int f1448O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;

    /* JADX INFO: renamed from: O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0, reason: collision with root package name */
    public int f1449O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;

    /* JADX INFO: renamed from: O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO, reason: collision with root package name */
    public int f1450O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;

    /* JADX INFO: renamed from: O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O, reason: collision with root package name */
    public boolean f1451O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;

    /* JADX INFO: renamed from: O000000oooOoo00ooo0O0000000o00O0Oooo0OOO, reason: collision with root package name */
    public boolean f1452O000000oooOoo00ooo0O0000000o00O0Oooo0OOO;

    /* JADX INFO: renamed from: O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo, reason: collision with root package name */
    public int f1453O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;

    /* JADX INFO: renamed from: O00000O00oOOo000000OOOo00OOOo0OooOO00OO0, reason: collision with root package name */
    public int f1454O00000O00oOOo000000OOOo00OOOo0OooOO00OO0;

    /* JADX INFO: renamed from: O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00, reason: collision with root package name */
    public int f1455O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;

    /* JADX INFO: renamed from: O00000OOoOOO00O00o0ooooooooO000ooooO0000, reason: collision with root package name */
    public boolean f1456O00000OOoOOO00O00o0ooooooooO000ooooO0000;

    /* JADX INFO: renamed from: O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO, reason: collision with root package name */
    public int f1457O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;

    /* JADX INFO: renamed from: O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o, reason: collision with root package name */
    public int f1458O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o;

    /* JADX INFO: renamed from: O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o, reason: collision with root package name */
    public int f1459O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;

    /* JADX INFO: renamed from: O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0, reason: collision with root package name */
    public int f1460O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0;

    /* JADX INFO: renamed from: O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0, reason: collision with root package name */
    public int f1461O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0;

    /* JADX INFO: renamed from: O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O, reason: collision with root package name */
    public int f1462O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O;

    /* JADX INFO: renamed from: O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000, reason: collision with root package name */
    public int f1463O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000;

    /* JADX INFO: renamed from: O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo, reason: collision with root package name */
    public boolean f1464O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo;
    public boolean O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O;

    /* JADX INFO: renamed from: O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O, reason: collision with root package name */
    public boolean f1465O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;

    /* JADX INFO: renamed from: O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0, reason: collision with root package name */
    public boolean f1466O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0;
    public boolean O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO;

    /* JADX INFO: renamed from: O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o, reason: collision with root package name */
    public boolean f1467O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o;

    /* JADX INFO: renamed from: O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0, reason: collision with root package name */
    public boolean f1468O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0;

    /* JADX INFO: renamed from: O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000, reason: collision with root package name */
    public boolean f1469O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000;

    /* JADX INFO: renamed from: O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00, reason: collision with root package name */
    public boolean f1470O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00;

    /* JADX INFO: renamed from: O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o, reason: collision with root package name */
    public boolean f1471O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;

    /* JADX INFO: renamed from: O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000, reason: collision with root package name */
    public boolean f1472O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000;

    /* JADX INFO: renamed from: O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o, reason: collision with root package name */
    public boolean f1473O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o;

    /* JADX INFO: renamed from: O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0, reason: collision with root package name */
    public boolean f1474O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0;

    /* JADX INFO: renamed from: O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o, reason: collision with root package name */
    public boolean f1475O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o;

    /* JADX INFO: renamed from: O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo, reason: collision with root package name */
    public boolean f1476O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;

    /* JADX INFO: renamed from: O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o, reason: collision with root package name */
    public boolean f1477O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o;

    /* JADX INFO: renamed from: O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0, reason: collision with root package name */
    public boolean f1478O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0;

    /* JADX INFO: renamed from: O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0, reason: collision with root package name */
    public boolean f1479O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0;

    /* JADX INFO: renamed from: O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO, reason: collision with root package name */
    public boolean f1480O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO;

    /* JADX INFO: renamed from: O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo, reason: collision with root package name */
    public boolean f1481O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo;

    /* JADX INFO: renamed from: O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00, reason: collision with root package name */
    public boolean f1482O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00;

    /* JADX INFO: renamed from: O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo, reason: collision with root package name */
    public boolean f1483O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo;

    /* JADX INFO: renamed from: O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00, reason: collision with root package name */
    public int f1484O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00;

    /* JADX INFO: renamed from: O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000, reason: collision with root package name */
    public boolean f1485O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000;

    /* JADX INFO: renamed from: O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0, reason: collision with root package name */
    public boolean f1486O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0;

    /* JADX INFO: renamed from: O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00, reason: collision with root package name */
    public boolean f1487O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00;

    /* JADX INFO: renamed from: O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO, reason: collision with root package name */
    public boolean f1488O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO;

    /* JADX INFO: renamed from: O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo, reason: collision with root package name */
    public boolean f1489O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo;

    /* JADX INFO: renamed from: O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo, reason: collision with root package name */
    public boolean f1490O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo;

    /* JADX INFO: renamed from: O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo, reason: collision with root package name */
    public boolean f1491O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo;

    /* JADX INFO: renamed from: O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00, reason: collision with root package name */
    public boolean f1492O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00;

    /* JADX INFO: renamed from: O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00, reason: collision with root package name */
    public boolean f1493O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00;

    /* JADX INFO: renamed from: O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo, reason: collision with root package name */
    public String f1494O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo;

    /* JADX INFO: renamed from: O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo, reason: collision with root package name */
    public long f1495O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo;

    /* JADX INFO: renamed from: O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000, reason: collision with root package name */
    public long f1496O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000;

    /* JADX INFO: renamed from: O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0, reason: collision with root package name */
    public int f1497O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0;

    /* JADX INFO: renamed from: O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0, reason: collision with root package name */
    public long f1498O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0;

    /* JADX INFO: renamed from: O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo, reason: collision with root package name */
    public String f1499O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo;

    /* JADX INFO: renamed from: O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo, reason: collision with root package name */
    public String f1500O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo;

    /* JADX INFO: renamed from: O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO, reason: collision with root package name */
    public boolean f1501O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO;
    public String O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo;

    /* JADX INFO: renamed from: O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO, reason: collision with root package name */
    public String f1502O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO;

    /* JADX INFO: renamed from: O0000OoOo00O0OO0o00OO0ooOOo0ooo0O0ooooOo, reason: collision with root package name */
    public long f1503O0000OoOo00O0OO0o00OO0ooOOo0ooo0O0ooooOo;

    /* JADX INFO: renamed from: O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o, reason: collision with root package name */
    public String f1504O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o;

    /* JADX INFO: renamed from: O0000Ooo0Oo0ooOOOO0OoooOO000OoOOO0oOO0oO, reason: collision with root package name */
    public int f1505O0000Ooo0Oo0ooOOOO0OoooOO000OoOOO0oOO0oO;

    /* JADX INFO: renamed from: O0000Ooo0o00000O000OOoO00Oo0o0o0OooO0oOO, reason: collision with root package name */
    public String f1506O0000Ooo0o00000O000OOoO00Oo0o0o0OooO0oOO;

    /* JADX INFO: renamed from: O0000OooO000O0OO0OO0O0oO00OoOOo0Oo0O000O, reason: collision with root package name */
    public String f1507O0000OooO000O0OO0OO0O0oO00OoOOo0Oo0O000O;

    /* JADX INFO: renamed from: O0000OooO00Ooo00ooOoOO0O000o0oOo0o0o0OoO, reason: collision with root package name */
    public String f1508O0000OooO00Ooo00ooOoOO0O000o0oOo0o0o0OoO;

    /* JADX INFO: renamed from: O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO, reason: collision with root package name */
    public String f1509O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO;

    /* JADX INFO: renamed from: O0000o000O000oo00Oo0O0OOooOoOOo0OoOoooOo, reason: collision with root package name */
    public float f1510O0000o000O000oo00Oo0O0OOooOoOOo0OoOoooOo;

    /* JADX INFO: renamed from: O0000o000OO0OoOo0o00oO0OOo0O00o000000OOo, reason: collision with root package name */
    public float f1511O0000o000OO0OoOo0o00oO0OOo0O00o000000OOo;

    /* JADX INFO: renamed from: O0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO, reason: collision with root package name */
    public float f1512O0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO;

    /* JADX INFO: renamed from: O0000o00O0oO0OooOo0ooo00o0O00o0oo0oOoOOO, reason: collision with root package name */
    public float f1513O0000o00O0oO0OooOo0ooo00o0O00o0oo0oOoOOO;

    /* JADX INFO: renamed from: O0000o00o000O0ooo0oOooO00o0ooO000Oo0ooOo, reason: collision with root package name */
    public float f1514O0000o00o000O0ooo0oOooO00o0ooO000Oo0ooOo;

    /* JADX INFO: renamed from: O0000o00oO0oOo0OoOo0O0OO00Ooo00Oo0O0oO0O, reason: collision with root package name */
    public float f1515O0000o00oO0oOo0OoOo0O0OO00Ooo00Oo0O0oO0O;

    /* JADX INFO: renamed from: O0000o0O0OOoooOOOo0oOoOOO0oOO0O0oO0o000o, reason: collision with root package name */
    public String f1516O0000o0O0OOoooOOOo0oOoOOO0oOO0O0oO0o000o;

    public static boolean O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(String str) {
        return !Hawk.contains(str);
    }

    public static AddressItem O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO() {
        return (AddressItem) Hawk.get(C0013.m171(f0short, 0, 9, 2411), new AddressItem());
    }

    /* JADX WARN: Code duplicated, block: B:136:0x0088 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:137:0x007c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0010. Please report as an issue. */
    public static O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo() {
        App app;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        App app2 = null;
        O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = null;
        int iM221 = C0014.m221("ۣۤ۟");
        while (true) {
            switch (iM221) {
                case 56388:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1492O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00 = false;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1493O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00 = false;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1494O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = C0017.m697(f0short, 9, 8, 1932);
                    if (C0014.f3 <= 0) {
                        C0016.f9 = 40;
                    }
                    str = "۟۟ۡ";
                    iM221 = C0014.m221(str);
                    break;
                case 1746689:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1495O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = SilenceSkippingAudioProcessor.DEFAULT_MAX_SILENCE_TO_KEEP_DURATION_US;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1496O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = 4096000L;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1497O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0 = 2500;
                    if (C0015.m553() >= 0) {
                        C0013.f2 = 12;
                        iM221 = C0016.m643("ۦۧۥ");
                    } else {
                        str = "ۡۢۦ";
                        iM221 = C0014.m221(str);
                    }
                    break;
                case 1746750:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1459O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = 0;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1460O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = 0;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1461O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0 = 0;
                    iM221 = C0014.f3 <= 0 ? C0013.m152("ۨۢۢ") : C0017.f10 + C0014.f3 + 1753278;
                    break;
                case 1746789:
                    break;
                case 1746816:
                    iM221 = (C0013.f2 / C0015.f6) ^ 1750686;
                    break;
                case 1746971:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1477O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o = true;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1478O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 = true;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1479O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0 = false;
                    if ((C0016.f9 ^ (C0013.f2 | 6409)) >= 0) {
                        C0016.m649();
                    }
                    iM221 = C0015.m552("ۣۧۢ");
                    break;
                case 1747655:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1447O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = 0;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1448O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = 0;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1449O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = 0;
                    if (C0014.f3 <= 0) {
                        str2 = "ۣۣۦ";
                        iM221 = C0016.m643(str2);
                    } else {
                        iM221 = (C0014.f3 ^ C0014.f3) ^ 1747718;
                    }
                    break;
                case 1747682:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1506O0000Ooo0o00000O000OOoO00Oo0o0o0OooO0oOO = "";
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1507O0000OooO000O0OO0OO0O0oO00OoOOo0Oo0O000O = "";
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1508O0000OooO00Ooo00ooOoOO0O000o0oOo0o0o0OoO = "";
                    str3 = "ۣۣۦ";
                    iM221 = C0015.m552(str3);
                    break;
                case 1747718:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1450O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = 4;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1451O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = false;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1452O000000oooOoo00ooo0O0000000o00O0Oooo0OOO = false;
                    if (C0015.f6 >= 0) {
                        C0017.f10 = 64;
                        str4 = "۠ۤۧ";
                    } else {
                        str4 = "ۢۨۡ";
                    }
                    iM221 = C0016.m643(str4);
                    break;
                case 1747775:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1444O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = 1;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1445O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = 2;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1446O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = 6;
                    if (C0016.f9 <= 0) {
                        C0016.f9 = 85;
                        iM221 = C0014.m221("ۣۤ۟");
                    } else {
                        iM221 = C0014.m221("۠۟ۦ");
                    }
                    break;
                case 1747811:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1501O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO = false;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo = "";
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1502O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO = "";
                    if (C0016.m649() >= 0) {
                    }
                    iM221 = C0016.m643("ۥ۠۠");
                    break;
                case 1748709:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1498O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0 = 0L;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1499O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo = "";
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1500O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo = "";
                    if (C0015.f6 - (C0014.f3 | (-5297)) > 0) {
                        str5 = "۠ۤۧ";
                        iM221 = C0014.m221(str5);
                    } else {
                        app = app2;
                        iM221 = C0013.m152("ۥ۟ۥ");
                        app2 = app;
                    }
                    break;
                case 1749851:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1453O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = 0;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1454O00000O00oOOo000000OOOo00OOOo0OooOO00OO0 = 0;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1455O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = 0;
                    if (C0017.m696() > 0) {
                        iM221 = C0015.m552("ۥ۟۠");
                    } else {
                        C0015.m553();
                        iM221 = C0015.m552("۟ۢۨ");
                    }
                    break;
                case 1750662:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1509O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO = "";
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1510O0000o000O000oo00Oo0O0OOooOoOOo0OoOoooOo = 0.5f;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1511O0000o000OO0OoOo0o00oO0OOo0O00o000000OOo = 3.0f;
                    if (C0014.m223() > 0) {
                        iM221 = C0013.m152("ۣۣۨ");
                    } else {
                        C0013.m114();
                        str3 = "ۣ۠ۢ";
                        iM221 = C0015.m552(str3);
                    }
                    break;
                case 1750664:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1512O0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO = 0.25f;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1513O0000o00O0oO0OooOo0ooo00o0O00o0oo0oOoOOO = 0.5f;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1514O0000o00o000O0ooo0oOooO00o0ooO000Oo0ooOo = 1.0f;
                    iM221 = (C0017.f10 % C0013.f2) + 1751558;
                    break;
                case 1750686:
                    if (f1440O0000o0oO000o0OO00oOoOOO0OOOO0ooOO000oOO == null) {
                        app = App.f2953O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO;
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = new O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o();
                        if ((C0017.f10 | (C0013.f2 % 5778)) >= 0) {
                            C0017.f10 = 33;
                            iM221 = C0017.m657("۟ۡ۠");
                            app2 = app;
                        } else {
                            iM221 = C0013.m152("ۥ۟ۥ");
                            app2 = app;
                        }
                    } else if (C0014.f3 + (C0017.f10 % 1135) <= 0) {
                        C0013.f2 = 88;
                        iM221 = C0014.m221("ۨۡۢ");
                    } else {
                        iM221 = (C0017.f10 - C0013.f2) + 1745574;
                    }
                    break;
                case 1751591:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1515O0000o00oO0oOo0OoOo0O0OO00Ooo00Oo0O0oO0O = 2.0f;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1516O0000o0O0OOoooOOOo0oOoOOO0oOO0O0oO0o000o = C0013.m171(f0short, 17, 9, 1887);
                    Hawk.init(app2).build();
                    if (C0013.f2 / (C0015.f6 | (-9114)) != 0) {
                        C0017.m696();
                        iM221 = C0013.m152("ۨۨ۠");
                    } else {
                        iM221 = (C0015.f6 ^ C0013.f2) + 1750996;
                    }
                    break;
                case 1751651:
                    f1440O0000o0oO000o0OO00oOoOOO0OOOO0ooOO000oOO = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
                    if (C0015.f6 >= 0) {
                        C0015.f6 = 61;
                        iM221 = C0015.m552("۟ۨۤ");
                    } else {
                        iM221 = C0015.m552("۟ۢۨ");
                    }
                    break;
                case 1752454:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1456O00000OOoOOO00O00o0ooooooooO000ooooO0000 = true;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1457O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = 3;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1458O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o = 0;
                    if (C0013.f2 / (C0017.f10 | 8190) != 0) {
                        C0016.m649();
                        iM221 = C0013.m152("ۢۦ");
                    } else {
                        iM221 = C0016.f9 + C0016.f9 + 1745866;
                    }
                    break;
                case 1752459:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1441O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = 3;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1442O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = 1;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1443O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = 1;
                    if (C0015.m553() < 0) {
                        str2 = "ۣ۠ۢ";
                        iM221 = C0016.m643(str2);
                    } else {
                        iM221 = C0015.m552("ۥ۟۠");
                    }
                    break;
                case 1752485:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1503O0000OoOo00O0OO0o00OO0ooOOo0ooo0O0ooooOo = 200L;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1504O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o = "";
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1505O0000Ooo0Oo0ooOOOO0OoooOO000OoOOO0oOO0oO = 10;
                    if ((C0017.f10 | (C0017.f10 + 7614)) <= 0) {
                        C0017.m696();
                        iM221 = C0014.m221("۠۟ۦ");
                    } else {
                        iM221 = C0015.m552("۠۠ۢ");
                    }
                    break;
                case 1753571:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1489O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = true;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1490O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo = true;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1491O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo = false;
                    if (C0014.f3 / (C0015.f6 + 736) >= 0) {
                        C0016.m649();
                        iM221 = C0016.m643("ۢۨۡ");
                    } else {
                        iM221 = C0013.m152("ۢۦ");
                    }
                    break;
                case 1753668:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1483O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo = false;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1484O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 = 0;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1485O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000 = false;
                    if ((C0014.f3 ^ (C0014.f3 * 7948)) <= 0) {
                        C0013.f2 = 80;
                        iM221 = C0017.m657("۠۠ۢ");
                    } else {
                        iM221 = C0013.m152("ۨۨ۠");
                    }
                    break;
                case 1754472:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1480O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO = true;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1481O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo = true;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1482O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00 = true;
                    if (C0015.m553() >= 0) {
                        str5 = "۠ۡۧ";
                        iM221 = C0014.m221(str5);
                    } else {
                        iM221 = (C0015.f6 | C0014.f3) ^ (-1753921);
                    }
                    break;
                case 1754662:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1462O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O = 0;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1463O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = 0;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1476O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo = true;
                    str = "۟ۨۤ";
                    iM221 = C0014.m221(str);
                    break;
                case 1755432:
                    if (C0014.f3 + (C0017.f10 % 1135) <= 0) {
                        C0013.f2 = 88;
                        iM221 = C0014.m221("ۨۡۢ");
                    } else {
                        iM221 = (C0017.f10 - C0013.f2) + 1745574;
                    }
                    break;
                case 1755616:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1486O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = false;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1487O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00 = false;
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.f1488O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO = false;
                    if (C0017.f10 <= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("ۣۣۨ");
                    } else {
                        iM221 = (C0014.f3 | C0017.f10) ^ 1753812;
                    }
                    break;
                default:
                    break;
            }
            return f1440O0000o0oO000o0OO00oOoOOO0OOOO0ooOO000oOO;
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x00fd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:144:0x021a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:147:0x0215 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:155:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:158:0x010b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:89:0x0256  */
    /* JADX WARN: Code duplicated, block: B:90:0x0260  */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0015. Please report as an issue. */
    public static void O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000(String str) {
        String str2;
        HashSet hashSet;
        String strTrim;
        String str3;
        O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
        ArrayList arrayList;
        String strM627;
        int i;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10 = null;
        O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = null;
        ArrayList arrayList2 = null;
        ArrayList arrayList3 = null;
        int i2 = 0;
        String str11 = null;
        HashSet hashSet2 = null;
        String str12 = null;
        int i3 = 0;
        int iM657 = C0017.m657("۟ۤۥ");
        String[] strArr = null;
        boolean z = false;
        int i4 = 0;
        while (true) {
            switch (iM657) {
                case 56390:
                    strM627 = C0016.m627(f0short, 30, 18, 2981);
                    if (Hawk.contains(strM627)) {
                        if (C0015.f6 - (C0013.f2 + 4362) >= 0) {
                            C0015.m553();
                            str8 = "ۣۧۢ";
                            str10 = strM627;
                            str9 = str12;
                            str12 = str9;
                            iM657 = C0015.m552(str8);
                        } else {
                            str10 = strM627;
                            iM657 = (-1748057) ^ (C0015.f6 % C0017.f10);
                        }
                    } else if (C0016.f9 > 0) {
                        str7 = "ۦ۠ۥ";
                        str10 = strM627;
                        iM657 = C0015.m552(str7);
                    } else {
                        str4 = "ۣۧۢ";
                        i = i3;
                        str10 = strM627;
                        iM657 = C0016.m643(str4);
                        i3 = i;
                    }
                    break;
                case 1746788:
                    if (C0014.f3 <= 0) {
                        str7 = "۠ۧ۠";
                        iM657 = C0015.m552(str7);
                    } else {
                        C0015.f6 = 69;
                        str2 = "۠ۥۤ";
                        iM657 = C0013.m152(str2);
                    }
                    break;
                case 1746813:
                    if (C0015.m553() >= 0) {
                        C0015.m553();
                        iM657 = C0013.m152("ۨۧۤ");
                    } else {
                        iM657 = (C0013.f2 * C0013.f2) ^ 1611438;
                    }
                    break;
                case 1746819:
                    if (!ShortcutsMenuItem.mapItems.containsKey(str12) || hashSet2.contains(str12)) {
                        if (C0015.m553() >= 0) {
                            C0015.m553();
                            iM657 = C0013.m152("ۨۧۤ");
                        } else {
                            iM657 = (C0013.f2 * C0013.f2) ^ 1611438;
                        }
                    } else if (C0013.f2 >= 0) {
                        C0016.m649();
                        iM657 = C0013.m152("۟ۤۥ");
                    } else {
                        iM657 = (C0017.f10 | C0016.f9) + 1746786;
                    }
                    break;
                case 1746848:
                    iM657 = (str == null || str.isEmpty()) ? (C0013.f2 * C0016.f9) + 1924964 : (C0017.f10 * C0013.f2) ^ (-1982840);
                    break;
                case 1746975:
                    strM627 = str10;
                    if (C0016.f9 > 0) {
                        str4 = "ۣۧۢ";
                        i = i3;
                        str10 = strM627;
                        iM657 = C0016.m643(str4);
                        i3 = i;
                    } else {
                        str7 = "ۦ۠ۥ";
                        str10 = strM627;
                        iM657 = C0015.m552(str7);
                    }
                    break;
                case 1747745:
                    arrayList3.add(str12);
                    if (C0017.f10 <= 0) {
                        str5 = "ۧۡۦ";
                        iM657 = C0014.m221(str5);
                    } else {
                        iM657 = (C0013.f2 - C0016.f9) ^ (-1752705);
                    }
                    break;
                case 1747897:
                    O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    if (C0015.f6 < 0) {
                        str2 = "ۥۤۨ";
                        iM657 = C0013.m152(str2);
                    } else {
                        C0017.m696();
                        hashSet = hashSet2;
                        strTrim = str11;
                        hashSet2 = hashSet;
                        str11 = strTrim;
                        iM657 = C0017.m657("ۣۢۥ");
                    }
                    break;
                case 1748609:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o.getClass();
                    arrayList3 = (ArrayList) Hawk.get(str10, arrayList2);
                    str2 = "ۥۤ۠";
                    iM657 = C0013.m152(str2);
                    break;
                case 1748710:
                    if (!C0017.m697(f0short, 26, 4, 1970).equals(str)) {
                        iM657 = (C0015.f6 * C0017.f10) + 692665;
                    } else {
                        str3 = "ۦۨۧ";
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
                        arrayList = arrayList2;
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                        arrayList2 = arrayList;
                        iM657 = C0015.m552(str3);
                    }
                    break;
                case 1748830:
                case 1750816:
                    break;
                case 1749700:
                    String[] strArrSplit = str11.split(C0017.m697(f0short, 48, 1, 1921));
                    int length = strArrSplit.length;
                    if (C0013.f2 / (C0017.f10 - 6602) != 0) {
                        C0014.f3 = 75;
                        strArr = strArrSplit;
                        i4 = length;
                        iM657 = C0015.m552("ۣ۟ۡ");
                    } else {
                        strArr = strArrSplit;
                        i4 = length;
                        iM657 = (C0013.f2 | C0015.f6) ^ (-1754189);
                    }
                    break;
                case 1749702:
                    if (i3 < i4) {
                        str8 = "ۣ۟ۧ";
                        str9 = strArr[i3];
                        str12 = str9;
                        iM657 = C0015.m552(str8);
                    } else if (C0014.f3 <= 0) {
                        str7 = "۠ۧ۠";
                        iM657 = C0015.m552(str7);
                    } else {
                        C0015.f6 = 69;
                        str2 = "۠ۥۤ";
                        iM657 = C0013.m152(str2);
                    }
                    break;
                case 1749791:
                    if ((C0013.f2 ^ (C0016.f9 + 3982)) >= 0) {
                        C0017.f10 = 88;
                        str3 = "ۡۥۣ";
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
                        arrayList = arrayList2;
                    } else {
                        str3 = "ۦۣۧ";
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
                        arrayList = arrayList2;
                    }
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                    arrayList2 = arrayList;
                    iM657 = C0015.m552(str3);
                    break;
                case 1751526:
                case 1754627:
                    str6 = C0017.f10 % (C0017.f10 + (-4293)) <= 0 ? "ۢ۟۠" : "ۣۢۧ";
                    iM657 = C0014.m221(str6);
                    break;
                case 1751741:
                    iM657 = C0015.f6 >= 0 ? C0016.m643("ۦۦۡ") : (C0013.f2 / C0016.f9) ^ 1751526;
                    break;
                case 1751745:
                    if (C0016.m649() >= 0) {
                        C0015.f6 = 14;
                        str4 = "ۦۦۢ";
                        strM627 = str10;
                        i = i3;
                    } else {
                        str4 = "۟ۤۥ";
                        strM627 = str10;
                        i = i3;
                    }
                    str10 = strM627;
                    iM657 = C0016.m643(str4);
                    i3 = i;
                    break;
                case 1751746:
                    if (z) {
                        if (C0017.m696() <= 0) {
                            C0013.m114();
                        }
                        iM657 = C0016.m643("ۥۥۦ");
                    } else {
                        if ((C0013.f2 ^ (C0016.f9 + 3982)) >= 0) {
                            C0017.f10 = 88;
                            str3 = "ۡۥۣ";
                            o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
                            arrayList = arrayList2;
                        } else {
                            str3 = "ۦۣۧ";
                            o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
                            arrayList = arrayList2;
                        }
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                        arrayList2 = arrayList;
                        iM657 = C0015.m552(str3);
                    }
                    break;
                case 1752515:
                    hashSet2.add(str12);
                    if ((C0015.f6 | C0017.f10 | 485) >= 0) {
                        iM657 = C0017.m657("ۢۨ");
                    } else {
                        str5 = "ۨ۟ۡ";
                        iM657 = C0014.m221(str5);
                    }
                    break;
                case 1752609:
                    boolean zIsEmpty = arrayList3.isEmpty();
                    i2 = 0;
                    if ((C0015.f6 ^ (C0014.f3 | 4501)) >= 0) {
                        z = zIsEmpty;
                        iM657 = C0016.m643("ۡۦۣ");
                    } else {
                        z = zIsEmpty;
                        iM657 = (C0015.f6 - C0014.f3) + 1753084;
                    }
                    break;
                case 1752617:
                    Hawk.put(str10, arrayList3);
                    iM657 = C0013.m152("ۣۨۥ");
                    break;
                case 1752646:
                    arrayList3.add(0, ShortcutsMenuItem.MENU);
                    iM657 = (C0014.f3 ^ C0013.f2) + 1754501;
                    break;
                case 1753514:
                    iM657 = (C0015.f6 * C0017.f10) + 692665;
                    break;
                case 1753546:
                    strTrim = str.trim();
                    hashSet = new HashSet();
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        hashSet2 = hashSet;
                        str11 = strTrim;
                        iM657 = C0016.m643("ۤۧۤ");
                    } else {
                        hashSet2 = hashSet;
                        str11 = strTrim;
                        iM657 = C0017.m657("ۣۢۥ");
                    }
                    break;
                case 1753633:
                case 1754406:
                    break;
                case 1753701:
                    iM657 = (C0013.f2 | C0017.f10) + 1754543;
                    break;
                case 1754444:
                    str6 = "ۣۢۧ";
                    i3 = i2;
                    iM657 = C0014.m221(str6);
                    break;
                case 1754502:
                    o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo();
                    arrayList = new ArrayList();
                    if (C0014.f3 / (C0017.f10 ^ 2555) != 0) {
                        C0015.f6 = 9;
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                        arrayList2 = arrayList;
                        iM657 = C0016.m643("ۦۢۦ");
                    } else {
                        str3 = "ۡ۟۟";
                        o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = o00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000oO00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                        arrayList2 = arrayList;
                        iM657 = C0015.m552(str3);
                    }
                    break;
                case 1755338:
                    i = i3 + 1;
                    if (C0014.f3 <= 0) {
                        C0013.m114();
                        iM657 = C0015.m552("۟ۨۨ");
                        i3 = i;
                    } else {
                        strM627 = str10;
                        str4 = "ۤۧ۠";
                        str10 = strM627;
                        iM657 = C0016.m643(str4);
                        i3 = i;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    /* JADX WARN: Code duplicated, block: B:307:0x034a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:310:0x0343 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:313:0x0671 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:0x03f9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:0x03ec A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:326:0x06cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:333:0x016b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:335:0x015d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:336:0x01a5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:338:0x0198 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x03bf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:343:0x03b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:346:0x067b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:365:0x06c3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:384:0x05c5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:385:0x05bb A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:393:0x0756 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:395:0x074c A[SYNTHETIC] */
    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0028. Please report as an issue. */
    public static void O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o(String str, String str2) {
        int i;
        String str3;
        AddressItem addressItem;
        String str4;
        String str5;
        int i2;
        String str6;
        String str7;
        String str8;
        String str9;
        int i3;
        Object obj;
        String str10;
        String strTrim;
        String str11;
        AddressItem addressItem2;
        String str12;
        String[] strArrSplit;
        String str13;
        String str14;
        String str15;
        String str16;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        String str17 = null;
        AddressItem addressItem3 = null;
        String[] strArr = null;
        String str18 = null;
        String str19 = null;
        String strTrim2 = null;
        String str20 = null;
        int i7 = 0;
        AddressItem addressItem4 = null;
        StringBuilder sb = null;
        int i8 = 0;
        Map map = null;
        Map map2 = null;
        int iM552 = C0015.m552("ۣۣۢ");
        String[] strArr2 = null;
        ArrayList arrayList = null;
        String str21 = null;
        HashMap map3 = null;
        while (true) {
            switch (iM552) {
                case 56297:
                    addressItem4.setSelected(true);
                    iM552 = C0015.f6 - (C0014.f3 + (-6388)) <= 0 ? C0015.m552("ۦ۟ۧ") : (C0016.f9 % C0017.f10) + 1753004;
                    break;
                case 56357:
                case 1751523:
                case 1754469:
                case 1754595:
                    str3 = "ۣۧۧ";
                    addressItem = addressItem4;
                    addressItem4 = addressItem;
                    iM552 = C0014.m221(str3);
                    break;
                case 56358:
                    if (C0013.m114() <= 0) {
                        C0017.m696();
                        str14 = "ۣ۠۟";
                        iM552 = C0017.m657(str14);
                    } else {
                        iM552 = (C0016.f9 * C0014.f3) + 1504693;
                    }
                    break;
                case 56421:
                    if (C0014.m223() <= 0) {
                        str5 = "۠ۡۨ";
                        iM552 = C0017.m657(str5);
                    } else {
                        iM552 = (C0017.f10 / C0016.f9) + 1749697;
                    }
                    break;
                case 56448:
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 26;
                        iM552 = C0014.m221("ۥۣ");
                    } else {
                        iM552 = C0015.m552("ۢۡ۠");
                    }
                    break;
                case 56478:
                    sb.append(C0016.m627(f0short, 72, 1, 1720));
                    sb.append(addressItem4.getLiveUrl());
                    addressItem4.setItemId(O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo(sb.toString(), C0014.m239(f0short, 73, 3, 1108)));
                    if (i8 != 0) {
                        iM552 = C0017.m696() <= 0 ? C0016.m643("ۣۨ۟") : C0017.m657("ۦ۠۠");
                    } else if (C0017.m696() <= 0) {
                        C0017.f10 = 58;
                        iM552 = C0016.m643("ۣ۟۟");
                    } else {
                        iM552 = (C0013.f2 | C0017.f10) + 56434;
                    }
                    break;
                case 56572:
                    if (i7 < i4) {
                        str12 = strArr2[i7];
                        addressItem2 = new AddressItem();
                        strArrSplit = str12.split(C0013.m171(f0short, 57, 2, 1142));
                        if (C0016.f9 <= 0) {
                            addressItem3 = addressItem2;
                            str17 = str12;
                            strArr = strArrSplit;
                            iM552 = C0014.m221("ۣۢۤ");
                        } else {
                            str11 = "ۥۥ۟";
                            addressItem3 = addressItem2;
                            str17 = str12;
                            strArr = strArrSplit;
                            iM552 = C0017.m657(str11);
                        }
                    } else {
                        iM552 = (C0017.f10 - C0017.f10) + 1754658;
                    }
                    break;
                case 1746690:
                    if (C0017.f10 * (C0017.f10 % (-8914)) <= 0) {
                        C0016.f9 = 57;
                        iM552 = C0017.m657("ۤ۠ۤ");
                    } else {
                        str15 = "ۧۦۢ";
                        str16 = str19;
                        str19 = str16;
                        iM552 = C0015.m552(str15);
                    }
                    break;
                case 1746693:
                    if (C0017.m696() <= 0) {
                    }
                    break;
                case 1746696:
                    i2 = i7 + 1;
                    if (C0015.f6 >= 0) {
                        C0015.m553();
                        iM552 = C0017.m657("ۣۢۤ");
                        i7 = i2;
                    } else {
                        str6 = "ۡ۠ۡ";
                        str7 = str20;
                        i7 = i2;
                        str20 = str7;
                        iM552 = C0013.m152(str6);
                    }
                    break;
                case 1746751:
                    map2.put(C0016.m627(f0short, 146, 10, 2127), ((AddressItem) arrayList.get(0)).getLiveUrl());
                    O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(str21, map2);
                    if (C0014.f3 <= 0) {
                        C0015.m553();
                        iM552 = C0015.m552("ۤ۟ۥ");
                    } else {
                        iM552 = (C0013.f2 ^ C0015.f6) + 1753844;
                    }
                    break;
                case 1746752:
                case 1755375:
                    if ((C0013.f2 ^ (C0013.f2 / 2145)) >= 0) {
                        str3 = "ۣۤۨ";
                        addressItem = addressItem4;
                        addressItem4 = addressItem;
                        iM552 = C0014.m221(str3);
                    } else {
                        iM552 = (C0016.f9 - C0015.f6) ^ 1753582;
                    }
                    break;
                case 1746788:
                    iM552 = (C0017.f10 - C0017.f10) + 1754658;
                    break;
                case 1746847:
                    if (map == null) {
                        HashMap map4 = new HashMap();
                        if (C0013.f2 >= 0) {
                            C0015.f6 = 42;
                            str8 = "ۢۢۡ";
                        } else {
                            str8 = "ۧۡ۟";
                        }
                        map3 = map4;
                        iM552 = C0017.m657(str8);
                    } else if (C0014.m223() <= 0) {
                        C0017.f10 = 79;
                        iM552 = C0014.m221("ۨ۠ۤ");
                    } else {
                        iM552 = (C0014.f3 ^ C0014.f3) + 1746751;
                    }
                    break;
                case 1746882:
                    if (C0014.m223() <= 0) {
                        C0017.f10 = 79;
                        iM552 = C0014.m221("ۨ۠ۤ");
                    } else {
                        iM552 = (C0014.f3 ^ C0014.f3) + 1746751;
                    }
                    break;
                case 1746970:
                    if (!str2.equals(C0014.m239(f0short, 59, 13, 1931))) {
                        iM552 = C0015.m552("ۧۦۥ");
                    } else if (C0015.f6 - (C0013.f2 - 4427) <= 0) {
                        C0017.f10 = 9;
                        iM552 = C0013.m152("۟ۥۨ");
                    } else {
                        str13 = "ۥۧۧ";
                        iM552 = C0017.m657(str13);
                    }
                    break;
                case 1746974:
                    iM552 = (C0013.f2 ^ C0014.f3) ^ (-1756024);
                    break;
                case 1747681:
                    strTrim = str17.trim();
                    if ((C0014.f3 ^ (C0017.f10 | (-6654))) >= 0) {
                        str18 = strTrim;
                        iM552 = C0013.m152("ۣ۟ۨ");
                    } else {
                        i3 = i5;
                        obj = "۠ۥۥ";
                        str10 = strTrim;
                        str18 = str10;
                        i5 = i3;
                        iM552 = C0015.m552(obj);
                    }
                    break;
                case 1747839:
                    str2.equals(C0014.m239(f0short, 166, 14, 2927));
                    if (C0017.m696() <= 0) {
                        iM552 = C0015.m552("۟ۡۢ");
                    } else {
                        i = i8;
                        str4 = "ۣۧۧ";
                        i8 = i;
                        iM552 = C0017.m657(str4);
                    }
                    break;
                case 1747840:
                    if (C0013.f2 >= 0) {
                        str19 = str18;
                        iM552 = C0015.m552("۟۟ۥ");
                    } else {
                        str19 = str18;
                    }
                    break;
                case 1747866:
                case 1752460:
                    if (C0017.f10 * C0015.f6 * (-7854) <= 0) {
                        str13 = "ۡۧۧ";
                        iM552 = C0017.m657(str13);
                    } else {
                        iM552 = C0013.f2 + C0014.f3 + 1753463;
                    }
                    break;
                case 1747931:
                    strTrim2 = str17.trim();
                    if (C0017.f10 <= 0) {
                        C0014.m223();
                        iM552 = C0017.m657("۟ۢۧ");
                    } else {
                        iM552 = C0013.m152("ۣۢۤ");
                    }
                    break;
                case 1748642:
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 74;
                        iM552 = C0013.m152("ۥۧۧ");
                    } else {
                        iM552 = (C0015.f6 / C0016.f9) + 1748834;
                    }
                    break;
                case 1748796:
                    iM552 = C0013.f2 + C0014.f3 + 1751354;
                    break;
                case 1748833:
                case 1752547:
                    if (C0016.f9 <= 0) {
                        C0015.f6 = 56;
                        iM552 = C0014.m221("۟ۨ۠");
                    } else {
                        iM552 = C0014.m221("ۨۤ");
                    }
                    break;
                case 1748861:
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 29;
                        i2 = i7;
                        str6 = "ۡ۠ۡ";
                        str7 = str20;
                        i7 = i2;
                        str20 = str7;
                        iM552 = C0013.m152(str6);
                    } else {
                        iM552 = (C0015.f6 * C0014.f3) ^ (-1840617);
                    }
                    break;
                case 1749633:
                case 1752546:
                    iM552 = C0017.f10 - (C0014.f3 * 7280) >= 0 ? C0013.m152("۠ۨۡ") : (C0014.f3 * C0014.f3) + 1438522;
                    break;
                case 1749665:
                    if (C0013.f2 + (C0017.f10 % (-764)) >= 0) {
                        C0016.m649();
                        iM552 = C0017.m657("ۡ۠ۦ");
                    } else {
                        iM552 = C0013.f2 + C0015.f6 + 1748139;
                    }
                    break;
                case 1749698:
                    if (str != null && !str.isEmpty()) {
                        iM552 = C0016.m627(f0short, 49, 4, 992).equals(str) ? C0017.m657("ۤۤ") : (C0014.f3 * C0014.f3) + 1436453;
                    } else if (C0017.f10 - (C0014.f3 * 7280) >= 0) {
                    }
                    break;
                case 1749699:
                case 1751710:
                    str5 = "ۦۢۥ";
                    iM552 = C0017.m657(str5);
                    break;
                case 1750531:
                    if (C0015.f6 * (C0016.f9 % (-7250)) >= 0) {
                        C0017.m696();
                        iM552 = C0013.m152("ۥۣۧ");
                    } else {
                        str5 = "۟۟ۨ";
                        iM552 = C0017.m657(str5);
                    }
                    break;
                case 1750598:
                    if ((C0014.f3 ^ (C0015.f6 / (-7676))) <= 0) {
                        C0017.m696();
                        iM552 = C0016.m643("ۢۥۡ");
                    } else {
                        iM552 = (C0014.f3 | C0015.f6) + 1747942;
                    }
                    break;
                case 1750625:
                    break;
                case 1750629:
                    if (C0013.f2 * (C0017.f10 - 1996) <= 0) {
                        C0015.m553();
                        str20 = strTrim2;
                        iM552 = C0015.m552("ۣۧۨ");
                    } else {
                        str6 = "ۦۦ۠";
                        str7 = strTrim2;
                        str20 = str7;
                        iM552 = C0013.m152(str6);
                    }
                    break;
                case 1750655:
                    if (C0013.m114() <= 0) {
                        C0016.f9 = 80;
                        iM552 = C0013.m152("ۣۨ");
                    } else {
                        obj = "ۣۢۤ";
                        str10 = str18;
                        i3 = i5;
                        str18 = str10;
                        i5 = i3;
                        iM552 = C0015.m552(obj);
                    }
                    break;
                case 1750721:
                    iM552 = C0015.m552("ۧۦۥ");
                    break;
                case 1750788:
                case 1755491:
                case 1755585:
                    break;
                case 1751498:
                    if (C0017.m696() <= 0) {
                        iM552 = C0014.m221("ۣۤۤ");
                    } else {
                        str13 = "۠ۥۤ";
                        iM552 = C0017.m657(str13);
                    }
                    break;
                case 1751500:
                    i3 = 0;
                    if (C0016.f9 * (C0017.f10 - 1932) < 0) {
                        str9 = "ۤۥۥ";
                        i6 = 0;
                        i5 = i3;
                        iM552 = C0017.m657(str9);
                    } else {
                        C0014.f3 = 70;
                        strTrim = str18;
                        i6 = 0;
                        obj = "۠ۥۥ";
                        str10 = strTrim;
                        str18 = str10;
                        i5 = i3;
                        iM552 = C0015.m552(obj);
                    }
                    break;
                case 1751528:
                    iM552 = (C0017.f10 | C0014.f3) + 1754517;
                    break;
                case 1751684:
                    iM552 = C0013.m152("ۨۤ");
                    i7 = i6;
                    break;
                case 1751741:
                    iM552 = (C0015.f6 ^ C0014.f3) + 56667;
                    break;
                case 1752518:
                    if (C0016.f9 * (C0015.f6 / 6966) != 0) {
                        C0015.f6 = 81;
                        str9 = "ۤۢ۟";
                        i3 = i5;
                        i5 = i3;
                        iM552 = C0017.m657(str9);
                    } else {
                        iM552 = (C0013.f2 / C0017.f10) ^ 1747931;
                    }
                    break;
                case 1752639:
                    if (strArr.length > 1) {
                        str16 = strArr[0];
                        if (C0013.f2 >= 0) {
                            C0017.f10 = 17;
                            str19 = str16;
                            iM552 = C0017.m657("ۣۣ۟");
                        } else {
                            str15 = "ۣۣ۟";
                            str19 = str16;
                            iM552 = C0015.m552(str15);
                        }
                    } else if ((C0014.f3 ^ (C0015.f6 / (-7676))) <= 0) {
                        C0017.m696();
                        iM552 = C0016.m643("ۢۥۡ");
                    } else {
                        iM552 = (C0014.f3 | C0015.f6) + 1747942;
                    }
                    break;
                case 1752709:
                    if (C0013.f2 % (C0013.f2 + 9366) >= 0) {
                        i = i5;
                        str4 = "ۣۧۧ";
                        i8 = i;
                        iM552 = C0017.m657(str4);
                    } else {
                        iM552 = (C0014.f3 + C0016.f9) ^ 1754818;
                        i8 = i5;
                    }
                    break;
                case 1753422:
                    if (!Hawk.contains(str2)) {
                        iM552 = (C0017.f10 | C0014.f3) + 1754517;
                    } else if (C0016.f9 <= 0) {
                        C0015.f6 = 22;
                        iM552 = C0016.m643("ۧۢ۠");
                    } else {
                        iM552 = (C0017.f10 - C0013.f2) ^ 1749947;
                    }
                    break;
                case 1753446:
                    i8++;
                    if (C0013.m114() <= 0) {
                        C0016.m649();
                        iM552 = C0016.m643("۠ۦ۠");
                    } else {
                        iM552 = C0017.m657("ۨۥۤ");
                    }
                    break;
                case 1753513:
                    O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo.O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000(addressItem3, str19);
                    if (strArr.length > 1) {
                        str7 = strArr[1];
                        str6 = "ۣۡۧ";
                        str20 = str7;
                        iM552 = C0013.m152(str6);
                    } else if (C0016.f9 * (C0015.f6 / 6966) != 0) {
                        C0015.f6 = 81;
                        str9 = "ۤۢ۟";
                        i3 = i5;
                        i5 = i3;
                        iM552 = C0017.m657(str9);
                    } else {
                        iM552 = (C0013.f2 / C0017.f10) ^ 1747931;
                    }
                    break;
                case 1753539:
                    if (str2.equals(C0016.m627(f0short, 89, 17, 2454))) {
                        Hawk.put(C0017.m697(f0short, 106, 9, 1228), (AddressItem) arrayList.get(0));
                        iM552 = C0015.m553() >= 0 ? C0013.m152("ۦۢۥ") : (C0016.f9 % C0017.f10) + 1748354;
                    } else {
                        iM552 = (C0013.f2 ^ C0014.f3) ^ (-1756024);
                    }
                    break;
                case 1753632:
                    addressItem3.setLiveUrlName(str20);
                    if (!arrayList.contains(addressItem3)) {
                        str14 = "ۨۦۥ";
                        iM552 = C0017.m657(str14);
                    } else if (C0015.f6 * (C0016.f9 % (-7250)) >= 0) {
                        C0017.m696();
                        iM552 = C0013.m152("ۥۣۧ");
                    } else {
                        str5 = "۟۟ۨ";
                        iM552 = C0017.m657(str5);
                    }
                    break;
                case 1754415:
                    if (i8 < arrayList.size()) {
                        addressItem = (AddressItem) arrayList.get(i8);
                        sb = new StringBuilder();
                        sb.append(addressItem.getLiveUrlName());
                        str3 = "ۥۣ";
                    } else {
                        str3 = "ۣۧۧ";
                        addressItem = addressItem4;
                    }
                    addressItem4 = addressItem;
                    iM552 = C0014.m221(str3);
                    break;
                case 1754437:
                    if (C0016.f9 / (C0013.f2 | 9862) >= 0) {
                        map2 = map3;
                        iM552 = C0017.m657("ۧ۠ۨ");
                    } else {
                        map2 = map3;
                        iM552 = C0015.f6 + C0013.f2 + 1747920;
                    }
                    break;
                case 1754499:
                    O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo().getClass();
                    Hawk.put(C0013.m171(f0short, 156, 10, TbsListener.ErrorCode.STATIC_TBS_INSTALL_ROM_NOT_ENOUGH), 0);
                    str4 = "۟۟ۢ";
                    iM552 = C0017.m657(str4);
                    break;
                case 1754598:
                    if (str2.equals(C0014.m239(f0short, 76, 13, 3137))) {
                        ((AddressItem) arrayList.get(0)).setSelected(true);
                        if (C0014.f3 - (C0017.f10 - 1118) <= 0) {
                            str15 = "ۣۣۢ";
                            str16 = str19;
                            str19 = str16;
                            iM552 = C0015.m552(str15);
                        } else {
                            iM552 = C0013.m152("ۤۧ۠");
                        }
                    } else if (C0013.m114() <= 0) {
                        C0017.m696();
                        str14 = "ۣ۠۟";
                        iM552 = C0017.m657(str14);
                    } else {
                        iM552 = (C0016.f9 * C0014.f3) + 1504693;
                    }
                    break;
                case 1754627:
                    Hawk.put(str2, arrayList);
                    if (C0017.m696() <= 0) {
                        C0017.f10 = 98;
                        iM552 = C0015.m552("ۨ۟ۤ");
                    } else {
                        iM552 = (C0017.f10 * C0017.f10) + 1081450;
                    }
                    break;
                case 1754658:
                    if (arrayList.isEmpty()) {
                        if ((C0013.f2 | (C0014.f3 + 3636)) >= 0) {
                            str11 = "ۣۡۤ";
                            addressItem2 = addressItem3;
                            str12 = str17;
                            strArrSplit = strArr;
                        } else {
                            str11 = "ۨۧ۠";
                            addressItem2 = addressItem3;
                            str12 = str17;
                            strArrSplit = strArr;
                        }
                        addressItem3 = addressItem2;
                        str17 = str12;
                        strArr = strArrSplit;
                        iM552 = C0017.m657(str11);
                    } else if (C0013.f2 + (C0017.f10 % (-764)) >= 0) {
                        C0016.m649();
                        iM552 = C0017.m657("ۡ۠ۦ");
                    } else {
                        iM552 = C0013.f2 + C0015.f6 + 1748139;
                    }
                    break;
                case 1755340:
                    String strTrim3 = str.trim();
                    ArrayList arrayList2 = new ArrayList();
                    String[] strArrSplit2 = strTrim3.split(C0016.m627(f0short, 53, 4, 509));
                    int length = strArrSplit2.length;
                    if (C0013.f2 % (C0017.f10 - 2335) >= 0) {
                        strArr2 = strArrSplit2;
                        arrayList = arrayList2;
                        i4 = length;
                        iM552 = C0014.m221("ۢۡ۠");
                    } else {
                        strArr2 = strArrSplit2;
                        arrayList = arrayList2;
                        i4 = length;
                        iM552 = C0014.m221("ۤ۟ۧ");
                    }
                    break;
                case 1755341:
                    if (str2.equals(C0013.m171(f0short, 115, 12, 784))) {
                        String strM239 = C0014.m239(f0short, 127, 19, 2798);
                        Map map5 = (Map) Hawk.get(strM239, null);
                        if (C0014.m223() <= 0) {
                            C0016.m649();
                            str21 = strM239;
                            map = map5;
                            map2 = map5;
                            iM552 = C0017.m657("۠ۥۤ");
                        } else {
                            str21 = strM239;
                            map = map5;
                            map2 = map5;
                            iM552 = (C0017.f10 % C0014.f3) + 1746589;
                        }
                    } else if (C0017.m696() <= 0) {
                        iM552 = C0014.m221("ۣۤۤ");
                    } else {
                        str13 = "۠ۥۤ";
                        iM552 = C0017.m657(str13);
                    }
                    break;
                case 1755527:
                    iM552 = (C0013.f2 - C0013.f2) + 1755375;
                    break;
                case 1755559:
                    arrayList.add(addressItem3);
                    if (C0015.f6 * (C0017.f10 / (-46)) <= 0) {
                        C0016.f9 = 28;
                        iM552 = C0015.m552("۟ۨۧ");
                    } else {
                        iM552 = (C0017.f10 - C0015.f6) + 1745100;
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    public static void O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o(int i) {
        String str;
        int iMax = 0;
        int iM643 = C0016.m643("۠ۥۢ");
        while (true) {
            switch (iM643) {
                case 1746812:
                    iMax = Math.max(-12, Math.min(i, 12));
                    str = "۠۠ۡ";
                    break;
                case 1747681:
                    Hawk.put(C0014.m239(f0short, 180, 7, 931), Integer.valueOf(iMax));
                    iM643 = C0013.f2 + C0013.f2 + 1749622;
                    continue;
                case 1747837:
                    int i2 = com.github.tvbox.osc.ui.dialog.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.f3134O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                    if (C0014.f3 > 0) {
                        str = "ۣ۟۠";
                    } else {
                        iM643 = C0015.m552("ۣ۟۠");
                    }
                    break;
                case 1748834:
                    return;
                case 1755498:
                    str = C0017.f10 + (C0014.f3 ^ (-8754)) < 0 ? "۠ۥۢ" : "ۦۡۦ";
                    break;
                default:
                    continue;
            }
            iM643 = C0015.m552(str);
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    public static void O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo(int i) {
        String str;
        int iMax = 0;
        int iM152 = C0013.m152("۠ۨۨ");
        while (true) {
            switch (iM152) {
                case 1747904:
                    iMax = Math.max(-12, Math.min(i, 12));
                    if (C0017.f10 - (C0016.f9 - 4016) <= 0) {
                        C0016.m649();
                    }
                    str = "ۣۢۤ";
                    iM152 = C0017.m657(str);
                    break;
                case 1747936:
                    int i2 = com.github.tvbox.osc.ui.dialog.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.f3134O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                    if (C0015.f6 < 0) {
                        str = "۠ۧۧ";
                        iM152 = C0017.m657(str);
                    } else {
                        C0014.m223();
                        iM152 = C0015.m552("ۦ۠۠");
                    }
                    break;
                case 1749699:
                    Hawk.put(C0013.m171(f0short, 187, 4, 2887), Integer.valueOf(iMax));
                    if (C0014.m223() <= 0) {
                        C0013.f2 = 79;
                        iM152 = C0016.m643("۠ۧۧ");
                    } else {
                        iM152 = C0015.m552("ۦ۠۠");
                    }
                    break;
                case 1751527:
                    iM152 = C0017.f10 + C0016.f9 + 1746673;
                    break;
                case 1753446:
                    break;
                default:
                    break;
            }
            return;
        }
    }

    public static void O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o(ArrayList arrayList) {
        int iM643 = C0016.m643("ۥۡۤ");
        while (true) {
            switch (iM643) {
                case 1746941:
                    return;
                case 1748767:
                    iM643 = C0017.m657(C0015.f6 >= 0 ? "ۤۥۢ" : "ۥۡۤ");
                    break;
                case 1752520:
                    Hawk.put(C0016.m627(f0short, 191, 13, 2214), arrayList);
                    iM643 = C0015.f6 / (C0014.f3 - 8587) == 0 ? (C0014.f3 % C0017.f10) + 1746378 : C0014.m221("ۥۡۤ");
                    break;
            }
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:3:0x0007. Please report as an issue. */
    public static void O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0(int i) {
        String str;
        int iMax = 0;
        int iM152 = C0013.m152("ۡۦۦ");
        while (true) {
            switch (iM152) {
                case 1746818:
                    break;
                case 1748708:
                    iM152 = (C0013.f2 | C0014.f3) ^ (-1748714);
                    break;
                case 1748833:
                    int i2 = com.github.tvbox.osc.ui.dialog.O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O.f3134O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                    if (C0017.f10 + (C0017.f10 - 4461) >= 0) {
                        C0016.m649();
                        iM152 = C0014.m221("ۡۦۦ");
                    } else {
                        str = "ۧۧۧ";
                        iM152 = C0017.m657(str);
                    }
                    break;
                case 1754631:
                    iMax = Math.max(-12, Math.min(i, 12));
                    if (C0013.f2 % (C0017.f10 + 5459) >= 0) {
                        C0015.m553();
                        str = "ۣ۟ۦ";
                        iM152 = C0017.m657(str);
                    } else {
                        iM152 = (C0014.f3 + C0014.f3) ^ 1756332;
                    }
                    break;
                case 1755338:
                    Hawk.put(C0013.m171(f0short, TbsListener.ErrorCode.APK_INVALID, 4, 498), Integer.valueOf(iMax));
                    if (C0016.f9 <= 0) {
                        iM152 = C0017.m657("ۧۧۧ");
                    } else {
                        str = "ۣ۟ۦ";
                        iM152 = C0017.m657(str);
                    }
                    break;
                default:
                    break;
            }
            return;
        }
    }

    public final int O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO() {
        String str;
        int i = 0;
        int iM657 = C0017.m657("ۣۢ");
        while (true) {
            switch (iM657) {
                case 56385:
                    i = this.f1448O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo;
                    if (C0014.f3 - (C0016.f9 ^ 3452) >= 0) {
                        C0017.m696();
                    }
                    iM657 = C0017.m657("ۤۢۦ");
                    break;
                case 1747901:
                    if (C0013.m114() <= 0) {
                        C0014.m223();
                        str = "ۦۥ۟";
                    } else {
                        str = "ۣۢ";
                    }
                    iM657 = C0013.m152(str);
                    break;
                case 1751592:
                    return ((Integer) Hawk.get(C0016.m627(f0short, TbsListener.ErrorCode.EXCEED_DEXOPT_RETRY_NUM, 5, 2172), Integer.valueOf(i))).intValue();
            }
        }
    }

    public final int O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o() {
        String str;
        int i = 0;
        int iM552 = C0015.m552("ۢۢۦ");
        while (true) {
            switch (iM552) {
                case 1747872:
                    if (C0013.f2 < 0) {
                        str = "ۢۢۦ";
                    } else {
                        C0014.f3 = 44;
                        str = "۠۠ۨ";
                    }
                    break;
                case 1749670:
                    i = this.f1450O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO;
                    if (C0014.m223() > 0) {
                        str = "ۣۤۥ";
                    } else {
                        C0016.f9 = 68;
                        iM552 = C0015.m552("۠ۦۦ");
                    }
                    break;
                case 1750692:
                    return ((Integer) Hawk.get(C0014.m239(f0short, TbsListener.ErrorCode.COPY_SRCDIR_ERROR, 7, 1334), Integer.valueOf(i))).intValue();
                default:
                    continue;
            }
            iM552 = C0015.m552(str);
        }
    }

    public final int O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo() {
        int i = 0;
        int iM221 = C0014.m221("ۦۨۢ");
        while (true) {
            switch (iM221) {
                case 1747806:
                    return ((Integer) Hawk.get(C0014.m239(f0short, TbsListener.ErrorCode.COPY_INSTALL_SUCCESS, 5, 1171), Integer.valueOf(i))).intValue();
                case 1750816:
                    iM221 = (C0017.f10 ^ C0015.f6) + 1753748;
                    break;
                case 1753696:
                    i = this.f1455O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00;
                    iM221 = C0014.f3 > 0 ? C0016.m643("۠ۤۢ") : C0015.m552("ۣۨۥ");
                    break;
            }
        }
    }

    public final int O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0() {
        int i = 0;
        int iM657 = C0017.m657("ۣ۠ۥ");
        while (true) {
            switch (iM657) {
                case 1747649:
                    return ((Integer) Hawk.get(C0014.m239(f0short, TbsListener.ErrorCode.CREATE_TEMP_CONF_ERROR, 4, 1658), Integer.valueOf(i))).intValue();
                case 1750568:
                    i = this.f1457O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO;
                    if ((C0014.f3 ^ (C0013.f2 * (-9066))) > 0) {
                        iM657 = (C0013.f2 | C0014.f3) ^ (-1747786);
                    } else {
                        C0014.m223();
                        iM657 = C0013.m152("ۦۡۡ");
                    }
                    break;
                case 1753478:
                    iM657 = C0013.f2 - (C0016.f9 / 8837) < 0 ? (C0016.f9 | C0017.f10) + 1749609 : C0014.m221("۠ۢ");
                    break;
            }
        }
    }

    public final int O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000() {
        String str;
        int i = 0;
        int iM152 = C0013.m152("ۨۡ۠");
        while (true) {
            switch (iM152) {
                case 1747896:
                    return ((Integer) Hawk.get(C0017.m697(f0short, TbsListener.ErrorCode.INSTALL_FROM_UNZIP, 4, 2078), Integer.valueOf(i))).intValue();
                case 1752519:
                    if (C0013.f2 - (C0016.f9 % (-1533)) < 0) {
                        str = "ۨۡ۠";
                    } else {
                        C0014.f3 = 89;
                        str = "ۤۡ";
                    }
                    break;
                case 1755399:
                    i = this.f1461O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0;
                    str = "۠ۧ۟";
                    break;
                default:
                    continue;
            }
            iM152 = C0013.m152(str);
        }
    }

    public final int O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo() {
        int i = 0;
        int iM152 = C0013.m152("ۥ۟۟");
        while (true) {
            switch (iM152) {
                case 1747840:
                    iM152 = (C0014.f3 ^ C0014.f3) ^ 1752453;
                    break;
                case 1749826:
                    return ((Integer) Hawk.get(C0013.m171(f0short, TbsListener.ErrorCode.DECOUPLE_INSTLL_SUCCESS, 4, 2391), Integer.valueOf(i))).intValue();
                case 1752453:
                    i = this.f1444O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo;
                    if (C0017.f10 <= 0) {
                        C0014.f3 = 27;
                    }
                    iM152 = C0015.m552("ۢۧۧ");
                    break;
            }
        }
    }

    public final int O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0() {
        int i = 0;
        int iM221 = C0014.m221("ۥۤ۠");
        while (true) {
            switch (iM221) {
                case 1752522:
                    return ((Integer) Hawk.get(C0013.m171(f0short, TbsListener.ErrorCode.DECOUPLE_TPATCH_INSTALL_SUCCESS, 5, 2539), Integer.valueOf(i))).intValue();
                case 1752609:
                    i = this.f1454O00000O00oOOo000000OOOo00OOOo0OooOO00OO0;
                    iM221 = (C0017.f10 / C0013.f2) + 1752524;
                    break;
                case 1752732:
                    iM221 = C0014.m221("ۥۤ۠");
                    break;
            }
        }
    }

    public final int O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO() {
        String str;
        int i = 0;
        int iM643 = C0016.m643("ۦۧۧ");
        while (true) {
            switch (iM643) {
                case 1750659:
                    if (C0014.f3 > 0) {
                        str = "ۦۧۧ";
                    } else {
                        C0016.f9 = 97;
                        str = "ۨۤۨ";
                    }
                    break;
                case 1750782:
                    return ((Integer) Hawk.get(C0017.m697(f0short, TbsListener.ErrorCode.TPATCH_ENABLE_EXCEPTION, 4, 2493), Integer.valueOf(i))).intValue();
                case 1753670:
                    i = this.f1447O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000;
                    if (C0013.f2 / (C0013.f2 + 942) == 0) {
                        str = "ۣۧۢ";
                    } else {
                        C0015.f6 = 11;
                        iM643 = C0016.m643("ۦۧۧ");
                    }
                    break;
                default:
                    continue;
            }
            iM643 = C0015.m552(str);
        }
    }

    public final int O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O() {
        int i = 0;
        int iM152 = C0013.m152("ۣ۟ۢ");
        while (true) {
            switch (iM152) {
                case 1746814:
                    i = this.f1449O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0;
                    iM152 = C0013.f2 < 0 ? (C0017.f10 - C0014.f3) + 1749350 : C0017.m657("۠ۤۦ");
                    break;
                case 1747810:
                    iM152 = C0016.m643("ۣ۟ۢ");
                    break;
                case 1749608:
                    return ((Integer) Hawk.get(C0017.m697(f0short, 246, 4, 575), Integer.valueOf(i))).intValue();
            }
        }
    }

    public final int O000000oooOoo00ooo0O0000000o00O0Oooo0OOO() {
        String str;
        int i = 0;
        int iM552 = C0015.m552("ۣۨ");
        while (true) {
            switch (iM552) {
                case 56571:
                    i = this.f1453O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
                    str = "۟ۨۤ";
                    break;
                case 1746971:
                    return ((Integer) Hawk.get(C0014.m239(f0short, ItemTouchHelper.Callback.DEFAULT_SWIPE_ANIMATION_DURATION, 6, 2966), Integer.valueOf(i))).intValue();
                case 1754662:
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                        str = "ۢۤۡ";
                    } else {
                        iM552 = (C0016.f9 / C0014.f3) + 56571;
                    }
                    break;
                default:
                    continue;
            }
            iM552 = C0015.m552(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0026 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x001a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:47:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x0064 A[SYNTHETIC] */
    public final int O00000O00oOOo000000OOOo00OOOo0OooOO00OO0() {
        String str;
        String str2;
        String str3 = null;
        Object obj = null;
        int iM643 = C0016.m643("ۢ۠ۢ");
        while (true) {
            switch (iM643) {
                case 1748734:
                    return this.f1484O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00;
                case 1748864:
                    return !((Boolean) obj).booleanValue() ? 1 : 0;
                case 1749604:
                    String strM627 = C0016.m627(f0short, 256, 8, 3241);
                    iM643 = 1752109 ^ (C0017.f10 + C0013.f2);
                    str3 = strM627;
                    break;
                case 1749700:
                    if (obj == null) {
                        str2 = "ۣۡ۠";
                        iM643 = C0013.m152(str2);
                    } else if (C0017.f10 + (C0013.f2 - 2225) >= 0) {
                        C0014.f3 = 76;
                        iM643 = C0015.m552("ۣ۠ۤ");
                    } else {
                        iM643 = (C0014.f3 - C0017.f10) + 1752902;
                    }
                    break;
                case 1751681:
                    if ((C0015.f6 ^ (C0013.f2 + 703)) >= 0) {
                        C0017.m696();
                        str2 = "ۡۦ";
                        iM643 = C0013.m152(str2);
                    } else {
                        iM643 = (C0015.f6 - C0013.f2) + 1755041;
                    }
                    break;
                case 1752454:
                    obj = Hawk.get(str3, null);
                    if ((C0017.f10 ^ (C0015.f6 - 31)) >= 0) {
                        C0017.f10 = 42;
                        iM643 = C0014.m221("ۧۨۥ");
                    } else {
                        iM643 = (C0013.f2 ^ C0017.f10) + 1750401;
                    }
                    break;
                case 1752457:
                    if (C0017.f10 + (C0013.f2 - 2225) >= 0) {
                        C0014.f3 = 76;
                        iM643 = C0015.m552("ۣ۠ۤ");
                    } else {
                        iM643 = (C0014.f3 - C0017.f10) + 1752902;
                    }
                    break;
                case 1752644:
                    if (obj instanceof Boolean) {
                        iM643 = (C0015.f6 - C0017.f10) + 1750460;
                    } else if ((C0015.f6 ^ (C0013.f2 + 703)) >= 0) {
                        C0017.m696();
                        str2 = "ۡۦ";
                        iM643 = C0013.m152(str2);
                    } else {
                        iM643 = (C0015.f6 - C0013.f2) + 1755041;
                    }
                    break;
                case 1752678:
                    if (C0017.f10 <= 0) {
                        C0016.m649();
                        str = "ۨۢ۟";
                    } else {
                        str = "ۢ۠ۢ";
                    }
                    iM643 = C0016.m643(str);
                    break;
                case 1754660:
                    return ((Integer) Hawk.get(str3, Integer.valueOf(this.f1484O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00))).intValue();
                default:
                    break;
            }
        }
    }

    public final int O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00() {
        int iM552 = C0015.m552("ۤۤۦ");
        int i = 0;
        while (true) {
            switch (iM552) {
                case 1748647:
                    return ((Integer) Hawk.get(C0016.m627(f0short, 264, 5, 2215), Integer.valueOf(i))).intValue();
                case 1751654:
                    int i2 = this.f1459O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o;
                    iM552 = 1747742 + (C0014.f3 ^ C0016.f9);
                    i = i2;
                    break;
                case 1752739:
                    iM552 = C0016.m643(C0015.f6 % (C0016.f9 ^ (-3778)) >= 0 ? "ۤۧ۠" : "ۤۤۦ");
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ff A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:67:0x0107 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00ba A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:75:0x00af A[SYNTHETIC] */
    public final boolean O00000OOoOOO00O00o0ooooooooO000ooooO0000() {
        String str;
        String str2;
        String str3;
        int iM643 = C0016.m643("ۦۥۣ");
        String str4 = null;
        Object obj = null;
        while (true) {
            switch (iM643) {
                case 56446:
                    if (C0014.f3 * (C0016.f9 | 3994) <= 0) {
                        C0013.f2 = 41;
                        str3 = "ۡ۟";
                    } else {
                        str3 = "ۦۥۣ";
                    }
                    iM643 = C0015.m552(str3);
                    break;
                case 1747841:
                    if (!(obj instanceof Boolean)) {
                        iM643 = C0017.m657("ۦۤۧ");
                    } else if (C0017.f10 + (C0015.f6 * (-7320)) <= 0) {
                        C0016.m649();
                        iM643 = C0016.m643("ۣۨۥ");
                    } else {
                        str = "ۣ۠ۦ";
                        iM643 = C0014.m221(str);
                    }
                    break;
                case 1748676:
                    if ((C0015.f6 | (C0016.f9 / (-6116))) < 0) {
                        str3 = "ۥ۟ۧ";
                        iM643 = C0015.m552(str3);
                    } else {
                        C0017.f10 = 90;
                        str = "ۨۧۨ";
                        iM643 = C0014.m221(str);
                    }
                    break;
                case 1748830:
                    return this.f1456O00000OOoOOO00O00o0ooooooooO000ooooO0000;
                case 1748865:
                    return C0016.m627(f0short, 276, 1, 1136).equals(str4);
                case 1749601:
                    if (obj == null) {
                        if ((C0015.f6 ^ (C0014.f3 / 6373)) >= 0) {
                            C0017.f10 = 83;
                            str2 = "ۢ۠۟";
                        } else {
                            str2 = "ۡۦۣ";
                        }
                        iM643 = C0017.m657(str2);
                    } else if ((C0014.f3 ^ (C0014.f3 / 5898)) <= 0) {
                        C0017.f10 = 41;
                        iM643 = C0016.m643("۠ۡۦ");
                    } else {
                        iM643 = (C0013.f2 % C0016.f9) ^ (-1747465);
                    }
                    break;
                case 1750569:
                    return ((Boolean) obj).booleanValue();
                case 1750816:
                    if ((C0014.f3 ^ (C0014.f3 / 5898)) <= 0) {
                        C0017.f10 = 41;
                        iM643 = C0016.m643("۠ۡۦ");
                    } else {
                        iM643 = (C0013.f2 % C0016.f9) ^ (-1747465);
                    }
                    break;
                case 1752461:
                    return this.f1456O00000OOoOOO00O00o0ooooooooO000ooooO0000;
                case 1752555:
                    iM643 = 1997224 ^ (C0014.f3 * C0014.f3);
                    str4 = (String) obj;
                    break;
                case 1753577:
                    if (obj instanceof String) {
                        iM643 = C0014.m223() <= 0 ? C0017.m657("ۡۡۤ") : (C0017.f10 % C0013.f2) ^ 1752522;
                    } else if ((C0015.f6 | (C0016.f9 / (-6116))) < 0) {
                        C0017.f10 = 90;
                        str = "ۨۧۨ";
                        iM643 = C0014.m221(str);
                    } else {
                        str3 = "ۥ۟ۧ";
                        iM643 = C0015.m552(str3);
                    }
                    break;
                case 1753604:
                    obj = Hawk.get(C0013.m171(f0short, 269, 7, 3261));
                    if (C0016.m649() >= 0) {
                        C0017.f10 = 82;
                        iM643 = C0014.m221("ۡۧۧ");
                    } else {
                        str = "ۢ۠۟";
                        iM643 = C0014.m221(str);
                    }
                    break;
                case 1754381:
                    iM643 = C0017.m657("ۦۤۧ");
                    break;
                default:
                    break;
            }
        }
    }

    public final boolean O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO() {
        boolean z = false;
        int iM152 = C0013.m152("ۧ۠۟");
        while (true) {
            switch (iM152) {
                case 1753607:
                    if (C0014.f3 > 0) {
                        iM152 = (C0013.f2 / C0014.f3) + 1754406;
                    } else {
                        C0015.f6 = 41;
                        iM152 = C0014.m221("ۡ۠");
                    }
                    break;
                case 1754406:
                    z = this.f1489O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo;
                    iM152 = C0016.f9 + C0016.f9 + 1754576;
                    break;
                case 1755460:
                    return ((Boolean) Hawk.get(C0014.m239(f0short, 277, 6, 2935), Boolean.valueOf(z))).booleanValue();
            }
        }
    }

    public final boolean O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o() {
        boolean z = false;
        int iM657 = C0017.m657("۟ۥۨ");
        while (true) {
            switch (iM657) {
                case 1746882:
                    z = this.f1470O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00;
                    if (C0015.f6 >= 0) {
                        C0016.m649();
                    }
                    iM657 = C0015.m552("ۣۧ۠");
                    break;
                case 1750780:
                    return ((Boolean) Hawk.get(C0017.m697(f0short, 283, 5, 1160), Boolean.valueOf(z))).booleanValue();
                case 1752485:
                    if (C0013.f2 < 0) {
                        iM657 = (C0016.f9 + C0014.f3) ^ 1745967;
                    } else {
                        C0013.f2 = 33;
                        iM657 = C0013.m152("ۡۢۡ");
                    }
                    break;
            }
        }
    }

    public final boolean O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o() {
        int iM643 = C0016.m643("ۡۢ۟");
        boolean z = false;
        while (true) {
            switch (iM643) {
                case 1747781:
                    iM643 = C0013.m152(C0013.m114() <= 0 ? "ۡ۟ۨ" : "ۡۢ۟");
                    break;
                case 1748702:
                    boolean z2 = this.f1493O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00;
                    if (C0015.f6 + (C0014.f3 % (-339)) < 0) {
                        iM643 = 1756161 + (C0015.f6 - C0017.f10);
                        z = z2;
                    } else {
                        C0017.f10 = 62;
                        iM643 = C0017.m657("ۣ۠ۨ");
                        z = z2;
                    }
                    break;
                case 1754565:
                    return ((Boolean) Hawk.get(C0017.m697(f0short, 288, 4, 646), Boolean.valueOf(z))).booleanValue();
            }
        }
    }

    public final boolean O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0() {
        boolean z = false;
        int iM552 = C0015.m552("ۧۡۦ");
        while (true) {
            switch (iM552) {
                case 1750695:
                    iM552 = C0015.f6 / (C0016.f9 * (-7713)) == 0 ? (C0015.f6 * C0015.f6) ^ 1306493 : C0017.m657("ۧۤ");
                    break;
                case 1754414:
                    return ((Boolean) Hawk.get(C0017.m697(f0short, 292, 6, 2057), Boolean.valueOf(z))).booleanValue();
                case 1754444:
                    z = this.f1488O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO;
                    iM552 = C0017.f10 * (C0016.f9 * (-8371)) > 0 ? (C0013.f2 ^ C0013.f2) ^ 1754414 : C0016.m643("ۣۤۨ");
                    break;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:65:0x00a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00a0 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:80:0x00ab A[SYNTHETIC] */
    public final boolean O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0() {
        String str;
        String str2;
        String str3;
        int iM552 = C0015.m552("ۦۤ۠");
        String str4 = null;
        Object obj = null;
        while (true) {
            switch (iM552) {
                case 1746756:
                    str3 = "ۢۧۤ";
                    iM552 = C0016.m643(str3);
                    break;
                case 1746969:
                    return this.f1452O000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
                case 1747713:
                    return ((Boolean) obj).booleanValue();
                case 1748642:
                    if (!(obj instanceof String)) {
                        str3 = "ۢۧۤ";
                        iM552 = C0016.m643(str3);
                    } else if (C0014.m223() <= 0) {
                        iM552 = C0013.m152("۟ۨۢ");
                    } else {
                        str2 = "ۣۢۥ";
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1749823:
                    return this.f1452O000000oooOoo00ooo0O0000000o00O0Oooo0OOO;
                case 1750630:
                    str4 = (String) obj;
                    if (C0017.f10 <= 0) {
                        C0013.m114();
                    } else {
                        iM552 = (C0014.f3 * C0015.f6) + 2187050;
                    }
                    break;
                case 1750656:
                    if ((C0017.f10 ^ (C0015.f6 / 1049)) > 0) {
                        str2 = "ۡ۠ۡ";
                        iM552 = C0015.m552(str2);
                    } else {
                        str3 = "۠ۨۧ";
                        iM552 = C0016.m643(str3);
                    }
                    break;
                case 1750725:
                    return C0017.m697(f0short, 302, 1, 966).equals(str4);
                case 1751655:
                    iM552 = C0017.m657(C0015.m553() >= 0 ? "ۣۣۢ" : "ۦۤ۠");
                    break;
                case 1752547:
                    if (obj instanceof Boolean) {
                        if (C0013.f2 + (C0014.f3 | 5339) <= 0) {
                            C0014.m223();
                            iM552 = C0017.m657("ۡ۠ۡ");
                        } else {
                            iM552 = (C0013.f2 ^ C0017.f10) + 1748414;
                        }
                    } else if ((C0017.f10 ^ (C0015.f6 / 1049)) > 0) {
                        str3 = "۠ۨۧ";
                        iM552 = C0016.m643(str3);
                    } else {
                        str2 = "ۡ۠ۡ";
                        iM552 = C0015.m552(str2);
                    }
                    break;
                case 1753570:
                    obj = Hawk.get(C0014.m239(f0short, 298, 4, 2409));
                    iM552 = C0014.f3 + (C0014.f3 % 3834) <= 0 ? C0014.m221("ۢۧۤ") : C0015.m552("ۧۤۥ");
                    break;
                case 1754536:
                    if (obj == null) {
                        if (C0014.f3 <= 0) {
                            C0015.f6 = 8;
                            str = "۟ۡۦ";
                        } else {
                            str = "۟ۨۢ";
                        }
                        iM552 = C0014.m221(str);
                    } else if (C0013.f2 >= 0) {
                        C0015.f6 = 14;
                        str2 = "ۦ۠ۥ";
                        iM552 = C0015.m552(str2);
                    } else {
                        iM552 = (C0017.f10 - C0015.f6) ^ 1752031;
                    }
                    break;
                case 1755531:
                    if (C0013.f2 >= 0) {
                        C0015.f6 = 14;
                        str2 = "ۦ۠ۥ";
                        iM552 = C0015.m552(str2);
                    } else {
                        iM552 = (C0017.f10 - C0015.f6) ^ 1752031;
                    }
                    break;
                default:
                    break;
            }
        }
    }

    public final boolean O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O() {
        String str;
        int iM221 = C0014.m221("ۥۤۥ");
        boolean z = false;
        while (true) {
            switch (iM221) {
                case 1748827:
                    return ((Boolean) Hawk.get(C0014.m239(f0short, 303, 4, 2566), Boolean.valueOf(z))).booleanValue();
                case 1752614:
                    boolean z2 = this.f1471O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o;
                    iM221 = 1749221 + (C0013.f2 % C0015.f6);
                    z = z2;
                    break;
                case 1754409:
                    if (C0015.f6 + (C0015.f6 / 632) >= 0) {
                        C0015.m553();
                        str = "ۣ۠۠";
                    } else {
                        str = "ۥۤۥ";
                    }
                    iM221 = C0016.m643(str);
                    break;
            }
        }
    }

    public final boolean O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000() {
        boolean z = false;
        int iM221 = C0014.m221("ۡۤ۟");
        while (true) {
            switch (iM221) {
                case 56539:
                    iM221 = (C0017.f10 * C0013.f2) + 2072238;
                    break;
                case 1748764:
                    z = this.f1472O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000;
                    iM221 = (C0017.f10 % C0016.f9) + 1749225;
                    break;
                case 1749604:
                    return ((Boolean) Hawk.get(C0016.m627(f0short, 307, 4, 592), Boolean.valueOf(z))).booleanValue();
            }
        }
    }

    public final boolean O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo() {
        boolean z = false;
        int iM552 = C0015.m552("ۣ۠۟");
        while (true) {
            switch (iM552) {
                case 1748767:
                    if (C0013.m114() > 0) {
                        iM552 = C0013.m152("ۣ۠۟");
                    } else {
                        C0015.f6 = 69;
                        iM552 = C0013.m152("ۧ۟ۢ");
                    }
                    break;
                case 1750562:
                    z = this.f1482O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00;
                    iM552 = (C0014.f3 ^ C0015.f6) + 1752858;
                    break;
                case 1752548:
                    return ((Boolean) Hawk.get(C0014.m239(f0short, 311, 4, 971), Boolean.valueOf(z))).booleanValue();
            }
        }
    }

    public final boolean O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O() {
        String str;
        boolean z = false;
        int iM643 = C0016.m643("ۥۦۦ");
        while (true) {
            switch (iM643) {
                case 1748647:
                    return ((Boolean) Hawk.get(C0014.m239(f0short, 315, 4, 1980), Boolean.valueOf(z))).booleanValue();
                case 1748891:
                    if (C0017.f10 > 0) {
                        str = "ۥۦۦ";
                    } else {
                        C0016.m649();
                        str = "ۡۢۥ";
                    }
                    break;
                case 1752677:
                    z = this.f1481O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo;
                    str = "ۡ۠ۦ";
                    break;
                default:
                    continue;
            }
            iM643 = C0013.m152(str);
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x002d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:69:0x0021 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00e5 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:77:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x009e A[SYNTHETIC] */
    public final boolean O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O() {
        String str;
        String str2;
        String str3;
        String str4;
        int iM221 = C0014.m221("ۨۤۧ");
        String str5 = null;
        Object obj = null;
        while (true) {
            switch (iM221) {
                case 56292:
                    if (obj == null) {
                        iM221 = C0013.m114() <= 0 ? C0017.m657("ۨۤۧ") : C0017.m657(str4);
                    } else if (C0015.f6 >= 0) {
                        C0017.f10 = 83;
                        iM221 = C0016.m643("۠ۨۨ");
                    } else {
                        str = "ۧۧۧ";
                        iM221 = C0013.m152(str);
                    }
                    break;
                case 1747715:
                    if (C0014.f3 / (C0014.f3 + 534) != 0) {
                        C0014.f3 = 74;
                        str2 = "ۣۤ۟";
                        str3 = str5;
                        iM221 = C0014.m221(str2);
                        str5 = str3;
                    } else {
                        iM221 = (C0014.f3 % C0014.f3) ^ 1755585;
                    }
                    break;
                case 1747838:
                    if (C0014.f3 <= 0) {
                        C0017.f10 = 12;
                        str = "ۦۢ۟";
                        iM221 = C0013.m152(str);
                    } else {
                        iM221 = C0014.f3 + C0014.f3 + 1754373;
                    }
                    break;
                case 1750601:
                    return C0014.m239(f0short, TbsListener.ErrorCode.THROWABLE_INITX5CORE, 1, 867).equals(str5);
                case 1751585:
                    str3 = (String) obj;
                    if ((C0016.f9 | (C0016.f9 % 648)) <= 0) {
                        C0017.m696();
                        iM221 = C0013.m152("ۦۢ۠");
                        str5 = str3;
                    } else {
                        str2 = "ۣۡۧ";
                        iM221 = C0014.m221(str2);
                        str5 = str3;
                    }
                    break;
                case 1752646:
                    if (C0017.f10 <= 0) {
                        C0017.f10 = 54;
                        iM221 = C0016.m643("ۢۡ۠");
                    } else {
                        iM221 = (C0013.f2 | C0016.f9) + 1754627;
                    }
                    break;
                case 1753508:
                    if (C0015.f6 >= 0) {
                        C0017.f10 = 83;
                        iM221 = C0016.m643("۠ۨۨ");
                    } else {
                        str = "ۧۧۧ";
                        iM221 = C0013.m152(str);
                    }
                    break;
                case 1754535:
                    return this.f1451O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
                case 1754625:
                    if (obj instanceof String) {
                        if ((C0013.f2 ^ (C0013.f2 + 1651)) >= 0) {
                            C0016.f9 = 43;
                            iM221 = C0015.m552("۠ۥۣ");
                        } else {
                            iM221 = (C0013.f2 / C0016.f9) + 1751585;
                        }
                    } else if (C0014.f3 / (C0014.f3 + 534) != 0) {
                        C0014.f3 = 74;
                        str2 = "ۣۤ۟";
                        str3 = str5;
                        iM221 = C0014.m221(str2);
                        str5 = str3;
                    } else {
                        iM221 = (C0014.f3 % C0014.f3) ^ 1755585;
                    }
                    break;
                case 1754631:
                    if (obj instanceof Boolean) {
                        str4 = C0017.f10 / (C0014.f3 ^ (-8233)) != 0 ? "ۧۤۤ" : "ۨ۟۟";
                    } else if (C0017.f10 <= 0) {
                        C0017.f10 = 54;
                        iM221 = C0016.m643("ۢۡ۠");
                    } else {
                        iM221 = (C0013.f2 | C0016.f9) + 1754627;
                    }
                    break;
                case 1755336:
                    return ((Boolean) obj).booleanValue();
                case 1755499:
                    obj = Hawk.get(C0013.m171(f0short, TbsListener.ErrorCode.ERROR_QBSDK_INIT_RETCODE_ERROR, 6, 3242));
                    iM221 = (C0016.f9 - C0017.f10) + 56671;
                    break;
                case 1755585:
                    return this.f1451O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O;
                default:
                    break;
            }
        }
    }

    public final boolean O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0() {
        boolean z = false;
        int iM221 = C0014.m221("۟ۨۧ");
        while (true) {
            switch (iM221) {
                case 1746974:
                    z = this.f1465O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O;
                    iM221 = (C0013.f2 + C0017.f10) ^ 1754179;
                    break;
                case 1749575:
                    iM221 = (C0014.f3 * C0016.f9) + 1498128;
                    break;
                case 1754600:
                    return ((Boolean) Hawk.get(C0016.m627(f0short, TbsListener.ErrorCode.ERROR_CPU_NOT_SUPPORT, 4, 1322), Boolean.valueOf(z))).booleanValue();
            }
        }
    }

    public final boolean O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO() {
        boolean z = false;
        int iM643 = C0016.m643("ۣۡ۟");
        while (true) {
            switch (iM643) {
                case 1750593:
                    boolean z2 = this.f1466O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0;
                    if (C0014.f3 / (C0015.f6 ^ 663) >= 0) {
                        C0014.f3 = 23;
                    }
                    iM643 = C0014.m221("ۨۨ۠");
                    z = z2;
                    break;
                case 1752672:
                    if ((C0016.f9 ^ (C0017.f10 / (-5009))) > 0) {
                        iM643 = (C0015.f6 % C0015.f6) ^ 1750593;
                    } else {
                        C0017.m696();
                        iM643 = C0014.m221("ۣۡۨ");
                    }
                    break;
                case 1755616:
                    return ((Boolean) Hawk.get(C0013.m171(f0short, 330, 4, 937), Boolean.valueOf(z))).booleanValue();
            }
        }
    }

    public final boolean O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o() {
        boolean z = false;
        int iM552 = C0015.m552("ۨۤۡ");
        while (true) {
            switch (iM552) {
                case 1747873:
                    return ((Boolean) Hawk.get(C0014.m239(f0short, 334, 4, 1303), Boolean.valueOf(z))).booleanValue();
                case 1751684:
                    iM552 = (C0017.f10 / C0014.f3) ^ 1755492;
                    break;
                case 1755493:
                    z = this.f1464O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo;
                    iM552 = (C0014.f3 + C0015.f6) ^ (-1747827);
                    break;
            }
        }
    }

    public final boolean O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0() {
        boolean z = false;
        int iM152 = C0013.m152("ۡۢۨ");
        while (true) {
            switch (iM152) {
                case 1746721:
                    return ((Boolean) Hawk.get(C0016.m627(f0short, 338, 4, 2541), Boolean.valueOf(z))).booleanValue();
                case 1748711:
                    z = this.f1479O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0;
                    if (C0016.f9 > 0) {
                        iM152 = (C0014.f3 / C0015.f6) + 1746721;
                    } else {
                        C0013.f2 = 59;
                        iM152 = C0013.m152("ۥۣۨ");
                    }
                    break;
                case 1752586:
                    if (C0016.m649() < 0) {
                        iM152 = (C0013.f2 ^ C0015.f6) + 1748056;
                    } else {
                        C0015.m553();
                        iM152 = C0015.m552("ۧۡۤ");
                    }
                    break;
            }
        }
    }

    public final boolean O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000() {
        boolean z = false;
        int iM657 = C0017.m657("ۤۦۢ");
        while (true) {
            switch (iM657) {
                case 1746911:
                    iM657 = (C0017.f10 - C0017.f10) + 1751712;
                    break;
                case 1751492:
                    return ((Boolean) Hawk.get(C0013.m171(f0short, 342, 4, 3266), Boolean.valueOf(z))).booleanValue();
                case 1751712:
                    z = this.f1474O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0;
                    if (C0015.f6 < 0) {
                        iM657 = C0014.m221("ۤ۟۟");
                    } else {
                        C0017.f10 = 80;
                        iM657 = C0016.m643("ۤۦۢ");
                    }
                    break;
            }
        }
    }

    public final boolean O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00() {
        boolean z = false;
        int iM221 = C0014.m221("ۤۦۧ");
        while (true) {
            switch (iM221) {
                case 1749821:
                    if (C0016.f9 + (C0016.f9 / 1181) > 0) {
                        iM221 = (C0015.f6 % C0014.f3) ^ (-1751671);
                    } else {
                        C0013.m114();
                        iM221 = C0014.m221("۠ۦ");
                    }
                    break;
                case 1751717:
                    z = this.f1475O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o;
                    if (C0014.f3 - (C0015.f6 | (-6922)) <= 0) {
                        C0014.m223();
                    }
                    iM221 = C0015.m552("ۨۢۦ");
                    break;
                case 1755436:
                    return ((Boolean) Hawk.get(C0014.m239(f0short, 346, 4, 2757), Boolean.valueOf(z))).booleanValue();
            }
        }
    }

    public final boolean O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o() {
        boolean z = false;
        int iM657 = C0017.m657("ۥۧۦ");
        while (true) {
            switch (iM657) {
                case 1749605:
                    if (C0014.f3 + (C0016.f9 - 5779) < 0) {
                        iM657 = (C0015.f6 % C0016.f9) + 1753041;
                    } else {
                        C0013.f2 = 45;
                        iM657 = C0016.m643("ۧۡۤ");
                    }
                    break;
                case 1752518:
                    return ((Boolean) Hawk.get(C0016.m627(f0short, 350, 4, 1103), Boolean.valueOf(z))).booleanValue();
                case 1752708:
                    z = this.f1476O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo;
                    if (C0016.f9 / (C0016.f9 ^ (-4830)) == 0) {
                        iM657 = (C0015.f6 * C0017.f10) + 2388793;
                    } else {
                        C0017.f10 = 7;
                        iM657 = C0013.m152("ۥۧۦ");
                    }
                    break;
            }
        }
    }

    public final void O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0() {
        int i;
        String strM239 = C0014.m239(f0short, 354, 5, 1159);
        String strM627 = C0016.m627(f0short, 359, 16, 1670);
        String strM697 = C0017.m697(f0short, 375, 4, 2396);
        String strM2310 = C0014.m239(f0short, 379, 4, 1613);
        String strM698 = C0017.m697(f0short, 383, 7, 2264);
        String strM628 = C0016.m627(f0short, 390, 5, 1103);
        String strM629 = C0016.m627(f0short, 395, 5, TypedValues.MotionType.TYPE_EASING);
        String strM6210 = C0016.m627(f0short, TbsListener.ErrorCode.INFO_CODE_BASE, 6, 1935);
        String strM2311 = C0014.m239(f0short, TbsListener.ErrorCode.INFO_MISS_SDKEXTENSION_JAR_OLD, 4, 2070);
        String strM699 = C0017.m697(f0short, TbsListener.ErrorCode.INFO_CAN_NOT_USE_X5_TBS_NOTAVAILABLE, 6, 2972);
        String strM2312 = C0014.m239(f0short, 416, 7, 2471);
        String strM6910 = C0017.m697(f0short, TypedValues.CycleType.TYPE_WAVE_PERIOD, 4, 962);
        String strM6911 = C0017.m697(f0short, 427, 5, 2352);
        String strM6211 = C0016.m627(f0short, 432, 7, 2469);
        String strM171 = C0013.m171(f0short, 439, 8, 2167);
        String strM6212 = C0016.m627(f0short, 447, 4, 2567);
        String strM6213 = C0016.m627(f0short, 451, 4, 3084);
        String strM172 = C0013.m171(f0short, 455, 4, 714);
        String strM6912 = C0017.m697(f0short, 459, 4, 2996);
        String strM6214 = C0016.m627(f0short, 463, 4, 2845);
        String strM2313 = C0014.m239(f0short, 467, 4, 2583);
        String strM2314 = C0014.m239(f0short, 471, 4, 1441);
        String strM173 = C0013.m171(f0short, 475, 22, 789);
        String strM174 = C0013.m171(f0short, 497, 21, 2425);
        String strM6215 = C0016.m627(f0short, 518, 23, 2627);
        String strM6913 = C0017.m697(f0short, 541, 20, TbsListener.ErrorCode.INFO_INITX5_FALSE_DEFAULT);
        String strM6914 = C0017.m697(f0short, 561, 17, 2576);
        String strM6915 = C0017.m697(f0short, IjkMediaMeta.FF_PROFILE_H264_CONSTRAINED_BASELINE, 15, 3126);
        String strM175 = C0013.m171(f0short, 593, 20, 2025);
        String strM176 = C0013.m171(f0short, 613, 17, 3233);
        String strM177 = C0013.m171(f0short, TbsListener.ErrorCode.STATIC_TBS_INSTALL_ROM_NOT_ENOUGH, 15, 2775);
        String strM178 = C0013.m171(f0short, 645, 15, 995);
        String strM6916 = C0017.m697(f0short, TbsListener.ErrorCode.STATIC_TBS_INSTALL_HAS_INSTALLED_EXCEPTION, 7, 2248);
        String strM2315 = C0014.m239(f0short, 667, 17, 1531);
        String strM179 = C0013.m171(f0short, 684, 15, 2328);
        String strM2316 = C0014.m239(f0short, 699, 14, 696);
        String strM2317 = C0014.m239(f0short, 713, 23, 1999);
        String strM2318 = C0014.m239(f0short, 736, 12, 2765);
        String strM2319 = C0014.m239(f0short, 748, 20, 3129);
        String strM6216 = C0016.m627(f0short, 768, 11, 913);
        String strM2320 = C0014.m239(f0short, 779, 9, 1685);
        String strM6217 = C0016.m627(f0short, 788, 10, 546);
        String strM1710 = C0013.m171(f0short, 798, 11, 2544);
        try {
            JSONObject jSONObject = O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO.f1337O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo;
            if (jSONObject == null || this.f1483O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo) {
                return;
            }
            this.f1483O0000OO00ooOOoOooo000oo000O0OO0oO0OoO0Oo = true;
            if (jSONObject.has(strM6217)) {
                this.f1441O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO = jSONObject.getInt(strM6217);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM2314)) {
                    Hawk.put(strM2314, Integer.valueOf(this.f1441O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO));
                }
            }
            if (jSONObject.has(strM2320)) {
                this.f1442O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO = jSONObject.getInt(strM2320);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM2313)) {
                    Hawk.put(strM2313, Integer.valueOf(this.f1442O000000O000O00O0oOOo0o0oooO0oO0oOO00OooO));
                }
            }
            if (jSONObject.has(strM6216)) {
                this.f1443O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o = jSONObject.getInt(strM6216);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM6214)) {
                    Hawk.put(strM6214, Integer.valueOf(this.f1443O000000OoooOoo0Ooo0OO00o00oOOo0O0ooooO0o));
                }
            }
            if (jSONObject.has(strM2319)) {
                this.f1444O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo = jSONObject.getInt(strM2319);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM6912)) {
                    Hawk.put(strM6912, Integer.valueOf(this.f1444O000000o0o00OOO0OoOo00oo0oo0ooo0o0Oo0OOo));
                }
            }
            if (jSONObject.has(strM2318)) {
                this.f1445O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0 = jSONObject.getInt(strM2318);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM172)) {
                    Hawk.put(strM172, Integer.valueOf(this.f1445O000000o0ooOOOOoO0OO0000OOOoo0oo0OOOOoo0));
                }
            }
            if (jSONObject.has(strM2317)) {
                this.f1446O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO = jSONObject.getInt(strM2317);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM6213)) {
                    Hawk.put(strM6213, Integer.valueOf(this.f1446O000000oO0OOo0O00OoooOOoOO0o0o0000O0OOoO));
                }
            }
            if (jSONObject.has(strM2316)) {
                this.f1447O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000 = jSONObject.getInt(strM2316);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM6212)) {
                    Hawk.put(strM6212, Integer.valueOf(this.f1447O000000oOo0oOOOOoO0ooooo0oOOoO00Oo0Oo000));
                }
            }
            if (jSONObject.has(strM179)) {
                this.f1484O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00 = jSONObject.getInt(strM179);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM171)) {
                    Hawk.put(strM171, Integer.valueOf(this.f1484O0000OO0o0OOoo000o00O00oOO0oo0OOOooO0O00));
                }
            }
            if (jSONObject.has(strM2315)) {
                this.f1485O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000 = jSONObject.getBoolean(strM2315);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM6211)) {
                    Hawk.put(strM6211, Boolean.valueOf(this.f1485O0000OO0oooooo0oo0Oo0OOOoOO0o0OooooO0000));
                }
            }
            if (jSONObject.has(strM6916)) {
                this.f1448O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo = jSONObject.getInt(strM6916);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM6911)) {
                    Hawk.put(strM6911, Integer.valueOf(this.f1448O000000oOoo00OOooOoOOoO000Oo0OoO0o0OOooo));
                }
            }
            if (jSONObject.has(strM178)) {
                this.f1449O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0 = jSONObject.getInt(strM178);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM6910)) {
                    Hawk.put(strM6910, Integer.valueOf(this.f1449O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0));
                }
            }
            if (jSONObject.has(strM177)) {
                this.f1450O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO = jSONObject.getInt(strM177);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM2312)) {
                    Hawk.put(strM2312, Integer.valueOf(this.f1450O000000ooOO0oOoOo00OoooOOo0OO00o0000o0oO));
                }
            }
            if (jSONObject.has(strM176)) {
                this.f1451O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O = jSONObject.getBoolean(strM176);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM699)) {
                    Hawk.put(strM699, Boolean.valueOf(this.f1451O000000ooo0oOOoOo00ooOOOOooOoooOoo0oo00O));
                }
            }
            if (jSONObject.has(strM175)) {
                this.f1452O000000oooOoo00ooo0O0000000o00O0Oooo0OOO = jSONObject.getBoolean(strM175);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM2311)) {
                    Hawk.put(strM2311, Boolean.valueOf(this.f1452O000000oooOoo00ooo0O0000000o00O0Oooo0OOO));
                }
            }
            if (jSONObject.has(strM6915)) {
                this.f1453O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo = jSONObject.getInt(strM6915);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM6210)) {
                    Hawk.put(strM6210, Integer.valueOf(this.f1453O00000O000oo0oO0OOOoooo00ooOOOO0o0Ooo0Oo));
                }
            }
            if (jSONObject.has(strM6914)) {
                this.f1454O00000O00oOOo000000OOOo00OOOo0OooOO00OO0 = jSONObject.getInt(strM6914);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM629)) {
                    Hawk.put(strM629, Integer.valueOf(this.f1454O00000O00oOOo000000OOOo00OOOo0OooOO00OO0));
                }
            }
            if (jSONObject.has(strM6913)) {
                this.f1455O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00 = jSONObject.getInt(strM6913);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM628)) {
                    Hawk.put(strM628, Integer.valueOf(this.f1455O00000OO000O000Oo0000oOOo0OO0oOoo0o0oo00));
                }
            }
            if (jSONObject.has(strM6215)) {
                this.f1456O00000OOoOOO00O00o0ooooooooO000ooooO0000 = jSONObject.getBoolean(strM6215);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM698)) {
                    Hawk.put(strM698, Boolean.valueOf(this.f1456O00000OOoOOO00O00o0ooooooooO000ooooO0000));
                }
            }
            if (jSONObject.has(strM174)) {
                this.f1457O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO = jSONObject.getInt(strM174);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM2310)) {
                    Hawk.put(strM2310, Integer.valueOf(this.f1457O00000OOoOOoOOOo00oo0000O00ooo0oO00O00oO));
                }
            }
            if (jSONObject.has(strM173)) {
                this.f1458O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o = jSONObject.getInt(strM173);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM697)) {
                    Hawk.put(strM697, Integer.valueOf(this.f1458O00000Oo00O0oOOO0O0Ooo0Oo0OOooO0ooO0oO0o));
                }
            }
            if (jSONObject.has(strM627)) {
                this.f1459O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o = jSONObject.getInt(strM627);
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(strM239)) {
                    Hawk.put(strM239, Integer.valueOf(this.f1459O00000OoOOoO0oOo0o0o0OoOOooOOo0o0O00000o));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 809, 14, 1604))) {
                this.f1487O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00 = jSONObject.getBoolean(C0013.m171(f0short, 823, 14, 1141));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0017.m697(f0short, 837, 4, 2044))) {
                    Hawk.put(C0017.m697(f0short, 841, 4, 1376), Boolean.valueOf(this.f1487O0000OOOOoooOO0oo0o0OO00OooOoO0OOoOO0O00));
                }
            }
            if (jSONObject.has(C0013.m171(f0short, 845, 12, 2183))) {
                this.f1488O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO = jSONObject.getBoolean(C0014.m239(f0short, 857, 12, 1991));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0017.m697(f0short, 869, 6, 2144))) {
                    Hawk.put(C0017.m697(f0short, 875, 6, 1538), Boolean.valueOf(this.f1488O0000OOOoo0OO0o0Oooo00ooOOOo0oO0oOoO0oOO));
                }
            }
            if (jSONObject.has(C0013.m171(f0short, 881, 15, 544))) {
                this.f1489O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo = jSONObject.getBoolean(C0016.m627(f0short, 896, 15, 3084));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0016.m627(f0short, 911, 6, 2894))) {
                    Hawk.put(C0017.m697(f0short, 917, 6, 2566), Boolean.valueOf(this.f1489O0000OOOooO0OOooOo0OOoO0ooOoooOO0ooOOooo));
                }
            }
            if (jSONObject.has(C0017.m697(f0short, 923, 16, 1475))) {
                this.f1490O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo = jSONObject.getBoolean(C0013.m171(f0short, 939, 16, 2387));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0017.m697(f0short, 955, 4, 2303))) {
                    Hawk.put(C0016.m627(f0short, 959, 4, 435), Boolean.valueOf(this.f1490O0000OOoOoo0oO0oooO0oo0Oo00o00oOOo0O0OOo));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 963, 18, 486))) {
                this.f1491O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo = jSONObject.getBoolean(C0013.m171(f0short, 981, 18, 936));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 999, 7, 2745))) {
                    Hawk.put(C0013.m171(f0short, 1006, 7, 2026), Boolean.valueOf(this.f1491O0000OOoo0ooo0OO00000o00OO0ooOoOoOOoo0oo));
                }
            }
            if (jSONObject.has(C0013.m171(f0short, 1013, 15, 1733))) {
                this.f1492O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00 = jSONObject.getBoolean(C0017.m697(f0short, AnalyticsListener.EVENT_PLAYER_RELEASED, 15, 2611));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0017.m697(f0short, 1043, 4, 1172))) {
                    Hawk.put(C0014.m239(f0short, 1047, 4, 2122), Boolean.valueOf(this.f1492O0000OOoooO00oooOoOO0OoO0O0000o0O0OOoO00));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 1051, 14, 1521))) {
                this.f1493O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00 = jSONObject.getBoolean(C0016.m627(f0short, 1065, 14, 2645));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0016.m627(f0short, 1079, 4, 1077))) {
                    Hawk.put(C0013.m171(f0short, 1083, 4, 364), Boolean.valueOf(this.f1493O0000Oo00000ooOOo0oo000OOOoo000OoOoo0O00));
                }
            }
            if (jSONObject.has(C0017.m697(f0short, 1087, 9, 2422))) {
                this.f1460O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0 = jSONObject.getInt(C0017.m697(f0short, 1096, 9, 1819));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0017.m697(f0short, 1105, 4, 582))) {
                    O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0(this.f1460O00000OoOOoOoOOoo0oOoOoOOO0OooOoO0oOo0o0);
                }
            }
            if (jSONObject.has(C0017.m697(f0short, 1109, 10, 3246))) {
                this.f1461O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0 = jSONObject.getInt(C0017.m697(f0short, 1119, 10, 2609));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0013.m171(f0short, 1129, 4, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA))) {
                    O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo(this.f1461O00000o00OOOOo0o00Oo00OooOoooOO0OOOoOoo0);
                }
            }
            if (jSONObject.has(C0013.m171(f0short, 1133, 12, 1919))) {
                this.f1462O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O = jSONObject.getInt(C0016.m627(f0short, 1145, 12, 1506));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 1157, 7, 786))) {
                    O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o(this.f1462O00000o0oO0O0o0Oo0Oo0O0Oo0o0O0oOooOoOO0O);
                }
            }
            if (jSONObject.has(C0013.m171(f0short, 1164, 15, 2386))) {
                this.f1463O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000 = jSONObject.getInt(C0013.m171(f0short, 1179, 15, 2711));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 1194, 11, 1963))) {
                    Hawk.put(C0014.m239(f0short, 1205, 11, 2090), Integer.valueOf(this.f1463O00000o0ooOoO0oO0Oo0O0Oo00O00OOooooo0000));
                }
            }
            if (jSONObject.has(C0013.m171(f0short, 1216, 14, 2235))) {
                this.f1464O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo = jSONObject.getBoolean(C0017.m697(f0short, 1230, 14, 1798));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0016.m627(f0short, 1244, 4, 3018))) {
                    Hawk.put(C0016.m627(f0short, 1248, 4, 3230), Boolean.valueOf(this.f1464O00000oO00OOooo000ooOOoOoOO0Oo0oOOOOoooo));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 1252, 19, 1096))) {
                this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O = jSONObject.getBoolean(C0013.m171(f0short, 1271, 19, 3017));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0013.m171(f0short, 1290, 4, 3259))) {
                    Hawk.put(C0017.m697(f0short, 1294, 4, 1692), Boolean.valueOf(this.O00000oOOOoo00o0OOoooOo0O0o0o0o0oO00oO0O));
                }
            }
            if (jSONObject.has(C0014.m239(f0short, 1298, 20, 3177))) {
                this.f1465O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O = jSONObject.getBoolean(C0016.m627(f0short, 1318, 20, 1617));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 1338, 4, 1658))) {
                    Hawk.put(C0014.m239(f0short, 1342, 4, 649), Boolean.valueOf(this.f1465O00000oOOOooooo0ooO0O0OO0o00o0OooOOOo00O));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 1346, 16, 2917))) {
                this.f1466O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0 = jSONObject.getBoolean(C0016.m627(f0short, 1362, 16, 1380));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 1378, 4, 3246))) {
                    Hawk.put(C0017.m697(f0short, 1382, 4, 2200), Boolean.valueOf(this.f1466O00000oo000ooOo0oO0ooOo000oo0Oo0o00000O0));
                }
            }
            if (jSONObject.has(C0014.m239(f0short, 1386, 18, 440))) {
                this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO = jSONObject.getBoolean(C0016.m627(f0short, 1404, 18, PlaybackException.ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 1422, 4, 2692))) {
                    Hawk.put(C0016.m627(f0short, 1426, 4, 1564), Boolean.valueOf(this.O00000oo0O0Oo0OO0oOoOoOOOOoOOoo0oOoOOOoO));
                }
            }
            if (jSONObject.has(C0017.m697(f0short, 1430, 10, 1273))) {
                this.f1467O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o = jSONObject.getBoolean(C0013.m171(f0short, 1440, 10, 632));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 1450, 4, 1372))) {
                    Hawk.put(C0014.m239(f0short, 1454, 4, 800), Boolean.valueOf(this.f1467O0000O000O000oo0Ooo0oOOOO0OOooOoO0OooO0o));
                }
            }
            if (jSONObject.has(C0013.m171(f0short, 1458, 10, 2049))) {
                this.f1468O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0 = jSONObject.getBoolean(C0016.m627(f0short, 1468, 10, 1270));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0013.m171(f0short, 1478, 4, 2578))) {
                    Hawk.put(C0017.m697(f0short, 1482, 4, 1426), Boolean.valueOf(this.f1468O0000O000OOOoo0o00O0000O00OoOo0000ooOOo0));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 1486, 10, 1243))) {
                this.f1469O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000 = jSONObject.getBoolean(C0013.m171(f0short, 1496, 10, 344));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0017.m697(f0short, 1506, 4, 333))) {
                    Hawk.put(C0013.m171(f0short, 1510, 4, 958), Boolean.valueOf(this.f1469O0000O00o00ooooOOoOo0oOo00o0o0o00oO0o000));
                }
            }
            if (jSONObject.has(C0017.m697(f0short, 1514, 9, 1333))) {
                this.f1470O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00 = jSONObject.getBoolean(C0014.m239(f0short, 1523, 9, 1301));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 1532, 5, 1620))) {
                    Hawk.put(C0014.m239(f0short, 1537, 5, 1408), Boolean.valueOf(this.f1470O0000O00oO00O00OoOoOOoOo000o0oOOOoooOO00));
                }
            }
            if (jSONObject.has(C0017.m697(f0short, 1542, 10, 2201))) {
                this.f1471O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o = jSONObject.getBoolean(C0017.m697(f0short, 1552, 10, 2989));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0017.m697(f0short, 1562, 4, 1120))) {
                    Hawk.put(C0013.m171(f0short, 1566, 4, TbsListener.ErrorCode.INFO_CORE_CHECK_VALIDITY_FALSE), Boolean.valueOf(this.f1471O0000O0O0Ooo0O0ooOo0oOOOO000o0O0OOo0Oo0o));
                }
            }
            if (jSONObject.has(C0013.m171(f0short, 1570, 11, 2214))) {
                this.f1473O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o = jSONObject.getBoolean(C0017.m697(f0short, 1581, 11, 1834));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0017.m697(f0short, 1592, 4, 2065))) {
                    Hawk.put(C0013.m171(f0short, 1596, 4, 1397), Boolean.valueOf(this.f1473O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 1600, 14, 1693))) {
                this.f1475O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o = jSONObject.getBoolean(C0016.m627(f0short, 1614, 14, 1915));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 1628, 4, 2953))) {
                    Hawk.put(C0013.m171(f0short, 1632, 4, 2438), Boolean.valueOf(this.f1475O0000O0o00oO0oO0OOo0oOOOO0oOO0ooo00o000o));
                }
            }
            if (jSONObject.has(strM1710)) {
                String string = jSONObject.getString(strM1710);
                if (!TextUtils.isEmpty(string)) {
                    this.f1494O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = string;
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 1636, 19, 2270))) {
                long j = jSONObject.getLong(C0013.m171(f0short, 1655, 19, 636));
                if (j > -1) {
                    this.f1495O0000Oo00O0OOOOoOo0Oo00ooO0OOOoO00OoO0oo = j;
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 1674, 13, 2149))) {
                this.f1496O0000Oo0O0OoO0OOo00OOooOooO000OOOo00o000 = jSONObject.getLong(C0014.m239(f0short, 1687, 13, 2556));
            }
            if (jSONObject.has(C0013.m171(f0short, 1700, 23, 1542)) && (i = jSONObject.getInt(C0013.m171(f0short, 1723, 23, 649))) > -1) {
                this.f1497O0000Oo0OoOOOOO00oooOO00o00O0o0000oOo0o0 = i;
            }
            if (jSONObject.has(C0013.m171(f0short, 1746, 19, 3030))) {
                long j2 = jSONObject.getLong(C0013.m171(f0short, 1765, 19, 1424));
                if (j2 > -1) {
                    this.f1498O0000Oo0o000OO0O0oOo0O0oO00OOOO0OoOOoOo0 = j2;
                }
            }
            if (jSONObject.has(C0017.m697(f0short, 1784, 8, 783))) {
                this.f1499O0000Oo0o0O0O0OoOooo0oO0oo0Oooo00O0oOOOo = jSONObject.getString(C0016.m627(f0short, 1792, 8, 3132));
            }
            if (jSONObject.has(C0016.m627(f0short, 1800, 9, 2128))) {
                this.f1500O0000OoO000Oo0ooO00Ooo0O00OOoO0oO0O0Oooo = jSONObject.getString(C0013.m171(f0short, 1809, 9, 1119));
            }
            if (jSONObject.has(C0016.m627(f0short, 1818, 13, 872))) {
                this.f1501O0000OoO00ooooo0ooO0o0o00000OO0O0OOOO0OO = jSONObject.getBoolean(C0017.m697(f0short, 1831, 13, TypedValues.MotionType.TYPE_DRAW_PATH));
            }
            if (jSONObject.has(C0014.m239(f0short, 1844, 14, 2784))) {
                this.O0000OoOO0oO0o00OOOOoo0OooOo0ooOOoo0O0oo = jSONObject.getString(C0017.m697(f0short, 1858, 14, 1540));
            }
            if (jSONObject.has(C0013.m171(f0short, 1872, 16, TbsListener.ErrorCode.STATIC_TBS_INSTALL_ROM_NOT_ENOUGH))) {
                this.f1502O0000OoOOOoo0O0oo0OO0oo00oo0OOoo0OOoo0OO = jSONObject.getString(C0014.m239(f0short, 1888, 16, 2495));
            }
            if (jSONObject.has(C0016.m627(f0short, 1904, 19, 1006))) {
                this.f1503O0000OoOo00O0OO0o00OO0ooOOo0ooo0O0ooooOo = jSONObject.getLong(C0014.m239(f0short, 1923, 19, TbsListener.ErrorCode.INFO_SDKINIT_IS_SYS_FORCED));
            }
            if (jSONObject.has(C0014.m239(f0short, 1942, 15, 685))) {
                this.f1504O0000OoOoo00oOooooo0OoOoO0o0oOoO00o0Oo0o = jSONObject.getString(C0016.m627(f0short, 1957, 15, 1321));
            }
            if (jSONObject.has(C0016.m627(f0short, 1972, 16, 1167))) {
                this.f1505O0000Ooo0Oo0ooOOOO0OoooOO000OoOOO0oOO0oO = jSONObject.getInt(C0014.m239(f0short, 1988, 16, 3110));
            }
            if (jSONObject.has(C0016.m627(f0short, PlaybackException.ERROR_CODE_IO_BAD_HTTP_STATUS, 23, 1620))) {
                this.f1506O0000Ooo0o00000O000OOoO00Oo0o0o0OooO0oOO = jSONObject.getString(C0014.m239(f0short, 2027, 23, 2034));
            }
            if (jSONObject.has(C0014.m239(f0short, 2050, 21, 3133))) {
                this.f1516O0000o0O0OOoooOOOo0oOoOOO0oOO0O0oO0o000o = jSONObject.getString(C0017.m697(f0short, 2071, 21, 2019));
            }
            if (jSONObject.has(C0014.m239(f0short, 2092, 7, 2645))) {
                this.f1507O0000OooO000O0OO0OO0O0oO00OoOOo0Oo0O000O = jSONObject.getString(C0014.m239(f0short, 2099, 7, 2550));
            }
            if (jSONObject.has(C0013.m171(f0short, 2106, 9, 1429))) {
                this.f1508O0000OooO00Ooo00ooOoOO0O000o0oOo0o0o0OoO = jSONObject.getString(C0017.m697(f0short, 2115, 9, 1228));
            }
            if (jSONObject.has(C0017.m697(f0short, 2124, 11, 2742))) {
                this.f1472O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000 = jSONObject.getBoolean(C0014.m239(f0short, 2135, 11, 2221));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 2146, 4, 514))) {
                    Hawk.put(C0017.m697(f0short, 2150, 4, 2916), Boolean.valueOf(this.f1472O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 2154, 20, 551))) {
                this.f1474O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0 = jSONObject.getBoolean(C0017.m697(f0short, 2174, 20, 1309));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0017.m697(f0short, 2194, 4, 2708))) {
                    Hawk.put(C0017.m697(f0short, 2198, 4, 2651), Boolean.valueOf(this.f1474O0000O0o000O0OOOOo0OO00O00ooo00o0OO00oO0));
                }
            }
            if (jSONObject.has(C0017.m697(f0short, 2202, 13, 2398))) {
                this.f1476O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo = jSONObject.getBoolean(C0016.m627(f0short, 2215, 13, 432));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0013.m171(f0short, 2228, 4, 373))) {
                    Hawk.put(C0017.m697(f0short, 2232, 4, 1454), Boolean.valueOf(this.f1476O0000O0oO0OooOo0oooooooOO0Oo0oo0oOooOOOo));
                }
            }
            if (jSONObject.has(C0014.m239(f0short, 2236, 14, 2507))) {
                this.f1478O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0 = jSONObject.getBoolean(C0016.m627(f0short, 2250, 14, 2417));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0013.m171(f0short, 2264, 4, 981))) {
                    Hawk.put(C0013.m171(f0short, 2268, 4, 2826), Boolean.valueOf(this.f1478O0000O0oOoO0oOoO0oO0oOo0000OO00oO00Oo0O0));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 2272, 12, 816))) {
                this.f1477O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o = jSONObject.getBoolean(C0013.m171(f0short, 2284, 12, 2730));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 2296, 4, 736))) {
                    Hawk.put(C0016.m627(f0short, 2300, 4, 1485), Boolean.valueOf(this.f1477O0000O0oOo0OOOoOoO0oOOOoO000OOOOOooo0O0o));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 2304, 17, 1505))) {
                this.f1481O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo = jSONObject.getBoolean(C0013.m171(f0short, 2321, 17, 3010));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0016.m627(f0short, 2338, 4, 3086))) {
                    Hawk.put(C0013.m171(f0short, 2342, 4, 2209), Boolean.valueOf(this.f1481O0000O0ooOo0oo0o0OO0ooO00O0OooOoo000ooOo));
                }
            }
            if (jSONObject.has(C0017.m697(f0short, 2346, 16, 1242))) {
                this.f1482O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00 = jSONObject.getBoolean(C0016.m627(f0short, 2362, 16, 1239));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0016.m627(f0short, 2378, 4, 2793))) {
                    Hawk.put(C0017.m697(f0short, 2382, 4, 1106), Boolean.valueOf(this.f1482O0000OO00o0o0O0oOo0ooo00oOo0oO00OO00Oo00));
                }
            }
            if (jSONObject.has(C0013.m171(f0short, 2386, 16, 1202))) {
                this.f1479O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0 = jSONObject.getBoolean(C0014.m239(f0short, 2402, 16, 2290));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0016.m627(f0short, 2418, 4, 920))) {
                    Hawk.put(C0013.m171(f0short, 2422, 4, 2099), Boolean.valueOf(this.f1479O0000O0oOoo000OooOOOO00oOoooOO00oOooooo0));
                }
            }
            if (jSONObject.has(C0014.m239(f0short, 2426, 15, 1162))) {
                this.f1480O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO = jSONObject.getBoolean(C0013.m171(f0short, 2441, 15, 1735));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0014.m239(f0short, 2456, 4, 2841))) {
                    Hawk.put(C0016.m627(f0short, 2460, 4, 1552), Boolean.valueOf(this.f1480O0000O0oo0o0oo0O0000O0oOo0o0O00OO0o0O0OO));
                }
            }
            if (jSONObject.has(C0016.m627(f0short, 2464, 18, 434))) {
                this.f1486O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0 = jSONObject.getBoolean(C0013.m171(f0short, 2482, 18, 1049));
                if (O0000000Oo0o0O00ooOooooooO0000Oo0oO0O0oO(C0013.m171(f0short, 2500, 6, 3245))) {
                    Hawk.put(C0013.m171(f0short, 2506, 6, 482), Boolean.valueOf(this.f1486O0000OOO0oooO0OOo0oo00Ooo0ooOooo00ooooO0));
                }
            }
            if (jSONObject.has(C0014.m239(f0short, 2512, 9, 1943))) {
                O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o(jSONObject.getString(C0017.m697(f0short, 2521, 9, 2995)), C0017.m697(f0short, 2530, 13, 998));
            }
            if (jSONObject.has(C0016.m627(f0short, 2543, 8, 1777))) {
                O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o(jSONObject.getString(C0014.m239(f0short, 2551, 8, 2361)), C0013.m171(f0short, 2559, 13, TbsListener.ErrorCode.STATIC_TBS_INSTALL_API_LEVEL_MISMATCH));
            }
            if (jSONObject.has(C0017.m697(f0short, 2572, 12, 1065))) {
                O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o(jSONObject.getString(C0017.m697(f0short, 2584, 12, 2672)), C0017.m697(f0short, 2596, 17, 2740));
            }
            if (jSONObject.has(C0013.m171(f0short, 2613, 11, 2405))) {
                O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o(jSONObject.getString(C0017.m697(f0short, 2624, 11, PlaybackException.ERROR_CODE_PARSING_MANIFEST_MALFORMED)), C0016.m627(f0short, 2635, 12, 964));
            }
            if (jSONObject.has(C0013.m171(f0short, 2647, 10, 1571))) {
                O0000O0OoooOO0Oo0oO0oo0O00Oo0oooOOoOOO0o(jSONObject.getString(C0013.m171(f0short, 2657, 10, 610)), C0014.m239(f0short, 2667, 14, 2489));
            }
            if (jSONObject.has(C0017.m697(f0short, 2681, 21, 521))) {
                O0000O0OOoo00o0Oo0ooOOo0o0oOooooOOO00000(jSONObject.getString(C0016.m627(f0short, 2702, 21, 1401)));
            }
            if (jSONObject.has(strM1710)) {
                this.f1494O0000Oo00O0OOOO00oo000oOO0oOO000oO00OOoo = jSONObject.getString(strM1710);
            }
            if (jSONObject.has(C0016.m627(f0short, 2723, 28, 2768))) {
                this.f1509O0000OooOO0O0ooo00Ooo0O00O0o0000o00O0oOO = jSONObject.getString(C0016.m627(f0short, 2751, 28, TbsMediaPlayer.TbsMediaPlayerListener.MEDIA_INFO_NO_VIDEO_DATA));
            }
            if (jSONObject.has(C0013.m171(f0short, 2779, 11, 2256))) {
                String[] strArrSplit = jSONObject.getString(C0013.m171(f0short, 2790, 11, 3164)).split(C0014.m239(f0short, 2801, 1, 1527));
                this.f1510O0000o000O000oo00Oo0O0OOooOoOOo0OoOoooOo = Float.parseFloat(strArrSplit[0]);
                this.f1511O0000o000OO0OoOo0o00oO0OOo0O00o000000OOo = Float.parseFloat(strArrSplit[1]);
                this.f1512O0000o00O0o0O0o0o00o0ooOo0O0Oo0O0OOoO0OO = Float.parseFloat(strArrSplit[2]);
                this.f1513O0000o00O0oO0OooOo0ooo00o0O00o0oo0oOoOOO = Float.parseFloat(strArrSplit[3]);
                this.f1514O0000o00o000O0ooo0oOooO00o0ooO000Oo0ooOo = Float.parseFloat(strArrSplit[4]);
                this.f1515O0000o00oO0oOo0OoOo0O0OO00Ooo00Oo0O0oO0O = Float.parseFloat(strArrSplit[5]);
            }
        } catch (ArrayIndexOutOfBoundsException | NumberFormatException | JSONException e) {
            O00000O00oOOo000000OOOo00OOOo0OooOO00OO0.O000000ooO00OO0OoOO0OO0o00000oo000oo0oO0(C0017.m697(f0short, 2802, 8, 1198) + e.getMessage());
            e.printStackTrace();
        }
    }
}
