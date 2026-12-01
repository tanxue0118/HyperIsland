package J1;

import F1.AbstractC0077y;
import F1.E;
import F1.InterfaceC0075w;
import I1.InterfaceC0085f;

/* JADX INFO: loaded from: classes.dex */
public final class e extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1235h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1236i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0085f f1237j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ h f1238k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(InterfaceC0085f interfaceC0085f, h hVar, p035n1.d dVar) {
        super(2, dVar);
        this.f1237j = interfaceC0085f;
        this.f1238k = hVar;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        e eVar = new e(this.f1237j, this.f1238k, dVar);
        eVar.f1236i = obj;
        return eVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((e) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1235h;
        p025j1.l lVar = p025j1.l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f1236i;
            h hVar = this.f1238k;
            int i3 = hVar.f1246e;
            if (i3 == -3) {
                i3 = -2;
            }
            v1.e fVar = new f(hVar, null);
            H1.b bVarA = H1.i.a(i3, hVar.f, 4);
            p035n1.i iVarF = AbstractC0077y.f(interfaceC0075w.y(), hVar.f1245d, true);
            M1.d dVar = E.f771a;
            if (iVarF != dVar && iVarF.k(p035n1.e.f4095d) == null) {
                iVarF = iVarF.t(dVar);
            }
            H1.n nVar = new H1.n(iVarF, bVarA);
            nVar.g0(3, nVar, fVar);
            this.f1235h = 1;
            Object objC = I1.w.c(this.f1237j, nVar, true, this);
            if (objC != aVar) {
                objC = lVar;
            }
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return lVar;
    }
}
