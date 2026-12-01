package p045s0;

import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final z f4717a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final z f4718b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final z f4719c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final z f4720d;

    public D(z zVar, z zVar2, z zVar3, z zVar4) {
        this.f4717a = zVar;
        this.f4718b = zVar2;
        this.f4719c = zVar3;
        this.f4720d = zVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof D)) {
            return false;
        }
        D d2 = (D) obj;
        return i.a(this.f4717a, d2.f4717a) && i.a(this.f4718b, d2.f4718b) && i.a(this.f4719c, d2.f4719c) && i.a(this.f4720d, d2.f4720d);
    }

    public final int hashCode() {
        z zVar = this.f4717a;
        int iHashCode = (zVar != null ? zVar.hashCode() : 0) * 31;
        z zVar2 = this.f4718b;
        int iHashCode2 = (iHashCode + (zVar2 != null ? zVar2.hashCode() : 0)) * 31;
        z zVar3 = this.f4719c;
        int iHashCode3 = (iHashCode2 + (zVar3 != null ? zVar3.hashCode() : 0)) * 31;
        z zVar4 = this.f4720d;
        return iHashCode3 + (zVar4 != null ? zVar4.hashCode() : 0);
    }
}
