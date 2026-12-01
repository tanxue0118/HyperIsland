package p047t0;

import C.AbstractC0026n;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4890a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4891b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4892c;

    public j(int i2, int i3, boolean z2) {
        this.f4890a = i2;
        this.f4891b = i3;
        this.f4892c = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return this.f4890a == jVar.f4890a && this.f4891b == jVar.f4891b && this.f4892c == jVar.f4892c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f4892c) + AbstractC0026n.b(this.f4891b, Integer.hashCode(this.f4890a) * 31, 31);
    }

    public final String toString() {
        return "BidiRun(start=" + this.f4890a + ", end=" + this.f4891b + ", isRtl=" + this.f4892c + ')';
    }
}
