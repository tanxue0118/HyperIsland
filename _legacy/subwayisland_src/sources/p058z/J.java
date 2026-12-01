package p058z;

import F1.InterfaceC0075w;
import I1.n;
import I1.v;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;
import w1.r;

/* JADX INFO: loaded from: classes.dex */
public final class J extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5558h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ K f5559i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J(K k2, d dVar) {
        super(2, dVar);
        this.f5559i = k2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new J(this.f5559i, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((J) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5558h;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
            return l.f3281a;
        }
        p000a.a.V(obj);
        r rVar = new r();
        K k2 = this.f5559i;
        v vVar = k2.f5560q.f4503a;
        n nVar = new n(rVar, 4, k2);
        this.f5558h = 1;
        v.j(vVar, nVar, this);
        return aVar;
    }
}
