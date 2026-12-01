package p054x;

import C.AbstractC0026n;
import V.q;

/* JADX INFO: loaded from: classes.dex */
public final class h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5304a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5305b;

    public h0(long j2, long j3) {
        this.f5304a = j2;
        this.f5305b = j3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h0)) {
            return false;
        }
        h0 h0Var = (h0) obj;
        return q.c(this.f5304a, h0Var.f5304a) && q.c(this.f5305b, h0Var.f5305b);
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        return Long.hashCode(this.f5305b) + (Long.hashCode(this.f5304a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("SelectionColors(selectionHandleColor=");
        AbstractC0026n.l(this.f5304a, sb, ", selectionBackgroundColor=");
        sb.append((Object) q.i(this.f5305b));
        sb.append(')');
        return sb.toString();
    }
}
