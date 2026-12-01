package w1;

/* JADX INFO: loaded from: classes.dex */
public final class m implements c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f5159a;

    public m(Class cls) {
        this.f5159a = cls;
    }

    @Override // w1.c
    public final Class a() {
        return this.f5159a;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof m) {
            if (i.a(this.f5159a, ((m) obj).f5159a)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.f5159a.hashCode();
    }

    public final String toString() {
        return this.f5159a.toString() + " (Kotlin reflection is not available)";
    }
}
