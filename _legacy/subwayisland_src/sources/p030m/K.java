package p030m;

import I1.i;
import p018h0.h;

/* JADX INFO: loaded from: classes.dex */
public final class K implements InterfaceC0251j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3777a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f3778b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final u f3779c;

    public K(int i2, u uVar, int i3) {
        this(i2, 0, (i3 & 4) != 0 ? v.f3856a : uVar);
    }

    @Override // p030m.InterfaceC0251j
    public final O a(i iVar) {
        return new h(this.f3777a, this.f3778b, this.f3779c);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof K)) {
            return false;
        }
        K k2 = (K) obj;
        return k2.f3777a == this.f3777a && k2.f3778b == this.f3778b && w1.i.a(k2.f3779c, this.f3779c);
    }

    public final int hashCode() {
        return ((this.f3779c.hashCode() + (this.f3777a * 31)) * 31) + this.f3778b;
    }

    public K(int i2, int i3, u uVar) {
        this.f3777a = i2;
        this.f3778b = i3;
        this.f3779c = uVar;
    }
}
