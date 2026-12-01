package p027k0;

import java.lang.reflect.Method;
import p035n1.h;
import p055x0.c;

/* JADX INFO: renamed from: k0.t0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0229t0 implements h, c, E0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ C0229t0 f3599d = new C0229t0();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final Q0 f3600e = new Q0();

    public static final boolean a() {
        Class cls = C0234w.f3611B0;
        try {
            if (C0234w.f3611B0 == null) {
                Class<?> cls2 = Class.forName("android.os.SystemProperties");
                C0234w.f3611B0 = cls2;
                C0234w.f3612C0 = cls2.getDeclaredMethod("getBoolean", String.class, Boolean.TYPE);
            }
            Method method = C0234w.f3612C0;
            Object objInvoke = method != null ? method.invoke(null, "debug.layout", Boolean.FALSE) : null;
            Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
            if (bool != null) {
                return bool.booleanValue();
            }
            return false;
        } catch (Exception unused) {
            return false;
        }
    }
}
