package F1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class T extends X {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f789i = AtomicIntegerFieldUpdater.newUpdater(T.class, "_invoked");
    private volatile int _invoked;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final v1.c f790h;

    public T(v1.c cVar) {
        this.f790h = cVar;
    }

    @Override // v1.c
    public final /* bridge */ /* synthetic */ Object j(Object obj) {
        p((Throwable) obj);
        return p025j1.l.f3281a;
    }

    @Override // F1.Z
    public final void p(Throwable th) {
        if (f789i.compareAndSet(this, 0, 1)) {
            this.f790h.j(th);
        }
    }
}
