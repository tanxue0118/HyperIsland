package C;

/* JADX INFO: renamed from: C.h0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0015h0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final p023j.A f466a;

    public final boolean equals(Object obj) {
        if (obj instanceof C0015h0) {
            return w1.i.a(this.f466a, ((C0015h0) obj).f466a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f466a.hashCode();
    }

    public final String toString() {
        return "MutableScatterMultiMap(map=" + this.f466a + ')';
    }
}
