package H0;

import F1.InterfaceC0075w;

/* JADX INFO: loaded from: classes.dex */
public final class h extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f931h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ k f932i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f933j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(k kVar, long j2, p035n1.d dVar) {
        super(2, dVar);
        this.f932i = kVar;
        this.f933j = j2;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        return new h(this.f932i, this.f933j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((h) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f931h;
        if (i2 == 0) {
            p000a.a.V(obj);
            p007c0.d dVar = this.f932i.f938d;
            this.f931h = 1;
            if (dVar.b(this.f933j, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return p025j1.l.f3281a;
    }
}
