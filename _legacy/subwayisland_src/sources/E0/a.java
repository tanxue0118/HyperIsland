package E0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f718a;

    public /* synthetic */ a(long j2) {
        this.f718a = j2;
    }

    public static long a(long j2, int i2, int i3, int i4) {
        int iJ = (i4 & 1) != 0 ? j(j2) : 0;
        if ((i4 & 2) != 0) {
            i2 = h(j2);
        }
        int i5 = (i4 & 4) != 0 ? i(j2) : 0;
        if ((i4 & 8) != 0) {
            i3 = g(j2);
        }
        if (!(i5 >= 0 && iJ >= 0)) {
            p000a.a.R("minHeight(" + i5 + ") and minWidth(" + iJ + ") must be >= 0");
            throw null;
        }
        if (!(i2 >= iJ)) {
            p000a.a.R("maxWidth(" + i2 + ") must be >= minWidth(" + iJ + ')');
            throw null;
        }
        if (i3 >= i5) {
            return p004b0.c.y(iJ, i2, i5, i3);
        }
        p000a.a.R("maxHeight(" + i3 + ") must be >= minHeight(" + i5 + ')');
        throw null;
    }

    public static final boolean b(long j2, long j3) {
        return j2 == j3;
    }

    public static final boolean c(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
        return (((int) (j2 >> (i3 + 46))) & ((1 << (18 - i3)) - 1)) != 0;
    }

    public static final boolean d(long j2) {
        int i2 = (int) (3 & j2);
        return (((int) (j2 >> 33)) & ((1 << (((((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1)) + 13)) - 1)) != 0;
    }

    public static final boolean e(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
        int i4 = (1 << (18 - i3)) - 1;
        int i5 = ((int) (j2 >> (i3 + 15))) & i4;
        int i6 = ((int) (j2 >> (i3 + 46))) & i4;
        return i5 == (i6 == 0 ? Integer.MAX_VALUE : i6 - 1);
    }

    public static final boolean f(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (1 << (((((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1)) + 13)) - 1;
        int i4 = ((int) (j2 >> 2)) & i3;
        int i5 = ((int) (j2 >> 33)) & i3;
        return i4 == (i5 == 0 ? Integer.MAX_VALUE : i5 - 1);
    }

    public static final int g(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
        int i4 = ((int) (j2 >> (i3 + 46))) & ((1 << (18 - i3)) - 1);
        if (i4 == 0) {
            return Integer.MAX_VALUE;
        }
        return i4 - 1;
    }

    public static final int h(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (int) (j2 >> 33);
        int i4 = i3 & ((1 << (((((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1)) + 13)) - 1);
        if (i4 == 0) {
            return Integer.MAX_VALUE;
        }
        return i4 - 1;
    }

    public static final int i(long j2) {
        int i2 = (int) (3 & j2);
        int i3 = (((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1);
        return ((int) (j2 >> (i3 + 15))) & ((1 << (18 - i3)) - 1);
    }

    public static final int j(long j2) {
        int i2 = (int) (3 & j2);
        return ((int) (j2 >> 2)) & ((1 << (((((i2 & 2) >> 1) * 3) + ((i2 & 1) << 1)) + 13)) - 1);
    }

    public static String k(long j2) {
        int iH = h(j2);
        String strValueOf = iH == Integer.MAX_VALUE ? "Infinity" : String.valueOf(iH);
        int iG = g(j2);
        return "Constraints(minWidth = " + j(j2) + ", maxWidth = " + strValueOf + ", minHeight = " + i(j2) + ", maxHeight = " + (iG != Integer.MAX_VALUE ? String.valueOf(iG) : "Infinity") + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f718a == ((a) obj).f718a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f718a);
    }

    public final String toString() {
        return k(this.f718a);
    }
}
