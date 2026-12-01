package p044s;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import p024j0.D;
import p024j0.X;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4690h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f f4691i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ X f4692j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ j f4693k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ D f4694l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(f fVar, X x2, a aVar, D d2, d dVar) {
        super(2, dVar);
        this.f4691i = fVar;
        this.f4692j = x2;
        this.f4693k = (j) aVar;
        this.f4694l = d2;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [v1.a, w1.j] */
    @Override // p1.a
    public final d b(Object obj, d dVar) {
        ?? r3 = this.f4693k;
        D d2 = this.f4694l;
        e eVar = new e(this.f4691i, this.f4692j, r3, d2, dVar);
        eVar.f4690h = obj;
        return eVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((e) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [v1.a, w1.j] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        p000a.a.V(obj);
        InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f4690h;
        X x2 = this.f4692j;
        ?? r2 = this.f4693k;
        f fVar = this.f4691i;
        AbstractC0077y.o(interfaceC0075w, null, 0, new c(fVar, x2, r2, null), 3);
        return AbstractC0077y.o(interfaceC0075w, null, 0, new d(fVar, this.f4694l, null), 3);
    }
}
