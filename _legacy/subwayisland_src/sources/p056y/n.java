package p056y;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p030m.AbstractC0246e;
import p030m.C0245d;
import p030m.K;
import p030m.v;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class n extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5443h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f5444i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(p pVar, d dVar) {
        super(2, dVar);
        this.f5444i = pVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new n(this.f5444i, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((n) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5443h;
        if (i2 == 0) {
            p000a.a.V(obj);
            p pVar = this.f5444i;
            Float f = new Float(0.0f);
            K kH = AbstractC0246e.h(150, v.f3857b);
            this.f5443h = 1;
            if (C0245d.b(pVar.f, f, kH, this) == aVar) {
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
