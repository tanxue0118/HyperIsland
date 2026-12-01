package p045s0;

import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4728a;

    public G(String str) {
        this.f4728a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof G) {
            return i.a(this.f4728a, ((G) obj).f4728a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f4728a.hashCode();
    }

    public final String toString() {
        return "UrlAnnotation(url=" + this.f4728a + ')';
    }
}
