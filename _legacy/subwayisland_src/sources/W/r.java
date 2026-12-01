package W;

import V.AbstractC0106m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class r extends c {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final d f1900r = new d(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f1901d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f1902e;
    public final float f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final s f1903g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f1904h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final float[] f1905i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float[] f1906j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final j f1907k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final q f1908l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final n f1909m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final j f1910n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final q f1911o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final n f1912p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final boolean f1913q;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Code duplicated, block: B:40:0x022c  */
    /* JADX WARN: Code duplicated, block: B:65:0x027e  */
    /* JADX WARN: Code duplicated, block: B:77:0x02b0 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    public r(String str, float[] fArr, t tVar, float[] fArr2, j jVar, j jVar2, float f, float f2, s sVar, int i2) {
        int i3;
        boolean z2;
        r rVar;
        double d2;
        super(i2, b.f1848a, str);
        int i4 = 0;
        int i5 = 1;
        this.f1901d = tVar;
        this.f1902e = f;
        this.f = f2;
        this.f1903g = sVar;
        this.f1907k = jVar;
        this.f1908l = new q(this, i5);
        this.f1909m = new n(this, i4);
        this.f1910n = jVar2;
        this.f1911o = new q(this, i4);
        this.f1912p = new n(this, i5);
        if (fArr.length != 6 && fArr.length != 9) {
            throw new IllegalArgumentException("The color space's primaries must be defined as an array of 6 floats in xyY or 9 floats in XYZ");
        }
        if (f >= f2) {
            throw new IllegalArgumentException("Invalid range: min=" + f + ", max=" + f2 + "; min must be strictly < max");
        }
        float[] fArr3 = new float[6];
        if (fArr.length == 9) {
            float f3 = fArr[0];
            float f4 = fArr[1];
            float f5 = f3 + f4 + fArr[2];
            fArr3[0] = f3 / f5;
            fArr3[1] = f4 / f5;
            float f6 = fArr[3];
            float f7 = fArr[4];
            float f8 = f6 + f7 + fArr[5];
            fArr3[2] = f6 / f8;
            fArr3[3] = f7 / f8;
            float f9 = fArr[6];
            float f10 = fArr[7];
            float f11 = f9 + f10 + fArr[8];
            fArr3[4] = f9 / f11;
            fArr3[5] = f10 / f11;
        } else {
            System.arraycopy(fArr, 0, fArr3, 0, 6);
        }
        this.f1904h = fArr3;
        if (fArr2 == null) {
            float f12 = fArr3[0];
            float f13 = fArr3[1];
            float f14 = fArr3[2];
            float f15 = fArr3[3];
            float f16 = fArr3[4];
            float f17 = fArr3[5];
            float f18 = 1;
            float f19 = (f18 - f12) / f13;
            float f20 = (f18 - f14) / f15;
            float f21 = (f18 - f16) / f17;
            float f22 = tVar.f1920a;
            float f23 = tVar.f1921b;
            float f24 = (f18 - f22) / f23;
            float f25 = f12 / f13;
            float f26 = (f14 / f15) - f25;
            float f27 = (f22 / f23) - f25;
            float f28 = f20 - f19;
            float f29 = (f16 / f17) - f25;
            float f30 = (((f24 - f19) * f26) - (f27 * f28)) / (((f21 - f19) * f26) - (f28 * f29));
            float f31 = (f27 - (f29 * f30)) / f26;
            float f32 = (1.0f - f31) - f30;
            float f33 = f32 / f13;
            float f34 = f31 / f15;
            float f35 = f30 / f17;
            this.f1905i = new float[]{f33 * f12, f32, ((1.0f - f12) - f13) * f33, f34 * f14, f31, ((1.0f - f14) - f15) * f34, f35 * f16, f30, ((1.0f - f16) - f17) * f35};
        } else {
            if (fArr2.length != 9) {
                throw new IllegalArgumentException("Transform must have 9 entries! Has " + fArr2.length);
            }
            this.f1905i = fArr2;
        }
        this.f1906j = k.g(this.f1905i);
        float fB = k.b(fArr3);
        float[] fArr4 = e.f1857a;
        if (fB / k.b(e.f1858b) > 0.9f) {
            float[] fArr5 = e.f1857a;
            float f36 = fArr3[0];
            float f37 = fArr5[0];
            float f38 = fArr3[1];
            float f39 = fArr5[1];
            float f40 = fArr3[2] - fArr5[2];
            float f41 = fArr3[3] - fArr5[3];
            float f42 = fArr3[4];
            float f43 = fArr5[4];
            float f44 = fArr3[5];
            float f45 = fArr5[5];
            float[] fArr6 = {f36 - f37, f38 - f39, f40, f41, f42 - f43, f44 - f45};
            if (k.f(fArr6[0], fArr6[1], f37 - f43, f39 - f45) < 0.0f) {
                i3 = 0;
            } else if (k.f(fArr5[0] - fArr5[2], fArr5[1] - fArr5[3], fArr6[0], fArr6[1]) >= 0.0f && k.f(fArr6[2], fArr6[3], fArr5[2] - fArr5[0], fArr5[3] - fArr5[1]) >= 0.0f && k.f(fArr5[2] - fArr5[4], fArr5[3] - fArr5[5], fArr6[2], fArr6[3]) >= 0.0f && k.f(fArr6[4], fArr6[5], fArr5[4] - fArr5[2], fArr5[5] - fArr5[3]) >= 0.0f) {
                i3 = 0;
                if (k.f(fArr5[4] - fArr5[0], fArr5[5] - fArr5[1], fArr6[4], fArr6[5]) < 0.0f) {
                }
            } else {
                i3 = 0;
            }
            int i6 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        } else {
            i3 = 0;
            int i7 = (f > 0.0f ? 1 : (f == 0.0f ? 0 : -1));
        }
        if (i2 != 0) {
            float[] fArr7 = e.f1857a;
            if (fArr3 != fArr7) {
                int i8 = i3;
                while (true) {
                    if (i8 < 6) {
                        if (Float.compare(fArr3[i8], fArr7[i8]) == 0 || Math.abs(fArr3[i8] - fArr7[i8]) <= 0.001f) {
                            i8++;
                        }
                    } else {
                        if (k.d(tVar, k.f1887d)) {
                            break;
                        }
                        float[] fArr8 = e.f1857a;
                        rVar = e.f1859c;
                        d2 = 0.0d;
                        while (true) {
                            if (d2 <= 1.0d) {
                                z2 = 1;
                                break;
                            } else if (Math.abs(jVar.a(d2) - rVar.f1907k.a(d2)) <= 0.001d) {
                            }
                            d2 += 0.00392156862745098d;
                        }
                    }
                    z2 = i3;
                    break;
                }
            }
            if (k.d(tVar, k.f1887d) || f != 0.0f || f2 != 1.0f) {
                z2 = i3;
                break;
            }
            float[] fArr9 = e.f1857a;
            rVar = e.f1859c;
            d2 = 0.0d;
            while (true) {
                if (d2 <= 1.0d) {
                    z2 = 1;
                    break;
                } else {
                    if (Math.abs(jVar.a(d2) - rVar.f1907k.a(d2)) <= 0.001d || Math.abs(jVar2.a(d2) - rVar.f1910n.a(d2)) > 0.001d) {
                        z2 = i3;
                        break;
                    }
                    d2 += 0.00392156862745098d;
                }
            }
        } else {
            z2 = 1;
        }
        this.f1913q = z2;
    }

    @Override // W.c
    public final float a(int i2) {
        return this.f;
    }

    @Override // W.c
    public final float b(int i2) {
        return this.f1902e;
    }

    @Override // W.c
    public final boolean c() {
        return this.f1913q;
    }

    @Override // W.c
    public final long d(float f, float f2, float f3) {
        double d2 = f;
        n nVar = this.f1912p;
        float fA = (float) nVar.a(d2);
        float fA2 = (float) nVar.a(f2);
        float fA3 = (float) nVar.a(f3);
        float[] fArr = this.f1905i;
        return (((long) Float.floatToRawIntBits((fArr[6] * fA3) + ((fArr[3] * fA2) + (fArr[0] * fA)))) << 32) | (4294967295L & ((long) Float.floatToRawIntBits((fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA))));
    }

    @Override // W.c
    public final float e(float f, float f2, float f3) {
        double d2 = f;
        n nVar = this.f1912p;
        float fA = (float) nVar.a(d2);
        float fA2 = (float) nVar.a(f2);
        float fA3 = (float) nVar.a(f3);
        float[] fArr = this.f1905i;
        return (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
    }

    @Override // W.c
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || r.class != obj.getClass() || !super.equals(obj)) {
            return false;
        }
        r rVar = (r) obj;
        if (Float.compare(rVar.f1902e, this.f1902e) != 0 || Float.compare(rVar.f, this.f) != 0 || !w1.i.a(this.f1901d, rVar.f1901d) || !Arrays.equals(this.f1904h, rVar.f1904h)) {
            return false;
        }
        s sVar = rVar.f1903g;
        s sVar2 = this.f1903g;
        if (sVar2 != null) {
            return w1.i.a(sVar2, sVar);
        }
        if (sVar == null) {
            return true;
        }
        if (w1.i.a(this.f1907k, rVar.f1907k)) {
            return w1.i.a(this.f1910n, rVar.f1910n);
        }
        return false;
    }

    @Override // W.c
    public final long f(float f, float f2, float f3, float f4, c cVar) {
        float[] fArr = this.f1906j;
        float f5 = (fArr[6] * f3) + (fArr[3] * f2) + (fArr[0] * f);
        float f6 = (fArr[7] * f3) + (fArr[4] * f2) + (fArr[1] * f);
        float f7 = (fArr[8] * f3) + (fArr[5] * f2) + (fArr[2] * f);
        n nVar = this.f1909m;
        return AbstractC0106m.a((float) nVar.a(f5), (float) nVar.a(f6), (float) nVar.a(f7), f4, cVar);
    }

    @Override // W.c
    public final int hashCode() {
        int iHashCode = (Arrays.hashCode(this.f1904h) + ((this.f1901d.hashCode() + (super.hashCode() * 31)) * 31)) * 31;
        float f = this.f1902e;
        int iFloatToIntBits = (iHashCode + (f == 0.0f ? 0 : Float.floatToIntBits(f))) * 31;
        float f2 = this.f;
        int iFloatToIntBits2 = (iFloatToIntBits + (f2 == 0.0f ? 0 : Float.floatToIntBits(f2))) * 31;
        s sVar = this.f1903g;
        int iHashCode2 = iFloatToIntBits2 + (sVar != null ? sVar.hashCode() : 0);
        if (sVar != null) {
            return iHashCode2;
        }
        return this.f1910n.hashCode() + ((this.f1907k.hashCode() + (iHashCode2 * 31)) * 31);
    }

    public r(String str, float[] fArr, t tVar, final s sVar, int i2) {
        j jVar;
        j jVar2;
        double d2 = sVar.f;
        double d3 = sVar.f1919g;
        if (d2 == 0.0d && d3 == 0.0d) {
            final int i3 = 0;
            jVar = new j() { // from class: W.p
                @Override // W.j
                public final double a(double d4) {
                    switch (i3) {
                        case 0:
                            s sVar2 = sVar;
                            double d5 = sVar2.f1918e;
                            double d6 = sVar2.f1917d;
                            return d4 >= d5 * d6 ? (Math.pow(d4, 1.0d / sVar2.f1914a) - sVar2.f1916c) / sVar2.f1915b : d4 / d6;
                        case 1:
                            s sVar3 = sVar;
                            double d7 = sVar3.f1915b;
                            double d8 = sVar3.f1918e;
                            double d9 = sVar3.f1917d;
                            return d4 >= d8 * d9 ? (Math.pow(d4 - sVar3.f, 1.0d / sVar3.f1914a) - sVar3.f1916c) / d7 : (d4 - sVar3.f1919g) / d9;
                        case 2:
                            s sVar4 = sVar;
                            return d4 >= sVar4.f1918e ? Math.pow((sVar4.f1915b * d4) + sVar4.f1916c, sVar4.f1914a) : sVar4.f1917d * d4;
                        default:
                            s sVar5 = sVar;
                            return d4 >= sVar5.f1918e ? Math.pow((sVar5.f1915b * d4) + sVar5.f1916c, sVar5.f1914a) + sVar5.f : (sVar5.f1917d * d4) + sVar5.f1919g;
                    }
                }
            };
        } else {
            final int i4 = 1;
            jVar = new j() { // from class: W.p
                @Override // W.j
                public final double a(double d4) {
                    switch (i4) {
                        case 0:
                            s sVar2 = sVar;
                            double d5 = sVar2.f1918e;
                            double d6 = sVar2.f1917d;
                            return d4 >= d5 * d6 ? (Math.pow(d4, 1.0d / sVar2.f1914a) - sVar2.f1916c) / sVar2.f1915b : d4 / d6;
                        case 1:
                            s sVar3 = sVar;
                            double d7 = sVar3.f1915b;
                            double d8 = sVar3.f1918e;
                            double d9 = sVar3.f1917d;
                            return d4 >= d8 * d9 ? (Math.pow(d4 - sVar3.f, 1.0d / sVar3.f1914a) - sVar3.f1916c) / d7 : (d4 - sVar3.f1919g) / d9;
                        case 2:
                            s sVar4 = sVar;
                            return d4 >= sVar4.f1918e ? Math.pow((sVar4.f1915b * d4) + sVar4.f1916c, sVar4.f1914a) : sVar4.f1917d * d4;
                        default:
                            s sVar5 = sVar;
                            return d4 >= sVar5.f1918e ? Math.pow((sVar5.f1915b * d4) + sVar5.f1916c, sVar5.f1914a) + sVar5.f : (sVar5.f1917d * d4) + sVar5.f1919g;
                    }
                }
            };
        }
        j jVar3 = jVar;
        if (d2 == 0.0d && d3 == 0.0d) {
            final int i5 = 2;
            jVar2 = new j() { // from class: W.p
                @Override // W.j
                public final double a(double d4) {
                    switch (i5) {
                        case 0:
                            s sVar2 = sVar;
                            double d5 = sVar2.f1918e;
                            double d6 = sVar2.f1917d;
                            return d4 >= d5 * d6 ? (Math.pow(d4, 1.0d / sVar2.f1914a) - sVar2.f1916c) / sVar2.f1915b : d4 / d6;
                        case 1:
                            s sVar3 = sVar;
                            double d7 = sVar3.f1915b;
                            double d8 = sVar3.f1918e;
                            double d9 = sVar3.f1917d;
                            return d4 >= d8 * d9 ? (Math.pow(d4 - sVar3.f, 1.0d / sVar3.f1914a) - sVar3.f1916c) / d7 : (d4 - sVar3.f1919g) / d9;
                        case 2:
                            s sVar4 = sVar;
                            return d4 >= sVar4.f1918e ? Math.pow((sVar4.f1915b * d4) + sVar4.f1916c, sVar4.f1914a) : sVar4.f1917d * d4;
                        default:
                            s sVar5 = sVar;
                            return d4 >= sVar5.f1918e ? Math.pow((sVar5.f1915b * d4) + sVar5.f1916c, sVar5.f1914a) + sVar5.f : (sVar5.f1917d * d4) + sVar5.f1919g;
                    }
                }
            };
        } else {
            final int i6 = 3;
            jVar2 = new j() { // from class: W.p
                @Override // W.j
                public final double a(double d4) {
                    switch (i6) {
                        case 0:
                            s sVar2 = sVar;
                            double d5 = sVar2.f1918e;
                            double d6 = sVar2.f1917d;
                            return d4 >= d5 * d6 ? (Math.pow(d4, 1.0d / sVar2.f1914a) - sVar2.f1916c) / sVar2.f1915b : d4 / d6;
                        case 1:
                            s sVar3 = sVar;
                            double d7 = sVar3.f1915b;
                            double d8 = sVar3.f1918e;
                            double d9 = sVar3.f1917d;
                            return d4 >= d8 * d9 ? (Math.pow(d4 - sVar3.f, 1.0d / sVar3.f1914a) - sVar3.f1916c) / d7 : (d4 - sVar3.f1919g) / d9;
                        case 2:
                            s sVar4 = sVar;
                            return d4 >= sVar4.f1918e ? Math.pow((sVar4.f1915b * d4) + sVar4.f1916c, sVar4.f1914a) : sVar4.f1917d * d4;
                        default:
                            s sVar5 = sVar;
                            return d4 >= sVar5.f1918e ? Math.pow((sVar5.f1915b * d4) + sVar5.f1916c, sVar5.f1914a) + sVar5.f : (sVar5.f1917d * d4) + sVar5.f1919g;
                    }
                }
            };
        }
        this(str, fArr, tVar, null, jVar3, jVar2, 0.0f, 1.0f, sVar, i2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public r(String str, float[] fArr, t tVar, final double d2, float f, float f2, int i2) {
        j jVar;
        j jVar2 = f1900r;
        if (d2 == 1.0d) {
            jVar = jVar2;
        } else {
            final int i3 = 0;
            jVar = new j() { // from class: W.o
                @Override // W.j
                public final double a(double d3) {
                    switch (i3) {
                        case 0:
                            if (d3 < 0.0d) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, 1.0d / d2);
                        default:
                            if (d3 < 0.0d) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, d2);
                    }
                }
            };
        }
        if (d2 != 1.0d) {
            final int i4 = 1;
            jVar2 = new j() { // from class: W.o
                @Override // W.j
                public final double a(double d3) {
                    switch (i4) {
                        case 0:
                            if (d3 < 0.0d) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, 1.0d / d2);
                        default:
                            if (d3 < 0.0d) {
                                d3 = 0.0d;
                            }
                            return Math.pow(d3, d2);
                    }
                }
            };
        }
        this(str, fArr, tVar, null, jVar, jVar2, f, f2, new s(d2, 1.0d, 0.0d, 0.0d, 0.0d), i2);
    }
}
