package C;

import F1.AbstractC0077y;
import F1.C0059f;
import android.view.Choreographer;
import p033n.AbstractC0274s;
import p033n.AbstractC0278w;

/* JADX INFO: loaded from: classes.dex */
public final class I implements InterfaceC0007d0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final I f329d = new I();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Choreographer f330e;

    static {
        M1.d dVar = F1.E.f771a;
        f330e = (Choreographer) AbstractC0077y.r(K1.n.f1331a.f882i, new F(2, null));
    }

    @Override // p035n1.i
    public final p035n1.g k(p035n1.h hVar) {
        return AbstractC0274s.f(this, hVar);
    }

    @Override // p035n1.i
    public final p035n1.i o(p035n1.h hVar) {
        return AbstractC0274s.j(this, hVar);
    }

    @Override // C.InterfaceC0007d0
    public final Object p(v1.c cVar, p035n1.d dVar) {
        C0059f c0059f = new C0059f(1, AbstractC0278w.k(dVar));
        c0059f.r();
        H h2 = new H(c0059f, cVar);
        f330e.postFrameCallback(h2);
        c0059f.t(new G(0, h2));
        return c0059f.p();
    }

    @Override // p035n1.i
    public final Object s(Object obj, v1.e eVar) {
        return eVar.g(obj, this);
    }

    @Override // p035n1.i
    public final p035n1.i t(p035n1.i iVar) {
        return AbstractC0274s.k(this, iVar);
    }
}
