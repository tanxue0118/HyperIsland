package H0;

import F1.InterfaceC0075w;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ k f929j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f930k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(boolean z2, k kVar, long j2, p035n1.d dVar) {
        super(2, dVar);
        this.f928i = z2;
        this.f929j = kVar;
        this.f930k = j2;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        return new g(this.f928i, this.f929j, this.f930k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((g) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f927h;
        if (i2 == 0) {
            p000a.a.V(obj);
            boolean z2 = this.f928i;
            k kVar = this.f929j;
            if (z2) {
                p007c0.d dVar = kVar.f938d;
                this.f927h = 2;
                if (dVar.a(this.f930k, 0L, this) == aVar) {
                    return aVar;
                }
            } else {
                p007c0.d dVar2 = kVar.f938d;
                this.f927h = 1;
                if (dVar2.a(0L, this.f930k, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i2 != 1 && i2 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return p025j1.l.f3281a;
    }
}
