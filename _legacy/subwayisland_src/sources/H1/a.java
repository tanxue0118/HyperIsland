package H1;

import F1.AbstractC0077y;
import F1.C0059f;
import F1.t0;
import K1.s;
import K1.t;
import K1.u;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import p033n.AbstractC0278w;

/* JADX INFO: loaded from: classes.dex */
public final class a implements t0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f990d = d.f1017p;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public C0059f f991e;
    public final /* synthetic */ b f;

    public a(b bVar) {
        this.f = bVar;
    }

    @Override // F1.t0
    public final void a(s sVar, int i2) throws IllegalAccessException, InvocationTargetException {
        C0059f c0059f = this.f991e;
        if (c0059f != null) {
            c0059f.a(sVar, i2);
        }
    }

    public final Object b(p1.c cVar) throws Throwable {
        j jVar;
        Boolean bool;
        j jVar2;
        boolean z2 = true;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = b.f996k;
        b bVar = this.f;
        j jVar3 = (j) atomicReferenceFieldUpdater.get(bVar);
        while (true) {
            bVar.getClass();
            if (bVar.t(b.f.get(bVar), true)) {
                this.f990d = d.f1013l;
                Throwable thN = bVar.n();
                if (thN == null) {
                    return Boolean.FALSE;
                }
                int i2 = t.f1335a;
                throw thN;
            }
            long andIncrement = b.f992g.getAndIncrement(bVar);
            long j2 = d.f1004b;
            long j3 = andIncrement / j2;
            int i3 = (int) (andIncrement % j2);
            if (jVar3.f != j3) {
                j jVarM = bVar.m(j3, jVar3);
                if (jVarM == null) {
                    continue;
                } else {
                    jVar = jVarM;
                }
            } else {
                jVar = jVar3;
            }
            Object objC = bVar.C(jVar, i3, andIncrement, null);
            u uVar = d.f1014m;
            if (objC == uVar) {
                throw new IllegalStateException("unreachable");
            }
            u uVar2 = d.f1016o;
            if (objC != uVar2) {
                if (objC != d.f1015n) {
                    jVar.a();
                    this.f990d = objC;
                    return Boolean.TRUE;
                }
                b bVar2 = this.f;
                C0059f c0059fI = AbstractC0077y.i(AbstractC0278w.k(cVar));
                try {
                    this.f991e = c0059fI;
                    s sVar = jVar;
                    Object objC2 = bVar2.C(jVar, i3, andIncrement, this);
                    if (objC2 != uVar) {
                        H0.f fVar = null;
                        p035n1.i iVar = c0059fI.f817h;
                        v1.c cVar2 = bVar2.f1001e;
                        if (objC2 == uVar2) {
                            if (andIncrement < bVar2.q()) {
                                sVar.a();
                            }
                            j jVar4 = (j) b.f996k.get(bVar2);
                            while (true) {
                                if (bVar2.t(b.f.get(bVar2), z2)) {
                                    C0059f c0059f = this.f991e;
                                    w1.i.b(c0059f);
                                    this.f991e = null;
                                    this.f990d = d.f1013l;
                                    Throwable thN2 = bVar.n();
                                    if (thN2 != null) {
                                        c0059f.e(p000a.a.k(thN2));
                                        break;
                                    }
                                    c0059f.e(Boolean.FALSE);
                                    break;
                                }
                                long andIncrement2 = b.f992g.getAndIncrement(bVar2);
                                long j4 = d.f1004b;
                                long j5 = andIncrement2 / j4;
                                int i4 = (int) (andIncrement2 % j4);
                                if (jVar4.f != j5) {
                                    j jVarM2 = bVar2.m(j5, jVar4);
                                    if (jVarM2 != null) {
                                        jVar2 = jVarM2;
                                    }
                                } else {
                                    jVar2 = jVar4;
                                }
                                v1.c cVar3 = cVar2;
                                Object objC3 = bVar2.C(jVar2, i4, andIncrement2, this);
                                if (objC3 == d.f1014m) {
                                    a(jVar2, i4);
                                    break;
                                }
                                if (objC3 == d.f1016o) {
                                    if (andIncrement2 < bVar2.q()) {
                                        jVar2.a();
                                    }
                                    cVar2 = cVar3;
                                    jVar4 = jVar2;
                                    z2 = true;
                                } else {
                                    if (objC3 == d.f1015n) {
                                        throw new IllegalStateException("unexpected");
                                    }
                                    jVar2.a();
                                    this.f990d = objC3;
                                    this.f991e = null;
                                    bool = Boolean.TRUE;
                                    if (cVar3 != null) {
                                        fVar = new H0.f(cVar3, objC3, iVar, 1);
                                    }
                                }
                            }
                        } else {
                            sVar.a();
                            this.f990d = objC2;
                            this.f991e = null;
                            bool = Boolean.TRUE;
                            if (cVar2 != null) {
                                fVar = new H0.f(cVar2, objC2, iVar, 1);
                            }
                        }
                        c0059fI.h(bool, fVar);
                        break;
                    }
                    a(sVar, i3);
                    return c0059fI.p();
                } catch (Throwable th) {
                    c0059fI.C();
                    throw th;
                }
            }
            if (andIncrement < bVar.q()) {
                jVar.a();
            }
            jVar3 = jVar;
        }
    }

    public final Object c() throws Throwable {
        Object obj = this.f990d;
        u uVar = d.f1017p;
        if (obj == uVar) {
            throw new IllegalStateException("`hasNext()` has not been invoked");
        }
        this.f990d = uVar;
        if (obj != d.f1013l) {
            return obj;
        }
        Throwable thO = this.f.o();
        int i2 = t.f1335a;
        throw thO;
    }
}
