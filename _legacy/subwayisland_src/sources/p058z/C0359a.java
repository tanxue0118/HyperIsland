package p058z;

import C.AbstractC0026n;
import V.q;

/* JADX INFO: renamed from: z.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0359a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f5582a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5583b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f5584c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f5585d;

    public C0359a(long j2, long j3, long j4, long j5) {
        this.f5582a = j2;
        this.f5583b = j3;
        this.f5584c = j4;
        this.f5585d = j5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C0359a)) {
            return false;
        }
        C0359a c0359a = (C0359a) obj;
        return q.c(this.f5582a, c0359a.f5582a) && q.c(this.f5583b, c0359a.f5583b) && q.c(this.f5584c, c0359a.f5584c) && q.c(this.f5585d, c0359a.f5585d);
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        return Long.hashCode(this.f5585d) + AbstractC0026n.d(this.f5584c, AbstractC0026n.d(this.f5583b, Long.hashCode(this.f5582a) * 31, 31), 31);
    }
}
