package T;

import C.C0043w;
import F1.C0068o;
import android.graphics.Rect;
import android.view.FocusFinder;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import p024j0.AbstractC0174i;
import p024j0.C0190z;
import p024j0.X;
import p024j0.l0;
import p027k0.C0234w;
import p028k1.w;
import p030m.AbstractC0248g;

/* JADX INFO: loaded from: classes.dex */
public abstract class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final int[] f1635a = new int[2];

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [O.n] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [O.n] */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v4, types: [E.d] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7, types: [E.d] */
    /* JADX WARN: Type inference failed for: r5v5 */
    public static final void A(s sVar) {
        C0043w c0043w;
        O.n nVar = sVar.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        C0190z c0190zL = p000a.a.L(sVar);
        O.n nVar2 = nVar;
        while (c0190zL != null) {
            if ((((O.n) c0190zL.f3271z.f).f1548g & 5120) != 0) {
                while (nVar2 != null) {
                    int i2 = nVar2.f;
                    if ((i2 & 5120) != 0) {
                        if (nVar2 != nVar && (i2 & 1024) != 0) {
                            return;
                        }
                        if ((i2 & 4096) != 0) {
                            ?? E2 = nVar2;
                            ?? dVar = 0;
                            while (E2 != 0) {
                                if (E2 instanceof c) {
                                    c cVar = (c) E2;
                                    cVar.H(o(cVar));
                                } else if ((E2.f & 4096) != 0 && (E2 instanceof AbstractC0174i)) {
                                    O.n nVar3 = ((AbstractC0174i) E2).f3207r;
                                    int i3 = 0;
                                    E2 = E2;
                                    dVar = dVar;
                                    while (nVar3 != null) {
                                        if ((nVar3.f & 4096) != 0) {
                                            i3++;
                                            if (i3 == 1) {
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
                                    if (i3 == 1) {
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
    }

    public static final boolean B(s sVar) {
        Boolean boolC = C(sVar, 7);
        if (boolC != null) {
            return boolC.booleanValue();
        }
        return false;
    }

    public static final Boolean C(s sVar, int i2) {
        Boolean boolValueOf;
        t tVarF = F(sVar);
        u uVar = new u(sVar, 1);
        try {
            if (tVarF.f1670a) {
                t.a(tVarF);
            }
            tVarF.f1670a = true;
            ((E.d) tVarF.f1672c).b(uVar);
            int iB = AbstractC0248g.b(w(sVar, i2));
            if (iB == 0) {
                boolValueOf = Boolean.valueOf(x(sVar));
            } else if (iB == 1) {
                boolValueOf = null;
            } else if (iB == 2) {
                boolValueOf = Boolean.TRUE;
            } else {
                if (iB != 3) {
                    throw new C0068o();
                }
                boolValueOf = null;
            }
            t.b(tVarF);
            return boolValueOf;
        } catch (Throwable th) {
            t.b(tVarF);
            throw th;
        }
    }

    public static final boolean D(s sVar, s sVar2) {
        O.n nVarE;
        O.n nVarE2;
        C0043w c0043w;
        C0043w c0043w2;
        O.n nVar = sVar2.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        O.n nVar2 = nVar.f1549h;
        C0190z c0190zL = p000a.a.L(sVar2);
        loop0: while (true) {
            if (c0190zL == null) {
                nVarE = null;
                break;
            }
            if ((((O.n) c0190zL.f3271z.f).f1548g & 1024) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f & 1024) != 0) {
                        nVarE = nVar2;
                        E.d dVar = null;
                        while (nVarE != null) {
                            if (nVarE instanceof s) {
                                break loop0;
                            }
                            if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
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
            nVar2 = (c0190zL == null || (c0043w2 = c0190zL.f3271z) == null) ? null : (l0) c0043w2.f551e;
        }
        if (!w1.i.a(nVarE, sVar)) {
            throw new IllegalStateException("Non child node cannot request focus.");
        }
        int iOrdinal = sVar.x0().ordinal();
        r rVar = r.f1665e;
        if (iOrdinal == 0) {
            p(sVar2);
            sVar.B0(rVar);
        } else if (iOrdinal != 1) {
            if (iOrdinal == 2) {
                return false;
            }
            if (iOrdinal != 3) {
                throw new C0068o();
            }
            O.n nVar4 = sVar.f1546d;
            if (!nVar4.f1557p) {
                throw new IllegalStateException("visitAncestors called on an unattached node");
            }
            O.n nVar5 = nVar4.f1549h;
            C0190z c0190zL2 = p000a.a.L(sVar);
            loop4: while (true) {
                if (c0190zL2 == null) {
                    nVarE2 = null;
                    break;
                }
                if ((((O.n) c0190zL2.f3271z.f).f1548g & 1024) != 0) {
                    while (nVar5 != null) {
                        if ((nVar5.f & 1024) != 0) {
                            nVarE2 = nVar5;
                            E.d dVar2 = null;
                            while (nVarE2 != null) {
                                if (nVarE2 instanceof s) {
                                    break loop4;
                                }
                                if ((nVarE2.f & 1024) != 0 && (nVarE2 instanceof AbstractC0174i)) {
                                    int i3 = 0;
                                    for (O.n nVar6 = ((AbstractC0174i) nVarE2).f3207r; nVar6 != null; nVar6 = nVar6.f1550i) {
                                        if ((nVar6.f & 1024) != 0) {
                                            i3++;
                                            if (i3 == 1) {
                                                nVarE2 = nVar6;
                                            } else {
                                                if (dVar2 == null) {
                                                    dVar2 = new E.d(new O.n[16]);
                                                }
                                                if (nVarE2 != null) {
                                                    dVar2.b(nVarE2);
                                                    nVarE2 = null;
                                                }
                                                dVar2.b(nVar6);
                                            }
                                        }
                                    }
                                    if (i3 == 1) {
                                    }
                                }
                                nVarE2 = p000a.a.e(dVar2);
                            }
                        }
                        nVar5 = nVar5.f1549h;
                    }
                }
                c0190zL2 = c0190zL2.q();
                nVar5 = (c0190zL2 == null || (c0043w = c0190zL2.f3271z) == null) ? null : (l0) c0043w.f551e;
            }
            s sVar3 = (s) nVarE2;
            if (sVar3 != null || !((Boolean) ((androidx.compose.ui.focus.b) ((C0234w) p000a.a.M(sVar)).getFocusOwner()).f2165a.g(null, null)).booleanValue()) {
                if (sVar3 == null || !D(sVar3, sVar)) {
                    return false;
                }
                boolean zD = D(sVar, sVar2);
                if (sVar.x0() != rVar) {
                    throw new IllegalStateException("Deactivated node is focused");
                }
                if (!zD) {
                    return zD;
                }
                A(sVar3);
                return zD;
            }
            p(sVar2);
            sVar.B0(rVar);
        } else {
            if (n(sVar) == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            s sVarN = n(sVar);
            if (!(sVarN != null ? e(sVarN, false, true) : true)) {
                return false;
            }
            p(sVar2);
        }
        return true;
    }

    public static final boolean E(View view, Integer num, Rect rect) {
        if (num == null) {
            return view.requestFocus();
        }
        if (!(view instanceof ViewGroup)) {
            return view.requestFocus(num.intValue(), rect);
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (viewGroup.isFocused()) {
            return true;
        }
        if ((!viewGroup.isFocusable() || view.hasFocus()) && !(view instanceof C0234w)) {
            if (rect != null) {
                View viewFindNextFocusFromRect = FocusFinder.getInstance().findNextFocusFromRect(viewGroup, rect, num.intValue());
                return viewFindNextFocusFromRect != null ? viewFindNextFocusFromRect.requestFocus(num.intValue(), rect) : view.requestFocus(num.intValue(), rect);
            }
            View viewFindNextFocus = FocusFinder.getInstance().findNextFocus(viewGroup, view.hasFocus() ? view.findFocus() : null, num.intValue());
            return viewFindNextFocus != null ? viewFindNextFocus.requestFocus(num.intValue()) : view.requestFocus(num.intValue());
        }
        return view.requestFocus(num.intValue(), rect);
    }

    public static final t F(s sVar) {
        return ((androidx.compose.ui.focus.b) ((C0234w) p000a.a.M(sVar)).getFocusOwner()).f;
    }

    public static final void G(s sVar) {
        O.n nVarE;
        C0043w c0043w;
        O.n nVar = sVar.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        O.n nVar2 = nVar.f1549h;
        C0190z c0190zL = p000a.a.L(sVar);
        loop0: while (true) {
            if (c0190zL == null) {
                nVarE = null;
                break;
            }
            if ((((O.n) c0190zL.f3271z.f).f1548g & 1024) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f & 1024) != 0) {
                        nVarE = nVar2;
                        E.d dVar = null;
                        while (nVarE != null) {
                            if (nVarE instanceof s) {
                                break loop0;
                            }
                            if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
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
        s sVar2 = (s) nVarE;
        if (sVar2 != null) {
            sVar2.w0();
            sVar.w0();
            if (w1.i.a(null, null)) {
                return;
            }
        }
        sVar.w0();
    }

    public static final boolean H(int i2, H0.f fVar, s sVar, U.d dVar) {
        s sVarH;
        E.d dVar2 = new E.d(new s[16]);
        O.n nVar = sVar.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        E.d dVar3 = new E.d(new O.n[16]);
        O.n nVar2 = nVar.f1550i;
        if (nVar2 == null) {
            p000a.a.d(dVar3, nVar);
        } else {
            dVar3.b(nVar2);
        }
        while (dVar3.k()) {
            O.n nVarE = (O.n) dVar3.m(dVar3.f - 1);
            if ((nVarE.f1548g & 1024) == 0) {
                p000a.a.d(dVar3, nVarE);
            } else {
                while (nVarE != null) {
                    if ((nVarE.f & 1024) != 0) {
                        E.d dVar4 = null;
                        while (nVarE != null) {
                            if (nVarE instanceof s) {
                                s sVar2 = (s) nVarE;
                                if (sVar2.f1557p) {
                                    dVar2.b(sVar2);
                                }
                            } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                int i3 = 0;
                                for (O.n nVar3 = ((AbstractC0174i) nVarE).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                    if ((nVar3.f & 1024) != 0) {
                                        i3++;
                                        if (i3 == 1) {
                                            nVarE = nVar3;
                                        } else {
                                            if (dVar4 == null) {
                                                dVar4 = new E.d(new O.n[16]);
                                            }
                                            if (nVarE != null) {
                                                dVar4.b(nVarE);
                                                nVarE = null;
                                            }
                                            dVar4.b(nVar3);
                                        }
                                    }
                                }
                                if (i3 == 1) {
                                }
                            }
                            nVarE = p000a.a.e(dVar4);
                        }
                        break;
                    }
                    nVarE = nVarE.f1550i;
                }
            }
        }
        while (dVar2.k() && (sVarH = h(dVar2, dVar, i2)) != null) {
            if (sVarH.v0().f1649a) {
                return ((Boolean) fVar.j(sVarH)).booleanValue();
            }
            if (l(i2, fVar, sVarH, dVar)) {
                return true;
            }
            dVar2.l(sVarH);
        }
        return false;
    }

    public static final Integer I(int i2) {
        if (b.a(i2, 5)) {
            return 33;
        }
        if (b.a(i2, 6)) {
            return 130;
        }
        if (b.a(i2, 3)) {
            return 17;
        }
        if (b.a(i2, 4)) {
            return 66;
        }
        if (b.a(i2, 1)) {
            return 2;
        }
        return b.a(i2, 2) ? 1 : null;
    }

    public static final b J(int i2) {
        if (i2 == 1) {
            return new b(2);
        }
        if (i2 == 2) {
            return new b(1);
        }
        if (i2 == 17) {
            return new b(3);
        }
        if (i2 == 33) {
            return new b(5);
        }
        if (i2 == 66) {
            return new b(4);
        }
        if (i2 != 130) {
            return null;
        }
        return new b(6);
    }

    public static final Boolean K(int i2, H0.f fVar, s sVar, U.d dVar) {
        int iOrdinal = sVar.x0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                s sVarN = n(sVar);
                if (sVarN == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = sVarN.x0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 == 1) {
                        Boolean boolK = K(i2, fVar, sVarN, dVar);
                        if (!w1.i.a(boolK, Boolean.FALSE)) {
                            return boolK;
                        }
                        if (dVar == null) {
                            if (sVarN.x0() != r.f1665e) {
                                throw new IllegalStateException("Searching for active node in inactive hierarchy");
                            }
                            s sVarG = g(sVarN);
                            if (sVarG == null) {
                                throw new IllegalStateException("ActiveParent must have a focusedChild");
                            }
                            dVar = j(sVarG);
                        }
                        return Boolean.valueOf(l(i2, fVar, sVar, dVar));
                    }
                    if (iOrdinal2 != 2) {
                        if (iOrdinal2 != 3) {
                            throw new C0068o();
                        }
                        throw new IllegalStateException("ActiveParent must have a focusedChild");
                    }
                }
                if (dVar == null) {
                    dVar = j(sVarN);
                }
                return Boolean.valueOf(l(i2, fVar, sVar, dVar));
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0068o();
                }
                if (sVar.v0().f1649a) {
                    return (Boolean) fVar.j(sVar);
                }
                return dVar == null ? Boolean.valueOf(i(sVar, i2, fVar)) : Boolean.valueOf(H(i2, fVar, sVar, dVar));
            }
        }
        return Boolean.valueOf(i(sVar, i2, fVar));
    }

    public static final boolean a(s sVar, H0.f fVar) {
        int iOrdinal = sVar.x0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                s sVarN = n(sVar);
                if (sVarN == null) {
                    throw new IllegalStateException("ActiveParent must have a focusedChild");
                }
                int iOrdinal2 = sVarN.x0().ordinal();
                if (iOrdinal2 != 0) {
                    if (iOrdinal2 != 1) {
                        if (iOrdinal2 != 2) {
                            if (iOrdinal2 != 3) {
                                throw new C0068o();
                            }
                            throw new IllegalStateException("ActiveParent must have a focusedChild");
                        }
                    } else if (!a(sVarN, fVar) && !m(sVar, sVarN, 2, fVar) && (!sVarN.v0().f1649a || !((Boolean) fVar.j(sVarN)).booleanValue())) {
                        return false;
                    }
                }
                return m(sVar, sVarN, 2, fVar);
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0068o();
                }
                if (!y(sVar, fVar)) {
                    if (!(sVar.v0().f1649a ? ((Boolean) fVar.j(sVar)).booleanValue() : false)) {
                        return false;
                    }
                }
            }
            return true;
        }
        return y(sVar, fVar);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0057  */
    /* JADX WARN: Code duplicated, block: B:28:0x005d  */
    /* JADX WARN: Code duplicated, block: B:33:0x006a  */
    /* JADX WARN: Code duplicated, block: B:34:0x006f  */
    /* JADX WARN: Code duplicated, block: B:36:0x0075  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:39:0x007f  */
    /* JADX WARN: Code duplicated, block: B:40:0x0084  */
    /* JADX WARN: Code duplicated, block: B:42:0x008a  */
    /* JADX WARN: Code duplicated, block: B:45:0x0098  */
    /* JADX WARN: Code duplicated, block: B:46:0x009a  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:51:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    public static final boolean b(U.d dVar, U.d dVar2, U.d dVar3, int i2) {
        float f;
        float fMax;
        float f2;
        if (!c(i2, dVar3, dVar) && c(i2, dVar2, dVar)) {
            boolean zA = b.a(i2, 3);
            float f3 = dVar3.f1684b;
            float f4 = dVar3.f1686d;
            float f5 = dVar3.f1683a;
            float f6 = dVar3.f1685c;
            float f7 = dVar.f1686d;
            float f8 = dVar.f1684b;
            float f9 = dVar.f1685c;
            float f10 = dVar.f1683a;
            if (zA) {
                if (f10 >= f6) {
                    if (!b.a(i2, 3) && !b.a(i2, 4)) {
                        if (b.a(i2, 3)) {
                            f = f10 - dVar2.f1685c;
                        } else if (b.a(i2, 4)) {
                            f = dVar2.f1683a - f9;
                        } else if (b.a(i2, 5)) {
                            f = f8 - dVar2.f1686d;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f = dVar2.f1684b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (b.a(i2, 3)) {
                            f2 = f10 - f5;
                        } else if (b.a(i2, 4)) {
                            f2 = f6 - f9;
                        } else if (b.a(i2, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            } else if (b.a(i2, 4)) {
                if (f9 <= f5) {
                    if (!b.a(i2, 3)) {
                        if (b.a(i2, 3)) {
                            f = f10 - dVar2.f1685c;
                        } else if (b.a(i2, 4)) {
                            f = dVar2.f1683a - f9;
                        } else if (b.a(i2, 5)) {
                            f = f8 - dVar2.f1686d;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f = dVar2.f1684b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (b.a(i2, 3)) {
                            f2 = f10 - f5;
                        } else if (b.a(i2, 4)) {
                            f2 = f6 - f9;
                        } else if (b.a(i2, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            } else if (b.a(i2, 5)) {
                if (f8 >= f4) {
                    if (!b.a(i2, 3)) {
                        if (b.a(i2, 3)) {
                            f = f10 - dVar2.f1685c;
                        } else if (b.a(i2, 4)) {
                            f = dVar2.f1683a - f9;
                        } else if (b.a(i2, 5)) {
                            f = f8 - dVar2.f1686d;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f = dVar2.f1684b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (b.a(i2, 3)) {
                            f2 = f10 - f5;
                        } else if (b.a(i2, 4)) {
                            f2 = f6 - f9;
                        } else if (b.a(i2, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            } else {
                if (!b.a(i2, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                if (f7 <= f3) {
                    if (!b.a(i2, 3)) {
                        if (b.a(i2, 3)) {
                            f = f10 - dVar2.f1685c;
                        } else if (b.a(i2, 4)) {
                            f = dVar2.f1683a - f9;
                        } else if (b.a(i2, 5)) {
                            f = f8 - dVar2.f1686d;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f = dVar2.f1684b - f7;
                        }
                        fMax = Math.max(0.0f, f);
                        if (b.a(i2, 3)) {
                            f2 = f10 - f5;
                        } else if (b.a(i2, 4)) {
                            f2 = f6 - f9;
                        } else if (b.a(i2, 5)) {
                            f2 = f8 - f3;
                        } else {
                            if (b.a(i2, 6)) {
                                throw new IllegalStateException("This function should only be used for 2-D focus search");
                            }
                            f2 = f4 - f7;
                        }
                        if (fMax < Math.max(1.0f, f2)) {
                        }
                    }
                }
            }
            return true;
        }
        return false;
    }

    public static final boolean c(int i2, U.d dVar, U.d dVar2) {
        if (b.a(i2, 3) ? true : b.a(i2, 4)) {
            if (dVar.f1686d > dVar2.f1684b && dVar.f1684b < dVar2.f1686d) {
                return true;
            }
        } else {
            if (!(b.a(i2, 5) ? true : b.a(i2, 6))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            if (dVar.f1685c > dVar2.f1683a && dVar.f1683a < dVar2.f1685c) {
                return true;
            }
        }
        return false;
    }

    public static final U.d d(View view) {
        int[] iArr = f1635a;
        view.getLocationInWindow(iArr);
        float f = iArr[0];
        return new U.d(f, iArr[1], view.getWidth() + f, iArr[1] + view.getHeight());
    }

    public static final boolean e(s sVar, boolean z2, boolean z3) {
        int iOrdinal = sVar.x0().ordinal();
        r rVar = r.f;
        if (iOrdinal == 0) {
            sVar.B0(rVar);
            if (z3) {
                A(sVar);
            }
        } else if (iOrdinal == 1) {
            s sVarN = n(sVar);
            if (!(sVarN != null ? e(sVarN, z2, z3) : true)) {
                return false;
            }
            sVar.B0(rVar);
            if (z3) {
                A(sVar);
            }
        } else {
            if (iOrdinal == 2) {
                if (!z2) {
                    return z2;
                }
                sVar.B0(rVar);
                if (!z3) {
                    return z2;
                }
                A(sVar);
                return z2;
            }
            if (iOrdinal != 3) {
                throw new C0068o();
            }
        }
        return true;
    }

    public static final void f(s sVar, E.d dVar) {
        O.n nVar = sVar.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        E.d dVar2 = new E.d(new O.n[16]);
        O.n nVar2 = nVar.f1550i;
        if (nVar2 == null) {
            p000a.a.d(dVar2, nVar);
        } else {
            dVar2.b(nVar2);
        }
        while (dVar2.k()) {
            O.n nVarE = (O.n) dVar2.m(dVar2.f - 1);
            if ((nVarE.f1548g & 1024) == 0) {
                p000a.a.d(dVar2, nVarE);
            } else {
                while (nVarE != null) {
                    if ((nVarE.f & 1024) != 0) {
                        E.d dVar3 = null;
                        while (nVarE != null) {
                            if (nVarE instanceof s) {
                                s sVar2 = (s) nVarE;
                                if (sVar2.f1557p && !p000a.a.L(sVar2).f3247I) {
                                    if (sVar2.v0().f1649a) {
                                        dVar.b(sVar2);
                                    } else {
                                        f(sVar2, dVar);
                                    }
                                }
                            } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                int i2 = 0;
                                for (O.n nVar3 = ((AbstractC0174i) nVarE).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                    if ((nVar3.f & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nVarE = nVar3;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new E.d(new O.n[16]);
                                            }
                                            if (nVarE != null) {
                                                dVar3.b(nVarE);
                                                nVarE = null;
                                            }
                                            dVar3.b(nVar3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nVarE = p000a.a.e(dVar3);
                        }
                        break;
                    }
                    nVarE = nVarE.f1550i;
                }
            }
        }
    }

    public static final s g(s sVar) {
        int iOrdinal = sVar.x0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                O.n nVar = sVar.f1546d;
                if (!nVar.f1557p) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                E.d dVar = new E.d(new O.n[16]);
                O.n nVar2 = nVar.f1550i;
                if (nVar2 == null) {
                    p000a.a.d(dVar, nVar);
                } else {
                    dVar.b(nVar2);
                }
                while (dVar.k()) {
                    O.n nVarE = (O.n) dVar.m(dVar.f - 1);
                    if ((nVarE.f1548g & 1024) == 0) {
                        p000a.a.d(dVar, nVarE);
                    } else {
                        while (nVarE != null) {
                            if ((nVarE.f & 1024) != 0) {
                                E.d dVar2 = null;
                                while (nVarE != null) {
                                    if (nVarE instanceof s) {
                                        s sVarG = g((s) nVarE);
                                        if (sVarG != null) {
                                            return sVarG;
                                        }
                                    } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                        int i2 = 0;
                                        for (O.n nVar3 = ((AbstractC0174i) nVarE).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                            if ((nVar3.f & 1024) != 0) {
                                                i2++;
                                                if (i2 == 1) {
                                                    nVarE = nVar3;
                                                } else {
                                                    if (dVar2 == null) {
                                                        dVar2 = new E.d(new O.n[16]);
                                                    }
                                                    if (nVarE != null) {
                                                        dVar2.b(nVarE);
                                                        nVarE = null;
                                                    }
                                                    dVar2.b(nVar3);
                                                }
                                            }
                                        }
                                        if (i2 == 1) {
                                        }
                                    }
                                    nVarE = p000a.a.e(dVar2);
                                }
                                break;
                            }
                            nVarE = nVarE.f1550i;
                        }
                    }
                }
                return null;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return null;
                }
                throw new C0068o();
            }
        }
        return sVar;
    }

    public static final s h(E.d dVar, U.d dVar2, int i2) {
        U.d dVarE;
        if (b.a(i2, 3)) {
            dVarE = dVar2.e(dVar2.c() + 1, 0.0f);
        } else if (b.a(i2, 4)) {
            dVarE = dVar2.e(-(dVar2.c() + 1), 0.0f);
        } else if (b.a(i2, 5)) {
            dVarE = dVar2.e(0.0f, dVar2.b() + 1);
        } else {
            if (!b.a(i2, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            dVarE = dVar2.e(0.0f, -(dVar2.b() + 1));
        }
        int i3 = dVar.f;
        s sVar = null;
        if (i3 > 0) {
            Object[] objArr = dVar.f706d;
            int i4 = 0;
            do {
                s sVar2 = (s) objArr[i4];
                if (t(sVar2)) {
                    U.d dVarJ = j(sVar2);
                    if (r(i2, dVarJ, dVar2) && (!r(i2, dVarE, dVar2) || b(dVar2, dVarJ, dVarE, i2) || (!b(dVar2, dVarE, dVarJ, i2) && s(i2, dVar2, dVarJ) < s(i2, dVar2, dVarE)))) {
                        sVar = sVar2;
                        dVarE = dVarJ;
                    }
                }
                i4++;
            } while (i4 < i3);
        }
        return sVar;
    }

    public static final boolean i(s sVar, int i2, v1.c cVar) {
        U.d dVar;
        E.d dVar2 = new E.d(new s[16]);
        f(sVar, dVar2);
        if (dVar2.f <= 1) {
            s sVar2 = (s) (dVar2.j() ? null : dVar2.f706d[0]);
            if (sVar2 != null) {
                return ((Boolean) cVar.j(sVar2)).booleanValue();
            }
            return false;
        }
        if (b.a(i2, 7)) {
            i2 = 4;
        }
        if (b.a(i2, 4) ? true : b.a(i2, 6)) {
            U.d dVarJ = j(sVar);
            float f = dVarJ.f1684b;
            float f2 = dVarJ.f1683a;
            dVar = new U.d(f2, f, f2, f);
        } else {
            if (!(b.a(i2, 3) ? true : b.a(i2, 5))) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            U.d dVarJ2 = j(sVar);
            float f3 = dVarJ2.f1686d;
            float f4 = dVarJ2.f1685c;
            dVar = new U.d(f4, f3, f4, f3);
        }
        s sVarH = h(dVar2, dVar, i2);
        if (sVarH != null) {
            return ((Boolean) cVar.j(sVarH)).booleanValue();
        }
        return false;
    }

    public static final U.d j(s sVar) {
        X x2 = sVar.f1552k;
        return x2 != null ? w.A(x2).N(x2, false) : U.d.f1682e;
    }

    public static final boolean k(s sVar, H0.f fVar) {
        int iOrdinal = sVar.x0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                s sVarN = n(sVar);
                if (sVarN != null) {
                    return k(sVarN, fVar) || m(sVar, sVarN, 1, fVar);
                }
                throw new IllegalStateException("ActiveParent must have a focusedChild");
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return sVar.v0().f1649a ? ((Boolean) fVar.j(sVar)).booleanValue() : z(sVar, fVar);
                }
                throw new C0068o();
            }
        }
        return z(sVar, fVar);
    }

    public static final boolean l(int i2, H0.f fVar, s sVar, U.d dVar) {
        if (H(i2, fVar, sVar, dVar)) {
            return true;
        }
        G(sVar);
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:128:0x01af  */
    /* JADX WARN: Code duplicated, block: B:129:0x01ba  */
    /* JADX WARN: Code duplicated, block: B:163:0x01ab A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:164:0x015a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:172:0x0197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x0136  */
    /* JADX WARN: Code duplicated, block: B:88:0x013e  */
    /* JADX WARN: Code duplicated, block: B:90:0x014a A[ADDED_TO_REGION, LOOP:6: B:90:0x014a->B:118:0x0197, LOOP_START, PHI: r1
  0x014a: PHI (r1v18 O.n) = (r1v10 O.n), (r1v19 O.n) binds: [B:89:0x0148, B:118:0x0197] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:91:0x014c  */
    /* JADX WARN: Code duplicated, block: B:93:0x0152  */
    /* JADX WARN: Code duplicated, block: B:95:0x0156  */
    /* JADX WARN: Code duplicated, block: B:98:0x015c  */
    public static final boolean m(s sVar, s sVar2, int i2, H0.f fVar) {
        O.n nVar;
        O.n nVar2;
        C0190z c0190zL;
        O.n nVar3;
        C0043w c0043w;
        O.n nVarE;
        E.d dVar;
        if (sVar.x0() != r.f1665e) {
            throw new IllegalStateException("This function should only be used within a parent that has focus.");
        }
        Object[] objArrCopyOf = new s[16];
        O.n nVar4 = sVar.f1546d;
        if (!nVar4.f1557p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        E.d dVar2 = new E.d(new O.n[16]);
        O.n nVar5 = nVar4.f1550i;
        boolean zBooleanValue = false;
        if (nVar5 == null) {
            p000a.a.d(dVar2, nVar4);
        } else {
            dVar2.b(nVar5);
        }
        int i3 = 0;
        while (dVar2.k()) {
            O.n nVarE2 = (O.n) dVar2.m(dVar2.f - 1);
            if ((nVarE2.f1548g & 1024) == 0) {
                p000a.a.d(dVar2, nVarE2);
            } else {
                while (nVarE2 != null) {
                    if ((nVarE2.f & 1024) != 0) {
                        E.d dVar3 = null;
                        while (nVarE2 != null) {
                            if (nVarE2 instanceof s) {
                                s sVar3 = (s) nVarE2;
                                int i4 = i3 + 1;
                                if (objArrCopyOf.length < i4) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i4, objArrCopyOf.length * 2));
                                    w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i3] = sVar3;
                                i3 = i4;
                            } else if ((nVarE2.f & 1024) != 0 && (nVarE2 instanceof AbstractC0174i)) {
                                int i5 = 0;
                                for (O.n nVar6 = ((AbstractC0174i) nVarE2).f3207r; nVar6 != null; nVar6 = nVar6.f1550i) {
                                    if ((nVar6.f & 1024) != 0) {
                                        i5++;
                                        if (i5 == 1) {
                                            nVarE2 = nVar6;
                                        } else {
                                            if (dVar3 == null) {
                                                dVar3 = new E.d(new O.n[16]);
                                            }
                                            if (nVarE2 != null) {
                                                dVar3.b(nVarE2);
                                                nVarE2 = null;
                                            }
                                            dVar3.b(nVar6);
                                        }
                                    }
                                }
                                if (i5 == 1) {
                                }
                            }
                            nVarE2 = p000a.a.e(dVar3);
                        }
                        break;
                    }
                    nVarE2 = nVarE2.f1550i;
                }
            }
        }
        v vVar = v.f1674a;
        w1.i.e(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i3, vVar);
        if (b.a(i2, 1)) {
            int i6 = new B1.d(0, i3 - 1, 1).f262e;
            if (i6 >= 0) {
                boolean z2 = false;
                int i7 = 0;
                while (true) {
                    if (z2) {
                        s sVar4 = (s) objArrCopyOf[i7];
                        if (t(sVar4) && k(sVar4, fVar)) {
                            zBooleanValue = true;
                        }
                    }
                    if (w1.i.a(objArrCopyOf[i7], sVar2)) {
                        z2 = true;
                    }
                    if (i7 != i6) {
                        i7++;
                    }
                }
            }
            if (!b.a(i2, 1) && sVar.v0().f1649a) {
                nVar = sVar.f1546d;
                if (nVar.f1557p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                nVar2 = nVar.f1549h;
                c0190zL = p000a.a.L(sVar);
                loop5: while (true) {
                    if (c0190zL != null) {
                        nVar3 = null;
                        break;
                    }
                    if ((((O.n) c0190zL.f3271z.f).f1548g & 1024) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f & 1024) != 0) {
                                nVarE = nVar2;
                                dVar = null;
                                while (nVarE != null) {
                                    if (nVarE instanceof s) {
                                        nVar3 = nVarE;
                                        break loop5;
                                    }
                                    if ((nVarE.f & 1024) == 0 && (nVarE instanceof AbstractC0174i)) {
                                        int i8 = 0;
                                        for (O.n nVar7 = ((AbstractC0174i) nVarE).f3207r; nVar7 != null; nVar7 = nVar7.f1550i) {
                                            if ((nVar7.f & 1024) != 0) {
                                                i8++;
                                                if (i8 == 1) {
                                                    nVarE = nVar7;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new E.d(new O.n[16]);
                                                    }
                                                    if (nVarE != null) {
                                                        dVar.b(nVarE);
                                                        nVarE = null;
                                                    }
                                                    dVar.b(nVar7);
                                                }
                                            }
                                        }
                                        if (i8 == 1) {
                                        }
                                    }
                                    nVarE = p000a.a.e(dVar);
                                }
                            }
                            nVar2 = nVar2.f1549h;
                        }
                    }
                    c0190zL = c0190zL.q();
                    nVar2 = (c0190zL != null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
                }
                if (nVar3 != null) {
                    zBooleanValue = ((Boolean) fVar.j(sVar)).booleanValue();
                }
            }
        } else {
            if (!b.a(i2, 2)) {
                throw new IllegalStateException("This function should only be used for 1-D focus search");
            }
            int i9 = new B1.d(0, i3 - 1, 1).f262e;
            if (i9 >= 0) {
                boolean z3 = false;
                while (true) {
                    if (z3) {
                        s sVar5 = (s) objArrCopyOf[i9];
                        if (t(sVar5) && a(sVar5, fVar)) {
                            zBooleanValue = true;
                        }
                    }
                    if (w1.i.a(objArrCopyOf[i9], sVar2)) {
                        z3 = true;
                    }
                    if (i9 != 0) {
                        i9--;
                    }
                }
            }
            if (!b.a(i2, 1)) {
                nVar = sVar.f1546d;
                if (nVar.f1557p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                nVar2 = nVar.f1549h;
                c0190zL = p000a.a.L(sVar);
                loop5: while (true) {
                    if (c0190zL != null) {
                        nVar3 = null;
                        break;
                    }
                    if ((((O.n) c0190zL.f3271z.f).f1548g & 1024) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f & 1024) != 0) {
                                nVarE = nVar2;
                                dVar = null;
                                while (nVarE != null) {
                                    if (nVarE instanceof s) {
                                        nVar3 = nVarE;
                                        break loop5;
                                    }
                                    if ((nVarE.f & 1024) == 0) {
                                    }
                                    nVarE = p000a.a.e(dVar);
                                }
                            }
                            nVar2 = nVar2.f1549h;
                        }
                    }
                    c0190zL = c0190zL.q();
                    if (c0190zL != null) {
                    }
                }
                if (nVar3 != null) {
                    zBooleanValue = ((Boolean) fVar.j(sVar)).booleanValue();
                }
            }
        }
        if (zBooleanValue) {
            return true;
        }
        G(sVar);
        return false;
    }

    public static final s n(s sVar) {
        int iOrdinal;
        O.n nVar = sVar.f1546d;
        boolean z2 = nVar.f1557p;
        if (!z2) {
            return null;
        }
        if (!z2) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        E.d dVar = new E.d(new O.n[16]);
        O.n nVar2 = nVar.f1550i;
        if (nVar2 == null) {
            p000a.a.d(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        while (dVar.k()) {
            O.n nVarE = (O.n) dVar.m(dVar.f - 1);
            if ((nVarE.f1548g & 1024) == 0) {
                p000a.a.d(dVar, nVarE);
            } else {
                while (nVarE != null) {
                    if ((nVarE.f & 1024) != 0) {
                        E.d dVar2 = null;
                        while (nVarE != null) {
                            if (nVarE instanceof s) {
                                s sVar2 = (s) nVarE;
                                if (sVar2.f1546d.f1557p && ((iOrdinal = sVar2.x0().ordinal()) == 0 || iOrdinal == 1 || iOrdinal == 2)) {
                                    return sVar2;
                                }
                            } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                int i2 = 0;
                                for (O.n nVar3 = ((AbstractC0174i) nVarE).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                    if ((nVar3.f & 1024) != 0) {
                                        i2++;
                                        if (i2 == 1) {
                                            nVarE = nVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new E.d(new O.n[16]);
                                            }
                                            if (nVarE != null) {
                                                dVar2.b(nVarE);
                                                nVarE = null;
                                            }
                                            dVar2.b(nVar3);
                                        }
                                    }
                                }
                                if (i2 == 1) {
                                }
                            }
                            nVarE = p000a.a.e(dVar2);
                        }
                        break;
                    }
                    nVarE = nVarE.f1550i;
                }
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final r o(c cVar) {
        O.n nVar = (O.n) cVar;
        O.n nVarE = nVar.f1546d;
        E.d dVar = null;
        while (true) {
            int i2 = 0;
            if (nVarE == null) {
                O.n nVar2 = nVar.f1546d;
                if (!nVar2.f1557p) {
                    throw new IllegalStateException("visitChildren called on an unattached node");
                }
                E.d dVar2 = new E.d(new O.n[16]);
                O.n nVar3 = nVar2.f1550i;
                if (nVar3 == null) {
                    p000a.a.d(dVar2, nVar2);
                } else {
                    dVar2.b(nVar3);
                }
                while (dVar2.k()) {
                    O.n nVarE2 = (O.n) dVar2.m(dVar2.f - 1);
                    if ((nVarE2.f1548g & 1024) == 0) {
                        p000a.a.d(dVar2, nVarE2);
                    } else {
                        while (nVarE2 != null) {
                            if ((nVarE2.f & 1024) != 0) {
                                E.d dVar3 = null;
                                while (nVarE2 != null) {
                                    if (nVarE2 instanceof s) {
                                        r rVarX0 = ((s) nVarE2).x0();
                                        int iOrdinal = rVarX0.ordinal();
                                        if (iOrdinal == 0 || iOrdinal == 1 || iOrdinal == 2) {
                                            return rVarX0;
                                        }
                                    } else if ((nVarE2.f & 1024) != 0 && (nVarE2 instanceof AbstractC0174i)) {
                                        int i3 = 0;
                                        for (O.n nVar4 = ((AbstractC0174i) nVarE2).f3207r; nVar4 != null; nVar4 = nVar4.f1550i) {
                                            if ((nVar4.f & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    nVarE2 = nVar4;
                                                } else {
                                                    if (dVar3 == null) {
                                                        dVar3 = new E.d(new O.n[16]);
                                                    }
                                                    if (nVarE2 != null) {
                                                        dVar3.b(nVarE2);
                                                        nVarE2 = null;
                                                    }
                                                    dVar3.b(nVar4);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    nVarE2 = p000a.a.e(dVar3);
                                }
                                break;
                            }
                            nVarE2 = nVarE2.f1550i;
                        }
                    }
                }
                return r.f;
            }
            if (nVarE instanceof s) {
                r rVarX1 = ((s) nVarE).x0();
                int iOrdinal2 = rVarX1.ordinal();
                if (iOrdinal2 == 0 || iOrdinal2 == 1 || iOrdinal2 == 2) {
                    return rVarX1;
                }
            } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                for (O.n nVar5 = ((AbstractC0174i) nVarE).f3207r; nVar5 != null; nVar5 = nVar5.f1550i) {
                    if ((nVar5.f & 1024) != 0) {
                        i2++;
                        if (i2 == 1) {
                            nVarE = nVar5;
                        } else {
                            if (dVar == null) {
                                dVar = new E.d(new O.n[16]);
                            }
                            if (nVarE != null) {
                                dVar.b(nVarE);
                                nVarE = null;
                            }
                            dVar.b(nVar5);
                        }
                    }
                }
                if (i2 == 1) {
                }
            }
            nVarE = p000a.a.e(dVar);
        }
    }

    public static final void p(s sVar) {
        p000a.a.D(sVar, new u(sVar, 0));
        int iOrdinal = sVar.x0().ordinal();
        if (iOrdinal == 1 || iOrdinal == 3) {
            sVar.B0(r.f1664d);
        }
    }

    public static final void q(s sVar) {
        f fVar = ((androidx.compose.ui.focus.b) ((C0234w) p000a.a.M(sVar)).getFocusOwner()).f2169e;
        fVar.b(fVar.f1639c, sVar);
    }

    public static final boolean r(int i2, U.d dVar, U.d dVar2) {
        boolean zA = b.a(i2, 3);
        float f = dVar.f1683a;
        float f2 = dVar.f1685c;
        if (zA) {
            float f3 = dVar2.f1685c;
            float f4 = dVar2.f1683a;
            if ((f3 <= f2 && f4 < f2) || f4 <= f) {
                return false;
            }
        } else if (b.a(i2, 4)) {
            float f5 = dVar2.f1683a;
            float f6 = dVar2.f1685c;
            if ((f5 >= f && f6 > f) || f6 >= f2) {
                return false;
            }
        } else {
            boolean zA2 = b.a(i2, 5);
            float f7 = dVar.f1684b;
            float f8 = dVar.f1686d;
            if (zA2) {
                float f9 = dVar2.f1686d;
                float f10 = dVar2.f1684b;
                if ((f9 <= f8 && f10 < f8) || f10 <= f7) {
                    return false;
                }
            } else {
                if (!b.a(i2, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f11 = dVar2.f1684b;
                float f12 = dVar2.f1686d;
                if ((f11 >= f7 && f12 > f7) || f12 >= f8) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0047  */
    /* JADX WARN: Code duplicated, block: B:18:0x0049  */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:23:0x0061  */
    /* JADX WARN: Code duplicated, block: B:26:0x0068  */
    /* JADX WARN: Code duplicated, block: B:28:0x006e  */
    /* JADX WARN: Code duplicated, block: B:31:0x008b  */
    public static final long s(int i2, U.d dVar, U.d dVar2) {
        float f;
        float f2;
        float f3;
        boolean zA;
        float fC;
        float fC2;
        boolean zA2 = b.a(i2, 3);
        float f4 = dVar2.f1684b;
        float f5 = dVar2.f1683a;
        if (!zA2) {
            if (b.a(i2, 4)) {
                f = f5 - dVar.f1685c;
            } else if (b.a(i2, 5)) {
                f2 = dVar.f1684b;
                f3 = dVar2.f1686d;
            } else {
                if (!b.a(i2, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                f = f4 - dVar.f1686d;
            }
            long jAbs = (long) Math.abs(Math.max(0.0f, f));
            if (b.a(i2, 3)) {
                zA = true;
            } else {
                zA = b.a(i2, 4);
            }
            if (zA) {
                float f6 = 2;
                fC = (dVar.b() / f6) + dVar.f1684b;
                fC2 = (dVar2.b() / f6) + f4;
            } else {
                if (b.a(i2, 5) ? true : b.a(i2, 6)) {
                    throw new IllegalStateException("This function should only be used for 2-D focus search");
                }
                float f7 = 2;
                fC = (dVar.c() / f7) + dVar.f1683a;
                fC2 = (dVar2.c() / f7) + f5;
            }
            long jAbs2 = (long) Math.abs(fC - fC2);
            return (jAbs2 * jAbs2) + (((long) 13) * jAbs * jAbs);
        }
        f2 = dVar.f1683a;
        f3 = dVar2.f1685c;
        f = f2 - f3;
        long jAbs3 = (long) Math.abs(Math.max(0.0f, f));
        if (b.a(i2, 3)) {
            zA = true;
        } else {
            zA = b.a(i2, 4);
        }
        if (zA) {
            float f8 = 2;
            fC = (dVar.b() / f8) + dVar.f1684b;
            fC2 = (dVar2.b() / f8) + f4;
        } else {
            if (b.a(i2, 5) ? true : b.a(i2, 6)) {
                throw new IllegalStateException("This function should only be used for 2-D focus search");
            }
            float f9 = 2;
            fC = (dVar.c() / f9) + dVar.f1683a;
            fC2 = (dVar2.c() / f9) + f5;
        }
        long jAbs4 = (long) Math.abs(fC - fC2);
        return (jAbs4 * jAbs4) + (((long) 13) * jAbs3 * jAbs3);
    }

    public static final boolean t(s sVar) {
        C0190z c0190z;
        X x2;
        C0190z c0190z2;
        X x3 = sVar.f1552k;
        return (x3 == null || (c0190z = x3.f3168o) == null || !c0190z.B() || (x2 = sVar.f1552k) == null || (c0190z2 = x2.f3168o) == null || !c0190z2.A()) ? false : true;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.Object, v1.c] */
    public static final int u(s sVar, int i2) {
        int iOrdinal = sVar.x0().ordinal();
        int i3 = 1;
        if (iOrdinal == 0) {
            return 1;
        }
        if (iOrdinal == 1) {
            s sVarN = n(sVar);
            if (sVarN == null) {
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            int iU = u(sVarN, i2);
            if (iU == 1) {
                iU = 0;
            }
            if (iU != 0) {
                return iU;
            }
            if (sVar.f1667q) {
                return 1;
            }
            sVar.f1667q = true;
            try {
                o oVar = (o) sVar.v0().f1658k.j(new b(i2));
                if (oVar != o.f1660b) {
                    if (oVar != o.f1661c) {
                        i3 = oVar.a(i.f1646i) ? 3 : 4;
                    }
                }
                return i3;
            } finally {
                sVar.f1667q = false;
            }
        }
        if (iOrdinal != 2) {
            if (iOrdinal == 3) {
                return 1;
            }
            throw new C0068o();
        }
        return 2;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, v1.c] */
    public static final int v(s sVar, int i2) {
        if (!sVar.f1668r) {
            sVar.f1668r = true;
            try {
                o oVar = (o) sVar.v0().f1657j.j(new b(i2));
                if (oVar != o.f1660b) {
                    if (oVar == o.f1661c) {
                        return 2;
                    }
                    return oVar.a(i.f1646i) ? 3 : 4;
                }
            } finally {
                sVar.f1668r = false;
            }
        }
        return 1;
    }

    public static final int w(s sVar, int i2) {
        O.n nVar;
        C0043w c0043w;
        int iOrdinal = sVar.x0().ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                s sVarN = n(sVar);
                if (sVarN != null) {
                    return u(sVarN, i2);
                }
                throw new IllegalArgumentException("ActiveParent with no focused child");
            }
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0068o();
                }
                O.n nVar2 = sVar.f1546d;
                if (!nVar2.f1557p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                O.n nVar3 = nVar2.f1549h;
                C0190z c0190zL = p000a.a.L(sVar);
                loop0: while (true) {
                    nVar = null;
                    if (c0190zL == null) {
                        break;
                    }
                    if ((((O.n) c0190zL.f3271z.f).f1548g & 1024) != 0) {
                        while (nVar3 != null) {
                            if ((nVar3.f & 1024) != 0) {
                                O.n nVarE = nVar3;
                                E.d dVar = null;
                                while (nVarE != null) {
                                    if (nVarE instanceof s) {
                                        nVar = nVarE;
                                        break loop0;
                                    }
                                    if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                        int i3 = 0;
                                        for (O.n nVar4 = ((AbstractC0174i) nVarE).f3207r; nVar4 != null; nVar4 = nVar4.f1550i) {
                                            if ((nVar4.f & 1024) != 0) {
                                                i3++;
                                                if (i3 == 1) {
                                                    nVarE = nVar4;
                                                } else {
                                                    if (dVar == null) {
                                                        dVar = new E.d(new O.n[16]);
                                                    }
                                                    if (nVarE != null) {
                                                        dVar.b(nVarE);
                                                        nVarE = null;
                                                    }
                                                    dVar.b(nVar4);
                                                }
                                            }
                                        }
                                        if (i3 == 1) {
                                        }
                                    }
                                    nVarE = p000a.a.e(dVar);
                                }
                            }
                            nVar3 = nVar3.f1549h;
                        }
                    }
                    c0190zL = c0190zL.q();
                    nVar3 = (c0190zL == null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
                }
                s sVar2 = (s) nVar;
                if (sVar2 == null) {
                    return 1;
                }
                int iOrdinal2 = sVar2.x0().ordinal();
                if (iOrdinal2 == 0) {
                    return v(sVar2, i2);
                }
                if (iOrdinal2 == 1) {
                    return w(sVar2, i2);
                }
                if (iOrdinal2 == 2) {
                    return 2;
                }
                if (iOrdinal2 != 3) {
                    throw new C0068o();
                }
                int iW = w(sVar2, i2);
                int i4 = iW == 1 ? 0 : iW;
                return i4 == 0 ? v(sVar2, i2) : i4;
            }
        }
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x00c8  */
    public static final boolean x(s sVar) {
        O.n nVarE;
        C0043w c0043w;
        int iOrdinal = sVar.x0().ordinal();
        boolean zD = true;
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                s sVarN = n(sVar);
                if (sVarN != null ? e(sVarN, false, true) : true) {
                    p(sVar);
                } else {
                    zD = false;
                }
            } else if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    throw new C0068o();
                }
                O.n nVar = sVar.f1546d;
                if (!nVar.f1557p) {
                    throw new IllegalStateException("visitAncestors called on an unattached node");
                }
                O.n nVar2 = nVar.f1549h;
                C0190z c0190zL = p000a.a.L(sVar);
                loop0: while (true) {
                    if (c0190zL == null) {
                        nVarE = null;
                        break;
                    }
                    if ((((O.n) c0190zL.f3271z.f).f1548g & 1024) != 0) {
                        while (nVar2 != null) {
                            if ((nVar2.f & 1024) != 0) {
                                nVarE = nVar2;
                                E.d dVar = null;
                                while (nVarE != null) {
                                    if (nVarE instanceof s) {
                                        break loop0;
                                    }
                                    if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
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
                s sVar2 = (s) nVarE;
                if (sVar2 != null) {
                    r rVarX0 = sVar2.x0();
                    zD = D(sVar2, sVar);
                    if (zD && rVarX0 != sVar2.x0()) {
                        A(sVar2);
                    }
                } else if (((Boolean) ((androidx.compose.ui.focus.b) ((C0234w) p000a.a.M(sVar)).getFocusOwner()).f2165a.g(null, null)).booleanValue()) {
                    p(sVar);
                } else {
                    zD = false;
                }
            }
        }
        if (zD) {
            A(sVar);
        }
        return zD;
    }

    public static final boolean y(s sVar, H0.f fVar) {
        Object[] objArrCopyOf = new s[16];
        O.n nVar = sVar.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        E.d dVar = new E.d(new O.n[16]);
        O.n nVar2 = nVar.f1550i;
        if (nVar2 == null) {
            p000a.a.d(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        int i2 = 0;
        while (dVar.k()) {
            O.n nVarE = (O.n) dVar.m(dVar.f - 1);
            if ((nVarE.f1548g & 1024) == 0) {
                p000a.a.d(dVar, nVarE);
            } else {
                while (nVarE != null) {
                    if ((nVarE.f & 1024) != 0) {
                        E.d dVar2 = null;
                        while (nVarE != null) {
                            if (nVarE instanceof s) {
                                s sVar2 = (s) nVarE;
                                int i3 = i2 + 1;
                                if (objArrCopyOf.length < i3) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i3, objArrCopyOf.length * 2));
                                    w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i2] = sVar2;
                                i2 = i3;
                            } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                int i4 = 0;
                                for (O.n nVar3 = ((AbstractC0174i) nVarE).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                    if ((nVar3.f & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nVarE = nVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new E.d(new O.n[16]);
                                            }
                                            if (nVarE != null) {
                                                dVar2.b(nVarE);
                                                nVarE = null;
                                            }
                                            dVar2.b(nVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            nVarE = p000a.a.e(dVar2);
                        }
                        break;
                    }
                    nVarE = nVarE.f1550i;
                }
            }
        }
        v vVar = v.f1674a;
        w1.i.e(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i2, vVar);
        if (i2 > 0) {
            int i5 = i2 - 1;
            do {
                s sVar3 = (s) objArrCopyOf[i5];
                if (t(sVar3) && a(sVar3, fVar)) {
                    return true;
                }
                i5--;
            } while (i5 >= 0);
        }
        return false;
    }

    public static final boolean z(s sVar, H0.f fVar) {
        Object[] objArrCopyOf = new s[16];
        O.n nVar = sVar.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitChildren called on an unattached node");
        }
        E.d dVar = new E.d(new O.n[16]);
        O.n nVar2 = nVar.f1550i;
        if (nVar2 == null) {
            p000a.a.d(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        int i2 = 0;
        while (dVar.k()) {
            O.n nVarE = (O.n) dVar.m(dVar.f - 1);
            if ((nVarE.f1548g & 1024) == 0) {
                p000a.a.d(dVar, nVarE);
            } else {
                while (nVarE != null) {
                    if ((nVarE.f & 1024) != 0) {
                        E.d dVar2 = null;
                        while (nVarE != null) {
                            if (nVarE instanceof s) {
                                s sVar2 = (s) nVarE;
                                int i3 = i2 + 1;
                                if (objArrCopyOf.length < i3) {
                                    objArrCopyOf = Arrays.copyOf(objArrCopyOf, Math.max(i3, objArrCopyOf.length * 2));
                                    w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
                                }
                                objArrCopyOf[i2] = sVar2;
                                i2 = i3;
                            } else if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                                int i4 = 0;
                                for (O.n nVar3 = ((AbstractC0174i) nVarE).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                    if ((nVar3.f & 1024) != 0) {
                                        i4++;
                                        if (i4 == 1) {
                                            nVarE = nVar3;
                                        } else {
                                            if (dVar2 == null) {
                                                dVar2 = new E.d(new O.n[16]);
                                            }
                                            if (nVarE != null) {
                                                dVar2.b(nVarE);
                                                nVarE = null;
                                            }
                                            dVar2.b(nVar3);
                                        }
                                    }
                                }
                                if (i4 == 1) {
                                }
                            }
                            nVarE = p000a.a.e(dVar2);
                        }
                        break;
                    }
                    nVarE = nVarE.f1550i;
                }
            }
        }
        v vVar = v.f1674a;
        w1.i.e(objArrCopyOf, "<this>");
        Arrays.sort(objArrCopyOf, 0, i2, vVar);
        if (i2 <= 0) {
            return false;
        }
        int i5 = 0;
        do {
            s sVar3 = (s) objArrCopyOf[i5];
            if (t(sVar3) && k(sVar3, fVar)) {
                return true;
            }
            i5++;
        } while (i5 < i2);
        return false;
    }
}
