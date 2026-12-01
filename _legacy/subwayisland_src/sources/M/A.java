package M;

import C.C0008e;

/* JADX INFO: loaded from: classes.dex */
public abstract class A implements z {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0008e f1364d = new C0008e(0);

    public final boolean e(int i2) {
        return (this.f1364d.get() & i2) != 0;
    }

    public final void f(int i2) {
        C0008e c0008e;
        int i3;
        do {
            c0008e = this.f1364d;
            i3 = c0008e.get();
            if ((i3 & i2) != 0) {
                return;
            }
        } while (!c0008e.compareAndSet(i3, i3 | i2));
    }
}
