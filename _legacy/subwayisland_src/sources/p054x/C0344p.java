package p054x;

import w1.i;

/* JADX INFO: renamed from: x.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0344p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0343o f5330a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0343o f5331b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5332c;

    public C0344p(C0343o c0343o, C0343o c0343o2, boolean z2) {
        this.f5330a = c0343o;
        this.f5331b = c0343o2;
        this.f5332c = z2;
    }

    public static C0344p a(C0344p c0344p, C0343o c0343o, C0343o c0343o2, boolean z2, int i2) {
        if ((i2 & 1) != 0) {
            c0343o = c0344p.f5330a;
        }
        if ((i2 & 2) != 0) {
            c0343o2 = c0344p.f5331b;
        }
        if ((i2 & 4) != 0) {
            z2 = c0344p.f5332c;
        }
        c0344p.getClass();
        return new C0344p(c0343o, c0343o2, z2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0344p)) {
            return false;
        }
        C0344p c0344p = (C0344p) obj;
        return i.a(this.f5330a, c0344p.f5330a) && i.a(this.f5331b, c0344p.f5331b) && this.f5332c == c0344p.f5332c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5332c) + ((this.f5331b.hashCode() + (this.f5330a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Selection(start=" + this.f5330a + ", end=" + this.f5331b + ", handlesCrossed=" + this.f5332c + ')';
    }
}
