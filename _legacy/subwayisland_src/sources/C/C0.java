package C;

import F1.AbstractC0077y;
import F1.C0059f;
import F1.C0072t;
import com.subwayisland.XposedInit;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import p027k0.AbstractC0191a;
import p027k0.C0234w;
import p054x.C0341m;

/* JADX INFO: loaded from: classes.dex */
public final class C0 extends w1.j implements v1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f276e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0(int i2, Object obj) {
        super(2);
        this.f276e = i2;
        this.f = obj;
    }

    /* JADX WARN: Code duplicated, block: B:83:0x01ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x0202  */
    /* JADX WARN: Code duplicated, block: B:88:0x0208  */
    /* JADX WARN: Instruction removed from duplicated block: B:88:0x0208, please report this as an issue */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v32, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r2v37, types: [java.lang.Object, v1.f, w1.j] */
    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2;
        int i3;
        Collection collectionN0;
        long j2 = 255;
        long j3 = -9187201950435737472L;
        char c2 = 7;
        Object objT = null;
        int i4 = 1;
        switch (this.f276e) {
            case 0:
                Set set = (Set) obj;
                G0 g0 = (G0) this.f;
                synchronized (g0.f308b) {
                    try {
                        if (((EnumC0048y0) g0.f323r.getValue()).compareTo(EnumC0048y0.f587h) >= 0) {
                            p023j.D d2 = g0.f312g;
                            if (set instanceof E.f) {
                                p023j.D d3 = ((E.f) set).f717d;
                                Object[] objArr = d3.f2939b;
                                long[] jArr = d3.f2938a;
                                int length = jArr.length - 2;
                                if (length >= 0) {
                                    int i5 = 0;
                                    while (true) {
                                        long j4 = jArr[i5];
                                        if ((((~j4) << c2) & j4 & j3) != j3) {
                                            int i6 = 8 - ((~(i5 - length)) >>> 31);
                                            for (int i7 = 0; i7 < i6; i7++) {
                                                if ((j4 & 255) < 128) {
                                                    Object obj3 = objArr[(i5 << 3) + i7];
                                                    if (!(obj3 instanceof M.A) || ((M.A) obj3).e(1)) {
                                                        d2.a(obj3);
                                                    }
                                                }
                                                j4 >>= 8;
                                            }
                                            i2 = 1;
                                            if (i6 == 8) {
                                            }
                                        } else {
                                            i2 = 1;
                                        }
                                        if (i5 != length) {
                                            i5 += i2;
                                            j3 = -9187201950435737472L;
                                            c2 = 7;
                                        }
                                    }
                                }
                            } else {
                                for (Object obj4 : set) {
                                    if (!(obj4 instanceof M.A) || ((M.A) obj4).e(1)) {
                                        d2.a(obj4);
                                    }
                                }
                            }
                            objT = g0.t();
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                    break;
                }
                if (objT != null) {
                    ((C0059f) objT).e(p025j1.l.f3281a);
                }
                return p025j1.l.f3281a;
            case 1:
                Set set2 = (Set) obj;
                if (set2 instanceof E.f) {
                    p023j.D d4 = ((E.f) set2).f717d;
                    Object[] objArr2 = d4.f2939b;
                    long[] jArr2 = d4.f2938a;
                    int length2 = jArr2.length - 2;
                    if (length2 >= 0) {
                        int i8 = 0;
                        while (true) {
                            long j5 = jArr2[i8];
                            if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                int i9 = 8 - ((~(i8 - length2)) >>> 31);
                                int i10 = 0;
                                while (true) {
                                    if (i10 < i9) {
                                        if ((j5 & j2) < 128) {
                                            Object obj5 = objArr2[(i8 << 3) + i10];
                                            if (!(obj5 instanceof M.A) || ((M.A) obj5).e(4)) {
                                            }
                                        }
                                        j5 >>= 8;
                                        i10++;
                                        j2 = 255;
                                    } else {
                                        i3 = 1;
                                        if (i9 == 8) {
                                        }
                                    }
                                }
                            } else {
                                i3 = 1;
                            }
                            if (i8 != length2) {
                                i8 += i3;
                                j2 = 255;
                            }
                        }
                        ((H1.b) this.f).x(set2);
                    }
                } else {
                    Set set3 = set2;
                    if (!(set3 instanceof Collection) || !set3.isEmpty()) {
                        for (Object obj6 : set3) {
                            if (!(obj6 instanceof M.A) || ((M.A) obj6).e(4)) {
                                ((H1.b) this.f).x(set2);
                            }
                        }
                    }
                }
                return p025j1.l.f3281a;
            case 2:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
                    rVar.L();
                } else {
                    D d5 = I0.o.f1074a;
                    ((v1.e) ((InterfaceC0017i0) this.f).getValue()).g(rVar, 0);
                }
                return p025j1.l.f3281a;
            case 3:
                int iIntValue = ((Number) obj).intValue();
                p035n1.g gVar = (p035n1.g) obj2;
                p035n1.h key = gVar.getKey();
                p035n1.g gVarK = ((J1.t) this.f).f1272h.k(key);
                if (key != C0072t.f843e) {
                    return Integer.valueOf(gVar != gVarK ? Integer.MIN_VALUE : iIntValue + 1);
                }
                F1.V v2 = (F1.V) gVarK;
                for (F1.V parent = (F1.V) gVar; parent != null; parent = parent.getParent()) {
                    if (parent == v2 || !(parent instanceof K1.r)) {
                        objT = parent;
                        if (objT == v2) {
                            if (v2 != null) {
                                iIntValue++;
                            }
                            return Integer.valueOf(iIntValue);
                        }
                        throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + objT + ", expected child of " + v2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
                    }
                }
                if (objT == v2) {
                    if (v2 != null) {
                        iIntValue++;
                    }
                    return Integer.valueOf(iIntValue);
                }
                throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + objT + ", expected child of " + v2 + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use 'channelFlow' builder instead of 'flow'").toString());
            case 4:
                Collection collection = (Set) obj;
                while (true) {
                    M.w wVar = (M.w) this.f;
                    AtomicReference atomicReference = wVar.f1446b;
                    Object obj7 = atomicReference.get();
                    if (obj7 == null) {
                        collectionN0 = collection;
                    } else if (obj7 instanceof Set) {
                        collectionN0 = p028k1.m.Y(obj7, collection);
                    } else {
                        if (!(obj7 instanceof List)) {
                            C0006d.t("Unexpected notification");
                            throw null;
                        }
                        collectionN0 = p028k1.l.n0((Collection) obj7, p004b0.c.L(collection));
                    }
                    do {
                        if (atomicReference.compareAndSet(obj7, collectionN0)) {
                            if (M.w.a(wVar)) {
                                wVar.f1445a.j(new C0034r0(6, wVar));
                            }
                            return p025j1.l.f3281a;
                        }
                    } while (atomicReference.get() == obj7);
                }
                break;
            case 5:
                O.o oVar = (O.o) obj;
                O.o oVarC = (O.m) obj2;
                if (oVarC instanceof O.j) {
                    ?? r2 = ((O.j) oVarC).f1543c;
                    w1.w.d(3, r2);
                    O.l lVar = O.l.f1545a;
                    r rVar2 = (r) this.f;
                    oVarC = O.a.c(rVar2, (O.o) r2.f(lVar, rVar2, 0));
                }
                return oVar.d(oVarC);
            case 6:
                V.o oVar2 = (V.o) obj;
                Y.c cVar = (Y.c) obj2;
                p024j0.X x2 = (p024j0.X) this.f;
                if (x2.f3168o.B()) {
                    p024j0.f0 snapshotObserver = ((C0234w) p024j0.C.a(x2.f3168o)).getSnapshotObserver();
                    V.F f = p024j0.X.f3157H;
                    snapshotObserver.a(x2, p024j0.I.f3100g, new p024j0.D(x2, oVar2, cVar, i4));
                    x2.f3166F = false;
                } else {
                    x2.f3166F = true;
                }
                return p025j1.l.f3281a;
            case 7:
                r rVar3 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.y()) {
                    rVar3.L();
                } else {
                    ((AbstractC0191a) this.f).a(0, rVar3);
                }
                return p025j1.l.f3281a;
            case XposedInit.$stable /* 8 */:
                float fFloatValue = ((Number) obj).floatValue();
                float fFloatValue2 = ((Number) obj2).floatValue();
                p038p.i0 i0Var = (p038p.i0) this.f;
                AbstractC0077y.o(i0Var.k0(), null, 0, new p038p.g0(i0Var, fFloatValue, fFloatValue2, null), 3);
                return Boolean.TRUE;
            case 9:
                return new E0.g(((O.c) this.f).a(0L, ((E0.i) obj).f731a, (E0.j) obj2));
            case 10:
                long jLongValue = ((Number) obj2).longValue();
                if (p054x.e0.a((p054x.b0) this.f, jLongValue)) {
                    return Long.valueOf(jLongValue);
                }
                return null;
            case 11:
                ((p050v.q) this.f).d(((U.c) obj2).f1681a);
                return p025j1.l.f3281a;
            default:
                p018h0.j jVarC = ((C0341m) obj).c();
                p018h0.j jVarC2 = ((C0341m) obj2).c();
                p018h0.j jVar = (p018h0.j) this.f;
                long jH = jVarC != null ? jVar.h(jVarC, 0L) : 0L;
                long jH2 = jVarC2 != null ? jVar.h(jVarC2, 0L) : 0L;
                return Integer.valueOf(U.c.e(jH) == U.c.e(jH2) ? p032m1.b.f(Float.valueOf(U.c.d(jH)), Float.valueOf(U.c.d(jH2))) : p032m1.b.f(Float.valueOf(U.c.e(jH)), Float.valueOf(U.c.e(jH2))));
        }
    }
}
