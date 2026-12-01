package C;

/* JADX INFO: loaded from: classes.dex */
public final class M implements H0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v1.c f359d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public N f360e;

    public M(v1.c cVar) {
        this.f359d = cVar;
    }

    @Override // C.H0
    public final void a() {
        N n2 = this.f360e;
        if (n2 != null) {
            n2.a();
        }
        this.f360e = null;
    }

    @Override // C.H0
    public final void b() {
        this.f360e = (N) this.f359d.j(C0006d.f456h);
    }

    @Override // C.H0
    public final void d() {
    }
}
