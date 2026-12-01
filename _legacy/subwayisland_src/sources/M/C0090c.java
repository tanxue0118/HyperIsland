package M;

import C.C0006d;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.atomic.AtomicReference;
import p023j.G;

/* JADX INFO: renamed from: M.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0090c extends h {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final int[] f1383n = new int[0];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v1.c f1384e;
    public final v1.c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1385g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public p023j.D f1386h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ArrayList f1387i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public m f1388j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int[] f1389k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f1390l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public boolean f1391m;

    public C0090c(int i2, m mVar, v1.c cVar, v1.c cVar2) {
        super(i2, mVar);
        this.f1384e = cVar;
        this.f = cVar2;
        this.f1388j = m.f1411h;
        this.f1389k = f1383n;
        this.f1390l = 1;
    }

    public void A(p023j.D d2) {
        this.f1386h = d2;
    }

    public C0090c B(v1.c cVar, v1.c cVar2) {
        C0091d c0091d;
        if (this.f1399c) {
            C0006d.M("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f1391m && this.f1400d < 0) {
            C0006d.N("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        z(d());
        Object obj = p.f1419b;
        synchronized (obj) {
            int i2 = p.f1421d;
            p.f1421d = i2 + 1;
            p.f1420c = p.f1420c.e(i2);
            m mVarE = e();
            r(mVarE.e(i2));
            c0091d = new C0091d(i2, p.e(mVarE, d() + 1, i2), p.l(cVar, f(), true), p.b(cVar2, i()), this);
        }
        if (!this.f1391m && !this.f1399c) {
            int iD = d();
            synchronized (obj) {
                int i3 = p.f1421d;
                p.f1421d = i3 + 1;
                q(i3);
                p.f1420c = p.f1420c.e(d());
            }
            r(p.e(e(), iD + 1, d()));
        }
        return c0091d;
    }

    @Override // M.h
    public final void b() {
        p.f1420c = p.f1420c.b(d()).a(this.f1388j);
    }

    @Override // M.h
    public void c() {
        if (this.f1399c) {
            return;
        }
        this.f1399c = true;
        synchronized (p.f1419b) {
            int i2 = this.f1400d;
            if (i2 >= 0) {
                p.u(i2);
                this.f1400d = -1;
            }
        }
        l();
    }

    @Override // M.h
    public boolean g() {
        return false;
    }

    @Override // M.h
    public int h() {
        return this.f1385g;
    }

    @Override // M.h
    public v1.c i() {
        return this.f;
    }

    @Override // M.h
    public void k() {
        this.f1390l++;
    }

    /* JADX WARN: Code duplicated, block: B:35:0x007d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:36:0x007f A[LOOP:0: B:19:0x0030->B:36:0x007f, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:44:0x0088 A[EDGE_INSN: B:44:0x0088->B:39:0x0088 BREAK  A[LOOP:0: B:19:0x0030->B:36:0x007f], SYNTHETIC] */
    @Override // M.h
    public void l() {
        int i2 = this.f1390l;
        if (!(i2 > 0)) {
            C0006d.M("no pending nested snapshots");
            throw null;
        }
        int i3 = i2 - 1;
        this.f1390l = i3;
        if (i3 != 0 || this.f1391m) {
            return;
        }
        p023j.D dW = w();
        if (dW != null) {
            if (this.f1391m) {
                C0006d.N("Unsupported operation on a snapshot that has been applied");
                throw null;
            }
            A(null);
            int iD = d();
            Object[] objArr = dW.f2939b;
            long[] jArr = dW.f2938a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int i4 = 0;
                while (true) {
                    long j2 = jArr[i4];
                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i4 != length) {
                            break;
                            break;
                        }
                        i4++;
                    } else {
                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                        for (int i6 = 0; i6 < i5; i6++) {
                            if ((255 & j2) < 128) {
                                for (B b2 = ((z) objArr[(i4 << 3) + i6]).b(); b2 != null; b2 = b2.f1366b) {
                                    int i7 = b2.f1365a;
                                    if (i7 == iD || p028k1.l.e0(this.f1388j, Integer.valueOf(i7))) {
                                        b2.f1365a = 0;
                                    }
                                }
                            }
                            j2 >>= 8;
                        }
                        if (i5 != 8) {
                            break;
                        } else if (i4 != length) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                }
            }
        }
        a();
    }

    @Override // M.h
    public void m() {
        if (this.f1391m || this.f1399c) {
            return;
        }
        u();
    }

    @Override // M.h
    public void n(z zVar) {
        p023j.D dW = w();
        if (dW == null) {
            int i2 = G.f2945a;
            dW = new p023j.D();
            A(dW);
        }
        dW.a(zVar);
    }

    @Override // M.h
    public final void o() {
        int length = this.f1389k.length;
        for (int i2 = 0; i2 < length; i2++) {
            p.u(this.f1389k[i2]);
        }
        int i3 = this.f1400d;
        if (i3 >= 0) {
            p.u(i3);
            this.f1400d = -1;
        }
    }

    @Override // M.h
    public void s(int i2) {
        this.f1385g = i2;
    }

    @Override // M.h
    public h t(v1.c cVar) {
        C0092e c0092e;
        if (this.f1399c) {
            C0006d.M("Cannot use a disposed snapshot");
            throw null;
        }
        if (this.f1391m && this.f1400d < 0) {
            C0006d.N("Unsupported operation on a disposed or applied snapshot");
            throw null;
        }
        int iD = d();
        z(d());
        Object obj = p.f1419b;
        synchronized (obj) {
            int i2 = p.f1421d;
            p.f1421d = i2 + 1;
            p.f1420c = p.f1420c.e(i2);
            c0092e = new C0092e(i2, p.e(e(), iD + 1, i2), p.l(cVar, f(), true), this);
        }
        if (!this.f1391m && !this.f1399c) {
            int iD2 = d();
            synchronized (obj) {
                int i3 = p.f1421d;
                p.f1421d = i3 + 1;
                q(i3);
                p.f1420c = p.f1420c.e(d());
            }
            r(p.e(e(), iD2 + 1, d()));
        }
        return c0092e;
    }

    public final void u() {
        z(d());
        if (this.f1391m || this.f1399c) {
            return;
        }
        int iD = d();
        synchronized (p.f1419b) {
            int i2 = p.f1421d;
            p.f1421d = i2 + 1;
            q(i2);
            p.f1420c = p.f1420c.e(d());
        }
        r(p.e(e(), iD + 1, d()));
    }

    /* JADX WARN: Code duplicated, block: B:59:0x011d A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x011f A[Catch: all -> 0x0114, LOOP:2: B:48:0x00ea->B:60:0x011f, LOOP_END, TryCatch #0 {all -> 0x0114, blocks: (B:43:0x00ce, B:45:0x00e0, B:48:0x00ea, B:50:0x00f6, B:52:0x0100, B:54:0x0108, B:57:0x0117, B:60:0x011f, B:62:0x0127, B:65:0x0131, B:67:0x013b, B:69:0x0145, B:71:0x014d, B:72:0x0158, B:78:0x0165, B:79:0x0168, B:81:0x016c, B:83:0x0173, B:84:0x017f), top: B:92:0x00ce }] */
    /* JADX WARN: Code duplicated, block: B:98:0x0125 A[EDGE_INSN: B:98:0x0125->B:61:0x0125 BREAK  A[LOOP:2: B:48:0x00ea->B:60:0x011f], SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.List] */
    public u v() {
        HashMap mapC;
        p023j.D d2;
        ?? r4;
        p023j.D dW = w();
        if (dW != null) {
            AtomicReference atomicReference = p.f1425i;
            mapC = p.c((C0090c) atomicReference.get(), this, p.f1420c.b(((C0089b) atomicReference.get()).f1398b));
        } else {
            mapC = null;
        }
        p028k1.t tVar = p028k1.t.f3712d;
        synchronized (p.f1419b) {
            try {
                p.d(this);
                if (dW == null || dW.f2941d == 0) {
                    b();
                    C0089b c0089b = (C0089b) p.f1425i.get();
                    p.v(c0089b, n.f1415g);
                    d2 = c0089b.f1386h;
                    if (d2 == null || !d2.h()) {
                        d2 = null;
                        r4 = tVar;
                    } else {
                        r4 = p.f1423g;
                    }
                } else {
                    C0089b c0089b2 = (C0089b) p.f1425i.get();
                    u uVarY = y(p.f1421d, mapC, p.f1420c.b(c0089b2.f1398b));
                    if (!uVarY.equals(j.f1401b)) {
                        return uVarY;
                    }
                    b();
                    p.v(c0089b2, n.f1415g);
                    d2 = c0089b2.f1386h;
                    A(null);
                    c0089b2.f1386h = null;
                    r4 = p.f1423g;
                }
                this.f1391m = true;
                if (d2 != null) {
                    E.f fVar = new E.f(d2);
                    if (!d2.g()) {
                        int size = r4.size();
                        for (int i2 = 0; i2 < size; i2++) {
                            ((v1.e) r4.get(i2)).g(fVar, this);
                        }
                    }
                }
                if (dW != null && dW.h()) {
                    E.f fVar2 = new E.f(dW);
                    int size2 = r4.size();
                    for (int i3 = 0; i3 < size2; i3++) {
                        ((v1.e) r4.get(i3)).g(fVar2, this);
                    }
                }
                synchronized (p.f1419b) {
                    try {
                        o();
                        p.g();
                        if (d2 != null) {
                            Object[] objArr = d2.f2939b;
                            long[] jArr = d2.f2938a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i4 = 0;
                                while (true) {
                                    long j2 = jArr[i4];
                                    long[] jArr2 = jArr;
                                    if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                                        if (i4 != length) {
                                            break;
                                            break;
                                        }
                                        i4++;
                                        jArr = jArr2;
                                    } else {
                                        int i5 = 8 - ((~(i4 - length)) >>> 31);
                                        for (int i6 = 0; i6 < i5; i6++) {
                                            if ((j2 & 255) < 128) {
                                                p.q((z) objArr[(i4 << 3) + i6]);
                                            }
                                            j2 >>= 8;
                                        }
                                        if (i5 != 8) {
                                            break;
                                        }
                                        if (i4 != length) {
                                            break;
                                        }
                                        i4++;
                                        jArr = jArr2;
                                    }
                                }
                            }
                        }
                        if (dW != null) {
                            Object[] objArr2 = dW.f2939b;
                            long[] jArr3 = dW.f2938a;
                            int length2 = jArr3.length - 2;
                            if (length2 >= 0) {
                                int i7 = 0;
                                while (true) {
                                    long j3 = jArr3[i7];
                                    if ((((~j3) << 7) & j3 & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i8 = 8 - ((~(i7 - length2)) >>> 31);
                                        for (int i9 = 0; i9 < i8; i9++) {
                                            if ((j3 & 255) < 128) {
                                                p.q((z) objArr2[(i7 << 3) + i9]);
                                            }
                                            j3 >>= 8;
                                        }
                                        if (i8 != 8) {
                                            break;
                                        }
                                    }
                                    if (i7 == length2) {
                                        break;
                                    }
                                    i7++;
                                }
                            }
                        }
                        ArrayList arrayList = this.f1387i;
                        if (arrayList != null) {
                            int size3 = arrayList.size();
                            for (int i10 = 0; i10 < size3; i10++) {
                                p.q((z) arrayList.get(i10));
                            }
                        }
                        this.f1387i = null;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return j.f1401b;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public p023j.D w() {
        return this.f1386h;
    }

    @Override // M.h
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
    public v1.c f() {
        return this.f1384e;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x0142  */
    /* JADX WARN: Code duplicated, block: B:65:0x014c  */
    /* JADX WARN: Code duplicated, block: B:74:0x0175  */
    /* JADX WARN: Code duplicated, block: B:76:0x017c A[LOOP:3: B:75:0x017a->B:76:0x017c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:80:0x018f  */
    /* JADX WARN: Code duplicated, block: B:84:0x0163 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final u y(int i2, HashMap map, m mVar) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayListN0;
        ArrayList arrayList3;
        int size;
        int i3;
        ArrayList arrayList4;
        int size2;
        int i4;
        z zVar;
        B b2;
        m mVar2;
        Object[] objArr;
        long[] jArr;
        m mVar3;
        int i5;
        B bS;
        B bC;
        m mVarD = e().e(d()).d(this.f1388j);
        p023j.D dW = w();
        w1.i.b(dW);
        Object[] objArr2 = dW.f2939b;
        long[] jArr2 = dW.f2938a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i6 = 0;
            arrayList3 = null;
            arrayListN0 = null;
            while (true) {
                long j2 = jArr2[i6];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i7 = 8;
                    int i8 = 8 - ((~(i6 - length)) >>> 31);
                    int i9 = 0;
                    while (i9 < i8) {
                        if ((j2 & 255) < 128) {
                            z zVar2 = (z) objArr2[(i6 << 3) + i9];
                            B b3 = zVar2.b();
                            B bS2 = p.s(b3, i2, mVar);
                            if (bS2 == null || (bS = p.s(b3, d(), mVarD)) == null) {
                                mVar3 = mVarD;
                            } else {
                                mVar3 = mVarD;
                                if (bS.f1365a != 1 && !bS2.equals(bS)) {
                                    B bS3 = p.s(b3, d(), e());
                                    if (bS3 == null) {
                                        p.r();
                                        throw null;
                                    }
                                    if (map == null || (bC = (B) map.get(bS2)) == null) {
                                        bC = zVar2.c(bS, bS2, bS3);
                                    }
                                    if (bC == null) {
                                        return new i();
                                    }
                                    if (!bC.equals(bS3)) {
                                        if (bC.equals(bS2)) {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(new p025j1.f(zVar2, bS2.b()));
                                            if (arrayListN0 == null) {
                                                arrayListN0 = new ArrayList();
                                            }
                                            arrayListN0.add(zVar2);
                                        } else {
                                            if (arrayList3 == null) {
                                                arrayList3 = new ArrayList();
                                            }
                                            arrayList3.add(!bC.equals(bS) ? new p025j1.f(zVar2, bC) : new p025j1.f(zVar2, bS.b()));
                                        }
                                    }
                                }
                            }
                            i5 = 8;
                        } else {
                            mVar3 = mVarD;
                            i5 = i7;
                        }
                        j2 >>= i5;
                        i9++;
                        i7 = i5;
                        objArr2 = objArr2;
                        jArr2 = jArr2;
                        mVarD = mVar3;
                    }
                    mVar2 = mVarD;
                    objArr = objArr2;
                    jArr = jArr2;
                    if (i8 != i7) {
                        break;
                    }
                } else {
                    mVar2 = mVarD;
                    objArr = objArr2;
                    jArr = jArr2;
                }
                if (i6 != length) {
                    i6++;
                    objArr2 = objArr;
                    jArr2 = jArr;
                    mVarD = mVar2;
                } else {
                    arrayList2 = arrayList3;
                    arrayList = arrayListN0;
                }
            }
            if (arrayList3 != null) {
                u();
                size2 = arrayList3.size();
                for (i4 = 0; i4 < size2; i4++) {
                    p025j1.f fVar = (p025j1.f) arrayList3.get(i4);
                    zVar = (z) fVar.f3275d;
                    b2 = (B) fVar.f3276e;
                    b2.f1365a = d();
                    synchronized (p.f1419b) {
                        b2.f1366b = zVar.b();
                        zVar.a(b2);
                    }
                }
            }
            if (arrayListN0 != null) {
                size = arrayListN0.size();
                for (i3 = 0; i3 < size; i3++) {
                    dW.j((z) arrayListN0.get(i3));
                }
                arrayList4 = this.f1387i;
                if (arrayList4 != null) {
                    arrayListN0 = p028k1.l.n0(arrayList4, arrayListN0);
                }
                this.f1387i = arrayListN0;
            }
            return j.f1401b;
        }
        arrayList = null;
        arrayList2 = null;
        arrayListN0 = arrayList;
        arrayList3 = arrayList2;
        if (arrayList3 != null) {
            u();
            size2 = arrayList3.size();
            while (i4 < size2) {
                p025j1.f fVar2 = (p025j1.f) arrayList3.get(i4);
                zVar = (z) fVar2.f3275d;
                b2 = (B) fVar2.f3276e;
                b2.f1365a = d();
                synchronized (p.f1419b) {
                    b2.f1366b = zVar.b();
                    zVar.a(b2);
                }
            }
        }
        if (arrayListN0 != null) {
            size = arrayListN0.size();
            while (i3 < size) {
                dW.j((z) arrayListN0.get(i3));
            }
            arrayList4 = this.f1387i;
            if (arrayList4 != null) {
                arrayListN0 = p028k1.l.n0(arrayList4, arrayListN0);
            }
            this.f1387i = arrayListN0;
        }
        return j.f1401b;
    }

    public final void z(int i2) {
        synchronized (p.f1419b) {
            this.f1388j = this.f1388j.e(i2);
        }
    }
}
