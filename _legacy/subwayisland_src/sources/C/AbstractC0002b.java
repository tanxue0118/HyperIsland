package C;

import android.os.Looper;

/* JADX INFO: renamed from: C.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0002b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final long f441a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final /* synthetic */ int f442b = 0;

    static {
        long id;
        p028k1.w.G(C0000a.f);
        try {
            id = Looper.getMainLooper().getThread().getId();
        } catch (Exception unused) {
            id = -1;
        }
        f441a = id;
    }
}
