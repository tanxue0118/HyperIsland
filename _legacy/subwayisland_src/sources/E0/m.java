package E0;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f738a;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            return this.f738a == ((m) obj).f738a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f738a);
    }

    public final String toString() {
        long j2 = this.f738a;
        if (a(j2, 0L)) {
            return "Unspecified";
        }
        if (a(j2, 4294967296L)) {
            return "Sp";
        }
        return a(j2, 8589934592L) ? "Em" : "Invalid";
    }
}
