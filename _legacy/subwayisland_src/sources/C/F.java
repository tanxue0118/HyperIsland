package C;

import F1.InterfaceC0075w;
import android.view.Choreographer;

/* JADX INFO: loaded from: classes.dex */
public final class F extends p1.i implements v1.e {
    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        return new F(2, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((F) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        p000a.a.V(obj);
        return Choreographer.getInstance();
    }
}
