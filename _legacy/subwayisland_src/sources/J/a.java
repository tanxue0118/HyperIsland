package J;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f1208a;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && this.f1208a == ((a) obj).f1208a;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f1208a);
    }

    public final String toString() {
        return "DeltaCounter(count=" + this.f1208a + ')';
    }
}
