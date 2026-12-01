package p024j0;

import C.C0043w;
import E.d;
import I1.i;
import O.n;
import V.AbstractC0106m;
import V.C0099f;
import V.o;
import V.q;
import Y.c;
import p000a.a;
import p018h0.f;
import p018h0.v;
import p027k0.C0234w;
import p041q0.h;

/* JADX INFO: renamed from: j0.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0181p extends X {

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final C0099f f3220N;

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public final l0 f3221L;

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public C0180o f3222M;

    static {
        C0099f c0099fF = AbstractC0106m.f();
        c0099fF.e(q.f1772d);
        c0099fF.f1753a.setStrokeWidth(1.0f);
        c0099fF.j(1);
        f3220N = c0099fF;
    }

    public C0181p(C0190z c0190z) {
        super(c0190z);
        l0 l0Var = new l0();
        l0Var.f1548g = 0;
        this.f3221L = l0Var;
        l0Var.f1552k = this;
        this.f3222M = c0190z.f != null ? new C0180o(this) : null;
    }

    @Override // p024j0.X
    public final L A0() {
        return this.f3222M;
    }

    @Override // p024j0.X
    public final n C0() {
        return this.f3221L;
    }

    @Override // p024j0.X
    public final void H0(U u2, long j2, C0179n c0179n, boolean z2, boolean z3) {
        boolean z4;
        boolean z5;
        c0 c0Var;
        C0179n c0179n2 = c0179n;
        boolean z6 = false;
        boolean z7 = true;
        C0190z c0190z = this.f3168o;
        switch (u2.f3142a) {
            case 0:
                z4 = true;
                break;
            default:
                h hVarN = c0190z.n();
                z4 = !(hVarN != null && hVarN.f);
                break;
        }
        if (z4) {
            if (a.z(j2) && ((c0Var = this.f3167G) == null || !this.f3172s || c0Var.d(j2))) {
                z5 = z3;
            } else {
                if (z2) {
                    float fT0 = t0(j2, B0());
                    if (!Float.isInfinite(fT0) && !Float.isNaN(fT0)) {
                        z5 = false;
                    }
                }
                z5 = z3;
            }
            z6 = true;
        } else {
            z5 = z3;
        }
        if (z6) {
            int i2 = c0179n2.f;
            d dVarS = c0190z.s();
            int i3 = dVarS.f;
            if (i3 > 0) {
                Object[] objArr = dVarS.f706d;
                int i4 = i3 - 1;
                while (true) {
                    C0190z c0190z2 = (C0190z) objArr[i4];
                    if (c0190z2.B()) {
                        switch (u2.f3142a) {
                            case 0:
                                c0190z2.u(j2, c0179n, z2, z5);
                                break;
                            default:
                                C0043w c0043w = c0190z2.f3271z;
                                ((X) c0043w.f550d).G0(X.f3160K, ((X) c0043w.f550d).z0(j2, z7), c0179n, true, z5);
                                break;
                        }
                        long jA = c0179n.a();
                        if (Float.intBitsToFloat((int) (jA >> 32)) < 0.0f && ((int) (jA & 4294967295L)) != 0) {
                            if (c0179n2.f3219h) {
                                c0179n2.f = c0179n2.f3218g - z7;
                            }
                        }
                    } else {
                        objArr = objArr;
                        i2 = i2;
                        z7 = z7;
                        c0179n2 = c0179n2;
                    }
                    i4--;
                    if (i4 >= 0) {
                        objArr = objArr;
                        i2 = i2;
                        z7 = z7;
                        c0179n2 = c0179n2;
                    }
                }
            } else {
                i2 = i2;
                c0179n2 = c0179n2;
            }
            c0179n2.f = i2;
        }
    }

    @Override // p018h0.m
    public final int J(int i2) {
        i iVarP = this.f3168o.p();
        p018h0.n nVarJ = iVarP.j();
        C0190z c0190z = (C0190z) iVarP.f1145e;
        return nVarJ.c((X) c0190z.f3271z.f550d, c0190z.l(), i2);
    }

    @Override // p018h0.m
    public final int L(int i2) {
        i iVarP = this.f3168o.p();
        p018h0.n nVarJ = iVarP.j();
        C0190z c0190z = (C0190z) iVarP.f1145e;
        return nVarJ.g((X) c0190z.f3271z.f550d, c0190z.l(), i2);
    }

    @Override // p024j0.X
    public final void O0(o oVar, c cVar) {
        C0190z c0190z = this.f3168o;
        d0 d0VarA = C.a(c0190z);
        d dVarS = c0190z.s();
        int i2 = dVarS.f;
        if (i2 > 0) {
            Object[] objArr = dVarS.f706d;
            int i3 = 0;
            do {
                C0190z c0190z2 = (C0190z) objArr[i3];
                if (c0190z2.B()) {
                    c0190z2.j(oVar, cVar);
                }
                i3++;
            } while (i3 < i2);
        }
        if (((C0234w) d0VarA).getShowLayoutBounds()) {
            v0(oVar, f3220N);
        }
    }

    @Override // p018h0.v
    public final void R(long j2, float f, v1.c cVar) {
        P0(j2, f, cVar);
        if (this.f3114j) {
            return;
        }
        N0();
        this.f3168o.f3239A.f3096q.h0();
    }

    @Override // p024j0.K
    public final int X(f fVar) {
        C0180o c0180o = this.f3222M;
        if (c0180o != null) {
            return c0180o.X(fVar);
        }
        G g2 = this.f3168o.f3239A.f3096q;
        H h2 = g2.f3062H;
        int i2 = h2.f3082b;
        A a2 = g2.f3076v;
        if (i2 == 1) {
            a2.f3025d = true;
            if (a2.f3023b) {
                h2.f3084d = true;
                h2.f3085e = true;
            }
        } else {
            a2.f3026e = true;
        }
        g2.A().f3115k = true;
        g2.u();
        g2.A().f3115k = false;
        Integer num = (Integer) a2.f3027g.get(fVar);
        if (num != null) {
            return num.intValue();
        }
        return Integer.MIN_VALUE;
    }

    @Override // p018h0.m
    public final v f(long j2) {
        U(j2);
        C0190z c0190z = this.f3168o;
        d dVarT = c0190z.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                ((C0190z) objArr[i3]).f3239A.f3096q.f3068n = 3;
                i3++;
            } while (i3 < i2);
        }
        R0(c0190z.f3264s.e(this, c0190z.l(), j2));
        M0();
        return this;
    }

    @Override // p018h0.m
    public final int g(int i2) {
        i iVarP = this.f3168o.p();
        p018h0.n nVarJ = iVarP.j();
        C0190z c0190z = (C0190z) iVarP.f1145e;
        return nVarJ.f((X) c0190z.f3271z.f550d, c0190z.l(), i2);
    }

    @Override // p018h0.m
    public final int q(int i2) {
        i iVarP = this.f3168o.p();
        p018h0.n nVarJ = iVarP.j();
        C0190z c0190z = (C0190z) iVarP.f1145e;
        return nVarJ.a((X) c0190z.f3271z.f550d, c0190z.l(), i2);
    }

    @Override // p024j0.X
    public final void x0() {
        if (this.f3222M == null) {
            this.f3222M = new C0180o(this);
        }
    }
}
