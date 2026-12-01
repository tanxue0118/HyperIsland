package O;

/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1536a;

    public e(float f) {
        this.f1536a = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof e) && Float.compare(this.f1536a, ((e) obj).f1536a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1536a);
    }

    public final String toString() {
        return "Horizontal(bias=" + this.f1536a + ')';
    }
}
