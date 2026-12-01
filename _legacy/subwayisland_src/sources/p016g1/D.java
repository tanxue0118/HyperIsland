package p016g1;

import B1.d;
import C.AbstractC0026n;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.Iterator;
import p000a.a;
import p004b0.c;
import p028k1.j;
import p028k1.l;
import p028k1.n;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile Context f2572b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile long f2574d;
    public static volatile long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static volatile String f2576g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static volatile boolean f2578i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static volatile String f2579j;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f2571a = new D();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f2573c = new j();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile String f2575e = "";

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static volatile String f2577h = "";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static volatile String f2580k = "";

    public static void a(Context context) {
        if (context == null) {
            return;
        }
        if (f2572b == null) {
            Context applicationContext = context.getApplicationContext();
            if (applicationContext != null) {
                context = applicationContext;
            }
            f2572b = context;
        }
        String str = f2579j;
        if (str != null) {
            f2579j = null;
            f(str, f2580k);
        }
        try {
            Context context2 = f2572b;
            if (context2 == null) {
                return;
            }
            b(context2);
        } catch (Throwable th) {
            a.k(th);
        }
    }

    public static void b(Context context) {
        i.e(context, "ctx");
        j jVar = f2573c;
        synchronized (jVar) {
            if (jVar.isEmpty()) {
                return;
            }
            d dVarV = c.V(0, Math.min(jVar.f, 48));
            ArrayList arrayList = new ArrayList(n.b0(dVarV, 10));
            Iterator it = dVarV.iterator();
            while (((B1.c) it).f) {
                ((B1.c) it).a();
                arrayList.add((String) f2573c.removeFirst());
            }
            if (arrayList.isEmpty()) {
                return;
            }
            try {
                Intent intent = new Intent("com.subwayisland.STATUS").setPackage("com.subwayisland");
                i.d(intent, "setPackage(...)");
                intent.putExtra("stage", "xlog");
                intent.putExtra("detail", l.k0(arrayList, "\n", null, null, null, 62));
                intent.putExtra("at", System.currentTimeMillis());
                context.sendBroadcast(intent);
            } catch (Throwable th) {
                a.k(th);
            }
        }
    }

    public static void c(String str) {
        if (str.length() == 0) {
            return;
        }
        if (str.length() > 420) {
            str = E1.i.z0(str, 420).concat("…");
        }
        j jVar = f2573c;
        synchronized (jVar) {
            try {
                if (jVar.f >= 400) {
                    jVar.removeFirst();
                }
                jVar.addLast(str);
            } catch (Throwable th) {
                throw th;
            }
        }
        Context context = f2572b;
        if (context == null) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime - f2574d < 1500) {
            return;
        }
        f2574d = jElapsedRealtime;
        b(context);
    }

    public static void d(Context context) {
        i.e(context, "ctx");
        try {
            context.sendBroadcast(new Intent("com.subwayisland.PING").setPackage("com.android.systemui"));
        } catch (Throwable th) {
            a.k(th);
        }
    }

    public static void f(String str, String str2) {
        i.e(str, "stage");
        i.e(str2, "detail");
        Context context = f2572b;
        if (context == null) {
            f2579j = str;
            f2580k = str2;
            return;
        }
        f2576g = str;
        f2577h = str2;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        String str3 = str + "|" + str2;
        if (!i.a(str3, f2575e) || jElapsedRealtime - f >= 3000) {
            f2575e = str3;
            f = jElapsedRealtime;
            g(context, str, str2);
        }
    }

    public static void g(Context context, String str, String str2) {
        Object objK;
        try {
            Intent intent = new Intent("com.subwayisland.STATUS").setPackage("com.subwayisland");
            i.d(intent, "setPackage(...)");
            intent.putExtra("stage", str);
            intent.putExtra("detail", E1.i.z0(str2, 300));
            intent.putExtra("at", System.currentTimeMillis());
            C0132f c0132f = C0132f.f2619a;
            intent.putExtra("proto", C0132f.a(context));
            context.sendBroadcast(intent);
            boolean z2 = I.f2592a;
            I.a("STA-01", "report|" + str + "|" + str2);
            objK = p025j1.l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z3 = I.f2592a;
            AbstractC0026n.n("report_fail|", thA.getMessage(), "STA-02");
        }
    }

    public final void e(Context context) {
        Object objK;
        if (f2578i) {
            return;
        }
        f2578i = true;
        try {
            C c2 = new C(this);
            IntentFilter intentFilter = new IntentFilter("com.subwayisland.PING");
            if (Build.VERSION.SDK_INT >= 33) {
                context.registerReceiver(c2, intentFilter, 2);
            } else {
                context.registerReceiver(c2, intentFilter);
            }
            I.a("STA-04", "responder|ok");
            objK = p025j1.l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            AbstractC0026n.n("responder|fail|", thA.getMessage(), "STA-05");
        }
    }
}
