package D0;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f675c = new n(2, false);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final n f676d = new n(1, true);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f677a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f678b;

    public n(int i2, boolean z2) {
        this.f677a = i2;
        this.f678b = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f677a == nVar.f677a && this.f678b == nVar.f678b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f678b) + (Integer.hashCode(this.f677a) * 31);
    }

    public final String toString() {
        if (equals(f675c)) {
            return "TextMotion.Static";
        }
        return equals(f676d) ? "TextMotion.Animated" : "Invalid";
    }
}
