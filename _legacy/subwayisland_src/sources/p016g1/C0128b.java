package p016g1;

import C.AbstractC0026n;
import android.content.SharedPreferences;
import de.robv.android.xposed.XSharedPreferences;
import java.util.List;
import p000a.a;
import p025j1.l;
import p028k1.m;
import w1.i;

/* JADX INFO: renamed from: g1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0128b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f2601a = m.Y("com.baidu.BaiduMap", "com.autonavi.minimap", "com.tencent.map");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f2602b = true;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile boolean f2603c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f2604d = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile boolean f2605e = true;
    public static volatile boolean f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile boolean f2606g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile boolean f2607h = true;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f2608i = true;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile boolean f2609j = true;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile boolean f2610k = true;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static volatile long f2611l;

    public static void a(SharedPreferences sharedPreferences) {
        f2602b = sharedPreferences.getBoolean("enabled", true);
        f2603c = true;
        f2604d = true;
        f2605e = true;
        f = true;
        f2606g = true;
        f2607h = true;
        f2608i = true;
        f2609j = true;
        f2610k = true;
        boolean z2 = I.f2592a;
        I.f2592a = sharedPreferences.getBoolean("verbose", true);
    }

    public static String b(String str) {
        i.e(str, "pkg");
        switch (str.hashCode()) {
            case -103524794:
                return !str.equals("com.tencent.map") ? str : "腾讯地图";
            case 744792033:
                return !str.equals("com.baidu.BaiduMap") ? str : "百度地图";
            case 1254578009:
                return !str.equals("com.autonavi.minimap") ? str : "高德地图";
            case 1698344559:
                return !str.equals("com.android.systemui") ? str : "系统界面";
            default:
                return str;
        }
    }

    public static boolean c(String str) {
        return str != null && f2601a.contains(str);
    }

    public static void d(boolean z2) {
        Object objK;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z2 || jCurrentTimeMillis - f2611l >= 5000) {
            f2611l = jCurrentTimeMillis;
            try {
                XSharedPreferences xSharedPreferences = new XSharedPreferences("com.subwayisland", "subway_island");
                try {
                    xSharedPreferences.makeWorldReadable();
                } catch (Throwable th) {
                    a.k(th);
                }
                xSharedPreferences.reload();
                a(xSharedPreferences);
                boolean z3 = I.f2592a;
                I.a("CFG-01", "loaded|enabled=" + f2602b + "|enrich=" + f2603c + "|inApp=" + f2604d);
                objK = l.f3281a;
            } catch (Throwable th2) {
                objK = a.k(th2);
            }
            Throwable thA = p025j1.i.a(objK);
            if (thA != null) {
                boolean z4 = I.f2592a;
                AbstractC0026n.n("defaults|", thA.getMessage(), "CFG-02");
            }
        }
    }
}
