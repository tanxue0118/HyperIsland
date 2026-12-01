package S;

import A0.i;
import C.A0;
import O.n;
import p024j0.B;
import p024j0.InterfaceC0176k;
import p024j0.Z;
import p028k1.w;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends n implements Z, a, InterfaceC0176k {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final c f1608q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1609r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public v1.c f1610s;

    public b(c cVar, v1.c cVar2) {
        this.f1608q = cVar;
        this.f1610s = cVar2;
        cVar.f1611d = this;
    }

    @Override // p024j0.InterfaceC0176k
    public final void L() {
        v0();
    }

    @Override // p024j0.Z
    public final void X() {
        v0();
    }

    @Override // S.a
    public final long a() {
        return w.Q(p000a.a.J(this, 128).f);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [v1.c, w1.j] */
    @Override // p024j0.InterfaceC0176k
    public final void b(B b2) {
        boolean z2 = this.f1609r;
        c cVar = this.f1608q;
        if (!z2) {
            cVar.f1612e = null;
            p000a.a.D(this, new A0(this, 1, cVar));
            if (cVar.f1612e == null) {
                p000a.a.U("DrawResult not defined, did you forget to call onDraw?");
                throw null;
            }
            this.f1609r = true;
        }
        i iVar = cVar.f1612e;
        w1.i.b(iVar);
        ((j) iVar.f33e).j(b2);
    }

    @Override // S.a
    public final E0.b c() {
        return p000a.a.L(this).f3266u;
    }

    @Override // S.a
    public final E0.j getLayoutDirection() {
        return p000a.a.L(this).f3267v;
    }

    @Override // O.n
    public final void p0() {
    }

    public final void v0() {
        this.f1609r = false;
        this.f1608q.f1612e = null;
        p000a.a.x(this);
    }
}
