package H1;

import C.AbstractC0026n;
import F1.AbstractC0077y;
import F1.C0059f;
import F1.C0068o;
import F1.InterfaceC0058e;
import F1.t0;
import K1.s;
import K1.t;
import K1.u;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p033n.AbstractC0278w;
import w1.w;

/* JADX INFO: loaded from: classes.dex */
public class b implements f {
    public static final AtomicLongFieldUpdater f = AtomicLongFieldUpdater.newUpdater(b.class, "sendersAndCloseStatus");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f992g = AtomicLongFieldUpdater.newUpdater(b.class, "receivers");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f993h = AtomicLongFieldUpdater.newUpdater(b.class, "bufferEnd");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicLongFieldUpdater f994i = AtomicLongFieldUpdater.newUpdater(b.class, "completedExpandBuffersAndPauseFlag");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f995j = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "sendSegment");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f996k = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "receiveSegment");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f997l = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "bufferEndSegment");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f998m = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "_closeCause");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f999n = AtomicReferenceFieldUpdater.newUpdater(b.class, Object.class, "closeHandler");
    private volatile Object _closeCause;
    private volatile long bufferEnd;
    private volatile Object bufferEndSegment;
    private volatile Object closeHandler;
    private volatile long completedExpandBuffersAndPauseFlag;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f1000d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final v1.c f1001e;
    private volatile Object receiveSegment;
    private volatile long receivers;
    private volatile Object sendSegment;
    private volatile long sendersAndCloseStatus;

    public b(int i2, v1.c cVar) {
        this.f1000d = i2;
        this.f1001e = cVar;
        if (i2 < 0) {
            throw new IllegalArgumentException(AbstractC0026n.f("Invalid channel capacity: ", i2, ", should be >=0").toString());
        }
        j jVar = d.f1003a;
        this.bufferEnd = i2 != 0 ? i2 != Integer.MAX_VALUE ? i2 : Long.MAX_VALUE : 0L;
        this.completedExpandBuffersAndPauseFlag = f993h.get(this);
        j jVar2 = new j(0L, null, this, 3);
        this.sendSegment = jVar2;
        this.receiveSegment = jVar2;
        if (v()) {
            jVar2 = d.f1003a;
            w1.i.c(jVar2, "null cannot be cast to non-null type kotlinx.coroutines.channels.ChannelSegment<E of kotlinx.coroutines.channels.BufferedChannel>");
        }
        this.bufferEndSegment = jVar2;
        this._closeCause = d.f1020s;
    }

    public static boolean B(Object obj) {
        if (obj instanceof InterfaceC0058e) {
            w1.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<kotlin.Unit>");
            return d.a((InterfaceC0058e) obj, p025j1.l.f3281a, null);
        }
        throw new IllegalStateException(("Unexpected waiter: " + obj).toString());
    }

    public static final j b(b bVar, long j2, j jVar) throws IllegalAccessException, InvocationTargetException {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        bVar.getClass();
        j jVar2 = d.f1003a;
        c cVar = c.f1002l;
        loop0: while (true) {
            objB = K1.a.b(jVar, j2, cVar);
            if (!K1.a.e(objB)) {
                s sVarC = K1.a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f995j;
                    s sVar = (s) atomicReferenceFieldUpdater.get(bVar);
                    if (sVar.f >= sVarC.f) {
                        break loop0;
                    }
                    if (!sVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(bVar, sVar, sVarC)) {
                            if (!sVar.e()) {
                                break loop0;
                            }
                            sVar.d();
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(bVar) == sVar);
                    if (sVarC.e()) {
                        sVarC.d();
                    }
                }
            } else {
                break;
            }
        }
        boolean zE = K1.a.e(objB);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f992g;
        if (zE) {
            bVar.j();
            if (jVar.f * ((long) d.f1004b) >= atomicLongFieldUpdater2.get(bVar)) {
                return null;
            }
            jVar.a();
            return null;
        }
        j jVar3 = (j) K1.a.c(objB);
        long j5 = jVar3.f;
        if (j5 <= j2) {
            return jVar3;
        }
        long j6 = ((long) d.f1004b) * j5;
        do {
            atomicLongFieldUpdater = f;
            j3 = atomicLongFieldUpdater.get(bVar);
            j4 = 1152921504606846975L & j3;
            if (j4 >= j6) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(bVar, j3, j4 + (((long) ((int) (j3 >> 60))) << 60)));
        if (j5 * ((long) d.f1004b) >= atomicLongFieldUpdater2.get(bVar)) {
            return null;
        }
        jVar3.a();
        return null;
    }

    public static final void c(b bVar, Object obj, C0059f c0059f) throws IllegalAccessException, InvocationTargetException {
        C0068o c0068oA;
        v1.c cVar = bVar.f1001e;
        if (cVar != null && (c0068oA = K1.a.a(cVar, obj, null)) != null) {
            AbstractC0077y.j(c0068oA, c0059f.f817h);
        }
        c0059f.e(p000a.a.k(bVar.p()));
    }

    public static final int d(b bVar, j jVar, int i2, Object obj, long j2, Object obj2, boolean z2) {
        bVar.getClass();
        jVar.m(i2, obj);
        if (z2) {
            return bVar.D(jVar, i2, obj, j2, obj2, z2);
        }
        Object objK = jVar.k(i2);
        if (objK == null) {
            if (bVar.e(j2)) {
                if (jVar.j(null, i2, d.f1006d)) {
                    return 1;
                }
            } else {
                if (obj2 == null) {
                    return 3;
                }
                if (jVar.j(null, i2, obj2)) {
                    return 2;
                }
            }
        } else if (objK instanceof t0) {
            jVar.m(i2, null);
            if (bVar.A(objK, obj)) {
                jVar.n(i2, d.f1010i);
                return 0;
            }
            u uVar = d.f1012k;
            if (jVar.f1027i.getAndSet((i2 * 2) + 1, uVar) != uVar) {
                jVar.l(i2, true);
            }
            return 5;
        }
        return bVar.D(jVar, i2, obj, j2, obj2, z2);
    }

    public static void s(b bVar) {
        bVar.getClass();
        AtomicLongFieldUpdater atomicLongFieldUpdater = f994i;
        if ((atomicLongFieldUpdater.addAndGet(bVar, 1L) & 4611686018427387904L) != 0) {
            while ((atomicLongFieldUpdater.get(bVar) & 4611686018427387904L) != 0) {
            }
        }
    }

    public final boolean A(Object obj, Object obj2) {
        if (!(obj instanceof a)) {
            if (!(obj instanceof InterfaceC0058e)) {
                throw new IllegalStateException(("Unexpected receiver type: " + obj).toString());
            }
            w1.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CancellableContinuation<E of kotlinx.coroutines.channels.BufferedChannel>");
            InterfaceC0058e interfaceC0058e = (InterfaceC0058e) obj;
            v1.c cVar = this.f1001e;
            return d.a(interfaceC0058e, obj2, cVar != null ? new H0.f(cVar, obj2, interfaceC0058e.w(), 1) : null);
        }
        w1.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.channels.BufferedChannel.BufferedChannelIterator<E of kotlinx.coroutines.channels.BufferedChannel>");
        a aVar = (a) obj;
        C0059f c0059f = aVar.f991e;
        w1.i.b(c0059f);
        aVar.f991e = null;
        aVar.f990d = obj2;
        Boolean bool = Boolean.TRUE;
        v1.c cVar2 = aVar.f.f1001e;
        return d.a(c0059f, bool, cVar2 != null ? new H0.f(cVar2, obj2, c0059f.f817h, 1) : null);
    }

    public final Object C(j jVar, int i2, long j2, Object obj) {
        Object objK = jVar.k(i2);
        AtomicReferenceArray atomicReferenceArray = jVar.f1027i;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        if (objK == null) {
            if (j2 >= (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                if (obj == null) {
                    return d.f1015n;
                }
                if (jVar.j(objK, i2, obj)) {
                    l();
                    return d.f1014m;
                }
            }
        } else if (objK == d.f1006d && jVar.j(objK, i2, d.f1010i)) {
            l();
            Object obj2 = atomicReferenceArray.get(i2 * 2);
            jVar.m(i2, null);
            return obj2;
        }
        while (true) {
            Object objK2 = jVar.k(i2);
            if (objK2 == null || objK2 == d.f1007e) {
                if (j2 < (atomicLongFieldUpdater.get(this) & 1152921504606846975L)) {
                    if (jVar.j(objK2, i2, d.f1009h)) {
                        l();
                        return d.f1016o;
                    }
                } else {
                    if (obj == null) {
                        return d.f1015n;
                    }
                    if (jVar.j(objK2, i2, obj)) {
                        l();
                        return d.f1014m;
                    }
                }
            } else {
                if (objK2 != d.f1006d) {
                    u uVar = d.f1011j;
                    if (objK2 != uVar && objK2 != d.f1009h) {
                        if (objK2 == d.f1013l) {
                            l();
                            return d.f1016o;
                        }
                        if (objK2 != d.f1008g && jVar.j(objK2, i2, d.f)) {
                            boolean z2 = objK2 instanceof r;
                            if (z2) {
                                objK2 = ((r) objK2).f1030a;
                            }
                            if (B(objK2)) {
                                jVar.n(i2, d.f1010i);
                                l();
                                Object obj3 = atomicReferenceArray.get(i2 * 2);
                                jVar.m(i2, null);
                                return obj3;
                            }
                            jVar.n(i2, uVar);
                            jVar.h();
                            if (z2) {
                                l();
                            }
                            return d.f1016o;
                        }
                    }
                    return d.f1016o;
                }
                if (jVar.j(objK2, i2, d.f1010i)) {
                    l();
                    Object obj4 = atomicReferenceArray.get(i2 * 2);
                    jVar.m(i2, null);
                    return obj4;
                }
            }
        }
    }

    public final int D(j jVar, int i2, Object obj, long j2, Object obj2, boolean z2) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            Object objK = jVar.k(i2);
            if (objK == null) {
                if (!e(j2) || z2) {
                    if (z2) {
                        if (jVar.j(null, i2, d.f1011j)) {
                            jVar.h();
                            return 4;
                        }
                    } else {
                        if (obj2 == null) {
                            return 3;
                        }
                        if (jVar.j(null, i2, obj2)) {
                            return 2;
                        }
                    }
                } else if (jVar.j(null, i2, d.f1006d)) {
                    return 1;
                }
            } else {
                if (objK != d.f1007e) {
                    u uVar = d.f1012k;
                    if (objK == uVar) {
                        jVar.m(i2, null);
                        return 5;
                    }
                    if (objK == d.f1009h) {
                        jVar.m(i2, null);
                        return 5;
                    }
                    if (objK == d.f1013l) {
                        jVar.m(i2, null);
                        j();
                        return 4;
                    }
                    jVar.m(i2, null);
                    if (objK instanceof r) {
                        objK = ((r) objK).f1030a;
                    }
                    if (A(objK, obj)) {
                        jVar.n(i2, d.f1010i);
                        return 0;
                    }
                    if (jVar.f1027i.getAndSet((i2 * 2) + 1, uVar) == uVar) {
                        return 5;
                    }
                    jVar.l(i2, true);
                    return 5;
                }
                if (jVar.j(objK, i2, d.f1006d)) {
                    return 1;
                }
            }
        }
    }

    public final void E(long j2) {
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        long j4;
        if (v()) {
            return;
        }
        do {
            atomicLongFieldUpdater = f993h;
        } while (atomicLongFieldUpdater.get(this) <= j2);
        int i2 = d.f1005c;
        int i3 = 0;
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f994i;
            if (i3 >= i2) {
                do {
                    j3 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j3, 4611686018427387904L + (j3 & 4611686018427387903L)));
                while (true) {
                    long j5 = atomicLongFieldUpdater.get(this);
                    long j6 = atomicLongFieldUpdater2.get(this);
                    long j7 = j6 & 4611686018427387903L;
                    boolean z2 = (j6 & 4611686018427387904L) != 0;
                    if (j5 == j7 && j5 == atomicLongFieldUpdater.get(this)) {
                        break;
                    } else if (!z2) {
                        atomicLongFieldUpdater2.compareAndSet(this, j6, j7 + 4611686018427387904L);
                    }
                }
                do {
                    j4 = atomicLongFieldUpdater2.get(this);
                } while (!atomicLongFieldUpdater2.compareAndSet(this, j4, j4 & 4611686018427387903L));
                return;
            }
            long j8 = atomicLongFieldUpdater.get(this);
            if (j8 == (atomicLongFieldUpdater2.get(this) & 4611686018427387903L) && j8 == atomicLongFieldUpdater.get(this)) {
                return;
            } else {
                i3++;
            }
        }
    }

    @Override // H1.p
    public final void a(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        if (cancellationException == null) {
            cancellationException = new CancellationException("Channel was cancelled");
        }
        h(cancellationException, true);
    }

    public final boolean e(long j2) {
        return j2 < f993h.get(this) || j2 < f992g.get(this) + ((long) this.f1000d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [F1.f] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r17v0, types: [H1.b, java.lang.Object] */
    @Override // H1.p
    public final Object f(p1.i iVar) throws Throwable {
        j jVar;
        ?? r15;
        C0059f c0059f;
        H0.f fVar;
        j jVar2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f996k;
        j jVar3 = (j) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            if (t(atomicLongFieldUpdater.get(this), true)) {
                Throwable thO = o();
                int i2 = t.f1335a;
                throw thO;
            }
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f992g;
            long andIncrement = atomicLongFieldUpdater2.getAndIncrement(this);
            long j2 = d.f1004b;
            long j3 = andIncrement / j2;
            int i3 = (int) (andIncrement % j2);
            if (jVar3.f != j3) {
                j jVarM = m(j3, jVar3);
                if (jVarM == null) {
                    continue;
                } else {
                    jVar = jVarM;
                }
            } else {
                jVar = jVar3;
            }
            Object objC = C(jVar, i3, andIncrement, null);
            u uVar = d.f1014m;
            if (objC == uVar) {
                throw new IllegalStateException("unexpected");
            }
            u uVar2 = d.f1016o;
            if (objC == uVar2) {
                if (andIncrement < q()) {
                    jVar.a();
                }
                jVar3 = jVar;
            } else {
                if (objC != d.f1015n) {
                    jVar.a();
                    return objC;
                }
                C0059f c0059fI = AbstractC0077y.i(AbstractC0278w.k(iVar));
                try {
                    Object objC2 = C(jVar, i3, andIncrement, c0059fI);
                    try {
                        if (objC2 != uVar) {
                            c0059f = c0059fI;
                            v1.c cVar = this.f1001e;
                            p035n1.i iVar2 = c0059f.f817h;
                            if (objC2 == uVar2) {
                                if (andIncrement < q()) {
                                    jVar.a();
                                }
                                j jVar4 = (j) atomicReferenceFieldUpdater.get(this);
                                while (true) {
                                    if (t(atomicLongFieldUpdater.get(this), true)) {
                                        c0059f.e(p000a.a.k(o()));
                                        break;
                                    }
                                    long andIncrement2 = atomicLongFieldUpdater2.getAndIncrement(this);
                                    long j4 = d.f1004b;
                                    long j5 = andIncrement2 / j4;
                                    int i4 = (int) (andIncrement2 % j4);
                                    if (jVar4.f != j5) {
                                        j jVarM2 = m(j5, jVar4);
                                        if (jVarM2 != null) {
                                            jVar2 = jVarM2;
                                        }
                                    } else {
                                        jVar2 = jVar4;
                                    }
                                    p035n1.i iVar3 = iVar2;
                                    v1.c cVar2 = cVar;
                                    objC2 = C(jVar2, i4, andIncrement2, c0059f);
                                    if (objC2 == d.f1014m) {
                                        c0059f.a(jVar2, i4);
                                        break;
                                    }
                                    if (objC2 == d.f1016o) {
                                        if (andIncrement2 < q()) {
                                            jVar2.a();
                                        }
                                        jVar4 = jVar2;
                                        iVar2 = iVar3;
                                        cVar = cVar2;
                                    } else {
                                        if (objC2 == d.f1015n) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        jVar2.a();
                                        fVar = cVar2 != null ? new H0.f(cVar2, objC2, iVar3, 1) : null;
                                    }
                                }
                            } else {
                                jVar.a();
                                fVar = cVar != null ? new H0.f(cVar, objC2, iVar2, 1) : null;
                            }
                            c0059f.h(objC2, fVar);
                            break;
                        }
                        c0059f = c0059fI;
                        c0059f.a(jVar, i3);
                        return c0059f.p();
                    } catch (Throwable th) {
                        th = th;
                        r15 = uVar;
                        r15.C();
                        throw th;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r15 = c0059fI;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:106:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v26 */
    /* JADX WARN: Type inference failed for: r3v29 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7, types: [F1.f] */
    @Override // H1.q
    public Object g(Object obj, p035n1.d dVar) throws Throwable {
        j jVar;
        p025j1.l lVar;
        ?? r3;
        C0059f c0059f;
        Object objP;
        j jVar2;
        C0059f c0059f2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f995j;
        j jVar3 = (j) atomicReferenceFieldUpdater.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f;
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j2 = andIncrement & 1152921504606846975L;
            boolean zT = t(andIncrement, false);
            int i2 = d.f1004b;
            long j3 = i2;
            long j4 = j2 / j3;
            int i3 = (int) (j2 % j3);
            long j5 = jVar3.f;
            p025j1.l lVar2 = p025j1.l.f3281a;
            o1.a aVar = o1.a.f4158d;
            if (j5 != j4) {
                j jVarB = b(this, j4, jVar3);
                if (jVarB != null) {
                    jVar = jVarB;
                } else if (zT) {
                    Object objY = y(obj, dVar);
                    if (objY != aVar) {
                        lVar = lVar2;
                        break;
                    }
                    return objY;
                }
            } else {
                jVar = jVar3;
            }
            lVar = lVar2;
            int iD = d(this, jVar, i3, obj, j2, null, zT);
            if (iD == 0) {
                lVar = lVar;
                jVar.a();
                break;
            }
            if (iD != 1) {
                if (iD == 2) {
                    lVar = lVar;
                    if (!zT) {
                        break;
                    }
                    jVar.h();
                    Object objY2 = y(obj, dVar);
                    if (objY2 != aVar) {
                        break;
                    }
                    return objY2;
                }
                AtomicLongFieldUpdater atomicLongFieldUpdater2 = f992g;
                if (iD == 3) {
                    C0059f c0059fI = AbstractC0077y.i(AbstractC0278w.k(dVar));
                    int i4 = i3;
                    try {
                        int iD2 = d(this, jVar, i4, obj, j2, c0059fI, false);
                        try {
                            if (iD2 != 0) {
                                if (iD2 == 1) {
                                    c0059f = c0059fI;
                                    lVar = lVar;
                                    c0059f.e(lVar);
                                } else if (iD2 == 2) {
                                    c0059f = c0059fI;
                                    lVar = lVar;
                                    c0059f.a(jVar, i3 + i2);
                                } else {
                                    if (iD2 != 4) {
                                        if (iD2 != 5) {
                                            throw new IllegalStateException("unexpected");
                                        }
                                        jVar.a();
                                        j jVar4 = (j) atomicReferenceFieldUpdater.get(this);
                                        while (true) {
                                            long andIncrement2 = atomicLongFieldUpdater.getAndIncrement(this);
                                            long j6 = andIncrement2 & 1152921504606846975L;
                                            boolean zT2 = t(andIncrement2, false);
                                            int i5 = d.f1004b;
                                            long j7 = i5;
                                            long j8 = j6 / j7;
                                            int i6 = (int) (j6 % j7);
                                            if (jVar4.f != j8) {
                                                try {
                                                    j jVarB2 = b(this, j8, jVar4);
                                                    if (jVarB2 != null) {
                                                        jVar2 = jVarB2;
                                                    } else if (zT2) {
                                                        c0059f2 = c0059fI;
                                                        try {
                                                            c(this, obj, c0059f2);
                                                            c0059f = c0059f2;
                                                            lVar = lVar;
                                                        } catch (Throwable th) {
                                                            th = th;
                                                            r3 = c0059f2;
                                                            r3.C();
                                                            throw th;
                                                        }
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    c0059f2 = c0059fI;
                                                }
                                            } else {
                                                jVar2 = jVar4;
                                            }
                                            c0059fI = c0059fI;
                                            j jVar5 = jVar2;
                                            int iD3 = d(this, jVar2, i6, obj, j6, c0059fI, zT2);
                                            if (iD3 == 0) {
                                                c0059f = c0059fI;
                                                jVar5.a();
                                            } else if (iD3 != 1) {
                                                if (iD3 == 2) {
                                                    c0059f = c0059fI;
                                                    if (zT2) {
                                                        jVar5.h();
                                                    } else {
                                                        c0059f.a(jVar5, i6 + i5);
                                                    }
                                                    lVar = lVar;
                                                } else {
                                                    if (iD3 == 3) {
                                                        throw new IllegalStateException("unexpected");
                                                    }
                                                    if (iD3 != 4) {
                                                        if (iD3 == 5) {
                                                            jVar5.a();
                                                        }
                                                        jVar4 = jVar5;
                                                    } else {
                                                        if (j6 < atomicLongFieldUpdater2.get(this)) {
                                                            jVar5.a();
                                                        }
                                                        c0059f = c0059fI;
                                                    }
                                                }
                                                c(this, obj, c0059f);
                                                lVar = lVar;
                                            } else {
                                                c0059f = c0059fI;
                                                lVar = lVar;
                                                c0059f.e(lVar);
                                            }
                                        }
                                        r3.C();
                                        throw th;
                                    }
                                    c0059f = c0059fI;
                                    lVar = lVar;
                                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                                        jVar.a();
                                    }
                                    c(this, obj, c0059f);
                                }
                                objP = c0059f.p();
                                if (objP != aVar) {
                                    objP = lVar;
                                }
                                if (objP == aVar) {
                                    break;
                                }
                                return objP;
                            }
                            c0059f = c0059fI;
                            jVar.a();
                            c0059f.e(lVar);
                            objP = c0059f.p();
                            if (objP != aVar) {
                                objP = lVar;
                            }
                            if (objP == aVar) {
                                break;
                            }
                            return objP;
                        } catch (Throwable th3) {
                            th = th3;
                            r3 = i4;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        r3 = c0059fI;
                    }
                } else if (iD != 4) {
                    if (iD == 5) {
                        jVar.a();
                    }
                    jVar3 = jVar;
                } else {
                    if (j2 < atomicLongFieldUpdater2.get(this)) {
                        jVar.a();
                    }
                    Object objY3 = y(obj, dVar);
                    if (objY3 == aVar) {
                        return objY3;
                    }
                }
            }
            lVar = lVar;
            break;
        }
        return lVar;
    }

    public final boolean h(Throwable th, boolean z2) throws IllegalAccessException, InvocationTargetException {
        boolean z3;
        long j2;
        long j3;
        long j4;
        Object obj;
        long j5;
        long j6;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        if (z2) {
            do {
                j6 = atomicLongFieldUpdater.get(this);
                if (((int) (j6 >> 60)) != 0) {
                    break;
                }
                j jVar = d.f1003a;
            } while (!atomicLongFieldUpdater.compareAndSet(this, j6, (((long) 1) << 60) + (j6 & 1152921504606846975L)));
        }
        u uVar = d.f1020s;
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f998m;
            if (atomicReferenceFieldUpdater.compareAndSet(this, uVar, th)) {
                z3 = true;
                break;
            }
            if (atomicReferenceFieldUpdater.get(this) != uVar) {
                z3 = false;
                break;
            }
        }
        if (z2) {
            do {
                j5 = atomicLongFieldUpdater.get(this);
            } while (!atomicLongFieldUpdater.compareAndSet(this, j5, (((long) 3) << 60) + (j5 & 1152921504606846975L)));
        } else {
            do {
                j2 = atomicLongFieldUpdater.get(this);
                int i2 = (int) (j2 >> 60);
                if (i2 == 0) {
                    j3 = j2 & 1152921504606846975L;
                    j4 = 2;
                } else {
                    if (i2 != 1) {
                        break;
                    }
                    j3 = j2 & 1152921504606846975L;
                    j4 = 3;
                }
            } while (!atomicLongFieldUpdater.compareAndSet(this, j2, (j4 << 60) + j3));
        }
        j();
        if (z3) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f999n;
                obj = atomicReferenceFieldUpdater2.get(this);
                u uVar2 = obj == null ? d.f1018q : d.f1019r;
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, obj, uVar2)) {
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == obj);
            }
            if (obj != null) {
                w.d(1, obj);
                ((v1.c) obj).j(n());
            }
        }
        return z3;
    }

    public final j i(long j2) throws IllegalAccessException, InvocationTargetException {
        Object objF;
        long j3;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Object obj = f997l.get(this);
        j jVar = (j) f995j.get(this);
        if (jVar.f > ((j) obj).f) {
            obj = jVar;
        }
        j jVar2 = (j) f996k.get(this);
        if (jVar2.f > ((j) obj).f) {
            obj = jVar2;
        }
        K1.c cVar = (K1.c) obj;
        loop0: while (true) {
            cVar.getClass();
            Object obj2 = K1.c.f1306d.get(cVar);
            u uVar = K1.a.f1301b;
            objF = null;
            if (obj2 == uVar) {
                break;
            }
            K1.c cVar2 = (K1.c) obj2;
            if (cVar2 == null) {
                do {
                    atomicReferenceFieldUpdater = K1.c.f1306d;
                    if (atomicReferenceFieldUpdater.compareAndSet(cVar, null, uVar)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(cVar) == null);
            } else {
                cVar = cVar2;
            }
        }
        j jVar3 = (j) cVar;
        if (u()) {
            j jVar4 = jVar3;
            loop2: while (true) {
                int i2 = d.f1004b - 1;
                while (true) {
                    if (-1 < i2) {
                        j3 = (jVar4.f * ((long) d.f1004b)) + ((long) i2);
                        if (j3 >= f992g.get(this)) {
                            while (true) {
                                Object objK = jVar4.k(i2);
                                if (objK != null && objK != d.f1007e) {
                                    if (objK != d.f1006d) {
                                        break;
                                    }
                                    break loop2;
                                }
                                if (jVar4.j(objK, i2, d.f1013l)) {
                                    jVar4.h();
                                    break;
                                }
                            }
                            i2--;
                        }
                    } else {
                        jVar4 = (j) ((K1.c) K1.c.f1307e.get(jVar4));
                        if (jVar4 == null) {
                        }
                    }
                    j3 = -1;
                    break;
                }
            }
            if (j3 != -1) {
                k(j3);
            }
        }
        loop5: for (j jVar5 = jVar3; jVar5 != null; jVar5 = (j) ((K1.c) K1.c.f1307e.get(jVar5))) {
            for (int i3 = d.f1004b - 1; -1 < i3; i3--) {
                if ((jVar5.f * ((long) d.f1004b)) + ((long) i3) < j2) {
                    break loop5;
                }
                while (true) {
                    Object objK2 = jVar5.k(i3);
                    if (objK2 != null && objK2 != d.f1007e) {
                        if (!(objK2 instanceof r)) {
                            if (!(objK2 instanceof t0)) {
                                break;
                            }
                            if (jVar5.j(objK2, i3, d.f1013l)) {
                                objF = K1.a.f(objF, objK2);
                                jVar5.l(i3, true);
                                break;
                            }
                        } else {
                            if (jVar5.j(objK2, i3, d.f1013l)) {
                                objF = K1.a.f(objF, ((r) objK2).f1030a);
                                jVar5.l(i3, true);
                                break;
                            }
                        }
                    } else {
                        if (jVar5.j(objK2, i3, d.f1013l)) {
                            jVar5.h();
                            break;
                        }
                    }
                }
            }
        }
        if (objF != null) {
            if (objF instanceof ArrayList) {
                ArrayList arrayList = (ArrayList) objF;
                for (int size = arrayList.size() - 1; -1 < size; size--) {
                    z((t0) arrayList.get(size), true);
                }
            } else {
                z((t0) objF, true);
            }
        }
        return jVar3;
    }

    public final void j() throws IllegalAccessException, InvocationTargetException {
        t(f.get(this), false);
    }

    public final void k(long j2) {
        C0068o c0068oA;
        j jVar = (j) f996k.get(this);
        while (true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater = f992g;
            long j3 = atomicLongFieldUpdater.get(this);
            if (j2 < Math.max(((long) this.f1000d) + j3, f993h.get(this))) {
                return;
            }
            if (atomicLongFieldUpdater.compareAndSet(this, j3, j3 + 1)) {
                long j4 = d.f1004b;
                long j5 = j3 / j4;
                int i2 = (int) (j3 % j4);
                if (jVar.f != j5) {
                    j jVarM = m(j5, jVar);
                    if (jVarM == null) {
                        continue;
                    } else {
                        jVar = jVarM;
                    }
                }
                Object objC = C(jVar, i2, j3, null);
                if (objC != d.f1016o) {
                    jVar.a();
                    v1.c cVar = this.f1001e;
                    if (cVar != null && (c0068oA = K1.a.a(cVar, objC, null)) != null) {
                        throw c0068oA;
                    }
                } else if (j3 < q()) {
                    jVar.a();
                }
            }
        }
    }

    public final void l() {
        Object objB;
        if (v()) {
            return;
        }
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f997l;
        j jVar = (j) atomicReferenceFieldUpdater.get(this);
        while (true) {
            long andIncrement = f993h.getAndIncrement(this);
            long j2 = andIncrement / ((long) d.f1004b);
            if (q() <= andIncrement) {
                if (jVar.f < j2 && jVar.b() != null) {
                    w(j2, jVar);
                }
                s(this);
                return;
            }
            if (jVar.f != j2) {
                c cVar = c.f1002l;
                while (true) {
                    objB = K1.a.b(jVar, j2, cVar);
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
                j jVar2 = null;
                if (K1.a.e(objB)) {
                    j();
                    w(j2, jVar);
                    s(this);
                } else {
                    j jVar3 = (j) K1.a.c(objB);
                    long j3 = jVar3.f;
                    if (j3 > j2) {
                        long j4 = j3 * ((long) d.f1004b);
                        if (f993h.compareAndSet(this, andIncrement + 1, j4)) {
                            AtomicLongFieldUpdater atomicLongFieldUpdater = f994i;
                            if ((atomicLongFieldUpdater.addAndGet(this, j4 - andIncrement) & 4611686018427387904L) != 0) {
                                while ((atomicLongFieldUpdater.get(this) & 4611686018427387904L) != 0) {
                                }
                            }
                        } else {
                            s(this);
                        }
                    } else {
                        jVar2 = jVar3;
                    }
                }
                if (jVar2 == null) {
                    continue;
                } else {
                    jVar = jVar2;
                }
            }
            int i2 = (int) (andIncrement % ((long) d.f1004b));
            Object objK = jVar.k(i2);
            boolean z2 = objK instanceof t0;
            AtomicLongFieldUpdater atomicLongFieldUpdater2 = f992g;
            if (!z2 || andIncrement < atomicLongFieldUpdater2.get(this) || !jVar.j(objK, i2, d.f1008g)) {
                while (true) {
                    Object objK2 = jVar.k(i2);
                    if (objK2 instanceof t0) {
                        if (andIncrement < atomicLongFieldUpdater2.get(this)) {
                            if (jVar.j(objK2, i2, new r((t0) objK2))) {
                                s(this);
                                return;
                            }
                        } else if (jVar.j(objK2, i2, d.f1008g)) {
                            if (!B(objK2)) {
                                jVar.n(i2, d.f1011j);
                                jVar.h();
                                break;
                            } else {
                                jVar.n(i2, d.f1006d);
                                s(this);
                                return;
                            }
                        }
                    } else {
                        if (objK2 == d.f1011j) {
                            break;
                        }
                        if (objK2 == null) {
                            if (jVar.j(objK2, i2, d.f1007e)) {
                                s(this);
                                return;
                            }
                        } else if (objK2 == d.f1006d || objK2 == d.f1009h || objK2 == d.f1010i || objK2 == d.f1012k || objK2 == d.f1013l) {
                            s(this);
                            return;
                        } else if (objK2 != d.f) {
                            throw new IllegalStateException(("Unexpected cell state: " + objK2).toString());
                        }
                    }
                }
                s(this);
            } else if (B(objK)) {
                jVar.n(i2, d.f1006d);
                s(this);
                return;
            } else {
                jVar.n(i2, d.f1011j);
                jVar.h();
                s(this);
            }
        }
    }

    public final j m(long j2, j jVar) {
        Object objB;
        AtomicLongFieldUpdater atomicLongFieldUpdater;
        long j3;
        j jVar2 = d.f1003a;
        c cVar = c.f1002l;
        loop0: while (true) {
            objB = K1.a.b(jVar, j2, cVar);
            if (!K1.a.e(objB)) {
                s sVarC = K1.a.c(objB);
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f996k;
                    s sVar = (s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f >= sVarC.f) {
                        break loop0;
                    }
                    if (!sVarC.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, sVar, sVarC)) {
                            if (!sVar.e()) {
                                break loop0;
                            }
                            sVar.d();
                            break loop0;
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
        if (K1.a.e(objB)) {
            j();
            if (jVar.f * ((long) d.f1004b) >= q()) {
                return null;
            }
            jVar.a();
            return null;
        }
        j jVar3 = (j) K1.a.c(objB);
        boolean zV = v();
        long j4 = jVar3.f;
        if (!zV && j2 <= f993h.get(this) / ((long) d.f1004b)) {
            loop3: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f997l;
                s sVar2 = (s) atomicReferenceFieldUpdater2.get(this);
                if (sVar2.f >= j4 || !jVar3.i()) {
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater2.compareAndSet(this, sVar2, jVar3)) {
                        if (!sVar2.e()) {
                            break loop3;
                        }
                        sVar2.d();
                        break loop3;
                    }
                } while (atomicReferenceFieldUpdater2.get(this) == sVar2);
                if (jVar3.e()) {
                    jVar3.d();
                }
            }
        }
        if (j4 <= j2) {
            return jVar3;
        }
        long j5 = ((long) d.f1004b) * j4;
        do {
            atomicLongFieldUpdater = f992g;
            j3 = atomicLongFieldUpdater.get(this);
            if (j3 >= j5) {
                break;
            }
        } while (!atomicLongFieldUpdater.compareAndSet(this, j3, j5));
        if (j4 * ((long) d.f1004b) >= q()) {
            return null;
        }
        jVar3.a();
        return null;
    }

    public final Throwable n() {
        return (Throwable) f998m.get(this);
    }

    public final Throwable o() {
        Throwable thN = n();
        return thN == null ? new k("Channel was closed") : thN;
    }

    public final Throwable p() {
        Throwable thN = n();
        return thN == null ? new l("Channel was closed") : thN;
    }

    public final long q() {
        return f.get(this) & 1152921504606846975L;
    }

    @Override // H1.p
    public final Object r() {
        AtomicLongFieldUpdater atomicLongFieldUpdater = f992g;
        long j2 = atomicLongFieldUpdater.get(this);
        AtomicLongFieldUpdater atomicLongFieldUpdater2 = f;
        long j3 = atomicLongFieldUpdater2.get(this);
        if (t(j3, true)) {
            return new g(n());
        }
        long j4 = j3 & 1152921504606846975L;
        Object obj = i.f1025a;
        if (j2 >= j4) {
            return obj;
        }
        Object obj2 = d.f1012k;
        j jVar = (j) f996k.get(this);
        while (!t(atomicLongFieldUpdater2.get(this), true)) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j5 = d.f1004b;
            long j6 = andIncrement / j5;
            int i2 = (int) (andIncrement % j5);
            if (jVar.f != j6) {
                j jVarM = m(j6, jVar);
                if (jVarM == null) {
                    continue;
                } else {
                    jVar = jVarM;
                }
            }
            Object objC = C(jVar, i2, andIncrement, obj2);
            if (objC == d.f1014m) {
                t0 t0Var = obj2 instanceof t0 ? (t0) obj2 : null;
                if (t0Var != null) {
                    t0Var.a(jVar, i2);
                }
                E(andIncrement);
                jVar.h();
            } else if (objC == d.f1016o) {
                if (andIncrement < q()) {
                    jVar.a();
                }
            } else {
                if (objC == d.f1015n) {
                    throw new IllegalStateException("unexpected");
                }
                jVar.a();
                obj = objC;
            }
            return obj;
        }
        return new g(n());
    }

    public final boolean t(long j2, boolean z2) throws IllegalAccessException, InvocationTargetException {
        int i2 = (int) (j2 >> 60);
        if (i2 == 0 || i2 == 1) {
            return false;
        }
        AtomicLongFieldUpdater atomicLongFieldUpdater = f992g;
        if (i2 == 2) {
            i(j2 & 1152921504606846975L);
            if (z2) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f996k;
                    j jVarM = (j) atomicReferenceFieldUpdater.get(this);
                    long j3 = atomicLongFieldUpdater.get(this);
                    if (q() <= j3) {
                        break;
                    }
                    long j4 = d.f1004b;
                    long j5 = j3 / j4;
                    if (jVarM.f != j5 && (jVarM = m(j5, jVarM)) == null) {
                        if (((j) atomicReferenceFieldUpdater.get(this)).f < j5) {
                            break;
                        }
                    } else {
                        jVarM.a();
                        int i3 = (int) (j3 % j4);
                        while (true) {
                            Object objK = jVarM.k(i3);
                            if (objK != null && objK != d.f1007e) {
                                if (objK != d.f1006d) {
                                    if (objK != d.f1011j && objK != d.f1013l && objK != d.f1010i && objK != d.f1009h) {
                                        if (objK != d.f1008g) {
                                            if (objK == d.f || j3 != atomicLongFieldUpdater.get(this)) {
                                                break;
                                                break;
                                            }
                                            return false;
                                        }
                                        return false;
                                    }
                                    break;
                                    break;
                                    break;
                                    break;
                                }
                                return false;
                            }
                            if (jVarM.j(objK, i3, d.f1009h)) {
                                l();
                                break;
                            }
                        }
                        f992g.compareAndSet(this, j3, j3 + 1);
                    }
                }
            }
        } else {
            if (i2 != 3) {
                throw new IllegalStateException(("unexpected close status: " + i2).toString());
            }
            j jVarI = i(j2 & 1152921504606846975L);
            C0068o c0068oA = null;
            Object objF = null;
            loop0: do {
                for (int i4 = d.f1004b - 1; -1 < i4; i4--) {
                    long j6 = (jVarI.f * ((long) d.f1004b)) + ((long) i4);
                    while (true) {
                        Object objK2 = jVarI.k(i4);
                        if (objK2 == d.f1010i) {
                            break loop0;
                        }
                        u uVar = d.f1006d;
                        AtomicReferenceArray atomicReferenceArray = jVarI.f1027i;
                        v1.c cVar = this.f1001e;
                        if (objK2 != uVar) {
                            if (objK2 != d.f1007e && objK2 != null) {
                                if (!(objK2 instanceof t0) && !(objK2 instanceof r)) {
                                    u uVar2 = d.f1008g;
                                    if (objK2 == uVar2 || objK2 == d.f) {
                                        break loop0;
                                    }
                                    if (objK2 != uVar2) {
                                        break;
                                    }
                                } else {
                                    if (j6 < atomicLongFieldUpdater.get(this)) {
                                        break loop0;
                                    }
                                    t0 t0Var = objK2 instanceof r ? ((r) objK2).f1030a : (t0) objK2;
                                    if (jVarI.j(objK2, i4, d.f1013l)) {
                                        if (cVar != null) {
                                            c0068oA = K1.a.a(cVar, atomicReferenceArray.get(i4 * 2), c0068oA);
                                        }
                                        objF = K1.a.f(objF, t0Var);
                                        jVarI.m(i4, null);
                                        jVarI.h();
                                        break;
                                    }
                                }
                            } else if (jVarI.j(objK2, i4, d.f1013l)) {
                                jVarI.h();
                                break;
                            }
                        } else {
                            if (j6 < atomicLongFieldUpdater.get(this)) {
                                break loop0;
                            }
                            if (jVarI.j(objK2, i4, d.f1013l)) {
                                if (cVar != null) {
                                    c0068oA = K1.a.a(cVar, atomicReferenceArray.get(i4 * 2), c0068oA);
                                }
                                jVarI.m(i4, null);
                                jVarI.h();
                                break;
                            }
                        }
                    }
                }
                jVarI = (j) ((K1.c) K1.c.f1307e.get(jVarI));
            } while (jVarI != null);
            if (objF != null) {
                if (objF instanceof ArrayList) {
                    ArrayList arrayList = (ArrayList) objF;
                    for (int size = arrayList.size() - 1; -1 < size; size--) {
                        z((t0) arrayList.get(size), false);
                    }
                } else {
                    z((t0) objF, false);
                }
            }
            if (c0068oA != null) {
                throw c0068oA;
            }
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final String toString() {
        String string;
        StringBuilder sb = new StringBuilder();
        int i2 = (int) (f.get(this) >> 60);
        if (i2 == 2) {
            sb.append("closed,");
        } else if (i2 == 3) {
            sb.append("cancelled,");
        }
        sb.append("capacity=" + this.f1000d + ',');
        sb.append("data=[");
        int i3 = 0;
        List listY = p028k1.m.Y(f996k.get(this), f995j.get(this), f997l.get(this));
        ArrayList arrayList = new ArrayList();
        for (Object obj : listY) {
            if (((j) obj) != d.f1003a) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        if (!it.hasNext()) {
            throw new NoSuchElementException();
        }
        Object next = it.next();
        if (it.hasNext()) {
            long j2 = ((j) next).f;
            do {
                Object next2 = it.next();
                long j3 = ((j) next2).f;
                if (j2 > j3) {
                    next = next2;
                    j2 = j3;
                }
            } while (it.hasNext());
        }
        j jVar = (j) next;
        long j4 = f992g.get(this);
        long jQ = q();
        loop2: while (true) {
            int i4 = d.f1004b;
            for (int i5 = i3; i5 < i4; i5++) {
                long j5 = (jVar.f * ((long) d.f1004b)) + ((long) i5);
                if (j5 >= jQ && j5 >= j4) {
                    break loop2;
                }
                Object objK = jVar.k(i5);
                Object obj2 = jVar.f1027i.get(i5 * 2);
                if (objK instanceof InterfaceC0058e) {
                    string = (j5 >= j4 || j5 < jQ) ? (j5 >= jQ || j5 < j4) ? "cont" : "send" : "receive";
                } else if (objK instanceof r) {
                    string = "EB(" + objK + ')';
                } else if (w1.i.a(objK, d.f) ? true : w1.i.a(objK, d.f1008g)) {
                    string = "resuming_sender";
                } else {
                    if (!(objK == null ? true : objK.equals(d.f1007e) ? true : w1.i.a(objK, d.f1010i) ? true : w1.i.a(objK, d.f1009h) ? true : w1.i.a(objK, d.f1012k) ? true : w1.i.a(objK, d.f1011j) ? true : w1.i.a(objK, d.f1013l))) {
                        string = objK.toString();
                    }
                }
                if (obj2 != null) {
                    sb.append("(" + string + ',' + obj2 + "),");
                } else {
                    sb.append(string + ',');
                }
            }
            jVar = (j) jVar.b();
            if (jVar == null) {
                break;
            }
            i3 = 0;
        }
        if (sb.length() == 0) {
            throw new NoSuchElementException("Char sequence is empty.");
        }
        if (sb.charAt(E1.i.i0(sb)) == ',') {
            w1.i.d(sb.deleteCharAt(sb.length() - 1), "this.deleteCharAt(index)");
        }
        sb.append("]");
        return sb.toString();
    }

    public boolean u() {
        return false;
    }

    public final boolean v() {
        long j2 = f993h.get(this);
        return j2 == 0 || j2 == Long.MAX_VALUE;
    }

    public final void w(long j2, j jVar) {
        j jVar2;
        j jVar3;
        while (jVar.f < j2 && (jVar3 = (j) jVar.b()) != null) {
            jVar = jVar3;
        }
        while (true) {
            if (!jVar.c() || (jVar2 = (j) jVar.b()) == null) {
                while (true) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f997l;
                    s sVar = (s) atomicReferenceFieldUpdater.get(this);
                    if (sVar.f >= jVar.f) {
                        return;
                    }
                    if (!jVar.i()) {
                        break;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(this, sVar, jVar)) {
                            if (sVar.e()) {
                                sVar.d();
                                return;
                            }
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == sVar);
                    if (jVar.e()) {
                        jVar.d();
                    }
                }
            } else {
                jVar = jVar2;
            }
        }
    }

    @Override // H1.q
    public Object x(Object obj) throws IllegalAccessException, InvocationTargetException {
        j jVar;
        j jVar2;
        AtomicLongFieldUpdater atomicLongFieldUpdater = f;
        long j2 = atomicLongFieldUpdater.get(this);
        boolean z2 = t(j2, false) ? false : !e(j2 & 1152921504606846975L);
        h hVar = i.f1025a;
        if (z2) {
            return hVar;
        }
        Object obj2 = d.f1011j;
        j jVar3 = (j) f995j.get(this);
        while (true) {
            long andIncrement = atomicLongFieldUpdater.getAndIncrement(this);
            long j3 = andIncrement & 1152921504606846975L;
            boolean zT = t(andIncrement, false);
            int i2 = d.f1004b;
            long j4 = i2;
            long j5 = j3 / j4;
            int i3 = (int) (j3 % j4);
            if (jVar3.f != j5) {
                j jVarB = b(this, j5, jVar3);
                if (jVarB != null) {
                    jVar = jVarB;
                } else if (zT) {
                    return new g(p());
                }
            } else {
                jVar = jVar3;
            }
            j jVar4 = jVar;
            int iD = d(this, jVar, i3, obj, j3, obj2, zT);
            p025j1.l lVar = p025j1.l.f3281a;
            if (iD == 0) {
                jVar4.a();
            } else if (iD != 1) {
                if (iD == 2) {
                    if (zT) {
                        jVar4.h();
                        return new g(p());
                    }
                    t0 t0Var = obj2 instanceof t0 ? (t0) obj2 : null;
                    if (t0Var != null) {
                        jVar2 = jVar4;
                        t0Var.a(jVar2, i3 + i2);
                    } else {
                        jVar2 = jVar4;
                    }
                    jVar2.h();
                    return hVar;
                }
                if (iD == 3) {
                    throw new IllegalStateException("unexpected");
                }
                if (iD == 4) {
                    if (j3 < f992g.get(this)) {
                        jVar4.a();
                    }
                    return new g(p());
                }
                if (iD == 5) {
                    jVar4.a();
                }
                jVar3 = jVar4;
            }
            return lVar;
        }
    }

    public final Object y(Object obj, p035n1.d dVar) throws IllegalAccessException, InvocationTargetException {
        C0068o c0068oA;
        C0059f c0059f = new C0059f(1, AbstractC0278w.k(dVar));
        c0059f.r();
        v1.c cVar = this.f1001e;
        if (cVar == null || (c0068oA = K1.a.a(cVar, obj, null)) == null) {
            c0059f.e(p000a.a.k(p()));
        } else {
            p004b0.c.m(c0068oA, p());
            c0059f.e(p000a.a.k(c0068oA));
        }
        Object objP = c0059f.p();
        return objP == o1.a.f4158d ? objP : p025j1.l.f3281a;
    }

    public final void z(t0 t0Var, boolean z2) throws IllegalAccessException, InvocationTargetException {
        if (t0Var instanceof InterfaceC0058e) {
            ((p035n1.d) t0Var).e(p000a.a.k(z2 ? o() : p()));
            return;
        }
        if (!(t0Var instanceof a)) {
            throw new IllegalStateException(("Unexpected waiter: " + t0Var).toString());
        }
        a aVar = (a) t0Var;
        C0059f c0059f = aVar.f991e;
        w1.i.b(c0059f);
        aVar.f991e = null;
        aVar.f990d = d.f1013l;
        Throwable thN = aVar.f.n();
        if (thN == null) {
            c0059f.e(Boolean.FALSE);
        } else {
            c0059f.e(p000a.a.k(thN));
        }
    }
}
