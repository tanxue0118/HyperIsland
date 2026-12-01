package p010d0;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: d0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0124b extends CancellationException {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final C0124b f2425d = new C0124b();

    @Override // java.lang.Throwable
    public final Throwable fillInStackTrace() {
        setStackTrace(q.f2458b);
        return this;
    }
}
