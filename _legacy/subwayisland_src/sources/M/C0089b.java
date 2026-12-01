package M;

import C.G;

/* JADX INFO: renamed from: M.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0089b extends C0090c {
    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.util.List] */
    public C0089b(int i2, m mVar) {
        v1.c g2;
        synchronized (p.f1419b) {
            ?? r2 = p.f1424h;
            w1.i.e(r2, "<this>");
            g2 = (v1.c) (r2.size() == 1 ? r2.get(0) : null);
            g2 = g2 == null ? new G(5, r2) : g2;
        }
        super(i2, mVar, null, g2);
    }

    @Override // M.C0090c
    public final C0090c B(v1.c cVar, v1.c cVar2) {
        return (C0090c) ((h) p.f(new o(0, new C0088a(cVar, cVar2, 0))));
    }

    @Override // M.C0090c, M.h
    public final void c() {
        synchronized (p.f1419b) {
            int i2 = this.f1400d;
            if (i2 >= 0) {
                p.u(i2);
                this.f1400d = -1;
            }
        }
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
        p.a();
    }

    @Override // M.C0090c, M.h
    public final h t(v1.c cVar) {
        return (h) p.f(new o(0, new G(6, cVar)));
    }

    @Override // M.C0090c
    public final u v() {
        throw new IllegalStateException("Cannot apply the global snapshot directly. Call Snapshot.advanceGlobalSnapshot");
    }
}
