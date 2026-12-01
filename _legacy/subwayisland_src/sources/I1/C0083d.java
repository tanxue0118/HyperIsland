package I1;

/* JADX INFO: renamed from: I1.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0083d implements InterfaceC0084e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final InterfaceC0084e f1136d;

    public C0083d(InterfaceC0084e interfaceC0084e) {
        this.f1136d = interfaceC0084e;
    }

    @Override // I1.InterfaceC0084e
    public final Object f(InterfaceC0085f interfaceC0085f, p035n1.d dVar) {
        w1.t tVar = new w1.t();
        tVar.f5165d = J1.c.f1234b;
        Object objF = this.f1136d.f(new C0082c(this, tVar, interfaceC0085f), dVar);
        return objF == o1.a.f4158d ? objF : p025j1.l.f3281a;
    }
}
