package p024j0;

import A0.e;
import C.AbstractC0026n;
import C.G;
import E.d;
import E0.a;
import E0.g;
import p018h0.m;
import p018h0.v;
import p027k0.C0234w;
import p028k1.w;
import p030m.AbstractC0248g;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class F extends v implements m, InterfaceC0166a, P {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3037i;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3041m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3042n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public a f3043o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public c f3045q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3046r;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public boolean f3050v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public Object f3052x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3053y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final /* synthetic */ H f3054z;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3038j = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3039k = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f3040l = 3;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public long f3044p = 0;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public final A f3047s = new A(this, 1);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final d f3048t = new d(new F[16]);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3049u = true;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f3051w = true;

    public F(H h2) {
        this.f3054z = h2;
        this.f3052x = h2.f3096q.f3073s;
    }

    @Override // p024j0.InterfaceC0166a
    public final C0181p A() {
        return (C0181p) this.f3054z.f3081a.f3271z.f549c;
    }

    @Override // p024j0.InterfaceC0166a
    public final void E() {
        C0190z.H(this.f3054z.f3081a, false, 7);
    }

    @Override // p018h0.v, p018h0.m
    public final Object H() {
        return this.f3052x;
    }

    @Override // p018h0.m
    public final int J(int i2) {
        e0();
        L lA0 = this.f3054z.a().A0();
        i.b(lA0);
        return lA0.J(i2);
    }

    @Override // p018h0.m
    public final int L(int i2) {
        e0();
        L lA0 = this.f3054z.a().A0();
        i.b(lA0);
        return lA0.L(i2);
    }

    @Override // p024j0.InterfaceC0166a
    public final void M(G g2) {
        d dVarT = this.f3054z.f3081a.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                F f = ((C0190z) objArr[i3]).f3239A.f3097r;
                i.b(f);
                g2.j(f);
                i3++;
            } while (i3 < i2);
        }
    }

    @Override // p018h0.v
    public final void R(long j2, float f, c cVar) {
        i0(j2, cVar);
    }

    public final void X() {
        boolean z2 = this.f3046r;
        this.f3046r = true;
        H h2 = this.f3054z;
        if (!z2 && h2.f) {
            C0190z.H(h2.f3081a, true, 6);
        }
        d dVarT = h2.f3081a.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z = (C0190z) objArr[i3];
                F f = c0190z.f3239A.f3097r;
                if (f == null) {
                    throw new IllegalArgumentException("Error: Child node's lookahead pass delegate cannot be null when in a lookahead scope.");
                }
                if (f.f3039k != Integer.MAX_VALUE) {
                    f.X();
                    C0190z.K(c0190z);
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void Y() {
        if (this.f3046r) {
            int i2 = 0;
            this.f3046r = false;
            d dVarT = this.f3054z.f3081a.t();
            int i3 = dVarT.f;
            if (i3 > 0) {
                Object[] objArr = dVarT.f706d;
                do {
                    F f = ((C0190z) objArr[i2]).f3239A.f3097r;
                    i.b(f);
                    f.Y();
                    i2++;
                } while (i2 < i3);
            }
        }
    }

    public final void a0() {
        d dVarT;
        int i2;
        H h2 = this.f3054z;
        if (h2.f3095p <= 0 || (i2 = (dVarT = h2.f3081a.t()).f) <= 0) {
            return;
        }
        Object[] objArr = dVarT.f706d;
        int i3 = 0;
        do {
            C0190z c0190z = (C0190z) objArr[i3];
            H h3 = c0190z.f3239A;
            if ((h3.f3093n || h3.f3094o) && !h3.f3086g) {
                c0190z.G(false);
            }
            F f = h3.f3097r;
            if (f != null) {
                f.a0();
            }
            i3++;
        } while (i3 < i2);
    }

    @Override // p024j0.InterfaceC0166a
    public final A b() {
        return this.f3047s;
    }

    public final void e0() {
        int i2;
        H h2 = this.f3054z;
        C0190z.H(h2.f3081a, false, 7);
        C0190z c0190z = h2.f3081a;
        C0190z c0190zQ = c0190z.q();
        if (c0190zQ == null || c0190z.f3248J != 3) {
            return;
        }
        int iB = AbstractC0248g.b(c0190zQ.f3239A.f3082b);
        if (iB != 0) {
            i2 = 2;
            if (iB != 2) {
                i2 = c0190zQ.f3248J;
            }
        } else {
            i2 = 1;
        }
        c0190z.f3248J = i2;
    }

    @Override // p018h0.m
    public final v f(long j2) {
        H h2 = this.f3054z;
        C0190z c0190zQ = h2.f3081a.q();
        int i2 = c0190zQ != null ? c0190zQ.f3239A.f3082b : 0;
        int i3 = 2;
        C0190z c0190z = h2.f3081a;
        if (i2 != 2) {
            C0190z c0190zQ2 = c0190z.q();
            if (c0190zQ2 != null) {
                int i4 = c0190zQ2.f3239A.f3082b;
            }
        }
        C0190z c0190zQ3 = c0190z.q();
        if (c0190zQ3 == null) {
            this.f3040l = 3;
        } else {
            if (this.f3040l != 3 && !c0190z.f3270y) {
                p000a.a.T("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            H h3 = c0190zQ3.f3239A;
            int iB = AbstractC0248g.b(h3.f3082b);
            if (iB == 0 || iB == 1) {
                i3 = 1;
            } else if (iB != 2 && iB != 3) {
                throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0026n.q(h3.f3082b)));
            }
            this.f3040l = i3;
        }
        if (c0190z.f3248J == 3) {
            c0190z.f();
        }
        k0(j2);
        return this;
    }

    @Override // p018h0.m
    public final int g(int i2) {
        e0();
        L lA0 = this.f3054z.a().A0();
        i.b(lA0);
        return lA0.g(i2);
    }

    public final void h0() {
        H h2;
        int i2;
        this.f3053y = true;
        C0190z c0190zQ = this.f3054z.f3081a.q();
        if (!this.f3046r) {
            X();
            if (this.f3037i && c0190zQ != null) {
                c0190zQ.G(false);
            }
        }
        if (c0190zQ == null) {
            this.f3039k = 0;
        } else if (!this.f3037i && ((i2 = (h2 = c0190zQ.f3239A).f3082b) == 3 || i2 == 4)) {
            if (this.f3039k != Integer.MAX_VALUE) {
                p000a.a.T("Place was called on a node which was placed already");
                throw null;
            }
            int i3 = h2.f3088i;
            this.f3039k = i3;
            h2.f3088i = i3 + 1;
        }
        u();
    }

    public final void i0(long j2, c cVar) {
        H h2 = this.f3054z;
        if (h2.f3081a.f3247I) {
            p000a.a.S("place is called on a deactivated node");
            throw null;
        }
        h2.f3082b = 4;
        this.f3041m = true;
        this.f3053y = false;
        if (j2 != this.f3044p) {
            if (h2.f3094o || h2.f3093n) {
                h2.f3086g = true;
            }
            a0();
        }
        C0190z c0190z = h2.f3081a;
        d0 d0VarA = C.a(c0190z);
        if (h2.f3086g || !this.f3046r) {
            h2.f(false);
            this.f3047s.f3026e = false;
            f0 snapshotObserver = ((C0234w) d0VarA).getSnapshotObserver();
            E e2 = new E(h2, d0VarA, j2);
            snapshotObserver.getClass();
            if (c0190z.f != null) {
                snapshotObserver.a(c0190z, snapshotObserver.f3202g, e2);
            } else {
                snapshotObserver.a(c0190z, snapshotObserver.f, e2);
            }
        } else {
            L lA0 = h2.a().A0();
            i.b(lA0);
            lA0.s0(g.b(j2, lA0.f2763h));
            h0();
        }
        this.f3044p = j2;
        this.f3045q = cVar;
        h2.f3082b = 5;
    }

    @Override // p024j0.P
    public final void k(boolean z2) {
        L lA0;
        H h2 = this.f3054z;
        L lA1 = h2.a().A0();
        if (Boolean.valueOf(z2).equals(lA1 != null ? Boolean.valueOf(lA1.f3113i) : null) || (lA0 = h2.a().A0()) == null) {
            return;
        }
        lA0.f3113i = z2;
    }

    public final boolean k0(long j2) {
        H h2 = this.f3054z;
        C0190z c0190z = h2.f3081a;
        if (c0190z.f3247I) {
            p000a.a.S("measure is called on a deactivated node");
            throw null;
        }
        C0190z c0190zQ = c0190z.q();
        C0190z c0190z2 = h2.f3081a;
        c0190z2.f3270y = c0190z2.f3270y || (c0190zQ != null && c0190zQ.f3270y);
        if (!c0190z2.f3239A.f) {
            a aVar = this.f3043o;
            if (aVar == null ? false : a.b(aVar.f718a, j2)) {
                C0234w c0234w = c0190z2.f3257l;
                if (c0234w != null) {
                    c0234w.k(c0190z2, true);
                }
                c0190z2.L();
                return false;
            }
        }
        this.f3043o = new a(j2);
        U(j2);
        this.f3047s.f3025d = false;
        d dVarT = c0190z2.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                F f = ((C0190z) objArr[i3]).f3239A.f3097r;
                i.b(f);
                f.f3047s.getClass();
                i3++;
            } while (i3 < i2);
        }
        long jB = this.f3042n ? this.f : w.b(Integer.MIN_VALUE, Integer.MIN_VALUE);
        this.f3042n = true;
        L lA0 = h2.a().A0();
        if (!(lA0 != null)) {
            p000a.a.T("Lookahead result from lookaheadRemeasure cannot be null");
            throw null;
        }
        h2.f3082b = 2;
        h2.f = false;
        f0 snapshotObserver = ((C0234w) C.a(c0190z2)).getSnapshotObserver();
        e eVar = new e(h2, j2, 1);
        snapshotObserver.getClass();
        if (c0190z2.f != null) {
            snapshotObserver.a(c0190z2, snapshotObserver.f3198b, eVar);
        } else {
            snapshotObserver.a(c0190z2, snapshotObserver.f3199c, eVar);
        }
        h2.f3086g = true;
        h2.f3087h = true;
        if (p004b0.c.J(c0190z2)) {
            h2.f3084d = true;
            h2.f3085e = true;
        } else {
            h2.f3083c = true;
        }
        h2.f3082b = 5;
        T(w.b(lA0.f2760d, lA0.f2761e));
        return (((int) (jB >> 32)) == lA0.f2760d && ((int) (4294967295L & jB)) == lA0.f2761e) ? false : true;
    }

    @Override // p024j0.InterfaceC0166a
    public final InterfaceC0166a p() {
        H h2;
        C0190z c0190zQ = this.f3054z.f3081a.q();
        if (c0190zQ == null || (h2 = c0190zQ.f3239A) == null) {
            return null;
        }
        return h2.f3097r;
    }

    @Override // p018h0.m
    public final int q(int i2) {
        e0();
        L lA0 = this.f3054z.a().A0();
        i.b(lA0);
        return lA0.q(i2);
    }

    @Override // p024j0.InterfaceC0166a
    public final void requestLayout() {
        this.f3054z.f3081a.G(false);
    }

    @Override // p024j0.InterfaceC0166a
    public final void u() {
        d dVarT;
        int i2;
        this.f3050v = true;
        A a2 = this.f3047s;
        a2.h();
        H h2 = this.f3054z;
        boolean z2 = h2.f3086g;
        C0190z c0190z = h2.f3081a;
        if (z2 && (i2 = (dVarT = c0190z.t()).f) > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z2 = (C0190z) objArr[i3];
                if (c0190z2.f3239A.f && c0190z2.o() == 1) {
                    H h3 = c0190z2.f3239A;
                    F f = h3.f3097r;
                    i.b(f);
                    F f2 = h3.f3097r;
                    a aVar = f2 != null ? f2.f3043o : null;
                    i.b(aVar);
                    if (f.k0(aVar.f718a)) {
                        C0190z.H(c0190z, false, 7);
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        C0180o c0180o = A().f3222M;
        i.b(c0180o);
        if (h2.f3087h || (!c0180o.f3115k && h2.f3086g)) {
            h2.f3086g = false;
            int i4 = h2.f3082b;
            h2.f3082b = 4;
            d0 d0VarA = C.a(c0190z);
            h2.g(false);
            f0 snapshotObserver = ((C0234w) d0VarA).getSnapshotObserver();
            D d2 = new D(this, c0180o, h2, 0);
            snapshotObserver.getClass();
            if (c0190z.f != null) {
                snapshotObserver.a(c0190z, snapshotObserver.f3203h, d2);
            } else {
                snapshotObserver.a(c0190z, snapshotObserver.f3201e, d2);
            }
            h2.f3082b = i4;
            if (h2.f3093n && c0180o.f3115k) {
                requestLayout();
            }
            h2.f3087h = false;
        }
        if (a2.f3023b && a2.e()) {
            a2.g();
        }
        this.f3050v = false;
    }

    @Override // p024j0.InterfaceC0166a
    public final boolean w() {
        return this.f3046r;
    }
}
