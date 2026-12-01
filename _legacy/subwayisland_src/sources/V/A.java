package V;

/* JADX INFO: loaded from: classes.dex */
public final class A extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.d f1696a;

    public A(U.d dVar) {
        this.f1696a = dVar;
    }

    @Override // V.C
    public final U.d a() {
        return this.f1696a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof A) {
            return w1.i.a(this.f1696a, ((A) obj).f1696a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1696a.hashCode();
    }
}
