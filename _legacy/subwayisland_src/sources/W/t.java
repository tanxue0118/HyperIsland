package W;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1920a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1921b;

    public t(float f, float f2) {
        this.f1920a = f;
        this.f1921b = f2;
    }

    public final float[] a() {
        float f = this.f1920a;
        float f2 = this.f1921b;
        return new float[]{f / f2, 1.0f, ((1.0f - f) - f2) / f2};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return Float.compare(this.f1920a, tVar.f1920a) == 0 && Float.compare(this.f1921b, tVar.f1921b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1921b) + (Float.hashCode(this.f1920a) * 31);
    }

    public final String toString() {
        return "WhitePoint(x=" + this.f1920a + ", y=" + this.f1921b + ')';
    }
}
