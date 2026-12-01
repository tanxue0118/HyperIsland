package p029l;

import C.AbstractC0026n;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3718a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f3720c;

    public c(float f, float f2, long j2) {
        this.f3718a = f;
        this.f3719b = f2;
        this.f3720c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return Float.compare(this.f3718a, cVar.f3718a) == 0 && Float.compare(this.f3719b, cVar.f3719b) == 0 && this.f3720c == cVar.f3720c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f3720c) + AbstractC0026n.a(this.f3719b, Float.hashCode(this.f3718a) * 31, 31);
    }

    public final String toString() {
        return "FlingInfo(initialVelocity=" + this.f3718a + ", distance=" + this.f3719b + ", duration=" + this.f3720c + ')';
    }
}
