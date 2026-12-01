package D0;

import V.AbstractC0106m;
import V.q;

/* JADX INFO: loaded from: classes.dex */
public final class c implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f654a;

    public c(long j2) {
        this.f654a = j2;
        if (j2 == 16) {
            throw new IllegalArgumentException("ColorStyle value must be specified, use TextForegroundStyle.Unspecified instead.");
        }
    }

    @Override // D0.k
    public final long a() {
        return this.f654a;
    }

    @Override // D0.k
    public final AbstractC0106m b() {
        return null;
    }

    @Override // D0.k
    public final float c() {
        return q.d(this.f654a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && q.c(this.f654a, ((c) obj).f654a);
    }

    public final int hashCode() {
        int i2 = q.f1775h;
        return Long.hashCode(this.f654a);
    }

    public final String toString() {
        return "ColorStyle(value=" + ((Object) q.i(this.f654a)) + ')';
    }
}
