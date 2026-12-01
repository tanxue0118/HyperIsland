package E0;

import C.AbstractC0026n;

/* JADX INFO: loaded from: classes.dex */
public final class h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f726e = new h(0, 0, 0, 0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f727a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f728b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f729c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f730d;

    public h(int i2, int i3, int i4, int i5) {
        this.f727a = i2;
        this.f728b = i3;
        this.f729c = i4;
        this.f730d = i5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f727a == hVar.f727a && this.f728b == hVar.f728b && this.f729c == hVar.f729c && this.f730d == hVar.f730d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f730d) + AbstractC0026n.b(this.f729c, AbstractC0026n.b(this.f728b, Integer.hashCode(this.f727a) * 31, 31), 31);
    }

    public final String toString() {
        return "IntRect.fromLTRB(" + this.f727a + ", " + this.f728b + ", " + this.f729c + ", " + this.f730d + ')';
    }
}
