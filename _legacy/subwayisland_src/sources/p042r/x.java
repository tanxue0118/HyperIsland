package p042r;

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
public final class x extends n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f4667q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public float f4668r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public float f4669s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f4670t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f4671u;

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        int iL = pVar.l(this.f4669s) + pVar.l(this.f4667q);
        int iL2 = pVar.l(this.f4670t) + pVar.l(this.f4668r);
        v vVarF = mVar.f(c.M(j2, -iL, -iL2));
        return pVar.b0(c.x(j2, vVarF.f2760d + iL), c.w(j2, vVarF.f2761e + iL2), u.f3713d, new f(this, vVarF, pVar, 5));
    }
}
