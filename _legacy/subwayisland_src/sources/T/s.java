package T;

import C.A0;
import C.C0043w;
import F1.C0068o;
import p023j.A;
import p024j0.AbstractC0174i;
import p024j0.C0190z;
import p024j0.InterfaceC0172g;
import p024j0.X;
import p024j0.Z;
import p024j0.l0;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class s extends O.n implements InterfaceC0172g, Z, p021i0.c {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f1667q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public boolean f1668r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public r f1669s;

    public static final boolean y0(s sVar) {
        O.n nVar = sVar.f1546d;
        if (!nVar.f1557p) {
            p000a.a.T("visitSubtreeIf called on an unattached node");
            throw null;
        }
        E.d dVar = new E.d(new O.n[16]);
        O.n nVar2 = nVar.f1550i;
        if (nVar2 == null) {
            p000a.a.d(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        while (dVar.k()) {
            O.n nVar3 = (O.n) dVar.m(dVar.f - 1);
            if ((nVar3.f1548g & 1024) != 0) {
                for (O.n nVar4 = nVar3; nVar4 != null; nVar4 = nVar4.f1550i) {
                    if ((nVar4.f & 1024) != 0) {
                        E.d dVar2 = null;
                        O.n nVarE = nVar4;
                        while (nVarE != null) {
                            if (nVarE instanceof s) {
                                s sVar2 = (s) nVarE;
                                if (sVar2.f1669s != null) {
                                    int iOrdinal = sVar2.x0().ordinal();
                                    if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                        return true;
                                    }
                                    if (iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new C0068o();
                                }
                            } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                int i2 = 0;
                                for (O.n nVar5 = ((AbstractC0174i) nVarE).f3207r; nVar5 != null; nVar5 = nVar5.f1550i) {
                                    if ((nVar5.f & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nVarE = nVar5;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new E.d(new O.n[16]);
                                            }
                                            if (nVarE != null) {
                                                dVar2.b(nVarE);
                                                nVarE = null;
                                            }
                                            dVar2.b(nVar5);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nVarE = p000a.a.e(dVar2);
                        }
                    }
                }
            }
            p000a.a.d(dVar, nVar3);
        }
        return false;
    }

    public static final boolean z0(s sVar) {
        C0043w c0043w;
        O.n nVar = sVar.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        O.n nVar2 = nVar.f1549h;
        C0190z c0190zL = p000a.a.L(sVar);
        while (c0190zL != null) {
            if ((((O.n) c0190zL.f3271z.f).f1548g & 1024) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f & 1024) != 0) {
                        O.n nVarE = nVar2;
                        E.d dVar = null;
                        while (nVarE != null) {
                            if (nVarE instanceof s) {
                                s sVar2 = (s) nVarE;
                                if (sVar2.f1669s != null) {
                                    int iOrdinal = sVar2.x0().ordinal();
                                    if (iOrdinal == 0) {
                                        return false;
                                    }
                                    if (iOrdinal == 1) {
                                        return true;
                                    }
                                    if (iOrdinal == 2 || iOrdinal == 3) {
                                        return false;
                                    }
                                    throw new C0068o();
                                }
                            } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                int i2 = 0;
                                for (O.n nVar3 = ((AbstractC0174i) nVarE).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                    if ((nVar3.f & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nVarE = nVar3;
                                        } else {
                                            if (dVar == null) {
                                                dVar = new E.d(new O.n[16]);
                                            }
                                            if (nVarE != null) {
                                                dVar.b(nVarE);
                                                nVarE = null;
                                            }
                                            dVar.b(nVar3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nVarE = p000a.a.e(dVar);
                        }
                    }
                    nVar2 = nVar2.f1549h;
                }
            }
            c0190zL = c0190zL.q();
            nVar2 = (c0190zL == null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
        }
        return false;
    }

    public final void A0() {
        r rVar = this.f1669s;
        if (rVar == null) {
            if (rVar != null) {
                throw new IllegalStateException("Re-initializing focus target node.");
            }
            t tVarF = d.F(this);
            try {
                if (tVarF.f1670a) {
                    t.a(tVarF);
                }
                tVarF.f1670a = true;
                B0((z0(this) && y0(this)) ? r.f1665e : r.f);
                t.b(tVarF);
            } catch (Throwable th) {
                t.b(tVarF);
                throw th;
            }
        }
        int iOrdinal = x0().ordinal();
        if (iOrdinal == 0 || iOrdinal == 2) {
            w1.t tVar = new w1.t();
            p000a.a.D(this, new A0(tVar, 2, this));
            Object obj = tVar.f5165d;
            if (obj == null) {
                w1.i.i("focusProperties");
                throw null;
            }
            if (((j) obj).a()) {
                return;
            }
            ((androidx.compose.ui.focus.b) ((C0234w) p000a.a.M(this)).getFocusOwner()).a(8, true, true);
        }
    }

    public final void B0(r rVar) {
        ((A) d.F(this).f1671b).i(this, rVar);
    }

    @Override // p024j0.Z
    public final void X() {
        r rVarX0 = x0();
        A0();
        if (rVarX0 != x0()) {
            d.A(this);
        }
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:18:0x002e  */
    @Override // O.n
    public final void p0() {
        int iOrdinal = x0().ordinal();
        if (iOrdinal == 0) {
            ((androidx.compose.ui.focus.b) ((C0234w) p000a.a.M(this)).getFocusOwner()).a(8, true, false);
            d.q(this);
        } else if (iOrdinal == 1) {
            t tVarF = d.F(this);
            try {
                if (tVarF.f1670a) {
                    t.a(tVarF);
                }
                tVarF.f1670a = true;
                B0(r.f);
                t.b(tVarF);
            } catch (Throwable th) {
                t.b(tVarF);
                throw th;
            }
        } else if (iOrdinal == 2) {
            ((androidx.compose.ui.focus.b) ((C0234w) p000a.a.M(this)).getFocusOwner()).a(8, true, false);
            d.q(this);
        }
        this.f1669s = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11, types: [O.n] */
    /* JADX WARN: Type inference failed for: r4v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v14 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v16 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8, types: [O.n] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [E.d] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v7, types: [E.d] */
    /* JADX WARN: Type inference failed for: r7v4 */
    public final k v0() {
        C0043w c0043w;
        k kVar = new k();
        kVar.f1649a = true;
        o oVar = o.f1660b;
        kVar.f1650b = oVar;
        kVar.f1651c = oVar;
        kVar.f1652d = oVar;
        kVar.f1653e = oVar;
        kVar.f = oVar;
        kVar.f1654g = oVar;
        kVar.f1655h = oVar;
        kVar.f1656i = oVar;
        kVar.f1657j = i.f1644g;
        kVar.f1658k = i.f1645h;
        O.n nVar = this.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C0190z c0190zL = p000a.a.L(this);
        O.n nVar2 = nVar;
        loop0: while (c0190zL != null) {
            if ((((O.n) c0190zL.f3271z.f).f1548g & 3072) != 0) {
                while (nVar2 != null) {
                    int i2 = nVar2.f;
                    if ((i2 & 3072) != 0) {
                        if (nVar2 != nVar && (i2 & 1024) != 0) {
                            break loop0;
                        }
                        if ((i2 & 2048) != 0) {
                            ?? E2 = nVar2;
                            ?? dVar = 0;
                            while (E2 != 0) {
                                if (E2 instanceof m) {
                                    ((m) E2).k(kVar);
                                } else if ((E2.f & 2048) != 0 && (E2 instanceof AbstractC0174i)) {
                                    O.n nVar3 = ((AbstractC0174i) E2).f3207r;
                                    int i3 = 0;
                                    while (nVar3 != null) {
                                        if ((nVar3.f & 2048) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                E2 = E2;
                                                dVar = dVar;
                                                dVar = dVar;
                                                E2 = nVar3;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new E.d(new O.n[16]);
                                                }
                                                if (E2 != 0) {
                                                    dVar.b(E2);
                                                    E2 = 0;
                                                }
                                                dVar.b(nVar3);
                                            }
                                        } else {
                                            E2 = E2;
                                            dVar = dVar;
                                        }
                                        nVar3 = nVar3.f1550i;
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                    if (i3 == 1) {
                                        E2 = E2;
                                        dVar = dVar;
                                    } else {
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                }
                                E2 = p000a.a.e(dVar);
                            }
                        }
                    }
                    nVar2 = nVar2.f1549h;
                }
            }
            c0190zL = c0190zL.q();
            nVar2 = (c0190zL == null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
        }
        return kVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13, types: [O.n] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v17 */
    /* JADX WARN: Type inference failed for: r1v18 */
    /* JADX WARN: Type inference failed for: r1v19 */
    /* JADX WARN: Type inference failed for: r1v20 */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9, types: [O.n] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r3v8 */
    /* JADX WARN: Type inference failed for: r3v9 */
    /* JADX WARN: Type inference failed for: r4v4 */
    public final void w0() {
        C0043w c0043w;
        O.n nVar = this.f1546d;
        boolean z2 = nVar.f1557p;
        if (!z2) {
            p000a.a.S("ModifierLocal accessed from an unattached node");
            throw null;
        }
        if (!z2) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        O.n nVar2 = nVar.f1549h;
        C0190z c0190zL = p000a.a.L(this);
        while (c0190zL != null) {
            if ((((O.n) c0190zL.f3271z.f).f1548g & 32) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f & 32) != 0) {
                        ?? E2 = nVar2;
                        ?? dVar = 0;
                        while (E2 != 0) {
                            if (E2 instanceof p021i0.c) {
                                ((p021i0.c) E2).h().getClass();
                            } else if ((E2.f & 32) != 0 && (E2 instanceof AbstractC0174i)) {
                                O.n nVar3 = ((AbstractC0174i) E2).f3207r;
                                int i2 = 0;
                                E2 = E2;
                                dVar = dVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f & 32) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            dVar = dVar;
                                            E2 = nVar3;
                                        } else {
                                            if (dVar == 0) {
                                                dVar = new E.d(new O.n[16]);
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
                            E2 = p000a.a.e(dVar);
                        }
                    }
                    nVar2 = nVar2.f1549h;
                }
            }
            c0190zL = c0190zL.q();
            nVar2 = (c0190zL == null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
        }
    }

    public final r x0() {
        r rVar;
        C0190z c0190z;
        C0234w c0234w;
        h focusOwner;
        X x2 = this.f1546d.f1552k;
        t tVar = (x2 == null || (c0190z = x2.f3168o) == null || (c0234w = c0190z.f3257l) == null || (focusOwner = c0234w.getFocusOwner()) == null) ? null : ((androidx.compose.ui.focus.b) focusOwner).f;
        if (tVar != null && (rVar = (r) ((A) tVar.f1671b).e(this)) != null) {
            return rVar;
        }
        r rVar2 = this.f1669s;
        return rVar2 == null ? r.f : rVar2;
    }
}
