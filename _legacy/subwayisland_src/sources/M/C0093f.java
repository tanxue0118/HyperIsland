package M;

/* JADX INFO: renamed from: M.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0093f extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v1.c f1395e;
    public int f;

    public C0093f(int i2, m mVar, v1.c cVar) {
        super(i2, mVar);
        this.f1395e = cVar;
        this.f = 1;
    }

    @Override // M.h
    public final void c() {
        if (this.f1399c) {
            return;
        }
        l();
        this.f1399c = true;
        synchronized (p.f1419b) {
            int i2 = this.f1400d;
            if (i2 >= 0) {
                p.u(i2);
                this.f1400d = -1;
            }
        }
    }

    @Override // M.h
    public final v1.c f() {
        return this.f1395e;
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
        this.f++;
    }

    @Override // M.h
    public final void l() {
        int i2 = this.f - 1;
        this.f = i2;
        if (i2 == 0) {
            a();
        }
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
        p.d(this);
        return new C0092e(this.f1398b, this.f1397a, p.l(cVar, this.f1395e, true), this);
    }
}
