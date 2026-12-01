package I1;

import F1.C0059f;
import java.util.Arrays;
import p030m.AbstractC0248g;
import p033n.AbstractC0278w;

/* JADX INFO: loaded from: classes.dex */
public class v extends J1.b implements InterfaceC0084e, InterfaceC0085f, J1.p {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f1190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f1191i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final int f1192j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public Object[] f1193k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public long f1194l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public long f1195m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f1196n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f1197o;

    public v(int i2, int i3, int i4) {
        this.f1190h = i2;
        this.f1191i = i3;
        this.f1192j = i4;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0082 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x007a, B:34:0x0082, B:38:0x0095, B:41:0x009c, B:42:0x00a0, B:43:0x00a1, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:38:0x0095 A[Catch: all -> 0x0038, TryCatch #1 {all -> 0x0038, blocks: (B:15:0x0031, B:32:0x007a, B:34:0x0082, B:38:0x0095, B:41:0x009c, B:42:0x00a0, B:43:0x00a1, B:22:0x004b), top: B:52:0x0020 }] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b1 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:56:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v10 */
    /* JADX WARN: Type inference failed for: r10v11 */
    /* JADX WARN: Type inference failed for: r10v12 */
    /* JADX WARN: Type inference failed for: r10v13 */
    /* JADX WARN: Type inference failed for: r10v4 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v13 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v4, types: [I1.f] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r5v1, types: [J1.b] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v4, types: [I1.v] */
    /* JADX WARN: Type inference failed for: r5v5 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v18 */
    /* JADX WARN: Type inference failed for: r8v7 */
    /* JADX WARN: Type inference failed for: r9v0, types: [I1.f] */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15 */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v2, types: [J1.d] */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [I1.x] */
    /* JADX WARN: Type inference failed for: r9v6 */
    /* JADX WARN: Type inference failed for: r9v7 */
    /* JADX WARN: Type inference failed for: r9v8, types: [I1.x] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x00af -> B:16:0x0034). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:56:0x0093
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static void j(I1.v r8, I1.InterfaceC0085f r9, p035n1.d r10) throws java.lang.Throwable {
        /*
            boolean r0 = r10 instanceof I1.u
            if (r0 == 0) goto L13
            r0 = r10
            I1.u r0 = (I1.u) r0
            int r1 = r0.f1189m
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f1189m = r1
            goto L18
        L13:
            I1.u r0 = new I1.u
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f1187k
            o1.a r1 = o1.a.f4158d
            int r2 = r0.f1189m
            r3 = 3
            r4 = 2
            if (r2 == 0) goto L5e
            r8 = 1
            if (r2 == r8) goto L4f
            if (r2 == r4) goto L43
            if (r2 != r3) goto L3b
            F1.V r8 = r0.f1186j
            I1.x r9 = r0.f1185i
            I1.f r2 = r0.f1184h
            I1.v r5 = r0.f1183g
            p000a.a.V(r10)     // Catch: java.lang.Throwable -> L38
        L34:
            r10 = r2
            r2 = r8
            r8 = r5
            goto L77
        L38:
            r8 = move-exception
            goto Lb5
        L3b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L43:
            F1.V r8 = r0.f1186j
            I1.x r9 = r0.f1185i
            I1.f r2 = r0.f1184h
            I1.v r5 = r0.f1183g
            p000a.a.V(r10)     // Catch: java.lang.Throwable -> L38
            goto L7a
        L4f:
            I1.x r9 = r0.f1185i
            I1.f r8 = r0.f1184h
            I1.v r2 = r0.f1183g
            p000a.a.V(r10)     // Catch: java.lang.Throwable -> L5b
            r10 = r8
            r8 = r2
            goto L6a
        L5b:
            r8 = move-exception
            r5 = r2
            goto Lb5
        L5e:
            p000a.a.V(r10)
            J1.d r10 = r8.b()
            I1.x r10 = (I1.x) r10
            r7 = r10
            r10 = r9
            r9 = r7
        L6a:
            n1.i r2 = r0.f4494e     // Catch: java.lang.Throwable -> Lb2
            w1.i.b(r2)     // Catch: java.lang.Throwable -> Lb2
            F1.t r5 = F1.C0072t.f843e     // Catch: java.lang.Throwable -> Lb2
            n1.g r2 = r2.k(r5)     // Catch: java.lang.Throwable -> Lb2
            F1.V r2 = (F1.V) r2     // Catch: java.lang.Throwable -> Lb2
        L77:
            r5 = r8
            r8 = r2
            r2 = r10
        L7a:
            java.lang.Object r10 = r5.t(r9)     // Catch: java.lang.Throwable -> L38
            K1.u r6 = I1.w.f1198a     // Catch: java.lang.Throwable -> L38
            if (r10 != r6) goto L93
            r0.f1183g = r5     // Catch: java.lang.Throwable -> L38
            r0.f1184h = r2     // Catch: java.lang.Throwable -> L38
            r0.f1185i = r9     // Catch: java.lang.Throwable -> L38
            r0.f1186j = r8     // Catch: java.lang.Throwable -> L38
            r0.f1189m = r4     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r5.h(r9, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L7a
            return
        L93:
            if (r8 == 0) goto La1
            boolean r6 = r8.b()     // Catch: java.lang.Throwable -> L38
            if (r6 == 0) goto L9c
            goto La1
        L9c:
            java.util.concurrent.CancellationException r8 = r8.i()     // Catch: java.lang.Throwable -> L38
            throw r8     // Catch: java.lang.Throwable -> L38
        La1:
            r0.f1183g = r5     // Catch: java.lang.Throwable -> L38
            r0.f1184h = r2     // Catch: java.lang.Throwable -> L38
            r0.f1185i = r9     // Catch: java.lang.Throwable -> L38
            r0.f1186j = r8     // Catch: java.lang.Throwable -> L38
            r0.f1189m = r3     // Catch: java.lang.Throwable -> L38
            java.lang.Object r10 = r2.a(r10, r0)     // Catch: java.lang.Throwable -> L38
            if (r10 != r1) goto L34
            return
        Lb2:
            r10 = move-exception
            r5 = r8
            r8 = r10
        Lb5:
            r5.e(r9)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: I1.v.j(I1.v, I1.f, n1.d):void");
    }

    @Override // I1.InterfaceC0085f
    public final Object a(Object obj, p035n1.d dVar) {
        p035n1.d[] dVarArrN;
        t tVar;
        if (q(obj)) {
            return p025j1.l.f3281a;
        }
        C0059f c0059f = new C0059f(1, AbstractC0278w.k(dVar));
        c0059f.r();
        p035n1.d[] dVarArrN2 = J1.c.f1233a;
        synchronized (this) {
            try {
                if (r(obj)) {
                    c0059f.e(p025j1.l.f3281a);
                    dVarArrN = n(dVarArrN2);
                    tVar = null;
                } else {
                    t tVar2 = new t(this, ((long) (this.f1196n + this.f1197o)) + o(), obj, c0059f);
                    m(tVar2);
                    this.f1197o++;
                    if (this.f1191i == 0) {
                        dVarArrN2 = n(dVarArrN2);
                    }
                    dVarArrN = dVarArrN2;
                    tVar = tVar2;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (tVar != null) {
            c0059f.t(new F1.G(0, tVar));
        }
        for (p035n1.d dVar2 : dVarArrN) {
            if (dVar2 != null) {
                dVar2.e(p025j1.l.f3281a);
            }
        }
        Object objP = c0059f.p();
        o1.a aVar = o1.a.f4158d;
        if (objP != aVar) {
            objP = p025j1.l.f3281a;
        }
        return objP == aVar ? objP : p025j1.l.f3281a;
    }

    @Override // J1.b
    public final J1.d c() {
        x xVar = new x();
        xVar.f1201a = -1L;
        return xVar;
    }

    @Override // J1.b
    public final J1.d[] d() {
        return new x[2];
    }

    @Override // I1.InterfaceC0084e
    public final Object f(InterfaceC0085f interfaceC0085f, p035n1.d dVar) throws Throwable {
        j(this, interfaceC0085f, dVar);
        return o1.a.f4158d;
    }

    public final Object h(x xVar, u uVar) {
        C0059f c0059f = new C0059f(1, AbstractC0278w.k(uVar));
        c0059f.r();
        synchronized (this) {
            if (s(xVar) < 0) {
                xVar.f1202b = c0059f;
            } else {
                c0059f.e(p025j1.l.f3281a);
            }
        }
        Object objP = c0059f.p();
        return objP == o1.a.f4158d ? objP : p025j1.l.f3281a;
    }

    public final void i() {
        if (this.f1191i != 0 || this.f1197o > 1) {
            Object[] objArr = this.f1193k;
            w1.i.b(objArr);
            while (this.f1197o > 0) {
                long jO = o();
                int i2 = this.f1196n;
                int i3 = this.f1197o;
                if (objArr[((int) ((jO + ((long) (i2 + i3))) - 1)) & (objArr.length - 1)] != w.f1198a) {
                    return;
                }
                this.f1197o = i3 - 1;
                w.a(objArr, o() + ((long) (this.f1196n + this.f1197o)), null);
            }
        }
    }

    @Override // J1.p
    public final InterfaceC0084e k(p035n1.i iVar, int i2, int i3) {
        return ((i2 == 0 || i2 == -3) && i3 == 1) ? this : new J1.i(this, iVar, i2, i3);
    }

    public final void l() {
        J1.d[] dVarArr;
        Object[] objArr = this.f1193k;
        w1.i.b(objArr);
        w.a(objArr, o(), null);
        this.f1196n--;
        long jO = o() + 1;
        if (this.f1194l < jO) {
            this.f1194l = jO;
        }
        if (this.f1195m < jO) {
            if (this.f1231e != 0 && (dVarArr = this.f1230d) != null) {
                for (J1.d dVar : dVarArr) {
                    if (dVar != null) {
                        x xVar = (x) dVar;
                        long j2 = xVar.f1201a;
                        if (j2 >= 0 && j2 < jO) {
                            xVar.f1201a = jO;
                        }
                    }
                }
            }
            this.f1195m = jO;
        }
    }

    public final void m(Object obj) {
        int i2 = this.f1196n + this.f1197o;
        Object[] objArrP = this.f1193k;
        if (objArrP == null) {
            objArrP = p(null, 0, 2);
        } else if (i2 >= objArrP.length) {
            objArrP = p(objArrP, i2, objArrP.length * 2);
        }
        w.a(objArrP, o() + ((long) i2), obj);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0, types: [n1.d[]] */
    /* JADX WARN: Type inference failed for: r11v1 */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r11v5 */
    /* JADX WARN: Type inference failed for: r11v7 */
    /* JADX WARN: Type inference failed for: r11v8 */
    /* JADX WARN: Type inference failed for: r11v9 */
    /* JADX WARN: Type inference failed for: r6v3 */
    public final p035n1.d[] n(p035n1.d[] dVarArr) {
        J1.d[] dVarArr2;
        x xVar;
        C0059f c0059f;
        int length = dVarArr.length;
        if (this.f1231e != 0 && (dVarArr2 = this.f1230d) != null) {
            int length2 = dVarArr2.length;
            int i2 = 0;
            while (i2 < length2) {
                J1.d dVar = dVarArr2[i2];
                if (dVar == null || (c0059f = (xVar = (x) dVar).f1202b) == null || s(xVar) < 0) {
                    dVarArr = dVarArr;
                } else {
                    if (length >= dVarArr.length) {
                        dVarArr = dVarArr;
                        dVarArr = dVarArr;
                        Object[] objArrCopyOf = Arrays.copyOf((Object[]) dVarArr, Math.max(2, dVarArr.length * 2));
                        w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
                        dVarArr = objArrCopyOf;
                    }
                    dVarArr = dVarArr;
                    dVarArr = dVarArr;
                    ((p035n1.d[]) dVarArr)[length] = c0059f;
                    xVar.f1202b = null;
                    length++;
                }
                i2++;
                dVarArr = dVarArr;
            }
            dVarArr = dVarArr;
        }
        return (p035n1.d[]) dVarArr;
    }

    public final long o() {
        return Math.min(this.f1195m, this.f1194l);
    }

    public final Object[] p(Object[] objArr, int i2, int i3) {
        if (i3 <= 0) {
            throw new IllegalStateException("Buffer size overflow");
        }
        Object[] objArr2 = new Object[i3];
        this.f1193k = objArr2;
        if (objArr == null) {
            return objArr2;
        }
        long jO = o();
        for (int i4 = 0; i4 < i2; i4++) {
            long j2 = ((long) i4) + jO;
            w.a(objArr2, j2, objArr[((int) j2) & (objArr.length - 1)]);
        }
        return objArr2;
    }

    public final boolean q(Object obj) {
        int i2;
        boolean z2;
        p035n1.d[] dVarArrN = J1.c.f1233a;
        synchronized (this) {
            if (r(obj)) {
                dVarArrN = n(dVarArrN);
                z2 = true;
            } else {
                z2 = false;
            }
        }
        for (p035n1.d dVar : dVarArrN) {
            if (dVar != null) {
                dVar.e(p025j1.l.f3281a);
            }
        }
        return z2;
    }

    public final boolean r(Object obj) {
        int i2 = this.f1231e;
        int i3 = this.f1190h;
        if (i2 == 0) {
            if (i3 != 0) {
                m(obj);
                int i4 = this.f1196n + 1;
                this.f1196n = i4;
                if (i4 > i3) {
                    l();
                }
                this.f1195m = o() + ((long) this.f1196n);
            }
            return true;
        }
        int i5 = this.f1196n;
        int i6 = this.f1191i;
        if (i5 >= i6 && this.f1195m <= this.f1194l) {
            int iB = AbstractC0248g.b(this.f1192j);
            if (iB == 0) {
                return false;
            }
            if (iB == 2) {
                return true;
            }
        }
        m(obj);
        int i7 = this.f1196n + 1;
        this.f1196n = i7;
        if (i7 > i6) {
            l();
        }
        long jO = o() + ((long) this.f1196n);
        long j2 = this.f1194l;
        if (((int) (jO - j2)) > i3) {
            u(1 + j2, this.f1195m, o() + ((long) this.f1196n), o() + ((long) this.f1196n) + ((long) this.f1197o));
        }
        return true;
    }

    public final long s(x xVar) {
        long j2 = xVar.f1201a;
        if (j2 < o() + ((long) this.f1196n)) {
            return j2;
        }
        if (this.f1191i <= 0 && j2 <= o() && this.f1197o != 0) {
            return j2;
        }
        return -1L;
    }

    public final Object t(x xVar) {
        Object obj;
        p035n1.d[] dVarArrV = J1.c.f1233a;
        synchronized (this) {
            try {
                long jS = s(xVar);
                if (jS < 0) {
                    obj = w.f1198a;
                } else {
                    long j2 = xVar.f1201a;
                    Object[] objArr = this.f1193k;
                    w1.i.b(objArr);
                    Object obj2 = objArr[((int) jS) & (objArr.length - 1)];
                    if (obj2 instanceof t) {
                        obj2 = ((t) obj2).f;
                    }
                    xVar.f1201a = jS + 1;
                    Object obj3 = obj2;
                    dVarArrV = v(j2);
                    obj = obj3;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (p035n1.d dVar : dVarArrV) {
            if (dVar != null) {
                dVar.e(p025j1.l.f3281a);
            }
        }
        return obj;
    }

    public final void u(long j2, long j3, long j4, long j5) {
        long jMin = Math.min(j3, j2);
        for (long jO = o(); jO < jMin; jO++) {
            Object[] objArr = this.f1193k;
            w1.i.b(objArr);
            w.a(objArr, jO, null);
        }
        this.f1194l = j2;
        this.f1195m = j3;
        this.f1196n = (int) (j4 - jMin);
        this.f1197o = (int) (j5 - j4);
    }

    /* JADX WARN: Code duplicated, block: B:48:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:49:0x00be  */
    /* JADX WARN: Code duplicated, block: B:56:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:71:? A[RETURN, SYNTHETIC] */
    public final p035n1.d[] v(long j2) {
        long j3;
        long j4;
        p035n1.d[] dVarArr;
        long j5;
        long jMax;
        Object[] objArr;
        long j6;
        J1.d[] dVarArr2;
        long j7 = this.f1195m;
        p035n1.d[] dVarArr3 = J1.c.f1233a;
        if (j2 > j7) {
            return dVarArr3;
        }
        long jO = o();
        long j8 = ((long) this.f1196n) + jO;
        int i2 = this.f1191i;
        if (i2 == 0 && this.f1197o > 0) {
            j8++;
        }
        if (this.f1231e != 0 && (dVarArr2 = this.f1230d) != null) {
            for (J1.d dVar : dVarArr2) {
                if (dVar != null) {
                    long j9 = ((x) dVar).f1201a;
                    if (j9 >= 0 && j9 < j8) {
                        j8 = j9;
                    }
                }
            }
        }
        if (j8 <= this.f1195m) {
            return dVarArr3;
        }
        long jO2 = o() + ((long) this.f1196n);
        int iMin = this.f1231e > 0 ? Math.min(this.f1197o, i2 - ((int) (jO2 - j8))) : this.f1197o;
        long j10 = ((long) this.f1197o) + jO2;
        K1.u uVar = w.f1198a;
        if (iMin > 0) {
            dVarArr3 = new p035n1.d[iMin];
            Object[] objArr2 = this.f1193k;
            w1.i.b(objArr2);
            j3 = j8;
            long j11 = jO2;
            long j12 = j11;
            int i3 = 0;
            while (true) {
                if (j12 >= j10) {
                    j4 = j10;
                    dVarArr = dVarArr3;
                    jO2 = j11;
                    break;
                }
                j4 = j10;
                Object obj = objArr2[((int) j12) & (objArr2.length - 1)];
                if (obj != uVar) {
                    w1.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                    t tVar = (t) obj;
                    int i4 = i3 + 1;
                    dVarArr3[i3] = tVar.f1182g;
                    w.a(objArr2, j12, uVar);
                    w.a(objArr2, j11, tVar.f);
                    j6 = 1;
                    jO2 = j11 + 1;
                    if (i4 < iMin) {
                        j11 = jO2;
                        i3 = i4;
                    }
                } else {
                    j6 = 1;
                }
                j12 += j6;
                j10 = j4;
            }
            int i5 = (int) (jO2 - jO);
            if (this.f1231e == 0) {
                j5 = jO2;
            } else {
                j5 = j3;
            }
            jMax = Math.max(this.f1194l, jO2 - ((long) Math.min(this.f1190h, i5)));
            if (i2 == 0 && jMax < j4) {
                objArr = this.f1193k;
                w1.i.b(objArr);
                if (w1.i.a(objArr[((int) jMax) & (objArr.length - 1)], uVar)) {
                    jO2++;
                    jMax++;
                }
            }
            u(jMax, j5, jO2, j4);
            i();
            if (dVarArr.length == 0) {
                return dVarArr;
            }
            return n(dVarArr);
        }
        j3 = j8;
        j4 = j10;
        dVarArr = dVarArr3;
        int i6 = (int) (jO2 - jO);
        if (this.f1231e == 0) {
            j5 = jO2;
        } else {
            j5 = j3;
        }
        jMax = Math.max(this.f1194l, jO2 - ((long) Math.min(this.f1190h, i6)));
        if (i2 == 0) {
            objArr = this.f1193k;
            w1.i.b(objArr);
            if (w1.i.a(objArr[((int) jMax) & (objArr.length - 1)], uVar)) {
                jO2++;
                jMax++;
            }
        }
        u(jMax, j5, jO2, j4);
        i();
        if (dVarArr.length == 0) {
            return dVarArr;
        }
        return n(dVarArr);
    }
}
