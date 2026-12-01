package M;

/* JADX INFO: renamed from: M.e, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0092e extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v1.c f1394e;
    public final h f;

    public C0092e(int i2, m mVar, v1.c cVar, h hVar) {
        super(i2, mVar);
        this.f1394e = cVar;
        this.f = hVar;
        hVar.k();
    }

    @Override // M.h
    public final void c() {
        if (this.f1399c) {
            return;
        }
        int i2 = this.f1398b;
        h hVar = this.f;
        if (i2 != hVar.d()) {
            a();
        }
        hVar.l();
        this.f1399c = true;
        synchronized (p.f1419b) {
            int i3 = this.f1400d;
            if (i3 >= 0) {
                p.u(i3);
                this.f1400d = -1;
            }
        }
    }

    @Override // M.h
    public final v1.c f() {
        return this.f1394e;
    }

    @Override // M.h
    public final boolean g() {
        return true;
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
    }

    @Override // M.h
    public final void n(z zVar) {
        A0.o oVar = p.f1418a;
        throw new IllegalStateException("Cannot modify a state object in a read-only snapshot");
    }

    @Override // M.h
    public final h t(v1.c cVar) {
        return new C0092e(this.f1398b, this.f1397a, p.l(cVar, this.f1394e, true), this.f);
    }
}
