package F1;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import p033n.AbstractC0274s;
import p033n.AbstractC0278w;

/* JADX INFO: renamed from: F1.y, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0077y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final K1.u f845a = new K1.u("RESUME_TOKEN", 0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final K1.u f846b = new K1.u("REMOVED_TASK", 0);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final K1.u f847c = new K1.u("CLOSED_EMPTY", 0);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final K1.u f848d = new K1.u("COMPLETING_ALREADY", 0);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final K1.u f849e = new K1.u("COMPLETING_WAITING_CHILDREN", 0);
    public static final K1.u f = new K1.u("COMPLETING_RETRY", 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final K1.u f850g = new K1.u("TOO_LATE_TO_CANCEL", 0);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final K1.u f851h = new K1.u("SEALED", 0);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final H f852i = new H(false);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final H f853j = new H(true);

    public static final K1.d a(p035n1.i iVar) {
        if (iVar.k(C0072t.f843e) == null) {
            iVar = iVar.t(new Y(null));
        }
        return new K1.d(iVar);
    }

    public static final void b(K1.d dVar, CancellationException cancellationException) {
        V v2 = (V) dVar.f1308d.k(C0072t.f843e);
        if (v2 != null) {
            v2.a(cancellationException);
        } else {
            throw new IllegalStateException(("Scope cannot be cancelled because it does not have a job: " + dVar).toString());
        }
    }

    public static final Object c(v1.e eVar, p035n1.d dVar) {
        K1.r rVar = new K1.r(dVar, dVar.w());
        return p004b0.c.Q(rVar, rVar, eVar);
    }

    public static final Object d(long j2, p1.c cVar) {
        p025j1.l lVar = p025j1.l.f3281a;
        if (j2 <= 0) {
            return lVar;
        }
        C0059f c0059f = new C0059f(1, AbstractC0278w.k(cVar));
        c0059f.r();
        if (j2 < Long.MAX_VALUE) {
            p035n1.g gVarK = c0059f.f817h.k(p035n1.e.f4095d);
            B b2 = gVarK instanceof B ? (B) gVarK : null;
            if (b2 == null) {
                b2 = A.f769a;
            }
            b2.e(j2, c0059f);
        }
        Object objP = c0059f.p();
        return objP == o1.a.f4158d ? objP : lVar;
    }

    public static final void e(p035n1.i iVar) {
        V v2 = (V) iVar.k(C0072t.f843e);
        if (v2 != null && !v2.b()) {
            throw v2.i();
        }
    }

    public static final p035n1.i f(p035n1.i iVar, p035n1.i iVar2, boolean z2) {
        Boolean bool = Boolean.FALSE;
        C0069p c0069p = C0069p.f834g;
        boolean zBooleanValue = ((Boolean) iVar.s(bool, c0069p)).booleanValue();
        boolean zBooleanValue2 = ((Boolean) iVar2.s(bool, c0069p)).booleanValue();
        if (!zBooleanValue && !zBooleanValue2) {
            return iVar.t(iVar2);
        }
        p035n1.j jVar = p035n1.j.f4096d;
        p035n1.i iVar3 = (p035n1.i) iVar.s(jVar, new C0069p(2, 2));
        Object objS = iVar2;
        if (zBooleanValue2) {
            objS = iVar2.s(jVar, C0069p.f);
        }
        return iVar3.t((p035n1.i) objS);
    }

    public static final String g(Object obj) {
        return Integer.toHexString(System.identityHashCode(obj));
    }

    public static final V h(p035n1.i iVar) {
        V v2 = (V) iVar.k(C0072t.f843e);
        if (v2 != null) {
            return v2;
        }
        throw new IllegalStateException(("Current context doesn't contain Job in it: " + iVar).toString());
    }

    public static final C0059f i(p035n1.d dVar) {
        C0059f c0059f;
        C0059f c0059f2;
        if (!(dVar instanceof K1.g)) {
            return new C0059f(1, dVar);
        }
        K1.g gVar = (K1.g) dVar;
        loop0: while (true) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K1.g.f1311k;
            Object obj = atomicReferenceFieldUpdater.get(gVar);
            K1.u uVar = K1.a.f1303d;
            c0059f = null;
            if (obj == null) {
                atomicReferenceFieldUpdater.set(gVar, uVar);
                c0059f2 = null;
                break;
            }
            if (obj instanceof C0059f) {
                do {
                    if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, uVar)) {
                        c0059f2 = (C0059f) obj;
                        break loop0;
                    }
                } while (atomicReferenceFieldUpdater.get(gVar) == obj);
            } else if (obj != uVar && !(obj instanceof Throwable)) {
                throw new IllegalStateException(("Inconsistent state " + obj).toString());
            }
        }
        if (c0059f2 != null) {
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2 = C0059f.f814j;
            Object obj2 = atomicReferenceFieldUpdater2.get(c0059f2);
            if (!(obj2 instanceof C0065l) || ((C0065l) obj2).f827d == null) {
                C0059f.f813i.set(c0059f2, 536870911);
                atomicReferenceFieldUpdater2.set(c0059f2, C0055b.f796d);
                c0059f = c0059f2;
            } else {
                c0059f2.m();
            }
            if (c0059f != null) {
                return c0059f;
            }
        }
        return new C0059f(2, dVar);
    }

    public static final void j(Throwable th, p035n1.i iVar) throws IllegalAccessException, InvocationTargetException {
        try {
            InterfaceC0073u interfaceC0073u = (InterfaceC0073u) iVar.k(C0072t.f842d);
            if (interfaceC0073u != null) {
                interfaceC0073u.m(th, iVar);
            } else {
                K1.a.d(th, iVar);
            }
        } catch (Throwable th2) {
            if (th != th2) {
                RuntimeException runtimeException = new RuntimeException("Exception while trying to handle coroutine exception", th2);
                p004b0.c.m(runtimeException, th);
                th = runtimeException;
            }
            K1.a.d(th, iVar);
        }
    }

    public static /* synthetic */ F k(V v2, boolean z2, Z z3, int i2) {
        if ((i2 & 1) != 0) {
            z2 = false;
        }
        return v2.c(z2, (i2 & 2) != 0, z3);
    }

    public static final boolean l(InterfaceC0075w interfaceC0075w) {
        V v2 = (V) interfaceC0075w.y().k(C0072t.f843e);
        if (v2 != null) {
            return v2.b();
        }
        return true;
    }

    public static final boolean m(p035n1.i iVar) {
        V v2 = (V) iVar.k(C0072t.f843e);
        if (v2 != null) {
            return v2.b();
        }
        return true;
    }

    public static final boolean n(int i2) {
        return i2 == 1 || i2 == 2;
    }

    public static l0 o(InterfaceC0075w interfaceC0075w, p035n1.a aVar, int i2, v1.e eVar, int i3) {
        p035n1.i iVar = aVar;
        if ((i3 & 1) != 0) {
            iVar = p035n1.j.f4096d;
        }
        if ((i3 & 2) != 0) {
            i2 = 1;
        }
        p035n1.i iVarF = f(interfaceC0075w.y(), iVar, true);
        M1.d dVar = E.f771a;
        if (iVarF != dVar && iVarF.k(p035n1.e.f4095d) == null) {
            iVarF = iVarF.t(dVar);
        }
        if (i2 == 0) {
            throw null;
        }
        l0 f0Var = i2 == 2 ? new f0(iVarF, eVar) : new l0(iVarF, true);
        f0Var.g0(i2, f0Var, eVar);
        return f0Var;
    }

    public static final Object p(Object obj) {
        return obj instanceof C0066m ? p000a.a.k(((C0066m) obj).f830a) : obj;
    }

    public static final void q(C0059f c0059f, p035n1.d dVar, boolean z2) {
        Object obj = C0059f.f814j.get(c0059f);
        Throwable thD = c0059f.d(obj);
        Object objK = thD != null ? p000a.a.k(thD) : c0059f.f(obj);
        if (!z2) {
            dVar.e(objK);
            return;
        }
        w1.i.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTaskKt.resume>");
        K1.g gVar = (K1.g) dVar;
        p1.c cVar = gVar.f1313h;
        p035n1.i iVarW = cVar.w();
        Object objM = K1.a.m(iVarW, gVar.f1315j);
        r0 r0VarU = objM != K1.a.f ? u(cVar, iVarW, objM) : null;
        try {
            cVar.e(objK);
        } finally {
            if (r0VarU == null || r0VarU.h0()) {
                K1.a.g(iVarW, objM);
            }
        }
    }

    public static final Object r(G1.d dVar, v1.e eVar) throws Throwable {
        M mA;
        p035n1.i iVarF;
        Thread threadCurrentThread = Thread.currentThread();
        p035n1.e eVar2 = p035n1.e.f4095d;
        p035n1.f fVar = (p035n1.f) dVar.k(eVar2);
        p035n1.j jVar = p035n1.j.f4096d;
        if (fVar == null) {
            mA = o0.a();
            iVarF = f(jVar, AbstractC0274s.k(dVar, mA), true);
            M1.d dVar2 = E.f771a;
            if (iVarF != dVar2 && iVarF.k(eVar2) == null) {
                iVarF = iVarF.t(dVar2);
            }
        } else {
            if (fVar instanceof M) {
            }
            mA = (M) o0.f833a.get();
            iVarF = f(jVar, dVar, true);
            M1.d dVar3 = E.f771a;
            if (iVarF != dVar3 && iVarF.k(eVar2) == null) {
                iVarF = iVarF.t(dVar3);
            }
        }
        C0056c c0056c = new C0056c(iVarF, threadCurrentThread, mA);
        c0056c.g0(1, c0056c, eVar);
        M m2 = c0056c.f802h;
        if (m2 != null) {
            int i2 = M.f783i;
            m2.u(false);
        }
        while (!Thread.interrupted()) {
            try {
                long jX = m2 != null ? m2.x() : Long.MAX_VALUE;
                if (!(c0056c.Q() instanceof Q)) {
                    if (m2 != null) {
                        int i3 = M.f783i;
                        m2.h(false);
                    }
                    Object objT = t(c0056c.Q());
                    C0066m c0066m = objT instanceof C0066m ? (C0066m) objT : null;
                    if (c0066m == null) {
                        return objT;
                    }
                    throw c0066m.f830a;
                }
                LockSupport.parkNanos(c0056c, jX);
            } catch (Throwable th) {
                if (m2 != null) {
                    int i4 = M.f783i;
                    m2.h(false);
                }
                throw th;
            }
        }
        InterruptedException interruptedException = new InterruptedException();
        c0056c.E(interruptedException);
        throw interruptedException;
    }

    public static final String s(p035n1.d dVar) {
        Object objK;
        if (dVar instanceof K1.g) {
            return dVar.toString();
        }
        try {
            objK = dVar + '@' + g(dVar);
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        if (p025j1.i.a(objK) != null) {
            objK = dVar.getClass().getName() + '@' + g(dVar);
        }
        return (String) objK;
    }

    public static final Object t(Object obj) {
        Q q2;
        S s2 = obj instanceof S ? (S) obj : null;
        return (s2 == null || (q2 = s2.f788a) == null) ? obj : q2;
    }

    public static final r0 u(p035n1.d dVar, p035n1.i iVar, Object obj) {
        r0 r0Var = null;
        if (!(dVar instanceof p1.d)) {
            return null;
        }
        if (iVar.k(s0.f841d) != null) {
            p1.d dVarQ = (p1.d) dVar;
            while (!(dVarQ instanceof C) && (dVarQ = dVarQ.q()) != null) {
                if (dVarQ instanceof r0) {
                    r0Var = (r0) dVarQ;
                    break;
                }
            }
            if (r0Var != null) {
                r0Var.i0(iVar, obj);
            }
        }
        return r0Var;
    }

    public static final Object v(p035n1.i iVar, v1.e eVar, p1.c cVar) throws Throwable {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        p035n1.i iVarW = cVar.w();
        p035n1.i iVarT = !((Boolean) iVar.s(Boolean.FALSE, C0069p.f834g)).booleanValue() ? iVarW.t(iVar) : f(iVarW, iVar, false);
        e(iVarT);
        if (iVarT == iVarW) {
            K1.r rVar = new K1.r(cVar, iVarT);
            return p004b0.c.Q(rVar, rVar, eVar);
        }
        p035n1.e eVar2 = p035n1.e.f4095d;
        if (w1.i.a(iVarT.k(eVar2), iVarW.k(eVar2))) {
            r0 r0Var = new r0(iVarT, cVar);
            p035n1.i iVar2 = r0Var.f;
            Object objM = K1.a.m(iVar2, null);
            try {
                return p004b0.c.Q(r0Var, r0Var, eVar);
            } finally {
                K1.a.g(iVar2, objM);
            }
        }
        C c2 = new C(cVar, iVarT);
        p000a.a.Q(eVar, c2, c2);
        do {
            atomicIntegerFieldUpdater = C.f770h;
            int i2 = atomicIntegerFieldUpdater.get(c2);
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new IllegalStateException("Already suspended");
                }
                Object objT = t(c2.Q());
                if (objT instanceof C0066m) {
                    throw ((C0066m) objT).f830a;
                }
                return objT;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(c2, 0, 1));
        return o1.a.f4158d;
    }
}
