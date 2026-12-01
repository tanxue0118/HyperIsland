package I1;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final long f1113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f1114b;

    public D(long j2, long j3) {
        this.f1113a = j2;
        this.f1114b = j3;
        if (j2 < 0) {
            throw new IllegalArgumentException(("stopTimeout(" + j2 + " ms) cannot be negative").toString());
        }
        if (j3 >= 0) {
            return;
        }
        throw new IllegalArgumentException(("replayExpiration(" + j3 + " ms) cannot be negative").toString());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof D) {
            D d2 = (D) obj;
            if (this.f1113a == d2.f1113a && this.f1114b == d2.f1114b) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Long.hashCode(this.f1114b) + (Long.hashCode(this.f1113a) * 31);
    }

    public final String toString() {
        l1.b bVar = new l1.b(2);
        long j2 = this.f1113a;
        if (j2 > 0) {
            bVar.add("stopTimeout=" + j2 + "ms");
        }
        long j3 = this.f1114b;
        if (j3 < Long.MAX_VALUE) {
            bVar.add("replayExpiration=" + j3 + "ms");
        }
        bVar.f();
        bVar.f = true;
        if (bVar.f3731e <= 0) {
            bVar = l1.b.f3729g;
        }
        return "SharingStarted.WhileSubscribed(" + p028k1.l.k0(bVar, null, null, null, null, 63) + ')';
    }
}
