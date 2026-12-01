package J1;

import I1.InterfaceC0085f;

/* JADX INFO: loaded from: classes.dex */
public final class g extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1242h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1243i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f1244j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(h hVar, p035n1.d dVar) {
        super(2, dVar);
        this.f1244j = hVar;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        g gVar = new g(this.f1244j, dVar);
        gVar.f1243i = obj;
        return gVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((g) b((InterfaceC0085f) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1242h;
        if (i2 == 0) {
            p000a.a.V(obj);
            InterfaceC0085f interfaceC0085f = (InterfaceC0085f) this.f1243i;
            this.f1242h = 1;
            if (this.f1244j.c(interfaceC0085f, this) == aVar) {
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
