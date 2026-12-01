package p002a1;

import android.os.Handler;
import android.os.Looper;

/* JADX INFO: loaded from: classes.dex */
public abstract class j {
    public static Handler a(Looper looper) {
        return Handler.createAsync(looper);
    }
}
