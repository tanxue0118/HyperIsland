package I1;

/* JADX INFO: loaded from: classes.dex */
public final class C extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f1112h;

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        C c2 = new C(2, dVar);
        c2.f1112h = obj;
        return c2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C) b((y) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        p000a.a.V(obj);
        return Boolean.valueOf(((y) this.f1112h) != y.f1203d);
    }
}
