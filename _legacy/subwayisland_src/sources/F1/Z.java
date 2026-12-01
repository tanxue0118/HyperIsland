package F1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public abstract class Z extends K1.j implements F, Q, v1.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e0 f794g;

    @Override // F1.F
    public final void a() {
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater;
        AtomicReferenceFieldUpdater atomicReferenceFieldUpdater2;
        e0 e0VarO = o();
        while (true) {
            Object objQ = e0VarO.Q();
            if (objQ instanceof Z) {
                if (objQ != this) {
                    return;
                }
                H h2 = AbstractC0077y.f853j;
                do {
                    atomicReferenceFieldUpdater2 = e0.f811d;
                    if (atomicReferenceFieldUpdater2.compareAndSet(e0VarO, objQ, h2)) {
                        return;
                    }
                } while (atomicReferenceFieldUpdater2.get(e0VarO) == objQ);
            } else {
                if (!(objQ instanceof Q) || ((Q) objQ).c() == null) {
                    return;
                }
                while (true) {
                    Object objL = l();
                    if (objL instanceof K1.p) {
                        K1.j jVar = ((K1.p) objL).f1332a;
                        return;
                    }
                    if (objL == this) {
                        return;
                    }
                    w1.i.c(objL, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeLinkedListNode{ kotlinx.coroutines.internal.LockFreeLinkedListKt.Node }");
                    K1.j jVar2 = (K1.j) objL;
                    AtomicReferenceFieldUpdater atomicReferenceFieldUpdater3 = K1.j.f;
                    K1.p pVar = (K1.p) atomicReferenceFieldUpdater3.get(jVar2);
                    if (pVar == null) {
                        pVar = new K1.p(jVar2);
                        atomicReferenceFieldUpdater3.lazySet(jVar2, pVar);
                    }
                    do {
                        atomicReferenceFieldUpdater = K1.j.f1321d;
                        if (atomicReferenceFieldUpdater.compareAndSet(this, objL, pVar)) {
                            jVar2.h();
                            return;
                        }
                    } while (atomicReferenceFieldUpdater.get(this) == objL);
                }
            }
        }
    }

    @Override // F1.Q
    public final boolean b() {
        return true;
    }

    @Override // F1.Q
    public final g0 c() {
        return null;
    }

    public V getParent() {
        return o();
    }

    public final e0 o() {
        e0 e0Var = this.f794g;
        if (e0Var != null) {
            return e0Var;
        }
        w1.i.i("job");
        throw null;
    }

    public abstract void p(Throwable th);

    @Override // K1.j
    public final String toString() {
        return getClass().getSimpleName() + '@' + AbstractC0077y.g(this) + "[job@" + AbstractC0077y.g(o()) + ']';
    }
}
