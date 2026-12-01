package F1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;

/* JADX INFO: loaded from: classes.dex */
public abstract class L extends M implements B {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f780j = AtomicReferenceFieldUpdater.newUpdater(L.class, Object.class, "_queue");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f781k = AtomicReferenceFieldUpdater.newUpdater(L.class, Object.class, "_delayed");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f782l = AtomicIntegerFieldUpdater.newUpdater(L.class, "_isCompleted");
    private volatile Object _delayed;
    private volatile int _isCompleted = 0;
    private volatile Object _queue;

    @Override // F1.M
    public void A() {
        J jB;
        o0.f833a.set(null);
        f782l.set(this, 1);
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f780j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            K1.u uVar = AbstractC0077y.f847c;
            if (obj == null) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, null, uVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == null);
            } else if (obj instanceof K1.m) {
                ((K1.m) obj).b();
                break;
            } else {
                if (obj == uVar) {
                    break;
                }
                K1.m mVar = new K1.m(8, true);
                mVar.a((Runnable) obj);
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == obj);
            }
        }
        while (x() <= 0) {
        }
        long jNanoTime = System.nanoTime();
        while (true) {
            K k2 = (K) f781k.get(this);
            if (k2 == null) {
                return;
            }
            synchronized (k2) {
                jB = K1.x.f1342b.get(k2) > 0 ? k2.b(0) : null;
            }
            if (jB == null) {
                return;
            } else {
                z(jNanoTime, jB);
            }
        }
    }

    public void B(Runnable runnable) {
        if (!C(runnable)) {
            RunnableC0078z.f854m.B(runnable);
            return;
        }
        Thread threadR = r();
        if (Thread.currentThread() != threadR) {
            LockSupport.unpark(threadR);
        }
    }

    public final boolean C(Runnable runnable) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f780j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (f782l.get(this) != 0) {
                return false;
            }
            if (obj == null) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, runnable)) {
                    if (atomicReferenceFieldUpdater.get(this) != null) {
                    }
                }
                return true;
            }
            if (!(obj instanceof K1.m)) {
                if (obj == AbstractC0077y.f847c) {
                    return false;
                }
                K1.m mVar = new K1.m(8, true);
                mVar.a((Runnable) obj);
                mVar.a(runnable);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVar)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return true;
            }
            K1.m mVar2 = (K1.m) obj;
            int iA = mVar2.a(runnable);
            if (iA == 0) {
                return true;
            }
            if (iA == 1) {
                K1.m mVarC = mVar2.c();
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                }
            } else if (iA == 2) {
                return false;
            }
        }
    }

    public final boolean D() {
        p028k1.j jVar = this.f785h;
        if (!(jVar != null ? jVar.isEmpty() : true)) {
            return false;
        }
        K k2 = (K) f781k.get(this);
        if (k2 != null && K1.x.f1342b.get(k2) != 0) {
            return false;
        }
        Object obj = f780j.get(this);
        if (obj == null) {
            return true;
        }
        if (obj instanceof K1.m) {
            long j2 = K1.m.f.get((K1.m) obj);
            if (((int) (1073741823 & j2)) == ((int) ((j2 & 1152921503533105152L) >> 30))) {
                return true;
            }
        } else if (obj == AbstractC0077y.f847c) {
            return true;
        }
        return false;
    }

    public final void E(long j2, J j3) {
        int iB;
        Thread threadR;
        boolean z2 = f782l.get(this) != 0;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f781k;
        J j4 = null;
        if (z2) {
            iB = 1;
        } else {
            K k2 = (K) atomicReferenceFieldUpdater.get(this);
            if (k2 == null) {
                K k3 = new K();
                k3.f779c = j2;
                while (!atomicReferenceFieldUpdater.compareAndSet(this, null, k3) && atomicReferenceFieldUpdater.get(this) == null) {
                }
                Object obj = atomicReferenceFieldUpdater.get(this);
                w1.i.b(obj);
                k2 = (K) obj;
            }
            iB = j3.b(j2, k2, this);
        }
        if (iB != 0) {
            if (iB == 1) {
                z(j2, j3);
                return;
            } else {
                if (iB != 2) {
                    throw new IllegalStateException("unexpected result");
                }
                return;
            }
        }
        K k4 = (K) atomicReferenceFieldUpdater.get(this);
        if (k4 != null) {
            synchronized (k4) {
                J[] jArr = k4.f1343a;
                j4 = jArr != null ? jArr[0] : null;
            }
        }
        if (j4 != j3 || Thread.currentThread() == (threadR = r())) {
            return;
        }
        LockSupport.unpark(threadR);
    }

    @Override // F1.B
    public final void e(long j2, C0059f c0059f) {
        long j3 = 0;
        if (j2 > 0) {
            j3 = j2 >= 9223372036854L ? Long.MAX_VALUE : 1000000 * j2;
        }
        if (j3 < 4611686018427387903L) {
            long jNanoTime = System.nanoTime();
            I i2 = new I(this, j3 + jNanoTime, c0059f);
            E(jNanoTime, i2);
            c0059f.t(new G(0, i2));
        }
    }

    @Override // F1.AbstractC0071s
    public final void f(p035n1.i iVar, Runnable runnable) {
        B(runnable);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x00e4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8 A[Catch: all -> 0x00fc, TRY_LEAVE, TryCatch #0 {, blocks: (B:85:0x00e4, B:87:0x00e8), top: B:102:0x00e4 }] */
    /* JADX WARN: Code duplicated, block: B:91:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:94:0x00fa  */
    @Override // F1.M
    public final long x() {
        Runnable runnable;
        K k2;
        J j2;
        long jNanoTime;
        J jB;
        if (y()) {
            return 0L;
        }
        K k3 = (K) f781k.get(this);
        if (k3 != null && K1.x.f1342b.get(k3) != 0) {
            long jNanoTime2 = System.nanoTime();
            do {
                synchronized (k3) {
                    try {
                        J[] jArr = k3.f1343a;
                        J j3 = jArr != null ? jArr[0] : null;
                        if (j3 == null) {
                            jB = null;
                        } else {
                            jB = ((jNanoTime2 - j3.f777d) > 0L ? 1 : ((jNanoTime2 - j3.f777d) == 0L ? 0 : -1)) >= 0 ? C(j3) : false ? k3.b(0) : null;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            } while (jB != null);
        }
        loop1: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f780j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj != null) {
                if (obj instanceof K1.m) {
                    K1.m mVar = (K1.m) obj;
                    Object objD = mVar.d();
                    if (objD != K1.m.f1326g) {
                        runnable = (Runnable) objD;
                        break;
                    }
                    K1.m mVarC = mVar.c();
                    while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, mVarC) && atomicReferenceFieldUpdater.get(this) == obj) {
                    }
                } else if (obj != AbstractC0077y.f847c) {
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, obj, null)) {
                            runnable = (Runnable) obj;
                            break loop1;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == obj);
                }
            }
            runnable = null;
            break;
        }
        if (runnable != null) {
            runnable.run();
            return 0L;
        }
        p028k1.j jVar = this.f785h;
        if (((jVar == null || jVar.isEmpty()) ? Long.MAX_VALUE : 0L) == 0) {
            return 0L;
        }
        Object obj2 = f780j.get(this);
        if (obj2 == null) {
            k2 = (K) f781k.get(this);
            if (k2 != null) {
                synchronized (k2) {
                    J[] jArr2 = k2.f1343a;
                    j2 = jArr2 != null ? jArr2[0] : null;
                }
                if (j2 != null) {
                    jNanoTime = j2.f777d - System.nanoTime();
                    if (jNanoTime < 0) {
                        return 0L;
                    }
                    return jNanoTime;
                }
            }
        } else if (obj2 instanceof K1.m) {
            long j4 = K1.m.f.get((K1.m) obj2);
            if (!(((int) (1073741823 & j4)) == ((int) ((j4 & 1152921503533105152L) >> 30)))) {
                return 0L;
            }
            k2 = (K) f781k.get(this);
            if (k2 != null) {
                synchronized (k2) {
                    J[] jArr3 = k2.f1343a;
                    if (jArr3 != null) {
                    }
                    if (j2 != null) {
                        jNanoTime = j2.f777d - System.nanoTime();
                        if (jNanoTime < 0) {
                            return 0L;
                        }
                        return jNanoTime;
                    }
                }
            }
        } else if (obj2 != AbstractC0077y.f847c) {
            return 0L;
        }
        return Long.MAX_VALUE;
    }
}
