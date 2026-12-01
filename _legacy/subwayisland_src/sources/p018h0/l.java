package p018h0;

import E0.g;
import U.c;
import U.d;
import p000a.a;
import p024j0.L;
import p024j0.X;
import p028k1.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class l implements j {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final L f2753d;

    public l(L l2) {
        this.f2753d = l2;
    }

    @Override // p018h0.j
    public final boolean F() {
        return this.f2753d.f3119o.C0().f1557p;
    }

    @Override // p018h0.j
    public final j K() {
        L lA0;
        if (!F()) {
            a.T("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        X x2 = ((X) this.f2753d.f3119o.f3168o.f3271z.f550d).f3170q;
        if (x2 == null || (lA0 = x2.A0()) == null) {
            return null;
        }
        return lA0.f3122r;
    }

    @Override // p018h0.j
    public final d N(j jVar, boolean z2) {
        return this.f2753d.f3119o.N(jVar, z2);
    }

    public final long a() {
        L l2 = this.f2753d;
        L lU = a.u(l2);
        return c.g(b(lU.f3122r, 0L), l2.f3119o.K0(lU.f3119o, 0L));
    }

    public final long b(j jVar, long j2) {
        boolean z2 = jVar instanceof l;
        L l2 = this.f2753d;
        if (!z2) {
            L lU = a.u(l2);
            long jB = b(lU.f3122r, j2);
            X x2 = lU.f3119o;
            x2.getClass();
            return c.h(jB, x2.K0(jVar, 0L));
        }
        L l3 = ((l) jVar).f2753d;
        l3.f3119o.L0();
        L lA0 = l2.f3119o.y0(l3.f3119o).A0();
        if (lA0 != null) {
            long jA = g.a(g.b(l3.t0(lA0, false), p004b0.c.P(j2)), l2.t0(lA0, false));
            return a.b((int) (jA >> 32), (int) (jA & 4294967295L));
        }
        L lU2 = a.u(l3);
        long jB2 = g.b(g.b(l3.t0(lU2, false), lU2.f3120p), p004b0.c.P(j2));
        L lU3 = a.u(l2);
        long jA2 = g.a(jB2, g.b(l2.t0(lU3, false), lU3.f3120p));
        long jB3 = a.b((int) (jA2 >> 32), (int) (jA2 & 4294967295L));
        X x3 = lU3.f3119o.f3170q;
        i.b(x3);
        X x4 = lU2.f3119o.f3170q;
        i.b(x4);
        return x3.K0(x4, jB3);
    }

    @Override // p018h0.j
    public final long h(j jVar, long j2) {
        return b(jVar, j2);
    }

    @Override // p018h0.j
    public final long m() {
        L l2 = this.f2753d;
        return w.b(l2.f2760d, l2.f2761e);
    }

    @Override // p018h0.j
    public final long n(long j2) {
        return this.f2753d.f3119o.n(c.h(0L, a()));
    }

    @Override // p018h0.j
    public final long o(long j2) {
        return c.h(this.f2753d.f3119o.o(j2), a());
    }

    @Override // p018h0.j
    public final long z(long j2) {
        return this.f2753d.f3119o.z(c.h(j2, a()));
    }
}
