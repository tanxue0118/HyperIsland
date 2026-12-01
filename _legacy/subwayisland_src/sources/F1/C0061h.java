package F1;

import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: renamed from: F1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0061h extends X {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final C0059f f820h;

    public C0061h(C0059f c0059f) {
        this.f820h = c0059f;
    }

    @Override // v1.c
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        p((Throwable) obj);
        return p025j1.l.f3281a;
    }

    @Override // F1.Z
    public final void p(Throwable th) {
        e0 e0VarO = o();
        C0059f c0059f = this.f820h;
        Throwable thO = c0059f.o(e0VarO);
        if (c0059f.x()) {
            p035n1.d dVar = c0059f.f816g;
            w1.i.c(dVar, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<*>");
            K1.g gVar = (K1.g) dVar;
            loop0: while (true) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = K1.g.f1311k;
                Object obj = atomicReferenceFieldUpdater.get(gVar);
                K1.u uVar = K1.a.f1303d;
                if (w1.i.a(obj, uVar)) {
                    while (!atomicReferenceFieldUpdater.compareAndSet(gVar, uVar, thO)) {
                        if (atomicReferenceFieldUpdater.get(gVar) != uVar) {
                        }
                    }
                    return;
                } else {
                    if (obj instanceof Throwable) {
                        return;
                    }
                    do {
                        if (atomicReferenceFieldUpdater.compareAndSet(gVar, obj, null)) {
                            break loop0;
                        }
                    } while (atomicReferenceFieldUpdater.get(gVar) == obj);
                }
            }
        }
        c0059f.A(thO);
        if (c0059f.x()) {
            return;
        }
        c0059f.m();
    }
}
