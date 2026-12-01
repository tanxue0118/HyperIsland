package p045s0;

import C.AbstractC0026n;
import w1.i;

/* JADX INFO: renamed from: s0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0324d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4743a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4744b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4745c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4746d;

    public C0324d(Object obj, int i2, int i3, String str) {
        this.f4743a = obj;
        this.f4744b = i2;
        this.f4745c = i3;
        this.f4746d = str;
        if (i2 > i3) {
            throw new IllegalArgumentException("Reversed range is not supported");
        }
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0324d)) {
            return false;
        }
        C0324d c0324d = (C0324d) obj;
        return i.a(this.f4743a, c0324d.f4743a) && this.f4744b == c0324d.f4744b && this.f4745c == c0324d.f4745c && i.a(this.f4746d, c0324d.f4746d);
    }

    public final int hashCode() {
        Object obj = this.f4743a;
        return this.f4746d.hashCode() + AbstractC0026n.b(this.f4745c, AbstractC0026n.b(this.f4744b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "Range(item=" + this.f4743a + ", start=" + this.f4744b + ", end=" + this.f4745c + ", tag=" + this.f4746d + ')';
    }

    public C0324d(int i2, int i3, Object obj) {
        this(obj, i2, i3, "");
    }
}
