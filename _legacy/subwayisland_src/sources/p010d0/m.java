package p010d0;

import O.n;
import R.c;
import p000a.a;
import p024j0.InterfaceC0172g;
import p024j0.i0;
import p024j0.n0;
import p025j1.l;
import p027k0.AbstractC0214l0;
import p027k0.C0226s;
import p027k0.N;
import p028k1.w;
import p050v.i;
import w1.p;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n implements n0, i0, InterfaceC0172g {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f2453q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f2454r;

    @Override // p024j0.i0
    public final void J(i iVar, j jVar, long j2) {
        if (jVar == j.f2450e) {
            if (q.d(iVar.f2448d, 4)) {
                this.f2454r = true;
                w0();
            } else if (q.d(iVar.f2448d, 5)) {
                x0();
            }
        }
    }

    @Override // p024j0.n0
    public final /* bridge */ /* synthetic */ Object M() {
        return "androidx.compose.ui.input.pointer.PointerHoverIcon";
    }

    @Override // p024j0.i0
    public final void n() {
        x0();
    }

    @Override // O.n
    public final void p0() {
        x0();
    }

    public final void v0() {
        C0123a c0123a = i.f4973b;
        t tVar = new t();
        a.X(this, new l(tVar, 2));
        p pVar = (p) w.u(this, AbstractC0214l0.f3553s);
        if (pVar != null) {
            N.f3390a.a(((C0226s) pVar).f3578a, c0123a);
        }
    }

    public final void w0() {
        p pVar = new p();
        pVar.f5161d = true;
        if (!this.f2453q) {
            a.Y(this, new c(pVar, 1));
        }
        if (pVar.f5161d) {
            v0();
        }
    }

    public final void x0() {
        l lVar;
        p pVar;
        if (this.f2454r) {
            this.f2454r = false;
            if (this.f1557p) {
                t tVar = new t();
                a.X(this, new l(tVar, 0));
                m mVar = (m) tVar.f5165d;
                if (mVar != null) {
                    mVar.v0();
                    lVar = l.f3281a;
                } else {
                    lVar = null;
                }
                if (lVar != null || (pVar = (p) w.u(this, AbstractC0214l0.f3553s)) == null) {
                    return;
                }
                o.f2456a.getClass();
                N.f3390a.a(((C0226s) pVar).f3578a, q.f2457a);
            }
        }
    }
}
