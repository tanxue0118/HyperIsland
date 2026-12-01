package p033n;

import F1.F;
import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p040q.h;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class I extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3899h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p040q.i f3900i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f3901j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ F f3902k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public I(p040q.i iVar, h hVar, F f, d dVar) {
        super(2, dVar);
        this.f3900i = iVar;
        this.f3901j = hVar;
        this.f3902k = f;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new I(this.f3900i, this.f3901j, this.f3902k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((I) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3899h;
        if (i2 == 0) {
            p000a.a.V(obj);
            this.f3899h = 1;
            if (this.f3900i.a(this.f3901j, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        F f = this.f3902k;
        if (f != null) {
            f.a();
        }
        return l.f3281a;
    }
}
