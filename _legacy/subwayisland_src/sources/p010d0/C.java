package p010d0;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class C extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f2412h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f2413i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(D d2, d dVar) {
        super(2, dVar);
        this.f2413i = d2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C(this.f2413i, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f2412h;
        if (i2 == 0) {
            p000a.a.V(obj);
            D d2 = this.f2413i;
            e eVar = d2.f2417t;
            this.f2412h = 1;
            if (eVar.g(d2, this) == aVar) {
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
