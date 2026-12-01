package X;

import E0.j;
import V.o;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public E0.b f1926a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public j f1927b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public o f1928c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f1929d;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f1926a, aVar.f1926a) && this.f1927b == aVar.f1927b && i.a(this.f1928c, aVar.f1928c) && U.f.a(this.f1929d, aVar.f1929d);
    }

    public final int hashCode() {
        return Long.hashCode(this.f1929d) + ((this.f1928c.hashCode() + ((this.f1927b.hashCode() + (this.f1926a.hashCode() * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "DrawParams(density=" + this.f1926a + ", layoutDirection=" + this.f1927b + ", canvas=" + this.f1928c + ", size=" + ((Object) U.f.f(this.f1929d)) + ')';
    }
}
