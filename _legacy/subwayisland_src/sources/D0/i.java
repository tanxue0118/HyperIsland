package D0;

/* JADX INFO: loaded from: classes.dex */
public final class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f667a;

    public static final boolean a(int i2, int i3) {
        return i2 == i3;
    }

    public static String b(int i2) {
        if (a(i2, 1)) {
            return "Ltr";
        }
        if (a(i2, 2)) {
            return "Rtl";
        }
        if (a(i2, 3)) {
            return "Content";
        }
        if (a(i2, 4)) {
            return "ContentOrLtr";
        }
        if (a(i2, 5)) {
            return "ContentOrRtl";
        }
        return a(i2, Integer.MIN_VALUE) ? "Unspecified" : "Invalid";
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            return this.f667a == ((i) obj).f667a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f667a);
    }

    public final String toString() {
        return b(this.f667a);
    }
}
