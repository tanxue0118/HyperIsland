package O;

/* JADX INFO: loaded from: classes.dex */
public final class g implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1538a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f1539b;

    public g(float f, float f2) {
        this.f1538a = f;
        this.f1539b = f2;
    }

    @Override // O.c
    public final long a(long j2, long j3, E0.j jVar) {
        float f = (((int) (j3 >> 32)) - ((int) (j2 >> 32))) / 2.0f;
        float f2 = (((int) (j3 & 4294967295L)) - ((int) (j2 & 4294967295L))) / 2.0f;
        E0.j jVar2 = E0.j.f732d;
        float f3 = this.f1538a;
        if (jVar != jVar2) {
            f3 *= -1;
        }
        float f4 = 1;
        return p004b0.c.d(Math.round((f3 + f4) * f), Math.round((f4 + this.f1539b) * f2));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        return Float.compare(this.f1538a, gVar.f1538a) == 0 && Float.compare(this.f1539b, gVar.f1539b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f1539b) + (Float.hashCode(this.f1538a) * 31);
    }

    public final String toString() {
        return "BiasAlignment(horizontalBias=" + this.f1538a + ", verticalBias=" + this.f1539b + ')';
    }
}
