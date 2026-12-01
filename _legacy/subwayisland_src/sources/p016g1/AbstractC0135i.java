package p016g1;

import C.AbstractC0026n;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.subwayisland.R;
import com.subwayisland.map.b;
import java.util.ArrayList;
import java.util.List;
import p000a.a;
import p002a1.g;
import p004b0.c;
import p025j1.h;
import p025j1.l;
import p028k1.m;
import w1.i;

/* JADX INFO: renamed from: g1.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0135i {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static g f2629b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static long f2631d;
    public static volatile boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static p f2633g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static int f2634h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static int f2635i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static Context f2636j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Handler f2628a = new Handler(Looper.getMainLooper());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static String f2630c = "";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f2632e = "";

    public static void a(String str, Context context) {
        Object objK;
        if (context == null) {
            return;
        }
        g gVar = f2629b;
        if (gVar != null) {
            f2628a.removeCallbacks(gVar);
        }
        f2629b = null;
        s.f2696b = null;
        s.f2697c = "";
        s.f = -1;
        s.f2700g = false;
        s.f2695a.removeCallbacks(s.f2701h);
        f2633g = null;
        f2634h = 0;
        f2635i = 0;
        if (f) {
            f = false;
            f2630c = "";
            try {
                Object systemService = context.getSystemService("notification");
                i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
                ((NotificationManager) systemService).cancel(20011);
                boolean z2 = I.f2592a;
                I.d("LIVE-03", "cancel|reason=" + str + "|last=" + f2632e);
                objK = l.f3281a;
            } catch (Throwable th) {
                objK = a.k(th);
            }
            Throwable thA = p025j1.i.a(objK);
            if (thA != null) {
                boolean z3 = I.f2592a;
                AbstractC0026n.n("cancel|fail|", thA.getMessage(), "LIVE-04");
            }
        }
    }

    public static void b(Context context) {
        Object objK;
        i.e(context, "ctx");
        try {
            Object systemService = context.getSystemService("notification");
            i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            if (notificationManager.getNotificationChannel("subway_island_live") == null) {
                NotificationChannel notificationChannel = new NotificationChannel("subway_island_live", "地铁岛行程", 3);
                notificationChannel.setDescription("地铁 / 公交导航时显示此刻站点与进度");
                notificationChannel.setShowBadge(false);
                notificationChannel.enableVibration(false);
                notificationChannel.setSound(null, null);
                notificationManager.createNotificationChannel(notificationChannel);
            }
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            AbstractC0026n.n("channel|fail|", thA.getMessage(), "LIVE-05");
        }
    }

    /* JADX WARN: Code duplicated, block: B:63:0x013d  */
    /* JADX WARN: Code duplicated, block: B:71:0x0151  */
    /* JADX WARN: Code duplicated, block: B:74:0x015f  */
    /* JADX WARN: Code duplicated, block: B:80:? A[RETURN, SYNTHETIC] */
    public static void c(Context context, p pVar) {
        int iS;
        Integer num;
        Integer num2;
        int iIntValue;
        int iS2;
        Object objK;
        Throwable thA;
        List list = C0128b.f2601a;
        if (C0128b.f2602b && C0128b.f2608i) {
            if (pVar.f2688r || !pVar.g()) {
                a("state_end", context);
                return;
            }
            if (!f) {
                List list2 = B.f2567a;
                B.b(context);
            }
            String strK0 = p028k1.l.k0(m.Y(pVar.f2672a, pVar.f2673b, pVar.f2674c, pVar.f2675d, pVar.f2676e, pVar.f, pVar.f2677g, pVar.f2681k, pVar.f2682l, Integer.valueOf(pVar.f2691u.size()), pVar.f2692v, pVar.f2683m, pVar.f2684n, pVar.f2679i, pVar.f2685o, pVar.f2686p, pVar.f2687q), "|", null, null, null, 62);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (strK0.equals(f2630c) && f) {
                f2631d = jCurrentTimeMillis;
                e(context);
                return;
            }
            if (jCurrentTimeMillis - f2631d < 1200) {
                return;
            }
            f2631d = jCurrentTimeMillis;
            f2630c = strK0;
            f2632e = pVar.f2672a;
            f2633g = pVar;
            f2636j = context.getApplicationContext();
            Integer num3 = pVar.f2679i;
            if (num3 != null) {
                iS = num3.intValue();
            } else {
                Integer numValueOf = pVar.f2678h;
                if (numValueOf == null) {
                    int size = pVar.f2691u.size();
                    numValueOf = size >= 2 ? Integer.valueOf(size) : null;
                }
                if (numValueOf == null || numValueOf.intValue() <= 1 || (num2 = pVar.f2692v) == null) {
                    iS = (numValueOf == null || numValueOf.intValue() <= 1 || (num = pVar.f2676e) == null) ? 0 : c.s(((numValueOf.intValue() - num.intValue()) * 100) / numValueOf.intValue(), 0, 99);
                } else {
                    iS = c.s((num2.intValue() * 100) / (numValueOf.intValue() - 1), 0, 99);
                }
            }
            f2634h = iS;
            Integer num4 = pVar.f2678h;
            try {
                if (num4 != null) {
                    iIntValue = num4.intValue();
                } else {
                    int size2 = pVar.f2691u.size();
                    Integer numValueOf2 = Integer.valueOf(size2);
                    if (size2 < 2) {
                        numValueOf2 = null;
                    }
                    if (numValueOf2 == null) {
                        Integer num5 = pVar.f2676e;
                        Integer numValueOf3 = num5 != null ? Integer.valueOf(num5.intValue() + 1) : null;
                        if (numValueOf3 != null) {
                            iIntValue = numValueOf3.intValue();
                        } else {
                            iS2 = 0;
                        }
                        f2635i = iS2;
                        d(context, pVar, false);
                        objK = l.f3281a;
                        if (!(objK instanceof h)) {
                            f = true;
                            e(context);
                        }
                        thA = p025j1.i.a(objK);
                        if (thA != null) {
                            boolean z2 = I.f2592a;
                            I.b("LIVE-02", "post|fail|".concat(thA.getClass().getSimpleName()), thA);
                        }
                    }
                    iIntValue = numValueOf2.intValue();
                }
                d(context, pVar, false);
                objK = l.f3281a;
            } catch (Throwable th) {
                objK = a.k(th);
            }
            if (iIntValue > 1) {
                iS2 = c.s((int) (100.0f / iIntValue), 2, 25);
            } else {
                iS2 = 0;
            }
            f2635i = iS2;
            if (!(objK instanceof h)) {
                f = true;
                e(context);
            }
            thA = p025j1.i.a(objK);
            if (thA != null) {
                boolean z3 = I.f2592a;
                I.b("LIVE-02", "post|fail|".concat(thA.getClass().getSimpleName()), thA);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f A[PHI: r0
  0x005f: PHI (r0v40 android.content.Intent) = (r0v10 android.content.Intent), (r0v15 android.content.Intent) binds: [B:15:0x0042, B:24:0x005b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:33:0x0075  */
    /* JADX WARN: Code duplicated, block: B:51:0x00f6  */
    public static void d(Context context, p pVar, boolean z2) {
        Object objK;
        Object objK2;
        PendingIntent pendingIntent;
        String str;
        String strConcat;
        Integer num;
        Integer num2;
        Integer num3;
        long jIntValue;
        Object objK3;
        b(context);
        D d2 = D.f2571a;
        D.a(context);
        Object systemService = context.getSystemService("notification");
        i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
        NotificationManager notificationManager = (NotificationManager) systemService;
        String str2 = pVar.f2672a;
        H h2 = H.f2591e;
        H h3 = pVar.f2680j;
        int i2 = h3 == h2 ? R.drawable.ic_bus_glyph : R.drawable.ic_subway_glyph;
        try {
            objK = context.getPackageManager().getLaunchIntentForPackage(str2);
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        Intent intent = (Intent) objK;
        if (intent == null) {
            try {
                objK2 = context.getPackageManager().getLaunchIntentForPackage("com.subwayisland");
            } catch (Throwable th2) {
                objK2 = a.k(th2);
            }
            if (objK2 instanceof h) {
                objK2 = null;
            }
            intent = (Intent) objK2;
            if (intent == null) {
                pendingIntent = null;
            } else {
                intent.addFlags(268435456);
                try {
                    objK3 = PendingIntent.getActivity(context, 1, intent, 201326592);
                } catch (Throwable th3) {
                    objK3 = a.k(th3);
                }
                if (objK3 instanceof h) {
                    objK3 = null;
                }
                pendingIntent = (PendingIntent) objK3;
            }
        } else {
            intent.addFlags(268435456);
            objK3 = PendingIntent.getActivity(context, 1, intent, 201326592);
            if (objK3 instanceof h) {
                objK3 = null;
            }
            pendingIntent = (PendingIntent) objK3;
        }
        Notification.Builder contentTitle = new Notification.Builder(context, "subway_island_live").setSmallIcon(i2).setContentTitle(pVar.f());
        ArrayList arrayList = new ArrayList(4);
        String str3 = pVar.f2675d;
        if (str3 != null) {
            arrayList.add("开往".concat(str3));
        }
        Integer num4 = pVar.f2676e;
        Integer num5 = pVar.f2678h;
        if (num4 != null && num5 != null) {
            str = num4 + "/" + num5 + " 站";
        } else if (num4 != null) {
            str = "剩" + num4 + "站";
        } else {
            str = null;
        }
        if (str != null) {
            arrayList.add(str);
        }
        Integer num6 = pVar.f;
        if (num6 != null) {
            strConcat = num6.intValue() + "分";
            if (strConcat == null) {
                strConcat = pVar.f2677g;
            }
        } else {
            strConcat = pVar.f2677g;
        }
        if (strConcat != null) {
            if (strConcat.endsWith("分")) {
                strConcat = "约".concat(strConcat);
            }
            arrayList.add(strConcat);
        }
        String strI = pVar.i();
        String str4 = pVar.f2681k;
        if (strI == null) {
            strI = str4 != null ? "换乘".concat(str4) : null;
        }
        if (strI != null) {
            arrayList.add(strI);
        }
        if (arrayList.isEmpty()) {
            arrayList.add("导航中");
        }
        Notification.Builder visibility = contentTitle.setContentText(p028k1.l.k0(arrayList, " · ", null, null, null, 62)).setContentIntent(pendingIntent).setOngoing(true).setOnlyAlertOnce(true).setShowWhen(false).setCategory("navigation").setVisibility(1);
        Bundle bundle = new Bundle();
        bundle.putBoolean("subwayisland.selftest", true);
        bundle.putBoolean("subwayisland.live", true);
        bundle.putString("subwayisland.srcPkg", str2);
        bundle.putString("subwayisland.mode", h3.name());
        String str5 = pVar.f2673b;
        bundle.putString("subwayisland.line", str5);
        String str6 = pVar.f2674c;
        bundle.putString("subwayisland.next", str6);
        bundle.putString("subwayisland.dest", str3);
        bundle.putInt("subwayisland.remain", num4 != null ? num4.intValue() : -1);
        bundle.putInt("subwayisland.eta", num6 != null ? num6.intValue() : -1);
        bundle.putInt("subwayisland.total", num5 != null ? num5.intValue() : -1);
        bundle.putString("subwayisland.transferLine", str4);
        bundle.putString("subwayisland.transferStation", pVar.f2682l);
        Integer num7 = pVar.f2683m;
        bundle.putInt("subwayisland.walkMeters", num7 != null ? num7.intValue() : -1);
        Integer num8 = pVar.f2684n;
        bundle.putInt("subwayisland.walkMinutes", num8 != null ? num8.intValue() : -1);
        List list = pVar.f2691u;
        bundle.putStringArrayList("subwayisland.stations", new ArrayList<>(list));
        Integer num9 = pVar.f2692v;
        bundle.putInt("subwayisland.index", num9 != null ? num9.intValue() : -1);
        Integer num10 = pVar.f2679i;
        bundle.putInt("subwayisland.pct", num10 != null ? num10.intValue() : -1);
        bundle.putString("subwayisland.walkTo", pVar.f2685o);
        bundle.putString("subwayisland.exitPort", pVar.f2686p);
        Integer num11 = pVar.f2687q;
        bundle.putInt("subwayisland.waitMin", num11 != null ? num11.intValue() : -1);
        Notification notificationBuild = visibility.addExtras(bundle).build();
        i.d(notificationBuild, "build(...)");
        C0132f c0132f = C0132f.f2619a;
        int iB = AbstractC0127a.b(notificationBuild, pVar, C0132f.a(null), "live", context);
        notificationManager.notify(20011, notificationBuild);
        Handler handler = s.f2695a;
        b bVar = new b(4);
        String strB = pVar.b();
        if (strB == null) {
            strB = "-";
        }
        String str7 = num9 != null ? (String) p028k1.l.i0(num9.intValue() + 1, list) : null;
        if (str7 == null) {
            str7 = str6 == null ? "-" : str6;
        }
        String str8 = (str5 != null ? str5 : "-") + "|" + strB + "→" + str7;
        if (i.a(str8, s.f2697c)) {
            num = num9;
        } else {
            s.f2697c = str8;
            s.f2698d = SystemClock.elapsedRealtime();
            if (num4 == null || num4.intValue() <= 0) {
                num2 = null;
            }
            if (num6 == null || num6.intValue() <= 0) {
                num2 = num4;
                num2 = num4;
                num3 = null;
            } else {
                num2 = num4;
                num3 = num6;
            }
            if (num3 == null || num2 == null) {
                num = num9;
                if (num3 != null) {
                    jIntValue = ((long) num3.intValue()) * 60000;
                } else {
                    jIntValue = num2 != null ? ((long) num2.intValue()) * 90000 : 120000L;
                }
            } else {
                num = num9;
                jIntValue = (((long) num3.intValue()) * 60000) / ((long) num2.intValue());
            }
            s.f2699e = c.t(jIntValue, 40000L, 300000L);
            s.f = -1;
            boolean z3 = I.f2592a;
            I.a("TICK-01", "seg|new|" + str8 + "|dur=" + (s.f2699e / ((long) 1000)) + "s");
        }
        s.f2696b = bVar;
        if (!s.f2700g) {
            s.f2700g = true;
            s.f2695a.postDelayed(s.f2701h, 2000L);
        }
        if (z2) {
            return;
        }
        boolean z4 = I.f2592a;
        int size = list.size();
        StringBuilder sbI = AbstractC0026n.i("post|ok|pkg=", str2, "|line=", str5, "|next=");
        sbI.append(str6);
        sbI.append("|remain=");
        sbI.append(num4);
        sbI.append("|stations=");
        sbI.append(size);
        sbI.append("|idx=");
        Integer num12 = num;
        sbI.append(num12);
        sbI.append("|pct=");
        sbI.append(num10);
        sbI.append("|bytes=");
        sbI.append(iB);
        sbI.append("|src=");
        sbI.append(pVar.f2690t);
        I.d("LIVE-01", sbI.toString());
        D d3 = D.f2571a;
        int size2 = list.size();
        StringBuilder sbI2 = AbstractC0026n.i("pkg=", str2, "|line=", str5, "|next=");
        sbI2.append(str6);
        sbI2.append("|remain=");
        sbI2.append(num4);
        sbI2.append("|stations=");
        sbI2.append(size2);
        sbI2.append("|idx=");
        sbI2.append(num12);
        sbI2.append("|pct=");
        sbI2.append(num10);
        sbI2.append("|bytes=");
        sbI2.append(iB);
        sbI2.append("|by=self");
        D.f("live_island", sbI2.toString());
    }

    public static void e(Context context) {
        g gVar = f2629b;
        Handler handler = f2628a;
        if (gVar != null) {
            handler.removeCallbacks(gVar);
        }
        g gVar2 = new g(context, 2);
        f2629b = gVar2;
        handler.postDelayed(gVar2, 155000L);
    }
}
