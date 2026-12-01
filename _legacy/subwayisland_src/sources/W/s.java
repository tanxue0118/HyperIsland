package W;

/* JADX INFO: loaded from: classes.dex */
public final class s {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final double f1914a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final double f1915b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final double f1916c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final double f1917d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final double f1918e;
    public final double f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final double f1919g;

    public /* synthetic */ s(double d2, double d3, double d4, double d5, double d6) {
        this(d2, d3, d4, d5, d6, 0.0d, 0.0d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return Double.compare(this.f1914a, sVar.f1914a) == 0 && Double.compare(this.f1915b, sVar.f1915b) == 0 && Double.compare(this.f1916c, sVar.f1916c) == 0 && Double.compare(this.f1917d, sVar.f1917d) == 0 && Double.compare(this.f1918e, sVar.f1918e) == 0 && Double.compare(this.f, sVar.f) == 0 && Double.compare(this.f1919g, sVar.f1919g) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f1919g) + ((Double.hashCode(this.f) + ((Double.hashCode(this.f1918e) + ((Double.hashCode(this.f1917d) + ((Double.hashCode(this.f1916c) + ((Double.hashCode(this.f1915b) + (Double.hashCode(this.f1914a) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "TransferParameters(gamma=" + this.f1914a + ", a=" + this.f1915b + ", b=" + this.f1916c + ", c=" + this.f1917d + ", d=" + this.f1918e + ", e=" + this.f + ", f=" + this.f1919g + ')';
    }

    public s(double d2, double d3, double d4, double d5, double d6, double d7, double d8) {
        this.f1914a = d2;
        this.f1915b = d3;
        this.f1916c = d4;
        this.f1917d = d5;
        this.f1918e = d6;
        this.f = d7;
        this.f1919g = d8;
        if (Double.isNaN(d3) || Double.isNaN(d4) || Double.isNaN(d5) || Double.isNaN(d6) || Double.isNaN(d7) || Double.isNaN(d8) || Double.isNaN(d2)) {
            throw new IllegalArgumentException("Parameters cannot be NaN");
        }
        if (d6 < 0.0d || d6 > 1.0d) {
            throw new IllegalArgumentException("Parameter d must be in the range [0..1], was " + d6);
        }
        if (d6 == 0.0d && (d3 == 0.0d || d2 == 0.0d)) {
            throw new IllegalArgumentException("Parameter a or g is zero, the transfer function is constant");
        }
        if (d6 >= 1.0d && d5 == 0.0d) {
            throw new IllegalArgumentException("Parameter c is zero, the transfer function is constant");
        }
        if ((d3 == 0.0d || d2 == 0.0d) && d5 == 0.0d) {
            throw new IllegalArgumentException("Parameter a or g is zero, and c is zero, the transfer function is constant");
        }
        if (d5 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be increasing");
        }
        if (d3 < 0.0d || d2 < 0.0d) {
            throw new IllegalArgumentException("The transfer function must be positive or increasing");
        }
    }
}
