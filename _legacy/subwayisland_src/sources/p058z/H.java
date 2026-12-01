package p058z;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p030m.C0245d;
import p030m.InterfaceC0251j;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class H extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5552h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ K f5553i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f5554j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(K k2, float f, d dVar) {
        super(2, dVar);
        this.f5553i = k2;
        this.f5554j = f;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new H(this.f5553i, this.f5554j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((H) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5552h;
        if (i2 == 0) {
            p000a.a.V(obj);
            K k2 = this.f5553i;
            C0245d c0245d = k2.f5564u;
            if (c0245d != null) {
                Float f = new Float(this.f5554j);
                InterfaceC0251j interfaceC0251j = k2.f5562s ? androidx.compose.material3.a.f : androidx.compose.material3.a.f2153g;
                this.f5552h = 1;
                obj = C0245d.b(c0245d, f, interfaceC0251j, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return l.f3281a;
        }
        if (i2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        p000a.a.V(obj);
        return l.f3281a;
    }
}
