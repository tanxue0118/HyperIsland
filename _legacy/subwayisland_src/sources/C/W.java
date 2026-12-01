package C;

/* JADX INFO: loaded from: classes.dex */
public final class W {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Integer f424a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f425b;

    public W(Integer num, Object obj) {
        this.f424a = num;
        this.f425b = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof W)) {
            return false;
        }
        W w2 = (W) obj;
        return this.f424a.equals(w2.f424a) && w1.i.a(this.f425b, w2.f425b);
    }

    public final int hashCode() {
        int iHashCode;
        int iHashCode2 = this.f424a.hashCode() * 31;
        Object obj = this.f425b;
        if (obj instanceof Enum) {
            iHashCode = ((Enum) obj).ordinal();
        } else {
            iHashCode = obj != null ? obj.hashCode() : 0;
        }
        return iHashCode + iHashCode2;
    }

    public final String toString() {
        return "JoinedKey(left=" + this.f424a + ", right=" + this.f425b + ')';
    }
}
