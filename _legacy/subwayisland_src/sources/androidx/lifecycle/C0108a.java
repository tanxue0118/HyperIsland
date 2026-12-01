package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0108a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final HashMap f2243a = new HashMap();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final HashMap f2244b;

    public C0108a(HashMap map) {
        this.f2244b = map;
        for (Map.Entry entry : map.entrySet()) {
            EnumC0121n enumC0121n = (EnumC0121n) entry.getValue();
            List arrayList = (List) this.f2243a.get(enumC0121n);
            if (arrayList == null) {
                arrayList = new ArrayList();
                this.f2243a.put(enumC0121n, arrayList);
            }
            arrayList.add((C0109b) entry.getKey());
        }
    }

    public static void a(List list, t tVar, EnumC0121n enumC0121n, s sVar) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                C0109b c0109b = (C0109b) list.get(size);
                c0109b.getClass();
                try {
                    int i2 = c0109b.f2245a;
                    Method method = c0109b.f2246b;
                    if (i2 == 0) {
                        method.invoke(sVar, null);
                    } else if (i2 == 1) {
                        method.invoke(sVar, tVar);
                    } else if (i2 == 2) {
                        method.invoke(sVar, tVar, enumC0121n);
                    }
                } catch (IllegalAccessException e2) {
                    throw new RuntimeException(e2);
                } catch (InvocationTargetException e3) {
                    throw new RuntimeException("Failed to call observer method", e3.getCause());
                }
            }
        }
    }
}
