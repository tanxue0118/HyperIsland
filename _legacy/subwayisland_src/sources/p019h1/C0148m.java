package p019h1;

import F1.InterfaceC0075w;
import p000a.a;
import p016g1.j;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: h1.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0148m extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f2862h;

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0148m c0148m = new C0148m(2, dVar);
        c0148m.f2862h = obj;
        return c0148m;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0148m) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        Object objK;
        a.V(obj);
        try {
            objK = p016g1.l.a();
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA == null) {
            return objK;
        }
        return new j("", "error", "读取异常：" + thA.getMessage());
    }
}
