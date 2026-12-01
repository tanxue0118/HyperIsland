package C;

import D.C0051a;
import F1.AbstractC0077y;
import F1.C0072t;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: renamed from: C.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0006d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0019j0 f450a = new C0019j0("provider");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final C0019j0 f451b = new C0019j0("provider");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0019j0 f452c = new C0019j0("compositionLocalMap");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0019j0 f453d = new C0019j0("providers");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final C0019j0 f454e = new C0019j0("reference");
    public static final C0035s f = new C0035s(0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object f455g = new Object();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final O f456h = new O();

    public static final InterfaceC0007d0 A(p035n1.i iVar) {
        InterfaceC0007d0 interfaceC0007d0 = (InterfaceC0007d0) iVar.k(C0005c0.f445e);
        if (interfaceC0007d0 != null) {
            return interfaceC0007d0;
        }
        throw new IllegalStateException("A MonotonicFrameClock is not available in this CoroutineContext. Callers should supply an appropriate MonotonicFrameClock using withContext.");
    }

    public static final void B(r rVar, v1.e eVar) {
        w1.i.c(eVar, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        w1.w.d(2, eVar);
        eVar.g(rVar, 1);
    }

    public static List C(O0 o2, int i2, O0 o3, boolean z2, boolean z3, boolean z4) {
        List list;
        boolean zA;
        int i3;
        int iQ = o2.q(i2);
        int i4 = i2 + iQ;
        int iF = o2.f(o2.f373b, o2.p(i2));
        int iF2 = o2.f(o2.f373b, o2.p(i4));
        int i5 = iF2 - iF;
        boolean z5 = i2 >= 0 && (o2.f373b[(o2.p(i2) * 5) + 1] & 201326592) != 0;
        o3.r(iQ);
        o3.s(i5, o3.f390t);
        if (o2.f377g < i4) {
            o2.u(i4);
        }
        if (o2.f381k < iF2) {
            o2.v(iF2, i4);
        }
        int[] iArr = o3.f373b;
        int i6 = o3.f390t;
        int i7 = i6 * 5;
        p028k1.k.a0(o2.f373b, iArr, i7, i2 * 5, i4 * 5);
        Object[] objArr = o3.f374c;
        int i8 = o3.f379i;
        p028k1.k.b0(o2.f374c, objArr, i8, iF, iF2);
        int i9 = o3.f392v;
        iArr[i7 + 2] = i9;
        int i10 = i6 - i2;
        int i11 = i6 + iQ;
        int iF3 = i8 - o3.f(iArr, i6);
        int i12 = o3.f383m;
        int i13 = o3.f382l;
        int length = objArr.length;
        boolean z6 = z5;
        int i14 = i12;
        int i15 = i6;
        while (i15 < i11) {
            if (i15 != i6) {
                int i16 = (i15 * 5) + 2;
                iArr[i16] = iArr[i16] + i10;
            }
            int i17 = i11;
            iArr[(i15 * 5) + 4] = O0.h(o3.f(iArr, i15) + iF3, i14 < i15 ? 0 : o3.f381k, i13, length);
            if (i15 == i14) {
                i14++;
            }
            i15++;
            i6 = i6;
            i11 = i17;
        }
        int i18 = i6;
        int i19 = i11;
        o3.f383m = i14;
        int iL = l(o2.f375d, i2, o2.n());
        int iL2 = l(o2.f375d, i4, o2.n());
        if (iL < iL2) {
            ArrayList arrayList = o2.f375d;
            ArrayList arrayList2 = new ArrayList(iL2 - iL);
            for (int i20 = iL; i20 < iL2; i20++) {
                C0004c c0004c = (C0004c) arrayList.get(i20);
                c0004c.f444a += i10;
                arrayList2.add(c0004c);
            }
            o3.f375d.addAll(l(o3.f375d, o3.f390t, o3.n()), arrayList2);
            arrayList.subList(iL, iL2).clear();
            list = arrayList2;
        } else {
            list = p028k1.t.f3712d;
        }
        if (!list.isEmpty()) {
            HashMap map = o2.f376e;
            HashMap map2 = o3.f376e;
            if (map != null && map2 != null) {
                int size = list.size();
                for (int i21 = 0; i21 < size; i21++) {
                }
            }
        }
        int i22 = o3.f392v;
        o3.F(i9);
        int iW = o2.w(o2.f373b, i2);
        if (!z4) {
            i3 = 1;
            zA = false;
        } else if (z2) {
            boolean z7 = iW >= 0;
            if (z7) {
                o2.G();
                o2.a(iW - o2.f390t);
                o2.G();
            }
            o2.a(i2 - o2.f390t);
            boolean z8 = o2.z();
            if (z7) {
                o2.C();
                o2.i();
                o2.C();
                o2.i();
            }
            zA = z8;
            i3 = 1;
        } else {
            zA = o2.A(i2, iQ);
            i3 = 1;
            o2.B(iF, i5, i2 - 1);
        }
        if (zA) {
            s("Unexpectedly removed anchors");
            throw null;
        }
        o3.f385o += k(iArr, i18) ? i3 : m(iArr, i18);
        if (z3) {
            o3.f390t = i19;
            o3.f379i = i8 + i5;
        }
        if (z6) {
            o3.K(i9);
        }
        return list;
    }

    public static final M.t D() {
        M.t tVar = new M.t();
        G.i iVar = G.i.f874e;
        M.r rVar = new M.r(iVar);
        if (M.p.f1418a.e() != null) {
            M.r rVar2 = new M.r(iVar);
            rVar2.f1365a = 1;
            rVar.f1366b = rVar2;
        }
        tVar.f1432d = rVar;
        return tVar;
    }

    public static final C0029o0 E(Object obj, S0 s2) {
        int i2 = AbstractC0002b.f442b;
        return new C0029o0(obj, s2);
    }

    public static final Object F(InterfaceC0038t0 interfaceC0038t0, AbstractC0040u0 abstractC0040u0) {
        w1.i.c(abstractC0040u0, "null cannot be cast to non-null type androidx.compose.runtime.CompositionLocal<kotlin.Any?>");
        K.d dVar = (K.d) interfaceC0038t0;
        Object objB = dVar.get(abstractC0040u0);
        if (objB == null) {
            objB = abstractC0040u0.b();
        }
        return ((a1) objB).a(dVar);
    }

    public static final C0030p G(r rVar) {
        rVar.O(206, f454e);
        if (rVar.f506M) {
            O0 o2 = rVar.f499F;
            int i2 = o2.f392v;
            int iP = o2.p(i2);
            int[] iArr = o2.f373b;
            int i3 = (iP * 5) + 1;
            int i4 = iArr[i3];
            if ((i4 & 134217728) == 0) {
                iArr[i3] = i4 | 134217728;
                if (!f(iArr, iP)) {
                    o2.K(o2.w(o2.f373b, i2));
                }
            }
        }
        Object objA = rVar.A();
        C0028o c0028o = objA instanceof C0028o ? (C0028o) objA : null;
        if (c0028o == null) {
            c0028o = new C0028o(new C0030p(rVar, rVar.f507N, rVar.f522p, rVar.f532z, rVar.f513g.f572s));
            rVar.Z(c0028o);
        }
        InterfaceC0038t0 interfaceC0038t0M = rVar.m();
        C0030p c0030p = c0028o.f477d;
        c0030p.f.setValue(interfaceC0038t0M);
        rVar.q(false);
        return c0030p;
    }

    public static final InterfaceC0017i0 H(Object obj, r rVar) {
        Object objH = rVar.H();
        if (objH == C0024m.f475a) {
            objH = E(obj, C0005c0.f448i);
            rVar.Y(objH);
        }
        InterfaceC0017i0 interfaceC0017i0 = (InterfaceC0017i0) objH;
        interfaceC0017i0.setValue(obj);
        return interfaceC0017i0;
    }

    public static final void I(O0 o2, C0043w c0043w) {
        int iO;
        int[] iArr = o2.f373b;
        int i2 = o2.f390t;
        int iF = o2.f(iArr, o2.p(o2.q(i2) + i2));
        for (int iF2 = o2.f(o2.f373b, o2.p(o2.f390t)); iF2 < iF; iF2++) {
            Object obj = o2.f374c[o2.g(iF2)];
            int iC = -1;
            if (obj instanceof InterfaceC0020k) {
                int iO2 = o2.o() - iF2;
                InterfaceC0020k interfaceC0020k = (InterfaceC0020k) obj;
                p023j.D d2 = (p023j.D) c0043w.f552g;
                if (d2 == null) {
                    int i3 = p023j.G.f2945a;
                    d2 = new p023j.D();
                    c0043w.f552g = d2;
                }
                d2.f2939b[d2.d(interfaceC0020k)] = interfaceC0020k;
                c0043w.h(interfaceC0020k, iO2, -1, -1);
            }
            if (obj instanceof I0) {
                int iO3 = o2.o() - iF2;
                I0 i4 = (I0) obj;
                C0004c c0004c = i4.f332b;
                if (c0004c == null || !c0004c.a()) {
                    iO = -1;
                } else {
                    iC = o2.c(c0004c);
                    iO = o2.o() - o2.f(o2.f373b, o2.p(o2.q(iC) + iC));
                }
                c0043w.h(i4.f331a, iO3, iC, iO);
            }
            if (obj instanceof C0046x0) {
                ((C0046x0) obj).d();
            }
        }
        o2.z();
    }

    public static final void J(boolean z2) {
        if (z2) {
            return;
        }
        s("Check failed");
        throw null;
    }

    public static final int K(ArrayList arrayList, int i2, int i3) {
        int size = arrayList.size() - 1;
        int i4 = 0;
        while (i4 <= size) {
            int i5 = (i4 + size) >>> 1;
            int i6 = ((C0004c) arrayList.get(i5)).f444a;
            if (i6 < 0) {
                i6 += i3;
            }
            int iF = w1.i.f(i6, i2);
            if (iF < 0) {
                i4 = i5 + 1;
            } else {
                if (iF <= 0) {
                    return i5;
                }
                size = i5 - 1;
            }
        }
        return -(i4 + 1);
    }

    public static final void L(r rVar, Object obj, v1.e eVar) {
        if (rVar.f506M || !w1.i.a(rVar.H(), obj)) {
            rVar.Y(obj);
            rVar.b(obj, eVar);
        }
    }

    public static final void M(String str) {
        throw new IllegalArgumentException(str);
    }

    public static final void N(String str) {
        throw new IllegalStateException(str);
    }

    public static final int O(int i2) {
        int i3 = 306783378 & i2;
        int i4 = 613566756 & i2;
        return (i2 & (-920350135)) | (i4 >> 1) | i3 | ((i3 << 1) & i4);
    }

    public static final K.d P(C0042v0[] c0042v0Arr, InterfaceC0038t0 interfaceC0038t0, InterfaceC0038t0 interfaceC0038t1) {
        K.c cVar = new K.c(K.d.f1294g);
        for (C0042v0 c0042v0 : c0042v0Arr) {
            AbstractC0040u0 abstractC0040u0 = c0042v0.f542a;
            if (c0042v0.f || !((K.d) interfaceC0038t0).containsKey(abstractC0040u0)) {
                cVar.put(abstractC0040u0, abstractC0040u0.c(c0042v0, (a1) ((K.d) interfaceC0038t1).get(abstractC0040u0)));
            }
        }
        return cVar.a();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:39:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:46:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:48:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void a(C0042v0 c0042v0, v1.e eVar, r rVar, int i2) {
        a1 a1Var;
        InterfaceC0038t0 dVar;
        boolean z2;
        InterfaceC0038t0 interfaceC0038t0;
        C0046x0 c0046x0S;
        rVar.R(-1350970552);
        InterfaceC0038t0 interfaceC0038t0M = rVar.m();
        rVar.O(201, f451b);
        Object objH = rVar.H();
        if (w1.i.a(objH, C0024m.f475a)) {
            a1Var = null;
        } else {
            w1.i.c(objH, "null cannot be cast to non-null type androidx.compose.runtime.ValueHolder<kotlin.Any?>");
            a1Var = (a1) objH;
        }
        AbstractC0040u0 abstractC0040u0 = c0042v0.f542a;
        Object objC = abstractC0040u0.c(c0042v0, a1Var);
        boolean zEquals = objC.equals(a1Var);
        if (!zEquals) {
            rVar.Y(objC);
        }
        if (!rVar.f506M) {
            L0 l0 = rVar.f497D;
            Object objB = l0.b(l0.f347b, l0.f351g);
            w1.i.c(objB, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0038t0 interfaceC0038t1 = (InterfaceC0038t0) objB;
            if (!(rVar.y() && zEquals) && (c0042v0.f || !((K.d) interfaceC0038t0M).containsKey(abstractC0040u0))) {
                K.d dVar2 = (K.d) interfaceC0038t0M;
                dVar2.getClass();
                H.m mVarU = dVar2.f887d.u(abstractC0040u0.hashCode(), 0, abstractC0040u0, objC);
                dVar = dVar2;
                if (mVarU != null) {
                    dVar = new K.d((H.n) mVarU.f903b, dVar2.f888e + mVarU.f902a);
                }
            } else {
                dVar = interfaceC0038t1;
            }
            if (interfaceC0038t1 != dVar) {
                z2 = true;
            }
            if (z2) {
                interfaceC0038t0 = dVar;
                if (!rVar.f506M) {
                    rVar.F(interfaceC0038t0);
                }
            }
            interfaceC0038t0 = dVar;
            boolean z3 = rVar.f528v;
            U u2 = rVar.f529w;
            u2.b(z3 ? 1 : 0);
            rVar.f528v = z2;
            rVar.f501H = interfaceC0038t0;
            rVar.M(202, f452c, 0, interfaceC0038t0);
            eVar.g(rVar, Integer.valueOf((i2 >> 3) & 14));
            rVar.q(false);
            rVar.q(false);
            rVar.f528v = u2.a() != 0;
            rVar.f501H = null;
            c0046x0S = rVar.s();
            if (c0046x0S != null) {
                c0046x0S.f578d = new C0047y(i2, 1, c0042v0, eVar);
            }
        }
        if (c0042v0.f || !((K.d) interfaceC0038t0M).containsKey(abstractC0040u0)) {
            dVar = interfaceC0038t0M;
            K.d dVar3 = (K.d) interfaceC0038t0M;
            dVar3.getClass();
            H.m mVarU2 = dVar3.f887d.u(abstractC0040u0.hashCode(), 0, abstractC0040u0, objC);
            dVar = dVar3;
            if (mVarU2 != null) {
                dVar = new K.d((H.n) mVarU2.f903b, dVar3.f888e + mVarU2.f902a);
            }
        }
        dVar = interfaceC0038t0M;
        rVar.f500G = true;
        z2 = false;
        interfaceC0038t0 = dVar;
        if (z2) {
            interfaceC0038t0 = dVar;
            if (!rVar.f506M) {
                rVar.F(interfaceC0038t0);
            }
        }
        interfaceC0038t0 = dVar;
        boolean z4 = rVar.f528v;
        U u3 = rVar.f529w;
        u3.b(z4 ? 1 : 0);
        rVar.f528v = z2;
        rVar.f501H = interfaceC0038t0;
        rVar.M(202, f452c, 0, interfaceC0038t0);
        eVar.g(rVar, Integer.valueOf((i2 >> 3) & 14));
        rVar.q(false);
        rVar.q(false);
        rVar.f528v = u3.a() != 0;
        rVar.f501H = null;
        c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0047y(i2, 1, c0042v0, eVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:20:0x009b  */
    /* JADX WARN: Code duplicated, block: B:23:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:25:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void b(C0042v0[] c0042v0Arr, K.a aVar, r rVar, int i2) {
        InterfaceC0038t0 interfaceC0038t0X;
        boolean z2;
        C0046x0 c0046x0S;
        rVar.R(-1390796515);
        InterfaceC0038t0 interfaceC0038t0M = rVar.m();
        rVar.O(201, f451b);
        if (!rVar.f506M) {
            L0 l0 = rVar.f497D;
            Object objG = l0.g(l0.f351g, 0);
            w1.i.c(objG, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0038t0 interfaceC0038t0 = (InterfaceC0038t0) objG;
            L0 l2 = rVar.f497D;
            Object objG2 = l2.g(l2.f351g, 1);
            w1.i.c(objG2, "null cannot be cast to non-null type androidx.compose.runtime.PersistentCompositionLocalMap");
            InterfaceC0038t0 interfaceC0038t1 = (InterfaceC0038t0) objG2;
            K.d dVarP = P(c0042v0Arr, interfaceC0038t0M, interfaceC0038t1);
            if (rVar.y() && interfaceC0038t1.equals(dVarP)) {
                rVar.f517k = rVar.f497D.l() + rVar.f517k;
                interfaceC0038t0X = interfaceC0038t0;
            } else {
                interfaceC0038t0X = rVar.X(interfaceC0038t0M, dVarP);
                z2 = !w1.i.a(interfaceC0038t0X, interfaceC0038t0);
            }
            if (z2 && !rVar.f506M) {
                rVar.F(interfaceC0038t0X);
            }
            boolean z3 = rVar.f528v;
            U u2 = rVar.f529w;
            u2.b(z3 ? 1 : 0);
            rVar.f528v = z2;
            rVar.f501H = interfaceC0038t0X;
            rVar.M(202, f452c, 0, interfaceC0038t0X);
            aVar.g(rVar, Integer.valueOf((i2 >> 3) & 14));
            rVar.q(false);
            rVar.q(false);
            rVar.f528v = u2.a() != 0;
            rVar.f501H = null;
            c0046x0S = rVar.s();
            if (c0046x0S != null) {
                c0046x0S.f578d = new C0047y(i2, 0, c0042v0Arr, aVar);
            }
        }
        interfaceC0038t0X = rVar.X(interfaceC0038t0M, P(c0042v0Arr, interfaceC0038t0M, K.d.f1294g));
        rVar.f500G = true;
        z2 = false;
        if (z2) {
            rVar.F(interfaceC0038t0X);
        }
        boolean z4 = rVar.f528v;
        U u3 = rVar.f529w;
        u3.b(z4 ? 1 : 0);
        rVar.f528v = z2;
        rVar.f501H = interfaceC0038t0X;
        rVar.M(202, f452c, 0, interfaceC0038t0X);
        aVar.g(rVar, Integer.valueOf((i2 >> 3) & 14));
        rVar.q(false);
        rVar.q(false);
        rVar.f528v = u3.a() != 0;
        rVar.f501H = null;
        c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0047y(i2, 0, c0042v0Arr, aVar);
        }
    }

    public static final void c(Object obj, v1.c cVar, r rVar) {
        boolean zF = rVar.f(obj);
        Object objH = rVar.H();
        if (zF || objH == C0024m.f475a) {
            objH = new M(cVar);
            rVar.Y(objH);
        }
    }

    public static final void d(r rVar, Object obj, v1.e eVar) {
        p035n1.i iVarH = rVar.f509b.h();
        boolean zF = rVar.f(obj);
        Object objH = rVar.H();
        if (zF || objH == C0024m.f475a) {
            objH = new Z(iVarH, eVar);
            rVar.Y(objH);
        }
    }

    public static final void e(v1.a aVar, r rVar) {
        C0051a c0051a = rVar.f503J.f613b;
        c0051a.getClass();
        D.u uVar = D.u.f645c;
        D.C c2 = c0051a.f611a;
        c2.g0(uVar);
        p028k1.w.P(c2, 0, aVar);
        int i2 = c2.f609g;
        int i3 = uVar.f598a;
        int iZ = D.C.Z(c2, i3);
        int i4 = uVar.f599b;
        if (i2 == iZ && c2.f610h == D.C.Z(c2, i4)) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int i5 = 0;
        for (int i6 = 0; i6 < i3; i6++) {
            if (((1 << i6) & c2.f609g) != 0) {
                if (i5 > 0) {
                    sb.append(", ");
                }
                sb.append(uVar.b(i6));
                i5++;
            }
        }
        String string = sb.toString();
        StringBuilder sbH = AbstractC0026n.h(string, "StringBuilder().apply(builderAction).toString()");
        int i7 = 0;
        for (int i8 = 0; i8 < i4; i8++) {
            if (((1 << i8) & c2.f610h) != 0) {
                if (i5 > 0) {
                    sbH.append(", ");
                }
                sbH.append(uVar.c(i8));
                i7++;
            }
        }
        String string2 = sbH.toString();
        w1.i.d(string2, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder("Error while pushing ");
        sb2.append(uVar);
        sb2.append(". Not all arguments were provided. Missing ");
        AbstractC0026n.o(sb2, i5, " int arguments (", string, ") and ");
        AbstractC0026n.p(sb2, i7, " object arguments (", string2, ").");
        throw null;
    }

    public static final boolean f(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 67108864) != 0;
    }

    public static final int g(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 4];
    }

    public static final int h(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 3];
    }

    public static final boolean i(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 268435456) != 0;
    }

    public static final boolean j(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 536870912) != 0;
    }

    public static final boolean k(int[] iArr, int i2) {
        return (iArr[(i2 * 5) + 1] & 1073741824) != 0;
    }

    public static final int l(ArrayList arrayList, int i2, int i3) {
        int iK = K(arrayList, i2, i3);
        return iK >= 0 ? iK : -(iK + 1);
    }

    public static final int m(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 1] & 67108863;
    }

    public static final int n(int[] iArr, int i2) {
        return iArr[(i2 * 5) + 2];
    }

    public static final void o(ArrayList arrayList, int i2, int i3) {
        int iZ = z(i2, arrayList);
        if (iZ < 0) {
            iZ = -(iZ + 1);
        }
        while (iZ < arrayList.size() && ((V) arrayList.get(iZ)).f420b < i3) {
            arrayList.remove(iZ);
        }
    }

    public static final int p(int[] iArr, int i2) {
        int i3 = i2 * 5;
        return u(iArr[i3 + 1] >> 28) + iArr[i3 + 4];
    }

    public static final void q(int[] iArr, int i2, int i3) {
        J(i3 >= 0);
        iArr[(i2 * 5) + 3] = i3;
    }

    public static final void r(int[] iArr, int i2, int i3) {
        J(i3 >= 0 && i3 < 67108863);
        int i4 = (i2 * 5) + 1;
        iArr[i4] = i3 | (iArr[i4] & (-67108864));
    }

    public static final void s(String str) {
        throw new C0022l("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final void t(String str) {
        throw new C0022l("Compose Runtime internal error. Unexpected or incorrect use of the Compose internal runtime API (" + str + "). Please report to Google or use https://goo.gle/compose-feedback");
    }

    public static final int u(int i2) {
        switch (i2) {
            case 0:
                return 0;
            case 1:
            case 2:
            case 4:
                return 1;
            case 3:
            case 5:
            case 6:
                return 2;
            default:
                return 3;
        }
    }

    public static final K1.d v(r rVar) {
        p035n1.j jVar = p035n1.j.f4096d;
        C0072t c0072t = C0072t.f843e;
        p035n1.i iVarH = rVar.f509b.h();
        return AbstractC0077y.a(iVarH.t(new F1.Y((F1.V) iVarH.k(c0072t))).t(jVar));
    }

    public static final long w() {
        return Thread.currentThread().getId();
    }

    public static final E.d x() {
        A0.o oVar = T0.f408b;
        E.d dVar = (E.d) oVar.e();
        if (dVar != null) {
            return dVar;
        }
        E.d dVar2 = new E.d(new C0032q[0]);
        oVar.n(dVar2);
        return dVar2;
    }

    public static final L y(v1.a aVar) {
        A0.o oVar = T0.f407a;
        return new L(aVar);
    }

    public static final int z(int i2, ArrayList arrayList) {
        int size = arrayList.size() - 1;
        int i3 = 0;
        while (i3 <= size) {
            int i4 = (i3 + size) >>> 1;
            int iF = w1.i.f(((V) arrayList.get(i4)).f420b, i2);
            if (iF < 0) {
                i3 = i4 + 1;
            } else {
                if (iF <= 0) {
                    return i4;
                }
                size = i4 - 1;
            }
        }
        return -(i3 + 1);
    }
}
