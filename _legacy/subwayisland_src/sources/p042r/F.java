package p042r;

import E0.a;
import E0.e;
import I0.l;
import O.n;
import p004b0.c;
import p018h0.g;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p024j0.InterfaceC0183s;
import p024j0.K;
import p028k1.u;

/* JADX INFO: loaded from: classes.dex */
public final class F extends n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4607q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4608r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4609s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f4610t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4611u;

    @Override // p024j0.InterfaceC0183s
    public final int E(K k2, m mVar, int i2) {
        long jV0 = v0(k2);
        return a.f(jV0) ? a.h(jV0) : c.x(jV0, mVar.q(i2));
    }

    @Override // p024j0.InterfaceC0183s
    public final int N(K k2, m mVar, int i2) {
        long jV0 = v0(k2);
        return a.e(jV0) ? a.g(jV0) : c.w(jV0, mVar.L(i2));
    }

    @Override // p024j0.InterfaceC0183s
    public final int Y(K k2, m mVar, int i2) {
        long jV0 = v0(k2);
        return a.e(jV0) ? a.g(jV0) : c.w(jV0, mVar.g(i2));
    }

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        int iJ;
        int iH;
        int i2;
        int iG;
        long jA;
        long jV0 = v0(pVar);
        if (this.f4611u) {
            jA = c.v(j2, jV0);
        } else {
            if (e.a(this.f4607q, Float.NaN)) {
                iJ = a.j(j2);
                int iH2 = a.h(jV0);
                if (iJ > iH2) {
                    iJ = iH2;
                }
            } else {
                iJ = a.j(jV0);
            }
            if (e.a(this.f4609s, Float.NaN)) {
                iH = a.h(j2);
                int iJ2 = a.j(jV0);
                if (iH < iJ2) {
                    iH = iJ2;
                }
            } else {
                iH = a.h(jV0);
            }
            if (e.a(this.f4608r, Float.NaN)) {
                i2 = a.i(j2);
                int iG2 = a.g(jV0);
                if (i2 > iG2) {
                    i2 = iG2;
                }
            } else {
                i2 = a.i(jV0);
            }
            if (e.a(this.f4610t, Float.NaN)) {
                iG = a.g(j2);
                int i3 = a.i(jV0);
                if (iG < i3) {
                    iG = i3;
                }
            } else {
                iG = a.g(jV0);
            }
            jA = c.a(iJ, iH, i2, iG);
        }
        v vVarF = mVar.f(jA);
        return pVar.b0(vVarF.f2760d, vVarF.f2761e, u.f3713d, new l(vVarF, 4));
    }

    @Override // p024j0.InterfaceC0183s
    public final int o(K k2, m mVar, int i2) {
        long jV0 = v0(k2);
        return a.f(jV0) ? a.h(jV0) : c.x(jV0, mVar.J(i2));
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0043  */
    public final long v0(g gVar) {
        int iL;
        int iL2;
        int iL3;
        int i2 = 0;
        if (e.a(this.f4609s, Float.NaN)) {
            iL = Integer.MAX_VALUE;
        } else {
            iL = gVar.l(this.f4609s);
            if (iL < 0) {
                iL = 0;
            }
        }
        if (e.a(this.f4610t, Float.NaN)) {
            iL2 = Integer.MAX_VALUE;
        } else {
            iL2 = gVar.l(this.f4610t);
            if (iL2 < 0) {
                iL2 = 0;
            }
        }
        if (e.a(this.f4607q, Float.NaN)) {
            iL3 = 0;
        } else {
            iL3 = gVar.l(this.f4607q);
            if (iL3 > iL) {
                iL3 = iL;
            }
            if (iL3 < 0) {
                iL3 = 0;
            }
            if (iL3 == Integer.MAX_VALUE) {
                iL3 = 0;
            }
        }
        if (!e.a(this.f4608r, Float.NaN)) {
            int iL4 = gVar.l(this.f4608r);
            if (iL4 > iL2) {
                iL4 = iL2;
            }
            if (iL4 < 0) {
                iL4 = 0;
            }
            if (iL4 != Integer.MAX_VALUE) {
                i2 = iL4;
            }
        }
        return c.a(iL3, iL, i2, iL2);
    }
}
