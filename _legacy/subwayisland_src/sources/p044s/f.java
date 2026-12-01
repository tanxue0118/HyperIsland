package p044s;

import F1.AbstractC0077y;
import O.n;
import U.d;
import p018h0.j;
import p024j0.D;
import p024j0.X;
import p024j0.n0;
import p024j0.r;
import p025j1.l;
import p038p.C0297k;
import p1.i;
import v1.a;

/* JADX INFO: loaded from: classes.dex */
public final class f extends n implements a, r, n0 {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final A0.n f4695s = new A0.n(20, false);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public C0297k f4696q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f4697r;

    public static final d v0(f fVar, X x2, a aVar) {
        d dVar;
        if (!fVar.f1557p || !fVar.f4697r) {
            return null;
        }
        X xK = p000a.a.K(fVar);
        if (!x2.C0().f1557p) {
            x2 = null;
        }
        if (x2 == null || (dVar = (d) aVar.d()) == null) {
            return null;
        }
        d dVarN = xK.N(x2, false);
        return dVar.f(p000a.a.b(dVarN.f1683a, dVarN.f1684b));
    }

    @Override // p024j0.r
    public final void A(j jVar) {
        this.f4697r = true;
    }

    @Override // p024j0.n0
    public final Object M() {
        return f4695s;
    }

    @Override // p044s.a
    public final Object R(X x2, a aVar, i iVar) {
        Object objC = AbstractC0077y.c(new e(this, x2, aVar, new D(this, x2, aVar), null), iVar);
        return objC == o1.a.f4158d ? objC : l.f3281a;
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }
}
