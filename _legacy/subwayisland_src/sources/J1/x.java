package J1;

/* JADX INFO: loaded from: classes.dex */
public final class x implements p035n1.d, p1.d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final p035n1.d f1279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final p035n1.i f1280e;

    public x(p035n1.d dVar, p035n1.i iVar) {
        this.f1279d = dVar;
        this.f1280e = iVar;
    }

    @Override // p035n1.d
    public final void e(Object obj) {
        this.f1279d.e(obj);
    }

    @Override // p1.d
    public final p1.d q() {
        p035n1.d dVar = this.f1279d;
        if (dVar instanceof p1.d) {
            return (p1.d) dVar;
        }
        return null;
    }

    @Override // p035n1.d
    public final p035n1.i w() {
        return this.f1280e;
    }
}
