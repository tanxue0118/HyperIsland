package K1;

import F1.A;
import F1.AbstractC0071s;
import F1.B;
import F1.C0059f;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class h extends AbstractC0071s implements B {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f1316k = AtomicIntegerFieldUpdater.newUpdater(h.class, "runningWorkers");
    public final M1.l f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f1317g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ B f1318h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final k f1319i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f1320j;
    private volatile int runningWorkers;

    /* JADX WARN: Multi-variable type inference failed */
    public h(M1.l lVar, int i2) {
        this.f = lVar;
        this.f1317g = i2;
        B b2 = lVar instanceof B ? (B) lVar : null;
        this.f1318h = b2 == null ? A.f769a : b2;
        this.f1319i = new k();
        this.f1320j = new Object();
    }

    @Override // F1.B
    public final void e(long j2, C0059f c0059f) {
        this.f1318h.e(j2, c0059f);
    }

    @Override // F1.AbstractC0071s
    public final void f(p035n1.i iVar, Runnable runnable) {
        boolean z2;
        Runnable runnableH;
        this.f1319i.a(runnable);
        if (f1316k.get(this) < this.f1317g) {
            synchronized (this.f1320j) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1316k;
                if (atomicIntegerFieldUpdater.get(this) >= this.f1317g) {
                    z2 = false;
                } else {
                    atomicIntegerFieldUpdater.incrementAndGet(this);
                    z2 = true;
                }
            }
            if (!z2 || (runnableH = h()) == null) {
                return;
            }
            this.f.f(this, new G1.c(this, runnableH));
        }
    }

    public final Runnable h() {
        while (true) {
            Runnable runnable = (Runnable) this.f1319i.d();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.f1320j) {
                AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = f1316k;
                atomicIntegerFieldUpdater.decrementAndGet(this);
                if (this.f1319i.c() == 0) {
                    return null;
                }
                atomicIntegerFieldUpdater.incrementAndGet(this);
            }
        }
    }
}
