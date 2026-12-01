package M;

import C.C0008e;
import C.b1;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public abstract class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A0.o f1418a = new A0.o(2);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f1419b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static m f1420c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static int f1421d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final k f1422e;
    public static final x f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static Object f1423g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static Object f1424h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicReference f1425i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f1426j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final C0008e f1427k;

    /* JADX WARN: Type inference failed for: r3v1, types: [int[], java.io.Serializable] */
    static {
        m mVar = m.f1411h;
        f1420c = mVar;
        f1421d = 2;
        k kVar = new k();
        kVar.f = new int[16];
        kVar.f1404g = new int[16];
        int[] iArr = new int[16];
        int i2 = 0;
        while (i2 < 16) {
            int i3 = i2 + 1;
            iArr[i2] = i3;
            i2 = i3;
        }
        kVar.f1405h = iArr;
        f1422e = kVar;
        x xVar = new x();
        xVar.f1454b = new int[16];
        xVar.f1455c = new b1[16];
        f = xVar;
        p028k1.t tVar = p028k1.t.f3712d;
        f1423g = tVar;
        f1424h = tVar;
        int i4 = f1421d;
        f1421d = i4 + 1;
        C0089b c0089b = new C0089b(i4, mVar);
        f1420c = f1420c.e(c0089b.f1398b);
        AtomicReference atomicReference = new AtomicReference(c0089b);
        f1425i = atomicReference;
        f1426j = (h) atomicReference.get();
        f1427k = new C0008e(0);
    }

    public static final void a() {
        f(n.f);
    }

    public static final v1.c b(v1.c cVar, v1.c cVar2) {
        if (cVar == null || cVar2 == null || cVar == cVar2) {
            return cVar == null ? cVar2 : cVar;
        }
        return new C0088a(cVar, cVar2, 2);
    }

    public static final HashMap c(C0090c c0090c, C0090c c0090c2, m mVar) {
        long[] jArr;
        int i2;
        m mVar2;
        long[] jArr2;
        p023j.D dW = c0090c2.w();
        int iD = c0090c.d();
        if (dW != null) {
            m mVarD = c0090c2.e().e(c0090c2.d()).d(c0090c2.f1388j);
            Object[] objArr = dW.f2939b;
            long[] jArr3 = dW.f2938a;
            int length = jArr3.length - 2;
            if (length < 0) {
                return null;
            }
            int i3 = 0;
            HashMap map = null;
            while (true) {
                long j2 = jArr3[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8;
                    int i5 = 8 - ((~(i3 - length)) >>> 31);
                    int i6 = 0;
                    while (i6 < i5) {
                        if ((255 & j2) < 128) {
                            z zVar = (z) objArr[(i3 << 3) + i6];
                            B b2 = zVar.b();
                            B bS = s(b2, iD, mVar);
                            if (bS == null) {
                                jArr2 = jArr3;
                            } else {
                                jArr2 = jArr3;
                                B bS2 = s(b2, iD, mVarD);
                                if (bS2 != null && !bS.equals(bS2)) {
                                    B bS3 = s(b2, c0090c2.d(), c0090c2.e());
                                    if (bS3 == null) {
                                        r();
                                        throw null;
                                    }
                                    B bC = zVar.c(bS2, bS, bS3);
                                    if (bC != null) {
                                        if (map == null) {
                                            map = new HashMap();
                                        }
                                        map.put(bS, bC);
                                        map = map;
                                    }
                                }
                            }
                        } else {
                            jArr2 = jArr3;
                        }
                        j2 >>= 8;
                        i6++;
                        i4 = 8;
                        jArr3 = jArr2;
                        iD = iD;
                        mVarD = mVarD;
                    }
                    jArr = jArr3;
                    i2 = iD;
                    mVar2 = mVarD;
                    if (i5 == i4) {
                    }
                    return map;
                }
                jArr = jArr3;
                i2 = iD;
                mVar2 = mVarD;
                if (i3 == length) {
                    return map;
                }
                i3++;
                jArr3 = jArr;
                iD = i2;
                mVarD = mVar2;
            }
        }
        return null;
    }

    public static final void d(h hVar) {
        int i2;
        if (f1420c.c(hVar.d())) {
            return;
        }
        StringBuilder sb = new StringBuilder("Snapshot is not open: id=");
        sb.append(hVar.d());
        sb.append(", disposed=");
        sb.append(hVar.f1399c);
        sb.append(", applied=");
        C0090c c0090c = hVar instanceof C0090c ? (C0090c) hVar : null;
        sb.append(c0090c != null ? Boolean.valueOf(c0090c.f1391m) : "read-only");
        sb.append(", lowestPin=");
        synchronized (f1419b) {
            k kVar = f1422e;
            i2 = kVar.f1402d > 0 ? ((int[]) kVar.f)[0] : -1;
        }
        sb.append(i2);
        throw new IllegalStateException(sb.toString().toString());
    }

    public static final m e(m mVar, int i2, int i3) {
        while (i2 < i3) {
            mVar = mVar.e(i2);
            i2++;
        }
        return mVar;
    }

    /* JADX WARN: Code duplicated, block: B:42:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:43:0x00a3 A[LOOP:1: B:30:0x0069->B:43:0x00a3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6 A[EDGE_INSN: B:58:0x00a6->B:44:0x00a6 BREAK  A[LOOP:1: B:30:0x0069->B:43:0x00a3], SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.lang.Object, java.util.List] */
    public static final Object f(v1.c cVar) {
        Object obj;
        p023j.D d2;
        Object objV;
        h hVar = f1426j;
        w1.i.c(hVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.GlobalSnapshot");
        synchronized (f1419b) {
            try {
                obj = f1425i.get();
                d2 = ((C0089b) obj).f1386h;
                if (d2 != null) {
                    f1427k.addAndGet(1);
                }
                objV = v((h) obj, cVar);
            } catch (Throwable th) {
                throw th;
            }
        }
        if (d2 != null) {
            try {
                ?? r4 = f1423g;
                int size = r4.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((v1.e) r4.get(i2)).g(new E.f(d2), obj);
                }
                f1427k.addAndGet(-1);
            } catch (Throwable th2) {
                f1427k.addAndGet(-1);
                throw th2;
            }
        }
        synchronized (f1419b) {
            g();
            if (d2 != null) {
                Object[] objArr = d2.f2939b;
                long[] jArr = d2.f2938a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i3 = 0;
                    while (true) {
                        long j2 = jArr[i3];
                        if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i3 != length) {
                                break;
                                break;
                            }
                            i3++;
                        } else {
                            int i4 = 8 - ((~(i3 - length)) >>> 31);
                            for (int i5 = 0; i5 < i4; i5++) {
                                if ((255 & j2) < 128) {
                                    q((z) objArr[(i3 << 3) + i5]);
                                }
                                j2 >>= 8;
                            }
                            if (i4 != 8) {
                                break;
                            }
                            if (i3 != length) {
                                break;
                            }
                            i3++;
                        }
                    }
                }
            }
        }
        return objV;
    }

    public static final void g() {
        x xVar = f;
        int i2 = xVar.f1453a;
        int i3 = 0;
        int i4 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            b1 b1Var = ((b1[]) xVar.f1455c)[i3];
            Object obj = b1Var != null ? b1Var.get() : null;
            if (obj != null && p((z) obj)) {
                if (i4 != i3) {
                    ((b1[]) xVar.f1455c)[i4] = b1Var;
                    int[] iArr = (int[]) xVar.f1454b;
                    iArr[i4] = iArr[i3];
                }
                i4++;
            }
            i3++;
        }
        for (int i5 = i4; i5 < i2; i5++) {
            ((b1[]) xVar.f1455c)[i5] = null;
            ((int[]) xVar.f1454b)[i5] = 0;
        }
        if (i4 != i2) {
            xVar.f1453a = i4;
        }
    }

    public static final h h(h hVar, v1.c cVar, boolean z2) {
        boolean z3 = hVar instanceof C0090c;
        if (z3 || hVar == null) {
            return new E(z3 ? (C0090c) hVar : null, cVar, null, false, z2);
        }
        return new F(hVar, cVar, z2);
    }

    public static final B i(B b2) {
        B bS;
        h hVarK = k();
        B bS2 = s(b2, hVarK.d(), hVarK.e());
        if (bS2 != null) {
            return bS2;
        }
        synchronized (f1419b) {
            h hVarK2 = k();
            bS = s(b2, hVarK2.d(), hVarK2.e());
        }
        if (bS != null) {
            return bS;
        }
        r();
        throw null;
    }

    public static final B j(B b2, h hVar) {
        B bS = s(b2, hVar.d(), hVar.e());
        if (bS != null) {
            return bS;
        }
        r();
        throw null;
    }

    public static final h k() {
        h hVar = (h) f1418a.e();
        return hVar == null ? (h) f1425i.get() : hVar;
    }

    public static final v1.c l(v1.c cVar, v1.c cVar2, boolean z2) {
        if (!z2) {
            cVar2 = null;
        }
        if (cVar == null || cVar2 == null || cVar == cVar2) {
            return cVar == null ? cVar2 : cVar;
        }
        return new C0088a(cVar, cVar2, 1);
    }

    public static final B m(B b2, z zVar) {
        int i2 = f1421d;
        k kVar = f1422e;
        if (kVar.f1402d > 0) {
            i2 = ((int[]) kVar.f)[0];
        }
        int i3 = i2 - 1;
        m mVar = m.f1411h;
        B b3 = null;
        B b4 = null;
        for (B b5 = zVar.b(); b5 != null; b5 = b5.f1366b) {
            int i4 = b5.f1365a;
            if (i4 != 0) {
                if (i4 != 0 && i4 <= i3 && !mVar.c(i4)) {
                    if (b4 != null) {
                        if (b5.f1365a >= b4.f1365a) {
                            b3 = b4;
                            break;
                        }
                        break;
                    }
                    b4 = b5;
                }
            }
            b3 = b5;
            break;
        }
        if (b3 != null) {
            b3.f1365a = Integer.MAX_VALUE;
            return b3;
        }
        B b6 = b2.b();
        b6.f1365a = Integer.MAX_VALUE;
        b6.f1366b = zVar.b();
        zVar.a(b6);
        return b6;
    }

    public static final void n(h hVar, z zVar) {
        hVar.s(hVar.h() + 1);
        v1.c cVarI = hVar.i();
        if (cVarI != null) {
            cVarI.j(zVar);
        }
    }

    public static final B o(B b2, A a2, h hVar, B b3) {
        B bM;
        if (hVar.g()) {
            hVar.n(a2);
        }
        int iD = hVar.d();
        if (b3.f1365a == iD) {
            return b3;
        }
        synchronized (f1419b) {
            bM = m(b2, a2);
        }
        bM.f1365a = iD;
        if (b3.f1365a != 1) {
            hVar.n(a2);
        }
        return bM;
    }

    public static final boolean p(z zVar) {
        B b2;
        int i2 = f1421d;
        k kVar = f1422e;
        if (kVar.f1402d > 0) {
            i2 = ((int[]) kVar.f)[0];
        }
        B b3 = null;
        B b4 = null;
        int i3 = 0;
        for (B b5 = zVar.b(); b5 != null; b5 = b5.f1366b) {
            int i4 = b5.f1365a;
            if (i4 != 0) {
                if (i4 >= i2) {
                    i3++;
                } else if (b3 == null) {
                    i3++;
                    b3 = b5;
                } else {
                    if (i4 < b3.f1365a) {
                        b2 = b3;
                        b3 = b5;
                    } else {
                        b2 = b5;
                    }
                    if (b4 == null) {
                        b4 = zVar.b();
                        B b6 = b4;
                        while (true) {
                            if (b4 == null) {
                                b4 = b6;
                                break;
                            }
                            int i5 = b4.f1365a;
                            if (i5 >= i2) {
                                break;
                            }
                            if (b6.f1365a < i5) {
                                b6 = b4;
                            }
                            b4 = b4.f1366b;
                        }
                    }
                    b3.f1365a = 0;
                    b3.a(b4);
                    b3 = b2;
                }
            }
        }
        return i3 > 1;
    }

    public static final void q(z zVar) {
        if (p(zVar)) {
            x xVar = f;
            int i2 = xVar.f1453a;
            int iIdentityHashCode = System.identityHashCode(zVar);
            int i3 = -1;
            if (i2 > 0) {
                int i4 = xVar.f1453a - 1;
                int i5 = 0;
                while (true) {
                    if (i5 <= i4) {
                        int i6 = (i5 + i4) >>> 1;
                        int i7 = ((int[]) xVar.f1454b)[i6];
                        if (i7 >= iIdentityHashCode) {
                            if (i7 <= iIdentityHashCode) {
                                b1 b1Var = ((b1[]) xVar.f1455c)[i6];
                                if (zVar != (b1Var != null ? b1Var.get() : null)) {
                                    int i8 = i6 - 1;
                                    while (true) {
                                        if (-1 >= i8 || ((int[]) xVar.f1454b)[i8] != iIdentityHashCode) {
                                            int i9 = xVar.f1453a;
                                            i8 = i6 + 1;
                                            while (true) {
                                                if (i8 >= i9) {
                                                    i8 = -(xVar.f1453a + 1);
                                                    break;
                                                } else {
                                                    if (((int[]) xVar.f1454b)[i8] != iIdentityHashCode) {
                                                        i8 = -(i8 + 1);
                                                        break;
                                                    }
                                                    b1 b1Var2 = ((b1[]) xVar.f1455c)[i8];
                                                    if ((b1Var2 != null ? b1Var2.get() : null) == zVar) {
                                                        break;
                                                    } else {
                                                        i8++;
                                                    }
                                                }
                                            }
                                        } else {
                                            b1 b1Var3 = ((b1[]) xVar.f1455c)[i8];
                                            if ((b1Var3 != null ? b1Var3.get() : null) == zVar) {
                                                break;
                                            } else {
                                                i8--;
                                            }
                                        }
                                    }
                                    i3 = i8;
                                    break;
                                }
                                i3 = i6;
                                break;
                            }
                            i4 = i6 - 1;
                        } else {
                            i5 = i6 + 1;
                        }
                    } else {
                        i3 = -(i5 + 1);
                        break;
                    }
                }
                if (i3 >= 0) {
                    return;
                }
            }
            int i10 = -(i3 + 1);
            b1[] b1VarArr = (b1[]) xVar.f1455c;
            int length = b1VarArr.length;
            if (i2 == length) {
                int i11 = length * 2;
                b1[] b1VarArr2 = new b1[i11];
                int[] iArr = new int[i11];
                int i12 = i10 + 1;
                p028k1.k.b0(b1VarArr, b1VarArr2, i12, i10, i2);
                p028k1.k.d0((b1[]) xVar.f1455c, b1VarArr2, 0, i10, 6);
                p028k1.k.a0((int[]) xVar.f1454b, iArr, i12, i10, i2);
                p028k1.k.c0((int[]) xVar.f1454b, iArr, 0, i10, 6);
                xVar.f1455c = b1VarArr2;
                xVar.f1454b = iArr;
            } else {
                int i13 = i10 + 1;
                p028k1.k.b0(b1VarArr, b1VarArr, i13, i10, i2);
                int[] iArr2 = (int[]) xVar.f1454b;
                p028k1.k.a0(iArr2, iArr2, i13, i10, i2);
            }
            ((b1[]) xVar.f1455c)[i10] = new b1(zVar);
            ((int[]) xVar.f1454b)[i10] = iIdentityHashCode;
            xVar.f1453a++;
        }
    }

    public static final void r() {
        throw new IllegalStateException("Reading a state that was created after the snapshot was taken or in a snapshot that has not yet been applied");
    }

    public static final B s(B b2, int i2, m mVar) {
        B b3 = null;
        while (b2 != null) {
            int i3 = b2.f1365a;
            if (i3 != 0 && i3 <= i2 && !mVar.c(i3) && (b3 == null || b3.f1365a < b2.f1365a)) {
                b3 = b2;
            }
            b2 = b2.f1366b;
        }
        if (b3 != null) {
            return b3;
        }
        return null;
    }

    public static final B t(B b2, z zVar) {
        B bS;
        h hVarK = k();
        v1.c cVarF = hVarK.f();
        if (cVarF != null) {
            cVarF.j(zVar);
        }
        B bS2 = s(b2, hVarK.d(), hVarK.e());
        if (bS2 != null) {
            return bS2;
        }
        synchronized (f1419b) {
            h hVarK2 = k();
            B b3 = zVar.b();
            w1.i.c(b3, "null cannot be cast to non-null type T of androidx.compose.runtime.snapshots.SnapshotKt.readable$lambda$9");
            bS = s(b3, hVarK2.d(), hVarK2.e());
            if (bS == null) {
                r();
                throw null;
            }
        }
        return bS;
    }

    public static final void u(int i2) {
        int i3;
        k kVar = f1422e;
        int i4 = ((int[]) kVar.f1405h)[i2];
        kVar.c(i4, kVar.f1402d - 1);
        kVar.f1402d--;
        int[] iArr = (int[]) kVar.f;
        int i5 = iArr[i4];
        int i6 = i4;
        while (i6 > 0) {
            int i7 = ((i6 + 1) >> 1) - 1;
            if (iArr[i7] <= i5) {
                break;
            }
            kVar.c(i7, i6);
            i6 = i7;
        }
        int[] iArr2 = (int[]) kVar.f;
        int i8 = kVar.f1402d >> 1;
        while (i4 < i8) {
            int i9 = (i4 + 1) << 1;
            int i10 = i9 - 1;
            if (i9 < kVar.f1402d && (i3 = iArr2[i9]) < iArr2[i10]) {
                if (i3 >= iArr2[i4]) {
                    break;
                }
                kVar.c(i9, i4);
                i4 = i9;
            } else {
                if (iArr2[i10] >= iArr2[i4]) {
                    break;
                }
                kVar.c(i10, i4);
                i4 = i10;
            }
        }
        ((int[]) kVar.f1405h)[i2] = kVar.f1403e;
        kVar.f1403e = i2;
    }

    public static final Object v(h hVar, v1.c cVar) {
        Object objJ = cVar.j(f1420c.b(hVar.d()));
        synchronized (f1419b) {
            int i2 = f1421d;
            f1421d = i2 + 1;
            m mVarB = f1420c.b(hVar.d());
            f1420c = mVarB;
            f1425i.set(new C0089b(i2, mVarB));
            hVar.c();
            f1420c = f1420c.e(i2);
        }
        return objJ;
    }

    public static final B w(B b2, z zVar, h hVar) {
        B bS;
        if (hVar.g()) {
            hVar.n(zVar);
        }
        int iD = hVar.d();
        B bS2 = s(b2, iD, hVar.e());
        if (bS2 == null) {
            r();
            throw null;
        }
        if (bS2.f1365a == hVar.d()) {
            return bS2;
        }
        synchronized (f1419b) {
            bS = s(zVar.b(), iD, hVar.e());
            if (bS == null) {
                r();
                throw null;
            }
            if (bS.f1365a != iD) {
                B bM = m(bS, zVar);
                bM.a(bS);
                bM.f1365a = hVar.d();
                bS = bM;
            }
        }
        if (bS2.f1365a != 1) {
            hVar.n(zVar);
        }
        return bS;
    }
}
