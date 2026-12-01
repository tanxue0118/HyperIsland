package p024j0;

import C.A;
import C.A0;
import C.AbstractC0026n;
import C.C0029o0;
import C.C0034r0;
import C.C0035s;
import C.C0043w;
import C.C0049z;
import C.G;
import C.InterfaceC0020k;
import E0.a;
import E0.b;
import E0.j;
import H0.c;
import H0.d;
import H0.t;
import I1.i;
import O.l;
import O.m;
import O.o;
import V.F;
import java.util.List;
import p018h0.n;
import p027k0.C0234w;
import p027k0.I0;
import p027k0.P;
import p030m.AbstractC0248g;
import p041q0.h;

/* JADX INFO: renamed from: j0.z, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0190z implements InterfaceC0020k, e0, InterfaceC0171f {

    /* JADX INFO: renamed from: L, reason: collision with root package name */
    public static final C0187w f3236L = new C0187w();

    /* JADX INFO: renamed from: M, reason: collision with root package name */
    public static final C0186v f3237M = new C0186v();

    /* JADX INFO: renamed from: N, reason: collision with root package name */
    public static final C0035s f3238N = new C0035s(2);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public final H f3239A;

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public X f3240B;

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public boolean f3241C;

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public o f3242D;

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public o f3243E;

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public c f3244F;

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public d f3245G;

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public boolean f3246H;

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public boolean f3247I;

    /* JADX INFO: renamed from: J, reason: collision with root package name */
    public int f3248J;

    /* JADX INFO: renamed from: K, reason: collision with root package name */
    public int f3249K;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f3250d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3251e;
    public C0190z f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3252g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final i f3253h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public E.d f3254i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3255j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public C0190z f3256k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public C0234w f3257l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public t f3258m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f3259n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3260o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public h f3261p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final E.d f3262q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f3263r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public n f3264s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public i f3265t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public b f3266u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public j f3267v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public I0 f3268w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public A f3269x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public boolean f3270y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public final C0043w f3271z;

    public C0190z(int i2, int i3, boolean z2) {
        this(p041q0.i.f4544a.addAndGet(1), (i2 & 1) != 0 ? false : z2);
    }

    public static boolean F(C0190z c0190z) {
        G g2 = c0190z.f3239A.f3096q;
        a aVar = g2.f3066l ? new a(g2.f2762g) : null;
        if (aVar == null) {
            c0190z.getClass();
            return false;
        }
        if (c0190z.f3248J == 3) {
            c0190z.f();
        }
        return c0190z.f3239A.f3096q.k0(aVar.f718a);
    }

    public static void H(C0190z c0190z, boolean z2, int i2) {
        C0190z c0190zQ;
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        boolean z3 = (i2 & 4) != 0;
        if (c0190z.f == null) {
            p000a.a.T("Lookahead measure cannot be requested on a node that is not a part of theLookaheadScope");
            throw null;
        }
        C0234w c0234w = c0190z.f3257l;
        if (c0234w == null || c0190z.f3260o || c0190z.f3250d) {
            return;
        }
        c0234w.x(c0190z, true, z2, true);
        if (z3) {
            F f = c0190z.f3239A.f3097r;
            w1.i.b(f);
            H h2 = f.f3054z;
            C0190z c0190zQ2 = h2.f3081a.q();
            int i3 = h2.f3081a.f3248J;
            if (c0190zQ2 == null || i3 == 3) {
                return;
            }
            while (c0190zQ2.f3248J == i3 && (c0190zQ = c0190zQ2.q()) != null) {
                c0190zQ2 = c0190zQ;
            }
            int iB = AbstractC0248g.b(i3);
            if (iB == 0) {
                if (c0190zQ2.f != null) {
                    H(c0190zQ2, z2, 6);
                    return;
                } else {
                    J(c0190zQ2, z2, 6);
                    return;
                }
            }
            if (iB != 1) {
                throw new IllegalStateException("Intrinsics isn't used by the parent");
            }
            if (c0190zQ2.f != null) {
                c0190zQ2.G(z2);
            } else {
                c0190zQ2.I(z2);
            }
        }
    }

    public static void J(C0190z c0190z, boolean z2, int i2) {
        C0234w c0234w;
        C0190z c0190zQ;
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        boolean z3 = (i2 & 4) != 0;
        if (c0190z.f3260o || c0190z.f3250d || (c0234w = c0190z.f3257l) == null) {
            return;
        }
        c0234w.x(c0190z, false, z2, true);
        if (z3) {
            H h2 = c0190z.f3239A.f3096q.f3062H;
            C0190z c0190zQ2 = h2.f3081a.q();
            int i3 = h2.f3081a.f3248J;
            if (c0190zQ2 == null || i3 == 3) {
                return;
            }
            while (c0190zQ2.f3248J == i3 && (c0190zQ = c0190zQ2.q()) != null) {
                c0190zQ2 = c0190zQ;
            }
            int iB = AbstractC0248g.b(i3);
            if (iB == 0) {
                J(c0190zQ2, z2, 6);
            } else {
                if (iB != 1) {
                    throw new IllegalStateException("Intrinsics isn't used by the parent");
                }
                c0190zQ2.I(z2);
            }
        }
    }

    public static void K(C0190z c0190z) {
        int i2 = AbstractC0189y.f3235a[AbstractC0248g.b(c0190z.f3239A.f3082b)];
        H h2 = c0190z.f3239A;
        if (i2 != 1) {
            throw new IllegalStateException("Unexpected state ".concat(AbstractC0026n.q(h2.f3082b)));
        }
        if (h2.f) {
            H(c0190z, true, 6);
            return;
        }
        if (h2.f3086g) {
            c0190z.G(true);
        }
        if (h2.f3083c) {
            J(c0190z, true, 6);
        } else if (h2.f3084d) {
            c0190z.I(true);
        }
    }

    public final boolean A() {
        return this.f3257l != null;
    }

    public final boolean B() {
        return this.f3239A.f3096q.f3074t;
    }

    public final Boolean C() {
        F f = this.f3239A.f3097r;
        if (f != null) {
            return Boolean.valueOf(f.f3046r);
        }
        return null;
    }

    public final void D(C0190z c0190z) {
        if (c0190z.f3239A.f3092m > 0) {
            H h2 = this.f3239A;
            h2.b(h2.f3092m - 1);
        }
        if (this.f3257l != null) {
            c0190z.i();
        }
        c0190z.f3256k = null;
        ((X) c0190z.f3271z.f550d).f3170q = null;
        if (c0190z.f3250d) {
            this.f3252g--;
            E.d dVar = (E.d) c0190z.f3253h.f1145e;
            int i2 = dVar.f;
            if (i2 > 0) {
                Object[] objArr = dVar.f706d;
                int i3 = 0;
                do {
                    ((X) ((C0190z) objArr[i3]).f3271z.f550d).f3170q = null;
                    i3++;
                } while (i3 < i2);
            }
        }
        z();
        E();
    }

    public final void E() {
        if (!this.f3250d) {
            this.f3263r = true;
            return;
        }
        C0190z c0190zQ = q();
        if (c0190zQ != null) {
            c0190zQ.E();
        }
    }

    public final void G(boolean z2) {
        C0234w c0234w;
        if (this.f3250d || (c0234w = this.f3257l) == null) {
            return;
        }
        c0234w.y(this, true, z2);
    }

    public final void I(boolean z2) {
        C0234w c0234w;
        if (this.f3250d || (c0234w = this.f3257l) == null) {
            return;
        }
        c0234w.y(this, false, z2);
    }

    public final void L() {
        E.d dVarT = t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z = (C0190z) objArr[i3];
                int i4 = c0190z.f3249K;
                c0190z.f3248J = i4;
                if (i4 != 3) {
                    c0190z.L();
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void M(b bVar) {
        if (w1.i.a(this.f3266u, bVar)) {
            return;
        }
        this.f3266u = bVar;
        x();
        C0190z c0190zQ = q();
        if (c0190zQ != null) {
            c0190zQ.v();
        }
        w();
        for (O.n nVar = (O.n) this.f3271z.f; nVar != null; nVar = nVar.f1550i) {
            if ((nVar.f & 16) != 0) {
                ((i0) nVar).m();
            } else if (nVar instanceof S.b) {
                ((S.b) nVar).v0();
            }
        }
    }

    public final void N(C0190z c0190z) {
        if (w1.i.a(c0190z, this.f)) {
            return;
        }
        this.f = c0190z;
        if (c0190z != null) {
            H h2 = this.f3239A;
            if (h2.f3097r == null) {
                h2.f3097r = new F(h2);
            }
            C0043w c0043w = this.f3271z;
            X x2 = ((C0181p) c0043w.f549c).f3169p;
            for (X x3 = (X) c0043w.f550d; !w1.i.a(x3, x2) && x3 != null; x3 = x3.f3169p) {
                x3.x0();
            }
        }
        x();
    }

    public final void O(n nVar) {
        if (w1.i.a(this.f3264s, nVar)) {
            return;
        }
        this.f3264s = nVar;
        i iVar = this.f3265t;
        if (iVar != null) {
            ((C0029o0) iVar.f).setValue(nVar);
        }
        x();
    }

    public final void P(o oVar) {
        if (!(!this.f3250d || this.f3242D == l.f1545a)) {
            p000a.a.S("Modifiers are not supported on virtual LayoutNodes");
            throw null;
        }
        if (this.f3247I) {
            p000a.a.S("modifier is updated when deactivated");
            throw null;
        }
        if (A()) {
            c(oVar);
        } else {
            this.f3243E = oVar;
        }
    }

    public final void Q() {
        if (this.f3252g <= 0 || !this.f3255j) {
            return;
        }
        int i2 = 0;
        this.f3255j = false;
        E.d dVar = this.f3254i;
        if (dVar == null) {
            dVar = new E.d(new C0190z[16]);
            this.f3254i = dVar;
        }
        dVar.g();
        E.d dVar2 = (E.d) this.f3253h.f1145e;
        int i3 = dVar2.f;
        if (i3 > 0) {
            Object[] objArr = dVar2.f706d;
            do {
                C0190z c0190z = (C0190z) objArr[i2];
                if (c0190z.f3250d) {
                    dVar.c(dVar.f, c0190z.t());
                } else {
                    dVar.b(c0190z);
                }
                i2++;
            } while (i2 < i3);
        }
        H h2 = this.f3239A;
        h2.f3096q.f3078x = true;
        F f = h2.f3097r;
        if (f != null) {
            f.f3049u = true;
        }
    }

    @Override // C.InterfaceC0020k
    public final void a() {
        t tVar = this.f3258m;
        if (tVar != null) {
            tVar.a();
        }
        this.f3247I = true;
        C0043w c0043w = this.f3271z;
        for (O.n nVar = (l0) c0043w.f551e; nVar != null; nVar = nVar.f1549h) {
            if (nVar.f1557p) {
                nVar.q0();
            }
        }
        O.n nVar2 = (l0) c0043w.f551e;
        for (O.n nVar3 = nVar2; nVar3 != null; nVar3 = nVar3.f1549h) {
            if (nVar3.f1557p) {
                nVar3.s0();
            }
        }
        while (nVar2 != null) {
            if (nVar2.f1557p) {
                nVar2.n0();
            }
            nVar2 = nVar2.f1549h;
        }
        if (A()) {
            y();
        }
    }

    @Override // C.InterfaceC0020k
    public final void b() {
        t tVar = this.f3258m;
        if (tVar != null) {
            tVar.b();
        }
        C0043w c0043w = this.f3271z;
        X x2 = ((C0181p) c0043w.f549c).f3169p;
        for (X x3 = (X) c0043w.f550d; !w1.i.a(x3, x2) && x3 != null; x3 = x3.f3169p) {
            x3.f3171r = true;
            x3.f3165E.d();
            if (x3.f3167G != null) {
                x3.U0(null, false);
                x3.f3168o.I(false);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void c(o oVar) {
        this.f3242D = oVar;
        C0043w c0043w = this.f3271z;
        O.n nVar = (O.n) c0043w.f;
        O.n nVarB = T.f3141a;
        if (nVar == nVarB) {
            p000a.a.T("padChain called on already padded chain");
            throw null;
        }
        nVar.f1549h = nVarB;
        nVarB.f1550i = nVar;
        E.d dVar = (E.d) c0043w.f552g;
        int i2 = 0;
        int i3 = dVar != null ? dVar.f : 0;
        E.d dVar2 = (E.d) c0043w.f553h;
        if (dVar2 == null) {
            dVar2 = new E.d(new m[16]);
        }
        E.d dVar3 = dVar2;
        int i4 = dVar3.f;
        if (i4 < 16) {
            i4 = 16;
        }
        E.d dVar4 = new E.d(new o[i4]);
        dVar4.b(oVar);
        G g2 = null;
        while (dVar4.k()) {
            o oVar2 = (o) dVar4.m(dVar4.f - 1);
            if (oVar2 instanceof O.i) {
                O.i iVar = (O.i) oVar2;
                dVar4.b(iVar.f1542b);
                dVar4.b(iVar.f1541a);
            } else if (oVar2 instanceof m) {
                dVar3.b(oVar2);
            } else {
                if (g2 == null) {
                    g2 = new G(14, dVar3);
                }
                oVar2.c(g2);
                g2 = g2;
            }
        }
        int i5 = dVar3.f;
        O.n nVar2 = (l0) c0043w.f551e;
        C0190z c0190z = (C0190z) c0043w.f548b;
        if (i5 == i3) {
            O.n nVar3 = nVarB.f1550i;
            int i6 = 0;
            while (nVar3 != null && i6 < i3) {
                if (dVar == null) {
                    p000a.a.U("expected prior modifier list to be non-empty");
                    throw null;
                }
                m mVar = (m) dVar.f706d[i6];
                m mVar2 = (m) dVar3.f706d[i6];
                char c2 = w1.i.a(mVar, mVar2) ? (char) 2 : O.a.a(mVar, mVar2) ? (char) 1 : (char) 0;
                if (c2 == 0) {
                    nVar3 = nVar3.f1549h;
                    break;
                }
                if (c2 == 1) {
                    C0043w.k(mVar, mVar2, nVar3);
                }
                nVar3 = nVar3.f1550i;
                i6++;
            }
            O.n nVar4 = nVar3;
            if (i6 < i3) {
                if (dVar == null) {
                    p000a.a.U("expected prior modifier list to be non-empty");
                    throw null;
                }
                if (nVar4 == null) {
                    p000a.a.U("structuralUpdate requires a non-null tail");
                    throw null;
                }
                c0043w.i(i6, dVar, dVar3, nVar4, (c0190z.f3243E != null ? 1 : 0) ^ 1);
                i2 = 1;
            }
        } else {
            o oVar3 = c0190z.f3243E;
            if (oVar3 != null && i3 == 0) {
                for (int i7 = 0; i7 < dVar3.f; i7++) {
                    nVarB = C0043w.b((m) dVar3.f706d[i7], nVarB);
                }
                for (O.n nVar5 = nVar2.f1549h; nVar5 != null && nVar5 != T.f3141a; nVar5 = nVar5.f1549h) {
                    i2 |= nVar5.f;
                    nVar5.f1548g = i2;
                }
            } else if (i5 != 0) {
                if (dVar == null) {
                    dVar = new E.d(new m[16]);
                }
                c0043w.i(0, dVar, dVar3, nVarB, (oVar3 != null ? 1 : 0) ^ 1);
            } else {
                if (dVar == null) {
                    p000a.a.U("expected prior modifier list to be non-empty");
                    throw null;
                }
                O.n nVar6 = nVarB.f1550i;
                for (int i8 = 0; nVar6 != null && i8 < dVar.f; i8++) {
                    nVar6 = C0043w.c(nVar6).f1550i;
                }
                C0190z c0190zQ = c0190z.q();
                C0181p c0181p = c0190zQ != null ? (C0181p) c0190zQ.f3271z.f549c : null;
                C0181p c0181p2 = (C0181p) c0043w.f549c;
                c0181p2.f3170q = c0181p;
                c0043w.f550d = c0181p2;
            }
            i2 = 1;
        }
        c0043w.f552g = dVar3;
        if (dVar != null) {
            dVar.g();
        } else {
            dVar = null;
        }
        c0043w.f553h = dVar;
        S s2 = T.f3141a;
        O.n nVar7 = s2.f1550i;
        if (nVar7 != null) {
            nVar2 = nVar7;
        }
        nVar2.f1549h = null;
        s2.f1550i = null;
        s2.f1548g = -1;
        s2.f1552k = null;
        if (nVar2 == s2) {
            p000a.a.T("trimChain did not update the head");
            throw null;
        }
        c0043w.f = nVar2;
        if (i2 != 0) {
            c0043w.j();
        }
        this.f3239A.h();
        if (this.f == null && c0043w.f(512)) {
            N(this);
        }
    }

    public final void d(C0234w c0234w) {
        C0190z c0190z;
        if (!(this.f3257l == null)) {
            p000a.a.T("Cannot attach " + this + " as it already is attached.  Tree: " + h(0));
            throw null;
        }
        C0190z c0190z2 = this.f3256k;
        if (c0190z2 != null && !w1.i.a(c0190z2.f3257l, c0234w)) {
            StringBuilder sb = new StringBuilder("Attaching to a different owner(");
            sb.append(c0234w);
            sb.append(") than the parent's owner(");
            C0190z c0190zQ = q();
            sb.append(c0190zQ != null ? c0190zQ.f3257l : null);
            sb.append("). This tree: ");
            sb.append(h(0));
            sb.append(" Parent tree: ");
            C0190z c0190z3 = this.f3256k;
            sb.append(c0190z3 != null ? c0190z3.h(0) : null);
            p000a.a.T(sb.toString());
            throw null;
        }
        C0190z c0190zQ2 = q();
        H h2 = this.f3239A;
        if (c0190zQ2 == null) {
            h2.f3096q.f3074t = true;
            F f = h2.f3097r;
            if (f != null) {
                f.f3046r = true;
            }
        }
        C0043w c0043w = this.f3271z;
        ((X) c0043w.f550d).f3170q = c0190zQ2 != null ? (C0181p) c0190zQ2.f3271z.f549c : null;
        this.f3257l = c0234w;
        this.f3259n = (c0190zQ2 != null ? c0190zQ2.f3259n : -1) + 1;
        o oVar = this.f3243E;
        if (oVar != null) {
            c(oVar);
        }
        this.f3243E = null;
        if (c0043w.f(8)) {
            y();
        }
        c0234w.getClass();
        C0190z c0190z4 = this.f3256k;
        if (c0190z4 == null || (c0190z = c0190z4.f) == null) {
            c0190z = this.f;
        }
        N(c0190z);
        if (this.f == null && c0043w.f(512)) {
            N(this);
        }
        if (!this.f3247I) {
            for (O.n nVar = (O.n) c0043w.f; nVar != null; nVar = nVar.f1550i) {
                nVar.m0();
            }
        }
        E.d dVar = (E.d) this.f3253h.f1145e;
        int i2 = dVar.f;
        if (i2 > 0) {
            Object[] objArr = dVar.f706d;
            int i3 = 0;
            do {
                ((C0190z) objArr[i3]).d(c0234w);
                i3++;
            } while (i3 < i2);
        }
        if (!this.f3247I) {
            for (O.n nVar2 = (O.n) c0043w.f; nVar2 != null; nVar2 = nVar2.f1550i) {
                nVar2.r0();
                if (nVar2.f1553l) {
                    Y.a(nVar2);
                }
                if (nVar2.f1554m) {
                    Y.d(nVar2);
                }
                nVar2.f1553l = false;
                nVar2.f1554m = false;
            }
        }
        x();
        if (c0190zQ2 != null) {
            c0190zQ2.x();
        }
        X x2 = ((C0181p) c0043w.f549c).f3169p;
        for (X x3 = (X) c0043w.f550d; !w1.i.a(x3, x2) && x3 != null; x3 = x3.f3169p) {
            x3.U0(x3.f3173t, true);
            c0 c0Var = x3.f3167G;
            if (c0Var != null) {
                c0Var.invalidate();
            }
        }
        c cVar = this.f3244F;
        if (cVar != null) {
            cVar.j(c0234w);
        }
        h2.h();
        if (this.f3247I) {
            return;
        }
        O.n nVar3 = (O.n) c0043w.f;
        if ((nVar3.f1548g & 7168) != 0) {
            while (nVar3 != null) {
                int i4 = nVar3.f;
                if (((i4 & 4096) != 0) | ((i4 & 1024) != 0) | ((i4 & 2048) != 0)) {
                    Y.a(nVar3);
                }
                nVar3 = nVar3.f1550i;
            }
        }
    }

    @Override // p024j0.e0
    public final boolean e() {
        return A();
    }

    public final void f() {
        this.f3249K = this.f3248J;
        this.f3248J = 3;
        E.d dVarT = t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z = (C0190z) objArr[i3];
                if (c0190z.f3248J != 3) {
                    c0190z.f();
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final void g() {
        this.f3249K = this.f3248J;
        this.f3248J = 3;
        E.d dVarT = t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z = (C0190z) objArr[i3];
                if (c0190z.f3248J == 2) {
                    c0190z.g();
                }
                i3++;
            } while (i3 < i2);
        }
    }

    public final String h(int i2) {
        StringBuilder sb = new StringBuilder();
        for (int i3 = 0; i3 < i2; i3++) {
            sb.append("  ");
        }
        sb.append("|-");
        sb.append(toString());
        sb.append('\n');
        E.d dVarT = t();
        int i4 = dVarT.f;
        if (i4 > 0) {
            Object[] objArr = dVarT.f706d;
            int i5 = 0;
            do {
                sb.append(((C0190z) objArr[i5]).h(i2 + 1));
                i5++;
            } while (i5 < i4);
        }
        String string = sb.toString();
        if (i2 != 0) {
            return string;
        }
        String strSubstring = string.substring(0, string.length() - 1);
        w1.i.d(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
        return strSubstring;
    }

    public final void i() {
        A a2;
        C0234w c0234w = this.f3257l;
        if (c0234w == null) {
            StringBuilder sb = new StringBuilder("Cannot detach node that is already detached!  Tree: ");
            C0190z c0190zQ = q();
            sb.append(c0190zQ != null ? c0190zQ.h(0) : null);
            p000a.a.U(sb.toString());
            throw null;
        }
        C0190z c0190zQ2 = q();
        H h2 = this.f3239A;
        if (c0190zQ2 != null) {
            c0190zQ2.v();
            c0190zQ2.x();
            h2.f3096q.f3068n = 3;
            F f = h2.f3097r;
            if (f != null) {
                f.f3040l = 3;
            }
        }
        A a3 = h2.f3096q.f3076v;
        a3.f3023b = true;
        a3.f3024c = false;
        a3.f3025d = false;
        a3.f3026e = false;
        a3.f = null;
        F f2 = h2.f3097r;
        if (f2 != null && (a2 = f2.f3047s) != null) {
            a2.f3023b = true;
            a2.f3024c = false;
            a2.f3025d = false;
            a2.f3026e = false;
            a2.f = null;
        }
        d dVar = this.f3245G;
        if (dVar != null) {
            dVar.j(c0234w);
        }
        C0043w c0043w = this.f3271z;
        if (c0043w.f(8)) {
            y();
        }
        O.n nVar = (l0) c0043w.f551e;
        for (O.n nVar2 = nVar; nVar2 != null; nVar2 = nVar2.f1549h) {
            if (nVar2.f1557p) {
                nVar2.s0();
            }
        }
        this.f3260o = true;
        E.d dVar2 = (E.d) this.f3253h.f1145e;
        int i2 = dVar2.f;
        if (i2 > 0) {
            Object[] objArr = dVar2.f706d;
            int i3 = 0;
            do {
                ((C0190z) objArr[i3]).i();
                i3++;
            } while (i3 < i2);
        }
        this.f3260o = false;
        while (nVar != null) {
            if (nVar.f1557p) {
                nVar.n0();
            }
            nVar = nVar.f1549h;
        }
        N n2 = c0234w.f3624K;
        i iVar = n2.f3129b;
        ((i) iVar.f1145e).m(this);
        ((i) iVar.f).m(this);
        ((E.d) n2.f3132e.f1145e).l(this);
        c0234w.f3616C = true;
        this.f3257l = null;
        N(null);
        this.f3259n = 0;
        G g2 = h2.f3096q;
        g2.f3065k = Integer.MAX_VALUE;
        g2.f3064j = Integer.MAX_VALUE;
        g2.f3074t = false;
        F f3 = h2.f3097r;
        if (f3 != null) {
            f3.f3039k = Integer.MAX_VALUE;
            f3.f3038j = Integer.MAX_VALUE;
            f3.f3046r = false;
        }
    }

    public final void j(V.o oVar, Y.c cVar) {
        ((X) this.f3271z.f550d).u0(oVar, cVar);
    }

    public final List k() {
        F f = this.f3239A.f3097r;
        w1.i.b(f);
        H h2 = f.f3054z;
        h2.f3081a.m();
        boolean z2 = f.f3049u;
        E.d dVar = f.f3048t;
        if (!z2) {
            return dVar.f();
        }
        C0190z c0190z = h2.f3081a;
        E.d dVarT = c0190z.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z2 = (C0190z) objArr[i3];
                if (dVar.f <= i3) {
                    F f2 = c0190z2.f3239A.f3097r;
                    w1.i.b(f2);
                    dVar.b(f2);
                } else {
                    F f3 = c0190z2.f3239A.f3097r;
                    w1.i.b(f3);
                    Object[] objArr2 = dVar.f706d;
                    Object obj = objArr2[i3];
                    objArr2[i3] = f3;
                }
                i3++;
            } while (i3 < i2);
        }
        dVar.n(((E.a) c0190z.m()).f701d.f, dVar.f);
        f.f3049u = false;
        return dVar.f();
    }

    public final List l() {
        G g2 = this.f3239A.f3096q;
        H h2 = g2.f3062H;
        h2.f3081a.Q();
        boolean z2 = g2.f3078x;
        E.d dVar = g2.f3077w;
        if (!z2) {
            return dVar.f();
        }
        C0190z c0190z = h2.f3081a;
        E.d dVarT = c0190z.t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            Object[] objArr = dVarT.f706d;
            int i3 = 0;
            do {
                C0190z c0190z2 = (C0190z) objArr[i3];
                if (dVar.f <= i3) {
                    dVar.b(c0190z2.f3239A.f3096q);
                } else {
                    G g3 = c0190z2.f3239A.f3096q;
                    Object[] objArr2 = dVar.f706d;
                    Object obj = objArr2[i3];
                    objArr2[i3] = g3;
                }
                i3++;
            } while (i3 < i2);
        }
        dVar.n(((E.a) c0190z.m()).f701d.f, dVar.f);
        g2.f3078x = false;
        return dVar.f();
    }

    public final List m() {
        return t().f();
    }

    public final h n() {
        if (!A() || this.f3247I) {
            return null;
        }
        if (!this.f3271z.f(8) || this.f3261p != null) {
            return this.f3261p;
        }
        w1.t tVar = new w1.t();
        tVar.f5165d = new h();
        f0 snapshotObserver = ((C0234w) C.a(this)).getSnapshotObserver();
        snapshotObserver.a(this, snapshotObserver.f3200d, new A0(this, 3, tVar));
        h hVar = (h) tVar.f5165d;
        this.f3261p = hVar;
        return hVar;
    }

    public final int o() {
        int i2;
        F f = this.f3239A.f3097r;
        if (f == null || (i2 = f.f3040l) == 0) {
            return 3;
        }
        return i2;
    }

    public final i p() {
        i iVar = this.f3265t;
        if (iVar != null) {
            return iVar;
        }
        i iVar2 = new i(this, this.f3264s);
        this.f3265t = iVar2;
        return iVar2;
    }

    public final C0190z q() {
        C0190z c0190z = this.f3256k;
        while (c0190z != null && c0190z.f3250d) {
            c0190z = c0190z.f3256k;
        }
        return c0190z;
    }

    public final int r() {
        return this.f3239A.f3096q.f3065k;
    }

    public final E.d s() {
        boolean z2 = this.f3263r;
        E.d dVar = this.f3262q;
        if (z2) {
            dVar.g();
            dVar.c(dVar.f, t());
            dVar.o(f3238N);
            this.f3263r = false;
        }
        return dVar;
    }

    public final E.d t() {
        Q();
        if (this.f3252g == 0) {
            return (E.d) this.f3253h.f1145e;
        }
        E.d dVar = this.f3254i;
        w1.i.b(dVar);
        return dVar;
    }

    public final String toString() {
        return P.r(this) + " children: " + ((E.a) m()).f701d.f + " measurePolicy: " + this.f3264s;
    }

    public final void u(long j2, C0179n c0179n, boolean z2, boolean z3) {
        C0043w c0043w = this.f3271z;
        X x2 = (X) c0043w.f550d;
        F f = X.f3157H;
        ((X) c0043w.f550d).G0(X.f3159J, x2.z0(j2, true), c0179n, z2, z3);
    }

    public final void v() {
        if (this.f3241C) {
            C0043w c0043w = this.f3271z;
            X x2 = (C0181p) c0043w.f549c;
            X x3 = ((X) c0043w.f550d).f3170q;
            this.f3240B = null;
            while (!w1.i.a(x2, x3)) {
                if ((x2 != null ? x2.f3167G : null) != null) {
                    this.f3240B = x2;
                    break;
                }
                x2 = x2 != null ? x2.f3170q : null;
            }
        }
        X x4 = this.f3240B;
        if (x4 != null && x4.f3167G == null) {
            p000a.a.U("layer was not set");
            throw null;
        }
        if (x4 != null) {
            x4.I0();
            return;
        }
        C0190z c0190zQ = q();
        if (c0190zQ != null) {
            c0190zQ.v();
        }
    }

    public final void w() {
        C0043w c0043w = this.f3271z;
        X x2 = (X) c0043w.f550d;
        C0181p c0181p = (C0181p) c0043w.f549c;
        while (x2 != c0181p) {
            w1.i.c(x2, "null cannot be cast to non-null type androidx.compose.ui.node.LayoutModifierNodeCoordinator");
            C0185u c0185u = (C0185u) x2;
            c0 c0Var = c0185u.f3167G;
            if (c0Var != null) {
                c0Var.invalidate();
            }
            x2 = c0185u.f3169p;
        }
        c0 c0Var2 = ((C0181p) c0043w.f549c).f3167G;
        if (c0Var2 != null) {
            c0Var2.invalidate();
        }
    }

    public final void x() {
        if (this.f != null) {
            H(this, false, 7);
        } else {
            J(this, false, 7);
        }
    }

    public final void y() {
        this.f3261p = null;
        ((C0234w) C.a(this)).z();
    }

    public final void z() {
        C0190z c0190z;
        if (this.f3252g > 0) {
            this.f3255j = true;
        }
        if (!this.f3250d || (c0190z = this.f3256k) == null) {
            return;
        }
        c0190z.z();
    }

    public C0190z(int i2, boolean z2) {
        this.f3250d = z2;
        this.f3251e = i2;
        int i3 = 9;
        this.f3253h = new i(new E.d(new C0190z[16]), i3, new C0034r0(i3, this));
        this.f3262q = new E.d(new C0190z[16]);
        this.f3263r = true;
        this.f3264s = f3236L;
        this.f3266u = C.f3031a;
        this.f3267v = j.f732d;
        this.f3268w = f3237M;
        A.f267a.getClass();
        this.f3269x = C0049z.f591b;
        this.f3248J = 3;
        this.f3249K = 3;
        this.f3271z = new C0043w(this);
        this.f3239A = new H(this);
        this.f3241C = true;
        this.f3242D = l.f1545a;
    }
}
