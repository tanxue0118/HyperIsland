package p024j0;

import C.C0043w;
import E.d;
import E0.a;
import F1.C0068o;
import I1.i;
import O.n;
import V.F;
import p004b0.c;
import p018h0.u;
import p027k0.C0234w;
import p030m.AbstractC0248g;

/* JADX INFO: loaded from: classes.dex */
public final class N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0190z f3128a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3130c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3131d;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public a f3135i;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final i f3129b = new i(7);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final i f3132e = new i(10);
    public final d f = new d(new C0190z[16]);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final long f3133g = 1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final d f3134h = new d(new M[16]);

    public N(C0190z c0190z) {
        this.f3128a = c0190z;
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0018  */
    public static boolean b(C0190z c0190z, a aVar) {
        boolean zK0;
        C0190z c0190z2 = c0190z.f;
        if (c0190z2 == null) {
            return false;
        }
        H h2 = c0190z.f3239A;
        if (aVar == null) {
            F f = h2.f3097r;
            a aVar2 = f != null ? f.f3043o : null;
            if (aVar2 == null || c0190z2 == null) {
                zK0 = false;
            } else {
                w1.i.b(f);
                zK0 = f.k0(aVar2.f718a);
            }
        } else if (c0190z2 != null) {
            F f2 = h2.f3097r;
            w1.i.b(f2);
            zK0 = f2.k0(aVar.f718a);
        } else {
            zK0 = false;
        }
        C0190z c0190zQ = c0190z.q();
        if (zK0 && c0190zQ != null) {
            if (c0190zQ.f == null) {
                C0190z.J(c0190zQ, false, 3);
            } else if (c0190z.o() == 1) {
                C0190z.H(c0190zQ, false, 3);
            } else if (c0190z.o() == 2) {
                c0190zQ.G(false);
            }
        }
        return zK0;
    }

    public static boolean c(C0190z c0190z, a aVar) {
        boolean zF;
        if (aVar != null) {
            if (c0190z.f3248J == 3) {
                c0190z.f();
            }
            zF = c0190z.f3239A.f3096q.k0(aVar.f718a);
        } else {
            zF = C0190z.F(c0190z);
        }
        C0190z c0190zQ = c0190z.q();
        if (zF && c0190zQ != null) {
            int i2 = c0190z.f3239A.f3096q.f3068n;
            if (i2 == 1) {
                C0190z.J(c0190zQ, false, 3);
            } else if (i2 == 2) {
                c0190zQ.I(false);
            }
        }
        return zF;
    }

    public static boolean f(C0190z c0190z) {
        return c0190z.f3239A.f3083c && g(c0190z);
    }

    public static boolean g(C0190z c0190z) {
        G g2 = c0190z.f3239A.f3096q;
        return g2.f3068n == 1 || g2.f3076v.e();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void a(boolean z2) {
        Object[] objArr;
        i iVar = this.f3132e;
        if (z2) {
            d dVar = (d) iVar.f1145e;
            dVar.g();
            C0190z c0190z = this.f3128a;
            dVar.b(c0190z);
            c0190z.f3246H = true;
        }
        b0 b0Var = b0.f3183b;
        d dVar2 = (d) iVar.f1145e;
        dVar2.o(b0Var);
        int i2 = dVar2.f;
        C0190z[] c0190zArr = (C0190z[]) iVar.f;
        if (c0190zArr == null || c0190zArr.length < i2) {
            objArr = c0190zArr;
            objArr = new C0190z[Math.max(16, i2)];
        }
        objArr = c0190zArr;
        iVar.f = null;
        for (int i3 = 0; i3 < i2; i3++) {
            objArr[i3] = dVar2.f706d[i3];
        }
        dVar2.g();
        for (int i4 = i2 - 1; -1 < i4; i4--) {
            C0190z c0190z2 = objArr[i4];
            w1.i.b(c0190z2);
            if (c0190z2.f3246H) {
                i.i(c0190z2);
            }
        }
        iVar.f = objArr;
    }

    public final void d(C0190z c0190z, boolean z2) {
        i iVar = this.f3129b;
        if (((o0) ((i) (z2 ? iVar.f1145e : iVar.f)).f).isEmpty()) {
            return;
        }
        if (!this.f3130c) {
            p000a.a.T("forceMeasureTheSubtree should be executed during the measureAndLayout pass");
            throw null;
        }
        if (z2 ? c0190z.f3239A.f : c0190z.f3239A.f3083c) {
            p000a.a.S("node not yet measured");
            throw null;
        }
        e(c0190z, z2);
    }

    public final void e(C0190z c0190z, boolean z2) {
        F f;
        A a2;
        d dVarT = c0190z.t();
        int i2 = dVarT.f;
        i iVar = this.f3129b;
        boolean z3 = true;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z2 = (C0190z) objArr[i3];
                if ((!z2 && g(c0190z2)) || (z2 && (c0190z2.o() == 1 || ((f = c0190z2.f3239A.f3097r) != null && (a2 = f.f3047s) != null && a2.e())))) {
                    boolean zJ = c.J(c0190z2);
                    H h2 = c0190z2.f3239A;
                    if (zJ && !z2) {
                        if (h2.f && ((o0) ((i) iVar.f1145e).f).contains(c0190z2)) {
                            j(c0190z2, true, false);
                        } else {
                            d(c0190z2, true);
                        }
                    }
                    if (z2 ? h2.f : h2.f3083c) {
                        boolean zContains = ((o0) ((i) iVar.f1145e).f).contains(c0190z2);
                        if (!z2) {
                            zContains = zContains || ((o0) ((i) iVar.f).f).contains(c0190z2);
                        }
                        if (zContains) {
                            j(c0190z2, z2, false);
                        }
                    }
                    if (!(z2 ? h2.f : h2.f3083c)) {
                        e(c0190z2, z2);
                    }
                }
                i3++;
            } while (i3 < i2);
        }
        H h3 = c0190z.f3239A;
        if (z2 ? h3.f : h3.f3083c) {
            boolean zContains2 = ((o0) ((i) iVar.f1145e).f).contains(c0190z);
            if (z2) {
                z3 = zContains2;
            } else if (!zContains2 && !((o0) ((i) iVar.f).f).contains(c0190z)) {
                z3 = false;
            }
            if (z3) {
                j(c0190z, z2, false);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:80:0x010c A[LOOP:1: B:38:0x0085->B:80:0x010c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:98:0x010f A[EDGE_INSN: B:98:0x010f->B:81:0x010f BREAK  A[LOOP:1: B:38:0x0085->B:80:0x010c], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v12 */
    /* JADX WARN: Type inference failed for: r11v13, types: [O.n] */
    /* JADX WARN: Type inference failed for: r11v15 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v17 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v6, types: [O.n] */
    /* JADX WARN: Type inference failed for: r11v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v11 */
    /* JADX WARN: Type inference failed for: r13v12 */
    /* JADX WARN: Type inference failed for: r13v13 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v4 */
    /* JADX WARN: Type inference failed for: r13v5, types: [E.d] */
    /* JADX WARN: Type inference failed for: r13v7 */
    /* JADX WARN: Type inference failed for: r13v8, types: [E.d] */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r14v4 */
    public final boolean h(v1.a aVar) {
        boolean z2;
        n nVar;
        ?? E2;
        C0190z c0190z;
        i iVar = this.f3129b;
        C0190z c0190z2 = this.f3128a;
        if (!c0190z2.A()) {
            p000a.a.S("performMeasureAndLayout called with unattached root");
            throw null;
        }
        if (!c0190z2.B()) {
            p000a.a.S("performMeasureAndLayout called with unplaced root");
            throw null;
        }
        if (this.f3130c) {
            p000a.a.S("performMeasureAndLayout called during measure layout");
            throw null;
        }
        int i2 = 0;
        if (this.f3135i != null) {
            this.f3130c = true;
            this.f3131d = true;
            try {
                if (iVar.l()) {
                    z2 = false;
                    while (true) {
                        boolean zL = iVar.l();
                        i iVar2 = (i) iVar.f1145e;
                        if (!zL) {
                            break;
                        }
                        boolean zIsEmpty = ((o0) iVar2.f).isEmpty();
                        boolean z3 = !zIsEmpty;
                        if (zIsEmpty) {
                            i iVar3 = (i) iVar.f;
                            C0190z c0190z3 = (C0190z) ((o0) iVar3.f).first();
                            iVar3.m(c0190z3);
                            c0190z = c0190z3;
                        } else {
                            c0190z = (C0190z) ((o0) iVar2.f).first();
                            iVar2.m(c0190z);
                        }
                        boolean zJ = j(c0190z, z3, true);
                        if (c0190z == c0190z2 && zJ) {
                            z2 = true;
                        }
                    }
                    if (aVar != null) {
                        aVar.d();
                    }
                } else {
                    z2 = false;
                }
                this.f3130c = false;
                this.f3131d = false;
            } catch (Throwable th) {
                this.f3130c = false;
                this.f3131d = false;
                throw th;
            }
        } else {
            z2 = false;
        }
        d dVar = this.f;
        int i3 = dVar.f;
        if (i3 > 0) {
            Object[] objArr = dVar.f706d;
            int i4 = 0;
            while (true) {
                C0043w c0043w = ((C0190z) objArr[i4]).f3271z;
                C0181p c0181p = (C0181p) c0043w.f549c;
                boolean zH = Y.h(128);
                if (zH) {
                    nVar = c0181p.f3221L;
                } else {
                    nVar = c0181p.f3221L.f1549h;
                    if (nVar != null) {
                    }
                    i4++;
                    if (i4 >= i3) {
                        break;
                    }
                    i2 = 0;
                }
                F f = X.f3157H;
                n nVarE0 = c0181p.E0(zH);
                while (nVarE0 != null && (nVarE0.f1548g & 128) != 0) {
                    if ((nVarE0.f & 128) != 0) {
                        ?? dVar2 = 0;
                        ?? r11 = nVarE0;
                        while (r11 != 0) {
                            if (r11 instanceof r) {
                                ((r) r11).A((C0181p) c0043w.f549c);
                            } else {
                                if ((r11.f & 128) != 0 && (r11 instanceof AbstractC0174i)) {
                                    n nVar2 = ((AbstractC0174i) r11).f3207r;
                                    int i5 = i2;
                                    while (nVar2 != null) {
                                        if ((nVar2.f & 128) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                E2 = r11;
                                                dVar2 = dVar2;
                                                dVar2 = dVar2;
                                                E2 = nVar2;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new d(new n[16]);
                                                }
                                                if (E2 != 0) {
                                                    dVar2.b(E2);
                                                    E2 = 0;
                                                }
                                                dVar2.b(nVar2);
                                            }
                                        } else {
                                            E2 = r11;
                                            dVar2 = dVar2;
                                        }
                                        nVar2 = nVar2.f1550i;
                                        E2 = E2;
                                        dVar2 = dVar2;
                                    }
                                    if (i5 == 1) {
                                        E2 = r11;
                                        dVar2 = dVar2;
                                    }
                                }
                                i2 = 0;
                                r11 = E2;
                                dVar2 = dVar2;
                            }
                            E2 = r11;
                            dVar2 = dVar2;
                            E2 = p000a.a.e(dVar2);
                            i2 = 0;
                            r11 = E2;
                            dVar2 = dVar2;
                        }
                    }
                    if (nVarE0 == nVar) {
                        break;
                    }
                    nVarE0 = nVarE0.f1550i;
                    i2 = 0;
                }
                i4++;
                if (i4 >= i3) {
                    break;
                    break;
                }
                i2 = 0;
            }
        }
        dVar.g();
        return z2;
    }

    public final void i() {
        i iVar = this.f3129b;
        if (iVar.l()) {
            C0190z c0190z = this.f3128a;
            if (!c0190z.A()) {
                p000a.a.S("performMeasureAndLayout called with unattached root");
                throw null;
            }
            if (!c0190z.B()) {
                p000a.a.S("performMeasureAndLayout called with unplaced root");
                throw null;
            }
            if (this.f3130c) {
                p000a.a.S("performMeasureAndLayout called during measure layout");
                throw null;
            }
            if (this.f3135i != null) {
                this.f3130c = true;
                this.f3131d = false;
                try {
                    if (!((o0) ((i) iVar.f1145e).f).isEmpty()) {
                        if (c0190z.f != null) {
                            l(c0190z, true);
                        } else {
                            k(c0190z);
                        }
                    }
                    l(c0190z, false);
                } finally {
                    this.f3130c = false;
                    this.f3131d = false;
                }
            }
        }
    }

    public final boolean j(C0190z c0190z, boolean z2, boolean z3) {
        a aVar;
        boolean zC;
        C0190z c0190zQ;
        u placementScope;
        C0181p c0181p;
        C0190z c0190zQ2;
        C0190z c0190zQ3;
        F f;
        A a2;
        F f2;
        A a3;
        int i2 = 0;
        if (c0190z.f3247I) {
            return false;
        }
        boolean zB = c0190z.B();
        H h2 = c0190z.f3239A;
        if (!zB && !h2.f3096q.f3075u && !f(c0190z) && !w1.i.a(c0190z.C(), Boolean.TRUE) && ((!h2.f || (c0190z.o() != 1 && ((f2 = h2.f3097r) == null || (a3 = f2.f3047s) == null || !a3.e()))) && !h2.f3096q.f3076v.e() && ((f = h2.f3097r) == null || (a2 = f.f3047s) == null || !a2.e()))) {
            return false;
        }
        C0190z c0190z2 = this.f3128a;
        if (c0190z == c0190z2) {
            aVar = this.f3135i;
            w1.i.b(aVar);
        } else {
            aVar = null;
        }
        if (z2) {
            zC = h2.f ? b(c0190z, aVar) : false;
            if (z3 && ((zC || h2.f3086g) && w1.i.a(c0190z.C(), Boolean.TRUE))) {
                if (c0190z.f3248J == 3) {
                    c0190z.g();
                }
                F f3 = h2.f3097r;
                w1.i.b(f3);
                try {
                    f3.f3037i = true;
                    if (!f3.f3041m) {
                        p000a.a.T("replace() called on item that was not placed");
                        throw null;
                    }
                    f3.f3053y = false;
                    boolean z4 = f3.f3046r;
                    f3.i0(f3.f3044p, f3.f3045q);
                    if (z4 && !f3.f3053y && (c0190zQ3 = f3.f3054z.f3081a.q()) != null) {
                        c0190zQ3.G(false);
                    }
                    f3.f3037i = false;
                } catch (Throwable th) {
                    f3.f3037i = false;
                    throw th;
                }
            }
        } else {
            zC = h2.f3083c ? c(c0190z, aVar) : false;
            if (z3 && h2.f3084d && (c0190z == c0190z2 || ((c0190zQ2 = c0190z.q()) != null && c0190zQ2.B() && h2.f3096q.f3075u))) {
                G g2 = h2.f3096q;
                if (c0190z == c0190z2) {
                    if (c0190z.f3248J == 3) {
                        c0190z.g();
                    }
                    C0190z c0190zQ4 = c0190z.q();
                    if (c0190zQ4 == null || (c0181p = (C0181p) c0190zQ4.f3271z.f549c) == null || (placementScope = c0181p.f3116l) == null) {
                        placementScope = ((C0234w) C.a(c0190z)).getPlacementScope();
                    }
                    u.f(placementScope, g2, 0, 0);
                } else {
                    if (c0190z.f3248J == 3) {
                        c0190z.g();
                    }
                    g2.getClass();
                    try {
                        g2.f3063i = true;
                        if (!g2.f3067m) {
                            p000a.a.T("replace called on unplaced item");
                            throw null;
                        }
                        boolean z5 = g2.f3074t;
                        g2.i0(g2.f3069o, g2.f3071q, g2.f3070p);
                        if (z5 && !g2.f3056B && (c0190zQ = g2.f3062H.f3081a.q()) != null) {
                            c0190zQ.I(false);
                        }
                        g2.f3063i = false;
                    } catch (Throwable th2) {
                        g2.f3063i = false;
                        throw th2;
                    }
                }
                ((d) this.f3132e.f1145e).b(c0190z);
                c0190z.f3246H = true;
            }
        }
        d dVar = this.f3134h;
        if (dVar.k()) {
            int i3 = dVar.f;
            if (i3 > 0) {
                Object[] objArr = dVar.f706d;
                do {
                    M m2 = (M) objArr[i2];
                    if (m2.f3125a.A()) {
                        boolean z6 = m2.f3126b;
                        boolean z7 = m2.f3127c;
                        C0190z c0190z3 = m2.f3125a;
                        if (z6) {
                            C0190z.H(c0190z3, z7, 2);
                        } else {
                            C0190z.J(c0190z3, z7, 2);
                        }
                    }
                    i2++;
                } while (i2 < i3);
            }
            dVar.g();
        }
        return zC;
    }

    public final void k(C0190z c0190z) {
        d dVarT = c0190z.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z2 = (C0190z) objArr[i3];
                if (g(c0190z2)) {
                    if (c.J(c0190z2)) {
                        l(c0190z2, true);
                    } else {
                        k(c0190z2);
                    }
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void l(C0190z c0190z, boolean z2) {
        a aVar;
        if (c0190z.f3247I) {
            return;
        }
        if (c0190z == this.f3128a) {
            aVar = this.f3135i;
            w1.i.b(aVar);
        } else {
            aVar = null;
        }
        if (z2) {
            b(c0190z, aVar);
        } else {
            c(c0190z, aVar);
        }
    }

    public final boolean m(C0190z c0190z, boolean z2) {
        int iB = AbstractC0248g.b(c0190z.f3239A.f3082b);
        if (iB == 0 || iB == 1) {
            return false;
        }
        if (iB == 2 || iB == 3) {
            this.f3134h.b(new M(c0190z, false, z2));
            return false;
        }
        if (iB != 4) {
            throw new C0068o();
        }
        H h2 = c0190z.f3239A;
        if (h2.f3083c && !z2) {
            return false;
        }
        h2.f3083c = true;
        if (c0190z.f3247I) {
            return false;
        }
        if (!c0190z.B() && !f(c0190z)) {
            return false;
        }
        C0190z c0190zQ = c0190z.q();
        if (c0190zQ == null || !c0190zQ.f3239A.f3083c) {
            this.f3129b.h(c0190z, false);
        }
        return !this.f3131d;
    }

    public final void n(long j2) {
        a aVar = this.f3135i;
        if (aVar == null ? false : a.b(aVar.f718a, j2)) {
            return;
        }
        if (this.f3130c) {
            p000a.a.S("updateRootConstraints called while measuring");
            throw null;
        }
        this.f3135i = new a(j2);
        C0190z c0190z = this.f3128a;
        C0190z c0190z2 = c0190z.f;
        H h2 = c0190z.f3239A;
        if (c0190z2 != null) {
            h2.f = true;
        }
        h2.f3083c = true;
        this.f3129b.h(c0190z, c0190z2 != null);
    }
}
