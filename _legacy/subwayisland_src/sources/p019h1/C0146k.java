package p019h1;

import F1.InterfaceC0075w;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.a;
import v1.e;

/* JADX INFO: renamed from: h1.k, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0146k extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f2860h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0146k(a aVar, d dVar) {
        super(2, dVar);
        this.f2860h = aVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0146k(this.f2860h, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        C0146k c0146k = (C0146k) b((InterfaceC0075w) obj, (d) obj2);
        l lVar = l.f3281a;
        c0146k.k(lVar);
        return lVar;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        p000a.a.V(obj);
        this.f2860h.d();
        return l.f3281a;
    }
}
