package p030m;

import C.AbstractC0026n;
import V.AbstractC0106m;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class s implements u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f3846c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f3847d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f3848e;

    public s(float f, float f2, float f3) {
        int iC;
        this.f3844a = f;
        this.f3845b = f2;
        this.f3846c = f3;
        if (Float.isNaN(f) || Float.isNaN(f2) || Float.isNaN(f3) || Float.isNaN(1.0f)) {
            throw new IllegalArgumentException("Parameters to CubicBezierEasing cannot be NaN. Actual parameters are: " + f + ", " + f2 + ", " + f3 + ", 1.0.");
        }
        float[] fArr = new float[5];
        float f4 = (f2 - 0.0f) * 3.0f;
        float f5 = (1.0f - f2) * 3.0f;
        double d2 = f4;
        double d3 = f5;
        double d4 = 0.0f;
        double d5 = d3 * 2.0d;
        double d6 = (d2 - d5) + d4;
        if (d6 == 0.0d) {
            iC = d3 == d4 ? 0 : AbstractC0106m.C((float) ((d5 - d4) / (d5 - (d4 * 2.0d))), fArr, 0);
        } else {
            double d7 = -Math.sqrt((d3 * d3) - (d4 * d2));
            double d8 = (-d2) + d3;
            int iC2 = AbstractC0106m.C((float) ((-(d7 + d8)) / d6), fArr, 0);
            iC = AbstractC0106m.C((float) ((d7 - d8) / d6), fArr, iC2) + iC2;
            if (iC > 1) {
                float f6 = fArr[0];
                float f7 = fArr[1];
                if (f6 > f7) {
                    fArr[0] = f7;
                    fArr[1] = f6;
                } else if (f6 == f7) {
                    iC--;
                }
            }
        }
        float f8 = (f5 - f4) * 2.0f;
        int iC3 = AbstractC0106m.C((-f8) / (((0.0f - f5) * 2.0f) - f8), fArr, iC) + iC;
        float fMin = Math.min(0.0f, 1.0f);
        float fMax = Math.max(0.0f, 1.0f);
        for (int i2 = 0; i2 < iC3; i2++) {
            float f9 = fArr[i2];
            float f10 = (((((((((f2 - 1.0f) * 3.0f) + 1.0f) - 0.0f) * f9) + (((1.0f - (f2 * 2.0f)) + 0.0f) * 3.0f)) * f9) + f4) * f9) + 0.0f;
            fMin = Math.min(fMin, f10);
            fMax = Math.max(fMax, f10);
        }
        long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(fMin)) << 32) | (((long) Float.floatToRawIntBits(fMax)) & 4294967295L);
        this.f3847d = Float.intBitsToFloat((int) (jFloatToRawIntBits >> 32));
        this.f3848e = Float.intBitsToFloat((int) (jFloatToRawIntBits & 4294967295L));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:17:0x0073  */
    /* JADX WARN: Code duplicated, block: B:18:0x0075  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082  */
    /* JADX WARN: Code duplicated, block: B:30:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:62:0x013f  */
    /* JADX WARN: Code duplicated, block: B:76:0x0171  */
    @Override // p030m.u
    public final float b(float f) {
        float fP;
        float fCos;
        if (f <= 0.0f || f >= 1.0f) {
            return f;
        }
        float f2 = 0.0f - f;
        float f3 = this.f3844a;
        float f4 = f3 - f;
        float f5 = this.f3846c;
        float f6 = f5 - f;
        double d2 = f2;
        double d3 = ((d2 - (((double) f4) * 2.0d)) + ((double) f6)) * 3.0d;
        double d4 = ((double) (f4 - f2)) * 3.0d;
        double d5 = (((double) (f4 - f6)) * 3.0d) + ((double) (-f2)) + ((double) (1.0f - f));
        float f7 = Float.NaN;
        if (Math.abs(d5 - 0.0d) >= 1.0E-7d) {
            double d6 = d3 / d5;
            double d7 = d4 / d5;
            double d8 = ((d7 * 3.0d) - (d6 * d6)) / 9.0d;
            double d9 = (((d2 / d5) * 27.0d) + ((((2.0d * d6) * d6) * d6) - ((9.0d * d6) * d7))) / 54.0d;
            double d10 = d8 * d8 * d8;
            double d11 = (d9 * d9) + d10;
            double d12 = d6 / 3.0d;
            if (d11 < 0.0d) {
                double dSqrt = Math.sqrt(-d10);
                double d13 = (-d9) / dSqrt;
                if (d13 < -1.0d) {
                    d13 = -1.0d;
                }
                if (d13 > 1.0d) {
                    d13 = 1.0d;
                }
                double dAcos = Math.acos(d13);
                double dP = a.p((float) dSqrt) * 2.0f;
                fCos = (float) ((Math.cos(dAcos / 3.0d) * dP) - d12);
                if (fCos < 0.0f) {
                    if (fCos >= -8.34465E-7f) {
                        fCos = 0.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                } else if (fCos > 1.0f) {
                    if (fCos <= 1.0000008f) {
                        fCos = 1.0f;
                    } else {
                        fCos = Float.NaN;
                    }
                }
                if (Float.isNaN(fCos)) {
                    fCos = (float) ((Math.cos((6.283185307179586d + dAcos) / 3.0d) * dP) - d12);
                    if (fCos < 0.0f) {
                        if (fCos >= -8.34465E-7f) {
                            fCos = 0.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    } else if (fCos > 1.0f) {
                        if (fCos <= 1.0000008f) {
                            fCos = 1.0f;
                        } else {
                            fCos = Float.NaN;
                        }
                    }
                    if (Float.isNaN(fCos)) {
                        fP = (float) ((Math.cos((dAcos + 12.566370614359172d) / 3.0d) * dP) - d12);
                        if (fP < 0.0f) {
                            if (fP >= -8.34465E-7f) {
                                fP = 0.0f;
                            }
                            f7 = fP;
                        } else {
                            if (fP > 1.0f) {
                                if (fP <= 1.0000008f) {
                                    fP = 1.0f;
                                }
                            }
                            f7 = fP;
                        }
                        fP = Float.NaN;
                        f7 = fP;
                    }
                }
                f7 = fCos;
            } else if (d11 == 0.0d) {
                float f8 = -a.p((float) d9);
                float f9 = (float) d12;
                float f10 = (f8 * 2.0f) - f9;
                if (f10 < 0.0f) {
                    if (f10 >= -8.34465E-7f) {
                        f10 = 0.0f;
                    } else {
                        f10 = Float.NaN;
                    }
                } else if (f10 > 1.0f) {
                    if (f10 <= 1.0000008f) {
                        f10 = 1.0f;
                    } else {
                        f10 = Float.NaN;
                    }
                }
                if (Float.isNaN(f10)) {
                    fP = (-f8) - f9;
                    if (fP < 0.0f) {
                        if (fP >= -8.34465E-7f) {
                            fP = 0.0f;
                        }
                        f7 = fP;
                    } else {
                        if (fP > 1.0f) {
                            if (fP <= 1.0000008f) {
                                fP = 1.0f;
                            }
                        }
                        f7 = fP;
                    }
                    fP = Float.NaN;
                    f7 = fP;
                } else {
                    f7 = f10;
                }
            } else {
                double dSqrt2 = Math.sqrt(d11);
                fP = (float) (((double) (a.p((float) ((-d9) + dSqrt2)) - a.p((float) (d9 + dSqrt2)))) - d12);
                if (fP < 0.0f) {
                    if (fP >= -8.34465E-7f) {
                        fP = 0.0f;
                    } else {
                        fP = Float.NaN;
                    }
                } else if (fP > 1.0f) {
                    if (fP <= 1.0000008f) {
                        fP = 1.0f;
                    } else {
                        fP = Float.NaN;
                    }
                }
                f7 = fP;
            }
        } else if (Math.abs(d3 - 0.0d) >= 1.0E-7d) {
            double dSqrt3 = Math.sqrt((d4 * d4) - ((4.0d * d3) * d2));
            double d14 = d3 * 2.0d;
            fCos = (float) ((dSqrt3 - d4) / d14);
            if (fCos < 0.0f) {
                if (fCos >= -8.34465E-7f) {
                    fCos = 0.0f;
                } else {
                    fCos = Float.NaN;
                }
            } else if (fCos > 1.0f) {
                if (fCos <= 1.0000008f) {
                    fCos = 1.0f;
                } else {
                    fCos = Float.NaN;
                }
            }
            if (Float.isNaN(fCos)) {
                fP = (float) (((-d4) - dSqrt3) / d14);
                if (fP < 0.0f) {
                    if (fP >= -8.34465E-7f) {
                        fP = 0.0f;
                    }
                    f7 = fP;
                } else {
                    if (fP > 1.0f) {
                        if (fP <= 1.0000008f) {
                            fP = 1.0f;
                        }
                    }
                    f7 = fP;
                }
                fP = Float.NaN;
                f7 = fP;
            } else {
                f7 = fCos;
            }
        } else if (Math.abs(d4 - 0.0d) >= 1.0E-7d) {
            fP = (float) ((-d2) / d4);
            if (fP < 0.0f) {
                if (fP >= -8.34465E-7f) {
                    fP = 0.0f;
                }
                f7 = fP;
            } else {
                if (fP > 1.0f) {
                    if (fP <= 1.0000008f) {
                        fP = 1.0f;
                    }
                }
                f7 = fP;
            }
            fP = Float.NaN;
            f7 = fP;
        }
        boolean zIsNaN = Float.isNaN(f7);
        float f11 = this.f3845b;
        if (!zIsNaN) {
            float f12 = ((((((f11 - 1.0f) + 0.33333334f) * f7) + (1.0f - (2.0f * f11))) * f7) + f11) * 3.0f * f7;
            float f13 = this.f3847d;
            if (f12 < f13) {
                f12 = f13;
            }
            float f14 = this.f3848e;
            return f12 > f14 ? f14 : f12;
        }
        throw new IllegalArgumentException("The cubic curve with parameters (" + f3 + ", " + f11 + ", " + f5 + ", 1.0) has no solution at " + f);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof s) {
            s sVar = (s) obj;
            if (this.f3844a == sVar.f3844a && this.f3845b == sVar.f3845b && this.f3846c == sVar.f3846c) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(1.0f) + AbstractC0026n.a(this.f3846c, AbstractC0026n.a(this.f3845b, Float.hashCode(this.f3844a) * 31, 31), 31);
    }

    public final String toString() {
        return "CubicBezierEasing(a=" + this.f3844a + ", b=" + this.f3845b + ", c=" + this.f3846c + ", d=1.0)";
    }
}
