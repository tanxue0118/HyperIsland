package p033n;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import p000a.a;
import p025j1.l;
import p035n1.d;
import p040q.f;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0263g extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0281z f3987h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0263g(C0281z c0281z, d dVar) {
        super(2, dVar);
        this.f3987h = c0281z;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0263g(this.f3987h, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) throws Throwable {
        C0263g c0263g = (C0263g) b((InterfaceC0075w) obj, (d) obj2);
        l lVar = l.f3281a;
        c0263g.k(lVar);
        return lVar;
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        C0281z c0281z = this.f3987h;
        if (c0281z.f4073D == null) {
            f fVar = new f();
            p040q.i iVar = c0281z.f4079s;
            if (iVar != null) {
                AbstractC0077y.o(c0281z.k0(), null, 0, new C0257a(iVar, fVar, null), 3);
            }
            c0281z.f4073D = fVar;
        }
        return l.f3281a;
    }
}
