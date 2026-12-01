package J1;

import I1.InterfaceC0085f;

/* JADX INFO: loaded from: classes.dex */
public final class z extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1281h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1282i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0085f f1283j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(InterfaceC0085f interfaceC0085f, p035n1.d dVar) {
        super(2, dVar);
        this.f1283j = interfaceC0085f;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        z zVar = new z(this.f1283j, dVar);
        zVar.f1282i = obj;
        return zVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((z) b(obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1281h;
        if (i2 == 0) {
            p000a.a.V(obj);
            Object obj2 = this.f1282i;
            this.f1281h = 1;
            if (this.f1283j.a(obj2, this) == aVar) {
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
