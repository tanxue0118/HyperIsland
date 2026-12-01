package M1;

import F1.AbstractC0071s;
import F1.N;
import K1.v;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class c extends N implements Executor {
    public static final c f = new c();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final AbstractC0071s f1480g;

    static {
        AbstractC0071s hVar;
        l lVar = l.f;
        int i2 = v.f1338a;
        if (64 >= i2) {
            i2 = 64;
        }
        int iK = K1.a.k("kotlinx.coroutines.io.parallelism", i2, 0, 0, 12);
        lVar.getClass();
        if (iK < 1) {
            throw new IllegalArgumentException(("Expected positive parallelism level, but got " + iK).toString());
        }
        if (iK < k.f1489d) {
            if (iK < 1) {
                throw new IllegalArgumentException(("Expected positive parallelism level, but got " + iK).toString());
            }
            hVar = new K1.h(lVar, iK);
        }
        hVar = lVar;
        f1480g = hVar;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO");
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        f(p035n1.j.f4096d, runnable);
    }

    @Override // F1.AbstractC0071s
    public final void f(p035n1.i iVar, Runnable runnable) {
        f1480g.f(iVar, runnable);
    }

    @Override // F1.AbstractC0071s
    public final String toString() {
        return "Dispatchers.IO";
    }
}
