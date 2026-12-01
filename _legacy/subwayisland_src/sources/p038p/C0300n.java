package p038p;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p031m0.b;
import p033n.c0;
import p033n.d0;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: p.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0300n extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4363h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b f4364i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f4365j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ p0 f4366k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0300n(b bVar, int i2, p0 p0Var, d dVar) {
        super(2, dVar);
        this.f4364i = bVar;
        this.f4365j = i2;
        this.f4366k = p0Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0300n(this.f4364i, this.f4365j, this.f4366k, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0300n) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4363h;
        if (i2 == 0) {
            p000a.a.V(obj);
            b bVar = this.f4364i;
            d0 d0Var = (d0) bVar.f3870c;
            C0301o c0301o = (C0301o) bVar.f3869b;
            C0299m c0299m = new C0299m(bVar, this.f4366k, null);
            this.f4363h = 1;
            d0Var.getClass();
            if (AbstractC0077y.c(new c0(this.f4365j, d0Var, c0299m, c0301o, null), this) == aVar) {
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
