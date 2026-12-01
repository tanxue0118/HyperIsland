package p010d0;

/* JADX INFO: loaded from: classes.dex */
public final class w {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2489a;

    public final boolean equals(Object obj) {
        if (obj instanceof w) {
            return this.f2489a == ((w) obj).f2489a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2489a);
    }

    public final String toString() {
        return "PointerKeyboardModifiers(packedValue=" + this.f2489a + ')';
    }
}
