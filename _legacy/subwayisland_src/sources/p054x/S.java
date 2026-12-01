package p054x;

import o1.a;
import p010d0.B;
import p010d0.j;
import p010d0.s;
import p025j1.l;
import p035n1.d;
import p038p.A0;
import p1.h;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class S extends h implements e {
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f5225g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ U f5226h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public S(U u2, d dVar) {
        super(dVar);
        this.f5226h = u2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        S s2 = new S(this.f5226h, dVar);
        s2.f5225g = obj;
        return s2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((S) b((B) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f;
        if (i2 == 0) {
            p000a.a.V(obj);
            B b2 = (B) this.f5225g;
            this.f = 1;
            obj = A0.c(b2, j.f2450e, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        if (((s) obj) != null) {
            ((C0350w) this.f5226h.f).d();
        }
        return l.f3281a;
    }
}
