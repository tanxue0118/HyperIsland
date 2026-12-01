package F1;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* JADX INFO: renamed from: F1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0060g extends C0066m {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final AtomicIntegerFieldUpdater f819c = AtomicIntegerFieldUpdater.newUpdater(C0060g.class, "_resumed");
    private volatile int _resumed;

    public C0060g(C0059f c0059f, Throwable th, boolean z2) {
        if (th == null) {
            th = new CancellationException("Continuation " + c0059f + " was cancelled normally");
        }
        super(th, z2);
        this._resumed = 0;
    }
}
