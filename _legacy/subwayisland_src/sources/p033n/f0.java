package p033n;

import C.AbstractC0026n;
import V.AbstractC0106m;
import V.q;
import p042r.y;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class f0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f3985a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final y f3986b;

    public f0() {
        long jC = AbstractC0106m.c(4284900966L);
        float f = 0;
        y yVar = new y(f, f, f, f);
        this.f3985a = jC;
        this.f3986b = yVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!f0.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        i.c(obj, "null cannot be cast to non-null type androidx.compose.foundation.OverscrollConfiguration");
        f0 f0Var = (f0) obj;
        return q.c(this.f3985a, f0Var.f3985a) && i.a(this.f3986b, f0Var.f3986b);
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        return this.f3986b.hashCode() + (Long.hashCode(this.f3985a) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("OverscrollConfiguration(glowColor=");
        AbstractC0026n.l(this.f3985a, sb, ", drawPadding=");
        sb.append(this.f3986b);
        sb.append(')');
        return sb.toString();
    }
}
