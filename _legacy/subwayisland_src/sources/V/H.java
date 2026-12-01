package V;

import C.AbstractC0026n;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final H f1721d = new H(AbstractC0106m.c(4278190080L), 0, 0.0f);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1722a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1723b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f1724c;

    public H(long j2, long j3, float f) {
        this.f1722a = j2;
        this.f1723b = j3;
        this.f1724c = f;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof H)) {
            return false;
        }
        H h2 = (H) obj;
        return q.c(this.f1722a, h2.f1722a) && U.c.b(this.f1723b, h2.f1723b) && this.f1724c == h2.f1724c;
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        return Float.hashCode(this.f1724c) + AbstractC0026n.d(this.f1723b, Long.hashCode(this.f1722a) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Shadow(color=");
        AbstractC0026n.l(this.f1722a, sb, ", offset=");
        sb.append((Object) U.c.j(this.f1723b));
        sb.append(", blurRadius=");
        sb.append(this.f1724c);
        sb.append(')');
        return sb.toString();
    }
}
