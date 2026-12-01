package p033n;

import A0.i;
import C.C0005c0;
import C.C0006d;
import C.C0029o0;
import C.L;
import E0.b;
import F1.AbstractC0077y;
import O.n;
import U.f;
import android.view.View;
import android.widget.Magnifier;
import p000a.a;
import p024j0.B;
import p024j0.InterfaceC0176k;
import p024j0.InterfaceC0177l;
import p024j0.X;
import p024j0.k0;
import p025j1.l;
import p028k1.w;
import p041q0.h;
import p054x.U;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class Z extends n implements InterfaceC0177l, InterfaceC0176k, k0, p024j0.Z {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public View f3925A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public b f3926B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public i f3927C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public L f3929E;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public E0.i f3931G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public H1.b f3932H;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public U f3933q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public c f3934r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public c f3935s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public float f3936t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3937u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public long f3938v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f3939w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public float f3940x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3941y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public e0 f3942z;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C0029o0 f3928D = C0006d.E(null, C0005c0.f);

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public long f3930F = 9205357640488583168L;

    public Z(U u2, c cVar, c cVar2, float f, boolean z2, long j2, float f2, float f3, boolean z3, e0 e0Var) {
        this.f3933q = u2;
        this.f3934r = cVar;
        this.f3935s = cVar2;
        this.f3936t = f;
        this.f3937u = z2;
        this.f3938v = j2;
        this.f3939w = f2;
        this.f3940x = f3;
        this.f3941y = z3;
        this.f3942z = e0Var;
    }

    @Override // p024j0.k0
    public final void U(h hVar) {
        hVar.c(a0.f3946a, new X(this, 1));
    }

    @Override // p024j0.Z
    public final void X() {
        a.D(this, new X(this, 2));
    }

    @Override // p024j0.InterfaceC0176k
    public final void b(B b2) {
        b2.b();
        H1.b bVar = this.f3932H;
        if (bVar != null) {
            bVar.x(l.f3281a);
        }
    }

    @Override // p024j0.InterfaceC0177l
    public final void h0(X x2) {
        this.f3928D.setValue(x2);
    }

    @Override // O.n
    public final void o0() {
        X();
        this.f3932H = H1.i.a(0, 0, 7);
        AbstractC0077y.o(k0(), null, 0, new Y(this, null), 3);
    }

    @Override // O.n
    public final void p0() {
        i iVar = this.f3927C;
        if (iVar != null) {
            ((Magnifier) iVar.f33e).dismiss();
        }
        this.f3927C = null;
    }

    public final long v0() {
        if (this.f3929E == null) {
            this.f3929E = C0006d.y(new X(this, 0));
        }
        L l2 = this.f3929E;
        if (l2 != null) {
            return ((U.c) l2.getValue()).f1681a;
        }
        return 9205357640488583168L;
    }

    public final void w0() {
        i iVar;
        i iVar2 = this.f3927C;
        if (iVar2 != null) {
            ((Magnifier) iVar2.f33e).dismiss();
        }
        View viewO = this.f3925A;
        if (viewO == null) {
            viewO = p004b0.c.O(this);
        }
        this.f3925A = viewO;
        b bVar = this.f3926B;
        if (bVar == null) {
            bVar = a.L(this).f3266u;
        }
        this.f3926B = bVar;
        e0 e0Var = this.f3942z;
        boolean z2 = this.f3937u;
        long j2 = this.f3938v;
        float f = this.f3939w;
        float f2 = this.f3940x;
        boolean z3 = this.f3941y;
        float f3 = this.f3936t;
        e0Var.getClass();
        if (z2) {
            iVar = new i(24, new Magnifier(viewO));
        } else {
            long jZ = bVar.Z(j2);
            float fJ0 = bVar.j0(f);
            float fJ1 = bVar.j0(f2);
            Magnifier.Builder builder = new Magnifier.Builder(viewO);
            if (jZ != 9205357640488583168L) {
                builder.setSize(w.N(f.d(jZ)), w.N(f.b(jZ)));
            }
            if (!Float.isNaN(fJ0)) {
                builder.setCornerRadius(fJ0);
            }
            if (!Float.isNaN(fJ1)) {
                builder.setElevation(fJ1);
            }
            if (!Float.isNaN(f3)) {
                builder.setInitialZoom(f3);
            }
            builder.setClippingEnabled(z3);
            iVar = new i(24, builder.build());
        }
        this.f3927C = iVar;
        y0();
    }

    public final void x0() {
        b bVar = this.f3926B;
        if (bVar == null) {
            bVar = a.L(this).f3266u;
            this.f3926B = bVar;
        }
        long j2 = ((U.c) this.f3933q.j(bVar)).f1681a;
        long jH = 9205357640488583168L;
        if (!a.A(j2) || !a.A(v0())) {
            this.f3930F = 9205357640488583168L;
            i iVar = this.f3927C;
            if (iVar != null) {
                ((Magnifier) iVar.f33e).dismiss();
                return;
            }
            return;
        }
        this.f3930F = U.c.h(v0(), j2);
        c cVar = this.f3934r;
        if (cVar != null) {
            long j3 = ((U.c) cVar.j(bVar)).f1681a;
            U.c cVar2 = new U.c(j3);
            if (!a.A(j3)) {
                cVar2 = null;
            }
            if (cVar2 != null) {
                jH = U.c.h(v0(), cVar2.f1681a);
            }
        }
        if (this.f3927C == null) {
            w0();
        }
        i iVar2 = this.f3927C;
        if (iVar2 != null) {
            long j4 = this.f3930F;
            float f = this.f3936t;
            iVar2.getClass();
            boolean zIsNaN = Float.isNaN(f);
            Magnifier magnifier = (Magnifier) iVar2.f33e;
            if (!zIsNaN) {
                magnifier.setZoom(f);
            }
            if (a.A(jH)) {
                magnifier.show(U.c.d(j4), U.c.e(j4), U.c.d(jH), U.c.e(jH));
            } else {
                magnifier.show(U.c.d(j4), U.c.e(j4));
            }
        }
        y0();
    }

    public final void y0() {
        b bVar;
        i iVar = this.f3927C;
        if (iVar == null || (bVar = this.f3926B) == null) {
            return;
        }
        Magnifier magnifier = (Magnifier) iVar.f33e;
        long jB = w.b(magnifier.getWidth(), magnifier.getHeight());
        E0.i iVar2 = this.f3931G;
        if (iVar2 != null && jB == iVar2.f731a) {
            return;
        }
        c cVar = this.f3935s;
        if (cVar != null) {
            cVar.j(new E0.f(bVar.f0(w.Q(w.b(magnifier.getWidth(), magnifier.getHeight())))));
        }
        this.f3931G = new E0.i(w.b(magnifier.getWidth(), magnifier.getHeight()));
    }
}
