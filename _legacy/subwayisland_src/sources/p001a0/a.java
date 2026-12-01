package p001a0;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2002a;

    public final boolean equals(Object obj) {
        if (obj instanceof a) {
            return this.f2002a == ((a) obj).f2002a;
        }
        return false;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2002a);
    }

    public final String toString() {
        int i2 = this.f2002a;
        if (i2 == 1) {
            return "Touch";
        }
        return i2 == 2 ? "Keyboard" : "Error";
    }
}
