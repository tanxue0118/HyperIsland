package p016g1;

import C.AbstractC0026n;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class F {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2581a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2582b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2583c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2584d;

    public F(String str, String str2, long j2, int i2) {
        this.f2581a = str;
        this.f2582b = str2;
        this.f2583c = j2;
        this.f2584d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof F)) {
            return false;
        }
        F f = (F) obj;
        return i.a(this.f2581a, f.f2581a) && i.a(this.f2582b, f.f2582b) && this.f2583c == f.f2583c && this.f2584d == f.f2584d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2584d) + AbstractC0026n.d(this.f2583c, (this.f2582b.hashCode() + (this.f2581a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        return "Snapshot(stage=" + this.f2581a + ", detail=" + this.f2582b + ", at=" + this.f2583c + ", proto=" + this.f2584d + ")";
    }
}
