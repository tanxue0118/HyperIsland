package O;

import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class d implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f1535a;

    public d(float f) {
        this.f1535a = f;
    }

    @Override // O.c
    public final long a(long j2, long j3, E0.j jVar) {
        long jB = w.b(((int) (j3 >> 32)) - ((int) (j2 >> 32)), ((int) (j3 & 4294967295L)) - ((int) (j2 & 4294967295L)));
        float f = 1;
        return p004b0.c.d(Math.round((this.f1535a + f) * (((int) (jB >> 32)) / 2.0f)), Math.round((f - 1.0f) * (((int) (jB & 4294967295L)) / 2.0f)));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof d) {
            return Float.compare(this.f1535a, ((d) obj).f1535a) == 0 && Float.compare(-1.0f, -1.0f) == 0;
        }
        return false;
    }

    public final int hashCode() {
        return Float.hashCode(-1.0f) + (Float.hashCode(this.f1535a) * 31);
    }

    public final String toString() {
        return "BiasAbsoluteAlignment(horizontalBias=" + this.f1535a + ", verticalBias=-1.0)";
    }
}
