package G1;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.lang.reflect.InvocationTargetException;
import p025j1.h;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final /* synthetic */ int f883a = 0;
    private static volatile Choreographer choreographer;

    static {
        Object objK;
        try {
            objK = new d(a(Looper.getMainLooper()));
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
    }

    public static final Handler a(Looper looper) throws IllegalAccessException, InvocationTargetException {
        Object objInvoke = Handler.class.getDeclaredMethod("createAsync", Looper.class).invoke(null, looper);
        i.c(objInvoke, "null cannot be cast to non-null type android.os.Handler");
        return (Handler) objInvoke;
    }
}
