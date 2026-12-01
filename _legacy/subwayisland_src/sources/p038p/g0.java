package p038p;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class g0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4290h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f4291i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f4292j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ float f4293k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(i0 i0Var, float f, float f2, d dVar) {
        super(2, dVar);
        this.f4291i = i0Var;
        this.f4292j = f;
        this.f4293k = f2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new g0(this.f4291i, this.f4292j, this.f4293k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((g0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4290h;
        if (i2 == 0) {
            p000a.a.V(obj);
            q0 q0Var = this.f4291i.f4310F;
            long jB = p000a.a.b(this.f4292j, this.f4293k);
            this.f4290h = 1;
            if (androidx.compose.foundation.gestures.a.a(q0Var, jB, this) == aVar) {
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
