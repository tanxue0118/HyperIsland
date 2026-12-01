package p025j1;

import java.io.Serializable;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Throwable f3277d;

    public h(Throwable th) {
        i.e(th, "exception");
        this.f3277d = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof h) {
            if (i.a(this.f3277d, ((h) obj).f3277d)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f3277d.hashCode();
    }

    public final String toString() {
        return "Failure(" + this.f3277d + ')';
    }
}
