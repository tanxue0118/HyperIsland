package F1;

import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p033n.AbstractC0274s;
import p033n.AbstractC0278w;

/* JADX INFO: loaded from: classes.dex */
public class e0 implements V, k0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f811d = AtomicReferenceFieldUpdater.newUpdater(e0.class, Object.class, "_state");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f812e = AtomicReferenceFieldUpdater.newUpdater(e0.class, Object.class, "_parentHandle");
    private volatile Object _parentHandle;
    private volatile Object _state;

    public e0(boolean z2) {
        this._state = z2 ? AbstractC0077y.f853j : AbstractC0077y.f852i;
    }

    public static C0063j W(K1.j jVar) {
        while (jVar.n()) {
            K1.j jVarH = jVar.h();
            if (jVarH == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K1.j.f1322e;
                Object obj = atomicReferenceFieldUpdater.get(jVar);
                while (true) {
                    jVar = (K1.j) obj;
                    if (!jVar.n()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(jVar);
                }
            } else {
                jVar = jVarH;
            }
        }
        while (true) {
            jVar = jVar.m();
            if (!jVar.n()) {
                if (jVar instanceof C0063j) {
                    return (C0063j) jVar;
                }
                if (jVar instanceof g0) {
                    return null;
                }
            }
        }
    }

    public static String c0(Object obj) {
        if (!(obj instanceof c0)) {
            if (obj instanceof Q) {
                return ((Q) obj).b() ? "Active" : "New";
            }
            return obj instanceof C0066m ? "Cancelled" : "Completed";
        }
        c0 c0Var = (c0) obj;
        if (c0Var.e()) {
            return "Cancelling";
        }
        return c0Var.f() ? "Completing" : "Active";
    }

    public final boolean B(Q q2, g0 g0Var, Z z2) {
        char c2;
        d0 d0Var = new d0(z2, this, q2);
        do {
            K1.j jVarH = g0Var.h();
            if (jVarH == null) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K1.j.f1322e;
                Object obj = atomicReferenceFieldUpdater.get(g0Var);
                while (true) {
                    jVarH = (K1.j) obj;
                    if (!jVarH.n()) {
                        break;
                    }
                    obj = atomicReferenceFieldUpdater.get(jVarH);
                }
            }
            K1.j.f1322e.lazySet(z2, jVarH);
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = K1.j.f1321d;
            atomicReferenceFieldUpdater2.lazySet(z2, g0Var);
            d0Var.f808c = g0Var;
            while (true) {
                if (atomicReferenceFieldUpdater2.compareAndSet(jVarH, g0Var, d0Var)) {
                    if (d0Var.a(jVarH) != null) {
                        c2 = 2;
                        break;
                    }
                    c2 = 1;
                    break;
                }
                if (atomicReferenceFieldUpdater2.get(jVarH) != g0Var) {
                    c2 = 0;
                    break;
                }
            }
            if (c2 == 1) {
                return true;
            }
        } while (c2 != 2);
        return false;
    }

    public void C(Object obj) {
    }

    public void D(Object obj) {
        C(obj);
    }

    public final boolean E(Object obj) throws IllegalAccessException, InvocationTargetException {
        K1.u uVar;
        Object objD0 = AbstractC0077y.f848d;
        if (O()) {
            do {
                Object objQ = Q();
                if (!(objQ instanceof Q) || ((objQ instanceof c0) && ((c0) objQ).f())) {
                    objD0 = AbstractC0077y.f848d;
                    break;
                }
                objD0 = d0(objQ, new C0066m(K(obj), false));
            } while (objD0 == AbstractC0077y.f);
            if (objD0 == AbstractC0077y.f849e) {
                return true;
            }
        }
        if (objD0 == AbstractC0077y.f848d) {
            Throwable thK = null;
            loop1: while (true) {
                Object objQ2 = Q();
                if (objQ2 instanceof c0) {
                    synchronized (objQ2) {
                        try {
                            c0 c0Var = (c0) objQ2;
                            c0Var.getClass();
                            if (c0.f804g.get(c0Var) == AbstractC0077y.f851h) {
                                uVar = AbstractC0077y.f850g;
                            } else {
                                boolean zE = ((c0) objQ2).e();
                                if (thK == null) {
                                    thK = K(obj);
                                }
                                ((c0) objQ2).a(thK);
                                Throwable thD = zE ? null : ((c0) objQ2).d();
                                if (thD != null) {
                                    X(((c0) objQ2).f805d, thD);
                                }
                                uVar = AbstractC0077y.f848d;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } else if (objQ2 instanceof Q) {
                    if (thK == null) {
                        thK = K(obj);
                    }
                    Q q2 = (Q) objQ2;
                    if (q2.b()) {
                        g0 g0VarP = P(q2);
                        if (g0VarP == null) {
                            continue;
                        } else {
                            c0 c0Var2 = new c0(g0VarP, thK);
                            while (true) {
                                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f811d;
                                if (atomicReferenceFieldUpdater.compareAndSet(this, q2, c0Var2)) {
                                    X(g0VarP, thK);
                                    uVar = AbstractC0077y.f848d;
                                } else if (atomicReferenceFieldUpdater.get(this) != q2) {
                                }
                            }
                        }
                    } else {
                        Object objD1 = d0(objQ2, new C0066m(thK, false));
                        if (objD1 == AbstractC0077y.f848d) {
                            throw new IllegalStateException(("Cannot happen in " + objQ2).toString());
                        }
                        if (objD1 != AbstractC0077y.f) {
                            objD0 = objD1;
                            break;
                        }
                    }
                } else {
                    uVar = AbstractC0077y.f850g;
                }
                objD0 = uVar;
                break;
            }
        }
        if (objD0 != AbstractC0077y.f848d && objD0 != AbstractC0077y.f849e) {
            if (objD0 == AbstractC0077y.f850g) {
                return false;
            }
            C(objD0);
        }
        return true;
    }

    public void F(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        E(cancellationException);
    }

    public final boolean G(Throwable th) {
        if (U()) {
            return true;
        }
        boolean z2 = th instanceof CancellationException;
        InterfaceC0062i interfaceC0062i = (InterfaceC0062i) f812e.get(this);
        if (interfaceC0062i == null || interfaceC0062i == i0.f822d) {
            return z2;
        }
        return interfaceC0062i.e(th) || z2;
    }

    public String H() {
        return "Job was cancelled";
    }

    public boolean I(Throwable th) {
        if (th instanceof CancellationException) {
            return true;
        }
        return E(th) && N();
    }

    public final void J(Q q2, Object obj) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f812e;
        InterfaceC0062i interfaceC0062i = (InterfaceC0062i) atomicReferenceFieldUpdater.get(this);
        if (interfaceC0062i != null) {
            interfaceC0062i.a();
            atomicReferenceFieldUpdater.set(this, i0.f822d);
        }
        C0068o c0068o = null;
        C0066m c0066m = obj instanceof C0066m ? (C0066m) obj : null;
        Throwable th = c0066m != null ? c0066m.f830a : null;
        if (q2 instanceof Z) {
            try {
                ((Z) q2).p(th);
                return;
            } catch (Throwable th2) {
                S(new C0068o("Exception in completion handler " + q2 + " for " + this, th2));
                return;
            }
        }
        g0 g0VarC = q2.c();
        if (g0VarC != null) {
            Object objL = g0VarC.l();
            w1.i.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
            for (K1.j jVarM = (K1.j) objL; !jVarM.equals(g0VarC); jVarM = jVarM.m()) {
                if (jVarM instanceof Z) {
                    Z z2 = (Z) jVarM;
                    try {
                        z2.p(th);
                    } catch (Throwable th3) {
                        if (c0068o != null) {
                            p004b0.c.m(c0068o, th3);
                        } else {
                            c0068o = new C0068o("Exception in completion handler " + z2 + " for " + this, th3);
                        }
                    }
                }
            }
            if (c0068o != null) {
                S(c0068o);
            }
        }
    }

    public final Throwable K(Object obj) {
        Throwable thD;
        if (obj instanceof Throwable) {
            return (Throwable) obj;
        }
        e0 e0Var = (e0) ((k0) obj);
        Object objQ = e0Var.Q();
        if (objQ instanceof c0) {
            thD = ((c0) objQ).d();
        } else if (objQ instanceof C0066m) {
            thD = ((C0066m) objQ).f830a;
        } else {
            if (objQ instanceof Q) {
                throw new IllegalStateException(("Cannot be cancelling child in this state: " + objQ).toString());
            }
            thD = null;
        }
        CancellationException w2 = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (w2 == null) {
            w2 = new W("Parent job is ".concat(c0(objQ)), thD, e0Var);
        }
        return w2;
    }

    public final Object L(c0 c0Var, Object obj) throws IllegalAccessException, InvocationTargetException {
        Throwable thM;
        C0066m c0066m = obj instanceof C0066m ? (C0066m) obj : null;
        Throwable th = c0066m != null ? c0066m.f830a : null;
        synchronized (c0Var) {
            c0Var.e();
            ArrayList<Throwable> arrayListG = c0Var.g(th);
            thM = M(c0Var, arrayListG);
            if (thM != null && arrayListG.size() > 1) {
                Set setNewSetFromMap = Collections.newSetFromMap(new IdentityHashMap(arrayListG.size()));
                for (Throwable th2 : arrayListG) {
                    if (th2 != thM && th2 != thM && !(th2 instanceof CancellationException) && setNewSetFromMap.add(th2)) {
                        p004b0.c.m(thM, th2);
                    }
                }
            }
        }
        if (thM != null && thM != th) {
            obj = new C0066m(thM, false);
        }
        if (thM != null && (G(thM) || R(thM))) {
            w1.i.c(obj, "null cannot be cast to non-null type kotlinx.coroutines.CompletedExceptionally");
            C0066m.f829b.compareAndSet((C0066m) obj, 0, 1);
        }
        Y(obj);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f811d;
        Object s2 = obj instanceof Q ? new S((Q) obj) : obj;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, c0Var, s2) && atomicReferenceFieldUpdater.get(this) == c0Var) {
        }
        J(c0Var, obj);
        return obj;
    }

    public final Throwable M(c0 c0Var, ArrayList arrayList) {
        Object next;
        Object obj = null;
        if (arrayList.isEmpty()) {
            if (c0Var.e()) {
                return new W(H(), null, this);
            }
            return null;
        }
        Iterator it = arrayList.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (((Throwable) next) instanceof CancellationException);
        Throwable th = (Throwable) next;
        if (th != null) {
            return th;
        }
        Throwable th2 = (Throwable) arrayList.get(0);
        if (th2 instanceof p0) {
            for (Object obj2 : arrayList) {
                Throwable th3 = (Throwable) obj2;
                if (th3 != th2 && (th3 instanceof p0)) {
                    obj = obj2;
                    break;
                }
            }
            Throwable th4 = (Throwable) obj;
            if (th4 != null) {
                return th4;
            }
        }
        return th2;
    }

    public boolean N() {
        return true;
    }

    public boolean O() {
        return this instanceof C0064k;
    }

    public final g0 P(Q q2) {
        g0 g0VarC = q2.c();
        if (g0VarC != null) {
            return g0VarC;
        }
        if (q2 instanceof H) {
            return new g0();
        }
        if (q2 instanceof Z) {
            a0((Z) q2);
            return null;
        }
        throw new IllegalStateException(("State should have list: " + q2).toString());
    }

    public final Object Q() {
        while (true) {
            Object obj = f811d.get(this);
            if (!(obj instanceof K1.o)) {
                return obj;
            }
            ((K1.o) obj).a(this);
        }
    }

    public boolean R(Throwable th) {
        return false;
    }

    public void S(C0068o c0068o) {
        throw c0068o;
    }

    public final void T(V v2) {
        i0 i0Var = i0.f822d;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f812e;
        if (v2 == null) {
            atomicReferenceFieldUpdater.set(this, i0Var);
            return;
        }
        v2.n();
        InterfaceC0062i interfaceC0062iV = v2.v(this);
        atomicReferenceFieldUpdater.set(this, interfaceC0062iV);
        if (Q() instanceof Q) {
            return;
        }
        interfaceC0062iV.a();
        atomicReferenceFieldUpdater.set(this, i0Var);
    }

    public boolean U() {
        return this instanceof C0056c;
    }

    public final Object V(Object obj) throws IllegalAccessException, InvocationTargetException {
        Object objD0;
        do {
            objD0 = d0(Q(), obj);
            if (objD0 == AbstractC0077y.f848d) {
                String str = "Job " + this + " is already complete or completing, but is being completed with " + obj;
                C0066m c0066m = obj instanceof C0066m ? (C0066m) obj : null;
                throw new IllegalStateException(str, c0066m != null ? c0066m.f830a : null);
            }
        } while (objD0 == AbstractC0077y.f);
        return objD0;
    }

    public final void X(g0 g0Var, Throwable th) throws IllegalAccessException, InvocationTargetException {
        Object objL = g0Var.l();
        w1.i.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
        C0068o c0068o = null;
        for (K1.j jVarM = (K1.j) objL; !jVarM.equals(g0Var); jVarM = jVarM.m()) {
            if (jVarM instanceof X) {
                Z z2 = (Z) jVarM;
                try {
                    z2.p(th);
                } catch (Throwable th2) {
                    if (c0068o != null) {
                        p004b0.c.m(c0068o, th2);
                    } else {
                        c0068o = new C0068o("Exception in completion handler " + z2 + " for " + this, th2);
                    }
                }
            }
        }
        if (c0068o != null) {
            S(c0068o);
        }
        G(th);
    }

    public void Y(Object obj) {
    }

    public void Z() {
    }

    @Override // F1.V
    public void a(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        if (cancellationException == null) {
            cancellationException = new W(H(), null, this);
        }
        F(cancellationException);
    }

    public final void a0(Z z2) {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        g0 g0Var = new g0();
        z2.getClass();
        K1.j.f1322e.lazySet(g0Var, z2);
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = K1.j.f1321d;
        atomicReferenceFieldUpdater2.lazySet(g0Var, z2);
        loop0: while (z2.l() == z2) {
            do {
                if (atomicReferenceFieldUpdater2.compareAndSet(z2, z2, g0Var)) {
                    g0Var.k(z2);
                    break loop0;
                }
            } while (atomicReferenceFieldUpdater2.get(z2) == z2);
        }
        K1.j jVarM = z2.m();
        do {
            atomicReferenceFieldUpdater = f811d;
            if (atomicReferenceFieldUpdater.compareAndSet(this, z2, jVarM)) {
                return;
            }
        } while (atomicReferenceFieldUpdater.get(this) == z2);
    }

    @Override // F1.V
    public boolean b() {
        Object objQ = Q();
        return (objQ instanceof Q) && ((Q) objQ).b();
    }

    public final int b0(Object obj) {
        boolean z2 = obj instanceof H;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = f811d;
        if (z2) {
            if (((H) obj).f775d) {
                return 0;
            }
            H h2 = AbstractC0077y.f853j;
            while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, h2)) {
                if (atomicReferenceFieldUpdater.get(this) != obj) {
                    return -1;
                }
            }
            Z();
            return 1;
        }
        if (!(obj instanceof P)) {
            return 0;
        }
        g0 g0Var = ((P) obj).f787d;
        while (!atomicReferenceFieldUpdater.compareAndSet(this, obj, g0Var)) {
            if (atomicReferenceFieldUpdater.get(this) != obj) {
                return -1;
            }
        }
        Z();
        return 1;
    }

    /* JADX WARN: Code duplicated, block: B:108:0x0028 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:73:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:75:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:97:0x00b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x00c7 A[SYNTHETIC] */
    @Override // F1.V
    public final F c(boolean z2, boolean z3, v1.c cVar) {
        Z u2;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        Throwable thD;
        if (z2) {
            u2 = cVar instanceof X ? (X) cVar : null;
            if (u2 == null) {
                u2 = new T(cVar);
            }
        } else {
            u2 = cVar instanceof Z ? (Z) cVar : null;
            if (u2 == null) {
                u2 = new U(0, cVar);
            }
        }
        u2.f794g = this;
        while (true) {
            Object objQ = Q();
            if (objQ instanceof H) {
                H h2 = (H) objQ;
                if (h2.f775d) {
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f811d;
                    while (!atomicReferenceFieldUpdater2.compareAndSet(this, objQ, u2)) {
                        if (atomicReferenceFieldUpdater2.get(this) != objQ) {
                        }
                    }
                    return u2;
                }
                g0 g0Var = new g0();
                Object p2 = h2.f775d ? g0Var : new P(g0Var);
                do {
                    atomicReferenceFieldUpdater = f811d;
                    if (atomicReferenceFieldUpdater.compareAndSet(this, h2, p2)) {
                        break;
                    }
                } while (atomicReferenceFieldUpdater.get(this) == h2);
            } else {
                if (!(objQ instanceof Q)) {
                    if (z3) {
                        C0066m c0066m = objQ instanceof C0066m ? (C0066m) objQ : null;
                        cVar.j(c0066m != null ? c0066m.f830a : null);
                    }
                    return i0.f822d;
                }
                g0 g0VarC = ((Q) objQ).c();
                if (g0VarC == null) {
                    w1.i.c(objQ, "null cannot be cast to non-null type kotlinx.coroutines.JobNode");
                    a0((Z) objQ);
                } else {
                    F f = i0.f822d;
                    if (z2 && (objQ instanceof c0)) {
                        synchronized (objQ) {
                            try {
                                thD = ((c0) objQ).d();
                                if (thD == null || ((cVar instanceof C0063j) && !((c0) objQ).f())) {
                                    if (B((Q) objQ, g0VarC, u2)) {
                                        if (thD == null) {
                                            return u2;
                                        }
                                        f = u2;
                                    }
                                }
                            } catch (Throwable th) {
                                throw th;
                            }
                        }
                        if (thD != null) {
                            if (z3) {
                                cVar.j(thD);
                            }
                            return f;
                        }
                        if (B((Q) objQ, g0VarC, u2)) {
                            return u2;
                        }
                    } else {
                        thD = null;
                        if (thD != null) {
                            if (z3) {
                                cVar.j(thD);
                            }
                            return f;
                        }
                        if (B((Q) objQ, g0VarC, u2)) {
                            return u2;
                        }
                    }
                }
            }
        }
    }

    public final Object d0(Object obj, Object obj2) throws IllegalAccessException, InvocationTargetException {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        if (!(obj instanceof Q)) {
            return AbstractC0077y.f848d;
        }
        if (((obj instanceof H) || (obj instanceof Z)) && !(obj instanceof C0063j) && !(obj2 instanceof C0066m)) {
            Q q2 = (Q) obj;
            Object s2 = obj2 instanceof Q ? new S((Q) obj2) : obj2;
            do {
                atomicReferenceFieldUpdater = f811d;
                if (atomicReferenceFieldUpdater.compareAndSet(this, q2, s2)) {
                    Y(obj2);
                    J(q2, obj2);
                    return obj2;
                }
            } while (atomicReferenceFieldUpdater.get(this) == q2);
            return AbstractC0077y.f;
        }
        Q q3 = (Q) obj;
        g0 g0VarP = P(q3);
        if (g0VarP == null) {
            return AbstractC0077y.f;
        }
        C0063j c0063jW = null;
        c0 c0Var = q3 instanceof c0 ? (c0) q3 : null;
        if (c0Var == null) {
            c0Var = new c0(g0VarP, null);
        }
        synchronized (c0Var) {
            if (c0Var.f()) {
                return AbstractC0077y.f848d;
            }
            c0.f803e.set(c0Var, 1);
            if (c0Var != q3) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = f811d;
                while (!atomicReferenceFieldUpdater2.compareAndSet(this, q3, c0Var)) {
                    if (atomicReferenceFieldUpdater2.get(this) != q3) {
                        return AbstractC0077y.f;
                    }
                }
            }
            boolean zE = c0Var.e();
            C0066m c0066m = obj2 instanceof C0066m ? (C0066m) obj2 : null;
            if (c0066m != null) {
                c0Var.a(c0066m.f830a);
            }
            Throwable thD = c0Var.d();
            if (zE) {
                thD = null;
            }
            if (thD != null) {
                X(g0VarP, thD);
            }
            C0063j c0063j = q3 instanceof C0063j ? (C0063j) q3 : null;
            if (c0063j == null) {
                g0 g0VarC = q3.c();
                if (g0VarC != null) {
                    c0063jW = W(g0VarC);
                }
            } else {
                c0063jW = c0063j;
            }
            if (c0063jW != null) {
                while (AbstractC0077y.k(c0063jW.f823h, false, new b0(this, c0Var, c0063jW, obj2), 1) == i0.f822d) {
                    c0063jW = W(c0063jW);
                    if (c0063jW == null) {
                    }
                }
                return AbstractC0077y.f849e;
            }
            return L(c0Var, obj2);
        }
    }

    @Override // p035n1.g
    public final p035n1.h getKey() {
        return C0072t.f843e;
    }

    @Override // F1.V
    public final V getParent() {
        InterfaceC0062i interfaceC0062i = (InterfaceC0062i) f812e.get(this);
        if (interfaceC0062i != null) {
            return interfaceC0062i.getParent();
        }
        return null;
    }

    @Override // F1.V
    public final CancellationException i() {
        CancellationException cancellationException;
        Object objQ = Q();
        if (!(objQ instanceof c0)) {
            if (objQ instanceof Q) {
                throw new IllegalStateException(("Job is still new or active: " + this).toString());
            }
            if (!(objQ instanceof C0066m)) {
                return new W(getClass().getSimpleName().concat(" has completed normally"), null, this);
            }
            Throwable th = ((C0066m) objQ).f830a;
            cancellationException = th instanceof CancellationException ? (CancellationException) th : null;
            return cancellationException == null ? new W(H(), th, this) : cancellationException;
        }
        Throwable thD = ((c0) objQ).d();
        if (thD == null) {
            throw new IllegalStateException(("Job is still new or active: " + this).toString());
        }
        String strConcat = getClass().getSimpleName().concat(" is cancelling");
        cancellationException = thD instanceof CancellationException ? (CancellationException) thD : null;
        if (cancellationException != null) {
            return cancellationException;
        }
        if (strConcat == null) {
            strConcat = H();
        }
        return new W(strConcat, thD, this);
    }

    @Override // F1.V
    public final Object j(p1.c cVar) {
        Object objQ;
        p025j1.l lVar;
        do {
            objQ = Q();
            boolean z2 = objQ instanceof Q;
            lVar = p025j1.l.f3281a;
            if (!z2) {
                AbstractC0077y.e(cVar.w());
                return lVar;
            }
        } while (b0(objQ) < 0);
        C0059f c0059f = new C0059f(1, AbstractC0278w.k(cVar));
        c0059f.r();
        c0059f.t(new G(0, c(false, true, new U(2, c0059f))));
        Object objP = c0059f.p();
        o1.a aVar = o1.a.f4158d;
        if (objP != aVar) {
            objP = lVar;
        }
        return objP == aVar ? objP : lVar;
    }

    @Override // p035n1.i
    public final p035n1.g k(p035n1.h hVar) {
        return AbstractC0274s.f(this, hVar);
    }

    @Override // F1.V
    public final F l(v1.c cVar) {
        return c(false, true, cVar);
    }

    @Override // F1.V
    public final boolean n() {
        int iB0;
        do {
            iB0 = b0(Q());
            if (iB0 == 0) {
                return false;
            }
        } while (iB0 != 1);
        return true;
    }

    @Override // p035n1.i
    public final p035n1.i o(p035n1.h hVar) {
        return AbstractC0274s.j(this, hVar);
    }

    @Override // p035n1.i
    public final Object s(Object obj, v1.e eVar) {
        return eVar.g(obj, this);
    }

    @Override // p035n1.i
    public final p035n1.i t(p035n1.i iVar) {
        return AbstractC0274s.k(this, iVar);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(getClass().getSimpleName() + '{' + c0(Q()) + '}');
        sb.append('@');
        sb.append(AbstractC0077y.g(this));
        return sb.toString();
    }

    @Override // F1.V
    public final InterfaceC0062i v(e0 e0Var) {
        return (InterfaceC0062i) AbstractC0077y.k(this, true, new C0063j(e0Var), 2);
    }
}
