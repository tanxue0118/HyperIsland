package p030m;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public double f3842a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public double f3843b;

    public r(double d2, double d3) {
        this.f3842a = d2;
        this.f3843b = d3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        return Double.compare(this.f3842a, rVar.f3842a) == 0 && Double.compare(this.f3843b, rVar.f3843b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f3843b) + (Double.hashCode(this.f3842a) * 31);
    }

    public final String toString() {
        return "ComplexDouble(_real=" + this.f3842a + ", _imaginary=" + this.f3843b + ')';
    }
}
