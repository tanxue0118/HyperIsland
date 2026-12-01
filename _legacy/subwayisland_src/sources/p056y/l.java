package p056y;

import F1.InterfaceC0075w;
import o1.a;
import p030m.AbstractC0246e;
import p030m.C0245d;
import p030m.K;
import p030m.v;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5439h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f5440i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(p pVar, d dVar) {
        super(2, dVar);
        this.f5440i = pVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new l(this.f5440i, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((l) b((InterfaceC0075w) obj, (d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5439h;
        if (i2 == 0) {
            p000a.a.V(obj);
            C0245d c0245d = this.f5440i.f5453h;
            Float f = new Float(1.0f);
            K kH = AbstractC0246e.h(225, v.f3857b);
            this.f5439h = 1;
            if (C0245d.b(c0245d, f, kH, this) == aVar) {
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
