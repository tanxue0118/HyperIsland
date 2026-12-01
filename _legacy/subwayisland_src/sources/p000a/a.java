package p000a;

import C.C0043w;
import E.d;
import E0.b;
import E0.k;
import E0.l;
import E0.m;
import F1.AbstractC0054a;
import O.n;
import V.AbstractC0106m;
import android.content.Context;
import android.text.Spannable;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.view.View;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;
import p005b1.f;
import p005b1.g;
import p024j0.AbstractC0174i;
import p024j0.C0190z;
import p024j0.I;
import p024j0.InterfaceC0173h;
import p024j0.InterfaceC0176k;
import p024j0.InterfaceC0183s;
import p024j0.L;
import p024j0.X;
import p024j0.Y;
import p024j0.Z;
import p024j0.a0;
import p024j0.d0;
import p024j0.l0;
import p024j0.m0;
import p024j0.n0;
import p025j1.h;
import p027k0.C0234w;
import p028k1.v;
import p028k1.w;
import p033n.AbstractC0278w;
import v1.c;
import v1.e;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static final boolean A(long j2) {
        return (j2 & 9223372034707292159L) != 9205357640488583168L;
    }

    public static final boolean B(long j2) {
        m[] mVarArr = l.f735b;
        return (j2 & 1095216660480L) == 0;
    }

    public static final boolean C(long j2) {
        return (j2 & 9223372034707292159L) == 9205357640488583168L;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void D(n nVar, v1.a aVar) {
        a0 a0Var = nVar.f1551j;
        if (a0Var == null) {
            a0Var = new a0((Z) nVar);
            nVar.f1551j = a0Var;
        }
        ((C0234w) M(nVar)).getSnapshotObserver().a(a0Var, I.f3102i, aVar);
    }

    public static final long G(float f, long j2) {
        long jFloatToIntBits = j2 | (((long) Float.floatToIntBits(f)) & 4294967295L);
        m[] mVarArr = l.f735b;
        return jFloatToIntBits;
    }

    public static final X J(InterfaceC0173h interfaceC0173h, int i2) {
        X x2 = ((n) interfaceC0173h).f1546d.f1552k;
        i.b(x2);
        if (x2.C0() != interfaceC0173h || !Y.h(i2)) {
            return x2;
        }
        X x3 = x2.f3169p;
        i.b(x3);
        return x3;
    }

    public static final X K(InterfaceC0173h interfaceC0173h) {
        if (!((n) interfaceC0173h).f1546d.f1557p) {
            T("Cannot get LayoutCoordinates, Modifier.Node is not attached.");
            throw null;
        }
        X xJ = J(interfaceC0173h, 2);
        if (xJ.C0().f1557p) {
            return xJ;
        }
        T("LayoutCoordinates is not attached.");
        throw null;
    }

    public static final C0190z L(InterfaceC0173h interfaceC0173h) {
        X x2 = ((n) interfaceC0173h).f1546d.f1552k;
        if (x2 != null) {
            return x2.f3168o;
        }
        U("Cannot obtain node coordinator. Is the Modifier.Node attached?");
        throw null;
    }

    public static final d0 M(InterfaceC0173h interfaceC0173h) {
        C0234w c0234w = L(interfaceC0173h).f3257l;
        if (c0234w != null) {
            return c0234w;
        }
        U("This node does not have an owner.");
        throw null;
    }

    public static final void N(Spannable spannable, long j2, int i2, int i3) {
        if (j2 != 16) {
            spannable.setSpan(new ForegroundColorSpan(AbstractC0106m.z(j2)), i2, i3, 33);
        }
    }

    public static final void O(Spannable spannable, long j2, b bVar, int i2, int i3) {
        long jB = l.b(j2);
        if (m.a(jB, 4294967296L)) {
            spannable.setSpan(new AbsoluteSizeSpan(w.N(bVar.d(j2)), false), i2, i3, 33);
        } else if (m.a(jB, 8589934592L)) {
            spannable.setSpan(new RelativeSizeSpan(l.c(j2)), i2, i3, 33);
        }
    }

    public static Set P(Object... objArr) {
        int length = objArr.length;
        if (length == 0) {
            return v.f3714d;
        }
        if (length == 1) {
            Set setSingleton = Collections.singleton(objArr[0]);
            i.d(setSingleton, "singleton(...)");
            return setSingleton;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(w.H(objArr.length));
        for (Object obj : objArr) {
            linkedHashSet.add(obj);
        }
        return linkedHashSet;
    }

    public static void Q(e eVar, AbstractC0054a abstractC0054a, AbstractC0054a abstractC0054a2) {
        try {
            K1.a.h(AbstractC0278w.k(AbstractC0278w.d(abstractC0054a, abstractC0054a2, eVar)), p025j1.l.f3281a, null);
        } catch (Throwable th) {
            abstractC0054a2.e(k(th));
            throw th;
        }
    }

    public static final void R(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void S(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void T(String str) {
        throw new IllegalStateException(str);
    }

    public static final void U(String str) {
        throw new IllegalStateException(str);
    }

    public static final void V(Object obj) throws Throwable {
        if (obj instanceof h) {
            throw ((h) obj).f3277d;
        }
    }

    public static String W(int i2) {
        if (n(i2, 1)) {
            return "Clip";
        }
        if (n(i2, 2)) {
            return "Ellipsis";
        }
        return n(i2, 3) ? "Visible" : "Invalid";
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [v1.c] */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13, types: [O.n] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8, types: [O.n] */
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
    /* JADX WARN: Type inference failed for: r6v9 */
    public static final void X(p010d0.m mVar, c cVar) {
        C0043w c0043w;
        n nVar = mVar.f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        n nVar2 = nVar.f1549h;
        C0190z c0190zL = L(mVar);
        while (c0190zL != null) {
            if ((((n) c0190zL.f3271z.f).f1548g & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f & 262144) != 0) {
                        ?? E2 = nVar2;
                        ?? dVar = 0;
                        while (E2 != 0) {
                            boolean zBooleanValue = true;
                            if (E2 instanceof n0) {
                                n0 n0Var = (n0) E2;
                                if ("androidx.compose.ui.input.pointer.PointerHoverIcon".equals(n0Var.M()) && O.a.a(mVar, n0Var)) {
                                    zBooleanValue = ((Boolean) cVar.j(n0Var)).booleanValue();
                                }
                                if (!zBooleanValue) {
                                    return;
                                }
                            } else {
                                if (((E2.f & 262144) != 0) && (E2 instanceof AbstractC0174i)) {
                                    n nVar3 = ((AbstractC0174i) E2).f3207r;
                                    int i2 = 0;
                                    while (nVar3 != null) {
                                        if ((nVar3.f & 262144) != 0) {
                                            E2 = E2;
                                            dVar = dVar;
                                            i2++;
                                            if (i2 == 1) {
                                                E2 = E2;
                                                dVar = dVar;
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
                                        } else {
                                            E2 = E2;
                                            dVar = dVar;
                                            E2 = E2;
                                            dVar = dVar;
                                        }
                                        nVar3 = nVar3.f1550i;
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                    if (i2 == 1) {
                                        E2 = E2;
                                        dVar = dVar;
                                    } else {
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                }
                            }
                            E2 = e(dVar);
                        }
                    }
                    nVar2 = nVar2.f1549h;
                }
            }
            c0190zL = c0190zL.q();
            nVar2 = (c0190zL == null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0, types: [j0.n0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r13v0, types: [v1.c] */
    /* JADX WARN: Type inference failed for: r7v10, types: [O.n] */
    /* JADX WARN: Type inference failed for: r7v11, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [O.n] */
    /* JADX WARN: Type inference failed for: r7v9 */
    /* JADX WARN: Type inference failed for: r8v0 */
    /* JADX WARN: Type inference failed for: r8v1 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v3, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v6, types: [E.d] */
    /* JADX WARN: Type inference failed for: r8v8 */
    /* JADX WARN: Type inference failed for: r8v9 */
    /* JADX WARN: Type inference failed for: r9v9 */
    public static final void Y(n0 n0Var, c cVar) {
        n nVar = ((n) n0Var).f1546d;
        if (!nVar.f1557p) {
            T("visitSubtreeIf called on an unattached node");
            throw null;
        }
        d dVar = new d(new n[16]);
        n nVar2 = nVar.f1550i;
        if (nVar2 == null) {
            d(dVar, nVar);
        } else {
            dVar.b(nVar2);
        }
        while (dVar.k()) {
            n nVar3 = (n) dVar.m(dVar.f - 1);
            if ((nVar3.f1548g & 262144) != 0) {
                n nVar4 = nVar3;
                while (true) {
                    if (nVar4 != null) {
                        if ((nVar4.f & 262144) != 0) {
                            ?? dVar2 = 0;
                            ?? E2 = nVar4;
                            while (E2 != 0) {
                                if (E2 instanceof n0) {
                                    n0 n0Var2 = (n0) E2;
                                    m0 m0Var = (i.a(n0Var.M(), n0Var2.M()) && O.a.a(n0Var, n0Var2)) ? (m0) cVar.j(n0Var2) : m0.f3213d;
                                    if (m0Var != m0.f) {
                                        if (m0Var == m0.f3214e) {
                                            break;
                                        }
                                    } else {
                                        return;
                                    }
                                } else if ((E2.f & 262144) != 0 && (E2 instanceof AbstractC0174i)) {
                                    n nVar5 = ((AbstractC0174i) E2).f3207r;
                                    int i2 = 0;
                                    while (nVar5 != null) {
                                        if ((nVar5.f & 262144) != 0) {
                                            i2++;
                                            if (i2 == 1) {
                                                E2 = E2;
                                                dVar2 = dVar2;
                                                dVar2 = dVar2;
                                                E2 = nVar5;
                                            } else {
                                                if (dVar2 == 0) {
                                                    dVar2 = new d(new n[16]);
                                                }
                                                if (E2 != 0) {
                                                    dVar2.b(E2);
                                                    E2 = 0;
                                                }
                                                dVar2.b(nVar5);
                                            }
                                        } else {
                                            E2 = E2;
                                            dVar2 = dVar2;
                                        }
                                        nVar5 = nVar5.f1550i;
                                        E2 = E2;
                                        dVar2 = dVar2;
                                    }
                                    if (i2 == 1) {
                                        E2 = E2;
                                        dVar2 = dVar2;
                                    } else {
                                        E2 = E2;
                                        dVar2 = dVar2;
                                    }
                                }
                                E2 = e(dVar2);
                            }
                        }
                        nVar4 = nVar4.f1550i;
                    }
                }
            }
            d(dVar, nVar3);
        }
    }

    public static final E0.d a(Context context) {
        float f = context.getResources().getConfiguration().fontScale;
        float f2 = context.getResources().getDisplayMetrics().density;
        F0.a aVarA = F0.b.a(f);
        if (aVarA == null) {
            aVarA = new k(f);
        }
        return new E0.d(f2, f, aVarA);
    }

    public static final long b(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final long c(float f, float f2) {
        return (((long) Float.floatToRawIntBits(f2)) & 4294967295L) | (Float.floatToRawIntBits(f) << 32);
    }

    public static final void d(d dVar, n nVar) {
        d dVarT = L(nVar).t();
        int i2 = dVarT.f;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = dVarT.f706d;
            do {
                dVar.b((n) ((C0190z) objArr[i3]).f3271z.f);
                i3--;
            } while (i3 >= 0);
        }
    }

    public static final n e(d dVar) {
        if (dVar == null || dVar.j()) {
            return null;
        }
        return (n) dVar.m(dVar.f - 1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final InterfaceC0183s f(n nVar) {
        if ((nVar.f & 2) != 0) {
            if (nVar instanceof InterfaceC0183s) {
                return (InterfaceC0183s) nVar;
            }
            if (nVar instanceof AbstractC0174i) {
                n nVar2 = ((AbstractC0174i) nVar).f3207r;
                while (nVar2 != 0) {
                    if (nVar2 instanceof InterfaceC0183s) {
                        return (InterfaceC0183s) nVar2;
                    }
                    nVar2 = (!(nVar2 instanceof AbstractC0174i) || (nVar2.f & 2) == 0) ? nVar2.f1550i : ((AbstractC0174i) nVar2).f3207r;
                }
            }
        }
        return null;
    }

    public static void j(Object obj, String str) {
        if (obj == null) {
            throw new NullPointerException(str);
        }
    }

    public static final h k(Throwable th) {
        i.e(th, "exception");
        return new h(th);
    }

    public static final boolean l(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean m(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean n(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean o(int i2, int i3) {
        return i2 == i3;
    }

    public static final float p(float f) {
        float fIntBitsToFloat = Float.intBitsToFloat(((int) ((((long) Float.floatToRawIntBits(f)) & 8589934591L) / ((long) 3))) + 709952852);
        float f2 = fIntBitsToFloat - ((fIntBitsToFloat - (f / (fIntBitsToFloat * fIntBitsToFloat))) * 0.33333334f);
        return f2 - ((f2 - (f / (f2 * f2))) * 0.33333334f);
    }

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
    /* JADX WARN: Type inference failed for: r5v6 */
    public static final n0 q(InterfaceC0173h interfaceC0173h, Object obj) {
        C0043w c0043w;
        n nVar = ((n) interfaceC0173h).f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        n nVar2 = nVar.f1549h;
        C0190z c0190zL = L(interfaceC0173h);
        while (c0190zL != null) {
            if ((((n) c0190zL.f3271z.f).f1548g & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f & 262144) != 0) {
                        ?? E2 = nVar2;
                        ?? dVar = 0;
                        while (E2 != 0) {
                            if (E2 instanceof n0) {
                                n0 n0Var = (n0) E2;
                                if (obj.equals(n0Var.M())) {
                                    return n0Var;
                                }
                            } else if ((E2.f & 262144) != 0 && (E2 instanceof AbstractC0174i)) {
                                n nVar3 = ((AbstractC0174i) E2).f3207r;
                                int i2 = 0;
                                E2 = E2;
                                dVar = dVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f & 262144) != 0) {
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
                            E2 = e(dVar);
                        }
                    }
                    nVar2 = nVar2.f1549h;
                }
            }
            c0190zL = c0190zL.q();
            nVar2 = (c0190zL == null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0, types: [j0.h, j0.n0, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v11, types: [O.n] */
    /* JADX WARN: Type inference failed for: r3v12, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14 */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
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
    /* JADX WARN: Type inference failed for: r6v7 */
    public static final n0 r(n0 n0Var) {
        C0043w c0043w;
        n nVar = ((n) n0Var).f1546d;
        if (!nVar.f1557p) {
            throw new IllegalStateException("visitAncestors called on an unattached node");
        }
        n nVar2 = nVar.f1549h;
        C0190z c0190zL = L(n0Var);
        while (c0190zL != null) {
            if ((((n) c0190zL.f3271z.f).f1548g & 262144) != 0) {
                while (nVar2 != null) {
                    if ((nVar2.f & 262144) != 0) {
                        ?? E2 = nVar2;
                        ?? dVar = 0;
                        while (E2 != 0) {
                            if (E2 instanceof n0) {
                                n0 n0Var2 = (n0) E2;
                                if (i.a(n0Var.M(), n0Var2.M()) && O.a.a(n0Var, n0Var2)) {
                                    return n0Var2;
                                }
                            } else if ((E2.f & 262144) != 0 && (E2 instanceof AbstractC0174i)) {
                                n nVar3 = ((AbstractC0174i) E2).f3207r;
                                int i2 = 0;
                                E2 = E2;
                                dVar = dVar;
                                while (nVar3 != null) {
                                    if ((nVar3.f & 262144) != 0) {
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
                            E2 = e(dVar);
                        }
                    }
                    nVar2 = nVar2.f1549h;
                }
            }
            c0190zL = c0190zL.q();
            nVar2 = (c0190zL == null || (c0043w = c0190zL.f3271z) == null) ? null : (l0) c0043w.f551e;
        }
        return null;
    }

    public static final f s(View view) {
        i.e(view, "<this>");
        return (f) D1.i.X(D1.i.Z(D1.i.Y(view, g.f), g.f2360g));
    }

    public static final long t(long j2) {
        if (j2 != 9205357640488583168L) {
            return b(Float.intBitsToFloat((int) (j2 >> 32)) / 2.0f, Float.intBitsToFloat((int) (j2 & 4294967295L)) / 2.0f);
        }
        throw new IllegalStateException("Size is unspecified");
    }

    public static final L u(L l2) {
        C0190z c0190z = l2.f3119o.f3168o;
        while (true) {
            C0190z c0190zQ = c0190z.q();
            C0190z c0190z2 = null;
            if ((c0190zQ != null ? c0190zQ.f : null) == null) {
                L lA0 = ((X) c0190z.f3271z.f550d).A0();
                i.b(lA0);
                return lA0;
            }
            C0190z c0190zQ2 = c0190z.q();
            if (c0190zQ2 != null) {
                c0190z2 = c0190zQ2.f;
            }
            i.b(c0190z2);
            C0190z c0190zQ3 = c0190z.q();
            i.b(c0190zQ3);
            c0190z = c0190zQ3.f;
            i.b(c0190z);
        }
    }

    public static final long v(double d2) {
        return G((float) d2, 4294967296L);
    }

    public static final long w(int i2) {
        return G(i2, 4294967296L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void x(InterfaceC0176k interfaceC0176k) {
        if (((n) interfaceC0176k).f1546d.f1557p) {
            J(interfaceC0176k, 1).I0();
        }
    }

    public static final void y(InterfaceC0183s interfaceC0183s) {
        L(interfaceC0183s).x();
    }

    public static final boolean z(long j2) {
        long j3 = (j2 & 9187343241974906880L) ^ 9187343241974906880L;
        return (((~j3) & (j3 - 4294967297L)) & (-9223372034707292160L)) == 0;
    }

    public abstract void E(Throwable th);

    public abstract void F(P0.b bVar);

    public abstract void H(J0.f fVar, J0.f fVar2);

    public abstract void I(J0.f fVar, Thread thread);

    public abstract boolean g(J0.g gVar, J0.c cVar);

    public abstract boolean h(J0.g gVar, Object obj, Object obj2);

    public abstract boolean i(J0.g gVar, J0.f fVar, J0.f fVar2);
}
