package p058z;

import C.AbstractC0026n;
import V.q;
import p056y.h;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5680a = q.f1774g;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final h f5681b = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return q.c(this.f5680a, uVar.f5680a) && i.a(this.f5681b, uVar.f5681b);
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        int iHashCode = Long.hashCode(this.f5680a) * 31;
        h hVar = this.f5681b;
        return iHashCode + (hVar != null ? hVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("RippleConfiguration(color=");
        AbstractC0026n.l(this.f5680a, sb, ", rippleAlpha=");
        sb.append(this.f5681b);
        sb.append(')');
        return sb.toString();
    }
}
