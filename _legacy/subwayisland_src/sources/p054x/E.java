package p054x;

import M.x;
import o1.a;
import p010d0.D;
import p025j1.l;
import p027k0.I0;
import p032m1.b;
import p035n1.d;
import p052w.j;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class E extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5179h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f5180i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ j f5181j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p052w.i f5182k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public E(j jVar, p052w.i iVar, d dVar) {
        super(2, dVar);
        this.f5181j = jVar;
        this.f5182k = iVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        E e2 = new E(this.f5181j, this.f5182k, dVar);
        e2.f5180i = obj;
        return e2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((E) b((D) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5179h;
        if (i2 == 0) {
            p000a.a.V(obj);
            D d2 = (D) this.f5180i;
            d2.getClass();
            I0 i3 = p000a.a.L(d2).f3268w;
            x xVar = new x();
            xVar.f1454b = i3;
            D d3 = new D(this.f5181j, xVar, this.f5182k, null);
            this.f5179h = 1;
            if (b.d(d2, d3, this) == aVar) {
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
