package C;

/* JADX INFO: renamed from: C.j0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0019j0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f471a;

    public C0019j0(String str) {
        this.f471a = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C0019j0) && w1.i.a(this.f471a, ((C0019j0) obj).f471a);
    }

    public final int hashCode() {
        return this.f471a.hashCode();
    }

    public final String toString() {
        return "OpaqueKey(key=" + this.f471a + ')';
    }
}
