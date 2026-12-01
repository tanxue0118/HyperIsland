package p054x;

import F1.InterfaceC0075w;
import U.c;
import o1.a;
import p025j1.l;
import p030m.C0245d;
import p030m.E;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class N extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5213h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0245d f5214i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f5215j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public N(C0245d c0245d, long j2, d dVar) {
        super(2, dVar);
        this.f5214i = c0245d;
        this.f5215j = j2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new N(this.f5214i, this.f5215j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((N) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5213h;
        if (i2 == 0) {
            p000a.a.V(obj);
            c cVar = new c(this.f5215j);
            E e2 = P.f5223d;
            this.f5213h = 1;
            if (C0245d.b(this.f5214i, cVar, e2, this) == aVar) {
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
