package C;

/* JADX INFO: loaded from: classes.dex */
public final class J extends M.B {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final Object f333h = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public p023j.y f336e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f337g;

    public J() {
        p023j.y yVar = p023j.E.f2943a;
        w1.i.c(yVar, "null cannot be cast to non-null type androidx.collection.ObjectIntMap<K of androidx.collection.ObjectIntMapKt.emptyObjectIntMap>");
        this.f336e = yVar;
        this.f = f333h;
    }

    @Override // M.B
    public final void a(M.B b2) {
        w1.i.c(b2, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState.ResultRecord>");
        J j2 = (J) b2;
        this.f336e = j2.f336e;
        this.f = j2.f;
        this.f337g = j2.f337g;
    }

    @Override // M.B
    public final M.B b() {
        return new J();
    }

    public final boolean c(L l2, M.h hVar) {
        boolean z2;
        boolean z3;
        Object obj = M.p.f1419b;
        synchronized (obj) {
            z2 = true;
            z3 = (this.f334c == hVar.d() && this.f335d == hVar.h()) ? false : true;
        }
        if (this.f == f333h || (z3 && this.f337g != d(l2, hVar))) {
            z2 = false;
        }
        if (z2 && z3) {
            synchronized (obj) {
                this.f334c = hVar.d();
                this.f335d = hVar.h();
            }
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00a3 A[DONT_INVERT, PHI: r10
  0x00a3: PHI (r10v2 int) = (r10v1 int), (r10v4 int) binds: [B:18:0x0040, B:38:0x009e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5 A[LOOP:1: B:17:0x0033->B:42:0x00a5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:69:0x00a1 A[EDGE_INSN: B:69:0x00a1->B:40:0x00a1 BREAK  A[LOOP:1: B:17:0x0033->B:42:0x00a5], SYNTHETIC] */
    public final int d(L l2, M.h hVar) {
        p023j.y yVar;
        int i2;
        int i3;
        M.B bJ;
        synchronized (M.p.f1419b) {
            yVar = this.f336e;
        }
        char c2 = 7;
        if (yVar.f3019e == 0) {
            return 7;
        }
        E.d dVarX = C0006d.x();
        int i4 = dVarX.f;
        int i5 = 1;
        int i6 = 0;
        if (i4 > 0) {
            Object[] objArr = dVarX.f706d;
            int i7 = 0;
            do {
                ((C0032q) objArr[i7]).b();
                i7++;
            } while (i7 < i4);
        }
        try {
            Object[] objArr2 = yVar.f3016b;
            int[] iArr = yVar.f3017c;
            long[] jArr = yVar.f3015a;
            int length = jArr.length - 2;
            if (length >= 0) {
                int iIdentityHashCode = 7;
                int i8 = 0;
                while (true) {
                    long j2 = jArr[i8];
                    if ((((~j2) << c2) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                        if (i8 != length) {
                            break;
                            break;
                        }
                        i8++;
                        c2 = 7;
                        i5 = 1;
                    } else {
                        int i9 = 8;
                        int i10 = 8 - ((~(i8 - length)) >>> 31);
                        int i11 = 0;
                        while (i11 < i10) {
                            if ((j2 & 255) < 128) {
                                int i12 = (i8 << 3) + i11;
                                M.z zVar = (M.z) objArr2[i12];
                                if (iArr[i12] == i5) {
                                    if (zVar instanceof L) {
                                        L l3 = (L) zVar;
                                        bJ = l3.g((J) M.p.j(l3.f, hVar), hVar, false, l3.f345e);
                                    } else {
                                        bJ = M.p.j(zVar.b(), hVar);
                                    }
                                    iIdentityHashCode = (((iIdentityHashCode * 31) + System.identityHashCode(bJ)) * 31) + bJ.f1365a;
                                }
                                i3 = 8;
                            } else {
                                i3 = i9;
                            }
                            j2 >>= i3;
                            i11++;
                            i9 = i3;
                            i5 = 1;
                        }
                        if (i10 != i9) {
                            break;
                        }
                        if (i8 != length) {
                            break;
                        }
                        i8++;
                        c2 = 7;
                        i5 = 1;
                    }
                }
                i2 = iIdentityHashCode;
            } else {
                i2 = 7;
            }
            int i13 = dVarX.f;
            if (i13 <= 0) {
                return i2;
            }
            Object[] objArr3 = dVarX.f706d;
            do {
                ((C0032q) objArr3[i6]).a();
                i6++;
            } while (i6 < i13);
            return i2;
        } catch (Throwable th) {
            int i14 = dVarX.f;
            if (i14 > 0) {
                Object[] objArr4 = dVarX.f706d;
                do {
                    ((C0032q) objArr4[i6]).a();
                    i6++;
                } while (i6 < i14);
            }
            throw th;
        }
    }
}
