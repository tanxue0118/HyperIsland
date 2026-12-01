package p030m;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f3743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f3744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public double f3746d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public double f3747e;
    public double f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public float f3748g;

    public final long a(float f, float f2, long j2) {
        double dCos;
        double dExp;
        if (!this.f3745c) {
            if (this.f3743a == Float.MAX_VALUE) {
                throw new IllegalStateException("Error: Final position of the spring must be set before the animation starts");
            }
            float f3 = this.f3748g;
            double d2 = f3;
            double d3 = d2 * d2;
            if (f3 > 1.0f) {
                double d4 = this.f3744b;
                double d5 = d3 - ((double) 1);
                this.f3746d = (Math.sqrt(d5) * d4) + (((double) (-f3)) * d4);
                double d6 = -this.f3748g;
                double d7 = this.f3744b;
                this.f3747e = (d6 * d7) - (Math.sqrt(d5) * d7);
            } else if (f3 >= 0.0f && f3 < 1.0f) {
                this.f = Math.sqrt(((double) 1) - d3) * this.f3744b;
            }
            this.f3745c = true;
        }
        float f4 = f - this.f3743a;
        double d8 = j2 / 1000.0d;
        float f5 = this.f3748g;
        if (f5 > 1.0f) {
            double d9 = f4;
            double d10 = this.f3747e;
            double d11 = ((d10 * d9) - ((double) f2)) / (d10 - this.f3746d);
            double d12 = d9 - d11;
            dExp = (Math.exp(this.f3746d * d8) * d11) + (Math.exp(d10 * d8) * d12);
            double d13 = this.f3747e;
            double dExp2 = Math.exp(d13 * d8) * d12 * d13;
            double d14 = this.f3746d;
            dCos = (Math.exp(d14 * d8) * d11 * d14) + dExp2;
        } else if (f5 == 1.0f) {
            double d15 = this.f3744b;
            double d16 = f4;
            double d17 = (d15 * d16) + ((double) f2);
            double d18 = (d17 * d8) + d16;
            dExp = Math.exp((-d15) * d8) * d18;
            double dExp3 = Math.exp((-this.f3744b) * d8) * d18;
            double d19 = -this.f3744b;
            dCos = (dExp3 * d19) + (Math.exp(d19 * d8) * d17);
        } else {
            double d20 = ((double) 1) / this.f;
            double d21 = this.f3744b;
            double d22 = f4;
            double d23 = ((((double) f5) * d21 * d22) + ((double) f2)) * d20;
            double dExp4 = Math.exp(((double) (-f5)) * d21 * d8) * ((Math.sin(this.f * d8) * d23) + (Math.cos(this.f * d8) * d22));
            double d24 = this.f3744b;
            float f6 = this.f3748g;
            double d25 = (-d24) * dExp4 * ((double) f6);
            double dExp5 = Math.exp(((double) (-f6)) * d24 * d8);
            double d26 = this.f;
            double dSin = Math.sin(d26 * d8) * (-d26) * d22;
            double d27 = this.f;
            dCos = (((Math.cos(d27 * d8) * d23 * d27) + dSin) * dExp5) + d25;
            dExp = dExp4;
        }
        return (((long) Float.floatToRawIntBits((float) dCos)) & 4294967295L) | (Float.floatToRawIntBits((float) (dExp + ((double) this.f3743a))) << 32);
    }
}
