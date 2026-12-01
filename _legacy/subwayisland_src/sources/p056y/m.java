package p056y;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import p000a.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class m extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f5441h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f5442i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(p pVar, d dVar) {
        super(2, dVar);
        this.f5442i = pVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        m mVar = new m(this.f5442i, dVar);
        mVar.f5441h = obj;
        return mVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((m) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f5441h;
        p pVar = this.f5442i;
        AbstractC0077y.o(interfaceC0075w, null, 0, new j(pVar, null), 3);
        AbstractC0077y.o(interfaceC0075w, null, 0, new k(pVar, null), 3);
        return AbstractC0077y.o(interfaceC0075w, null, 0, new l(pVar, null), 3);
    }
}
