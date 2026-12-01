package p027k0;

import F1.C0068o;
import F1.InterfaceC0075w;
import I1.E;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class W0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E f3444i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0233v0 f3445j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public W0(E e2, C0233v0 c0233v0, d dVar) {
        super(2, dVar);
        this.f3444i = e2;
        this.f3445j = c0233v0;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new W0(this.f3444i, this.f3445j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        ((W0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
        return a.f4158d;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3443h;
        if (i2 == 0) {
            p000a.a.V(obj);
            V0 v2 = new V0(0, this.f3445j);
            this.f3443h = 1;
            if (this.f3444i.f(v2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        throw new C0068o();
    }
}
