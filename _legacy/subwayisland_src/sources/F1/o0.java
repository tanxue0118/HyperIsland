package F1;

/* JADX INFO: loaded from: classes.dex */
public abstract class o0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ThreadLocal f833a = new ThreadLocal();

    public static M a() {
        ThreadLocal threadLocal = f833a;
        M m2 = (M) threadLocal.get();
        if (m2 != null) {
            return m2;
        }
        C0057d c0057d = new C0057d(Thread.currentThread());
        threadLocal.set(c0057d);
        return c0057d;
    }
}
