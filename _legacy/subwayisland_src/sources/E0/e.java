package E0;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Comparable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f723d;

    public static final boolean a(float f, float f2) {
        return Float.compare(f, f2) == 0;
    }

    public static String b(float f) {
        if (Float.isNaN(f)) {
            return "Dp.Unspecified";
        }
        return f + ".dp";
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        return Float.compare(this.f723d, ((e) obj).f723d);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof e) {
            return Float.compare(this.f723d, ((e) obj).f723d) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(this.f723d);
    }

    public final String toString() {
        return b(this.f723d);
    }
}
