package W;

import C.AbstractC0026n;

/* JADX INFO: loaded from: classes.dex */
public abstract class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f1853a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1854b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f1855c;

    public c(int i2, long j2, String str) {
        this.f1853a = str;
        this.f1854b = j2;
        this.f1855c = i2;
        if (str.length() == 0) {
            throw new IllegalArgumentException("The name of a color space cannot be null and must contain at least 1 character");
        }
        if (i2 < -1 || i2 > 63) {
            throw new IllegalArgumentException("The id must be between -1 and 63");
        }
    }

    public abstract float a(int i2);

    public abstract float b(int i2);

    public boolean c() {
        return false;
    }

    public abstract long d(float f, float f2, float f3);

    public abstract float e(float f, float f2, float f3);

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f1855c == cVar.f1855c && w1.i.a(this.f1853a, cVar.f1853a)) {
            return b.a(this.f1854b, cVar.f1854b);
        }
        return false;
    }

    public abstract long f(float f, float f2, float f3, float f4, c cVar);

    public int hashCode() {
        int iHashCode = this.f1853a.hashCode() * 31;
        int i2 = b.f1852e;
        return AbstractC0026n.d(this.f1854b, iHashCode, 31) + this.f1855c;
    }

    public final String toString() {
        return this.f1853a + " (id=" + this.f1855c + ", model=" + ((Object) b.b(this.f1854b)) + ')';
    }
}
