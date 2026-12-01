package V;

/* JADX INFO: loaded from: classes.dex */
public final class K extends AbstractC0106m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1742b;

    public K(long j2) {
        this.f1742b = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof K) {
            return q.c(this.f1742b, ((K) obj).f1742b);
        }
        return false;
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        return Long.hashCode(this.f1742b);
    }

    @Override // V.AbstractC0106m
    public final void i(float f, long j2, C0099f c0099f) {
        c0099f.c(1.0f);
        long jB = this.f1742b;
        if (f != 1.0f) {
            jB = q.b(q.d(jB) * f, jB);
        }
        c0099f.e(jB);
        if (c0099f.f1755c != null) {
            c0099f.g(null);
        }
    }

    public final String toString() {
        return "SolidColor(value=" + ((Object) q.i(this.f1742b)) + ')';
    }
}
