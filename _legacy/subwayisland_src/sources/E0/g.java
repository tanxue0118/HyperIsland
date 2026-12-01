package E0;

/* JADX INFO: loaded from: classes.dex */
public final class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f725a;

    public static final long a(long j2, long j3) {
        return (((long) (((int) (j2 >> 32)) - ((int) (j3 >> 32)))) << 32) | (((long) (((int) (j2 & 4294967295L)) - ((int) (j3 & 4294967295L)))) & 4294967295L);
    }

    public static final long b(long j2, long j3) {
        return (((long) (((int) (j2 >> 32)) + ((int) (j3 >> 32)))) << 32) | (((long) (((int) (j2 & 4294967295L)) + ((int) (j3 & 4294967295L)))) & 4294967295L);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            return this.f725a == ((g) obj).f725a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f725a);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("(");
        long j2 = this.f725a;
        sb.append((int) (j2 >> 32));
        sb.append(", ");
        sb.append((int) (j2 & 4294967295L));
        sb.append(')');
        return sb.toString();
    }
}
