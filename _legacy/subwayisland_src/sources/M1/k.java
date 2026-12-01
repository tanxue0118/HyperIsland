package M1;

import K1.v;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public abstract class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String f1486a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final long f1487b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final int f1488c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final int f1489d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final long f1490e;
    public static final f f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final i f1491g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final i f1492h;

    static {
        String property;
        int i2 = v.f1338a;
        try {
            property = System.getProperty("kotlinx.coroutines.scheduler.default.name");
        } catch (SecurityException unused) {
            property = null;
        }
        if (property == null) {
            property = "DefaultDispatcher";
        }
        f1486a = property;
        f1487b = K1.a.j("kotlinx.coroutines.scheduler.resolution.ns", 100000L, 1L, Long.MAX_VALUE);
        int i3 = v.f1338a;
        if (i3 < 2) {
            i3 = 2;
        }
        f1488c = K1.a.k("kotlinx.coroutines.scheduler.core.pool.size", i3, 1, 0, 8);
        f1489d = K1.a.k("kotlinx.coroutines.scheduler.max.pool.size", 2097150, 0, 2097150, 4);
        f1490e = TimeUnit.SECONDS.toNanos(K1.a.j("kotlinx.coroutines.scheduler.keep.alive.sec", 60L, 1L, Long.MAX_VALUE));
        f = f.f1482a;
        f1491g = new i(0);
        f1492h = new i(1);
    }
}
