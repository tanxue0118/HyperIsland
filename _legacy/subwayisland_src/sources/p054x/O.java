package p054x;

import C.C0034r0;
import C.U0;
import C.X0;
import F1.InterfaceC0075w;
import I1.n;
import o1.a;
import p025j1.l;
import p030m.C0245d;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class O extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5216h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f5217i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X0 f5218j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0245d f5219k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public O(X0 x2, C0245d c0245d, d dVar) {
        super(2, dVar);
        this.f5218j = x2;
        this.f5219k = c0245d;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        O o2 = new O(this.f5218j, this.f5219k, dVar);
        o2.f5217i = obj;
        return o2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((O) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5216h;
        if (i2 == 0) {
            p000a.a.V(obj);
            InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f5217i;
            A0.i iVar = new A0.i(new U0(new C0034r0(22, this.f5218j), null));
            n nVar = new n(this.f5219k, 1, interfaceC0075w);
            this.f5216h = 1;
            if (iVar.f(nVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return l.f3281a;
    }
}
