package D0;

/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f669c = new l(1.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f670a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f671b;

    public l(float f, float f2) {
        this.f670a = f;
        this.f671b = f2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f670a == lVar.f670a && this.f671b == lVar.f671b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f671b) + (Float.hashCode(this.f670a) * 31);
    }

    public final String toString() {
        return "TextGeometricTransform(scaleX=" + this.f670a + ", skewX=" + this.f671b + ')';
    }
}
