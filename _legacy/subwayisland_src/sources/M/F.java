package M;

import C.C0006d;

/* JADX INFO: loaded from: classes.dex */
public final class F extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final h f1378e;
    public final boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public v1.c f1379g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final long f1380h;

    public F(h hVar, v1.c cVar, boolean z2) {
        v1.c cVarF;
        super(0, m.f1411h);
        this.f1378e = hVar;
        this.f = z2;
        this.f1379g = p.l(cVar, (hVar == null || (cVarF = hVar.f()) == null) ? ((C0089b) p.f1425i.get()).f1384e : cVarF, false);
        this.f1380h = C0006d.w();
    }

    @Override // M.h
    public final void c() {
        h hVar;
        this.f1399c = true;
        if (!this.f || (hVar = this.f1378e) == null) {
            return;
        }
        hVar.c();
    }

    @Override // M.h
    public final int d() {
        return u().d();
    }

    @Override // M.h
    public final m e() {
        return u().e();
    }

    @Override // M.h
    public final v1.c f() {
        return this.f1379g;
    }

    @Override // M.h
    public final boolean g() {
        return u().g();
    }

    @Override // M.h
    public final v1.c i() {
        return null;
    }

    @Override // M.h
    public final void k() {
        u.f();
        throw null;
    }

    @Override // M.h
    public final void l() {
        u.f();
        throw null;
    }

    @Override // M.h
    public final void m() {
        u().m();
    }

    @Override // M.h
    public final void n(z zVar) {
        u().n(zVar);
    }

    @Override // M.h
    public final h t(v1.c cVar) {
        return p.h(u().t(null), p.l(cVar, this.f1379g, true), true);
    }

    public final h u() {
        h hVar = this.f1378e;
        return hVar == null ? (h) p.f1425i.get() : hVar;
    }
}
