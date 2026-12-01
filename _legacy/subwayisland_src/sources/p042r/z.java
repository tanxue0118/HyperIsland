package p042r;

import E0.j;
import H0.f;
import O.n;
import p004b0.c;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p024j0.InterfaceC0183s;
import p028k1.u;

/* JADX INFO: loaded from: classes.dex */
public final class z extends n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public y f4676q;

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        y yVar = this.f4676q;
        j layoutDirection = pVar.getLayoutDirection();
        j jVar = j.f732d;
        float f = layoutDirection == jVar ? yVar.f4672a : yVar.f4674c;
        float f2 = 0;
        if (Float.compare(f, f2) >= 0 && Float.compare(this.f4676q.f4673b, f2) >= 0) {
            y yVar2 = this.f4676q;
            if (Float.compare(pVar.getLayoutDirection() == jVar ? yVar2.f4674c : yVar2.f4672a, f2) >= 0 && Float.compare(this.f4676q.f4675d, f2) >= 0) {
                y yVar3 = this.f4676q;
                int iL = pVar.l(pVar.getLayoutDirection() == jVar ? yVar3.f4672a : yVar3.f4674c);
                y yVar4 = this.f4676q;
                int iL2 = pVar.l(pVar.getLayoutDirection() == jVar ? yVar4.f4674c : yVar4.f4672a) + iL;
                int iL3 = pVar.l(this.f4676q.f4675d) + pVar.l(this.f4676q.f4673b);
                v vVarF = mVar.f(c.M(j2, -iL2, -iL3));
                return pVar.b0(c.x(j2, vVarF.f2760d + iL2), c.w(j2, vVarF.f2761e + iL3), u.f3713d, new f(vVarF, pVar, this, 6));
            }
        }
        throw new IllegalArgumentException("Padding must be non-negative");
    }
}
