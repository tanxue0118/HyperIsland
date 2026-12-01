package F1;

import java.util.concurrent.locks.LockSupport;

/* JADX INFO: renamed from: F1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0056c extends AbstractC0054a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Thread f801g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final M f802h;

    public C0056c(p035n1.i iVar, Thread thread, M m2) {
        super(iVar, true);
        this.f801g = thread;
        this.f802h = m2;
    }

    @Override // F1.e0
    public final void C(Object obj) {
        Thread threadCurrentThread = Thread.currentThread();
        Thread thread = this.f801g;
        if (w1.i.a(threadCurrentThread, thread)) {
            return;
        }
        LockSupport.unpark(thread);
    }
}
