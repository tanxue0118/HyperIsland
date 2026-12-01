package E0;

/* JADX INFO: loaded from: classes.dex */
public final class k implements F0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f734a;

    public k(float f) {
        this.f734a = f;
    }

    @Override // F0.a
    public final float a(float f) {
        return f * this.f734a;
    }

    @Override // F0.a
    public final float b(float f) {
        return f / this.f734a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof k) && Float.compare(this.f734a, ((k) obj).f734a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f734a);
    }

    public final String toString() {
        return "LinearFontScaleConverter(fontScale=" + this.f734a + ')';
    }
}
