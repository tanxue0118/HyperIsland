package p016g1;

import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2640a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2641b;

    public k(String str, int i2) {
        this.f2640a = str;
        this.f2641b = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return i.a(this.f2640a, kVar.f2640a) && this.f2641b == kVar.f2641b;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2641b) + (this.f2640a.hashCode() * 31);
    }

    public final String toString() {
        return "SuResult(out=" + this.f2640a + ", code=" + this.f2641b + ")";
    }
}
