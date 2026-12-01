package p050v;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import p000a.a;
import p010d0.D;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class l extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f4980h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f4981i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f4982j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l(D d2, q qVar, d dVar) {
        super(2, dVar);
        this.f4981i = d2;
        this.f4982j = qVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        l lVar = new l(this.f4981i, this.f4982j, dVar);
        lVar.f4980h = obj;
        return lVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((l) b((InterfaceC0075w) obj, (d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f4980h;
        D d2 = this.f4981i;
        q qVar = this.f4982j;
        AbstractC0077y.o(interfaceC0075w, null, 4, new j(d2, qVar, null), 1);
        return AbstractC0077y.o(interfaceC0075w, null, 4, new k(d2, qVar, null), 1);
    }
}
