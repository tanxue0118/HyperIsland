package B1;

/* JADX INFO: loaded from: classes.dex */
public final class d extends b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final d f266g = new d(1, 0, 1);

    @Override // B1.b
    public final boolean equals(Object obj) {
        if (obj instanceof d) {
            if (!isEmpty() || !((d) obj).isEmpty()) {
                d dVar = (d) obj;
                if (this.f261d == dVar.f261d) {
                    if (this.f262e == dVar.f262e) {
                    }
                }
            }
            return true;
        }
        return false;
    }

    @Override // B1.b
    public final int hashCode() {
        if (isEmpty()) {
            return -1;
        }
        return this.f262e + (this.f261d * 31);
    }

    @Override // B1.b
    public final boolean isEmpty() {
        return this.f261d > this.f262e;
    }

    @Override // B1.b
    public final String toString() {
        return this.f261d + ".." + this.f262e;
    }
}
