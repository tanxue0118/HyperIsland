package w1;

import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public abstract class w {
    public static Collection a(LinkedHashSet linkedHashSet) {
        if (!(linkedHashSet instanceof x1.a) || (linkedHashSet instanceof x1.b)) {
            return linkedHashSet;
        }
        f(linkedHashSet, "kotlin.collections.MutableCollection");
        throw null;
    }

    public static List b(Object obj) {
        if ((obj instanceof x1.a) && !(obj instanceof x1.c)) {
            f(obj, "kotlin.collections.MutableList");
            throw null;
        }
        try {
            return (List) obj;
        } catch (ClassCastException e2) {
            i.h(e2, w.class.getName());
            throw e2;
        }
    }

    public static Map c(Object obj) {
        if ((obj instanceof x1.a) && !(obj instanceof x1.d)) {
            f(obj, "kotlin.collections.MutableMap");
            throw null;
        }
        try {
            return (Map) obj;
        } catch (ClassCastException e2) {
            i.h(e2, w.class.getName());
            throw e2;
        }
    }

    public static void d(int i2, Object obj) {
        if (obj == null || e(i2, obj)) {
            return;
        }
        f(obj, "kotlin.jvm.functions.Function" + i2);
        throw null;
    }

    public static boolean e(int i2, Object obj) {
        int i3;
        if (!(obj instanceof p025j1.c)) {
            return false;
        }
        if (obj instanceof f) {
            i3 = ((f) obj).i();
        } else if (obj instanceof v1.a) {
            i3 = 0;
        } else if (obj instanceof v1.c) {
            i3 = 1;
        } else if (obj instanceof v1.e) {
            i3 = 2;
        } else if (obj instanceof v1.f) {
            i3 = 3;
        } else if (obj instanceof v1.g) {
            i3 = 4;
        } else {
            boolean z2 = obj instanceof K.a;
            if (z2) {
                i3 = 5;
            } else if (obj instanceof v1.h) {
                i3 = 6;
            } else if (z2) {
                i3 = 7;
            } else if (z2) {
                i3 = 8;
            } else if (z2) {
                i3 = 9;
            } else if (z2) {
                i3 = 10;
            } else if (z2) {
                i3 = 11;
            } else if (z2) {
                i3 = 13;
            } else if (z2) {
                i3 = 14;
            } else if (z2) {
                i3 = 15;
            } else if (z2) {
                i3 = 16;
            } else if (z2) {
                i3 = 17;
            } else if (z2) {
                i3 = 18;
            } else if (z2) {
                i3 = 19;
            } else if (z2) {
                i3 = 20;
            } else {
                i3 = z2 ? 21 : -1;
            }
        }
        return i3 == i2;
    }

    public static void f(Object obj, String str) {
        ClassCastException classCastException = new ClassCastException((obj == null ? "null" : obj.getClass().getName()) + " cannot be cast to " + str);
        i.h(classCastException, w.class.getName());
        throw classCastException;
    }
}
