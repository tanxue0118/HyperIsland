package p023j;

import p026k.a;
import p028k1.k;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f3000a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f3001b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f3002c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3003d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3004e;
    public int f;

    public v(int i2) {
        this.f3000a = F.f2944a;
        this.f3001b = n.f2971a;
        this.f3002c = a.f3286c;
        if (i2 >= 0) {
            f(F.f(i2));
        } else {
            a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final boolean a(long j2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f3003d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f3000a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j4 = (((long) i3) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                if (this.f3001b[iNumberOfTrailingZeros] == j2) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final boolean b(long j2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f3003d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f3000a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j4 = (((long) i3) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                if (this.f3001b[iNumberOfTrailingZeros] == j2) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        return iNumberOfTrailingZeros >= 0;
    }

    public final int c(long j2) {
        long j3;
        int i2;
        int i3;
        byte b2 = -862048943;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i4 = iHashCode ^ (iHashCode << 16);
        int i5 = i4 >>> 7;
        int i6 = i4 & 127;
        int i7 = this.f3003d;
        int i8 = i5 & i7;
        int i9 = 0;
        while (true) {
            long[] jArr = this.f3000a;
            int i10 = i8 >> 3;
            int i11 = (i8 & 7) << 3;
            long j4 = ((jArr[i10 + 1] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
            long j5 = i6;
            int i12 = i9;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                int iNumberOfTrailingZeros = (i8 + (Long.numberOfTrailingZeros(j7) >> 3)) & i7;
                if (this.f3001b[iNumberOfTrailingZeros] == j2) {
                    return iNumberOfTrailingZeros;
                }
            }
            int i13 = 8;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int iD = d(i5);
                long j8 = 128;
                long j9 = 255;
                if (this.f != 0 || ((this.f3000a[iD >> 3] >> ((iD & 7) << 3)) & 255) == 254) {
                    j3 = j5;
                    i2 = 0;
                } else {
                    int i14 = this.f3003d;
                    if (i14 > 8) {
                        i3 = i5;
                        if (Long.compareUnsigned(((long) this.f3004e) * 32, ((long) i14) * 25) <= 0) {
                            long[] jArr2 = this.f3000a;
                            int i15 = this.f3003d;
                            long[] jArr3 = this.f3001b;
                            Object[] objArr = this.f3002c;
                            F.a(jArr2, i15);
                            int iB = -1;
                            int i16 = 0;
                            while (i16 != i15) {
                                int i17 = i16 >> 3;
                                int i18 = (i16 & 7) << 3;
                                long j10 = (jArr2[i17] >> i18) & 255;
                                if (j10 == j8) {
                                    int i19 = i16;
                                    i16++;
                                    iB = i19;
                                } else if (j10 != 254) {
                                    i16++;
                                } else {
                                    int iHashCode2 = Long.hashCode(jArr3[i16]) * (-862048943);
                                    int i20 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i21 = i20 >>> 7;
                                    int iD2 = d(i21);
                                    int i22 = i21 & i15;
                                    if (((iD2 - i22) & i15) / 8 == ((i16 - i22) & i15) / i13) {
                                        jArr2[i17] = (((long) (i20 & 127)) << i18) | (jArr2[i17] & (~(255 << i18)));
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i16++;
                                        j8 = 128;
                                    } else {
                                        int i23 = iB;
                                        int i24 = iD2 >> 3;
                                        long j11 = jArr2[i24];
                                        int i25 = (iD2 & 7) << 3;
                                        if (((j11 >> i25) & 255) == 128) {
                                            jArr2[i24] = (j11 & (~(255 << i25))) | (((long) (i20 & 127)) << i25);
                                            jArr2[i17] = (jArr2[i17] & (~(255 << i18))) | (128 << i18);
                                            jArr3[iD2] = jArr3[i16];
                                            jArr3[i16] = 0;
                                            objArr[iD2] = objArr[i16];
                                            objArr[i16] = null;
                                            iB = i16;
                                        } else {
                                            int i26 = i16;
                                            jArr2[i24] = (((long) (i20 & 127)) << i25) | (j11 & (~(255 << i25)));
                                            iB = i23 == -1 ? F.b(jArr2, i26 + 1, i15) : i23;
                                            jArr3[iB] = jArr3[iD2];
                                            jArr3[iD2] = jArr3[i26];
                                            jArr3[i26] = jArr3[iB];
                                            objArr[iB] = objArr[iD2];
                                            objArr[iD2] = objArr[i26];
                                            objArr[i26] = objArr[iB];
                                            i16 = i26 - 1;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i16++;
                                        j8 = 128;
                                        i13 = 8;
                                    }
                                }
                            }
                            i2 = 0;
                            this.f = F.c(this.f3003d) - this.f3004e;
                        }
                        j3 = j5;
                        iD = d(i3);
                    } else {
                        i3 = i5;
                    }
                    i2 = 0;
                    int iD3 = F.d(this.f3003d);
                    long[] jArr4 = this.f3000a;
                    long[] jArr5 = this.f3001b;
                    Object[] objArr2 = this.f3002c;
                    int i27 = this.f3003d;
                    f(iD3);
                    long[] jArr6 = this.f3000a;
                    long[] jArr7 = this.f3001b;
                    Object[] objArr3 = this.f3002c;
                    int i28 = this.f3003d;
                    int i29 = 0;
                    while (i29 < i27) {
                        if (((jArr4[i29 >> 3] >> ((i29 & 7) << 3)) & j9) < 128) {
                            long j12 = jArr5[i29];
                            int iHashCode3 = Long.hashCode(j12) * (-862048943);
                            int i30 = iHashCode3 ^ (iHashCode3 << 16);
                            int iD4 = d(i30 >>> 7);
                            int i31 = iD4 >> 3;
                            int i32 = (iD4 & 7) << 3;
                            long j13 = (((long) (i30 & 127)) << i32) | (jArr6[i31] & (~(255 << i32)));
                            jArr6[i31] = j13;
                            jArr6[(((iD4 - 7) & i28) + (i28 & 7)) >> 3] = j13;
                            jArr7[iD4] = j12;
                            objArr3[iD4] = objArr2[i29];
                        }
                        i29++;
                        jArr4 = jArr4;
                        jArr5 = jArr5;
                        j5 = j5;
                        j9 = 255;
                    }
                    j3 = j5;
                    iD = d(i3);
                }
                this.f3004e++;
                int i33 = this.f;
                long[] jArr8 = this.f3000a;
                int i34 = iD >> 3;
                long j14 = jArr8[i34];
                int i35 = (iD & 7) << 3;
                this.f = i33 - (((j14 >> i35) & 255) != 128 ? i2 : 1);
                int i36 = this.f3003d;
                long j15 = ((~(255 << i35)) & j14) | (j3 << i35);
                jArr8[i34] = j15;
                jArr8[(((iD - 7) & i36) + (i36 & 7)) >> 3] = j15;
                return iD;
            }
            i9 = i12 + 8;
            i8 = (i8 + i9) & i7;
            i5 = i5;
            b2 = b2;
        }
    }

    public final int d(int i2) {
        int i3 = this.f3003d;
        int i4 = i2 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.f3000a;
            int i6 = i4 >> 3;
            int i7 = (i4 & 7) << 3;
            long j2 = ((jArr[i6 + 1] << (64 - i7)) & ((-i7) >> 63)) | (jArr[i6] >>> i7);
            long j3 = j2 & ((~j2) << 7) & (-9187201950435737472L);
            if (j3 != 0) {
                return (i4 + (Long.numberOfTrailingZeros(j3) >> 3)) & i3;
            }
            i5 += 8;
            i4 = (i4 + i5) & i3;
        }
    }

    public final Object e(long j2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f3003d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f3000a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j4 = (((long) i3) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                if (this.f3001b[iNumberOfTrailingZeros] == j2) {
                    break loop0;
                }
            }
            if ((j3 & ((~j3) << 6) & (-9187201950435737472L)) != 0) {
                iNumberOfTrailingZeros = -1;
                break;
            }
            i6 += 8;
            i5 = (i5 + i6) & i4;
        }
        if (iNumberOfTrailingZeros >= 0) {
            return this.f3002c[iNumberOfTrailingZeros];
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:32:0x006f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:33:0x0071 A[LOOP:0: B:14:0x0023->B:33:0x0071, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:35:0x0074 A[EDGE_INSN: B:35:0x0074->B:34:0x0074 BREAK  A[LOOP:0: B:14:0x0023->B:33:0x0071], SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof v)) {
            return false;
        }
        v vVar = (v) obj;
        if (vVar.f3004e != this.f3004e) {
            return false;
        }
        long[] jArr = this.f3001b;
        Object[] objArr = this.f3002c;
        long[] jArr2 = this.f3000a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr2[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i2 != length) {
                        break;
                        break;
                    }
                    i2++;
                } else {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            int i5 = (i2 << 3) + i4;
                            long j3 = jArr[i5];
                            Object obj2 = objArr[i5];
                            if (obj2 == null) {
                                if (vVar.e(j3) != null || !vVar.b(j3)) {
                                    return false;
                                }
                            } else if (!obj2.equals(vVar.e(j3))) {
                                return false;
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        break;
                    }
                    if (i2 != length) {
                        break;
                    }
                    i2++;
                }
            }
        }
        return true;
    }

    public final void f(int i2) {
        long[] jArr;
        int iMax = i2 > 0 ? Math.max(7, F.e(i2)) : 0;
        this.f3003d = iMax;
        if (iMax == 0) {
            jArr = F.f2944a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.g0(jArr);
        }
        this.f3000a = jArr;
        int i3 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j2)) | j2;
        this.f = F.c(this.f3003d) - this.f3004e;
        this.f3001b = new long[iMax];
        this.f3002c = new Object[iMax];
    }

    public final int hashCode() {
        long[] jArr = this.f3001b;
        Object[] objArr = this.f3002c;
        long[] jArr2 = this.f3000a;
        int length = jArr2.length - 2;
        int i2 = 0;
        if (length >= 0) {
            int i3 = 0;
            int iHashCode = 0;
            while (true) {
                long j2 = jArr2[i3];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i4 = 8 - ((~(i3 - length)) >>> 31);
                    for (int i5 = 0; i5 < i4; i5++) {
                        if ((255 & j2) < 128) {
                            int i6 = (i3 << 3) + i5;
                            long j3 = jArr[i6];
                            Object obj = objArr[i6];
                            iHashCode += (obj != null ? obj.hashCode() : 0) ^ Long.hashCode(j3);
                        }
                        j2 >>= 8;
                    }
                    if (i4 != 8) {
                        return iHashCode;
                    }
                }
                if (i3 != length) {
                    i3++;
                } else {
                    i2 = iHashCode;
                }
            }
        }
        return i2;
    }

    public final String toString() {
        int i2;
        int i3;
        if (this.f3004e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.f3001b;
        Object[] objArr = this.f3002c;
        long[] jArr2 = this.f3000a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i4 = 0;
            int i5 = 0;
            while (true) {
                long j2 = jArr2[i4];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i6 = 8 - ((~(i4 - length)) >>> 31);
                    int i7 = 0;
                    while (i7 < i6) {
                        if ((255 & j2) < 128) {
                            int i8 = (i4 << 3) + i7;
                            i3 = i4;
                            long j3 = jArr[i8];
                            Object obj = objArr[i8];
                            sb.append(j3);
                            sb.append("=");
                            if (obj == this) {
                                obj = "(this)";
                            }
                            sb.append(obj);
                            i5++;
                            if (i5 < this.f3004e) {
                                sb.append(", ");
                            }
                        } else {
                            i3 = i4;
                        }
                        j2 >>= 8;
                        i7++;
                        i4 = i3;
                    }
                    int i9 = i4;
                    if (i6 != 8) {
                        break;
                    }
                    i2 = i9;
                } else {
                    i2 = i4;
                }
                if (i2 == length) {
                    break;
                }
                i4 = i2 + 1;
            }
        }
        sb.append('}');
        String string = sb.toString();
        i.d(string, "s.append('}').toString()");
        return string;
    }

    public /* synthetic */ v() {
        this(6);
    }
}
