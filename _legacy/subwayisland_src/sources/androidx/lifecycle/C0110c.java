package androidx.lifecycle;

import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0110c {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final C0110c f2247c = new C0110c();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2248a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f2249b = new HashMap();

    public static void b(HashMap map, C0109b c0109b, EnumC0121n enumC0121n, Class cls) {
        EnumC0121n enumC0121n2 = (EnumC0121n) map.get(c0109b);
        if (enumC0121n2 == null || enumC0121n == enumC0121n2) {
            if (enumC0121n2 == null) {
                map.put(c0109b, enumC0121n);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + c0109b.f2246b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + enumC0121n2 + ", new value " + enumC0121n);
    }

    public final C0108a a(Class cls, Method[] methodArr) {
        int i2;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        HashMap map2 = this.f2248a;
        if (superclass != null) {
            C0108a c0108aA = (C0108a) map2.get(superclass);
            if (c0108aA == null) {
                c0108aA = a(superclass, null);
            }
            map.putAll(c0108aA.f2244b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            C0108a c0108aA2 = (C0108a) map2.get(cls2);
            if (c0108aA2 == null) {
                c0108aA2 = a(cls2, null);
            }
            for (Map.Entry entry : c0108aA2.f2244b.entrySet()) {
                b(map, (C0109b) entry.getKey(), (EnumC0121n) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            try {
                methodArr = cls.getDeclaredMethods();
            } catch (NoClassDefFoundError e2) {
                throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e2);
            }
        }
        boolean z2 = false;
        for (Method method : methodArr) {
            x xVar = (x) method.getAnnotation(x.class);
            if (xVar != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i2 = 0;
                } else {
                    if (!t.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i2 = 1;
                }
                EnumC0121n enumC0121nValue = xVar.value();
                if (parameterTypes.length > 1) {
                    if (!EnumC0121n.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (enumC0121nValue != EnumC0121n.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i2 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                b(map, new C0109b(i2, method), enumC0121nValue, cls);
                z2 = true;
            }
        }
        C0108a c0108a = new C0108a(map);
        map2.put(cls, c0108a);
        this.f2249b.put(cls, Boolean.valueOf(z2));
        return c0108a;
    }
}
