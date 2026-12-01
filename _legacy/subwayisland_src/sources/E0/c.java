package E0;

/* JADX INFO: loaded from: classes.dex */
public final class c implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f719d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f720e;

    public c(float f, float f2) {
        this.f719d = f;
        this.f720e = f2;
    }

    @Override // E0.b
    public final float C() {
        return this.f720e;
    }

    @Override // E0.b
    public final float c() {
        return this.f719d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f719d, cVar.f719d) == 0 && Float.compare(this.f720e, cVar.f720e) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f720e) + (Float.hashCode(this.f719d) * 31);
    }

    public final String toString() {
        return "DensityImpl(density=" + this.f719d + ", fontScale=" + this.f720e + ')';
    }
}
