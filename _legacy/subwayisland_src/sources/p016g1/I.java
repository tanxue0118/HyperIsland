package p016g1;

import E1.p;
import android.util.Log;
import de.robv.android.xposed.XposedBridge;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import p000a.a;
import p025j1.j;
import p028k1.l;
import p028k1.w;
import p033n.AbstractC0274s;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile boolean f2592a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile boolean f2593b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f2594c = w.G(new C0131e(1));

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f2595d = w.G(new C0131e(2));

    public static void a(String str, String str2) {
        i.e(str, "code");
        i.e(str2, "detail");
        if (f2592a) {
            c('D', str, str2, null);
        }
    }

    public static void b(String str, String str2, Throwable th) {
        i.e(str2, "detail");
        c('E', str, str2, th);
    }

    public static void c(char c2, String str, String str2, Throwable th) {
        StringBuilder sb = new StringBuilder("SubwayIsland|0.10.1|");
        sb.append((String) f2594c.getValue());
        sb.append('|');
        sb.append(c2);
        sb.append('|');
        sb.append(str);
        if (str2.length() > 0) {
            sb.append('|');
            sb.append(p.b0(str2, '\n'));
        }
        String string = sb.toString();
        i.d(string, "toString(...)");
        if (((Boolean) f2595d.getValue()).booleanValue()) {
            try {
                XposedBridge.log(string);
            } catch (Throwable th2) {
                a.k(th2);
            }
        }
        try {
            if (c2 == 'D') {
                Log.d("SubwayIsland", string);
            } else if (c2 == 'E') {
                Log.e("SubwayIsland", string, th);
            } else if (c2 != 'W') {
                Log.i("SubwayIsland", string);
            } else {
                Log.w("SubwayIsland", string);
            }
        } catch (Throwable th3) {
            a.k(th3);
        }
        String str3 = new SimpleDateFormat("HH:mm:ss.SSS", Locale.getDefault()).format(new Date());
        i.d(str3, "format(...)");
        String str4 = str3 + " " + string;
        i.e(str4, "line");
        File file = AbstractC0127a.f2596a;
        if (file != null) {
            synchronized (AbstractC0127a.f2597b) {
                try {
                    if (file.length() > 524288) {
                        AbstractC0274s.p(file, l.k0(l.s0(1200, AbstractC0274s.l(file)), "\n", null, null, null, 62).concat("\n"));
                    }
                    AbstractC0274s.d(file, str4.concat("\n"));
                } catch (Throwable th4) {
                    a.k(th4);
                }
            }
        }
        if (f2593b) {
            try {
                D d2 = D.f2571a;
                D.c(str4);
            } catch (Throwable th5) {
                a.k(th5);
            }
        }
        if (th == null || !((Boolean) f2595d.getValue()).booleanValue()) {
            return;
        }
        try {
            XposedBridge.log(th);
        } catch (Throwable th6) {
            a.k(th6);
        }
    }

    public static void d(String str, String str2) {
        i.e(str2, "detail");
        c('I', str, str2, null);
    }
}
