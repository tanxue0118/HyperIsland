package C;

import F1.C0059f;
import F1.InterfaceC0058e;
import android.view.inputmethod.BaseInputConnection;
import android.view.inputmethod.InputMethodManager;
import com.subwayisland.XposedInit;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLong;
import p024j0.AbstractC0174i;
import p024j0.C0190z;
import p030m.C0254m;
import p033n.C0281z;
import p056y.C0354a;
import p056y.C0355b;

/* JADX INFO: renamed from: C.r0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0034r0 extends w1.j implements v1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f533e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0034r0(int i2, Object obj) {
        super(0);
        this.f533e = i2;
        this.f = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16, types: [int] */
    /* JADX WARN: Type inference failed for: r2v50 */
    /* JADX WARN: Type inference failed for: r4v2, types: [C.X, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v6, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r6v4, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v10 */
    /* JADX WARN: Type inference failed for: r7v11, types: [int] */
    /* JADX WARN: Type inference failed for: r7v14 */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v34 */
    @Override // v1.a
    public final Object d() {
        InterfaceC0058e interfaceC0058eT;
        E.d dVar;
        boolean z2;
        M.w wVar;
        ?? r7;
        boolean z3;
        int i2;
        boolean zB;
        int i3 = 2;
        char c2 = 7;
        boolean z4 = false;
        p018h0.j jVar = null;
        boolean z5 = true;
        switch (this.f533e) {
            case 0:
                C0036s0 c0036s0 = (C0036s0) this.f;
                p023j.A a2 = new p023j.A(c0036s0.f535a.size());
                ArrayList arrayList = c0036s0.f535a;
                int size = arrayList.size();
                for (int i4 = 0; i4 < size; i4++) {
                    ?? Z2 = (X) arrayList.get(i4);
                    Object obj = Z2.f428b;
                    int i5 = Z2.f427a;
                    Object w2 = obj != null ? new W(Integer.valueOf(i5), Z2.f428b) : Integer.valueOf(i5);
                    int iD = a2.d(w2);
                    boolean z6 = iD < 0;
                    Object obj2 = z6 ? null : a2.f2922c[iD];
                    if (obj2 != null) {
                        if (!(obj2 instanceof List) || ((obj2 instanceof x1.a) && !(obj2 instanceof x1.c))) {
                            Z2 = p028k1.m.Z(obj2, Z2);
                        } else {
                            List listB = w1.w.b(obj2);
                            listB.add(Z2);
                            Z2 = listB;
                        }
                    }
                    if (z6) {
                        int i6 = ~iD;
                        a2.f2921b[i6] = w2;
                        a2.f2922c[i6] = Z2;
                    } else {
                        a2.f2922c[iD] = Z2;
                    }
                }
                return new C0015h0(a2);
            case 1:
                G0 g0 = (G0) this.f;
                synchronized (g0.f308b) {
                    interfaceC0058eT = g0.t();
                    if (((EnumC0048y0) g0.f323r.getValue()).compareTo(EnumC0048y0.f585e) <= 0) {
                        Throwable th = g0.f310d;
                        CancellationException cancellationException = new CancellationException("Recomposer shutdown; frame clock awaiter will never resume");
                        cancellationException.initCause(th);
                        throw cancellationException;
                    }
                }
                if (interfaceC0058eT != null) {
                    ((C0059f) interfaceC0058eT).e(p025j1.l.f3281a);
                }
                return p025j1.l.f3281a;
            case 2:
                C0.b bVar = (C0.b) this.f;
                if (((U.f) bVar.f596c.getValue()).f1694a == 9205357640488583168L) {
                    return null;
                }
                C0029o0 c0029o0 = bVar.f596c;
                if (U.f.e(((U.f) c0029o0.getValue()).f1694a)) {
                    return null;
                }
                return bVar.f594a.D(((U.f) c0029o0.getValue()).f1694a);
            case 3:
                return this.f;
            case 4:
                I0.x xVar = (I0.x) this.f;
                p018h0.j parentLayoutCoordinates = xVar.getParentLayoutCoordinates();
                if (parentLayoutCoordinates != null && parentLayoutCoordinates.F()) {
                    jVar = parentLayoutCoordinates;
                }
                return Boolean.valueOf((jVar == null || xVar.m0getPopupContentSizebOM6tXw() == null) ? false : true);
            case 5:
                L.b bVar2 = (L.b) this.f;
                L.h hVar = bVar2.f1351d;
                Object obj3 = bVar2.f1353g;
                if (obj3 != null) {
                    return hVar.b(bVar2, obj3);
                }
                throw new IllegalArgumentException("Value should be initialized");
            case 6:
                break;
            case 7:
                return ((p007c0.d) this.f).f2371c;
            case XposedInit.$stable /* 8 */:
                return ((p007c0.g) this.f).v0();
            case 9:
                p024j0.H h2 = ((C0190z) this.f).f3239A;
                h2.f3096q.f3078x = true;
                p024j0.F f = h2.f3097r;
                if (f != null) {
                    f.f3049u = true;
                }
                return p025j1.l.f3281a;
            case 10:
                p024j0.G g2 = (p024j0.G) this.f;
                p024j0.H h3 = g2.f3062H;
                h3.f3089j = 0;
                E.d dVarT = h3.f3081a.t();
                int i7 = dVarT.f;
                if (i7 > 0) {
                    Object[] objArr = dVarT.f706d;
                    int i8 = 0;
                    do {
                        p024j0.G g3 = ((C0190z) objArr[i8]).f3239A.f3096q;
                        g3.f3064j = g3.f3065k;
                        g3.f3065k = Integer.MAX_VALUE;
                        g3.f3075u = false;
                        if (g3.f3068n == 2) {
                            g3.f3068n = 3;
                        }
                        i8++;
                    } while (i8 < i7);
                }
                p024j0.H h4 = g2.f3062H;
                E.d dVarT2 = h4.f3081a.t();
                int i9 = dVarT2.f;
                if (i9 > 0) {
                    Object[] objArr2 = dVarT2.f706d;
                    int i10 = 0;
                    do {
                        ((C0190z) objArr2[i10]).f3239A.f3096q.f3076v.getClass();
                        i10++;
                    } while (i10 < i9);
                }
                g2.A().l0().f();
                C0190z c0190z = h4.f3081a;
                E.d dVarT3 = c0190z.t();
                int i11 = dVarT3.f;
                if (i11 > 0) {
                    Object[] objArr3 = dVarT3.f706d;
                    int i12 = 0;
                    do {
                        C0190z c0190z2 = (C0190z) objArr3[i12];
                        if (c0190z2.f3239A.f3096q.f3064j != c0190z2.r()) {
                            c0190z.E();
                            c0190z.v();
                            if (c0190z2.r() == Integer.MAX_VALUE) {
                                c0190z2.f3239A.f3096q.Y();
                            }
                        }
                        i12++;
                    } while (i12 < i11);
                }
                E.d dVarT4 = c0190z.t();
                int i13 = dVarT4.f;
                if (i13 > 0) {
                    Object[] objArr4 = dVarT4.f706d;
                    int i14 = 0;
                    do {
                        p024j0.A a3 = ((C0190z) objArr4[i14]).f3239A.f3096q.f3076v;
                        a3.getClass();
                        a3.f3024c = false;
                        i14++;
                    } while (i14 < i13);
                }
                return p025j1.l.f3281a;
            case 11:
                p024j0.H h5 = (p024j0.H) this.f;
                h5.a().f(h5.f3098s);
                return p025j1.l.f3281a;
            case 12:
                p024j0.X x2 = ((p024j0.X) this.f).f3170q;
                if (x2 != null) {
                    x2.I0();
                }
                return p025j1.l.f3281a;
            case 13:
                V.F f2 = p024j0.X.f3157H;
                ((v1.c) this.f).j(f2);
                f2.f1718x = f2.f1712r.b(f2.f1715u, f2.f1717w, f2.f1716v);
                return p025j1.l.f3281a;
            case 14:
                ((p027k0.Y) this.f).f3459b = null;
                return p025j1.l.f3281a;
            case 15:
                ((C0281z) this.f).f4084x.d();
                return Boolean.TRUE;
            case 16:
                p033n.L l2 = (p033n.L) this.f;
                O.n nVarE = l2.f1546d;
                E.d dVar2 = null;
                while (true) {
                    T.i iVar = T.i.f1647j;
                    if (nVarE == null) {
                        O.n nVar = l2.f1546d;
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
                            O.n nVarE2 = (O.n) dVar3.m(dVar3.f - 1);
                            if ((nVarE2.f1548g & 1024) == 0) {
                                p000a.a.d(dVar3, nVarE2);
                            } else {
                                while (true) {
                                    if (nVarE2 == null) {
                                        continue;
                                    } else if ((nVarE2.f & 1024) != 0) {
                                        E.d dVar4 = null;
                                        while (true) {
                                            if (nVarE2 == null) {
                                                continue;
                                            } else if (nVarE2 instanceof T.s) {
                                                T.s sVar = (T.s) nVarE2;
                                                zB = sVar.v0().f1649a ? T.d.B(sVar) : T.d.i(sVar, 7, iVar);
                                            } else {
                                                if ((nVarE2.f & 1024) != 0 && (nVarE2 instanceof AbstractC0174i)) {
                                                    int i15 = 0;
                                                    for (O.n nVar3 = ((AbstractC0174i) nVarE2).f3207r; nVar3 != null; nVar3 = nVar3.f1550i) {
                                                        if ((nVar3.f & 1024) != 0) {
                                                            i15++;
                                                            if (i15 == 1) {
                                                                nVarE2 = nVar3;
                                                            } else {
                                                                if (dVar4 == null) {
                                                                    dVar4 = new E.d(new O.n[16]);
                                                                }
                                                                if (nVarE2 != null) {
                                                                    dVar4.b(nVarE2);
                                                                    nVarE2 = null;
                                                                }
                                                                dVar4.b(nVar3);
                                                            }
                                                        }
                                                    }
                                                    if (i15 == 1) {
                                                    }
                                                }
                                                nVarE2 = p000a.a.e(dVar4);
                                            }
                                        }
                                    } else {
                                        nVarE2 = nVarE2.f1550i;
                                    }
                                }
                            }
                        }
                        return Boolean.valueOf(z4);
                    }
                    if (nVarE instanceof T.s) {
                        T.s sVar2 = (T.s) nVarE;
                        zB = sVar2.v0().f1649a ? T.d.B(sVar2) : T.d.i(sVar2, 7, iVar);
                    } else {
                        if ((nVarE.f & 1024) != 0 && (nVarE instanceof AbstractC0174i)) {
                            int i16 = 0;
                            for (O.n nVar4 = ((AbstractC0174i) nVarE).f3207r; nVar4 != null; nVar4 = nVar4.f1550i) {
                                if ((nVar4.f & 1024) != 0) {
                                    i16++;
                                    if (i16 == 1) {
                                        nVarE = nVar4;
                                    } else {
                                        if (dVar2 == null) {
                                            dVar2 = new E.d(new O.n[16]);
                                        }
                                        if (nVarE != null) {
                                            dVar2.b(nVarE);
                                            nVarE = null;
                                        }
                                        dVar2.b(nVar4);
                                    }
                                }
                            }
                            if (i16 == 1) {
                            }
                        }
                        nVarE = p000a.a.e(dVar2);
                    }
                }
                z4 = zB;
                return Boolean.valueOf(z4);
            case 17:
                p046t.a aVar = (p046t.a) this.f;
                aVar.f4880L.j(Boolean.valueOf(!aVar.f4879K));
                return p025j1.l.f3281a;
            case 18:
                AtomicLong atomicLong = ((p054x.d0) ((p054x.b0) this.f)).f5280d;
                long andIncrement = atomicLong.getAndIncrement();
                while (andIncrement == 0) {
                    andIncrement = atomicLong.getAndIncrement();
                }
                return Long.valueOf(andIncrement);
            case 19:
                ((p036o.o) this.f).f4146a.setValue(p036o.l.f4144a);
                return p025j1.l.f3281a;
            case 20:
                p052w.n nVar5 = (p052w.n) this.f;
                nVar5.f5113G = null;
                p004b0.c.H(nVar5);
                p000a.a.y(nVar5);
                p000a.a.x(nVar5);
                return Boolean.TRUE;
            case 21:
                p052w.q qVar = (p052w.q) this.f;
                qVar.f5130B = null;
                p004b0.c.H(qVar);
                p000a.a.y(qVar);
                p000a.a.x(qVar);
                return Boolean.TRUE;
            case 22:
                C0254m c0254m = p054x.P.f5220a;
                return new U.c(((U.c) ((X0) this.f).getValue()).f1681a);
            case 23:
                C0354a c0354a = (C0354a) this.f;
                c0354a.f5408m.setValue(Boolean.valueOf(!((Boolean) c0354a.f5408m.getValue()).booleanValue()));
                return p025j1.l.f3281a;
            case 24:
                p000a.a.x((C0355b) this.f);
                return p025j1.l.f3281a;
            case 25:
                return (p056y.h) ((InterfaceC0017i0) this.f).getValue();
            case 26:
                Object systemService = ((p057y0.c) this.f).f5492a.getContext().getSystemService("input_method");
                w1.i.c(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                return (InputMethodManager) systemService;
            default:
                return new BaseInputConnection(((p057y0.c) this.f).f5492a, false);
        }
        while (true) {
            M.w wVar2 = (M.w) this.f;
            E.d dVar5 = wVar2.f;
            synchronized (dVar5) {
                try {
                    if (wVar2.f1447c) {
                        dVar = dVar5;
                        z2 = z4;
                    } else {
                        wVar2.f1447c = z5;
                        try {
                            E.d dVar6 = wVar2.f;
                            int i17 = dVar6.f;
                            if (i17 > 0) {
                                try {
                                    Object[] objArr5 = dVar6.f706d;
                                    ?? r10 = z4;
                                    while (true) {
                                        try {
                                            M.v vVar = (M.v) objArr5[r10];
                                            try {
                                                p023j.D d2 = vVar.f1439g;
                                                Object[] objArr6 = d2.f2939b;
                                                long[] jArr = d2.f2938a;
                                                int length = jArr.length - i3;
                                                if (length >= 0) {
                                                    ?? r2 = z4;
                                                    wVar = wVar2;
                                                    while (true) {
                                                        try {
                                                            long j2 = jArr[r2];
                                                            dVar = dVar5;
                                                            if ((((~j2) << c2) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                                                                int i18 = 8;
                                                                int i19 = 8 - ((~(r2 - length)) >>> 31);
                                                                int i20 = 0;
                                                                while (i20 < i19) {
                                                                    if ((j2 & 255) < 128) {
                                                                        try {
                                                                            vVar.f1434a.j(objArr6[(r2 << 3) + i20]);
                                                                            i2 = 8;
                                                                        } catch (Throwable th2) {
                                                                            th = th2;
                                                                            wVar2 = wVar;
                                                                            wVar2.f1447c = false;
                                                                            throw th;
                                                                        }
                                                                    } else {
                                                                        i2 = i18;
                                                                    }
                                                                    j2 >>= i2;
                                                                    i20++;
                                                                    i18 = i2;
                                                                }
                                                                int i21 = i18;
                                                                r7 = 1;
                                                                r7 = 1;
                                                                if (i19 == i21) {
                                                                }
                                                            } else {
                                                                r7 = 1;
                                                            }
                                                            if (r2 != length) {
                                                                int i22 = r2 + (r7 == true ? 1 : 0);
                                                                boolean z7 = r7 == true ? 1 : 0;
                                                                dVar5 = dVar;
                                                                c2 = 7;
                                                                r2 = i22;
                                                            }
                                                        } catch (Throwable th3) {
                                                            th = th3;
                                                            dVar = dVar5;
                                                            wVar2 = wVar;
                                                            wVar2.f1447c = false;
                                                            throw th;
                                                        }
                                                    }
                                                } else {
                                                    wVar = wVar2;
                                                    dVar = dVar5;
                                                    r7 = z5;
                                                }
                                                d2.b();
                                                int i23 = r10 + r7;
                                                wVar2 = wVar;
                                                if (i23 >= i17) {
                                                    z3 = false;
                                                } else {
                                                    dVar5 = dVar;
                                                    i3 = 2;
                                                    c2 = 7;
                                                    z4 = false;
                                                    z5 = true;
                                                    r10 = i23;
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                wVar = wVar2;
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            dVar = dVar5;
                                            wVar2.f1447c = false;
                                            throw th;
                                        }
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    wVar = wVar2;
                                }
                            } else {
                                dVar = dVar5;
                                z3 = z4;
                            }
                            try {
                                wVar2.f1447c = z3;
                                z2 = false;
                            } catch (Throwable th7) {
                                th = th7;
                                throw th;
                            }
                        } catch (Throwable th8) {
                            th = th8;
                        }
                    }
                    if (!M.w.a((M.w) this.f)) {
                        return p025j1.l.f3281a;
                    }
                    z4 = z2;
                    i3 = 2;
                    c2 = 7;
                    z5 = true;
                } catch (Throwable th9) {
                    th = th9;
                    dVar = dVar5;
                }
            }
        }
    }
}
