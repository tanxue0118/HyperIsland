package p045s0;

import w1.i;

/* JADX INFO: renamed from: s0.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0328h extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f4760b;

    public C0328h(String str, D d2) {
        this.f4759a = str;
        this.f4760b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0328h)) {
            return false;
        }
        C0328h c0328h = (C0328h) obj;
        if (!i.a(this.f4759a, c0328h.f4759a)) {
            return false;
        }
        if (!i.a(this.f4760b, c0328h.f4760b)) {
            return false;
        }
        c0328h.getClass();
        return i.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.f4759a.hashCode() * 31;
        D d2 = this.f4760b;
        return (iHashCode + (d2 != null ? d2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Clickable(tag=" + this.f4759a + ')';
    }
}
