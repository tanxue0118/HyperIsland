package C;

/* JADX INFO: loaded from: classes.dex */
public final class L extends M.A implements X0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v1.a f345e;
    public J f = new J();

    public L(v1.a aVar) {
        this.f345e = aVar;
    }

    @Override // M.z
    public final void a(M.B b2) {
        w1.i.c(b2, "null cannot be cast to non-null type androidx.compose.runtime.DerivedSnapshotState.ResultRecord<T of androidx.compose.runtime.DerivedSnapshotState>");
        this.f = (J) b2;
    }

    @Override // M.z
    public final M.B b() {
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0156 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:111:0x009d A[EDGE_INSN: B:111:0x009d->B:34:0x009d BREAK  A[LOOP:1: B:18:0x004b->B:33:0x0099], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:32:0x0097 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0099 A[Catch: all -> 0x003a, LOOP:1: B:18:0x004b->B:33:0x0099, LOOP_END, TryCatch #2 {all -> 0x003a, blocks: (B:10:0x0025, B:12:0x0031, B:15:0x003d, B:18:0x004b, B:20:0x005b, B:22:0x0067, B:24:0x0071, B:26:0x0087, B:29:0x008e, B:33:0x0099, B:34:0x009d), top: B:105:0x0025 }] */
    public final J g(J j2, M.h hVar, boolean z2, v1.a aVar) {
        int i2;
        M.h hVarK;
        M.B bM;
        J j3;
        K.b bVar;
        int i3;
        int i4 = 0;
        if (!j2.c(this, hVar)) {
            p023j.y yVar = new p023j.y();
            A0.o oVar = T0.f407a;
            K.b bVar2 = (K.b) oVar.e();
            if (bVar2 == null) {
                i2 = 0;
                bVar2 = new K.b(0);
                oVar.n(bVar2);
            } else {
                i2 = 0;
            }
            int i5 = bVar2.f1288a;
            E.d dVarX = C0006d.x();
            int i6 = dVarX.f;
            if (i6 > 0) {
                Object[] objArr = dVarX.f706d;
                int i7 = i2;
                do {
                    ((C0032q) objArr[i7]).b();
                    i7++;
                } while (i7 < i6);
            }
            try {
                bVar2.f1288a = i5 + 1;
                Object objD = M.u.d(aVar, new K(this, bVar2, yVar, i5));
                bVar2.f1288a = i5;
                int i8 = dVarX.f;
                if (i8 > 0) {
                    Object[] objArr2 = dVarX.f706d;
                    do {
                        ((C0032q) objArr2[i2]).a();
                        i2++;
                    } while (i2 < i8);
                }
                Object obj = M.p.f1419b;
                synchronized (obj) {
                    hVarK = M.p.k();
                    J j4 = this.f;
                    synchronized (obj) {
                        bM = M.p.m(j4, this);
                        bM.a(j4);
                        bM.f1365a = hVarK.d();
                    }
                    bVar = (K.b) T0.f407a.e();
                    if (bVar != null && bVar.f1288a == 0) {
                        M.p.k().m();
                        synchronized (obj) {
                            M.h hVarK2 = M.p.k();
                            j3.f334c = hVarK2.d();
                            j3.f335d = hVarK2.h();
                        }
                    }
                    return j3;
                }
                j3 = (J) bM;
                j3.f336e = yVar;
                j3.f337g = j3.d(this, hVarK);
                j3.f = objD;
                bVar = (K.b) T0.f407a.e();
                if (bVar != null) {
                    M.p.k().m();
                    synchronized (obj) {
                        M.h hVarK3 = M.p.k();
                        j3.f334c = hVarK3.d();
                        j3.f335d = hVarK3.h();
                    }
                }
                return j3;
            } catch (Throwable th) {
                int i9 = dVarX.f;
                if (i9 > 0) {
                    Object[] objArr3 = dVarX.f706d;
                    do {
                        ((C0032q) objArr3[i2]).a();
                        i2++;
                    } while (i2 < i9);
                }
                throw th;
            }
        }
        if (z2) {
            E.d dVarX2 = C0006d.x();
            int i10 = dVarX2.f;
            if (i10 > 0) {
                Object[] objArr4 = dVarX2.f706d;
                int i11 = 0;
                do {
                    ((C0032q) objArr4[i11]).b();
                    i11++;
                } while (i11 < i10);
            }
            try {
                p023j.y yVar2 = j2.f336e;
                A0.o oVar2 = T0.f407a;
                K.b bVar3 = (K.b) oVar2.e();
                if (bVar3 == null) {
                    bVar3 = new K.b(0);
                    oVar2.n(bVar3);
                }
                int i12 = bVar3.f1288a;
                Object[] objArr5 = yVar2.f3016b;
                int[] iArr = yVar2.f3017c;
                long[] jArr = yVar2.f3015a;
                int length = jArr.length - 2;
                if (length >= 0) {
                    int i13 = 0;
                    while (true) {
                        long j5 = jArr[i13];
                        if ((((~j5) << 7) & j5 & (-9187201950435737472L)) == -9187201950435737472L) {
                            if (i13 != length) {
                                break;
                                break;
                            }
                            i13++;
                            i4 = 0;
                        } else {
                            int i14 = 8;
                            int i15 = 8 - ((~(i13 - length)) >>> 31);
                            int i16 = i4;
                            while (i16 < i15) {
                                if ((j5 & 255) < 128) {
                                    int i17 = (i13 << 3) + i16;
                                    M.z zVar = (M.z) objArr5[i17];
                                    bVar3.f1288a = i12 + iArr[i17];
                                    v1.c cVarF = hVar.f();
                                    if (cVarF != null) {
                                        cVarF.j(zVar);
                                    }
                                    i3 = 8;
                                } else {
                                    i3 = i14;
                                }
                                j5 >>= i3;
                                i16++;
                                i14 = i3;
                            }
                            if (i15 != i14) {
                                break;
                            }
                            if (i13 != length) {
                                break;
                            }
                            i13++;
                            i4 = 0;
                        }
                    }
                }
                bVar3.f1288a = i12;
                int i18 = dVarX2.f;
                if (i18 > 0) {
                    Object[] objArr6 = dVarX2.f706d;
                    int i19 = 0;
                    do {
                        ((C0032q) objArr6[i19]).a();
                        i19++;
                    } while (i19 < i18);
                }
            } catch (Throwable th2) {
                int i20 = dVarX2.f;
                if (i20 > 0) {
                    Object[] objArr7 = dVarX2.f706d;
                    int i21 = 0;
                    do {
                        ((C0032q) objArr7[i21]).a();
                        i21++;
                    } while (i21 < i20);
                }
                throw th2;
            }
        }
        return j2;
    }

    @Override // C.X0
    public final Object getValue() {
        v1.c cVarF = M.p.k().f();
        if (cVarF != null) {
            cVarF.j(this);
        }
        M.h hVarK = M.p.k();
        return g((J) M.p.j(this.f, hVarK), hVarK, true, this.f345e).f;
    }

    public final J h() {
        M.h hVarK = M.p.k();
        return g((J) M.p.j(this.f, hVarK), hVarK, false, this.f345e);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("DerivedState(value=");
        J j2 = (J) M.p.i(this.f);
        sb.append(j2.c(this, M.p.k()) ? String.valueOf(j2.f) : "<Not calculated>");
        sb.append(")@");
        sb.append(hashCode());
        return sb.toString();
    }
}
