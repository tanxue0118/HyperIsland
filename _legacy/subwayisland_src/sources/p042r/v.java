package p042r;

import E0.a;
import I0.l;
import O.n;
import p004b0.c;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p024j0.InterfaceC0183s;
import p024j0.K;
import p028k1.u;

/* JADX INFO: loaded from: classes.dex */
public final class v extends n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4663q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4664r;

    @Override // p024j0.InterfaceC0183s
    public final int E(K k2, m mVar, int i2) {
        return this.f4663q == 1 ? mVar.q(i2) : mVar.J(i2);
    }

    @Override // p024j0.InterfaceC0183s
    public final int N(K k2, m mVar, int i2) {
        return mVar.L(i2);
    }

    @Override // p024j0.InterfaceC0183s
    public final int Y(K k2, m mVar, int i2) {
        return mVar.g(i2);
    }

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        int iQ = this.f4663q == 1 ? mVar.q(a.g(j2)) : mVar.J(a.g(j2));
        if (iQ < 0) {
            iQ = 0;
        }
        if (iQ >= 0) {
            long jY = c.y(iQ, iQ, 0, Integer.MAX_VALUE);
            if (this.f4664r) {
                jY = c.v(j2, jY);
            }
            p018h0.v vVarF = mVar.f(jY);
            return pVar.b0(vVarF.f2760d, vVarF.f2761e, u.f3713d, new l(vVarF, 3));
        }
        p000a.a.R("width(" + iQ + ") must be >= 0");
        throw null;
    }

    @Override // p024j0.InterfaceC0183s
    public final int o(K k2, m mVar, int i2) {
        return this.f4663q == 1 ? mVar.q(i2) : mVar.J(i2);
    }
}
