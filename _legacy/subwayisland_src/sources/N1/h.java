package N1;

import C.G;
import F1.InterfaceC0058e;
import K1.s;
import K1.u;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p025j1.l;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1508b = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "head");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1509c = AtomicLongFieldUpdater.newUpdater(h.class, "deqIdx");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1510d = AtomicReferenceFieldUpdater.newUpdater(h.class, Object.class, "tail");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f1511e = AtomicLongFieldUpdater.newUpdater(h.class, "enqIdx");
    public static final AtomicIntegerFieldUpdater f = AtomicIntegerFieldUpdater.newUpdater(h.class, "_availablePermits");
    private volatile int _availablePermits;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f1512a;
    private volatile long deqIdx;
    private volatile long enqIdx;
    private volatile Object head;
    private volatile Object tail;

    public h(int i2) {
        if (i2 < 0 || i2 > 1) {
            throw new IllegalArgumentException("The number of acquired permits should be in 0..1".toString());
        }
        j jVar = new j(0L, null, 2);
        this.head = jVar;
        this.tail = jVar;
        this._availablePermits = 1 - i2;
        this.f1512a = new G(8, this);
    }

    public final void a(c cVar) throws IllegalAccessException, InvocationTargetException {
        Object objB;
        f fVar;
        long j2;
        while (true) {
            int andDecrement = f.getAndDecrement(this);
            if (andDecrement <= 1) {
                Object obj = l.f3281a;
                v1.c cVar2 = this.f1512a;
                if (andDecrement > 0) {
                    cVar.h(obj, cVar2);
                    return;
                }
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1510d;
                j jVar = (j) atomicReferenceFieldUpdater.get(this);
                long andIncrement = f1511e.getAndIncrement(this);
                f fVar2 = f.f1506l;
                long j3 = andIncrement / ((long) i.f);
                while (true) {
                    objB = K1.a.b(jVar, j3, fVar2);
                    if (K1.a.e(objB)) {
                        break;
                    }
                    s sVarC = K1.a.c(objB);
                    while (true) {
                        s sVar = (s) atomicReferenceFieldUpdater.get(this);
                        fVar = fVar2;
                        j2 = j3;
                        if (sVar.f >= sVarC.f) {
                            break;
                        }
                        if (!sVarC.i()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, sVar, sVarC)) {
                                if (!sVar.e()) {
                                    break;
                                }
                                sVar.d();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == sVar);
                        if (sVarC.e()) {
                            sVarC.d();
                        }
                        fVar2 = fVar;
                        j3 = j2;
                    }
                    fVar2 = fVar;
                    j3 = j2;
                }
                j jVar2 = (j) K1.a.c(objB);
                int i2 = (int) (andIncrement % ((long) i.f));
                AtomicReferenceArray atomicReferenceArray = jVar2.f1518h;
                do {
                    if (atomicReferenceArray.compareAndSet(i2, null, cVar)) {
                        cVar.a(jVar2, i2);
                        return;
                    }
                } while (atomicReferenceArray.get(i2) == null);
                u uVar = i.f1514b;
                u uVar2 = i.f1515c;
                do {
                    if (atomicReferenceArray.compareAndSet(i2, uVar, uVar2)) {
                        cVar.h(obj, cVar2);
                        return;
                    }
                } while (atomicReferenceArray.get(i2) == uVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    public final void b() {
        boolean z2;
        int i2;
        Object objB;
        do {
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f;
            int andIncrement = atomicIntegerFieldUpdater.getAndIncrement(this);
            z2 = true;
            if (andIncrement >= 1) {
                do {
                    i2 = atomicIntegerFieldUpdater.get(this);
                    if (i2 <= 1) {
                        break;
                    }
                } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 1));
                throw new IllegalStateException("The number of released permits cannot be greater than 1".toString());
            }
            if (andIncrement >= 0) {
                return;
            }
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f1508b;
            j jVar = (j) atomicReferenceFieldUpdater.get(this);
            long andIncrement2 = f1509c.getAndIncrement(this);
            long j2 = andIncrement2 / ((long) i.f);
            g gVar = g.f1507l;
            while (true) {
                objB = K1.a.b(jVar, j2, gVar);
                if (!K1.a.e(objB)) {
                    s sVarC = K1.a.c(objB);
                    while (true) {
                        s sVar = (s) atomicReferenceFieldUpdater.get(this);
                        if (sVar.f >= sVarC.f) {
                            break;
                        }
                        if (!sVarC.i()) {
                            break;
                        }
                        do {
                            if (atomicReferenceFieldUpdater.compareAndSet(this, sVar, sVarC)) {
                                if (!sVar.e()) {
                                    break;
                                }
                                sVar.d();
                                break;
                            }
                        } while (atomicReferenceFieldUpdater.get(this) == sVar);
                        if (sVarC.e()) {
                            sVarC.d();
                        }
                    }
                } else {
                    break;
                }
            }
            j jVar2 = (j) K1.a.c(objB);
            jVar2.a();
            boolean z3 = false;
            if (jVar2.f > j2) {
                z2 = false;
            } else {
                int i3 = (int) (andIncrement2 % ((long) i.f));
                u uVar = i.f1514b;
                AtomicReferenceArray atomicReferenceArray = jVar2.f1518h;
                Object andSet = atomicReferenceArray.getAndSet(i3, uVar);
                if (andSet == null) {
                    int i4 = i.f1513a;
                    int i5 = 0;
                    while (true) {
                        if (i5 >= i4) {
                            u uVar2 = i.f1514b;
                            u uVar3 = i.f1516d;
                            do {
                                if (atomicReferenceArray.compareAndSet(i3, uVar2, uVar3)) {
                                    z3 = true;
                                    break;
                                }
                            } while (atomicReferenceArray.get(i3) == uVar2);
                            z2 = true ^ z3;
                            break;
                        }
                        if (atomicReferenceArray.get(i3) == i.f1515c) {
                            break;
                        } else {
                            i5++;
                        }
                    }
                } else if (andSet == i.f1517e) {
                    z2 = false;
                } else {
                    if (!(andSet instanceof InterfaceC0058e)) {
                        throw new IllegalStateException(("unexpected: " + andSet).toString());
                    }
                    InterfaceC0058e interfaceC0058e = (InterfaceC0058e) andSet;
                    u uVarU = interfaceC0058e.u(l.f3281a, this.f1512a);
                    if (uVarU != null) {
                        interfaceC0058e.z(uVarU);
                    } else {
                        z2 = false;
                    }
                }
            }
        } while (!z2);
    }
}
