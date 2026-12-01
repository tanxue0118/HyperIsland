package p042r;

import E0.a;
import I0.l;
import O.n;
import p004b0.c;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p024j0.InterfaceC0183s;

/* JADX INFO: loaded from: classes.dex */
public final class u extends n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4661q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4662r;

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        int iJ;
        int iH;
        int i2;
        int iG;
        if (!a.d(j2) || this.f4661q == 1) {
            iJ = a.j(j2);
            iH = a.h(j2);
        } else {
            iJ = c.s(Math.round(a.h(j2) * this.f4662r), a.j(j2), a.h(j2));
            iH = iJ;
        }
        if (!a.c(j2) || this.f4661q == 2) {
            i2 = a.i(j2);
            iG = a.g(j2);
        } else {
            i2 = c.s(Math.round(a.g(j2) * this.f4662r), a.i(j2), a.g(j2));
            iG = i2;
        }
        v vVarF = mVar.f(c.a(iJ, iH, i2, iG));
        return pVar.b0(vVarF.f2760d, vVarF.f2761e, p028k1.u.f3713d, new l(vVarF, 2));
    }
}
