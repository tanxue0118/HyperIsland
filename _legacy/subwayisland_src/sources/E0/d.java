package E0;

import C.AbstractC0026n;

/* JADX INFO: loaded from: classes.dex */
public final class d implements b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f721d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f722e;
    public final F0.a f;

    public d(float f, float f2, F0.a aVar) {
        this.f721d = f;
        this.f722e = f2;
        this.f = aVar;
    }

    @Override // E0.b
    public final float C() {
        return this.f722e;
    }

    @Override // E0.b
    public final float V(long j2) {
        if (m.a(l.b(j2), 4294967296L)) {
            return this.f.a(l.c(j2));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    @Override // E0.b
    public final float c() {
        return this.f721d;
    }

    @Override // E0.b
    public final long d0(float f) {
        return p000a.a.G(this.f.b(f), 4294967296L);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return Float.compare(this.f721d, dVar.f721d) == 0 && Float.compare(this.f722e, dVar.f722e) == 0 && w1.i.a(this.f, dVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC0026n.a(this.f722e, Float.hashCode(this.f721d) * 31, 31);
    }

    public final String toString() {
        return "DensityWithConverter(density=" + this.f721d + ", fontScale=" + this.f722e + ", converter=" + this.f + ')';
    }
}
