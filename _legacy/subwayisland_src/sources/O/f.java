package O;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1537a;

    public f(float f) {
        this.f1537a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof f) && Float.compare(this.f1537a, ((f) obj).f1537a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1537a);
    }

    public final String toString() {
        return "Vertical(bias=" + this.f1537a + ')';
    }
}
