package p033n;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import p000a.a;
import p025j1.l;
import p035n1.d;
import p040q.f;
import p040q.g;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0264h extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0281z f3989h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0264h(C0281z c0281z, d dVar) {
        super(2, dVar);
        this.f3989h = c0281z;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0264h(this.f3989h, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        C0264h c0264h = (C0264h) b((InterfaceC0075w) obj, (d) obj2);
        l lVar = l.f3281a;
        c0264h.k(lVar);
        return lVar;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        C0281z c0281z = this.f3989h;
        f fVar = c0281z.f4073D;
        if (fVar != null) {
            g gVar = new g(fVar);
            p040q.i iVar = c0281z.f4079s;
            if (iVar != null) {
                AbstractC0077y.o(c0281z.k0(), null, 0, new C0258b(iVar, gVar, null), 3);
            }
            c0281z.f4073D = null;
        }
        return l.f3281a;
    }
}
