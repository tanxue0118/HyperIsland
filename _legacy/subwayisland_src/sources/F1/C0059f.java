package F1;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: F1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public class C0059f extends D implements InterfaceC0058e, p1.d, t0 {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f813i = AtomicIntegerFieldUpdater.newUpdater(C0059f.class, "_decisionAndIndex");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f814j = AtomicReferenceFieldUpdater.newUpdater(C0059f.class, Object.class, "_state");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f815k = AtomicReferenceFieldUpdater.newUpdater(C0059f.class, Object.class, "_parentHandle");
    private volatile int _decisionAndIndex;
    private volatile Object _parentHandle;
    private volatile Object _state;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final p035n1.d f816g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p035n1.i f817h;

    public C0059f(int i2, p035n1.d dVar) {
        super(i2);
        this.f816g = dVar;
        this.f817h = dVar.w();
        this._decisionAndIndex = 536870911;
        this._state = C0055b.f796d;
    }

    public static Object F(j0 j0Var, Object obj, int i2, v1.c cVar) {
        if ((obj instanceof C0066m) || !AbstractC0077y.n(i2)) {
            return obj;
        }
        if (cVar != null || (j0Var instanceof G)) {
            return new C0065l(obj, j0Var instanceof G ? (G) j0Var : null, cVar, (CancellationException) null, 16);
        }
        return obj;
    }

    public static void y(j0 j0Var, Object obj) {
        throw new IllegalStateException(("It's prohibited to register multiple handlers, tried to register " + j0Var + ", already has " + obj).toString());
    }

    @Override // F1.InterfaceC0058e
    public final boolean A(Throwable th) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f814j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (!(obj instanceof j0)) {
                return false;
            }
            C0060g c0060g = new C0060g(this, th, (obj instanceof G) || (obj instanceof K1.s));
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj, c0060g)) {
                    j0 j0Var = (j0) obj;
                    if (j0Var instanceof G) {
                        j((G) obj, th);
                    } else if (j0Var instanceof K1.s) {
                        l((K1.s) obj, th);
                    }
                    if (!x()) {
                        m();
                    }
                    n(this.f);
                    return true;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj);
        }
    }

    public String B() {
        return "CancellableContinuation";
    }

    public final void C() {
        p035n1.d dVar = this.f816g;
        Throwable th = null;
        K1.g gVar = dVar instanceof K1.g ? (K1.g) dVar : null;
        if (gVar != null) {
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K1.g.f1311k;
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                K1.u uVar = K1.a.f1303d;
                if (obj != uVar) {
                    if (!(obj instanceof Throwable)) {
                        throw new IllegalStateException(("Inconsistent state " + obj).toString());
                    }
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != obj) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                    }
                    th = (Throwable) obj;
                    break;
                }
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gVar, uVar, this)) {
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gVar) == uVar);
            }
            if (th == null) {
                return;
            }
            m();
            A(th);
        }
    }

    public final void D(Object obj, int i2, v1.c cVar) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f814j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (!(obj2 instanceof j0)) {
                if (obj2 instanceof C0060g) {
                    C0060g c0060g = (C0060g) obj2;
                    c0060g.getClass();
                    if (C0060g.f819c.compareAndSet(c0060g, 0, 1)) {
                        if (cVar != null) {
                            k(cVar, c0060g.f830a);
                            return;
                        }
                        return;
                    }
                }
                throw new IllegalStateException(("Already resumed, but proposed with update " + obj).toString());
            }
            Object objF = F((j0) obj2, obj, i2, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objF)) {
                    if (!x()) {
                        m();
                    }
                    n(i2);
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void E(AbstractC0071s abstractC0071s) throws IllegalAccessException, InvocationTargetException {
        p025j1.l lVar = p025j1.l.f3281a;
        p035n1.d dVar = this.f816g;
        K1.g gVar = dVar instanceof K1.g ? (K1.g) dVar : null;
        D(lVar, (gVar != null ? gVar.f1312g : null) == abstractC0071s ? 4 : this.f, null);
    }

    @Override // F1.t0
    public final void a(K1.s sVar, int i2) throws IllegalAccessException, InvocationTargetException {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f813i;
            i3 = atomicIntegerFieldUpdater.get(this);
            if ((i3 & 536870911) != 536870911) {
                throw new IllegalStateException("invokeOnCancellation should be called at most once");
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, ((i3 >> 29) << 29) + i2));
        v(sVar);
    }

    @Override // F1.D
    public final void b(Object obj, CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f814j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            if (obj2 instanceof j0) {
                throw new IllegalStateException("Not completed");
            }
            if (obj2 instanceof C0066m) {
                return;
            }
            if (!(obj2 instanceof C0065l)) {
                C0065l c0065l = new C0065l(obj2, (G) null, (v1.c) null, cancellationException, 14);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0065l)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj2) {
                    }
                }
                return;
            }
            C0065l c0065l2 = (C0065l) obj2;
            if (c0065l2.f828e != null) {
                throw new IllegalStateException("Must be called at most once");
            }
            C0065l c0065lA = C0065l.a(c0065l2, null, cancellationException, 15);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, c0065lA)) {
                    G g2 = c0065l2.f825b;
                    if (g2 != null) {
                        j(g2, cancellationException);
                    }
                    v1.c cVar = c0065l2.f826c;
                    if (cVar != null) {
                        k(cVar, cancellationException);
                        return;
                    }
                    return;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    @Override // F1.D
    public final p035n1.d c() {
        return this.f816g;
    }

    @Override // F1.D
    public final Throwable d(Object obj) {
        Throwable thD = super.d(obj);
        if (thD != null) {
            return thD;
        }
        return null;
    }

    @Override // p035n1.d
    public final void e(Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thA = p025j1.i.a(obj);
        if (thA != null) {
            obj = new C0066m(thA, false);
        }
        D(obj, this.f, null);
    }

    @Override // F1.D
    public final Object f(Object obj) {
        return obj instanceof C0065l ? ((C0065l) obj).f824a : obj;
    }

    @Override // F1.InterfaceC0058e
    public final void h(Object obj, v1.c cVar) throws IllegalAccessException, InvocationTargetException {
        D(obj, this.f, cVar);
    }

    @Override // F1.D
    public final Object i() {
        return f814j.get(this);
    }

    public final void j(G g2, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            g2.a(th);
        } catch (Throwable th2) {
            AbstractC0077y.j(new C0068o("Exception in invokeOnCancellation handler for " + this, th2), this.f817h);
        }
    }

    public final void k(v1.c cVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        try {
            cVar.j(th);
        } catch (Throwable th2) {
            AbstractC0077y.j(new C0068o("Exception in resume onCancellation handler for " + this, th2), this.f817h);
        }
    }

    public final void l(K1.s sVar, Throwable th) throws IllegalAccessException, InvocationTargetException {
        p035n1.i iVar = this.f817h;
        int i2 = f813i.get(this) & 536870911;
        if (i2 == 536870911) {
            throw new IllegalStateException("The index for Segment.onCancellation(..) is broken");
        }
        try {
            sVar.g(i2, iVar);
        } catch (Throwable th2) {
            AbstractC0077y.j(new C0068o("Exception in invokeOnCancellation handler for " + this, th2), iVar);
        }
    }

    public final void m() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f815k;
        F f = (F) atomicReferenceFieldUpdater.get(this);
        if (f == null) {
            return;
        }
        f.a();
        atomicReferenceFieldUpdater.set(this, i0.f822d);
    }

    public final void n(int i2) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i3;
        do {
            atomicIntegerFieldUpdater = f813i;
            i3 = atomicIntegerFieldUpdater.get(this);
            int i4 = i3 >> 29;
            if (i4 != 0) {
                if (i4 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                boolean z2 = i2 == 4;
                p035n1.d dVar = this.f816g;
                if (z2 || !(dVar instanceof K1.g) || AbstractC0077y.n(i2) != AbstractC0077y.n(this.f)) {
                    AbstractC0077y.q(this, dVar, z2);
                    return;
                }
                AbstractC0071s abstractC0071s = ((K1.g) dVar).f1312g;
                p035n1.i iVarW = ((K1.g) dVar).f1313h.w();
                if (abstractC0071s.g()) {
                    abstractC0071s.f(iVarW, this);
                    return;
                }
                M mA = o0.a();
                if (mA.w()) {
                    mA.q(this);
                    return;
                }
                mA.u(true);
                try {
                    AbstractC0077y.q(this, dVar, true);
                    do {
                    } while (mA.y());
                } catch (Throwable th) {
                    try {
                        g(th, null);
                    } finally {
                        mA.h(true);
                    }
                }
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i3, 1073741824 + (536870911 & i3)));
    }

    public Throwable o(e0 e0Var) {
        return e0Var.i();
    }

    public final Object p() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        int i2;
        boolean zX = x();
        do {
            atomicIntegerFieldUpdater = f813i;
            i2 = atomicIntegerFieldUpdater.get(this);
            int i3 = i2 >> 29;
            if (i3 != 0) {
                if (i3 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                if (zX) {
                    C();
                }
                Object obj = f814j.get(this);
                if (obj instanceof C0066m) {
                    throw ((C0066m) obj).f830a;
                }
                if (AbstractC0077y.n(this.f)) {
                    V v2 = (V) this.f817h.k(C0072t.f843e);
                    if (v2 != null && !v2.b()) {
                        CancellationException cancellationExceptionI = v2.i();
                        b(obj, cancellationExceptionI);
                        throw cancellationExceptionI;
                    }
                }
                return f(obj);
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, i2, 536870912 + (536870911 & i2)));
        if (((F) f815k.get(this)) == null) {
            s();
        }
        if (zX) {
            C();
        }
        return o1.a.f4158d;
    }

    @Override // p1.d
    public final p1.d q() {
        p035n1.d dVar = this.f816g;
        if (dVar instanceof p1.d) {
            return (p1.d) dVar;
        }
        return null;
    }

    public final void r() {
        F fS = s();
        if (fS == null || (f814j.get(this) instanceof j0)) {
            return;
        }
        fS.a();
        f815k.set(this, i0.f822d);
    }

    public final F s() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        V v2 = (V) this.f817h.k(C0072t.f843e);
        if (v2 == null) {
            return null;
        }
        F fK = AbstractC0077y.k(v2, true, new C0061h(this), 2);
        do {
            atomicReferenceFieldUpdater = f815k;
            if (atomicReferenceFieldUpdater.compareAndSet(this, null, fK)) {
                break;
            }
        } while (atomicReferenceFieldUpdater.get(this) == null);
        return fK;
    }

    public final void t(v1.c cVar) {
        v(cVar instanceof G ? (G) cVar : new G(1, cVar));
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(B());
        sb.append('(');
        sb.append(AbstractC0077y.s(this.f816g));
        sb.append("){");
        Object obj = f814j.get(this);
        if (obj instanceof j0) {
            str = "Active";
        } else {
            str = obj instanceof C0060g ? "Cancelled" : "Completed";
        }
        sb.append(str);
        sb.append("}@");
        sb.append(AbstractC0077y.g(this));
        return sb.toString();
    }

    @Override // F1.InterfaceC0058e
    public final K1.u u(Object obj, v1.c cVar) {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f814j;
            Object obj2 = atomicReferenceFieldUpdater.get(this);
            boolean z2 = obj2 instanceof j0;
            K1.u uVar = AbstractC0077y.f845a;
            if (!z2) {
                boolean z3 = obj2 instanceof C0065l;
                return null;
            }
            Object objF = F((j0) obj2, obj, this.f, cVar);
            do {
                if (atomicReferenceFieldUpdater.compareAndSet(this, obj2, objF)) {
                    if (x()) {
                        return uVar;
                    }
                    m();
                    return uVar;
                }
            } while (atomicReferenceFieldUpdater.get(this) == obj2);
        }
    }

    public final void v(j0 j0Var) throws IllegalAccessException, InvocationTargetException {
        while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f814j;
            Object obj = atomicReferenceFieldUpdater.get(this);
            if (obj instanceof C0055b) {
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, j0Var)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            if (obj instanceof G ? true : obj instanceof K1.s) {
                y(j0Var, obj);
                throw null;
            }
            if (obj instanceof C0066m) {
                C0066m c0066m = (C0066m) obj;
                c0066m.getClass();
                if (!C0066m.f829b.compareAndSet(c0066m, 0, 1)) {
                    y(j0Var, obj);
                    throw null;
                }
                if (obj instanceof C0060g) {
                    if (!(obj instanceof C0066m)) {
                        c0066m = null;
                    }
                    Throwable th = c0066m != null ? c0066m.f830a : null;
                    if (j0Var instanceof G) {
                        j((G) j0Var, th);
                        return;
                    } else {
                        w1.i.c(j0Var, "null cannot be cast to non-null type kotlinx.coroutines.internal.Segment<*>");
                        l((K1.s) j0Var, th);
                        return;
                    }
                }
                return;
            }
            if (!(obj instanceof C0065l)) {
                if (j0Var instanceof K1.s) {
                    return;
                }
                w1.i.c(j0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
                C0065l c0065l = new C0065l(obj, (G) j0Var, (v1.c) null, (CancellationException) null, 28);
                while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0065l)) {
                    if (atomicReferenceFieldUpdater.get(this) != obj) {
                    }
                }
                return;
            }
            C0065l c0065l2 = (C0065l) obj;
            if (c0065l2.f825b != null) {
                y(j0Var, obj);
                throw null;
            }
            if (j0Var instanceof K1.s) {
                return;
            }
            w1.i.c(j0Var, "null cannot be cast to non-null type kotlinx.coroutines.CancelHandler");
            G g2 = (G) j0Var;
            Throwable th2 = c0065l2.f828e;
            if (th2 != null) {
                j(g2, th2);
                return;
            }
            C0065l c0065lA = C0065l.a(c0065l2, g2, null, 29);
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, c0065lA)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                }
            }
            return;
        }
    }

    @Override // p035n1.d
    public final p035n1.i w() {
        return this.f817h;
    }

    public final boolean x() {
        if (this.f == 2) {
            p035n1.d dVar = this.f816g;
            w1.i.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            if (K1.g.f1311k.get((K1.g) dVar) != null) {
                return true;
            }
        }
        return false;
    }

    @Override // F1.InterfaceC0058e
    public final void z(Object obj) {
        n(this.f);
    }
}
