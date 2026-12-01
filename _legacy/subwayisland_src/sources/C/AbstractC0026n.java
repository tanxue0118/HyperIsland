package C;

import android.graphics.Paint;
import p024j0.C0169d;

/* JADX INFO: renamed from: C.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract /* synthetic */ class AbstractC0026n {
    public static int a(float f, int i2, int i3) {
        return (Float.hashCode(f) + i2) * i3;
    }

    public static int b(int i2, int i3, int i4) {
        return (Integer.hashCode(i2) + i3) * i4;
    }

    public static int c(int i2, int i3, boolean z2) {
        return (Boolean.hashCode(z2) + i2) * i3;
    }

    public static int d(long j2, int i2, int i3) {
        return (Long.hashCode(j2) + i2) * i3;
    }

    public static Paint e(int i2, int i3) {
        Paint paint = new Paint(i2);
        paint.setColor(i3);
        return paint;
    }

    public static String f(String str, int i2, String str2) {
        return str + i2 + str2;
    }

    public static String g(String str, int i2, String str2, int i3) {
        return str + i2 + str2 + i3;
    }

    public static StringBuilder h(String str, String str2) {
        w1.i.d(str, str2);
        return new StringBuilder();
    }

    public static StringBuilder i(String str, String str2, String str3, String str4, String str5) {
        StringBuilder sb = new StringBuilder(str);
        sb.append(str2);
        sb.append(str3);
        sb.append(str4);
        sb.append(str5);
        return sb;
    }

    public static void j(int i2, int i3, int i4, int i5, int i6) {
        p028k1.w.c(i2);
        p028k1.w.c(i3);
        p028k1.w.c(i4);
        p028k1.w.c(i5);
        p028k1.w.c(i6);
    }

    public static void k(int i2, r rVar, int i3, C0169d c0169d) {
        rVar.Y(Integer.valueOf(i2));
        rVar.b(Integer.valueOf(i3), c0169d);
    }

    public static void l(long j2, StringBuilder sb, String str) {
        sb.append((Object) V.q.i(j2));
        sb.append(str);
    }

    public static /* synthetic */ void m(Object obj) {
        if (obj != null) {
            throw new ClassCastException();
        }
    }

    public static void n(String str, String str2, String str3) {
        p016g1.I.a(str3, str + str2);
    }

    public static void o(StringBuilder sb, int i2, String str, String str2, String str3) {
        sb.append(i2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
    }

    public static void p(StringBuilder sb, int i2, String str, String str2, String str3) {
        sb.append(i2);
        sb.append(str);
        sb.append(str2);
        sb.append(str3);
        C0006d.N(sb.toString());
        throw null;
    }

    public static /* synthetic */ String q(int i2) {
        if (i2 == 1) {
            return "Measuring";
        }
        if (i2 == 2) {
            return "LookaheadMeasuring";
        }
        if (i2 == 3) {
            return "LayingOut";
        }
        if (i2 != 4) {
            return i2 != 5 ? "null" : "Idle";
        }
        return "LookaheadLayingOut";
    }

    public static /* synthetic */ String r(int i2) {
        if (i2 == 1) {
            return "CROSSED";
        }
        if (i2 != 2) {
            return i2 != 3 ? "null" : "COLLAPSED";
        }
        return "NOT_CROSSED";
    }
}
