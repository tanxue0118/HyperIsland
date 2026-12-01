package C;

import F1.C0068o;
import android.view.KeyEvent;
import com.subwayisland.XposedInit;
import p024j0.AbstractC0174i;
import p024j0.C0190z;
import p027k0.C0202f0;
import p027k0.C0234w;
import p054x.C0344p;

/* JADX INFO: loaded from: classes.dex */
public final class A0 extends w1.j implements v1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f268e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f269g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ A0(Object obj, int i2, Object obj2) {
        super(0);
        this.f268e = i2;
        this.f = obj;
        this.f269g = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:151:0x02f7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:152:0x02f9 A[LOOP:3: B:142:0x02c0->B:152:0x02f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:173:0x02fc A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v19 */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v3, types: [O.n] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6, types: [O.n] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v2 */
    /* JADX WARN: Type inference failed for: r3v28 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v3 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v4, types: [E.d] */
    /* JADX WARN: Type inference failed for: r3v5 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [E.d] */
    /* JADX WARN: Type inference failed for: r4v14 */
    @Override // v1.a
    public final Object d() {
        p018h0.u placementScope;
        p041q0.l lVar;
        C0190z c0190z;
        long jQ;
        switch (this.f268e) {
            case 0:
                p023j.D d2 = (p023j.D) this.f;
                Object[] objArr = d2.f2939b;
                long[] jArr = d2.f2938a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i2 = 0;
                    while (true) {
                        long j2 = jArr[i2];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                            int i3 = 8 - ((~(i2 - length)) >>> 31);
                            for (int i4 = 0; i4 < i3; i4++) {
                                if ((255 & j2) < 128) {
                                    ((C0045x) this.f269g).u(objArr[(i2 << 3) + i4]);
                                }
                                j2 >>= 8;
                            }
                            if (i3 == 8) {
                                if (i2 != length) {
                                    i2++;
                                }
                            }
                        } else if (i2 != length) {
                            i2++;
                        }
                    }
                }
                return p025j1.l.f3281a;
            case 1:
                ((S.b) this.f).f1610s.j((S.c) this.f269g);
                return p025j1.l.f3281a;
            case 2:
                ((w1.t) this.f).f5165d = ((T.s) this.f269g).v0();
                return p025j1.l.f3281a;
            case 3:
                C0043w c0043w = ((C0190z) this.f).f3271z;
                if ((((O.n) c0043w.f).f1548g & 8) != 0) {
                    for (O.n nVar = (p024j0.l0) c0043w.f551e; nVar != null; nVar = nVar.f1549h) {
                        if ((nVar.f & 8) != 0) {
                            ?? E2 = nVar;
                            ?? dVar = 0;
                            while (E2 != 0) {
                                if (E2 instanceof p024j0.k0) {
                                    p024j0.k0 k0Var = (p024j0.k0) E2;
                                    boolean zQ = k0Var.q();
                                    w1.t tVar = (w1.t) this.f269g;
                                    if (zQ) {
                                        p041q0.h hVar = new p041q0.h();
                                        tVar.f5165d = hVar;
                                        hVar.f = true;
                                    }
                                    if (k0Var.w()) {
                                        ((p041q0.h) tVar.f5165d).f4543e = true;
                                    }
                                    k0Var.U((p041q0.h) tVar.f5165d);
                                } else if ((E2.f & 8) != 0 && (E2 instanceof AbstractC0174i)) {
                                    O.n nVar2 = ((AbstractC0174i) E2).f3207r;
                                    int i5 = 0;
                                    while (nVar2 != null) {
                                        if ((nVar2.f & 8) != 0) {
                                            i5++;
                                            if (i5 == 1) {
                                                E2 = E2;
                                                dVar = dVar;
                                                dVar = dVar;
                                                E2 = nVar2;
                                            } else {
                                                if (dVar == 0) {
                                                    dVar = new E.d(new O.n[16]);
                                                }
                                                if (E2 != 0) {
                                                    dVar.b(E2);
                                                    E2 = 0;
                                                }
                                                dVar.b(nVar2);
                                            }
                                        } else {
                                            E2 = E2;
                                            dVar = dVar;
                                        }
                                        nVar2 = nVar2.f1550i;
                                        E2 = E2;
                                        dVar = dVar;
                                    }
                                    if (i5 == 1) {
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
                }
                return p025j1.l.f3281a;
            case 4:
                p024j0.H h2 = (p024j0.H) this.f;
                p024j0.X x2 = h2.a().f3170q;
                if (x2 == null || (placementScope = x2.f3116l) == null) {
                    placementScope = ((C0234w) p024j0.C.a(h2.f3081a)).getPlacementScope();
                }
                p024j0.G g2 = (p024j0.G) this.f269g;
                v1.c cVar = g2.f3057C;
                if (cVar == null) {
                    p024j0.X xA = h2.a();
                    long j3 = g2.f3058D;
                    float f = g2.f3059E;
                    placementScope.getClass();
                    p018h0.u.a(placementScope, xA);
                    xA.R(E0.g.b(j3, xA.f2763h), f, null);
                } else {
                    p024j0.X xA2 = h2.a();
                    long j4 = g2.f3058D;
                    float f2 = g2.f3059E;
                    placementScope.getClass();
                    p018h0.u.a(placementScope, xA2);
                    xA2.R(E0.g.b(j4, xA2.f2763h), f2, cVar);
                }
                return p025j1.l.f3281a;
            case 5:
                v1.c cVarD = ((p024j0.h0) this.f).f3204d.d();
                if (cVarD != null) {
                    p024j0.K k2 = (p024j0.K) this.f269g;
                    k2.getClass();
                    cVarD.j(new p024j0.J(k2));
                }
                return p025j1.l.f3281a;
            case 6:
                return Boolean.valueOf(super/*android.view.ViewGroup*/.dispatchKeyEvent((KeyEvent) this.f269g));
            case 7:
                C0234w c0234w = (C0234w) this.f;
                C0202f0 androidViewsHandler$ui_release = c0234w.getAndroidViewsHandler$ui_release();
                H0.t tVar2 = (H0.t) this.f269g;
                androidViewsHandler$ui_release.removeViewInLayout(tVar2);
                w1.w.c(c0234w.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder()).remove(c0234w.getAndroidViewsHandler$ui_release().getHolderToLayoutNode().remove(tVar2));
                tVar2.setImportantForAccessibility(0);
                return p025j1.l.f3281a;
            case XposedInit.$stable /* 8 */:
                p027k0.B0 b2 = (p027k0.B0) this.f;
                p041q0.f fVar = b2.f3302h;
                p041q0.f fVar2 = b2.f3303i;
                Float f3 = b2.f;
                Float f4 = b2.f3301g;
                float fFloatValue = (fVar == null || f3 == null) ? 0.0f : ((Number) fVar.f4515a.d()).floatValue() - f3.floatValue();
                float fFloatValue2 = (fVar2 == null || f4 == null) ? 0.0f : ((Number) fVar2.f4515a.d()).floatValue() - f4.floatValue();
                if (fFloatValue != 0.0f || fFloatValue2 != 0.0f) {
                    int i6 = b2.f3299d;
                    p027k0.J j5 = (p027k0.J) this.f269g;
                    int iX = j5.x(i6);
                    p027k0.D0 d1 = (p027k0.D0) j5.m().e(j5.f3354n);
                    if (d1 != null) {
                        try {
                            S0.j jVar = j5.f3355o;
                            if (jVar != null) {
                                jVar.f1628a.setBoundsInScreen(j5.d(d1));
                            }
                            break;
                        } catch (IllegalStateException unused) {
                        }
                    }
                    j5.f3345d.invalidate();
                    p027k0.D0 d3 = (p027k0.D0) j5.m().e(iX);
                    if (d3 != null && (lVar = d3.f3310a) != null && (c0190z = lVar.f4549c) != null) {
                        if (fVar != null) {
                            j5.f3357q.h(iX, fVar);
                        }
                        if (fVar2 != null) {
                            j5.f3358r.h(iX, fVar2);
                        }
                        j5.t(c0190z);
                    }
                }
                if (fVar != null) {
                    b2.f = (Float) fVar.f4515a.d();
                }
                if (fVar2 != null) {
                    b2.f3301g = (Float) fVar2.f4515a.d();
                }
                return p025j1.l.f3281a;
            case 9:
                ((w1.t) this.f).f5165d = p028k1.w.u((p033n.M) this.f269g, p018h0.t.f2758a);
                return p025j1.l.f3281a;
            case 10:
                U.d dVar2 = (U.d) this.f;
                if (dVar2 != null) {
                    return dVar2;
                }
                p024j0.X x3 = (p024j0.X) this.f269g;
                if (!x3.C0().f1557p) {
                    x3 = null;
                }
                if (x3 != null) {
                    return p004b0.c.e(0L, p028k1.w.Q(x3.f));
                }
                return null;
            default:
                long j6 = ((E0.i) ((InterfaceC0017i0) this.f269g).getValue()).f731a;
                p054x.W w2 = (p054x.W) this.f;
                C0344p c0344pE = w2.e();
                long j7 = 9205357640488583168L;
                if (c0344pE != null) {
                    p050v.e eVarC = w2.c();
                    int i7 = eVarC == null ? -1 : p054x.X.f5252a[eVarC.ordinal()];
                    if (i7 != -1) {
                        if (i7 == 1) {
                            jQ = p054x.Y.q(w2, j6, c0344pE.f5330a);
                        } else {
                            if (i7 != 2) {
                                if (i7 != 3) {
                                    throw new C0068o();
                                }
                                throw new IllegalStateException("SelectionContainer does not support cursor");
                            }
                            jQ = p054x.Y.q(w2, j6, c0344pE.f5331b);
                        }
                        j7 = jQ;
                    }
                }
                return new U.c(j7);
        }
    }
}
