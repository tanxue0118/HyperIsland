package M1;

import K1.u;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class a extends Thread {

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1462l = AtomicIntegerFieldUpdater.newUpdater(a.class, "workerCtl");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final m f1463d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final t f1464e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f1465g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f1466h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1467i;
    private volatile int indexInArray;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public boolean f1468j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ b f1469k;
    private volatile Object nextParkedWorker;
    private volatile int workerCtl;

    public a(b bVar, int i2) {
        this.f1469k = bVar;
        setDaemon(true);
        this.f1463d = new m();
        this.f1464e = new t();
        this.f = 4;
        this.nextParkedWorker = b.f1473n;
        z1.d.f5704d.getClass();
        this.f1467i = z1.d.f5705e.a().nextInt();
        f(i2);
    }

    public final h a(boolean z2) {
        h hVarE;
        h hVarE2;
        b bVar;
        long j2;
        int i2 = this.f;
        h hVar = null;
        m mVar = this.f1463d;
        b bVar2 = this.f1469k;
        if (i2 != 1) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = b.f1471l;
            do {
                bVar = this.f1469k;
                j2 = atomicLongFieldUpdater.get(bVar);
                if (((int) ((9223367638808264704L & j2) >> 42)) == 0) {
                    mVar.getClass();
                    loop1: while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f1493b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar2 == null || hVar2.f1484e.f1485d != 1) {
                            int i3 = m.f1495d.get(mVar);
                            int i4 = m.f1494c.get(mVar);
                            while (i3 != i4 && m.f1496e.get(mVar) != 0) {
                                i4--;
                                h hVarC = mVar.c(i4, true);
                                if (hVarC != null) {
                                    hVar = hVarC;
                                    break;
                                }
                            }
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(mVar, hVar2, null)) {
                                hVar = hVar2;
                                break loop1;
                            }
                        } while (atomicReferenceFieldUpdater.get(mVar) == hVar2);
                    }
                    if (hVar != null) {
                        return hVar;
                    }
                    h hVar3 = (h) bVar2.f1478i.d();
                    return hVar3 == null ? i(1) : hVar3;
                }
            } while (!b.f1471l.compareAndSet(bVar, j2, j2 - 4398046511104L));
            this.f = 1;
        }
        if (z2) {
            boolean z3 = d(bVar2.f1474d * 2) == 0;
            if (z3 && (hVarE2 = e()) != null) {
                return hVarE2;
            }
            mVar.getClass();
            h hVarB = (h) m.f1493b.getAndSet(mVar, null);
            if (hVarB == null) {
                hVarB = mVar.b();
            }
            if (hVarB != null) {
                return hVarB;
            }
            if (!z3 && (hVarE = e()) != null) {
                return hVarE;
            }
        } else {
            h hVarE3 = e();
            if (hVarE3 != null) {
                return hVarE3;
            }
        }
        return i(3);
    }

    public final int b() {
        return this.indexInArray;
    }

    public final Object c() {
        return this.nextParkedWorker;
    }

    public final int d(int i2) {
        int i3 = this.f1467i;
        int i4 = i3 ^ (i3 << 13);
        int i5 = i4 ^ (i4 >> 17);
        int i6 = i5 ^ (i5 << 5);
        this.f1467i = i6;
        int i7 = i2 - 1;
        return (i7 & i2) == 0 ? i7 & i6 : (Integer.MAX_VALUE & i6) % i2;
    }

    public final h e() {
        int iD = d(2);
        b bVar = this.f1469k;
        if (iD == 0) {
            h hVar = (h) bVar.f1477h.d();
            return hVar != null ? hVar : (h) bVar.f1478i.d();
        }
        h hVar2 = (h) bVar.f1478i.d();
        return hVar2 != null ? hVar2 : (h) bVar.f1477h.d();
    }

    public final void f(int i2) {
        StringBuilder sb = new StringBuilder();
        sb.append(this.f1469k.f1476g);
        sb.append("-worker-");
        sb.append(i2 == 0 ? "TERMINATED" : String.valueOf(i2));
        setName(sb.toString());
        this.indexInArray = i2;
    }

    public final void g(Object obj) {
        this.nextParkedWorker = obj;
    }

    public final boolean h(int i2) {
        int i3 = this.f;
        boolean z2 = i3 == 1;
        if (z2) {
            b.f1471l.addAndGet(this.f1469k, 4398046511104L);
        }
        if (i3 != i2) {
            this.f = i2;
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:68:0x00bd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00df A[SYNTHETIC] */
    public final h i(int i2) {
        int i3;
        h hVarC;
        long j2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = b.f1471l;
        b bVar = this.f1469k;
        int i4 = (int) (atomicLongFieldUpdater.get(bVar) & 2097151);
        h hVar = null;
        if (i4 < 2) {
            return null;
        }
        int iD = d(i4);
        int i5 = 0;
        long jMin = Long.MAX_VALUE;
        while (i5 < i4) {
            int i6 = iD + 1;
            if (i6 > i4) {
                i6 = 1;
            }
            a aVar = (a) bVar.f1479j.b(i6);
            if (aVar == null || aVar == this) {
                i3 = i6;
            } else {
                m mVar = aVar.f1463d;
                if (i2 != 3) {
                    mVar.getClass();
                    int i7 = m.f1495d.get(mVar);
                    int i8 = m.f1494c.get(mVar);
                    boolean z2 = i2 == 1;
                    while (true) {
                        if (i7 != i8 && (!z2 || m.f1496e.get(mVar) != 0)) {
                            int i9 = i7 + 1;
                            hVarC = mVar.c(i7, z2);
                            if (hVarC != null) {
                                break;
                            }
                            i7 = i9;
                        } else {
                            hVarC = hVar;
                            break;
                        }
                    }
                } else {
                    hVarC = mVar.b();
                }
                t tVar = this.f1464e;
                if (hVarC != null) {
                    tVar.f5165d = hVarC;
                    i3 = i6;
                } else {
                    while (true) {
                        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = m.f1493b;
                        h hVar2 = (h) atomicReferenceFieldUpdater.get(mVar);
                        if (hVar2 != null) {
                            if (((hVar2.f1484e.f1485d == 1 ? 1 : 2) & i2) != 0) {
                                k.f.getClass();
                                i3 = i6;
                                long jNanoTime = System.nanoTime() - hVar2.f1483d;
                                long j3 = k.f1487b;
                                if (jNanoTime < j3) {
                                    j2 = j3 - jNanoTime;
                                    hVar = null;
                                    break;
                                }
                                while (true) {
                                    hVar = null;
                                    if (atomicReferenceFieldUpdater.compareAndSet(mVar, hVar2, null)) {
                                        tVar.f5165d = hVar2;
                                    } else if (atomicReferenceFieldUpdater.get(mVar) != hVar2) {
                                        i6 = i3;
                                        hVar = null;
                                    }
                                }
                            }
                        }
                        i3 = i6;
                        j2 = -2;
                        break;
                    }
                    if (j2 == -1) {
                        h hVar3 = (h) tVar.f5165d;
                        tVar.f5165d = hVar;
                        return hVar3;
                    }
                    if (j2 > 0) {
                        jMin = Math.min(jMin, j2);
                    }
                }
                j2 = -1;
                if (j2 == -1) {
                    h hVar4 = (h) tVar.f5165d;
                    tVar.f5165d = hVar;
                    return hVar4;
                }
                if (j2 > 0) {
                    jMin = Math.min(jMin, j2);
                }
            }
            i5++;
            iD = i3;
            hVar = null;
        }
        if (jMin == Long.MAX_VALUE) {
            jMin = 0;
        }
        this.f1466h = jMin;
        return null;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public final void run() {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j2;
        int i2;
        loop0: while (true) {
            boolean z2 = false;
            while (true) {
                b bVar = this.f1469k;
                bVar.getClass();
                int i3 = 5;
                if (b.f1472m.get(bVar) != 0 || this.f == 5) {
                    break loop0;
                }
                h hVarA = a(this.f1468j);
                int i4 = 3;
                if (hVarA == null) {
                    this.f1468j = false;
                    if (this.f1466h == 0) {
                        Object obj = this.nextParkedWorker;
                        u uVar = b.f1473n;
                        if (obj != uVar) {
                            f1462l.set(this, -1);
                            while (this.nextParkedWorker != b.f1473n) {
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1462l;
                                if (atomicIntegerFieldUpdater.get(this) != -1) {
                                    break;
                                }
                                b bVar2 = this.f1469k;
                                bVar2.getClass();
                                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater2 = b.f1472m;
                                if (atomicIntegerFieldUpdater2.get(bVar2) != 0 || this.f == i3) {
                                    break;
                                }
                                h(i4);
                                Thread.interrupted();
                                if (this.f1465g == 0) {
                                    this.f1465g = System.nanoTime() + this.f1469k.f;
                                }
                                LockSupport.parkNanos(this.f1469k.f);
                                if (System.nanoTime() - this.f1465g >= 0) {
                                    this.f1465g = 0L;
                                    b bVar3 = this.f1469k;
                                    synchronized (bVar3.f1479j) {
                                        try {
                                            if (!(atomicIntegerFieldUpdater2.get(bVar3) != 0)) {
                                                AtomicLongFieldUpdater atomicLongFieldUpdater2 = b.f1471l;
                                                if (((int) (atomicLongFieldUpdater2.get(bVar3) & 2097151)) > bVar3.f1474d) {
                                                    if (atomicIntegerFieldUpdater.compareAndSet(this, -1, 1)) {
                                                        int i5 = this.indexInArray;
                                                        f(0);
                                                        bVar3.d(this, i5, 0);
                                                        int andDecrement = (int) (atomicLongFieldUpdater2.getAndDecrement(bVar3) & 2097151);
                                                        if (andDecrement != i5) {
                                                            Object objB = bVar3.f1479j.b(andDecrement);
                                                            w1.i.b(objB);
                                                            a aVar = (a) objB;
                                                            bVar3.f1479j.c(i5, aVar);
                                                            aVar.f(i5);
                                                            bVar3.d(aVar, andDecrement, i5);
                                                        }
                                                        bVar3.f1479j.c(andDecrement, null);
                                                        this.f = 5;
                                                    }
                                                }
                                            }
                                        } catch (Throwable th) {
                                            throw th;
                                        }
                                    }
                                }
                                i3 = 5;
                                i4 = 3;
                            }
                        } else {
                            b bVar4 = this.f1469k;
                            bVar4.getClass();
                            if (this.nextParkedWorker == uVar) {
                                do {
                                    atomicLongFieldUpdater = b.f1470k;
                                    j2 = atomicLongFieldUpdater.get(bVar4);
                                    i2 = this.indexInArray;
                                    this.nextParkedWorker = bVar4.f1479j.b((int) (j2 & 2097151));
                                } while (!atomicLongFieldUpdater.compareAndSet(bVar4, j2, ((j2 + 2097152) & (-2097152)) | ((long) i2)));
                            }
                        }
                    } else {
                        if (z2) {
                            h(3);
                            Thread.interrupted();
                            LockSupport.parkNanos(this.f1466h);
                            this.f1466h = 0L;
                            break;
                        }
                        z2 = true;
                    }
                } else {
                    this.f1466h = 0L;
                    int i6 = hVarA.f1484e.f1485d;
                    this.f1465g = 0L;
                    if (this.f == 3) {
                        this.f = 2;
                    }
                    b bVar5 = this.f1469k;
                    if (i6 != 0 && h(2) && !bVar5.f() && !bVar5.e(b.f1471l.get(bVar5))) {
                        bVar5.f();
                    }
                    bVar5.getClass();
                    try {
                        hVarA.run();
                    } catch (Throwable th2) {
                        Thread threadCurrentThread = Thread.currentThread();
                        threadCurrentThread.getUncaughtExceptionHandler().uncaughtException(threadCurrentThread, th2);
                    }
                    if (i6 != 0) {
                        b.f1471l.addAndGet(bVar5, -2097152L);
                        if (this.f == 5) {
                            break;
                        }
                        this.f = 4;
                        break;
                    }
                    break;
                }
            }
        }
        h(5);
    }
}
