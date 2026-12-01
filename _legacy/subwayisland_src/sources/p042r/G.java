package p042r;

import E0.a;
import E0.e;
import I0.l;
import O.n;
import p004b0.c;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p024j0.InterfaceC0183s;
import p024j0.K;
import p028k1.u;

/* JADX INFO: loaded from: classes.dex */
public final class G extends n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4612q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4613r;

    @Override // p024j0.InterfaceC0183s
    public final int E(K k2, m mVar, int i2) {
        int iQ = mVar.q(i2);
        int iL = !e.a(this.f4612q, Float.NaN) ? k2.l(this.f4612q) : 0;
        return iQ < iL ? iL : iQ;
    }

    @Override // p024j0.InterfaceC0183s
    public final int N(K k2, m mVar, int i2) {
        int iL = mVar.L(i2);
        int iL2 = !e.a(this.f4613r, Float.NaN) ? k2.l(this.f4613r) : 0;
        return iL < iL2 ? iL2 : iL;
    }

    @Override // p024j0.InterfaceC0183s
    public final int Y(K k2, m mVar, int i2) {
        int iG = mVar.g(i2);
        int iL = !e.a(this.f4613r, Float.NaN) ? k2.l(this.f4613r) : 0;
        return iG < iL ? iL : iG;
    }

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        int iJ;
        int i2 = 0;
        if (e.a(this.f4612q, Float.NaN) || a.j(j2) != 0) {
            iJ = a.j(j2);
        } else {
            iJ = pVar.l(this.f4612q);
            int iH = a.h(j2);
            if (iJ > iH) {
                iJ = iH;
            }
            if (iJ < 0) {
                iJ = 0;
            }
        }
        int iH2 = a.h(j2);
        if (e.a(this.f4613r, Float.NaN) || a.i(j2) != 0) {
            i2 = a.i(j2);
        } else {
            int iL = pVar.l(this.f4613r);
            int iG = a.g(j2);
            if (iL > iG) {
                iL = iG;
            }
            if (iL >= 0) {
                i2 = iL;
            }
        }
        v vVarF = mVar.f(c.a(iJ, iH2, i2, a.g(j2)));
        return pVar.b0(vVarF.f2760d, vVarF.f2761e, u.f3713d, new l(vVarF, 5));
    }

    @Override // p024j0.InterfaceC0183s
    public final int o(K k2, m mVar, int i2) {
        int iJ = mVar.J(i2);
        int iL = !e.a(this.f4612q, Float.NaN) ? k2.l(this.f4612q) : 0;
        return iJ < iL ? iL : iJ;
    }
}
