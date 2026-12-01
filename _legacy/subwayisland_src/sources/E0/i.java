package E0;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f731a;

    public static final boolean a(long j2, long j3) {
        return j2 == j3;
    }

    public static String b(long j2) {
        return ((int) (j2 >> 32)) + " x " + ((int) (j2 & 4294967295L));
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f731a == ((i) obj).f731a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f731a);
    }

    public final String toString() {
        return b(this.f731a);
    }
}
