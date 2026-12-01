package p016g1;

import android.app.AndroidAppHelper;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.RandomAccess;
import p000a.a;
import p025j1.h;
import p025j1.l;
import p028k1.t;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class n {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f2644b;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Map f2643a = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f2645c = new m();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r25v2, types: [java.util.List] */
    public static p a(Intent intent) {
        Object objK;
        Object objK2;
        String str;
        RandomAccess randomAccess;
        i.e(intent, "i");
        if (!i.a(intent.getAction(), "com.subwayisland.action.NAV_STATE")) {
            return null;
        }
        try {
            String stringExtra = intent.getStringExtra("pkg");
            if (stringExtra == null) {
                return null;
            }
            List list = C0128b.f2601a;
            if (!C0128b.c(stringExtra)) {
                return null;
            }
            String stringExtra2 = intent.getStringExtra("line");
            String str2 = (stringExtra2 == null || E1.i.o0(stringExtra2)) ? null : stringExtra2;
            String stringExtra3 = intent.getStringExtra("next");
            String str3 = (stringExtra3 == null || E1.i.o0(stringExtra3)) ? null : stringExtra3;
            String stringExtra4 = intent.getStringExtra("dest");
            String str4 = (stringExtra4 == null || E1.i.o0(stringExtra4)) ? null : stringExtra4;
            int intExtra = intent.getIntExtra("remain", -1);
            Integer numValueOf = Integer.valueOf(intExtra);
            if (intExtra < 0) {
                numValueOf = null;
            }
            int intExtra2 = intent.getIntExtra("etaMin", -1);
            Integer numValueOf2 = Integer.valueOf(intExtra2);
            if (intExtra2 < 0) {
                numValueOf2 = null;
            }
            String stringExtra5 = intent.getStringExtra("etaText");
            String str5 = (stringExtra5 == null || E1.i.o0(stringExtra5)) ? null : stringExtra5;
            int intExtra3 = intent.getIntExtra("total", -1);
            Integer numValueOf3 = Integer.valueOf(intExtra3);
            if (intExtra3 < 0) {
                numValueOf3 = null;
            }
            int intExtra4 = intent.getIntExtra("progress", -1);
            Integer numValueOf4 = Integer.valueOf(intExtra4);
            if (intExtra4 < 0) {
                numValueOf4 = null;
            }
            try {
                String stringExtra6 = intent.getStringExtra("mode");
                if (stringExtra6 == null) {
                    stringExtra6 = "";
                }
                objK2 = H.valueOf(stringExtra6);
            } catch (Throwable th) {
                objK2 = a.k(th);
            }
            Object obj = H.f2590d;
            if (objK2 instanceof h) {
                objK2 = obj;
            }
            H h2 = (H) objK2;
            String stringExtra7 = intent.getStringExtra("transferLine");
            String str6 = (stringExtra7 == null || E1.i.o0(stringExtra7)) ? null : stringExtra7;
            String stringExtra8 = intent.getStringExtra("transferStation");
            String str7 = (stringExtra8 == null || E1.i.o0(stringExtra8)) ? null : stringExtra8;
            int intExtra5 = intent.getIntExtra("walkMeters", -1);
            Integer numValueOf5 = Integer.valueOf(intExtra5);
            if (intExtra5 <= 0) {
                numValueOf5 = null;
            }
            int intExtra6 = intent.getIntExtra("walkMinutes", -1);
            Integer numValueOf6 = Integer.valueOf(intExtra6);
            if (intExtra6 <= 0) {
                numValueOf6 = null;
            }
            String stringExtra9 = intent.getStringExtra("walkTo");
            String str8 = (stringExtra9 == null || E1.i.o0(stringExtra9)) ? null : stringExtra9;
            String stringExtra10 = intent.getStringExtra("exitPort");
            String str9 = (stringExtra10 == null || E1.i.o0(stringExtra10)) ? null : stringExtra10;
            int intExtra7 = intent.getIntExtra("waitMin", -1);
            Integer numValueOf7 = Integer.valueOf(intExtra7);
            if (intExtra7 <= 0) {
                numValueOf7 = null;
            }
            boolean booleanExtra = intent.getBooleanExtra("terminal", false);
            long longExtra = intent.getLongExtra("at", System.currentTimeMillis());
            String str10 = "broadcast";
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("stations");
            if (stringArrayListExtra != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : stringArrayListExtra) {
                    String str11 = str10;
                    String str12 = (String) obj2;
                    i.b(str12);
                    if (!E1.i.o0(str12)) {
                        arrayList.add(obj2);
                    }
                    str10 = str11;
                }
                str = str10;
                randomAccess = arrayList;
            } else {
                str = "broadcast";
                randomAccess = t.f3712d;
            }
            int intExtra8 = intent.getIntExtra("index", -1);
            objK = new p(stringExtra, str2, str3, str4, numValueOf, numValueOf2, str5, numValueOf3, numValueOf4, h2, str6, str7, numValueOf5, numValueOf6, str8, str9, numValueOf7, booleanExtra, longExtra, str, randomAccess, intExtra8 >= 0 ? Integer.valueOf(intExtra8) : null);
        } catch (Throwable th2) {
            objK = a.k(th2);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            I.b("BUS-05", "recv|fail", thA);
        }
        return (p) (objK instanceof h ? null : objK);
    }

    public static void b(p pVar) {
        Object objK;
        try {
            objK = AndroidAppHelper.currentApplication();
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        Application application = (Application) objK;
        if (application == null) {
            return;
        }
        Map map = f2643a;
        i.d(map, "cache");
        map.put(pVar.f2672a, pVar);
        d(application, pVar, "com.android.systemui");
        List list = C0128b.f2601a;
        if (C0128b.f2608i) {
            d(application, pVar, "com.subwayisland");
        }
    }

    public static void c(Context context) {
        Object objK;
        if (f2644b) {
            return;
        }
        f2644b = true;
        IntentFilter intentFilter = new IntentFilter("com.subwayisland.action.NAV_STATE");
        try {
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(f2645c, intentFilter, 2);
            } else {
                context.registerReceiver(f2645c, intentFilter);
            }
            I.d("BUS-01", "receiver|registered");
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            f2644b = false;
            I.b("BUS-02", "receiver|fail", thA);
        }
    }

    public static void d(Application application, p pVar, String str) {
        Object objK;
        try {
            Intent intentE = e(pVar);
            intentE.setPackage(str);
            application.sendBroadcast(intentE);
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            I.a("BUS-04", "publish|fail|to=" + str + "|" + thA.getMessage());
        }
    }

    public static Intent e(p pVar) {
        Intent intent = new Intent("com.subwayisland.action.NAV_STATE");
        intent.putExtra("pkg", pVar.f2672a);
        intent.putExtra("line", pVar.f2673b);
        intent.putExtra("next", pVar.f2674c);
        intent.putExtra("dest", pVar.f2675d);
        Integer num = pVar.f2676e;
        intent.putExtra("remain", num != null ? num.intValue() : -1);
        Integer num2 = pVar.f;
        intent.putExtra("etaMin", num2 != null ? num2.intValue() : -1);
        intent.putExtra("etaText", pVar.f2677g);
        Integer num3 = pVar.f2678h;
        intent.putExtra("total", num3 != null ? num3.intValue() : -1);
        intent.putExtra("mode", pVar.f2680j.name());
        intent.putExtra("transferLine", pVar.f2681k);
        intent.putExtra("transferStation", pVar.f2682l);
        Integer num4 = pVar.f2683m;
        intent.putExtra("walkMeters", num4 != null ? num4.intValue() : -1);
        Integer num5 = pVar.f2684n;
        intent.putExtra("walkMinutes", num5 != null ? num5.intValue() : -1);
        intent.putExtra("terminal", pVar.f2688r);
        intent.putExtra("at", pVar.f2689s);
        Integer num6 = pVar.f2679i;
        intent.putExtra("progress", num6 != null ? num6.intValue() : -1);
        intent.putExtra("walkTo", pVar.f2685o);
        intent.putExtra("exitPort", pVar.f2686p);
        Integer num7 = pVar.f2687q;
        intent.putExtra("waitMin", num7 != null ? num7.intValue() : -1);
        List list = pVar.f2691u;
        if (!list.isEmpty()) {
            intent.putStringArrayListExtra("stations", new ArrayList<>(list));
        }
        Integer num8 = pVar.f2692v;
        intent.putExtra("index", num8 != null ? num8.intValue() : -1);
        return intent;
    }
}
