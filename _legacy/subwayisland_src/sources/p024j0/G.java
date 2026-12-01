package p024j0;

import C.A0;
import C.AbstractC0026n;
import C.C0034r0;
import C.C0043w;
import E.d;
import E0.g;
import p000a.a;
import p018h0.m;
import p018h0.u;
import p018h0.v;
import p027k0.C0234w;
import p028k1.w;
import p030m.AbstractC0248g;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class G extends v implements m, InterfaceC0166a, P {

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f3055A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public boolean f3056B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public c f3057C;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public float f3059E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public final A0 f3060F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public boolean f3061G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public final /* synthetic */ H f3062H;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3063i;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3066l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f3067m;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public c f3070p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public float f3071q;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public Object f3073s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public boolean f3074t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public boolean f3075u;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3079y;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3064j = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f3065k = Integer.MAX_VALUE;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3068n = 3;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public long f3069o = 0;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3072r = true;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final A f3076v = new A(this, 0);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final d f3077w = new d(new G[16]);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public boolean f3078x = true;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0034r0 f3080z = new C0034r0(10, this);

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public long f3058D = 0;

    public G(H h2) {
        this.f3062H = h2;
        this.f3060F = new A0(h2, 4, this);
    }

    @Override // p024j0.InterfaceC0166a
    public final C0181p A() {
        return (C0181p) this.f3062H.f3081a.f3271z.f549c;
    }

    @Override // p024j0.InterfaceC0166a
    public final void E() {
        C0190z.J(this.f3062H.f3081a, false, 7);
    }

    @Override // p018h0.v, p018h0.m
    public final Object H() {
        return this.f3073s;
    }

    @Override // p018h0.m
    public final int J(int i2) {
        e0();
        return this.f3062H.a().J(i2);
    }

    @Override // p018h0.m
    public final int L(int i2) {
        e0();
        return this.f3062H.a().L(i2);
    }

    @Override // p024j0.InterfaceC0166a
    public final void M(C.G g2) {
        d dVarT = this.f3062H.f3081a.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                g2.j(((C0190z) objArr[i3]).f3239A.f3096q);
                i3++;
            } while (i3 < i2);
        }
    }

    @Override // p018h0.v
    public final void R(long j2, float f, c cVar) {
        u placementScope;
        this.f3075u = true;
        boolean z2 = j2 == this.f3069o;
        H h2 = this.f3062H;
        if (!z2 || this.f3061G) {
            if (h2.f3091l || h2.f3090k || this.f3061G) {
                h2.f3084d = true;
                this.f3061G = false;
            }
            a0();
        }
        if (p004b0.c.J(h2.f3081a)) {
            X x2 = h2.a().f3170q;
            C0190z c0190z = h2.f3081a;
            if (x2 == null || (placementScope = x2.f3116l) == null) {
                placementScope = ((C0234w) C.a(c0190z)).getPlacementScope();
            }
            F f2 = h2.f3097r;
            i.b(f2);
            C0190z c0190zQ = c0190z.q();
            if (c0190zQ != null) {
                c0190zQ.f3239A.f3088i = 0;
            }
            f2.f3039k = Integer.MAX_VALUE;
            u.d(placementScope, f2, (int) (j2 >> 32), (int) (4294967295L & j2));
        }
        F f3 = h2.f3097r;
        if (f3 == null || f3.f3041m) {
            i0(j2, f, cVar);
        } else {
            a.T("Error: Placement happened before lookahead.");
            throw null;
        }
    }

    public final void X() {
        boolean z2 = this.f3074t;
        this.f3074t = true;
        C0190z c0190z = this.f3062H.f3081a;
        if (!z2) {
            H h2 = c0190z.f3239A;
            if (h2.f3083c) {
                C0190z.J(c0190z, true, 6);
            } else if (h2.f) {
                C0190z.H(c0190z, true, 6);
            }
        }
        C0043w c0043w = c0190z.f3271z;
        X x2 = ((C0181p) c0043w.f549c).f3169p;
        for (X x3 = (X) c0043w.f550d; !i.a(x3, x2) && x3 != null; x3 = x3.f3169p) {
            if (x3.f3166F) {
                x3.I0();
            }
        }
        d dVarT = c0190z.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z2 = (C0190z) objArr[i3];
                if (c0190z2.r() != Integer.MAX_VALUE) {
                    c0190z2.f3239A.f3096q.X();
                    C0190z.K(c0190z2);
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void Y() {
        if (this.f3074t) {
            int i2 = 0;
            this.f3074t = false;
            H h2 = this.f3062H;
            C0043w c0043w = h2.f3081a.f3271z;
            X x2 = ((C0181p) c0043w.f549c).f3169p;
            for (X x3 = (X) c0043w.f550d; !i.a(x3, x2) && x3 != null; x3 = x3.f3169p) {
                if (x3.f3167G != null) {
                    x3.U0(null, false);
                    x3.f3168o.I(false);
                }
            }
            d dVarT = h2.f3081a.t();
            int i3 = dVarT.f;
            if (i3 > 0) {
                Object[] objArr = dVarT.f706d;
                do {
                    ((C0190z) objArr[i2]).f3239A.f3096q.Y();
                    i2++;
                } while (i2 < i3);
            }
        }
    }

    public final void a0() {
        d dVarT;
        int i2;
        H h2 = this.f3062H;
        if (h2.f3092m <= 0 || (i2 = (dVarT = h2.f3081a.t()).f) <= 0) {
            return;
        }
        Object[] objArr = dVarT.f706d;
        int i3 = 0;
        do {
            C0190z c0190z = (C0190z) objArr[i3];
            H h3 = c0190z.f3239A;
            if ((h3.f3090k || h3.f3091l) && !h3.f3084d) {
                c0190z.I(false);
            }
            h3.f3096q.a0();
            i3++;
        } while (i3 < i2);
    }

    @Override // p024j0.InterfaceC0166a
    public final A b() {
        return this.f3076v;
    }

    public final void e0() {
        int i2;
        H h2 = this.f3062H;
        C0190z.J(h2.f3081a, false, 7);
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
        int i2;
        H h2 = this.f3062H;
        C0190z c0190z = h2.f3081a;
        if (c0190z.f3248J == 3) {
            c0190z.f();
        }
        C0190z c0190z2 = h2.f3081a;
        if (p004b0.c.J(c0190z2)) {
            F f = h2.f3097r;
            i.b(f);
            f.f3040l = 3;
            f.f(j2);
        }
        C0190z c0190zQ = c0190z2.q();
        if (c0190zQ == null) {
            this.f3068n = 3;
        } else {
            if (this.f3068n != 3 && !c0190z2.f3270y) {
                a.T("measure() may not be called multiple times on the same Measurable. If you want to get the content size of the Measurable before calculating the final constraints, please use methods like minIntrinsicWidth()/maxIntrinsicWidth() and minIntrinsicHeight()/maxIntrinsicHeight()");
                throw null;
            }
            H h3 = c0190zQ.f3239A;
            int iB = AbstractC0248g.b(h3.f3082b);
            if (iB != 0) {
                i2 = 2;
                if (iB != 2) {
                    throw new IllegalStateException("Measurable could be only measured from the parent's measure or layout block. Parents state is ".concat(AbstractC0026n.q(h3.f3082b)));
                }
            } else {
                i2 = 1;
            }
            this.f3068n = i2;
        }
        k0(j2);
        return this;
    }

    @Override // p018h0.m
    public final int g(int i2) {
        e0();
        return this.f3062H.a().g(i2);
    }

    public final void h0() {
        this.f3056B = true;
        H h2 = this.f3062H;
        C0190z c0190zQ = h2.f3081a.q();
        float f = A().f3161A;
        C0043w c0043w = h2.f3081a.f3271z;
        X x2 = (X) c0043w.f550d;
        while (x2 != ((C0181p) c0043w.f549c)) {
            i.c(x2, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C0185u c0185u = (C0185u) x2;
            f += c0185u.f3161A;
            x2 = c0185u.f3169p;
        }
        if (f != this.f3055A) {
            this.f3055A = f;
            if (c0190zQ != null) {
                c0190zQ.E();
            }
            if (c0190zQ != null) {
                c0190zQ.v();
            }
        }
        if (!this.f3074t) {
            if (c0190zQ != null) {
                c0190zQ.v();
            }
            X();
            if (this.f3063i && c0190zQ != null) {
                c0190zQ.I(false);
            }
        }
        if (c0190zQ == null) {
            this.f3065k = 0;
        } else if (!this.f3063i) {
            H h3 = c0190zQ.f3239A;
            if (h3.f3082b == 3) {
                if (this.f3065k != Integer.MAX_VALUE) {
                    a.T("Place was called on a node which was placed already");
                    throw null;
                }
                int i2 = h3.f3089j;
                this.f3065k = i2;
                h3.f3089j = i2 + 1;
            }
        }
        u();
    }

    public final void i0(long j2, float f, c cVar) {
        H h2 = this.f3062H;
        C0190z c0190z = h2.f3081a;
        if (c0190z.f3247I) {
            a.S("place is called on a deactivated node");
            throw null;
        }
        h2.f3082b = 3;
        this.f3069o = j2;
        this.f3071q = f;
        this.f3070p = cVar;
        this.f3067m = true;
        this.f3056B = false;
        d0 d0VarA = C.a(c0190z);
        if (h2.f3084d || !this.f3074t) {
            this.f3076v.f3026e = false;
            h2.d(false);
            this.f3057C = cVar;
            this.f3058D = j2;
            this.f3059E = f;
            f0 snapshotObserver = ((C0234w) d0VarA).getSnapshotObserver();
            snapshotObserver.a(h2.f3081a, snapshotObserver.f, this.f3060F);
        } else {
            X xA = h2.a();
            xA.P0(g.b(j2, xA.f2763h), f, cVar);
            h0();
        }
        h2.f3082b = 5;
    }

    @Override // p024j0.P
    public final void k(boolean z2) {
        H h2 = this.f3062H;
        boolean z3 = h2.a().f3113i;
        if (z2 != z3) {
            h2.a().f3113i = z3;
            this.f3061G = true;
        }
    }

    public final boolean k0(long j2) {
        H h2 = this.f3062H;
        C0190z c0190z = h2.f3081a;
        if (c0190z.f3247I) {
            a.S("measure is called on a deactivated node");
            throw null;
        }
        d0 d0VarA = C.a(c0190z);
        C0190z c0190z2 = h2.f3081a;
        C0190z c0190zQ = c0190z2.q();
        boolean z2 = true;
        c0190z2.f3270y = c0190z2.f3270y || (c0190zQ != null && c0190zQ.f3270y);
        if (!c0190z2.f3239A.f3083c && E0.a.b(this.f2762g, j2)) {
            ((C0234w) d0VarA).k(c0190z2, false);
            c0190z2.L();
            return false;
        }
        this.f3076v.f3025d = false;
        d dVarT = c0190z2.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                ((C0190z) objArr[i3]).f3239A.f3096q.f3076v.getClass();
                i3++;
            } while (i3 < i2);
        }
        this.f3066l = true;
        long j3 = h2.a().f;
        U(j2);
        if (h2.f3082b != 5) {
            a.T("layout state is not idle before measure starts");
            throw null;
        }
        h2.f3082b = 1;
        h2.f3083c = false;
        h2.f3098s = j2;
        f0 snapshotObserver = ((C0234w) C.a(c0190z2)).getSnapshotObserver();
        snapshotObserver.a(c0190z2, snapshotObserver.f3199c, h2.f3099t);
        if (h2.f3082b == 1) {
            h2.f3084d = true;
            h2.f3085e = true;
            h2.f3082b = 5;
        }
        if (E0.i.a(h2.a().f, j3) && h2.a().f2760d == this.f2760d && h2.a().f2761e == this.f2761e) {
            z2 = false;
        }
        T(w.b(h2.a().f2760d, h2.a().f2761e));
        return z2;
    }

    @Override // p024j0.InterfaceC0166a
    public final InterfaceC0166a p() {
        H h2;
        C0190z c0190zQ = this.f3062H.f3081a.q();
        if (c0190zQ == null || (h2 = c0190zQ.f3239A) == null) {
            return null;
        }
        return h2.f3096q;
    }

    @Override // p018h0.m
    public final int q(int i2) {
        e0();
        return this.f3062H.a().q(i2);
    }

    @Override // p024j0.InterfaceC0166a
    public final void requestLayout() {
        this.f3062H.f3081a.I(false);
    }

    @Override // p024j0.InterfaceC0166a
    public final void u() {
        d dVarT;
        int i2;
        this.f3079y = true;
        A a2 = this.f3076v;
        a2.h();
        H h2 = this.f3062H;
        boolean z2 = h2.f3084d;
        C0190z c0190z = h2.f3081a;
        if (z2 && (i2 = (dVarT = c0190z.t()).f) > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z2 = (C0190z) objArr[i3];
                H h3 = c0190z2.f3239A;
                if (h3.f3083c && h3.f3096q.f3068n == 1 && C0190z.F(c0190z2)) {
                    C0190z.J(c0190z, false, 7);
                }
                i3++;
            } while (i3 < i2);
        }
        if (h2.f3085e || (!A().f3115k && h2.f3084d)) {
            h2.f3084d = false;
            int i4 = h2.f3082b;
            h2.f3082b = 3;
            h2.e(false);
            f0 snapshotObserver = ((C0234w) C.a(c0190z)).getSnapshotObserver();
            snapshotObserver.a(c0190z, snapshotObserver.f3201e, this.f3080z);
            h2.f3082b = i4;
            if (A().f3115k && h2.f3090k) {
                requestLayout();
            }
            h2.f3085e = false;
        }
        if (a2.f3023b && a2.e()) {
            a2.g();
        }
        this.f3079y = false;
    }

    @Override // p024j0.InterfaceC0166a
    public final boolean w() {
        return this.f3074t;
    }
}
