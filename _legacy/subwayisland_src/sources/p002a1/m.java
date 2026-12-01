package p002a1;

import A0.n;
import J0.g;
import J0.h;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.File;
import java.io.IOException;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f2038a = new h();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f2039b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static n f2040c = null;

    public static long a(Context context) {
        PackageManager packageManager = context.getApplicationContext().getPackageManager();
        return Build.VERSION.SDK_INT >= 33 ? k.a(packageManager, context).lastUpdateTime : packageManager.getPackageInfo(context.getPackageName(), 0).lastUpdateTime;
    }

    public static n b() {
        n nVar = new n(16, false);
        f2040c = nVar;
        h hVar = f2038a;
        hVar.getClass();
        if (g.f.h(hVar, null, nVar)) {
            g.b(hVar);
        }
        return f2040c;
    }

    public static void c(Context context, boolean z2) {
        l lVarA;
        int i2;
        if (z2 || f2040c == null) {
            synchronized (f2039b) {
                if (!z2) {
                    try {
                        if (f2040c != null) {
                            return;
                        }
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                if (Build.VERSION.SDK_INT == 30) {
                    b();
                    return;
                }
                File file = new File(new File("/data/misc/profiles/ref/", context.getPackageName()), "primary.prof");
                long length = file.length();
                int i3 = 0;
                boolean z3 = file.exists() && length > 0;
                File file2 = new File(new File("/data/misc/profiles/cur/0/", context.getPackageName()), "primary.prof");
                long length2 = file2.length();
                boolean z4 = file2.exists() && length2 > 0;
                try {
                    long jA = a(context);
                    File file3 = new File(context.getFilesDir(), "profileInstalled");
                    if (file3.exists()) {
                        try {
                            lVarA = l.a(file3);
                        } catch (IOException unused) {
                            b();
                            return;
                        }
                    } else {
                        lVarA = null;
                    }
                    if (lVarA != null && lVarA.f2036c == jA && (i2 = lVarA.f2035b) != 2) {
                        i3 = i2;
                    } else if (z3) {
                        i3 = 1;
                    } else if (z4) {
                        i3 = 2;
                    }
                    if (z2 && z4 && i3 != 1) {
                        i3 = 2;
                    }
                    l lVar = new l(1, (lVarA == null || lVarA.f2035b != 2 || i3 != 1 || length >= lVarA.f2037d) ? i3 : 3, jA, length2);
                    if (lVarA == null || !lVarA.equals(lVar)) {
                        try {
                            lVar.b(file3);
                        } catch (IOException unused2) {
                        }
                    }
                    b();
                } catch (PackageManager.NameNotFoundException unused3) {
                    b();
                }
            }
        }
    }
}
