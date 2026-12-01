package p027k0;

import F1.InterfaceC0075w;
import android.view.Choreographer;
import p000a.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends i implements e {
    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new Z(2, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((Z) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a.V(obj);
        return Choreographer.getInstance();
    }
}
