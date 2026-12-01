package J1;

import F1.InterfaceC0075w;
import I1.InterfaceC0084e;
import I1.InterfaceC0085f;

/* JADX INFO: loaded from: classes.dex */
public final class m extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1261h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1262i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ n f1263j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0085f f1264k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, InterfaceC0085f interfaceC0085f, p035n1.d dVar) {
        super(2, dVar);
        this.f1263j = nVar;
        this.f1264k = interfaceC0085f;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        m mVar = new m(this.f1263j, this.f1264k, dVar);
        mVar.f1262i = obj;
        return mVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((m) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1261h;
        if (i2 == 0) {
            p000a.a.V(obj);
            InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f1262i;
            w1.t tVar = new w1.t();
            n nVar = this.f1263j;
            InterfaceC0084e interfaceC0084e = nVar.f1247g;
            l lVar = new l(tVar, interfaceC0075w, nVar, this.f1264k, 0);
            this.f1261h = 1;
            if (interfaceC0084e.f(lVar, this) == aVar) {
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
