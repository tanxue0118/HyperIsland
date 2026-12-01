package p045s0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4761a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final D f4762b;

    public i(String str, D d2) {
        this.f4761a = str;
        this.f4762b = d2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        if (!w1.i.a(this.f4761a, iVar.f4761a)) {
            return false;
        }
        if (!w1.i.a(this.f4762b, iVar.f4762b)) {
            return false;
        }
        iVar.getClass();
        return w1.i.a(null, null);
    }

    public final int hashCode() {
        int iHashCode = this.f4761a.hashCode() * 31;
        D d2 = this.f4762b;
        return (iHashCode + (d2 != null ? d2.hashCode() : 0)) * 31;
    }

    public final String toString() {
        return "LinkAnnotation.Url(url=" + this.f4761a + ')';
    }
}
