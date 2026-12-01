package p033n;

import V.C0098e;
import V.D;
import V.o;
import X.b;
import w1.i;

/* JADX INFO: renamed from: n.p, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0272p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0098e f4037a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public o f4038b = null;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public b f4039c = null;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public D f4040d = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0272p)) {
            return false;
        }
        C0272p c0272p = (C0272p) obj;
        return i.a(this.f4037a, c0272p.f4037a) && i.a(this.f4038b, c0272p.f4038b) && i.a(this.f4039c, c0272p.f4039c) && i.a(this.f4040d, c0272p.f4040d);
    }

    public final int hashCode() {
        C0098e c0098e = this.f4037a;
        int iHashCode = (c0098e == null ? 0 : c0098e.hashCode()) * 31;
        o oVar = this.f4038b;
        int iHashCode2 = (iHashCode + (oVar == null ? 0 : oVar.hashCode())) * 31;
        b bVar = this.f4039c;
        int iHashCode3 = (iHashCode2 + (bVar == null ? 0 : bVar.hashCode())) * 31;
        D d2 = this.f4040d;
        return iHashCode3 + (d2 != null ? d2.hashCode() : 0);
    }

    public final String toString() {
        return "BorderCache(imageBitmap=" + this.f4037a + ", canvas=" + this.f4038b + ", canvasDrawScope=" + this.f4039c + ", borderPath=" + this.f4040d + ')';
    }
}
