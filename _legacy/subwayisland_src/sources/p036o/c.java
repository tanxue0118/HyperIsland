package p036o;

import C.AbstractC0026n;
import V.q;

/* JADX INFO: loaded from: classes.dex */
public final class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4111a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f4112b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4113c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f4114d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f4115e;

    public c(long j2, long j3, long j4, long j5, long j6) {
        this.f4111a = j2;
        this.f4112b = j3;
        this.f4113c = j4;
        this.f4114d = j5;
        this.f4115e = j6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return q.c(this.f4111a, cVar.f4111a) && q.c(this.f4112b, cVar.f4112b) && q.c(this.f4113c, cVar.f4113c) && q.c(this.f4114d, cVar.f4114d) && q.c(this.f4115e, cVar.f4115e);
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        return Long.hashCode(this.f4115e) + AbstractC0026n.d(this.f4114d, AbstractC0026n.d(this.f4113c, AbstractC0026n.d(this.f4112b, Long.hashCode(this.f4111a) * 31, 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ContextMenuColors(backgroundColor=");
        AbstractC0026n.l(this.f4111a, sb, ", textColor=");
        AbstractC0026n.l(this.f4112b, sb, ", iconColor=");
        AbstractC0026n.l(this.f4113c, sb, ", disabledTextColor=");
        AbstractC0026n.l(this.f4114d, sb, ", disabledIconColor=");
        sb.append((Object) q.i(this.f4115e));
        sb.append(')');
        return sb.toString();
    }
}
