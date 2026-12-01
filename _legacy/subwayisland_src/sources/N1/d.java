package N1;

import F1.AbstractC0077y;
import F1.C0059f;
import K1.u;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p025j1.l;
import p033n.AbstractC0278w;

/* JADX INFO: loaded from: classes.dex */
public final class d extends h implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1504g = AtomicReferenceFieldUpdater.newUpdater(d.class, Object.class, "owner");
    private volatile Object owner;

    public d(boolean z2) {
        super(z2 ? 1 : 0);
        this.owner = z2 ? null : e.f1505a;
    }

    public final Object c(Object obj, p1.c cVar) {
        int i2;
        char c2;
        while (true) {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = h.f;
            int i3 = atomicIntegerFieldUpdater.get(this);
            if (i3 > 1) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1));
            } else {
                c2 = 0;
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1504g;
                if (i3 <= 0) {
                    if (obj != null) {
                        while (Math.max(atomicIntegerFieldUpdater.get(this), 0) == 0) {
                            Object obj2 = atomicReferenceFieldUpdater.get(this);
                            if (obj2 != e.f1505a) {
                                if (obj2 != obj) {
                                    c2 = 2;
                                    break;
                                }
                                c2 = 1;
                                break;
                            }
                        }
                        if (c2 == 1) {
                            c2 = 2;
                            break;
                        }
                        if (c2 != 2) {
                        }
                    }
                    c2 = 1;
                    break;
                }
                if (atomicIntegerFieldUpdater.compareAndSet(this, i3, i3 - 1)) {
                    atomicReferenceFieldUpdater.set(this, obj);
                    break;
                }
            }
        }
        l lVar = l.f3281a;
        if (c2 == 0) {
            return lVar;
        }
        if (c2 != 1) {
            if (c2 != 2) {
                throw new IllegalStateException("unexpected");
            }
            throw new IllegalStateException(("This mutex is already locked by the specified owner: " + obj).toString());
        }
        C0059f c0059fI = AbstractC0077y.i(AbstractC0278w.k(cVar));
        try {
            a(new c(this, c0059fI, obj));
            Object objP = c0059fI.p();
            o1.a aVar = o1.a.f4158d;
            if (objP != aVar) {
                objP = lVar;
            }
            return objP == aVar ? objP : lVar;
        } catch (Throwable th) {
            c0059fI.C();
            throw th;
        }
    }

    public final void d(Object obj) {
        while (Math.max(h.f.get(this), 0) == 0) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1504g;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            u uVar = e.f1505a;
            if (obj2 != uVar) {
                if (obj2 != obj && obj != null) {
                    throw new IllegalStateException(("This mutex is locked by " + obj2 + ", but " + obj + " is expected").toString());
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, uVar)) {
                        b();
                        return;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj2);
            }
        }
        throw new IllegalStateException("This mutex is not locked");
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Mutex@");
        sb.append(AbstractC0077y.g(this));
        sb.append("[isLocked=");
        sb.append(Math.max(h.f.get(this), 0) == 0);
        sb.append(",owner=");
        sb.append(f1504g.get(this));
        sb.append(']');
        return sb.toString();
    }
}
