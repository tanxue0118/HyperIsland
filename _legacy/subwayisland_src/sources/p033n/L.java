package p033n;

import C.A0;
import C.C0034r0;
import F1.AbstractC0077y;
import T.c;
import T.p;
import T.r;
import T.s;
import p000a.a;
import p024j0.AbstractC0174i;
import p024j0.InterfaceC0177l;
import p024j0.X;
import p024j0.k0;
import p040q.d;
import p040q.e;
import p040q.i;
import p041q0.g;
import p041q0.h;
import p041q0.o;
import p041q0.q;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class L extends AbstractC0174i implements c, k0, InterfaceC0177l, p {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r f3907s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final J f3908t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final M f3909u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final N f3910v;

    public L(i iVar) {
        J j2 = new J();
        j2.f3903q = iVar;
        v0(j2);
        this.f3908t = j2;
        M m2 = new M();
        v0(m2);
        this.f3909u = m2;
        N n2 = new N();
        v0(n2);
        this.f3910v = n2;
        v0(new s());
    }

    @Override // T.c
    public final void H(r rVar) {
        O oV0;
        if (w1.i.a(this.f3907s, rVar)) {
            return;
        }
        boolean zA = rVar.a();
        if (zA) {
            AbstractC0077y.o(k0(), null, 0, new K(this, null), 3);
        }
        if (this.f1557p) {
            p004b0.c.H(this);
        }
        J j2 = this.f3908t;
        i iVar = j2.f3903q;
        if (iVar != null) {
            if (zA) {
                d dVar = j2.f3904r;
                if (dVar != null) {
                    j2.v0(iVar, new e(dVar));
                    j2.f3904r = null;
                }
                d dVar2 = new d();
                j2.v0(iVar, dVar2);
                j2.f3904r = dVar2;
            } else {
                d dVar3 = j2.f3904r;
                if (dVar3 != null) {
                    j2.v0(iVar, new e(dVar3));
                    j2.f3904r = null;
                }
            }
        }
        N n2 = this.f3910v;
        if (zA != n2.f3912q) {
            if (zA) {
                X x2 = n2.f3913r;
                if (x2 != null && x2.C0().f1557p && (oV0 = n2.v0()) != null) {
                    oV0.v0(n2.f3913r);
                }
            } else {
                O oV1 = n2.v0();
                if (oV1 != null) {
                    oV1.v0(null);
                }
            }
            n2.f3912q = zA;
        }
        M m2 = this.f3909u;
        if (zA) {
            m2.getClass();
            t tVar = new t();
            a.D(m2, new A0(tVar, 9, m2));
            if (tVar.f5165d != null) {
                throw new ClassCastException();
            }
        }
        m2.getClass();
        this.f3907s = rVar;
    }

    @Override // p024j0.k0
    public final void U(h hVar) {
        r rVar = this.f3907s;
        boolean z2 = false;
        if (rVar != null && rVar.a()) {
            z2 = true;
        }
        C1.c[] cVarArr = q.f4596a;
        p041q0.r rVar2 = o.f4579k;
        C1.c cVar = q.f4596a[4];
        rVar2.a(hVar, Boolean.valueOf(z2));
        hVar.c(g.f4535s, new p041q0.a(null, new C0034r0(16, this)));
    }

    @Override // p024j0.InterfaceC0177l
    public final void h0(X x2) {
        this.f3910v.h0(x2);
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    public final void y0(i iVar) {
        d dVar;
        J j2 = this.f3908t;
        if (w1.i.a(j2.f3903q, iVar)) {
            return;
        }
        i iVar2 = j2.f3903q;
        if (iVar2 != null && (dVar = j2.f3904r) != null) {
            iVar2.b(new e(dVar));
        }
        j2.f3904r = null;
        j2.f3903q = iVar;
    }
}
