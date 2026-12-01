package E0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f724a;

    public final boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f724a == ((f) obj).f724a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f724a);
    }

    public final String toString() {
        long j2 = this.f724a;
        if (j2 == 9205357640488583168L) {
            return "DpSize.Unspecified";
        }
        return ((Object) e.b(Float.intBitsToFloat((int) (j2 >> 32)))) + " x " + ((Object) e.b(Float.intBitsToFloat((int) (j2 & 4294967295L))));
    }
}
