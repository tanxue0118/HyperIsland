package V;

/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f1770b = AbstractC0106m.c(4278190080L);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final long f1771c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final long f1772d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f1773e;
    public static final long f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final long f1774g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f1775h = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1776a;

    static {
        AbstractC0106m.c(4282664004L);
        AbstractC0106m.c(4287137928L);
        AbstractC0106m.c(4291611852L);
        f1771c = AbstractC0106m.c(4294967295L);
        f1772d = AbstractC0106m.c(4294901760L);
        AbstractC0106m.c(4278255360L);
        f1773e = AbstractC0106m.c(4278190335L);
        AbstractC0106m.c(4294967040L);
        AbstractC0106m.c(4278255615L);
        AbstractC0106m.c(4294902015L);
        f = AbstractC0106m.b(0);
        f1774g = AbstractC0106m.a(0.0f, 0.0f, 0.0f, 0.0f, W.e.f1874s);
    }

    public /* synthetic */ q(long j2) {
        this.f1776a = j2;
    }

    public static final long a(long j2, W.c cVar) {
        W.h hVarE;
        W.c cVarF = f(j2);
        int i2 = cVarF.f1855c;
        int i3 = cVar.f1855c;
        if ((i2 | i3) < 0) {
            hVarE = W.k.e(cVarF, cVar, 0);
        } else {
            p023j.s sVar = W.i.f1883a;
            int i4 = i2 | (i3 << 6);
            Object objE = sVar.e(i4);
            if (objE == null) {
                objE = W.k.e(cVarF, cVar, 0);
                sVar.h(i4, objE);
            }
            hVarE = (W.h) objE;
        }
        return hVarE.a(j2);
    }

    public static long b(float f2, long j2) {
        return AbstractC0106m.a(h(j2), g(j2), e(j2), f2, f(j2));
    }

    public static final boolean c(long j2, long j3) {
        return j2 == j3;
    }

    public static final float d(long j2) {
        float fU;
        float f2;
        if ((63 & j2) == 0) {
            fU = (float) p004b0.c.U((j2 >>> 56) & 255);
            f2 = 255.0f;
        } else {
            fU = (float) p004b0.c.U((j2 >>> 6) & 1023);
            f2 = 1023.0f;
        }
        return fU / f2;
    }

    public static final float e(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) p004b0.c.U((j2 >>> 32) & 255)) / 255.0f;
        }
        short s2 = (short) ((j2 >>> 16) & 65535);
        int i5 = Short.MIN_VALUE & s2;
        int i6 = ((65535 & s2) >>> 10) & 31;
        int i7 = s2 & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - u.f1781a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final W.c f(long j2) {
        float[] fArr = W.e.f1857a;
        return W.e.f1876u[(int) (j2 & 63)];
    }

    public static final float g(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) p004b0.c.U((j2 >>> 40) & 255)) / 255.0f;
        }
        short s2 = (short) ((j2 >>> 32) & 65535);
        int i5 = Short.MIN_VALUE & s2;
        int i6 = ((65535 & s2) >>> 10) & 31;
        int i7 = s2 & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - u.f1781a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static final float h(long j2) {
        int i2;
        int i3;
        int i4;
        if ((63 & j2) == 0) {
            return ((float) p004b0.c.U((j2 >>> 48) & 255)) / 255.0f;
        }
        short s2 = (short) ((j2 >>> 48) & 65535);
        int i5 = Short.MIN_VALUE & s2;
        int i6 = ((65535 & s2) >>> 10) & 31;
        int i7 = s2 & 1023;
        if (i6 != 0) {
            int i8 = i7 << 13;
            if (i6 == 31) {
                i2 = 255;
                if (i8 != 0) {
                    i8 |= 4194304;
                }
            } else {
                i2 = i6 + 112;
            }
            int i9 = i2;
            i3 = i8;
            i4 = i9;
        } else {
            if (i7 != 0) {
                float fIntBitsToFloat = Float.intBitsToFloat(i7 + 1056964608) - u.f1781a;
                return i5 == 0 ? fIntBitsToFloat : -fIntBitsToFloat;
            }
            i4 = 0;
            i3 = 0;
        }
        return Float.intBitsToFloat((i4 << 23) | (i5 << 16) | i3);
    }

    public static String i(long j2) {
        return "Color(" + h(j2) + ", " + g(j2) + ", " + e(j2) + ", " + d(j2) + ", " + f(j2).f1853a + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof q) {
            return this.f1776a == ((q) obj).f1776a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1776a);
    }

    public final String toString() {
        return i(this.f1776a);
    }
}
