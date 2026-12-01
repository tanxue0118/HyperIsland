package F1;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import p033n.AbstractC0278w;

/* JADX INFO: loaded from: classes.dex */
public final class C extends K1.r {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f770h = AtomicIntegerFieldUpdater.newUpdater(C.class, "_decision");
    private volatile int _decision;

    @Override // K1.r, F1.e0
    public final void C(Object obj) {
        D(obj);
    }

    @Override // K1.r, F1.e0
    public final void D(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater;
        do {
            atomicIntegerFieldUpdater = f770h;
            int i2 = atomicIntegerFieldUpdater.get(this);
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("Already resumed");
                }
                K1.a.h(AbstractC0278w.k(this.f1333g), AbstractC0077y.p(obj), null);
                return;
            }
        } while (!atomicIntegerFieldUpdater.compareAndSet(this, 0, 2));
    }
}
