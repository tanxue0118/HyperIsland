package V;

/* JADX INFO: loaded from: classes.dex */
public final class B extends C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final U.e f1697a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final C0101h f1698b;

    public B(U.e eVar) {
        C0101h c0101hG;
        this.f1697a = eVar;
        if (p028k1.w.D(eVar)) {
            c0101hG = null;
        } else {
            c0101hG = AbstractC0106m.g();
            D.b(c0101hG, eVar);
        }
        this.f1698b = c0101hG;
    }

    @Override // V.C
    public final U.d a() {
        U.e eVar = this.f1697a;
        return new U.d(eVar.f1687a, eVar.f1688b, eVar.f1689c, eVar.f1690d);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof B) {
            return w1.i.a(this.f1697a, ((B) obj).f1697a);
        }
        return false;
    }

    public final int hashCode() {
        return this.f1697a.hashCode();
    }
}
