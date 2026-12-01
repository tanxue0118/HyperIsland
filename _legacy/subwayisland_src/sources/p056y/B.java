package p056y;

import F1.InterfaceC0075w;
import Y.a;
import p025j1.l;
import p030m.C0245d;
import p030m.K;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class B extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5389h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f5390i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f5391j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ K f5392k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(a aVar, float f, K k2, d dVar) {
        super(2, dVar);
        this.f5390i = aVar;
        this.f5391j = f;
        this.f5392k = k2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new B(this.f5390i, this.f5391j, this.f5392k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((B) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f5389h;
        if (i2 == 0) {
            p000a.a.V(obj);
            C0245d c0245d = (C0245d) this.f5390i.f1943c;
            Float f = new Float(this.f5391j);
            this.f5389h = 1;
            if (C0245d.b(c0245d, f, this.f5392k, this) == aVar) {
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
