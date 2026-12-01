package I1;

/* JADX INFO: loaded from: classes.dex */
public final class p extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ int f1168h;

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        p pVar = new p(2, dVar);
        pVar.f1168h = ((Number) obj).intValue();
        return pVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((p) b(Integer.valueOf(((Number) obj).intValue()), (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        p000a.a.V(obj);
        return Boolean.valueOf(this.f1168h > 0);
    }
}
