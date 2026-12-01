package p029l;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3715a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3716b;

    public a(float f, float f2) {
        this.f3715a = f;
        this.f3716b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return Float.compare(this.f3715a, aVar.f3715a) == 0 && Float.compare(this.f3716b, aVar.f3716b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f3716b) + (Float.hashCode(this.f3715a) * 31);
    }

    public final String toString() {
        return "FlingResult(distanceCoefficient=" + this.f3715a + ", velocityCoefficient=" + this.f3716b + ')';
    }
}
