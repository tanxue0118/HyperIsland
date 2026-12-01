package p010d0;

import U.c;
import U.f;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0123a f2457a = new C0123a(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final StackTraceElement[] f2458b;

    static {
        new C0123a(1007);
        new C0123a(1008);
        new C0123a(1002);
        f2458b = new StackTraceElement[0];
    }

    public static final boolean a(s sVar) {
        return !sVar.f2466h && sVar.f2463d;
    }

    public static final boolean b(s sVar) {
        return (sVar.b() || !sVar.f2466h || sVar.f2463d) ? false : true;
    }

    public static final boolean c(s sVar) {
        return sVar.f2466h && !sVar.f2463d;
    }

    public static final boolean d(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean e(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean f(s sVar, long j2) {
        long j3 = sVar.f2462c;
        float fD = c.d(j3);
        float fE = c.e(j3);
        return fD < 0.0f || fD > ((float) ((int) (j2 >> 32))) || fE < 0.0f || fE > ((float) ((int) (j2 & 4294967295L)));
    }

    public static final boolean g(s sVar, long j2, long j3) {
        if (!e(sVar.f2467i, 1)) {
            return f(sVar, j2);
        }
        long j4 = sVar.f2462c;
        float fD = c.d(j4);
        float fE = c.e(j4);
        return fD < (-f.d(j3)) || fD > f.d(j3) + ((float) ((int) (j2 >> 32))) || fE < (-f.b(j3)) || fE > f.b(j3) + ((float) ((int) (j2 & 4294967295L)));
    }

    public static final long h(s sVar, boolean z2) {
        long jG = c.g(sVar.f2462c, sVar.f2465g);
        if (z2 || !sVar.b()) {
            return jG;
        }
        return 0L;
    }
}
