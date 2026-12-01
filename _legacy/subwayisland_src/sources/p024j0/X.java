package p024j0;

import C.C0;
import C.C0034r0;
import C.C0043w;
import E.d;
import M.h;
import M.p;
import M.u;
import O.n;
import U.b;
import U.f;
import V.AbstractC0106m;
import V.C0099f;
import V.F;
import V.M;
import V.w;
import android.view.View;
import java.lang.ref.Reference;
import java.lang.ref.ReferenceQueue;
import java.util.LinkedHashMap;
import p000a.a;
import p018h0.j;
import p018h0.l;
import p018h0.m;
import p018h0.o;
import p027k0.A0;
import p027k0.C0222p0;
import p027k0.C0227s0;
import p027k0.C0234w;
import p027k0.K0;
import p027k0.L0;
import p027k0.P;
import p028k1.k;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class X extends K implements m, j, e0 {

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final F f3157H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final C0182q f3158I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public static final U f3159J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public static final U f3160K;

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public float f3161A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public b f3162B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public C0182q f3163C;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public boolean f3166F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public c0 f3167G;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final C0190z f3168o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public X f3169p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public X f3170q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3171r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public boolean f3172s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public c f3173t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public E0.b f3174u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public E0.j f3175v;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public o f3177x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public LinkedHashMap f3178y;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public float f3176w = 0.8f;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public long f3179z = 0;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public final C0 f3164D = new C0(6, this);

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public final C0034r0 f3165E = new C0034r0(12, this);

    static {
        F f = new F();
        f.f1700e = 1.0f;
        f.f = 1.0f;
        f.f1701g = 1.0f;
        long j2 = w.f1782a;
        f.f1705k = j2;
        f.f1706l = j2;
        f.f1710p = 8.0f;
        f.f1711q = M.f1744a;
        f.f1712r = AbstractC0106m.f1767a;
        f.f1714t = 0;
        f.f1715u = 9205357640488583168L;
        f.f1716v = p028k1.w.a();
        f.f1717w = E0.j.f732d;
        f3157H = f;
        f3158I = new C0182q();
        AbstractC0106m.k();
        f3159J = new U(0);
        f3160K = new U(1);
    }

    public X(C0190z c0190z) {
        this.f3168o = c0190z;
        this.f3174u = c0190z.f3266u;
        this.f3175v = c0190z.f3267v;
    }

    public abstract L A0();

    public final long B0() {
        return this.f3174u.Z(this.f3168o.f3268w.c());
    }

    @Override // E0.b
    public final float C() {
        return this.f3168o.f3266u.C();
    }

    public abstract n C0();

    public final n D0(int i2) {
        boolean zH = Y.h(i2);
        n nVarC0 = C0();
        if (!zH && (nVarC0 = nVarC0.f1549h) == null) {
            return null;
        }
        for (n nVarE0 = E0(zH); nVarE0 != null && (nVarE0.f1548g & i2) != 0; nVarE0 = nVarE0.f1550i) {
            if ((nVarE0.f & i2) != 0) {
                return nVarE0;
            }
            if (nVarE0 == nVarC0) {
                return null;
            }
        }
        return null;
    }

    public final n E0(boolean z2) {
        n nVarC0;
        C0043w c0043w = this.f3168o.f3271z;
        if (((X) c0043w.f550d) == this) {
            return (n) c0043w.f;
        }
        if (z2) {
            X x2 = this.f3170q;
            if (x2 != null && (nVarC0 = x2.C0()) != null) {
                return nVarC0.f1550i;
            }
        } else {
            X x3 = this.f3170q;
            if (x3 != null) {
                return x3.C0();
            }
        }
        return null;
    }

    @Override // p018h0.j
    public final boolean F() {
        return C0().f1557p;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v12, types: [O.n] */
    /* JADX WARN: Type inference failed for: r3v13, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8, types: [O.n] */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v5 */
    public final void F0(n nVar, U u2, long j2, C0179n c0179n, boolean z2, boolean z3) {
        if (nVar == null) {
            H0(u2, j2, c0179n, z2, z3);
            return;
        }
        c0179n.b(nVar, -1.0f, z3, new V(this, nVar, u2, j2, c0179n, z2, z3));
        X x2 = nVar.f1552k;
        if (x2 != null) {
            n nVarE0 = x2.E0(Y.h(16));
            if (nVarE0 != null && nVarE0.f1557p) {
                n nVar2 = nVarE0.f1546d;
                if (!nVar2.f1557p) {
                    a.T("visitLocalDescendants called on an unattached node");
                    throw null;
                }
                if ((nVar2.f1548g & 16) != 0) {
                    while (nVar2 != null) {
                        if ((nVar2.f & 16) != 0) {
                            ?? E2 = nVar2;
                            ?? dVar = 0;
                            while (E2 != 0) {
                                if (E2 instanceof i0) {
                                    if (((i0) E2).P()) {
                                        return;
                                    }
                                } else if ((E2.f & 16) != 0 && (E2 instanceof AbstractC0174i)) {
                                    n nVar3 = ((AbstractC0174i) E2).f3207r;
                                    int i2 = 0;
                                    E2 = E2;
                                    dVar = dVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f & 16) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                dVar = dVar;
                                                E2 = nVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new d(new n[16]);
                                                }
                                                if (E2 != 0) {
                                                    dVar.b(E2);
                                                    E2 = 0;
                                                }
                                                dVar.b(nVar3);
                                            }
                                        }
                                        nVar3 = nVar3.f1550i;
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                E2 = a.e(dVar);
                            }
                        }
                        nVar2 = nVar2.f1550i;
                    }
                }
            }
            c0179n.f3219h = false;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00f1, code lost:
    
        if (p028k1.w.s(r20.a(), p004b0.c.g(r14, r22)) > 0) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void G0(p024j0.U r17, long r18, p024j0.C0179n r20, boolean r21, boolean r22) {
        /*
            Method dump skipped, instruction units count: 286
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p024j0.X.G0(j0.U, long, j0.n, boolean, boolean):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [O.n] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8, types: [O.n] */
    /* JADX WARN: Type inference failed for: r1v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v4 */
    @Override // p018h0.v, p018h0.m
    public final Object H() {
        C0190z c0190z = this.f3168o;
        if (!c0190z.f3271z.f(64)) {
            return null;
        }
        C0();
        Object objK = null;
        for (n nVar = (l0) c0190z.f3271z.f551e; nVar != null; nVar = nVar.f1549h) {
            if ((nVar.f & 64) != 0) {
                ?? E2 = nVar;
                ?? dVar = 0;
                while (E2 != 0) {
                    if (E2 instanceof g0) {
                        objK = ((g0) E2).K(objK);
                    } else if ((E2.f & 64) != 0 && (E2 instanceof AbstractC0174i)) {
                        n nVar2 = ((AbstractC0174i) E2).f3207r;
                        int i2 = 0;
                        E2 = E2;
                        dVar = dVar;
                        while (nVar2 != null) {
                            if ((nVar2.f & 64) != 0) {
                                i2++;
                                if (i2 == 1) {
                                    dVar = dVar;
                                    E2 = nVar2;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new d(new n[16]);
                                    }
                                    if (E2 != 0) {
                                        dVar.b(E2);
                                        E2 = 0;
                                    }
                                    dVar.b(nVar2);
                                }
                            }
                            nVar2 = nVar2.f1550i;
                            E2 = E2;
                            dVar = dVar;
                        }
                        if (i2 == 1) {
                        }
                    }
                    E2 = a.e(dVar);
                }
            }
        }
        return objK;
    }

    public void H0(U u2, long j2, C0179n c0179n, boolean z2, boolean z3) {
        X x2 = this.f3169p;
        if (x2 != null) {
            x2.G0(u2, x2.z0(j2, true), c0179n, z2, z3);
        }
    }

    public final void I0() {
        c0 c0Var = this.f3167G;
        if (c0Var != null) {
            c0Var.invalidate();
            return;
        }
        X x2 = this.f3170q;
        if (x2 != null) {
            x2.I0();
        }
    }

    public final boolean J0() {
        if (this.f3167G != null && this.f3176w <= 0.0f) {
            return true;
        }
        X x2 = this.f3170q;
        if (x2 != null) {
            return x2.J0();
        }
        return false;
    }

    @Override // p018h0.j
    public final j K() {
        if (C0().f1557p) {
            L0();
            return ((X) this.f3168o.f3271z.f550d).f3170q;
        }
        a.T("LayoutCoordinate operations are only valid when isAttached is true");
        throw null;
    }

    public final long K0(j jVar, long j2) {
        X x2;
        boolean z2 = jVar instanceof l;
        if (z2) {
            ((l) jVar).f2753d.f3119o.L0();
            return ((l) jVar).b(this, j2 ^ (-9223372034707292160L)) ^ (-9223372034707292160L);
        }
        l lVar = z2 ? (l) jVar : null;
        if (lVar == null || (x2 = lVar.f2753d.f3119o) == null) {
            i.c(jVar, "null cannot be cast to non-null type androidx.compose.ui.node.NodeCoordinator");
            x2 = (X) jVar;
        }
        x2.L0();
        X xY0 = y0(x2);
        while (x2 != xY0) {
            j2 = x2.T0(j2, true);
            x2 = x2.f3170q;
            i.b(x2);
        }
        return r0(xY0, j2);
    }

    public final void L0() {
        H h2 = this.f3168o.f3239A;
        int i2 = h2.f3081a.f3239A.f3082b;
        if (i2 == 3 || i2 == 4) {
            if (h2.f3096q.f3079y) {
                h2.e(true);
            } else {
                h2.d(true);
            }
        }
        if (i2 == 4) {
            F f = h2.f3097r;
            if (f == null || !f.f3050v) {
                h2.f(true);
            } else {
                h2.g(true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [O.n] */
    /* JADX WARN: Type inference failed for: r7v7, types: [O.n] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v5 */
    public final void M0() {
        n nVarC0;
        n nVarE0 = E0(Y.h(128));
        if (nVarE0 == null || (nVarE0.f1546d.f1548g & 128) == 0) {
            return;
        }
        h hVar = (h) p.f1418a.e();
        c cVarF = hVar != null ? hVar.f() : null;
        h hVarC = u.c(hVar);
        try {
            boolean zH = Y.h(128);
            if (!zH) {
                nVarC0 = C0().f1549h;
                if (nVarC0 == null) {
                }
            }
            nVarC0 = C0();
            for (n nVarE1 = E0(zH); nVarE1 != null && (nVarE1.f1548g & 128) != 0; nVarE1 = nVarE1.f1550i) {
                if ((nVarE1.f & 128) != 0) {
                    ?? dVar = 0;
                    ?? E2 = nVarE1;
                    while (E2 != 0) {
                        if (E2 instanceof r) {
                            ((r) E2).T(this.f);
                        } else if ((E2.f & 128) != 0 && (E2 instanceof AbstractC0174i)) {
                            n nVar = ((AbstractC0174i) E2).f3207r;
                            int i2 = 0;
                            E2 = E2;
                            dVar = dVar;
                            while (nVar != null) {
                                if ((nVar.f & 128) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        dVar = dVar;
                                        E2 = nVar;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new d(new n[16]);
                                        }
                                        if (E2 != 0) {
                                            dVar.b(E2);
                                            E2 = 0;
                                        }
                                        dVar.b(nVar);
                                    }
                                }
                                nVar = nVar.f1550i;
                                E2 = E2;
                                dVar = dVar;
                            }
                            if (i2 == 1) {
                            }
                        }
                        E2 = a.e(dVar);
                    }
                }
                if (nVarE1 != nVarC0) {
                }
            }
        } finally {
            u.e(hVar, hVarC, cVarF);
        }
    }

    @Override // p018h0.j
    public final U.d N(j jVar, boolean z2) {
        X x2;
        if (!C0().f1557p) {
            a.T("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        if (!jVar.F()) {
            a.T("LayoutCoordinates " + jVar + " is not attached!");
            throw null;
        }
        l lVar = jVar instanceof l ? (l) jVar : null;
        if (lVar == null || (x2 = lVar.f2753d.f3119o) == null) {
            x2 = (X) jVar;
        }
        x2.L0();
        X xY0 = y0(x2);
        b bVar = this.f3162B;
        if (bVar == null) {
            bVar = new b();
            bVar.f1677a = 0.0f;
            bVar.f1678b = 0.0f;
            bVar.f1679c = 0.0f;
            bVar.f1680d = 0.0f;
            this.f3162B = bVar;
        }
        bVar.f1677a = 0.0f;
        bVar.f1678b = 0.0f;
        bVar.f1679c = (int) (jVar.m() >> 32);
        bVar.f1680d = (int) (jVar.m() & 4294967295L);
        while (x2 != xY0) {
            x2.Q0(bVar, z2, false);
            if (bVar.b()) {
                return U.d.f1682e;
            }
            x2 = x2.f3170q;
            i.b(x2);
        }
        q0(xY0, bVar, z2);
        return new U.d(bVar.f1677a, bVar.f1678b, bVar.f1679c, bVar.f1680d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0 */
    /* JADX WARN: Type inference failed for: r4v1, types: [O.n] */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [O.n] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r6v4 */
    public final void N0() {
        boolean zH = Y.h(128);
        n nVarC0 = C0();
        if (!zH && (nVarC0 = nVarC0.f1549h) == null) {
            return;
        }
        for (n nVarE0 = E0(zH); nVarE0 != null && (nVarE0.f1548g & 128) != 0; nVarE0 = nVarE0.f1550i) {
            if ((nVarE0.f & 128) != 0) {
                ?? E2 = nVarE0;
                ?? dVar = 0;
                while (E2 != 0) {
                    if (E2 instanceof r) {
                        ((r) E2).A(this);
                    } else if ((E2.f & 128) != 0 && (E2 instanceof AbstractC0174i)) {
                        n nVar = ((AbstractC0174i) E2).f3207r;
                        int i2 = 0;
                        E2 = E2;
                        dVar = dVar;
                        while (nVar != null) {
                            if ((nVar.f & 128) != 0) {
                                i2++;
                                if (i2 == 1) {
                                    dVar = dVar;
                                    E2 = nVar;
                                } else {
                                    if (dVar == 0) {
                                        dVar = new d(new n[16]);
                                    }
                                    if (E2 != 0) {
                                        dVar.b(E2);
                                        E2 = 0;
                                    }
                                    dVar.b(nVar);
                                }
                            }
                            nVar = nVar.f1550i;
                            E2 = E2;
                            dVar = dVar;
                        }
                        if (i2 == 1) {
                        }
                    }
                    E2 = a.e(dVar);
                }
            }
            if (nVarE0 == nVarC0) {
                return;
            }
        }
    }

    public abstract void O0(V.o oVar, Y.c cVar);

    public final void P0(long j2, float f, c cVar) {
        U0(cVar, false);
        if (this.f3179z != j2) {
            this.f3179z = j2;
            C0190z c0190z = this.f3168o;
            c0190z.f3239A.f3096q.a0();
            c0 c0Var = this.f3167G;
            if (c0Var != null) {
                c0Var.g(j2);
            } else {
                X x2 = this.f3170q;
                if (x2 != null) {
                    x2.I0();
                }
            }
            K.o0(this);
            C0234w c0234w = c0190z.f3257l;
            if (c0234w != null) {
                c0234w.w(c0190z);
            }
        }
        this.f3161A = f;
        if (this.f3115k) {
            return;
        }
        Y(new h0(l0(), this));
    }

    public final void Q0(b bVar, boolean z2, boolean z3) {
        c0 c0Var = this.f3167G;
        if (c0Var != null) {
            if (this.f3172s) {
                if (z3) {
                    long jB0 = B0();
                    float fD = f.d(jB0) / 2.0f;
                    float fB = f.b(jB0) / 2.0f;
                    long j2 = this.f;
                    bVar.a(-fD, -fB, ((int) (j2 >> 32)) + fD, ((int) (j2 & 4294967295L)) + fB);
                } else if (z2) {
                    long j3 = this.f;
                    bVar.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
                }
                if (bVar.b()) {
                    return;
                }
            }
            c0Var.a(bVar, false);
        }
        long j4 = this.f3179z;
        float f = (int) (j4 >> 32);
        bVar.f1677a += f;
        bVar.f1679c += f;
        float f2 = (int) (j4 & 4294967295L);
        bVar.f1678b += f2;
        bVar.f1680d += f2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0 */
    /* JADX WARN: Type inference failed for: r6v1, types: [O.n] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [O.n] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7 */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5 */
    /* JADX WARN: Type inference failed for: r7v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r7v8 */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v4 */
    public final void R0(o oVar) {
        X x2;
        o oVar2 = this.f3177x;
        if (oVar != oVar2) {
            this.f3177x = oVar;
            C0190z c0190z = this.f3168o;
            if (oVar2 == null || oVar.h() != oVar2.h() || oVar.k() != oVar2.k()) {
                int iH = oVar.h();
                int iK = oVar.k();
                c0 c0Var = this.f3167G;
                if (c0Var != null) {
                    c0Var.j(p028k1.w.b(iH, iK));
                } else if (c0190z.B() && (x2 = this.f3170q) != null) {
                    x2.I0();
                }
                T(p028k1.w.b(iH, iK));
                if (this.f3173t != null) {
                    V0(false);
                }
                boolean zH = Y.h(4);
                n nVarC0 = C0();
                if (zH || (nVarC0 = nVarC0.f1549h) != null) {
                    for (n nVarE0 = E0(zH); nVarE0 != null && (nVarE0.f1548g & 4) != 0; nVarE0 = nVarE0.f1550i) {
                        if ((nVarE0.f & 4) != 0) {
                            ?? E2 = nVarE0;
                            ?? dVar = 0;
                            while (E2 != 0) {
                                if (E2 instanceof InterfaceC0176k) {
                                    ((InterfaceC0176k) E2).L();
                                } else if ((E2.f & 4) != 0 && (E2 instanceof AbstractC0174i)) {
                                    n nVar = ((AbstractC0174i) E2).f3207r;
                                    int i2 = 0;
                                    E2 = E2;
                                    dVar = dVar;
                                    while (nVar != null) {
                                        if ((nVar.f & 4) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                dVar = dVar;
                                                E2 = nVar;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new d(new n[16]);
                                                }
                                                if (E2 != 0) {
                                                    dVar.b(E2);
                                                    E2 = 0;
                                                }
                                                dVar.b(nVar);
                                            }
                                        }
                                        nVar = nVar.f1550i;
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                    if (i2 == 1) {
                                    }
                                }
                                E2 = a.e(dVar);
                            }
                        }
                        if (nVarE0 == nVarC0) {
                            break;
                        }
                    }
                }
                C0234w c0234w = c0190z.f3257l;
                if (c0234w != null) {
                    c0234w.w(c0190z);
                }
            }
            LinkedHashMap linkedHashMap = this.f3178y;
            if (((linkedHashMap == null || linkedHashMap.isEmpty()) && oVar.b().isEmpty()) || i.a(oVar.b(), this.f3178y)) {
                return;
            }
            c0190z.f3239A.f3096q.f3076v.f();
            LinkedHashMap linkedHashMap2 = this.f3178y;
            if (linkedHashMap2 == null) {
                linkedHashMap2 = new LinkedHashMap();
                this.f3178y = linkedHashMap2;
            }
            linkedHashMap2.clear();
            linkedHashMap2.putAll(oVar.b());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [O.n] */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [O.n] */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r2v0 */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r5v4 */
    public final void S0(n nVar, U u2, long j2, C0179n c0179n, boolean z2, boolean z3, float f) {
        boolean z4;
        if (nVar == null) {
            H0(u2, j2, c0179n, z2, z3);
            return;
        }
        switch (u2.f3142a) {
            case 0:
                ?? dVar = 0;
                ?? E2 = nVar;
                while (true) {
                    int i2 = 0;
                    if (E2 == 0) {
                        z4 = false;
                    } else {
                        if (E2 instanceof i0) {
                            ((i0) E2).Q();
                        } else if ((E2.f & 16) != 0 && (E2 instanceof AbstractC0174i)) {
                            n nVar2 = ((AbstractC0174i) E2).f3207r;
                            E2 = E2;
                            dVar = dVar;
                            while (nVar2 != null) {
                                if ((nVar2.f & 16) != 0) {
                                    i2++;
                                    if (i2 == 1) {
                                        dVar = dVar;
                                        E2 = nVar2;
                                    } else {
                                        if (dVar == 0) {
                                            dVar = new d(new n[16]);
                                        }
                                        if (E2 != 0) {
                                            dVar.b(E2);
                                            E2 = 0;
                                        }
                                        dVar.b(nVar2);
                                    }
                                }
                                nVar2 = nVar2.f1550i;
                                E2 = E2;
                                dVar = dVar;
                            }
                            if (i2 == 1) {
                            }
                        }
                        E2 = a.e(dVar);
                    }
                    break;
                }
                break;
            default:
                z4 = false;
                break;
        }
        if (!z4) {
            S0(p028k1.w.g(nVar, u2.a()), u2, j2, c0179n, z2, z3, f);
            return;
        }
        W w2 = new W(this, nVar, u2, j2, c0179n, z2, z3, f, 1);
        if (c0179n.f == p028k1.m.X(c0179n)) {
            c0179n.b(nVar, f, z3, w2);
            if (c0179n.f + 1 == p028k1.m.X(c0179n)) {
                c0179n.c();
                return;
            }
            return;
        }
        long jA = c0179n.a();
        int i3 = c0179n.f;
        c0179n.f = p028k1.m.X(c0179n);
        c0179n.b(nVar, f, z3, w2);
        if (c0179n.f + 1 < p028k1.m.X(c0179n) && p028k1.w.s(jA, c0179n.a()) > 0) {
            int i4 = c0179n.f + 1;
            int i5 = i3 + 1;
            Object[] objArr = c0179n.f3216d;
            k.b0(objArr, objArr, i5, i4, c0179n.f3218g);
            long[] jArr = c0179n.f3217e;
            System.arraycopy(jArr, i4, jArr, i5, c0179n.f3218g - i4);
            c0179n.f = ((c0179n.f3218g + i3) - c0179n.f) - 1;
        }
        c0179n.c();
        c0179n.f = i3;
    }

    public final long T0(long j2, boolean z2) {
        c0 c0Var = this.f3167G;
        if (c0Var != null) {
            j2 = c0Var.f(j2, false);
        }
        if (!z2 && this.f3113i) {
            return j2;
        }
        long j3 = this.f3179z;
        return a.b(U.c.d(j2) + ((int) (j3 >> 32)), U.c.e(j2) + ((int) (4294967295L & j3)));
    }

    /* JADX WARN: Code duplicated, block: B:44:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:46:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:50:0x00c4  */
    public final void U0(c cVar, boolean z2) {
        C0234w c0234w;
        Reference referencePoll;
        d dVar;
        Object obj;
        C0222p0 l0;
        C0190z c0190z = this.f3168o;
        boolean z3 = (!z2 && this.f3173t == cVar && i.a(this.f3174u, c0190z.f3266u) && this.f3175v == c0190z.f3267v) ? false : true;
        this.f3174u = c0190z.f3266u;
        this.f3175v = c0190z.f3267v;
        boolean zA = c0190z.A();
        C0034r0 c0034r0 = this.f3165E;
        if (!zA || cVar == null) {
            this.f3173t = null;
            c0 c0Var = this.f3167G;
            if (c0Var != null) {
                c0Var.e();
                c0190z.f3241C = true;
                c0034r0.d();
                if (C0().f1557p && (c0234w = c0190z.f3257l) != null) {
                    c0234w.w(c0190z);
                }
            }
            this.f3167G = null;
            this.f3166F = false;
            return;
        }
        this.f3173t = cVar;
        if (this.f3167G != null) {
            if (z3) {
                V0(true);
                return;
            }
            return;
        }
        C0234w c0234w2 = (C0234w) C.a(c0190z);
        C0 c2 = this.f3164D;
        do {
            I1.i iVar = c0234w2.f3666r0;
            referencePoll = ((ReferenceQueue) iVar.f).poll();
            dVar = (d) iVar.f1145e;
            if (referencePoll != null) {
                dVar.l(referencePoll);
            }
        } while (referencePoll != null);
        do {
            if (!dVar.k()) {
                obj = null;
                break;
            }
            obj = ((Reference) dVar.m(dVar.f - 1)).get();
        } while (obj == null);
        c0 k2 = (c0) obj;
        if (k2 != null) {
            k2.b(c2, c0034r0);
        } else if (c0234w2.isHardwareAccelerated()) {
            k2 = new C0227s0(c0234w2.getGraphicsContext().e(), c0234w2.getGraphicsContext(), c0234w2, c2, c0034r0);
        } else if (c0234w2.isHardwareAccelerated() && c0234w2.f3633T) {
            try {
                k2 = new A0(c0234w2, c2, c0034r0);
            } catch (Throwable unused) {
                c0234w2.f3633T = false;
                if (c0234w2.f3621H == null) {
                    if (!K0.f3371v) {
                        P.t(new View(c0234w2.getContext()));
                    }
                    if (K0.f3372w) {
                        l0 = new C0222p0(c0234w2.getContext());
                    } else {
                        l0 = new L0(c0234w2.getContext());
                    }
                    c0234w2.f3621H = l0;
                    c0234w2.addView(l0, -1);
                }
                C0222p0 c0222p0 = c0234w2.f3621H;
                i.b(c0222p0);
                k2 = new K0(c0234w2, c0222p0, c2, c0034r0);
            }
        } else {
            if (c0234w2.f3621H == null) {
                if (!K0.f3371v) {
                    P.t(new View(c0234w2.getContext()));
                }
                if (K0.f3372w) {
                    l0 = new C0222p0(c0234w2.getContext());
                } else {
                    l0 = new L0(c0234w2.getContext());
                }
                c0234w2.f3621H = l0;
                c0234w2.addView(l0, -1);
            }
            C0222p0 c0222p1 = c0234w2.f3621H;
            i.b(c0222p1);
            k2 = new K0(c0234w2, c0222p1, c2, c0034r0);
        }
        k2.j(this.f);
        k2.g(this.f3179z);
        this.f3167G = k2;
        V0(true);
        c0190z.f3241C = true;
        c0034r0.d();
    }

    public final void V0(boolean z2) {
        C0234w c0234w;
        c0 c0Var = this.f3167G;
        if (c0Var == null) {
            if (this.f3173t == null) {
                return;
            }
            a.T("null layer with a non-null layerBlock");
            throw null;
        }
        c cVar = this.f3173t;
        if (cVar == null) {
            a.U("updateLayerParameters requires a non-null layerBlock");
            throw null;
        }
        F f = f3157H;
        if (f.f1700e != 1.0f) {
            f.f1699d |= 1;
            f.f1700e = 1.0f;
        }
        if (f.f != 1.0f) {
            f.f1699d |= 2;
            f.f = 1.0f;
        }
        if (f.f1701g != 1.0f) {
            f.f1699d |= 4;
            f.f1701g = 1.0f;
        }
        if (f.f1702h != 0.0f) {
            f.f1699d |= 8;
            f.f1702h = 0.0f;
        }
        if (f.f1703i != 0.0f) {
            f.f1699d |= 16;
            f.f1703i = 0.0f;
        }
        f.e(0.0f);
        long j2 = w.f1782a;
        f.b(j2);
        f.g(j2);
        if (f.f1707m != 0.0f) {
            f.f1699d |= 256;
            f.f1707m = 0.0f;
        }
        if (f.f1708n != 0.0f) {
            f.f1699d |= 512;
            f.f1708n = 0.0f;
        }
        if (f.f1709o != 0.0f) {
            f.f1699d |= 1024;
            f.f1709o = 0.0f;
        }
        if (f.f1710p != 8.0f) {
            f.f1699d |= 2048;
            f.f1710p = 8.0f;
        }
        long j3 = M.f1744a;
        if (f.f1711q != j3) {
            f.f1699d |= 4096;
            f.f1711q = j3;
        }
        f.f(AbstractC0106m.f1767a);
        if (f.f1713s) {
            f.f1699d |= 16384;
            f.f1713s = false;
        }
        if (!i.a(null, null)) {
            f.f1699d |= 131072;
        }
        if (!AbstractC0106m.m(f.f1714t, 0)) {
            f.f1699d |= 32768;
            f.f1714t = 0;
        }
        f.f1715u = 9205357640488583168L;
        f.f1718x = null;
        f.f1699d = 0;
        C0190z c0190z = this.f3168o;
        f.f1716v = c0190z.f3266u;
        f.f1717w = c0190z.f3267v;
        f.f1715u = p028k1.w.Q(this.f);
        ((C0234w) C.a(c0190z)).getSnapshotObserver().a(this, I.f3101h, new C0034r0(13, cVar));
        C0182q c0182q = this.f3163C;
        if (c0182q == null) {
            c0182q = new C0182q();
            this.f3163C = c0182q;
        }
        c0182q.f3223a = f.f1700e;
        c0182q.f3224b = f.f;
        c0182q.f3225c = f.f1702h;
        c0182q.f3226d = f.f1703i;
        c0182q.f3227e = f.f1707m;
        c0182q.f = f.f1708n;
        c0182q.f3228g = f.f1709o;
        c0182q.f3229h = f.f1710p;
        c0182q.f3230i = f.f1711q;
        c0Var.i(f);
        this.f3172s = f.f1713s;
        this.f3176w = f.f1701g;
        if (!z2 || (c0234w = c0190z.f3257l) == null) {
            return;
        }
        c0234w.w(c0190z);
    }

    @Override // E0.b
    public final float c() {
        return this.f3168o.f3266u.c();
    }

    @Override // p024j0.e0
    public final boolean e() {
        return (this.f3167G == null || this.f3171r || !this.f3168o.A()) ? false : true;
    }

    @Override // p024j0.K
    public final K e0() {
        return this.f3169p;
    }

    @Override // p018h0.g
    public final E0.j getLayoutDirection() {
        return this.f3168o.f3267v;
    }

    @Override // p018h0.j
    public final long h(j jVar, long j2) {
        return K0(jVar, j2);
    }

    @Override // p024j0.K
    public final j h0() {
        return this;
    }

    @Override // p024j0.K
    public final boolean i0() {
        return this.f3177x != null;
    }

    @Override // p024j0.K
    public final C0190z k0() {
        return this.f3168o;
    }

    @Override // p024j0.K
    public final o l0() {
        o oVar = this.f3177x;
        if (oVar != null) {
            return oVar;
        }
        throw new IllegalStateException("Asking for measurement result of unmeasured layout modifier");
    }

    @Override // p018h0.j
    public final long m() {
        return this.f;
    }

    @Override // p024j0.K
    public final K m0() {
        return this.f3170q;
    }

    @Override // p018h0.j
    public final long n(long j2) {
        if (!C0().f1557p) {
            a.T("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        L0();
        while (this != null) {
            j2 = this.T0(j2, true);
            this = this.f3170q;
        }
        return j2;
    }

    @Override // p024j0.K
    public final long n0() {
        return this.f3179z;
    }

    @Override // p018h0.j
    public final long o(long j2) {
        if (!C0().f1557p) {
            a.T("LayoutCoordinate operations are only valid when isAttached is true");
            throw null;
        }
        j jVarA = p028k1.w.A(this);
        C0234w c0234w = (C0234w) C.a(this.f3168o);
        c0234w.A();
        return K0(jVarA, U.c.g(AbstractC0106m.r(c0234w.f3629P, j2), jVarA.n(0L)));
    }

    @Override // p024j0.K
    public final void p0() {
        R(this.f3179z, this.f3161A, this.f3173t);
    }

    public final void q0(X x2, b bVar, boolean z2) {
        if (x2 == this) {
            return;
        }
        X x3 = this.f3170q;
        if (x3 != null) {
            x3.q0(x2, bVar, z2);
        }
        long j2 = this.f3179z;
        float f = (int) (j2 >> 32);
        bVar.f1677a -= f;
        bVar.f1679c -= f;
        float f2 = (int) (j2 & 4294967295L);
        bVar.f1678b -= f2;
        bVar.f1680d -= f2;
        c0 c0Var = this.f3167G;
        if (c0Var != null) {
            c0Var.a(bVar, true);
            if (this.f3172s && z2) {
                long j3 = this.f;
                bVar.a(0.0f, 0.0f, (int) (j3 >> 32), (int) (j3 & 4294967295L));
            }
        }
    }

    public final long r0(X x2, long j2) {
        if (x2 == this) {
            return j2;
        }
        X x3 = this.f3170q;
        return (x3 == null || i.a(x2, x3)) ? z0(j2, true) : z0(x3.r0(x2, j2), true);
    }

    public final long s0(long j2) {
        return a.c(Math.max(0.0f, (f.d(j2) - P()) / 2.0f), Math.max(0.0f, (f.b(j2) - ((int) (this.f & 4294967295L))) / 2.0f));
    }

    public final float t0(long j2, long j3) {
        if (P() >= f.d(j3) && ((int) (this.f & 4294967295L)) >= f.b(j3)) {
            return Float.POSITIVE_INFINITY;
        }
        long jS0 = s0(j3);
        float fD = f.d(jS0);
        float fB = f.b(jS0);
        float fD2 = U.c.d(j2);
        float fMax = Math.max(0.0f, fD2 < 0.0f ? -fD2 : fD2 - P());
        float fE = U.c.e(j2);
        long jB = a.b(fMax, Math.max(0.0f, fE < 0.0f ? -fE : fE - ((int) (this.f & 4294967295L))));
        if ((fD <= 0.0f && fB <= 0.0f) || U.c.d(jB) > fD || U.c.e(jB) > fB) {
            return Float.POSITIVE_INFINITY;
        }
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jB >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jB & 4294967295L));
        return (fIntBitsToFloat2 * fIntBitsToFloat2) + (fIntBitsToFloat * fIntBitsToFloat);
    }

    public final void u0(V.o oVar, Y.c cVar) {
        c0 c0Var = this.f3167G;
        if (c0Var != null) {
            c0Var.c(oVar, cVar);
            return;
        }
        long j2 = this.f3179z;
        float f = (int) (j2 >> 32);
        float f2 = (int) (j2 & 4294967295L);
        oVar.p(f, f2);
        w0(oVar, cVar);
        oVar.p(-f, -f2);
    }

    public final void v0(V.o oVar, C0099f c0099f) {
        long j2 = this.f;
        oVar.getClass();
        oVar.q(0.5f, 0.5f, ((int) (j2 >> 32)) - 0.5f, ((int) (j2 & 4294967295L)) - 0.5f, c0099f);
    }

    public final void w0(V.o oVar, Y.c cVar) {
        n nVarD0 = D0(4);
        if (nVarD0 == null) {
            O0(oVar, cVar);
            return;
        }
        C0190z c0190z = this.f3168o;
        c0190z.getClass();
        B sharedDrawScope = ((C0234w) C.a(c0190z)).getSharedDrawScope();
        long jQ = p028k1.w.Q(this.f);
        sharedDrawScope.getClass();
        d dVar = null;
        while (nVarD0 != null) {
            if (nVarD0 instanceof InterfaceC0176k) {
                sharedDrawScope.e(oVar, jQ, this, (InterfaceC0176k) nVarD0, cVar);
            } else if ((nVarD0.f & 4) != 0 && (nVarD0 instanceof AbstractC0174i)) {
                int i2 = 0;
                for (n nVar = ((AbstractC0174i) nVarD0).f3207r; nVar != null; nVar = nVar.f1550i) {
                    if ((nVar.f & 4) != 0) {
                        i2++;
                        if (i2 == 1) {
                            nVarD0 = nVar;
                        } else {
                            if (dVar == null) {
                                dVar = new d(new n[16]);
                            }
                            if (nVarD0 != null) {
                                dVar.b(nVarD0);
                                nVarD0 = null;
                            }
                            dVar.b(nVar);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            nVarD0 = a.e(dVar);
        }
    }

    public abstract void x0();

    public final X y0(X x2) {
        C0190z c0190zQ = x2.f3168o;
        C0190z c0190z = this.f3168o;
        if (c0190zQ == c0190z) {
            n nVarC0 = x2.C0();
            n nVar = C0().f1546d;
            if (!nVar.f1557p) {
                a.T("visitLocalAncestors called on an unattached node");
                throw null;
            }
            for (n nVar2 = nVar.f1549h; nVar2 != null; nVar2 = nVar2.f1549h) {
                if ((nVar2.f & 2) != 0 && nVar2 == nVarC0) {
                    return x2;
                }
            }
            return this;
        }
        while (c0190zQ.f3259n > c0190z.f3259n) {
            c0190zQ = c0190zQ.q();
            i.b(c0190zQ);
        }
        C0190z c0190zQ2 = c0190z;
        while (c0190zQ2.f3259n > c0190zQ.f3259n) {
            c0190zQ2 = c0190zQ2.q();
            i.b(c0190zQ2);
        }
        while (c0190zQ != c0190zQ2) {
            c0190zQ = c0190zQ.q();
            c0190zQ2 = c0190zQ2.q();
            if (c0190zQ == null || c0190zQ2 == null) {
                throw new IllegalArgumentException("layouts are not part of the same hierarchy");
            }
        }
        if (c0190zQ2 == c0190z) {
            return this;
        }
        return c0190zQ == x2.f3168o ? x2 : (C0181p) c0190zQ.f3271z.f549c;
    }

    @Override // p018h0.j
    public final long z(long j2) {
        long jN = n(j2);
        C0234w c0234w = (C0234w) C.a(this.f3168o);
        c0234w.A();
        return AbstractC0106m.r(c0234w.f3628O, jN);
    }

    public final long z0(long j2, boolean z2) {
        if (z2 || !this.f3113i) {
            long j3 = this.f3179z;
            j2 = a.b(U.c.d(j2) - ((int) (j3 >> 32)), U.c.e(j2) - ((int) (j3 & 4294967295L)));
        }
        c0 c0Var = this.f3167G;
        return c0Var != null ? c0Var.f(j2, true) : j2;
    }
}
