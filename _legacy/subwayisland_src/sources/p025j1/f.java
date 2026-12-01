package p025j1;

import java.io.Serializable;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class f implements Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f3275d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f3276e;

    public f(Object obj, Object obj2) {
        this.f3275d = obj;
        this.f3276e = obj2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        return i.a(this.f3275d, fVar.f3275d) && i.a(this.f3276e, fVar.f3276e);
    }

    public final int hashCode() {
        Object obj = this.f3275d;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        Object obj2 = this.f3276e;
        return iHashCode + (obj2 != null ? obj2.hashCode() : 0);
    }

    public final String toString() {
        return "(" + this.f3275d + ", " + this.f3276e + ')';
    }
}
