package p056y;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import p000a.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class o extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f5445h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ p f5446i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(p pVar, d dVar) {
        super(2, dVar);
        this.f5446i = pVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        o oVar = new o(this.f5446i, dVar);
        oVar.f5445h = obj;
        return oVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((o) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        return AbstractC0077y.o((InterfaceC0075w) this.f5445h, null, 0, new n(this.f5446i, null), 3);
    }
}
