package p055x0;

import A0.n;
import android.content.Context;
import android.os.Build;

/* JADX INFO: loaded from: classes.dex */
public abstract class g {
    public static final e a(Context context) {
        n nVar = new n(21, false);
        context.getApplicationContext();
        return new e(nVar, new a(Build.VERSION.SDK_INT >= 31 ? m.f5374a.a(context) : 0));
    }
}
