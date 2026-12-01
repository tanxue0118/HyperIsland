package O;

/* JADX INFO: loaded from: classes.dex */
public final class i implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f1541a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final o f1542b;

    public i(o oVar, o oVar2) {
        this.f1541a = oVar;
        this.f1542b = oVar2;
    }

    @Override // O.o
    public final Object a(Object obj, v1.e eVar) {
        return this.f1542b.a(this.f1541a.a(obj, eVar), eVar);
    }

    @Override // O.o
    public final boolean c(v1.c cVar) {
        return this.f1541a.c(cVar) && this.f1542b.c(cVar);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof i) {
            i iVar = (i) obj;
            if (w1.i.a(this.f1541a, iVar.f1541a) && w1.i.a(this.f1542b, iVar.f1542b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (this.f1542b.hashCode() * 31) + this.f1541a.hashCode();
    }

    public final String toString() {
        return "[" + ((String) a("", h.f1540e)) + ']';
    }
}
