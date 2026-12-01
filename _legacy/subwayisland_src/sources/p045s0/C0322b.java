package p045s0;

import C.AbstractC0026n;
import w1.i;

/* JADX INFO: renamed from: s0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0322b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f4735a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4736b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4737c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f4738d;

    public /* synthetic */ C0322b(int i2, int i3, Object obj) {
        this(obj, i2, i3, "");
    }

    public final C0324d a(int i2) {
        int i3 = this.f4737c;
        if (i3 != Integer.MIN_VALUE) {
            i2 = i3;
        }
        if (i2 == Integer.MIN_VALUE) {
            throw new IllegalStateException("Item.end should be set first");
        }
        return new C0324d(this.f4735a, this.f4736b, i2, this.f4738d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0322b)) {
            return false;
        }
        C0322b c0322b = (C0322b) obj;
        return i.a(this.f4735a, c0322b.f4735a) && this.f4736b == c0322b.f4736b && this.f4737c == c0322b.f4737c && i.a(this.f4738d, c0322b.f4738d);
    }

    public final int hashCode() {
        Object obj = this.f4735a;
        return this.f4738d.hashCode() + AbstractC0026n.b(this.f4737c, AbstractC0026n.b(this.f4736b, (obj == null ? 0 : obj.hashCode()) * 31, 31), 31);
    }

    public final String toString() {
        return "MutableRange(item=" + this.f4735a + ", start=" + this.f4736b + ", end=" + this.f4737c + ", tag=" + this.f4738d + ')';
    }

    public C0322b(Object obj, int i2, int i3, String str) {
        this.f4735a = obj;
        this.f4736b = i2;
        this.f4737c = i3;
        this.f4738d = str;
    }
}
