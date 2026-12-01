package p058z;

import E0.e;
import O.n;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p024j0.InterfaceC0172g;
import p024j0.InterfaceC0183s;
import p028k1.u;
import p028k1.w;
import p045s0.k;

/* JADX INFO: loaded from: classes.dex */
public final class t extends n implements InterfaceC0172g, InterfaceC0183s {
    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        float f = ((e) w.u(this, r.f5679a)).f723d;
        float f2 = 0;
        if (f < f2) {
            f = f2;
        }
        v vVarF = mVar.f(j2);
        boolean z2 = this.f1557p && !Float.isNaN(f) && Float.compare(f, f2) > 0;
        int iL = Float.isNaN(f) ? 0 : pVar.l(f);
        int iMax = z2 ? Math.max(vVarF.f2760d, iL) : vVarF.f2760d;
        int iMax2 = z2 ? Math.max(vVarF.f2761e, iL) : vVarF.f2761e;
        return pVar.b0(iMax, iMax2, u.f3713d, new k(iMax, vVarF, iMax2));
    }
}
