package E0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final m[] f735b = {new m(0), new m(4294967296L), new m(8589934592L)};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f736c = p000a.a.G(Float.NaN, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f737a;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static final long b(long j2) {
        return f735b[(int) ((j2 & 1095216660480L) >>> 32)].f738a;
    }

    public static final float c(long j2) {
        return Float.intBitsToFloat((int) (j2 & 4294967295L));
    }

    public static String d(long j2) {
        long jB = b(j2);
        if (m.a(jB, 0L)) {
            return "Unspecified";
        }
        if (m.a(jB, 4294967296L)) {
            return c(j2) + ".sp";
        }
        if (!m.a(jB, 8589934592L)) {
            return "Invalid";
        }
        return c(j2) + ".em";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof l) {
            return this.f737a == ((l) obj).f737a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f737a);
    }

    public final String toString() {
        return d(this.f737a);
    }
}
