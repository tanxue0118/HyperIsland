package p012e0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public long f2510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public float f2511b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f2510a == aVar.f2510a && Float.compare(this.f2511b, aVar.f2511b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2511b) + (Long.hashCode(this.f2510a) * 31);
    }

    public final String toString() {
        return "DataPointAtTime(time=" + this.f2510a + ", dataPoint=" + this.f2511b + ')';
    }
}
