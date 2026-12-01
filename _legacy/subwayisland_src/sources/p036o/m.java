package p036o;

import U.c;
import p000a.a;

/* JADX INFO: loaded from: classes.dex */
public final class m extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f4145a;

    public m(long j2) {
        this.f4145a = j2;
        if (!a.A(j2)) {
            throw new IllegalStateException("ContextMenuState.Status should never be open with an unspecified offset. Use ContextMenuState.Status.Closed instead.");
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        return c.b(this.f4145a, ((m) obj).f4145a);
    }

    public final int hashCode() {
        return Long.hashCode(this.f4145a);
    }

    public final String toString() {
        return "Open(offset=" + ((Object) c.j(this.f4145a)) + ')';
    }
}
