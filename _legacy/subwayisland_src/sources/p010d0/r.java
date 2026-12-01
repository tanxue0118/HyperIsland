package p010d0;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f2459a;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static String b(long j2) {
        return "PointerId(value=" + j2 + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            return this.f2459a == ((r) obj).f2459a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2459a);
    }

    public final String toString() {
        return b(this.f2459a);
    }
}
