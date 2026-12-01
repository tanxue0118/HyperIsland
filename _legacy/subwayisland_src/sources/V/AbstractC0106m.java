package V;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;

/* JADX INFO: renamed from: V.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0106m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A0.n f1767a = new A0.n(9, false);

    public static final Bitmap.Config A(int i2) {
        if (x.a(i2, 0)) {
            return Bitmap.Config.ARGB_8888;
        }
        if (x.a(i2, 1)) {
            return Bitmap.Config.ALPHA_8;
        }
        if (x.a(i2, 2)) {
            return Bitmap.Config.RGB_565;
        }
        if (x.a(i2, 3)) {
            return Bitmap.Config.RGBA_F16;
        }
        return x.a(i2, 4) ? Bitmap.Config.HARDWARE : Bitmap.Config.ARGB_8888;
    }

    public static void B(float[] fArr, float f, float f2) {
        float f3 = (fArr[8] * 0.0f) + (fArr[4] * f2) + (fArr[0] * f) + fArr[12];
        float f4 = (fArr[9] * 0.0f) + (fArr[5] * f2) + (fArr[1] * f) + fArr[13];
        float f5 = (fArr[10] * 0.0f) + (fArr[6] * f2) + (fArr[2] * f) + fArr[14];
        float f6 = (fArr[11] * 0.0f) + (fArr[7] * f2) + (fArr[3] * f) + fArr[15];
        fArr[12] = f3;
        fArr[13] = f4;
        fArr[14] = f5;
        fArr[15] = f6;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x000d A[PHI: r0
  0x000d: PHI (r0v2 float) = (r0v1 float), (r0v0 float) binds: [B:11:0x001c, B:5:0x000b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x000f  */
    public static final int C(float f, float[] fArr, int i2) {
        float f2 = 0.0f;
        if (f >= 0.0f) {
            f2 = 1.0f;
            if (f > 1.0f) {
                if (f <= 1.0000008f) {
                    f = f2;
                } else {
                    f = Float.NaN;
                }
            }
        } else if (f >= -8.34465E-7f) {
            f = f2;
        } else {
            f = Float.NaN;
        }
        fArr[i2] = f;
        return !Float.isNaN(f) ? 1 : 0;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x014b  */
    /* JADX WARN: Code duplicated, block: B:108:0x0152  */
    /* JADX WARN: Code duplicated, block: B:111:0x015f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:112:0x0161  */
    /* JADX WARN: Code duplicated, block: B:113:0x0164  */
    /* JADX WARN: Code duplicated, block: B:115:0x0168  */
    /* JADX WARN: Code duplicated, block: B:116:0x016a A[PHI: r2
  0x016a: PHI (r2v5 int) = (r2v2 int), (r2v4 int), (r2v0 int) binds: [B:123:0x017f, B:115:0x0168, B:111:0x015f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:117:0x016c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:118:0x016e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:119:0x0170  */
    /* JADX WARN: Code duplicated, block: B:121:0x0178  */
    /* JADX WARN: Code duplicated, block: B:123:0x017f  */
    /* JADX WARN: Code duplicated, block: B:124:0x0181  */
    /* JADX WARN: Code duplicated, block: B:126:0x0187  */
    /* JADX WARN: Code duplicated, block: B:128:0x0190  */
    /* JADX WARN: Code duplicated, block: B:133:0x019d  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a4  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:77:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ff A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0101  */
    /* JADX WARN: Code duplicated, block: B:82:0x0104  */
    /* JADX WARN: Code duplicated, block: B:84:0x0107  */
    /* JADX WARN: Code duplicated, block: B:86:0x010b  */
    /* JADX WARN: Code duplicated, block: B:87:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:88:0x0111 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x0113  */
    /* JADX WARN: Code duplicated, block: B:91:0x011c  */
    /* JADX WARN: Code duplicated, block: B:94:0x0122  */
    /* JADX WARN: Code duplicated, block: B:95:0x0124  */
    /* JADX WARN: Code duplicated, block: B:97:0x012a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0134  */
    public static final long a(float f, float f2, float f3, float f4, W.c cVar) {
        int i2;
        int i3;
        int i4;
        float fB;
        float fA;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        float fB2;
        float fA2;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        float f5;
        int i20 = 31;
        if (cVar.c()) {
            float f6 = f4 < 0.0f ? 0.0f : f4;
            if (f6 > 1.0f) {
                f6 = 1.0f;
            }
            int i21 = ((int) ((f6 * 255.0f) + 0.5f)) << 24;
            float f7 = f < 0.0f ? 0.0f : f;
            if (f7 > 1.0f) {
                f7 = 1.0f;
            }
            int i22 = i21 | (((int) ((f7 * 255.0f) + 0.5f)) << 16);
            float f8 = f2 < 0.0f ? 0.0f : f2;
            if (f8 > 1.0f) {
                f8 = 1.0f;
            }
            int i23 = i22 | (((int) ((f8 * 255.0f) + 0.5f)) << 8);
            f5 = f3 >= 0.0f ? f3 : 0.0f;
            long j2 = ((long) (i23 | ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 255.0f) + 0.5f)))) << 32;
            int i24 = q.f1775h;
            return j2;
        }
        int i25 = W.b.f1852e;
        if (((int) (cVar.f1854b >> 32)) != 3) {
            throw new IllegalArgumentException("Color only works with ColorSpaces with 3 components");
        }
        int i26 = cVar.f1855c;
        if (i26 == -1) {
            throw new IllegalArgumentException("Unknown color space, please use a color space in ColorSpaces");
        }
        float fB3 = cVar.b(0);
        float fA3 = cVar.a(0);
        if (f >= fB3) {
            fB3 = f;
        }
        if (fB3 <= fA3) {
            fA3 = fB3;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(fA3);
        int i27 = iFloatToRawIntBits3 >>> 31;
        int i28 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i29 = iFloatToRawIntBits3 & 8388607;
        if (i28 == 255) {
            i3 = i29 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i28 - 112;
            if (i2 >= 31) {
                i2 = 49;
                i3 = 0;
            } else {
                if (i2 > 0) {
                    int i30 = i29 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i30) + 1) | (i27 << 15);
                    } else {
                        i3 = i30;
                    }
                    short s2 = (short) i4;
                    fB = cVar.b(1);
                    fA = cVar.a(1);
                    if (f2 >= fB) {
                        fB = f2;
                    }
                    if (fB <= fA) {
                        fA = fB;
                    }
                    iFloatToRawIntBits = Float.floatToRawIntBits(fA);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i8 = 49;
                            i10 = 0;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s3 = (short) i11;
                                fB2 = cVar.b(2);
                                fA2 = cVar.a(2);
                                if (f3 >= fB2) {
                                    fB2 = f3;
                                }
                                if (fB2 <= fA2) {
                                    fA2 = fB2;
                                }
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    if (i15 != 0) {
                                        i17 = 512;
                                    } else {
                                        i17 = 0;
                                    }
                                    i18 = (i13 << 15) | (i20 << 10) | i17;
                                } else {
                                    i16 = i14 - 112;
                                    if (i16 >= 31) {
                                        i20 = 49;
                                    } else {
                                        if (i16 <= 0) {
                                            i17 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                            } else {
                                                i20 = i16;
                                            }
                                        } else if (i16 >= -10) {
                                            i19 = (i15 | 8388608) >> (1 - i16);
                                            if ((i19 & 4096) != 0) {
                                                i19 += 8192;
                                            }
                                            i17 = i19 >> 13;
                                            i20 = 0;
                                        } else {
                                            i20 = 0;
                                        }
                                        i18 = (i13 << 15) | (i20 << 10) | i17;
                                    }
                                    i17 = 0;
                                    i18 = (i13 << 15) | (i20 << 10) | i17;
                                }
                                short s4 = (short) i18;
                                f5 = f4 >= 0.0f ? f4 : 0.0f;
                                long j3 = ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s2) & 65535) << 48) | ((((long) s3) & 65535) << 32) | ((((long) s4) & 65535) << 16) | (((long) i26) & 63);
                                int i31 = q.f1775h;
                                return j3;
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                            } else {
                                i10 = 0;
                            }
                            i8 = 0;
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s5 = (short) i11;
                    fB2 = cVar.b(2);
                    fA2 = cVar.a(2);
                    if (f3 >= fB2) {
                        fB2 = f3;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i17 = 512;
                        } else {
                            i17 = 0;
                        }
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i20 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i20 = i16;
                                }
                            } else if (i16 >= -10) {
                                i19 = (i15 | 8388608) >> (1 - i16);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i17 = i19 >> 13;
                                i20 = 0;
                            } else {
                                i20 = 0;
                            }
                            i18 = (i13 << 15) | (i20 << 10) | i17;
                        }
                        i17 = 0;
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    }
                    short s6 = (short) i18;
                    if (f4 >= 0.0f) {
                    }
                    long j4 = ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s2) & 65535) << 48) | ((((long) s5) & 65535) << 32) | ((((long) s6) & 65535) << 16) | (((long) i26) & 63);
                    int i32 = q.f1775h;
                    return j4;
                }
                if (i2 >= -10) {
                    int i33 = (i29 | 8388608) >> (1 - i2);
                    if ((i33 & 4096) != 0) {
                        i33 += 8192;
                    }
                    i3 = i33 >> 13;
                } else {
                    i3 = 0;
                }
                i2 = 0;
            }
        }
        i4 = i3 | (i27 << 15) | (i2 << 10);
        short s7 = (short) i4;
        fB = cVar.b(1);
        fA = cVar.a(1);
        if (f2 >= fB) {
            fB = f2;
        }
        if (fB <= fA) {
            fA = fB;
        }
        iFloatToRawIntBits = Float.floatToRawIntBits(fA);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i8 = 49;
                i10 = 0;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s8 = (short) i11;
                    fB2 = cVar.b(2);
                    fA2 = cVar.a(2);
                    if (f3 >= fB2) {
                        fB2 = f3;
                    }
                    if (fB2 <= fA2) {
                        fA2 = fB2;
                    }
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        if (i15 != 0) {
                            i17 = 512;
                        } else {
                            i17 = 0;
                        }
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i20 = 49;
                        } else {
                            if (i16 <= 0) {
                                i17 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                                } else {
                                    i20 = i16;
                                }
                            } else if (i16 >= -10) {
                                i19 = (i15 | 8388608) >> (1 - i16);
                                if ((i19 & 4096) != 0) {
                                    i19 += 8192;
                                }
                                i17 = i19 >> 13;
                                i20 = 0;
                            } else {
                                i20 = 0;
                            }
                            i18 = (i13 << 15) | (i20 << 10) | i17;
                        }
                        i17 = 0;
                        i18 = (i13 << 15) | (i20 << 10) | i17;
                    }
                    short s9 = (short) i18;
                    if (f4 >= 0.0f) {
                    }
                    long j5 = ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s7) & 65535) << 48) | ((((long) s8) & 65535) << 32) | ((((long) s9) & 65535) << 16) | (((long) i26) & 63);
                    int i34 = q.f1775h;
                    return j5;
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                } else {
                    i10 = 0;
                }
                i8 = 0;
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s10 = (short) i11;
        fB2 = cVar.b(2);
        fA2 = cVar.a(2);
        if (f3 >= fB2) {
            fB2 = f3;
        }
        if (fB2 <= fA2) {
            fA2 = fB2;
        }
        iFloatToRawIntBits2 = Float.floatToRawIntBits(fA2);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            if (i15 != 0) {
                i17 = 512;
            } else {
                i17 = 0;
            }
            i18 = (i13 << 15) | (i20 << 10) | i17;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i20 = 49;
            } else {
                if (i16 <= 0) {
                    i17 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i18 = (((i16 << 10) | i17) + 1) | (i13 << 15);
                    } else {
                        i20 = i16;
                    }
                } else if (i16 >= -10) {
                    i19 = (i15 | 8388608) >> (1 - i16);
                    if ((i19 & 4096) != 0) {
                        i19 += 8192;
                    }
                    i17 = i19 >> 13;
                    i20 = 0;
                } else {
                    i20 = 0;
                }
                i18 = (i13 << 15) | (i20 << 10) | i17;
            }
            i17 = 0;
            i18 = (i13 << 15) | (i20 << 10) | i17;
        }
        short s11 = (short) i18;
        if (f4 >= 0.0f) {
        }
        long j6 = ((((long) ((int) (((f5 <= 1.0f ? f5 : 1.0f) * 1023.0f) + 0.5f))) & 1023) << 6) | ((((long) s7) & 65535) << 48) | ((((long) s10) & 65535) << 32) | ((((long) s11) & 65535) << 16) | (((long) i26) & 63);
        int i35 = q.f1775h;
        return j6;
    }

    public static final long b(int i2) {
        long j2 = ((long) i2) << 32;
        int i3 = q.f1775h;
        return j2;
    }

    public static final long c(long j2) {
        long j3 = j2 << 32;
        int i2 = q.f1775h;
        return j3;
    }

    public static long d(int i2, int i3, int i4) {
        return b(((i2 & 255) << 16) | (-16777216) | ((i3 & 255) << 8) | (i4 & 255));
    }

    public static C0098e e(int i2, int i3, int i4) {
        W.r rVar = W.e.f1859c;
        A(i4);
        return new C0098e(AbstractC0102i.b(i2, i3, i4, true, rVar));
    }

    public static final C0099f f() {
        return new C0099f(new Paint(7));
    }

    public static final C0101h g() {
        return new C0101h(new Path());
    }

    public static final float h(float[] fArr, int i2, float[] fArr2, int i3) {
        int i4 = i2 * 4;
        return (fArr[i4 + 3] * fArr2[12 + i3]) + (fArr[i4 + 2] * fArr2[8 + i3]) + (fArr[i4 + 1] * fArr2[4 + i3]) + (fArr[i4] * fArr2[i3]);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x00e6 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:43:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:47:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:50:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:52:0x0105  */
    /* JADX WARN: Code duplicated, block: B:54:0x010c  */
    /* JADX WARN: Code duplicated, block: B:55:0x0110  */
    /* JADX WARN: Code duplicated, block: B:57:0x0116  */
    /* JADX WARN: Code duplicated, block: B:59:0x0120  */
    /* JADX WARN: Code duplicated, block: B:63:0x0134 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x0137  */
    /* JADX WARN: Code duplicated, block: B:67:0x013c  */
    /* JADX WARN: Code duplicated, block: B:69:0x0140  */
    /* JADX WARN: Code duplicated, block: B:70:0x0143 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x0145 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:72:0x0147  */
    /* JADX WARN: Code duplicated, block: B:74:0x0150  */
    /* JADX WARN: Code duplicated, block: B:76:0x0159  */
    /* JADX WARN: Code duplicated, block: B:77:0x015c  */
    /* JADX WARN: Code duplicated, block: B:79:0x0162  */
    /* JADX WARN: Code duplicated, block: B:81:0x016d  */
    public static final long j(long j2, long j3) {
        float f;
        float f2;
        float f3;
        int i2;
        int i3;
        int i4;
        int iFloatToRawIntBits;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        int i11;
        int i12;
        int iFloatToRawIntBits2;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        long jA = q.a(j2, q.f(j3));
        float fD = q.d(j3);
        float fD2 = q.d(jA);
        float f4 = 1.0f - fD2;
        float f5 = (fD * f4) + fD2;
        float fH = q.h(jA);
        float fH2 = q.h(j3);
        if (f5 == 0.0f) {
            f = 0.0f;
        } else {
            f = (((fH2 * fD) * f4) + (fH * fD2)) / f5;
        }
        float fG = q.g(jA);
        float fG2 = q.g(j3);
        if (f5 == 0.0f) {
            f2 = 0.0f;
        } else {
            f2 = (((fG2 * fD) * f4) + (fG * fD2)) / f5;
        }
        float fE = q.e(jA);
        float fE2 = q.e(j3);
        if (f5 == 0.0f) {
            f3 = 0.0f;
        } else {
            f3 = (((fE2 * fD) * f4) + (fE * fD2)) / f5;
        }
        W.c cVarF = q.f(j3);
        if (cVarF.c()) {
            return ((long) (((int) ((f3 * 255.0f) + 0.5f)) | (((((int) ((f5 * 255.0f) + 0.5f)) << 24) | (((int) ((f * 255.0f) + 0.5f)) << 16)) | (((int) ((f2 * 255.0f) + 0.5f)) << 8)))) << 32;
        }
        int iFloatToRawIntBits3 = Float.floatToRawIntBits(f);
        int i19 = iFloatToRawIntBits3 >>> 31;
        int i20 = (iFloatToRawIntBits3 >>> 23) & 255;
        int i21 = iFloatToRawIntBits3 & 8388607;
        int i22 = 31;
        int i23 = 0;
        if (i20 == 255) {
            i3 = i21 != 0 ? 512 : 0;
            i2 = 31;
        } else {
            i2 = i20 - 112;
            if (i2 >= 31) {
                i2 = 49;
                i3 = 0;
            } else {
                if (i2 > 0) {
                    int i24 = i21 >> 13;
                    if ((iFloatToRawIntBits3 & 4096) != 0) {
                        i4 = (((i2 << 10) | i24) + 1) | (i19 << 15);
                    } else {
                        i3 = i24;
                    }
                    short s2 = (short) i4;
                    iFloatToRawIntBits = Float.floatToRawIntBits(f2);
                    i5 = iFloatToRawIntBits >>> 31;
                    i6 = (iFloatToRawIntBits >>> 23) & 255;
                    i7 = iFloatToRawIntBits & 8388607;
                    if (i6 == 255) {
                        if (i7 != 0) {
                            i10 = 512;
                        } else {
                            i10 = 0;
                        }
                        i8 = 31;
                    } else {
                        i8 = i6 - 112;
                        if (i8 >= 31) {
                            i8 = 49;
                            i10 = 0;
                        } else {
                            if (i8 <= 0) {
                                i9 = i7 >> 13;
                                if ((iFloatToRawIntBits & 4096) != 0) {
                                    i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                                } else {
                                    i10 = i9;
                                }
                                short s3 = (short) i11;
                                iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                                i13 = iFloatToRawIntBits2 >>> 31;
                                i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                                i15 = 8388607 & iFloatToRawIntBits2;
                                if (i14 == 255) {
                                    i23 = i15 == 0 ? 0 : 512;
                                } else {
                                    i16 = i14 - 112;
                                    if (i16 >= 31) {
                                        i22 = 49;
                                    } else {
                                        if (i16 <= 0) {
                                            i23 = i15 >> 13;
                                            if ((iFloatToRawIntBits2 & 4096) != 0) {
                                                i17 = (((i16 << 10) | i23) + 1) | (i13 << 15);
                                            } else {
                                                i22 = i16;
                                            }
                                            return ((((long) s3) & 65535) << 32) | ((((long) s2) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVarF.f1855c) & 63);
                                        }
                                        if (i16 >= -10) {
                                            i18 = (i15 | 8388608) >> (1 - i16);
                                            if ((i18 & 4096) != 0) {
                                                i18 += 8192;
                                            }
                                            i22 = 0;
                                            i23 = i18 >> 13;
                                        } else {
                                            i22 = 0;
                                        }
                                    }
                                }
                                i17 = (i13 << 15) | (i22 << 10) | i23;
                                return ((((long) s3) & 65535) << 32) | ((((long) s2) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVarF.f1855c) & 63);
                            }
                            if (i8 >= -10) {
                                i12 = (i7 | 8388608) >> (1 - i8);
                                if ((i12 & 4096) != 0) {
                                    i12 += 8192;
                                }
                                i10 = i12 >> 13;
                                i8 = 0;
                            } else {
                                i10 = 0;
                                i8 = 0;
                            }
                        }
                    }
                    i11 = i10 | (i5 << 15) | (i8 << 10);
                    short s4 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i23 = i15 == 0 ? 0 : 512;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i22 = 49;
                        } else {
                            if (i16 <= 0) {
                                i23 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i23) + 1) | (i13 << 15);
                                } else {
                                    i22 = i16;
                                }
                                return ((((long) s4) & 65535) << 32) | ((((long) s2) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVarF.f1855c) & 63);
                            }
                            if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i22 = 0;
                                i23 = i18 >> 13;
                            } else {
                                i22 = 0;
                            }
                        }
                    }
                    i17 = (i13 << 15) | (i22 << 10) | i23;
                    return ((((long) s4) & 65535) << 32) | ((((long) s2) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVarF.f1855c) & 63);
                }
                if (i2 >= -10) {
                    int i25 = (i21 | 8388608) >> (1 - i2);
                    if ((i25 & 4096) != 0) {
                        i25 += 8192;
                    }
                    i3 = i25 >> 13;
                    i2 = 0;
                } else {
                    i3 = 0;
                    i2 = 0;
                }
            }
        }
        i4 = i3 | (i19 << 15) | (i2 << 10);
        short s5 = (short) i4;
        iFloatToRawIntBits = Float.floatToRawIntBits(f2);
        i5 = iFloatToRawIntBits >>> 31;
        i6 = (iFloatToRawIntBits >>> 23) & 255;
        i7 = iFloatToRawIntBits & 8388607;
        if (i6 == 255) {
            if (i7 != 0) {
                i10 = 512;
            } else {
                i10 = 0;
            }
            i8 = 31;
        } else {
            i8 = i6 - 112;
            if (i8 >= 31) {
                i8 = 49;
                i10 = 0;
            } else {
                if (i8 <= 0) {
                    i9 = i7 >> 13;
                    if ((iFloatToRawIntBits & 4096) != 0) {
                        i11 = (((i8 << 10) | i9) + 1) | (i5 << 15);
                    } else {
                        i10 = i9;
                    }
                    short s6 = (short) i11;
                    iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
                    i13 = iFloatToRawIntBits2 >>> 31;
                    i14 = (iFloatToRawIntBits2 >>> 23) & 255;
                    i15 = 8388607 & iFloatToRawIntBits2;
                    if (i14 == 255) {
                        i23 = i15 == 0 ? 0 : 512;
                    } else {
                        i16 = i14 - 112;
                        if (i16 >= 31) {
                            i22 = 49;
                        } else {
                            if (i16 <= 0) {
                                i23 = i15 >> 13;
                                if ((iFloatToRawIntBits2 & 4096) != 0) {
                                    i17 = (((i16 << 10) | i23) + 1) | (i13 << 15);
                                } else {
                                    i22 = i16;
                                }
                                return ((((long) s6) & 65535) << 32) | ((((long) s5) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVarF.f1855c) & 63);
                            }
                            if (i16 >= -10) {
                                i18 = (i15 | 8388608) >> (1 - i16);
                                if ((i18 & 4096) != 0) {
                                    i18 += 8192;
                                }
                                i22 = 0;
                                i23 = i18 >> 13;
                            } else {
                                i22 = 0;
                            }
                        }
                    }
                    i17 = (i13 << 15) | (i22 << 10) | i23;
                    return ((((long) s6) & 65535) << 32) | ((((long) s5) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVarF.f1855c) & 63);
                }
                if (i8 >= -10) {
                    i12 = (i7 | 8388608) >> (1 - i8);
                    if ((i12 & 4096) != 0) {
                        i12 += 8192;
                    }
                    i10 = i12 >> 13;
                    i8 = 0;
                } else {
                    i10 = 0;
                    i8 = 0;
                }
            }
        }
        i11 = i10 | (i5 << 15) | (i8 << 10);
        short s7 = (short) i11;
        iFloatToRawIntBits2 = Float.floatToRawIntBits(f3);
        i13 = iFloatToRawIntBits2 >>> 31;
        i14 = (iFloatToRawIntBits2 >>> 23) & 255;
        i15 = 8388607 & iFloatToRawIntBits2;
        if (i14 == 255) {
            i23 = i15 == 0 ? 0 : 512;
        } else {
            i16 = i14 - 112;
            if (i16 >= 31) {
                i22 = 49;
            } else {
                if (i16 <= 0) {
                    i23 = i15 >> 13;
                    if ((iFloatToRawIntBits2 & 4096) != 0) {
                        i17 = (((i16 << 10) | i23) + 1) | (i13 << 15);
                    } else {
                        i22 = i16;
                    }
                    return ((((long) s7) & 65535) << 32) | ((((long) s5) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVarF.f1855c) & 63);
                }
                if (i16 >= -10) {
                    i18 = (i15 | 8388608) >> (1 - i16);
                    if ((i18 & 4096) != 0) {
                        i18 += 8192;
                    }
                    i22 = 0;
                    i23 = i18 >> 13;
                } else {
                    i22 = 0;
                }
            }
        }
        i17 = (i13 << 15) | (i22 << 10) | i23;
        return ((((long) s7) & 65535) << 32) | ((((long) s5) & 65535) << 48) | ((((long) ((short) i17)) & 65535) << 16) | ((((long) ((int) ((Math.max(0.0f, Math.min(f5, 1.0f)) * 1023.0f) + 0.5f))) & 1023) << 6) | (((long) cVarF.f1855c) & 63);
    }

    public static float[] k() {
        return new float[]{1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f, 0.0f, 0.0f, 0.0f, 0.0f, 1.0f};
    }

    public static final boolean l(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean m(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean n(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean o(int i2, int i3) {
        return i2 == i3;
    }

    public static final boolean p(int i2, int i3) {
        return i2 == i3;
    }

    public static final float q(long j2) {
        W.c cVarF = q.f(j2);
        if (!W.b.a(cVarF.f1854b, W.b.f1848a)) {
            throw new IllegalArgumentException("The specified color must be encoded in an RGB color space. The supplied color space is " + ((Object) W.b.b(cVarF.f1854b)));
        }
        double dH = q.h(j2);
        W.n nVar = ((W.r) cVarF).f1912p;
        double dA = nVar.a(dH);
        float fA = (float) ((nVar.a(q.e(j2)) * 0.0722d) + (nVar.a(q.g(j2)) * 0.7152d) + (dA * 0.2126d));
        if (fA < 0.0f) {
            fA = 0.0f;
        }
        if (fA > 1.0f) {
            return 1.0f;
        }
        return fA;
    }

    public static final long r(float[] fArr, long j2) {
        float fD = U.c.d(j2);
        float fE = U.c.e(j2);
        float f = 1 / (((fArr[7] * fE) + (fArr[3] * fD)) + fArr[15]);
        if (Float.isInfinite(f) || Float.isNaN(f)) {
            f = 0.0f;
        }
        return p000a.a.b(((fArr[4] * fE) + (fArr[0] * fD) + fArr[12]) * f, ((fArr[5] * fE) + (fArr[1] * fD) + fArr[13]) * f);
    }

    public static final void s(float[] fArr, U.b bVar) {
        long jR = r(fArr, p000a.a.b(bVar.f1677a, bVar.f1678b));
        long jR2 = r(fArr, p000a.a.b(bVar.f1677a, bVar.f1680d));
        long jR3 = r(fArr, p000a.a.b(bVar.f1679c, bVar.f1678b));
        long jR4 = r(fArr, p000a.a.b(bVar.f1679c, bVar.f1680d));
        bVar.f1677a = Math.min(Math.min(U.c.d(jR), U.c.d(jR2)), Math.min(U.c.d(jR3), U.c.d(jR4)));
        bVar.f1678b = Math.min(Math.min(U.c.e(jR), U.c.e(jR2)), Math.min(U.c.e(jR3), U.c.e(jR4)));
        bVar.f1679c = Math.max(Math.max(U.c.d(jR), U.c.d(jR2)), Math.max(U.c.d(jR3), U.c.d(jR4)));
        bVar.f1680d = Math.max(Math.max(U.c.e(jR), U.c.e(jR2)), Math.max(U.c.e(jR3), U.c.e(jR4)));
    }

    public static final void t(float[] fArr) {
        int i2 = 0;
        while (i2 < 4) {
            int i3 = 0;
            while (i3 < 4) {
                fArr[(i3 * 4) + i2] = i2 == i3 ? 1.0f : 0.0f;
                i3++;
            }
            i2++;
        }
    }

    public static final void u(float[] fArr, Matrix matrix) {
        matrix.getValues(fArr);
        float f = fArr[0];
        float f2 = fArr[1];
        float f3 = fArr[2];
        float f4 = fArr[3];
        float f5 = fArr[4];
        float f6 = fArr[5];
        float f7 = fArr[6];
        float f8 = fArr[7];
        float f9 = fArr[8];
        fArr[0] = f;
        fArr[1] = f4;
        fArr[2] = 0.0f;
        fArr[3] = f7;
        fArr[4] = f2;
        fArr[5] = f5;
        fArr[6] = 0.0f;
        fArr[7] = f8;
        fArr[8] = 0.0f;
        fArr[9] = 0.0f;
        fArr[10] = 1.0f;
        fArr[11] = 0.0f;
        fArr[12] = f3;
        fArr[13] = f6;
        fArr[14] = 0.0f;
        fArr[15] = f9;
    }

    public static final void v(float[] fArr, float[] fArr2) {
        float fH = h(fArr, 0, fArr2, 0);
        float fH2 = h(fArr, 0, fArr2, 1);
        float fH3 = h(fArr, 0, fArr2, 2);
        float fH4 = h(fArr, 0, fArr2, 3);
        float fH5 = h(fArr, 1, fArr2, 0);
        float fH6 = h(fArr, 1, fArr2, 1);
        float fH7 = h(fArr, 1, fArr2, 2);
        float fH8 = h(fArr, 1, fArr2, 3);
        float fH9 = h(fArr, 2, fArr2, 0);
        float fH10 = h(fArr, 2, fArr2, 1);
        float fH11 = h(fArr, 2, fArr2, 2);
        float fH12 = h(fArr, 2, fArr2, 3);
        float fH13 = h(fArr, 3, fArr2, 0);
        float fH14 = h(fArr, 3, fArr2, 1);
        float fH15 = h(fArr, 3, fArr2, 2);
        float fH16 = h(fArr, 3, fArr2, 3);
        fArr[0] = fH;
        fArr[1] = fH2;
        fArr[2] = fH3;
        fArr[3] = fH4;
        fArr[4] = fH5;
        fArr[5] = fH6;
        fArr[6] = fH7;
        fArr[7] = fH8;
        fArr[8] = fH9;
        fArr[9] = fH10;
        fArr[10] = fH11;
        fArr[11] = fH12;
        fArr[12] = fH13;
        fArr[13] = fH14;
        fArr[14] = fH15;
        fArr[15] = fH16;
    }

    public static final BlendMode w(int i2) {
        if (l(i2, 0)) {
            return BlendMode.CLEAR;
        }
        if (l(i2, 1)) {
            return BlendMode.SRC;
        }
        if (l(i2, 2)) {
            return BlendMode.DST;
        }
        if (l(i2, 3)) {
            return BlendMode.SRC_OVER;
        }
        if (l(i2, 4)) {
            return BlendMode.DST_OVER;
        }
        if (l(i2, 5)) {
            return BlendMode.SRC_IN;
        }
        if (l(i2, 6)) {
            return BlendMode.DST_IN;
        }
        if (l(i2, 7)) {
            return BlendMode.SRC_OUT;
        }
        if (l(i2, 8)) {
            return BlendMode.DST_OUT;
        }
        if (l(i2, 9)) {
            return BlendMode.SRC_ATOP;
        }
        if (l(i2, 10)) {
            return BlendMode.DST_ATOP;
        }
        if (l(i2, 11)) {
            return BlendMode.XOR;
        }
        if (l(i2, 12)) {
            return BlendMode.PLUS;
        }
        if (l(i2, 13)) {
            return BlendMode.MODULATE;
        }
        if (l(i2, 14)) {
            return BlendMode.SCREEN;
        }
        if (l(i2, 15)) {
            return BlendMode.OVERLAY;
        }
        if (l(i2, 16)) {
            return BlendMode.DARKEN;
        }
        if (l(i2, 17)) {
            return BlendMode.LIGHTEN;
        }
        if (l(i2, 18)) {
            return BlendMode.COLOR_DODGE;
        }
        if (l(i2, 19)) {
            return BlendMode.COLOR_BURN;
        }
        if (l(i2, 20)) {
            return BlendMode.HARD_LIGHT;
        }
        if (l(i2, 21)) {
            return BlendMode.SOFT_LIGHT;
        }
        if (l(i2, 22)) {
            return BlendMode.DIFFERENCE;
        }
        if (l(i2, 23)) {
            return BlendMode.EXCLUSION;
        }
        if (l(i2, 24)) {
            return BlendMode.MULTIPLY;
        }
        if (l(i2, 25)) {
            return BlendMode.HUE;
        }
        if (l(i2, 26)) {
            return BlendMode.SATURATION;
        }
        if (l(i2, 27)) {
            return BlendMode.COLOR;
        }
        return l(i2, 28) ? BlendMode.LUMINOSITY : BlendMode.SRC_OVER;
    }

    public static final Rect x(E0.h hVar) {
        return new Rect(hVar.f727a, hVar.f728b, hVar.f729c, hVar.f730d);
    }

    public static final Rect y(U.d dVar) {
        return new Rect((int) dVar.f1683a, (int) dVar.f1684b, (int) dVar.f1685c, (int) dVar.f1686d);
    }

    public static final int z(long j2) {
        float[] fArr = W.e.f1857a;
        return (int) (q.a(j2, W.e.f1859c) >>> 32);
    }

    public abstract void i(float f, long j2, C0099f c0099f);
}
