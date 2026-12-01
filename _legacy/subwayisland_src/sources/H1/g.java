package H1;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Throwable f1024a;

    public g(Throwable th) {
        this.f1024a = th;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof g) {
            if (w1.i.a(this.f1024a, ((g) obj).f1024a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        Throwable th = this.f1024a;
        if (th != null) {
            return th.hashCode();
        }
        return 0;
    }

    @Override // H1.h
    public final String toString() {
        return "Closed(" + this.f1024a + ')';
    }
}
