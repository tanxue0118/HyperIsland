package p016g1;

import android.app.AndroidAppHelper;
import android.content.Context;
import android.provider.Settings;
import p000a.a;
import p025j1.h;
import p025j1.j;
import p028k1.w;

/* JADX INFO: renamed from: g1.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0132f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static volatile int f2620b = -1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile Boolean f2621c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0132f f2619a = new C0132f();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final j f2622d = w.G(new C0131e(0));

    public static int a(Context context) {
        int i2 = f2620b;
        if (i2 > 0) {
            return i2;
        }
        int i3 = 0;
        if (context == null) {
            try {
                context = AndroidAppHelper.currentApplication();
            } catch (Throwable th) {
                a.k(th);
            }
        }
        i3 = Settings.System.getInt(context.getContentResolver(), "notification_focus_protocol", 0);
        if (1 > i3 || i3 >= 10) {
            i3 = 3;
        }
        f2620b = i3;
        return i3;
    }

    public final boolean b() {
        Object objK;
        boolean zBooleanValue;
        Boolean bool = f2621c;
        if (bool != null) {
            return bool.booleanValue();
        }
        try {
            Object objInvoke = Class.forName("android.os.SystemProperties").getDeclaredMethod("getBoolean", String.class, Boolean.TYPE).invoke(null, "persist.sys.feature.island", Boolean.FALSE);
            objK = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        Boolean bool2 = (Boolean) objK;
        if (bool2 != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = a(null) >= 3;
        }
        f2621c = Boolean.valueOf(zBooleanValue);
        return zBooleanValue;
    }
}
