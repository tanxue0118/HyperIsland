package p045s0;

import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4729a;

    public H(String str) {
        this.f4729a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof H) {
            return i.a(this.f4729a, ((H) obj).f4729a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4729a.hashCode();
    }

    public final String toString() {
        return "VerbatimTtsAnnotation(verbatim=" + this.f4729a + ')';
    }
}
