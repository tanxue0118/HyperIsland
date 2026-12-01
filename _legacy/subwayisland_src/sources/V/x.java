package V;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1783a;

    public static final boolean a(int i2, int i3) {
        return i2 == i3;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof x) {
            return this.f1783a == ((x) obj).f1783a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1783a);
    }

    public final String toString() {
        int i2 = this.f1783a;
        if (a(i2, 0)) {
            return "Argb8888";
        }
        if (a(i2, 1)) {
            return "Alpha8";
        }
        if (a(i2, 2)) {
            return "Rgb565";
        }
        if (a(i2, 3)) {
            return "F16";
        }
        return a(i2, 4) ? "Gpu" : "Unknown";
    }
}
