package p033n;

import F1.InterfaceC0075w;
import I1.v;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;
import w1.r;

/* JADX INFO: loaded from: classes.dex */
public final class C extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3879h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f3880i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d2, d dVar) {
        super(2, dVar);
        this.f3880i = d2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C(this.f3880i, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3879h;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
            return l.f3281a;
        }
        p000a.a.V(obj);
        r rVar = new r();
        r rVar2 = new r();
        r rVar3 = new r();
        D d2 = this.f3880i;
        v vVar = d2.f3881q.f4503a;
        J1.l lVar = new J1.l(rVar, rVar2, rVar3, d2, 1);
        this.f3879h = 1;
        v.j(vVar, lVar, this);
        return aVar;
    }
}
