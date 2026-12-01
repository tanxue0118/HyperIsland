package J0;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f1210b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final a f1211c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CancellationException f1212a;

    static {
        if (g.f1223d) {
            f1211c = null;
            f1210b = null;
        } else {
            f1211c = new a(false, null);
            f1210b = new a(true, null);
        }
    }

    public a(boolean z2, CancellationException cancellationException) {
        this.f1212a = cancellationException;
    }
}
