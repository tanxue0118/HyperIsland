package p042r;

import E0.a;
import O.n;
import p004b0.c;
import p018h0.m;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p024j0.InterfaceC0183s;
import p028k1.u;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class I extends n implements InterfaceC0183s {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public int f4618q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4619r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public j f4620s;

    @Override // p024j0.InterfaceC0183s
    public final o g(p pVar, m mVar, long j2) {
        v vVarF = mVar.f(c.a(this.f4618q != 1 ? 0 : a.j(j2), (this.f4618q == 1 || !this.f4619r) ? a.h(j2) : Integer.MAX_VALUE, this.f4618q == 2 ? a.i(j2) : 0, (this.f4618q == 2 || !this.f4619r) ? a.g(j2) : Integer.MAX_VALUE));
        int iS = c.s(vVarF.f2760d, a.j(j2), a.h(j2));
        int iS2 = c.s(vVarF.f2761e, a.i(j2), a.g(j2));
        return pVar.b0(iS, iS2, u.f3713d, new H(this, iS, vVarF, iS2, pVar));
    }
}
