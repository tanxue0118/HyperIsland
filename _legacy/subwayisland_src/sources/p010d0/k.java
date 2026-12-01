package p010d0;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class k extends CancellationException {
    public k(long j2) {
        super("Timed out waiting for " + j2 + " ms");
    }

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(q.f2458b);
        return this;
    }
}
