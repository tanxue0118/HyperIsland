package F1;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: F1.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0065l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f824a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final G f825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final v1.c f826c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f827d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f828e;

    public C0065l(Object obj, G g2, v1.c cVar, Object obj2, Throwable th) {
        this.f824a = obj;
        this.f825b = g2;
        this.f826c = cVar;
        this.f827d = obj2;
        this.f828e = th;
    }

    public static C0065l a(C0065l c0065l, G g2, CancellationException cancellationException, int i2) {
        Object obj = c0065l.f824a;
        if ((i2 & 2) != 0) {
            g2 = c0065l.f825b;
        }
        G g3 = g2;
        v1.c cVar = c0065l.f826c;
        Object obj2 = c0065l.f827d;
        Throwable th = cancellationException;
        if ((i2 & 16) != 0) {
            th = c0065l.f828e;
        }
        c0065l.getClass();
        return new C0065l(obj, g3, cVar, obj2, th);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0065l)) {
            return false;
        }
        C0065l c0065l = (C0065l) obj;
        return w1.i.a(this.f824a, c0065l.f824a) && w1.i.a(this.f825b, c0065l.f825b) && w1.i.a(this.f826c, c0065l.f826c) && w1.i.a(this.f827d, c0065l.f827d) && w1.i.a(this.f828e, c0065l.f828e);
    }

    public final int hashCode() {
        Object obj = this.f824a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        G g2 = this.f825b;
        int iHashCode2 = (iHashCode + (g2 == null ? 0 : g2.hashCode())) * 31;
        v1.c cVar = this.f826c;
        int iHashCode3 = (iHashCode2 + (cVar == null ? 0 : cVar.hashCode())) * 31;
        Object obj2 = this.f827d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f828e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public final String toString() {
        return "CompletedContinuation(result=" + this.f824a + ", cancelHandler=" + this.f825b + ", onCancellation=" + this.f826c + ", idempotentResume=" + this.f827d + ", cancelCause=" + this.f828e + ')';
    }

    public /* synthetic */ C0065l(Object obj, G g2, v1.c cVar, CancellationException cancellationException, int i2) {
        this(obj, (i2 & 2) != 0 ? null : g2, (i2 & 4) != 0 ? null : cVar, (Object) null, (i2 & 16) != 0 ? null : cancellationException);
    }
}
