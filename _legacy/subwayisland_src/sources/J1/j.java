package J1;

import F1.InterfaceC0075w;
import I1.InterfaceC0085f;

/* JADX INFO: loaded from: classes.dex */
public final class j extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1248h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ n f1249i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0085f f1250j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ Object f1251k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar, InterfaceC0085f interfaceC0085f, Object obj, p035n1.d dVar) {
        super(2, dVar);
        this.f1249i = nVar;
        this.f1250j = interfaceC0085f;
        this.f1251k = obj;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        return new j(this.f1249i, this.f1250j, this.f1251k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((j) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    /* JADX WARN: Type inference failed for: r4v2, types: [p1.i, v1.f] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1248h;
        if (i2 == 0) {
            p000a.a.V(obj);
            ?? r4 = this.f1249i.f1265h;
            this.f1248h = 1;
            if (r4.f(this.f1250j, this.f1251k, this) == aVar) {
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
