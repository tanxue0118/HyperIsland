package E0;

/* JADX INFO: loaded from: classes.dex */
public interface b {
    float C();

    default long G(float f) {
        return d0(W(f));
    }

    default float V(long j2) {
        if (!m.a(l.b(j2), 4294967296L)) {
            throw new IllegalStateException("Only Sp can convert to Px");
        }
        float[] fArr = F0.b.f764a;
        if (C() < 1.03f) {
            return C() * l.c(j2);
        }
        F0.a aVarA = F0.b.a(C());
        if (aVarA != null) {
            return aVarA.a(l.c(j2));
        }
        return C() * l.c(j2);
    }

    default float W(float f) {
        return f / c();
    }

    default long Z(long j2) {
        if (j2 != 9205357640488583168L) {
            return p000a.a.c(j0(Float.intBitsToFloat((int) (j2 >> 32))), j0(Float.intBitsToFloat((int) (j2 & 4294967295L))));
        }
        return 9205357640488583168L;
    }

    float c();

    default float d(long j2) {
        if (m.a(l.b(j2), 4294967296L)) {
            return j0(V(j2));
        }
        throw new IllegalStateException("Only Sp can convert to Px");
    }

    default long d0(float f) {
        float[] fArr = F0.b.f764a;
        if (!(C() >= 1.03f)) {
            return p000a.a.G(f / C(), 4294967296L);
        }
        F0.a aVarA = F0.b.a(C());
        return p000a.a.G(aVarA != null ? aVarA.b(f) : f / C(), 4294967296L);
    }

    default long f0(long j2) {
        if (j2 == 9205357640488583168L) {
            return 9205357640488583168L;
        }
        float fW = W(U.f.d(j2));
        return (((long) Float.floatToRawIntBits(W(U.f.b(j2)))) & 4294967295L) | (Float.floatToRawIntBits(fW) << 32);
    }

    default float j0(float f) {
        return c() * f;
    }

    default int l(float f) {
        float fJ0 = j0(f);
        if (Float.isInfinite(fJ0)) {
            return Integer.MAX_VALUE;
        }
        return Math.round(fJ0);
    }
}
