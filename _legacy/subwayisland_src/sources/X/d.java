package X;

import A0.o;
import V.AbstractC0106m;
import V.C0098e;
import V.C0103j;
import V.D;
import V.K;
import p024j0.B;

/* JADX INFO: loaded from: classes.dex */
public interface d extends E0.b {
    static void B(B b2, K k2, long j2, long j3, long j4, c cVar, int i2) {
        long j5 = (i2 & 2) != 0 ? 0L : j2;
        b2.h(k2, j5, (i2 & 4) != 0 ? g0(b2.f3029d.a(), j5) : j3, j4, 1.0f, (i2 & 32) != 0 ? f.f1934b : cVar, null, 3);
    }

    static long g0(long j2, long j3) {
        return p000a.a.c(U.f.d(j2) - U.c.d(j3), U.f.b(j2) - U.c.e(j3));
    }

    static void t(B b2, C0098e c0098e, C0103j c0103j) {
        f fVar = f.f1934b;
        b bVar = b2.f3029d;
        bVar.f1930d.f1928c.d(c0098e, 0L, bVar.e(null, fVar, 1.0f, c0103j, 3, 1));
    }

    static void v(B b2, AbstractC0106m abstractC0106m, long j2, long j3, float f, c cVar, int i2) {
        long j4 = (i2 & 2) != 0 ? 0L : j2;
        b2.g(abstractC0106m, j4, (i2 & 4) != 0 ? g0(b2.f3029d.a(), j4) : j3, (i2 & 8) != 0 ? 1.0f : f, (i2 & 16) != 0 ? f.f1934b : cVar, null, 3);
    }

    static /* synthetic */ void y(d dVar, D d2, K k2, g gVar, int i2) {
        c cVar = gVar;
        if ((i2 & 8) != 0) {
            cVar = f.f1934b;
        }
        dVar.i(d2, k2, 1.0f, cVar, null, (i2 & 32) != 0 ? 3 : 0);
    }

    default long O() {
        return p000a.a.t(x().i());
    }

    void S(long j2, float f, long j3, float f2, c cVar, C0103j c0103j, int i2);

    default long a() {
        return x().i();
    }

    void i(D d2, AbstractC0106m abstractC0106m, float f, c cVar, C0103j c0103j, int i2);

    void j(long j2, long j3, long j4, float f, int i2, float f2, C0103j c0103j, int i3);

    void r(long j2, long j3, long j4, float f, c cVar, C0103j c0103j, int i2);

    o x();
}
