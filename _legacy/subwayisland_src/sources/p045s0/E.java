package p045s0;

import p033n.AbstractC0274s;

/* JADX INFO: loaded from: classes.dex */
public final class E {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f4721b = AbstractC0274s.b(0, 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f4722c = 0;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4723a;

    public static final int a(long j2) {
        int i2 = (int) (j2 >> 32);
        int i3 = (int) (j2 & 4294967295L);
        return i2 > i3 ? i3 : i2;
    }

    public static String b(long j2) {
        return "TextRange(" + ((int) (j2 >> 32)) + ", " + ((int) (j2 & 4294967295L)) + ')';
    }

    public final boolean equals(Object obj) {
        if (obj instanceof E) {
            return this.f4723a == ((E) obj).f4723a;
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f4723a);
    }

    public final String toString() {
        return b(this.f4723a);
    }
}
