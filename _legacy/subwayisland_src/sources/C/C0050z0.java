package C;

/* JADX INFO: renamed from: C.z0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0050z0 extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f592h;

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        C0050z0 c0050z0 = new C0050z0(2, dVar);
        c0050z0.f592h = obj;
        return c0050z0;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0050z0) b((EnumC0048y0) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        p000a.a.V(obj);
        return Boolean.valueOf(((EnumC0048y0) this.f592h) == EnumC0048y0.f584d);
    }
}
