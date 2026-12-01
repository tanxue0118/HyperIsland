package p038p;

import B0.b;
import C.C0012g;
import F1.AbstractC0077y;
import I0.k;
import o1.a;
import p010d0.D;
import p012e0.c;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class E extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4194h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4195i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i0 f4196j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(i0 i0Var, d dVar) {
        super(2, dVar);
        this.f4196j = i0Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        E e2 = new E(this.f4196j, dVar);
        e2.f4195i = obj;
        return e2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((E) b((D) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4194h;
        if (i2 == 0) {
            p000a.a.V(obj);
            D d2 = (D) this.f4195i;
            c cVar = new c();
            i0 i0Var = this.f4196j;
            int i3 = 1;
            C c2 = new C(i0Var, d2, new b(i0Var, 3, cVar), new C0012g(cVar, 18, i0Var), new D(i0Var, 0), new D(i0Var, i3), new k(cVar, i3, i0Var), null);
            this.f4194h = 1;
            if (AbstractC0077y.c(c2, this) == aVar) {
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
