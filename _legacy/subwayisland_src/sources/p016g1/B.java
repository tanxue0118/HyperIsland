package p016g1;

import android.app.Notification;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import com.subwayisland.R;
import com.subwayisland.ui.MainActivity;
import java.util.ArrayList;
import java.util.List;
import p000a.a;
import p025j1.h;
import p028k1.m;
import p028k1.t;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f2567a = m.Y("人民广场", "黄陂南路", "陕西南路", "常熟路", "衡山路", "徐家汇", "上海体育馆", "莘庄");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f2568b = m.Y("人民广场", "南京东路", "中山北路", "四川北路", "外滩");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Handler f2569c = new Handler(Looper.getMainLooper());

    public static Notification a(MainActivity mainActivity, H h2, String str, String str2, String str3, int i2, int i3, int i4, String str4, String str5, List list, int i5, Integer num, Integer num2) {
        int i6 = h2 == H.f2591e ? R.drawable.ic_bus_glyph : R.drawable.ic_subway_glyph;
        PendingIntent activity = PendingIntent.getActivity(mainActivity, 0, new Intent("android.intent.action.VIEW", Uri.parse("subwayisland://selftest")).setClassName(mainActivity.getPackageName(), "com.subwayisland.ui.MainActivity"), 201326592);
        StringBuilder sb = new StringBuilder("开往");
        sb.append(str3);
        sb.append(" · ");
        sb.append(i5 + 1);
        sb.append("/");
        sb.append(i3);
        sb.append("站 · 剩");
        sb.append(i2);
        sb.append("站 · ");
        sb.append(i4);
        sb.append("分");
        if (str4 != null) {
            sb.append(" · 换乘");
            sb.append(str4);
        }
        if (num != null) {
            sb.append(" · 步行");
            sb.append(num.intValue());
            sb.append("米");
        }
        String string = sb.toString();
        i.d(string, "toString(...)");
        Notification.Builder visibility = new Notification.Builder(mainActivity, "subway_island_selftest").setSmallIcon(i6).setContentTitle(str + " · " + str2).setContentText(string).setContentIntent(activity).setOngoing(true).setOnlyAlertOnce(true).setTimeoutAfter(90000L).setCategory("navigation").setVisibility(1);
        Bundle bundle = new Bundle();
        bundle.putBoolean("subwayisland.selftest", true);
        bundle.putString("subwayisland.mode", h2.name());
        bundle.putString("subwayisland.line", str);
        bundle.putString("subwayisland.next", str2);
        bundle.putString("subwayisland.dest", str3);
        bundle.putInt("subwayisland.remain", i2);
        bundle.putInt("subwayisland.eta", i4);
        bundle.putInt("subwayisland.total", i3);
        bundle.putString("subwayisland.transferLine", str4);
        bundle.putString("subwayisland.transferStation", str5);
        bundle.putInt("subwayisland.walkMeters", num != null ? num.intValue() : -1);
        bundle.putInt("subwayisland.walkMinutes", num2 != null ? num2.intValue() : -1);
        bundle.putStringArrayList("subwayisland.stations", new ArrayList<>(list));
        bundle.putInt("subwayisland.index", i5);
        Notification notificationBuild = visibility.addExtras(bundle).build();
        i.d(notificationBuild, "build(...)");
        return notificationBuild;
    }

    public static void b(Context context) {
        i.e(context, "ctx");
        try {
            Object systemService = context.getSystemService("notification");
            i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            NotificationManager notificationManager = (NotificationManager) systemService;
            notificationManager.cancel(20001);
            notificationManager.cancel(20002);
            I.d("SELF-03", "cancel|ok");
        } catch (Throwable th) {
            a.k(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    public static p c(Notification notification) {
        String str;
        Object objK;
        List list;
        String string;
        Bundle bundle = notification.extras;
        if (bundle == null || !bundle.getBoolean("subwayisland.selftest", false)) {
            return null;
        }
        boolean z2 = bundle.getBoolean("subwayisland.live", false);
        if (!z2 || (string = bundle.getString("subwayisland.srcPkg")) == null) {
            str = "com.subwayisland";
        } else {
            List list2 = C0128b.f2601a;
            if (!C0128b.c(string)) {
                string = null;
            }
            if (string == null) {
                str = "com.subwayisland";
            } else {
                str = string;
            }
        }
        try {
            String string2 = bundle.getString("subwayisland.mode");
            if (string2 == null) {
                string2 = "";
            }
            objK = H.valueOf(string2);
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Object obj = H.f2590d;
        if (objK instanceof h) {
            objK = obj;
        }
        H h2 = (H) objK;
        String string3 = bundle.getString("subwayisland.line");
        String string4 = bundle.getString("subwayisland.next");
        String string5 = bundle.getString("subwayisland.dest");
        int i2 = bundle.getInt("subwayisland.remain", -1);
        Integer numValueOf = i2 >= 0 ? Integer.valueOf(i2) : null;
        int i3 = bundle.getInt("subwayisland.eta", -1);
        Integer numValueOf2 = i3 >= 0 ? Integer.valueOf(i3) : null;
        int i4 = bundle.getInt("subwayisland.total", -1);
        Integer numValueOf3 = i4 > 1 ? Integer.valueOf(i4) : null;
        String string6 = bundle.getString("subwayisland.transferLine");
        String string7 = bundle.getString("subwayisland.transferStation");
        int i5 = bundle.getInt("subwayisland.walkMeters", -1);
        Integer numValueOf4 = i5 > 0 ? Integer.valueOf(i5) : null;
        int i6 = bundle.getInt("subwayisland.walkMinutes", -1);
        Integer numValueOf5 = i6 > 0 ? Integer.valueOf(i6) : null;
        String str2 = z2 ? "live" : "selftest";
        ArrayList<String> stringArrayList = bundle.getStringArrayList("subwayisland.stations");
        if (stringArrayList != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : stringArrayList) {
                String str3 = (String) obj2;
                i.b(str3);
                if (!E1.i.o0(str3)) {
                    arrayList.add(obj2);
                }
            }
            list = arrayList;
        } else {
            list = t.f3712d;
        }
        int i7 = bundle.getInt("subwayisland.index", -1);
        Integer numValueOf6 = i7 >= 0 ? Integer.valueOf(i7) : null;
        int i8 = bundle.getInt("subwayisland.pct", -1);
        Integer numValueOf7 = i8 >= 0 ? Integer.valueOf(i8) : null;
        String string8 = bundle.getString("subwayisland.walkTo");
        String str4 = (string8 == null || E1.i.o0(string8)) ? null : string8;
        String string9 = bundle.getString("subwayisland.exitPort");
        String str5 = (string9 == null || E1.i.o0(string9)) ? null : string9;
        int i9 = bundle.getInt("subwayisland.waitMin", -1);
        return new p(str, string3, string4, string5, numValueOf, numValueOf2, null, numValueOf3, numValueOf7, h2, string6, string7, numValueOf4, numValueOf5, str4, str5, i9 > 0 ? Integer.valueOf(i9) : null, false, 0L, str2, list, numValueOf6, 393280);
    }
}
