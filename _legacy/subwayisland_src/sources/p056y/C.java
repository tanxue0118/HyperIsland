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
public final class C extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5393h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a f5394i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ K f5395j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(a aVar, K k2, d dVar) {
        super(2, dVar);
        this.f5394i = aVar;
        this.f5395j = k2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C(this.f5394i, this.f5395j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f5393h;
        if (i2 == 0) {
            p000a.a.V(obj);
            C0245d c0245d = (C0245d) this.f5394i.f1943c;
            Float f = new Float(0.0f);
            this.f5393h = 1;
            if (C0245d.b(c0245d, f, this.f5395j, this) == aVar) {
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
