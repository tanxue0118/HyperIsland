package F1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class J implements Runnable, Comparable, F {
    private volatile Object _heap;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public long f777d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f778e;

    @Override // F1.F
    public final void a() {
        synchronized (this) {
            try {
                Object obj = this._heap;
                K1.u uVar = AbstractC0077y.f846b;
                if (obj == uVar) {
                    return;
                }
                K k2 = obj instanceof K ? (K) obj : null;
                if (k2 != null) {
                    synchronized (k2) {
                        Object obj2 = this._heap;
                        if ((obj2 instanceof K1.x ? (K1.x) obj2 : null) != null) {
                            k2.b(this.f778e);
                        }
                    }
                }
                this._heap = uVar;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final int b(long j2, K k2, L l2) {
        synchronized (this) {
            if (this._heap == AbstractC0077y.f846b) {
                return 2;
            }
            synchronized (k2) {
                try {
                    J[] jArr = k2.f1343a;
                    J j3 = jArr != null ? jArr[0] : null;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = L.f780j;
                    l2.getClass();
                    if (L.f782l.get(l2) != 0) {
                        return 1;
                    }
                    if (j3 == null) {
                        k2.f779c = j2;
                    } else {
                        long j4 = j3.f777d;
                        if (j4 - j2 < 0) {
                            j2 = j4;
                        }
                        if (j2 - k2.f779c > 0) {
                            k2.f779c = j2;
                        }
                    }
                    long j5 = this.f777d;
                    long j6 = k2.f779c;
                    if (j5 - j6 < 0) {
                        this.f777d = j6;
                    }
                    k2.a(this);
                    return 0;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void c(K k2) {
        if (this._heap == AbstractC0077y.f846b) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        this._heap = k2;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        long j2 = this.f777d - ((J) obj).f777d;
        if (j2 > 0) {
            return 1;
        }
        return j2 < 0 ? -1 : 0;
    }

    public String toString() {
        return "Delayed[nanos=" + this.f777d + ']';
    }
}
