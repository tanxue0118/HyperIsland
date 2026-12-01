package p024j0;

import C.A0;
import java.util.Map;
import p000a.a;
import p018h0.f;
import p018h0.k;
import p018h0.o;
import p018h0.p;
import p018h0.v;
import p023j.F;
import p023j.x;
import p027k0.C0234w;
import v1.c;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public abstract class K extends v implements p, P {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public boolean f3113i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f3114j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3115k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final k f3116l = new k(0, this);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public x f3117m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public x f3118n;

    public static void o0(X x2) {
        A a2;
        X x3 = x2.f3169p;
        C0190z c0190z = x3 != null ? x3.f3168o : null;
        C0190z c0190z2 = x2.f3168o;
        if (!i.a(c0190z, c0190z2)) {
            c0190z2.f3239A.f3096q.f3076v.f();
            return;
        }
        InterfaceC0166a interfaceC0166aP = c0190z2.f3239A.f3096q.p();
        if (interfaceC0166aP == null || (a2 = ((G) interfaceC0166aP).f3076v) == null) {
            return;
        }
        a2.f();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p018h0.p
    public final o I(int i2, int i3, Map map, c cVar) {
        if ((i2 & (-16777216)) == 0 && ((-16777216) & i3) == 0) {
            M.k kVar = new M.k();
            kVar.f1402d = i2;
            kVar.f1403e = i3;
            kVar.f = map;
            kVar.f1404g = (j) cVar;
            kVar.f1405h = this;
            return kVar;
        }
        a.T("Size(" + i2 + " x " + i3 + ") is out of range. Each dimension must be between 0 and 16777215.");
        throw null;
    }

    public abstract int X(f fVar);

    public final void Y(h0 h0Var) {
        x xVar;
        x xVar2;
        K kM0;
        f0 snapshotObserver;
        Object[] objArr;
        float[] fArr;
        long[] jArr;
        x xVar3;
        long[] jArr2;
        int i2;
        int i3;
        long j2;
        int i4;
        int i5;
        int i6;
        long j3;
        int i7;
        int i8;
        float[] fArr2;
        int i9;
        float[] fArr3;
        if (this.f3115k || h0Var.f3204d.d() == null) {
            return;
        }
        x xVar4 = this.f3118n;
        if (xVar4 == null) {
            xVar4 = new x();
            this.f3118n = xVar4;
        }
        x xVar5 = this.f3117m;
        if (xVar5 == null) {
            xVar5 = new x();
            this.f3117m = xVar5;
        }
        Object[] objArr2 = xVar5.f3011b;
        float[] fArr4 = xVar5.f3012c;
        long[] jArr3 = xVar5.f3010a;
        int length = jArr3.length - 2;
        char c2 = 7;
        long j4 = -9187201950435737472L;
        int i10 = 8;
        if (length >= 0) {
            int i11 = 0;
            while (true) {
                long j5 = jArr3[i11];
                if ((((~j5) << c2) & j5 & j4) != j4) {
                    int i12 = 8 - ((~(i11 - length)) >>> 31);
                    int i13 = 0;
                    while (i13 < i12) {
                        if ((j5 & 255) < 128) {
                            int i14 = (i11 << 3) + i13;
                            Object obj = objArr2[i14];
                            float f = fArr4[i14];
                            int iHashCode = (obj != null ? obj.hashCode() : 0) * (-862048943);
                            int i15 = iHashCode ^ (iHashCode << 16);
                            int i16 = i15 >>> 7;
                            int i17 = i15 & 127;
                            int i18 = xVar4.f3013d;
                            int i19 = i16 & i18;
                            int i20 = 0;
                            while (true) {
                                long[] jArr4 = xVar4.f3010a;
                                int i21 = i19 >> 3;
                                jArr2 = jArr3;
                                int i22 = (i19 & 7) << 3;
                                long j6 = (jArr4[i21] >>> i22) | ((jArr4[i21 + 1] << (64 - i22)) & ((-i22) >> 63));
                                long j7 = i17;
                                i4 = i12;
                                i5 = i13;
                                long j8 = j6 ^ (j7 * 72340172838076673L);
                                long j9 = (j8 - 72340172838076673L) & (~j8) & (-9187201950435737472L);
                                while (j9 != 0) {
                                    int iNumberOfTrailingZeros = (i19 + (Long.numberOfTrailingZeros(j9) >> 3)) & i18;
                                    int i23 = i17;
                                    if (i.a(xVar4.f3011b[iNumberOfTrailingZeros], obj)) {
                                        xVar3 = xVar4;
                                        xVar5 = xVar5;
                                        i2 = length;
                                        i6 = i11;
                                        j2 = j5;
                                        i7 = iNumberOfTrailingZeros;
                                        break;
                                    }
                                    j9 &= j9 - 1;
                                    i17 = i23;
                                }
                                int i24 = i17;
                                if ((j6 & ((~j6) << 6) & (-9187201950435737472L)) != 0) {
                                    int iB = xVar4.b(i16);
                                    if (xVar4.f != 0 || ((xVar4.f3010a[iB >> 3] >> ((iB & 7) << 3)) & 255) == 254) {
                                        j3 = j7;
                                        xVar3 = xVar4;
                                        xVar5 = xVar5;
                                        i2 = length;
                                        i6 = i11;
                                        j2 = j5;
                                    } else {
                                        int i25 = xVar4.f3013d;
                                        if (i25 <= 8 || Long.compareUnsigned(((long) xVar4.f3014e) * 32, ((long) i25) * 25) > 0) {
                                            j3 = j7;
                                            xVar3 = xVar4;
                                            i2 = length;
                                            i8 = i16;
                                            i6 = i11;
                                            j2 = j5;
                                            int i26 = 0;
                                            int iD = F.d(xVar3.f3013d);
                                            long[] jArr5 = xVar3.f3010a;
                                            Object[] objArr3 = xVar3.f3011b;
                                            float[] fArr5 = xVar3.f3012c;
                                            int i27 = xVar3.f3013d;
                                            xVar3.d(iD);
                                            long[] jArr6 = xVar3.f3010a;
                                            Object[] objArr4 = xVar3.f3011b;
                                            float[] fArr6 = xVar3.f3012c;
                                            int i28 = xVar3.f3013d;
                                            int i29 = 0;
                                            while (i29 < i27) {
                                                if (((jArr5[i29 >> 3] >> ((i29 & 7) << 3)) & 255) < 128) {
                                                    Object obj2 = objArr3[i29];
                                                    int iHashCode2 = (obj2 != null ? obj2.hashCode() : i26) * (-862048943);
                                                    int i30 = iHashCode2 ^ (iHashCode2 << 16);
                                                    int iB2 = xVar3.b(i30 >>> 7);
                                                    fArr2 = fArr6;
                                                    long j10 = i30 & 127;
                                                    int i31 = iB2 >> 3;
                                                    int i32 = (iB2 & 7) << 3;
                                                    long j11 = (jArr6[i31] & (~(255 << i32))) | (j10 << i32);
                                                    jArr6[i31] = j11;
                                                    jArr6[(((iB2 - 7) & i28) + (i28 & 7)) >> 3] = j11;
                                                    objArr4[iB2] = obj2;
                                                    fArr2[iB2] = fArr5[i29];
                                                } else {
                                                    fArr2 = fArr6;
                                                }
                                                i29++;
                                                fArr6 = fArr2;
                                                jArr5 = jArr5;
                                                objArr3 = objArr3;
                                                i26 = 0;
                                            }
                                        } else {
                                            long[] jArr7 = xVar4.f3010a;
                                            int i33 = xVar4.f3013d;
                                            Object[] objArr5 = xVar4.f3011b;
                                            float[] fArr7 = xVar4.f3012c;
                                            F.a(jArr7, i33);
                                            int iB3 = -1;
                                            int i34 = 0;
                                            while (i34 != i33) {
                                                int i35 = i34 >> 3;
                                                int i36 = (i34 & 7) << 3;
                                                long j12 = (jArr7[i35] >> i36) & 255;
                                                if (j12 == 128) {
                                                    int i37 = i34;
                                                    i34++;
                                                    iB3 = i37;
                                                } else if (j12 != 254) {
                                                    i34++;
                                                } else {
                                                    Object obj3 = objArr5[i34];
                                                    int iHashCode3 = (obj3 != null ? obj3.hashCode() : 0) * (-862048943);
                                                    int i38 = iHashCode3 ^ (iHashCode3 << 16);
                                                    int i39 = i38 >>> 7;
                                                    int iB4 = xVar4.b(i39);
                                                    int i40 = i39 & i33;
                                                    int i41 = length;
                                                    if (((iB4 - i40) & i33) / 8 == ((i34 - i40) & i33) / 8) {
                                                        jArr7[i35] = (jArr7[i35] & (~(255 << i36))) | (((long) (i38 & 127)) << i36);
                                                        jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                        i34++;
                                                        i11 = i11;
                                                        length = i41;
                                                        j5 = j5;
                                                        j7 = j7;
                                                    } else {
                                                        long j13 = j7;
                                                        int i42 = i11;
                                                        long j14 = j5;
                                                        int i43 = iB4 >> 3;
                                                        long j15 = jArr7[i43];
                                                        int i44 = (iB4 & 7) << 3;
                                                        if (((j15 >> i44) & 255) == 128) {
                                                            jArr7[i43] = ((~(255 << i44)) & j15) | (((long) (i38 & 127)) << i44);
                                                            jArr7[i35] = (jArr7[i35] & (~(255 << i36))) | (128 << i36);
                                                            objArr5[iB4] = objArr5[i34];
                                                            objArr5[i34] = null;
                                                            fArr7[iB4] = fArr7[i34];
                                                            fArr7[i34] = 0.0f;
                                                            i9 = i16;
                                                            fArr3 = fArr7;
                                                            iB3 = i34;
                                                        } else {
                                                            i9 = i16;
                                                            fArr3 = fArr7;
                                                            jArr7[i43] = (((long) (i38 & 127)) << i44) | (j15 & (~(255 << i44)));
                                                            if (iB3 == -1) {
                                                                iB3 = F.b(jArr7, i34 + 1, i33);
                                                            }
                                                            objArr5[iB3] = objArr5[iB4];
                                                            objArr5[iB4] = objArr5[i34];
                                                            objArr5[i34] = objArr5[iB3];
                                                            fArr3[iB3] = fArr3[iB4];
                                                            fArr3[iB4] = fArr3[i34];
                                                            fArr3[i34] = fArr3[iB3];
                                                            i34--;
                                                        }
                                                        jArr7[jArr7.length - 1] = (jArr7[0] & 72057594037927935L) | Long.MIN_VALUE;
                                                        i34++;
                                                        fArr7 = fArr3;
                                                        i11 = i42;
                                                        xVar4 = xVar4;
                                                        length = i41;
                                                        j5 = j14;
                                                        j7 = j13;
                                                        i16 = i9;
                                                    }
                                                }
                                            }
                                            j3 = j7;
                                            xVar3 = xVar4;
                                            i2 = length;
                                            i8 = i16;
                                            i6 = i11;
                                            j2 = j5;
                                            xVar3.f = F.c(xVar3.f3013d) - xVar3.f3014e;
                                        }
                                        iB = xVar3.b(i8);
                                    }
                                    xVar3.f3014e++;
                                    int i45 = xVar3.f;
                                    long[] jArr8 = xVar3.f3010a;
                                    int i46 = iB >> 3;
                                    long j16 = jArr8[i46];
                                    int i47 = (iB & 7) << 3;
                                    xVar3.f = i45 - (((j16 >> i47) & 255) != 128 ? 0 : 1);
                                    int i48 = xVar3.f3013d;
                                    long j17 = (j16 & (~(255 << i47))) | (j3 << i47);
                                    jArr8[i46] = j17;
                                    jArr8[(((iB - 7) & i48) + (i48 & 7)) >> 3] = j17;
                                    i7 = ~iB;
                                    break;
                                }
                                i20 += 8;
                                i19 = (i19 + i20) & i18;
                                xVar4 = xVar4;
                                i12 = i4;
                                jArr3 = jArr2;
                                i17 = i24;
                                i13 = i5;
                            }
                            if (i7 < 0) {
                                i7 = ~i7;
                            }
                            xVar3.f3011b[i7] = obj;
                            xVar3.f3012c[i7] = f;
                            i3 = 8;
                        } else {
                            xVar3 = xVar4;
                            xVar5 = xVar5;
                            jArr2 = jArr3;
                            i2 = length;
                            i3 = i10;
                            j2 = j5;
                            i4 = i12;
                            i5 = i13;
                            i6 = i11;
                        }
                        j5 = j2 >> i3;
                        i10 = i3;
                        i11 = i6;
                        objArr2 = objArr2;
                        fArr4 = fArr4;
                        i12 = i4;
                        jArr3 = jArr2;
                        xVar5 = xVar5;
                        length = i2;
                        i13 = i5 + 1;
                        xVar4 = xVar3;
                    }
                    xVar = xVar4;
                    xVar2 = xVar5;
                    objArr = objArr2;
                    fArr = fArr4;
                    jArr = jArr3;
                    int i49 = length;
                    int i50 = i11;
                    if (i12 != i10) {
                        break;
                    }
                    i11 = i50;
                    length = i49;
                } else {
                    xVar = xVar4;
                    xVar2 = xVar5;
                    objArr = objArr2;
                    fArr = fArr4;
                    jArr = jArr3;
                }
                if (i11 == length) {
                    break;
                }
                i11++;
                xVar4 = xVar;
                objArr2 = objArr;
                fArr4 = fArr;
                jArr3 = jArr;
                xVar5 = xVar2;
                i10 = 8;
                c2 = 7;
                j4 = -9187201950435737472L;
            }
        } else {
            xVar = xVar4;
            xVar2 = xVar5;
        }
        xVar2.a();
        C0234w c0234w = k0().f3257l;
        if (c0234w != null && (snapshotObserver = c0234w.getSnapshotObserver()) != null) {
            snapshotObserver.a(h0Var, I.f, new A0(h0Var, 5, this));
        }
        x xVar6 = xVar2;
        Object[] objArr6 = xVar6.f3011b;
        long[] jArr9 = xVar6.f3010a;
        int length2 = jArr9.length - 2;
        if (length2 >= 0) {
            int i51 = 0;
            while (true) {
                long j18 = jArr9[i51];
                if ((((~j18) << 7) & j18 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i52 = 8 - ((~(i51 - length2)) >>> 31);
                    long j19 = j18;
                    for (int i53 = 0; i53 < i52; i53++) {
                        if ((j19 & 255) < 128) {
                            if (objArr6[(i51 << 3) + i53] != null) {
                                throw new ClassCastException();
                            }
                            if (xVar.c(null) < 0 && (kM0 = m0()) != null) {
                                do {
                                    x xVar7 = kM0.f3117m;
                                    if (xVar7 != null && xVar7.c(null) >= 0) {
                                        break;
                                    } else {
                                        kM0 = kM0.m0();
                                    }
                                } while (kM0 != null);
                            }
                        }
                        j19 >>= 8;
                    }
                    if (i52 != 8) {
                        break;
                    }
                }
                if (i51 == length2) {
                    break;
                } else {
                    i51++;
                }
            }
        }
        xVar.a();
    }

    public final int a0(f fVar) {
        int iX;
        if (i0() && (iX = X(fVar)) != Integer.MIN_VALUE) {
            return iX + ((int) (this.f2763h & 4294967295L));
        }
        return Integer.MIN_VALUE;
    }

    public abstract K e0();

    public abstract p018h0.j h0();

    public abstract boolean i0();

    @Override // p024j0.P
    public final void k(boolean z2) {
        this.f3113i = z2;
    }

    public abstract C0190z k0();

    public abstract o l0();

    public abstract K m0();

    public abstract long n0();

    public abstract void p0();
}
