package p045s0;

import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f4798a;

    public u(t tVar) {
        this.f4798a = tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (!i.a(this.f4798a, uVar.f4798a)) {
            return false;
        }
        uVar.getClass();
        return i.a(null, null);
    }

    public final int hashCode() {
        t tVar = this.f4798a;
        if (tVar != null) {
            return tVar.hashCode();
        }
        return 0;
    }

    public final String toString() {
        return "PlatformTextStyle(spanStyle=null, paragraphSyle=" + this.f4798a + ')';
    }
}
