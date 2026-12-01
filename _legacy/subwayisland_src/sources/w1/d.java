package w1;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p033n.AbstractC0274s;

/* JADX INFO: loaded from: classes.dex */
public final class d implements C1.b, c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f5152b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final LinkedHashMap f5153c;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Class f5154a;

    static {
        List listY = p028k1.m.Y(v1.a.class, v1.c.class, v1.e.class, v1.f.class, v1.g.class, K.a.class, v1.h.class, K.a.class, K.a.class, K.a.class, K.a.class, K.a.class, v1.b.class, K.a.class, K.a.class, K.a.class, K.a.class, K.a.class, K.a.class, K.a.class, K.a.class, K.a.class, v1.d.class);
        ArrayList<p025j1.f> arrayList = new ArrayList(p028k1.n.b0(listY, 10));
        int i2 = 0;
        for (Object obj : listY) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                p028k1.m.a0();
                throw null;
            }
            arrayList.add(new p025j1.f((Class) obj, Integer.valueOf(i2)));
            i2 = i3;
        }
        Map mapI = p028k1.u.f3713d;
        int size = arrayList.size();
        if (size != 0) {
            if (size != 1) {
                mapI = new LinkedHashMap(p028k1.w.H(arrayList.size()));
                for (p025j1.f fVar : arrayList) {
                    mapI.put(fVar.f3275d, fVar.f3276e);
                }
            } else {
                mapI = p028k1.w.I((p025j1.f) arrayList.get(0));
            }
        }
        f5152b = mapI;
        HashMap map = new HashMap();
        map.put("boolean", "kotlin.Boolean");
        map.put("char", "kotlin.Char");
        map.put("byte", "kotlin.Byte");
        map.put("short", "kotlin.Short");
        map.put("int", "kotlin.Int");
        map.put("float", "kotlin.Float");
        map.put("long", "kotlin.Long");
        map.put("double", "kotlin.Double");
        HashMap map2 = new HashMap();
        map2.put("java.lang.Boolean", "kotlin.Boolean");
        map2.put("java.lang.Character", "kotlin.Char");
        map2.put("java.lang.Byte", "kotlin.Byte");
        map2.put("java.lang.Short", "kotlin.Short");
        map2.put("java.lang.Integer", "kotlin.Int");
        map2.put("java.lang.Float", "kotlin.Float");
        map2.put("java.lang.Long", "kotlin.Long");
        map2.put("java.lang.Double", "kotlin.Double");
        HashMap map3 = new HashMap();
        map3.put("java.lang.Object", "kotlin.Any");
        map3.put("java.lang.String", "kotlin.String");
        map3.put("java.lang.CharSequence", "kotlin.CharSequence");
        map3.put("java.lang.Throwable", "kotlin.Throwable");
        map3.put("java.lang.Cloneable", "kotlin.Cloneable");
        map3.put("java.lang.Number", "kotlin.Number");
        map3.put("java.lang.Comparable", "kotlin.Comparable");
        map3.put("java.lang.Enum", "kotlin.Enum");
        map3.put("java.lang.annotation.Annotation", "kotlin.Annotation");
        map3.put("java.lang.Iterable", "kotlin.collections.Iterable");
        map3.put("java.util.Iterator", "kotlin.collections.Iterator");
        map3.put("java.util.Collection", "kotlin.collections.Collection");
        map3.put("java.util.List", "kotlin.collections.List");
        map3.put("java.util.Set", "kotlin.collections.Set");
        map3.put("java.util.ListIterator", "kotlin.collections.ListIterator");
        map3.put("java.util.Map", "kotlin.collections.Map");
        map3.put("java.util.Map$Entry", "kotlin.collections.Map.Entry");
        map3.put("kotlin.jvm.internal.StringCompanionObject", "kotlin.String.Companion");
        map3.put("kotlin.jvm.internal.EnumCompanionObject", "kotlin.Enum.Companion");
        map3.putAll(map);
        map3.putAll(map2);
        Collection<String> collectionValues = map.values();
        i.d(collectionValues, "<get-values>(...)");
        for (String str : collectionValues) {
            StringBuilder sb = new StringBuilder("kotlin.jvm.internal.");
            i.b(str);
            sb.append(E1.i.x0(str));
            sb.append("CompanionObject");
            map3.put(sb.toString(), str.concat(".Companion"));
        }
        for (Map.Entry entry : f5152b.entrySet()) {
            Class cls = (Class) entry.getKey();
            int iIntValue = ((Number) entry.getValue()).intValue();
            map3.put(cls.getName(), "kotlin.Function" + iIntValue);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(p028k1.w.H(map3.size()));
        for (Map.Entry entry2 : map3.entrySet()) {
            linkedHashMap.put(entry2.getKey(), E1.i.x0((String) entry2.getValue()));
        }
        f5153c = linkedHashMap;
    }

    public d(Class cls) {
        i.e(cls, "jClass");
        this.f5154a = cls;
    }

    @Override // w1.c
    public final Class a() {
        return this.f5154a;
    }

    public final String b() {
        String str;
        Class cls = this.f5154a;
        i.e(cls, "jClass");
        String strConcat = null;
        if (cls.isAnonymousClass()) {
            return null;
        }
        if (!cls.isLocalClass()) {
            boolean zIsArray = cls.isArray();
            LinkedHashMap linkedHashMap = f5153c;
            if (!zIsArray) {
                String str2 = (String) linkedHashMap.get(cls.getName());
                return str2 == null ? cls.getSimpleName() : str2;
            }
            Class<?> componentType = cls.getComponentType();
            if (componentType.isPrimitive() && (str = (String) linkedHashMap.get(componentType.getName())) != null) {
                strConcat = str.concat("Array");
            }
            return strConcat == null ? "Array" : strConcat;
        }
        String simpleName = cls.getSimpleName();
        Method enclosingMethod = cls.getEnclosingMethod();
        if (enclosingMethod != null) {
            return E1.i.w0(simpleName, enclosingMethod.getName() + '$', simpleName);
        }
        Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
        if (enclosingConstructor != null) {
            return E1.i.w0(simpleName, enclosingConstructor.getName() + '$', simpleName);
        }
        int iL0 = E1.i.l0(simpleName, '$', 0, false, 6);
        if (iL0 == -1) {
            return simpleName;
        }
        String strSubstring = simpleName.substring(iL0 + 1, simpleName.length());
        i.d(strSubstring, "substring(...)");
        return strSubstring;
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && AbstractC0274s.h(this).equals(AbstractC0274s.h((C1.b) obj));
    }

    public final int hashCode() {
        return AbstractC0274s.h(this).hashCode();
    }

    public final String toString() {
        return this.f5154a.toString() + " (Kotlin reflection is not available)";
    }
}
