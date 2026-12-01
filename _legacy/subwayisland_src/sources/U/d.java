package U;

import C.AbstractC0026n;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final d f1682e = new d(0.0f, 0.0f, 0.0f, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1683a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1684b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1685c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f1686d;

    public d(float f, float f2, float f3, float f4) {
        this.f1683a = f;
        this.f1684b = f2;
        this.f1685c = f3;
        this.f1686d = f4;
    }

    public final long a() {
        return p000a.a.b((c() / 2.0f) + this.f1683a, (b() / 2.0f) + this.f1684b);
    }

    public final float b() {
        return this.f1686d - this.f1684b;
    }

    public final float c() {
        return this.f1685c - this.f1683a;
    }

    public final d d(d dVar) {
        return new d(Math.max(this.f1683a, dVar.f1683a), Math.max(this.f1684b, dVar.f1684b), Math.min(this.f1685c, dVar.f1685c), Math.min(this.f1686d, dVar.f1686d));
    }

    public final d e(float f, float f2) {
        return new d(this.f1683a + f, this.f1684b + f2, this.f1685c + f, this.f1686d + f2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f1683a, dVar.f1683a) == 0 && Float.compare(this.f1684b, dVar.f1684b) == 0 && Float.compare(this.f1685c, dVar.f1685c) == 0 && Float.compare(this.f1686d, dVar.f1686d) == 0;
    }

    public final d f(long j2) {
        return new d(c.d(j2) + this.f1683a, c.e(j2) + this.f1684b, c.d(j2) + this.f1685c, c.e(j2) + this.f1686d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f1686d) + AbstractC0026n.a(this.f1685c, AbstractC0026n.a(this.f1684b, Float.hashCode(this.f1683a) * 31, 31), 31);
    }

    public final String toString() {
        return "Rect.fromLTRB(" + w.R(this.f1683a) + ", " + w.R(this.f1684b) + ", " + w.R(this.f1685c) + ", " + w.R(this.f1686d) + ')';
    }
}
