package F1;

/* JADX INFO: renamed from: F1.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0067n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f831a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final v1.c f832b;

    public C0067n(Object obj, v1.c cVar) {
        this.f831a = obj;
        this.f832b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0067n)) {
            return false;
        }
        C0067n c0067n = (C0067n) obj;
        return w1.i.a(this.f831a, c0067n.f831a) && w1.i.a(this.f832b, c0067n.f832b);
    }

    public final int hashCode() {
        Object obj = this.f831a;
        return this.f832b.hashCode() + ((obj == null ? 0 : obj.hashCode()) * 31);
    }

    public final String toString() {
        return "CompletedWithCancellation(result=" + this.f831a + ", onCancellation=" + this.f832b + ')';
    }
}
