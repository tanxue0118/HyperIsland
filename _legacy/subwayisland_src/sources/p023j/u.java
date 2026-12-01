package p023j;

import java.util.NoSuchElementException;
import p026k.a;
import p028k1.k;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long[] f2995a = F.f2944a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public long[] f2996b = n.f2971a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int[] f2997c = k.f2968a;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2998d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2999e;
    public int f;

    public u(int i2) {
        if (i2 >= 0) {
            c(F.f(i2));
        } else {
            a.c("Capacity must be a positive value.");
            throw null;
        }
    }

    public final int a(int i2) {
        int i3 = this.f2998d;
        int i4 = i2 & i3;
        int i5 = 0;
        while (true) {
            long[] jArr = this.f2995a;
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

    public final int b(long j2) {
        int iNumberOfTrailingZeros;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i2 = iHashCode ^ (iHashCode << 16);
        int i3 = i2 & 127;
        int i4 = this.f2998d;
        int i5 = (i2 >>> 7) & i4;
        int i6 = 0;
        loop0: while (true) {
            long[] jArr = this.f2995a;
            int i7 = i5 >> 3;
            int i8 = (i5 & 7) << 3;
            long j3 = ((jArr[i7 + 1] << (64 - i8)) & ((-i8) >> 63)) | (jArr[i7] >>> i8);
            long j4 = (((long) i3) * 72340172838076673L) ^ j3;
            for (long j5 = (~j4) & (j4 - 72340172838076673L) & (-9187201950435737472L); j5 != 0; j5 &= j5 - 1) {
                iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j5) >> 3) + i5) & i4;
                if (this.f2996b[iNumberOfTrailingZeros] == j2) {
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
            return this.f2997c[iNumberOfTrailingZeros];
        }
        throw new NoSuchElementException("Cannot find value for key " + j2);
    }

    public final void c(int i2) {
        long[] jArr;
        int iMax = i2 > 0 ? Math.max(7, F.e(i2)) : 0;
        this.f2998d = iMax;
        if (iMax == 0) {
            jArr = F.f2944a;
        } else {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.g0(jArr);
        }
        this.f2995a = jArr;
        int i3 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i3] = (jArr[i3] & (~j2)) | j2;
        this.f = F.c(this.f2998d) - this.f2999e;
        this.f2996b = new long[iMax];
        this.f2997c = new int[iMax];
    }

    public final void d(long j2, int i2) {
        long j3;
        int i3;
        int i4;
        int i5;
        byte b2 = -862048943;
        int iHashCode = Long.hashCode(j2) * (-862048943);
        int i6 = iHashCode ^ (iHashCode << 16);
        int i7 = i6 >>> 7;
        int i8 = i6 & 127;
        int i9 = this.f2998d;
        int i10 = i7 & i9;
        int i11 = 0;
        loop0: while (true) {
            long[] jArr = this.f2995a;
            int i12 = i10 >> 3;
            int i13 = (i10 & 7) << 3;
            long j4 = ((jArr[i12 + 1] << (64 - i13)) & ((-i13) >> 63)) | (jArr[i12] >>> i13);
            long j5 = i8;
            int i14 = i11;
            long j6 = j4 ^ (j5 * 72340172838076673L);
            for (long j7 = (~j6) & (j6 - 72340172838076673L) & (-9187201950435737472L); j7 != 0; j7 &= j7 - 1) {
                int iNumberOfTrailingZeros = (i10 + (Long.numberOfTrailingZeros(j7) >> 3)) & i9;
                if (this.f2996b[iNumberOfTrailingZeros] == j2) {
                    i4 = iNumberOfTrailingZeros;
                    break loop0;
                }
            }
            int i15 = 8;
            if ((((~j4) << 6) & j4 & (-9187201950435737472L)) != 0) {
                int iA = a(i7);
                long j8 = 128;
                long j9 = 255;
                if (this.f != 0 || ((this.f2995a[iA >> 3] >> ((iA & 7) << 3)) & 255) == 254) {
                    j3 = j5;
                    i3 = 0;
                } else {
                    int i16 = this.f2998d;
                    if (i16 > 8) {
                        i5 = i7;
                        if (Long.compareUnsigned(((long) this.f2999e) * 32, ((long) i16) * 25) <= 0) {
                            long[] jArr2 = this.f2995a;
                            int i17 = this.f2998d;
                            long[] jArr3 = this.f2996b;
                            int[] iArr = this.f2997c;
                            F.a(jArr2, i17);
                            int iB = -1;
                            int i18 = 0;
                            while (i18 != i17) {
                                int i19 = i18 >> 3;
                                int i20 = (i18 & 7) << 3;
                                long j10 = (jArr2[i19] >> i20) & 255;
                                if (j10 == j8) {
                                    int i21 = i18;
                                    i18++;
                                    iB = i21;
                                } else if (j10 != 254) {
                                    i18++;
                                } else {
                                    int iHashCode2 = Long.hashCode(jArr3[i18]) * (-862048943);
                                    int i22 = iHashCode2 ^ (iHashCode2 << 16);
                                    int i23 = i22 >>> 7;
                                    int iA2 = a(i23);
                                    int i24 = i23 & i17;
                                    if (((iA2 - i24) & i17) / 8 == ((i18 - i24) & i17) / i15) {
                                        jArr2[i19] = (((long) (i22 & 127)) << i20) | (jArr2[i19] & (~(255 << i20)));
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i18++;
                                        j8 = 128;
                                    } else {
                                        int i25 = iB;
                                        int i26 = iA2 >> 3;
                                        long j11 = jArr2[i26];
                                        int i27 = (iA2 & 7) << 3;
                                        if (((j11 >> i27) & 255) == 128) {
                                            jArr2[i26] = (j11 & (~(255 << i27))) | (((long) (i22 & 127)) << i27);
                                            jArr2[i19] = (jArr2[i19] & (~(255 << i20))) | (128 << i20);
                                            jArr3[iA2] = jArr3[i18];
                                            jArr3[i18] = 0;
                                            iArr[iA2] = iArr[i18];
                                            iArr[i18] = 0;
                                            iB = i18;
                                        } else {
                                            int i28 = i18;
                                            jArr2[i26] = (((long) (i22 & 127)) << i27) | (j11 & (~(255 << i27)));
                                            iB = i25 == -1 ? F.b(jArr2, i28 + 1, i17) : i25;
                                            jArr3[iB] = jArr3[iA2];
                                            jArr3[iA2] = jArr3[i28];
                                            jArr3[i28] = jArr3[iB];
                                            iArr[iB] = iArr[iA2];
                                            iArr[iA2] = iArr[i28];
                                            iArr[i28] = iArr[iB];
                                            i18 = i28 - 1;
                                        }
                                        jArr2[jArr2.length - 1] = (jArr2[0] & 72057594037927935L) | Long.MIN_VALUE;
                                        i18++;
                                        j8 = 128;
                                        i15 = 8;
                                    }
                                }
                            }
                            i3 = 0;
                            this.f = F.c(this.f2998d) - this.f2999e;
                        }
                        j3 = j5;
                        iA = a(i5);
                    } else {
                        i5 = i7;
                    }
                    i3 = 0;
                    int iD = F.d(this.f2998d);
                    long[] jArr4 = this.f2995a;
                    long[] jArr5 = this.f2996b;
                    int[] iArr2 = this.f2997c;
                    int i29 = this.f2998d;
                    c(iD);
                    long[] jArr6 = this.f2995a;
                    long[] jArr7 = this.f2996b;
                    int[] iArr3 = this.f2997c;
                    int i30 = this.f2998d;
                    int i31 = 0;
                    while (i31 < i29) {
                        if (((jArr4[i31 >> 3] >> ((i31 & 7) << 3)) & j9) < 128) {
                            long j12 = jArr5[i31];
                            int iHashCode3 = Long.hashCode(j12) * (-862048943);
                            int i32 = iHashCode3 ^ (iHashCode3 << 16);
                            int iA3 = a(i32 >>> 7);
                            int i33 = iA3 >> 3;
                            int i34 = (iA3 & 7) << 3;
                            long j13 = (((long) (i32 & 127)) << i34) | (jArr6[i33] & (~(255 << i34)));
                            jArr6[i33] = j13;
                            jArr6[(((iA3 - 7) & i30) + (i30 & 7)) >> 3] = j13;
                            jArr7[iA3] = j12;
                            iArr3[iA3] = iArr2[i31];
                        }
                        i31++;
                        jArr4 = jArr4;
                        jArr5 = jArr5;
                        j5 = j5;
                        j9 = 255;
                    }
                    j3 = j5;
                    iA = a(i5);
                }
                this.f2999e++;
                int i35 = this.f;
                long[] jArr8 = this.f2995a;
                int i36 = iA >> 3;
                long j14 = jArr8[i36];
                int i37 = (iA & 7) << 3;
                this.f = i35 - (((j14 >> i37) & 255) != 128 ? i3 : 1);
                int i38 = this.f2998d;
                long j15 = (j14 & (~(255 << i37))) | (j3 << i37);
                jArr8[i36] = j15;
                jArr8[(((iA - 7) & i38) + (i38 & 7)) >> 3] = j15;
                i4 = ~iA;
                break;
            }
            i11 = i14 + 8;
            i10 = (i10 + i11) & i9;
            i7 = i7;
            b2 = b2;
        }
        if (i4 < 0) {
            i4 = ~i4;
        }
        this.f2996b[i4] = j2;
        this.f2997c[i4] = i2;
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x005e A[LOOP:0: B:14:0x0023->B:26:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:30:0x0061 A[SYNTHETIC] */
    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (uVar.f2999e != this.f2999e) {
            return false;
        }
        long[] jArr = this.f2996b;
        int[] iArr = this.f2997c;
        long[] jArr2 = this.f2995a;
        int length = jArr2.length - 2;
        if (length >= 0) {
            int i2 = 0;
            while (true) {
                long j2 = jArr2[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (iArr[i5] != uVar.b(jArr[i5])) {
                                return false;
                            }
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
        return true;
    }

    public final int hashCode() {
        long[] jArr = this.f2996b;
        int[] iArr = this.f2997c;
        long[] jArr2 = this.f2995a;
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
                            iHashCode += Integer.hashCode(iArr[i6]) ^ Long.hashCode(j3);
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
        if (this.f2999e == 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder("{");
        long[] jArr = this.f2996b;
        int[] iArr = this.f2997c;
        long[] jArr2 = this.f2995a;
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
                            int i9 = iArr[i8];
                            sb.append(j3);
                            sb.append("=");
                            sb.append(i9);
                            i5++;
                            if (i5 < this.f2999e) {
                                sb.append(", ");
                            }
                        } else {
                            i3 = i4;
                        }
                        j2 >>= 8;
                        i7++;
                        i4 = i3;
                    }
                    int i10 = i4;
                    if (i6 != 8) {
                        break;
                    }
                    i2 = i10;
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
}
