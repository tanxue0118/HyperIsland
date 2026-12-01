package p030m;

/* JADX INFO: loaded from: classes.dex */
public final class x implements w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3858a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f3859b;

    public x(float f, float f2, float f3) {
        this.f3858a = f3;
        D d2 = new D();
        d2.f3743a = 1.0f;
        double dSqrt = Math.sqrt(50.0d);
        d2.f3744b = dSqrt;
        d2.f3748g = 1.0f;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Damping ratio must be non-negative");
        }
        d2.f3748g = f;
        d2.f3745c = false;
        if (((float) (dSqrt * dSqrt)) <= 0.0f) {
            throw new IllegalArgumentException("Spring stiffness constant must be positive.");
        }
        d2.f3744b = Math.sqrt(f2);
        d2.f3745c = false;
        this.f3859b = d2;
    }

    @Override // p030m.w
    public final float b(long j2, float f, float f2, float f3) {
        D d2 = this.f3859b;
        d2.f3743a = f2;
        return Float.intBitsToFloat((int) (d2.a(f, f3, j2 / 1000000) >> 32));
    }

    @Override // p030m.w
    public final float c(long j2, float f, float f2, float f3) {
        D d2 = this.f3859b;
        d2.f3743a = f2;
        return Float.intBitsToFloat((int) (d2.a(f, f3, j2 / 1000000) & 4294967295L));
    }

    @Override // p030m.w
    public final float d(float f, float f2, float f3) {
        return 0.0f;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0138  */
    @Override // p030m.w
    public final long e(float f, float f2, float f3) {
        double d2;
        double d3;
        double dLog;
        long j2;
        double d4;
        D d5 = this.f3859b;
        double d6 = d5.f3744b;
        float f4 = (float) (d6 * d6);
        float f5 = d5.f3748g;
        float f6 = this.f3858a;
        float f7 = (f - f2) / f6;
        float f8 = f3 / f6;
        if (f5 == 0.0f) {
            j2 = 9223372036854L;
        } else {
            double d7 = f4;
            double d8 = f5;
            double d9 = f8;
            double d10 = f7;
            double d11 = 1.0f;
            double dSqrt = d8 * 2.0d * Math.sqrt(d7);
            double d12 = (dSqrt * dSqrt) - (d7 * 4.0d);
            double d13 = -dSqrt;
            r rVar = d12 < 0.0d ? new r(0.0d, Math.sqrt(Math.abs(d12))) : new r(Math.sqrt(d12), 0.0d);
            rVar.f3842a = (rVar.f3842a + d13) * 0.5d;
            rVar.f3843b *= 0.5d;
            r rVar2 = d12 < 0.0d ? new r(0.0d, Math.sqrt(Math.abs(d12))) : new r(Math.sqrt(d12), 0.0d);
            double d14 = -1;
            double d15 = rVar2.f3842a * d14;
            double d16 = rVar2.f3843b * d14;
            rVar2.f3842a = (d15 + d13) * 0.5d;
            rVar2.f3843b = d16 * 0.5d;
            if (d10 == 0.0d && d9 == 0.0d) {
                j2 = 0;
            } else {
                if (d10 < 0.0d) {
                    d9 = -d9;
                }
                double dAbs = Math.abs(d10);
                if (d8 > 1.0d) {
                    double d17 = rVar.f3842a;
                    double d18 = rVar2.f3842a;
                    double d19 = d17 - d18;
                    double d20 = ((d17 * dAbs) - d9) / d19;
                    double d21 = dAbs - d20;
                    double dLog2 = Math.log(Math.abs(d11 / d21)) / d17;
                    double dLog3 = Math.log(Math.abs(d11 / d20)) / d18;
                    if (Double.isInfinite(dLog2) || Double.isNaN(dLog2)) {
                        dLog2 = dLog3;
                    } else if (!Double.isInfinite(dLog3) && !Double.isNaN(dLog3)) {
                        dLog2 = Math.max(dLog2, dLog3);
                    }
                    double d22 = d21 * r31;
                    double dLog4 = Math.log(d22 / ((-d20) * d18)) / (d18 - r31);
                    if (Double.isNaN(dLog4) || dLog4 <= 0.0d) {
                        d4 = -d11;
                    } else {
                        if (dLog4 > 0.0d) {
                            if ((-((Math.exp(dLog4 * d18) * d20) + (Math.exp(d17 * dLog4) * d21))) < d11) {
                                if (d20 > 0.0d && d21 < 0.0d) {
                                    dLog2 = 0.0d;
                                }
                                d4 = -d11;
                            }
                        }
                        d4 = d11;
                        dLog2 = Math.log((-((d20 * d18) * d18)) / (d22 * r31)) / d19;
                    }
                    double d23 = d4;
                    dLog = dLog2;
                    double d24 = d20 * d18;
                    if (Math.abs((Math.exp(d18 * dLog) * d24) + (Math.exp(r31 * dLog) * d22)) >= 1.0E-4d) {
                        double d25 = dLog;
                        int i2 = 0;
                        double dAbs2 = Double.MAX_VALUE;
                        for (double d26 = 0.001d; dAbs2 > d26 && i2 < 100; d26 = 0.001d) {
                            i2++;
                            double d27 = r31 * d25;
                            double d28 = d18 * d25;
                            double dExp = d25 - ((((Math.exp(d28) * d20) + (Math.exp(d27) * d21)) + d23) / ((Math.exp(d28) * d24) + (Math.exp(d27) * d22)));
                            dAbs2 = Math.abs(d25 - dExp);
                            d25 = dExp;
                        }
                        dLog = d25;
                    }
                } else if (d8 < 1.0d) {
                    d2 = d11;
                    double d29 = rVar.f3842a;
                    double d30 = (d9 - (d29 * dAbs)) / rVar.f3843b;
                    dLog = Math.log(d2 / Math.sqrt((d30 * d30) + (dAbs * dAbs))) / d29;
                } else {
                    d2 = d11;
                    double d31 = rVar.f3842a;
                    double d32 = d31 * dAbs;
                    double d33 = d9 - d32;
                    double dLog5 = Math.log(Math.abs(d2 / dAbs)) / d31;
                    double dLog6 = Math.log(Math.abs(d2 / d33));
                    double dLog7 = dLog6;
                    for (int i3 = 0; i3 < 6; i3++) {
                        dLog7 = dLog6 - Math.log(Math.abs(dLog7 / d31));
                    }
                    double d34 = dLog7 / d31;
                    if (Double.isInfinite(dLog5) || Double.isNaN(dLog5)) {
                        dLog5 = d34;
                    } else if (!Double.isInfinite(d34) && !Double.isNaN(d34)) {
                        dLog5 = Math.max(dLog5, d34);
                    }
                    double d35 = (-(d32 + d33)) / (d31 * d33);
                    double d36 = d31 * d35;
                    double d37 = dLog5;
                    double dExp2 = (Math.exp(d36) * d33 * d35) + (Math.exp(d36) * dAbs);
                    if (Double.isNaN(d35) || d35 <= 0.0d) {
                        d2 = -d2;
                        d3 = d37;
                    } else if (d35 <= 0.0d || (-dExp2) >= d2) {
                        d3 = (-(2.0d / d31)) - (dAbs / d33);
                    } else {
                        d2 = -d2;
                        d3 = (d33 >= 0.0d || dAbs <= 0.0d) ? d37 : 0.0d;
                    }
                    int i4 = 0;
                    double d38 = Double.MAX_VALUE;
                    while (d38 > 0.001d && i4 < 100) {
                        i4++;
                        double d39 = d31 * d3;
                        double dExp3 = d3 - (((Math.exp(d39) * ((d33 * d3) + dAbs)) + d2) / (Math.exp(d39) * (((d39 + ((double) 1)) * d33) + d32)));
                        double dAbs3 = Math.abs(d3 - dExp3);
                        d3 = dExp3;
                        d38 = dAbs3;
                    }
                    dLog = d3;
                }
                j2 = (long) (dLog * 1000.0d);
            }
        }
        return j2 * 1000000;
    }
}
