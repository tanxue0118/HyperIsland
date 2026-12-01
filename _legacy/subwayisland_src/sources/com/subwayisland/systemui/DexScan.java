package com.subwayisland.systemui;

import E1.i;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import dalvik.system.DexFile;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import p000a.a;
import p025j1.h;
import p028k1.l;
import p028k1.t;

/* JADX INFO: loaded from: classes.dex */
public final class DexScan {
    public static final DexScan INSTANCE = new DexScan();
    private static final Map<ClassLoader, List<String>> cache = Collections.synchronizedMap(new WeakHashMap());
    public static final int $stable = 8;

    private DexScan() {
    }

    private final Object field(Object obj, String str) {
        Object objK;
        Object obj2 = null;
        if (obj == null) {
            return null;
        }
        try {
            for (Class<?> superclass = obj.getClass(); superclass != null; superclass = superclass.getSuperclass()) {
                try {
                    Field declaredField = superclass.getDeclaredField(str);
                    declaredField.setAccessible(true);
                    obj2 = declaredField.get(obj);
                    return obj2;
                } catch (Throwable th) {
                    a.k(th);
                }
            }
            objK = obj2;
        } catch (Throwable th2) {
            objK = a.k(th2);
        }
        return objK != null ? obj2 : objK;
    }

    private final DexFile openDex(String str) {
        Object objK;
        try {
            objK = new DexFile(str);
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        return (DexFile) objK;
    }

    private final void readDex(DexFile dexFile, Set<String> set) {
        try {
            Enumeration<String> enumerationEntries = dexFile.entries();
            while (enumerationEntries.hasMoreElements()) {
                String strNextElement = enumerationEntries.nextElement();
                if (strNextElement != null && !i.o0(strNextElement)) {
                    set.add(strNextElement);
                }
            }
        } catch (Throwable th) {
            a.k(th);
        }
    }

    public final List<String> classNames(Context context, ClassLoader classLoader) {
        Object objK;
        String[] strArr;
        String str;
        DexFile dexFileOpenDex;
        if (classLoader == null) {
            return t.f3712d;
        }
        List<String> list = cache.get(classLoader);
        if (list != null) {
            return list;
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(4096);
        try {
            Object objField = field(classLoader, "pathList");
            if (objField != null) {
                Object objField2 = field(objField, "dexElements");
                Object[] objArr = objField2 instanceof Object[] ? (Object[]) objField2 : null;
                if (objArr != null) {
                    for (Object obj : objArr) {
                        Object objField3 = field(obj, "dexFile");
                        DexFile dexFile = objField3 instanceof DexFile ? (DexFile) objField3 : null;
                        if (dexFile != null) {
                            readDex(dexFile, linkedHashSet);
                        } else {
                            Object objField4 = field(obj, "path");
                            String str2 = objField4 instanceof String ? (String) objField4 : null;
                            if (str2 != null && (dexFileOpenDex = openDex(str2)) != null) {
                                readDex(dexFileOpenDex, linkedHashSet);
                            }
                        }
                    }
                }
            }
        } catch (Throwable th) {
            a.k(th);
        }
        if (linkedHashSet.isEmpty() && context != null) {
            try {
                objK = context.getApplicationInfo();
            } catch (Throwable th2) {
                objK = a.k(th2);
            }
            ApplicationInfo applicationInfo = (ApplicationInfo) (objK instanceof h ? null : objK);
            ArrayList arrayList = new ArrayList(4);
            if (applicationInfo != null && (str = applicationInfo.sourceDir) != null) {
                arrayList.add(str);
            }
            if (applicationInfo != null && (strArr = applicationInfo.splitSourceDirs) != null) {
                List listAsList = Arrays.asList(strArr);
                w1.i.d(listAsList, "asList(...)");
                arrayList.addAll(listAsList);
            }
            Iterator it = arrayList.iterator();
            w1.i.d(it, "iterator(...)");
            while (it.hasNext()) {
                Object next = it.next();
                w1.i.d(next, "next(...)");
                DexFile dexFileOpenDex2 = openDex((String) next);
                if (dexFileOpenDex2 != null) {
                    INSTANCE.readDex(dexFileOpenDex2, linkedHashSet);
                }
            }
        }
        List<String> listU0 = l.u0(linkedHashSet);
        if (!listU0.isEmpty()) {
            Map<ClassLoader, List<String>> map = cache;
            w1.i.d(map, "cache");
            map.put(classLoader, listU0);
        }
        return listU0;
    }
}
