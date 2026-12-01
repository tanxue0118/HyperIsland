package X0;

import C.AbstractC0040u0;
import C.Y0;
import androidx.lifecycle.t;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import p025j1.h;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final AbstractC0040u0 f1940a;

    static {
        Object objK;
        try {
            ClassLoader classLoader = t.class.getClassLoader();
            i.b(classLoader);
            Method method = classLoader.loadClass("androidx.compose.ui.platform.AndroidCompositionLocals_androidKt").getMethod("getLocalLifecycleOwner", null);
            Annotation[] annotations = method.getAnnotations();
            int length = annotations.length;
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    Object objInvoke = method.invoke(null, null);
                    if (objInvoke instanceof AbstractC0040u0) {
                        objK = (AbstractC0040u0) objInvoke;
                        break;
                    }
                } else if (!(annotations[i2] instanceof p025j1.a)) {
                    i2++;
                }
                objK = null;
                break;
            }
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        AbstractC0040u0 y1 = (AbstractC0040u0) (objK instanceof h ? null : objK);
        if (y1 == null) {
            y1 = new Y0(a.f1939e);
        }
        f1940a = y1;
    }
}
