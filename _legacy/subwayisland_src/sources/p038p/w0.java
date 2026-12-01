package p038p;

import F1.InterfaceC0075w;
import p000a.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class w0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ P f4415h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(P p2, d dVar) {
        super(2, dVar);
        this.f4415h = p2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new w0(this.f4415h, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        w0 w0Var = (w0) b((InterfaceC0075w) obj, (d) obj2);
        l lVar = l.f3281a;
        w0Var.k(lVar);
        return lVar;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        P p2 = this.f4415h;
        p2.f4244e = true;
        p2.f4245g.d(null);
        return l.f3281a;
    }
}
