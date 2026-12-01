package M;

import C.C0006d;

/* JADX INFO: loaded from: classes.dex */
public final class E extends C0090c {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0090c f1372o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final boolean f1373p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1374q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public v1.c f1375r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public v1.c f1376s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final long f1377t;

    public E(C0090c c0090c, v1.c cVar, v1.c cVar2, boolean z2, boolean z3) {
        v1.c cVarI;
        v1.c cVarX;
        super(0, m.f1411h, p.l(cVar, (c0090c == null || (cVarX = c0090c.f()) == null) ? ((C0089b) p.f1425i.get()).f1384e : cVarX, z2), p.b(cVar2, (c0090c == null || (cVarI = c0090c.i()) == null) ? ((C0089b) p.f1425i.get()).f : cVarI));
        this.f1372o = c0090c;
        this.f1373p = z2;
        this.f1374q = z3;
        this.f1375r = this.f1384e;
        this.f1376s = this.f;
        this.f1377t = C0006d.w();
    }

    @Override // M.C0090c
    public final void A(p023j.D d2) {
        u.f();
        throw null;
    }

    @Override // M.C0090c
    public final C0090c B(v1.c cVar, v1.c cVar2) {
        v1.c cVarL = p.l(cVar, this.f1375r, true);
        v1.c cVarB = p.b(cVar2, this.f1376s);
        return !this.f1373p ? new E(C().B(null, cVarB), cVarL, cVarB, false, true) : C().B(cVarL, cVarB);
    }

    public final C0090c C() {
        C0090c c0090c = this.f1372o;
        return c0090c == null ? (C0090c) p.f1425i.get() : c0090c;
    }

    @Override // M.C0090c, M.h
    public final void c() {
        C0090c c0090c;
        this.f1399c = true;
        if (!this.f1374q || (c0090c = this.f1372o) == null) {
            return;
        }
        c0090c.c();
    }

    @Override // M.h
    public final int d() {
        return C().d();
    }

    @Override // M.h
    public final m e() {
        return C().e();
    }

    @Override // M.C0090c, M.h
    public final v1.c f() {
        return this.f1375r;
    }

    @Override // M.C0090c, M.h
    public final boolean g() {
        return C().g();
    }

    @Override // M.C0090c, M.h
    public final int h() {
        return C().h();
    }

    @Override // M.C0090c, M.h
    public final v1.c i() {
        return this.f1376s;
    }

    @Override // M.C0090c, M.h
    public final void k() {
        u.f();
        throw null;
    }

    @Override // M.C0090c, M.h
    public final void l() {
        u.f();
        throw null;
    }

    @Override // M.C0090c, M.h
    public final void m() {
        C().m();
    }

    @Override // M.C0090c, M.h
    public final void n(z zVar) {
        C().n(zVar);
    }

    @Override // M.h
    public final void q(int i2) {
        u.f();
        throw null;
    }

    @Override // M.h
    public final void r(m mVar) {
        u.f();
        throw null;
    }

    @Override // M.C0090c, M.h
    public final void s(int i2) {
        C().s(i2);
    }

    @Override // M.C0090c, M.h
    public final h t(v1.c cVar) {
        v1.c cVarL = p.l(cVar, this.f1375r, true);
        return !this.f1373p ? p.h(C().t(null), cVarL, true) : C().t(cVarL);
    }

    @Override // M.C0090c
    public final u v() {
        return C().v();
    }

    @Override // M.C0090c
    public final p023j.D w() {
        return C().w();
    }

    @Override // M.C0090c
    /* JADX INFO: renamed from: x */
    public final v1.c f() {
        return this.f1375r;
    }
}
