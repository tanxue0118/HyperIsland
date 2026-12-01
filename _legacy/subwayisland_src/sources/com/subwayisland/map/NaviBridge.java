package com.subwayisland.map;

import C.AbstractC0026n;
import android.app.AndroidAppHelper;
import android.app.Application;
import com.subwayisland.systemui.DexScan;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import p016g1.C0128b;
import p016g1.D;
import p016g1.H;
import p016g1.I;
import p016g1.o;
import p016g1.p;
import p016g1.x;
import p025j1.h;
import p028k1.l;
import p028k1.m;
import p028k1.n;
import p028k1.t;
import p028k1.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class NaviBridge {
    public static final int $stable;
    private static final Set<String> ALL_GETTERS;
    private static final List<String> GUIDE_GETTERS;
    public static final NaviBridge INSTANCE = new NaviBridge();
    private static final List<String> KNOWN_CLASSES = m.Y("com.amap.api.navi.model.NaviInfo", "com.amap.api.navi.model.AMapNaviGuide", "com.amap.api.navi.model.AMapNaviPath", "com.amap.api.navi.model.AMapNaviStep", "com.baidu.navisdk.adapter.struct.BNaviInfo", "com.baidu.navisdk.adapter.struct.BNRouteGuideInfo", "com.baidu.navisdk.adapter.struct.BNRouteDetail", "com.baidu.navisdk.comapi.routeguide.RouteGuideParams", "com.tencent.map.navi.data.NaviInfo", "com.tencent.map.navi.data.RouteData");
    private static final int MAX_HOOK_CLASSES = 48;
    private static final List<String> NAME_GETTERS;
    private static final List<String> VALUE_GETTERS;
    private static volatile long guideAt;
    private static final NaviBridge$guideHook$1 guideHook;
    private static volatile List<String> guideStations;
    private static final Set<String> hookedClasses;
    private static volatile long lastFlushAt;
    private static volatile String lastSig;
    private static volatile long lastValueAt;
    private static volatile p latest;
    private static volatile ClassLoader loader;
    private static final Object lock;
    private static volatile String pkg;
    private static volatile boolean scanned;
    private static final NaviBridge$valueHook$1 valueHook;
    private static final LinkedHashMap<String, String> values;

    /* JADX WARN: Type inference failed for: r0v12, types: [com.subwayisland.map.NaviBridge$guideHook$1] */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.subwayisland.map.NaviBridge$valueHook$1] */
    static {
        List<String> listY = m.Y("getGuideList", "getGuideInfoList", "getGuideInfos", "getRouteGuideList", "getNaviGuideList", "getSegments", "getSteps");
        GUIDE_GETTERS = listY;
        List<String> listY2 = m.Y("getCurrentRoadName", "getCurRoadName", "getCurrentRoad", "getCurrentSegmentName", "getCurSegName", "getNextRoadName", "getNextRoad", "getDestination", "getDestName", "getEndPoint", "getCurStepRetainDistance", "getPathRetainDistance", "getRemainDistance", "getPathRetainTime", "getRemainTime", "getStationName", "getRoadName");
        VALUE_GETTERS = listY2;
        NAME_GETTERS = m.Y("getName", "getStationName", "getRoadName", "getGuideName", "getTitle");
        ArrayList arrayListN0 = l.n0(listY, listY2);
        HashSet hashSet = new HashSet(w.H(n.b0(arrayListN0, 12)));
        l.t0(arrayListN0, hashSet);
        ALL_GETTERS = hashSet;
        Set<String> setSynchronizedSet = Collections.synchronizedSet(new HashSet());
        i.d(setSynchronizedSet, "synchronizedSet(...)");
        hookedClasses = setSynchronizedSet;
        values = new LinkedHashMap<>();
        lock = new Object();
        guideStations = t.f3712d;
        lastSig = "";
        pkg = "";
        guideHook = new XC_MethodHook() { // from class: com.subwayisland.map.NaviBridge$guideHook$1
            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                Object objK;
                String strStationNameOf;
                i.e(methodHookParam, "param");
                Object result = methodHookParam.getResult();
                List list = result instanceof List ? (List) result : null;
                if (list == null || list.isEmpty()) {
                    return;
                }
                try {
                    ArrayList arrayList = new ArrayList(list.size());
                    for (Object obj : list) {
                        if (obj != null && (strStationNameOf = NaviBridge.INSTANCE.stationNameOf(obj)) != null && !i.a(l.m0(arrayList), strStationNameOf)) {
                            arrayList.add(strStationNameOf);
                        }
                    }
                    if (arrayList.size() < 2 || arrayList.equals(NaviBridge.guideStations)) {
                        return;
                    }
                    NaviBridge.guideStations = arrayList;
                    NaviBridge.guideAt = System.currentTimeMillis();
                    boolean z2 = I.f2592a;
                    I.d("NAV-04", "stations|n=" + arrayList.size() + "|" + E1.i.z0(l.k0(arrayList, "·", null, null, null, 62), 220));
                    NaviBridge.INSTANCE.flush(true);
                    objK = p025j1.l.f3281a;
                } catch (Throwable th) {
                    objK = p000a.a.k(th);
                }
                Throwable thA = p025j1.i.a(objK);
                if (thA != null) {
                    boolean z3 = I.f2592a;
                    AbstractC0026n.n("guide|fail|", thA.getMessage(), "NAV-06");
                }
            }
        };
        valueHook = new XC_MethodHook() { // from class: com.subwayisland.map.NaviBridge$valueHook$1
            public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                i.e(methodHookParam, "param");
                Object result = methodHookParam.getResult();
                String str = result instanceof String ? (String) result : null;
                if (str == null) {
                    return;
                }
                String string = E1.i.A0(str).toString();
                if (string.length() != 0 && string.length() <= 32) {
                    String name = methodHookParam.method.getName();
                    synchronized (NaviBridge.lock) {
                        if (i.a(NaviBridge.values.get(name), string)) {
                            return;
                        }
                        NaviBridge.values.put(name, string);
                        NaviBridge.lastValueAt = System.currentTimeMillis();
                        NaviBridge.INSTANCE.flush(false);
                    }
                }
            }
        };
        $stable = 8;
    }

    private NaviBridge() {
    }

    private final String chunkOf(String str, String str2) {
        String lowerCase = str.toLowerCase(Locale.ROOT);
        i.d(lowerCase, "toLowerCase(...)");
        if (E1.i.f0(lowerCase, "destination", false) || E1.i.f0(lowerCase, "destname", false) || E1.i.f0(lowerCase, "endpoint", false)) {
            return (E1.p.d0(str2, "开往") || E1.p.d0(str2, "往")) ? str2 : "开往".concat(str2);
        }
        if (!E1.i.f0(lowerCase, "nextroad", false)) {
            return str2;
        }
        return "下一站：" + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void flush(boolean z2) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap<String, String> linkedHashMap2;
        Object objK;
        Object objK2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (z2 || jCurrentTimeMillis - lastFlushAt >= 250) {
            lastFlushAt = jCurrentTimeMillis;
            Object obj = lock;
            synchronized (obj) {
                linkedHashMap2 = values;
                linkedHashMap = new LinkedHashMap(linkedHashMap2);
            }
            if (linkedHashMap.isEmpty()) {
                return;
            }
            if (jCurrentTimeMillis - lastValueAt > 30000) {
                synchronized (obj) {
                    linkedHashMap2.clear();
                }
                guideStations = t.f3712d;
                lastSig = "";
                return;
            }
            ArrayList arrayList = new ArrayList(linkedHashMap.size() + 2);
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                i.b(str);
                i.b(str2);
                arrayList.add(chunkOf(str, str2));
            }
            List<String> list = guideStations;
            boolean z3 = list.size() >= 2 && jCurrentTimeMillis - guideAt < 180000;
            if (z3) {
                arrayList.add("共" + list.size() + "站");
            }
            String str3 = pkg;
            if (str3.length() == 0) {
                return;
            }
            try {
                objK = o.f(o.f2647a, str3, arrayList, "navi", null, null, 24);
            } catch (Throwable th) {
                objK = p000a.a.k(th);
            }
            Integer num = null;
            if (objK instanceof h) {
                objK = null;
            }
            p pVar = (p) objK;
            p pVarA = pVar;
            if (pVar == null) {
                return;
            }
            if (z3) {
                String str4 = pVar.f2674c;
                if (str4 != null) {
                    Iterator<String> it = list.iterator();
                    int i2 = 0;
                    while (true) {
                        if (!it.hasNext()) {
                            i2 = -1;
                            break;
                        }
                        String next = it.next();
                        if (i.a(next, str4) || E1.i.f0(next, str4, false) || E1.i.f0(str4, next, false)) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    Integer numValueOf = Integer.valueOf(i2);
                    if (i2 >= 0) {
                        num = numValueOf;
                    }
                }
                pVarA = p.a(pVar, null, null, null, null, null, null, Integer.valueOf(list.size()), null, null, null, null, null, null, null, null, null, false, 0L, null, list, num, 1048447);
            }
            if (pVarA.f2673b == null) {
                return;
            }
            try {
                objK2 = x.f2711a.d(pVarA);
            } catch (Throwable th2) {
                objK2 = p000a.a.k(th2);
            }
            Object obj2 = pVarA;
            if (!(objK2 instanceof h)) {
                obj2 = objK2;
            }
            p pVar2 = (p) obj2;
            String strK0 = l.k0(m.Y(pVar2.f2673b, pVar2.f2674c, pVar2.f2675d, pVar2.f2680j, pVar2.f2676e, pVar2.f2692v, Integer.valueOf(pVar2.f2691u.size())), "|", null, null, null, 62);
            if (strK0.equals(lastSig)) {
                return;
            }
            lastSig = strK0;
            latest = pVar2;
            boolean z4 = I.f2592a;
            String str5 = pVar2.f2673b;
            String str6 = pVar2.f2674c;
            String str7 = pVar2.f2675d;
            H h2 = pVar2.f2680j;
            Integer num2 = pVar2.f2676e;
            int size = pVar2.f2691u.size();
            Integer num3 = pVar2.f2692v;
            Set setKeySet = linkedHashMap.keySet();
            i.d(setKeySet, "<get-keys>(...)");
            String strK1 = l.k0(setKeySet, ",", null, null, null, 62);
            StringBuilder sbI = AbstractC0026n.i("state|line=", str5, "|next=", str6, "|dest=");
            sbI.append(str7);
            sbI.append("|mode=");
            sbI.append(h2);
            sbI.append("|remain=");
            sbI.append(num2);
            sbI.append("|stations=");
            sbI.append(size);
            sbI.append("|idx=");
            sbI.append(num3);
            sbI.append("|keys=");
            sbI.append(strK1);
            I.d("NAV-03", sbI.toString());
            String str8 = pVar2.f2673b;
            String str9 = pVar2.f2674c;
            int size2 = pVar2.f2691u.size();
            Integer num4 = pVar2.f2692v;
            StringBuilder sbI2 = AbstractC0026n.i("state|line=", str8, "|next=", str9, "|stations=");
            sbI2.append(size2);
            sbI2.append("|idx=");
            sbI2.append(num4);
            reportNavi(sbI2.toString());
            if (pVar2.g() || pVar2.f2688r) {
                try {
                    Map map = p016g1.n.f2643a;
                    p016g1.n.b((p) obj2);
                } catch (Throwable th3) {
                    p000a.a.k(th3);
                }
            }
        }
    }

    private final int hookClass(Class<?> cls) {
        Object objK;
        Object objK2;
        Object objK3;
        Object objK4;
        if (!hookedClasses.add(cls.getName())) {
            return 0;
        }
        int i2 = 0;
        for (String str : GUIDE_GETTERS) {
            try {
                Method[] declaredMethods = cls.getDeclaredMethods();
                i.d(declaredMethods, "getDeclaredMethods(...)");
                int i3 = 0;
                for (Method method : declaredMethods) {
                    if (i.a(method.getName(), str)) {
                        i3++;
                    }
                }
                objK3 = Integer.valueOf(i3);
            } catch (Throwable th) {
                objK3 = p000a.a.k(th);
            }
            if (objK3 instanceof h) {
                objK3 = 0;
            }
            int iIntValue = ((Number) objK3).intValue();
            if (iIntValue != 0) {
                try {
                    objK4 = XposedBridge.hookAllMethods(cls, str, guideHook);
                } catch (Throwable th2) {
                    objK4 = p000a.a.k(th2);
                }
                Throwable thA = p025j1.i.a(objK4);
                if (thA != null) {
                    boolean z2 = I.f2592a;
                    String simpleName = cls.getSimpleName();
                    String message = thA.getMessage();
                    StringBuilder sbI = AbstractC0026n.i("hook|fail|", simpleName, "#", str, "|");
                    sbI.append(message);
                    I.a("NAV-05", sbI.toString());
                }
                i2 += iIntValue;
            }
        }
        for (String str2 : VALUE_GETTERS) {
            try {
                Method[] declaredMethods2 = cls.getDeclaredMethods();
                i.d(declaredMethods2, "getDeclaredMethods(...)");
                int i4 = 0;
                for (Method method2 : declaredMethods2) {
                    if (i.a(method2.getName(), str2)) {
                        i4++;
                    }
                }
                objK = Integer.valueOf(i4);
            } catch (Throwable th3) {
                objK = p000a.a.k(th3);
            }
            if (objK instanceof h) {
                objK = 0;
            }
            int iIntValue2 = ((Number) objK).intValue();
            if (iIntValue2 != 0) {
                try {
                    objK2 = XposedBridge.hookAllMethods(cls, str2, valueHook);
                } catch (Throwable th4) {
                    objK2 = p000a.a.k(th4);
                }
                Throwable thA2 = p025j1.i.a(objK2);
                if (thA2 != null) {
                    boolean z3 = I.f2592a;
                    String simpleName2 = cls.getSimpleName();
                    String message2 = thA2.getMessage();
                    StringBuilder sbI2 = AbstractC0026n.i("hook|fail|", simpleName2, "#", str2, "|");
                    sbI2.append(message2);
                    I.a("NAV-05", sbI2.toString());
                }
                i2 += iIntValue2;
            }
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void install$lambda$1() {
        NaviBridge naviBridge = INSTANCE;
        try {
            Thread.sleep(1500L);
            naviBridge.scan();
        } catch (Throwable th) {
            p000a.a.k(th);
        }
    }

    private final boolean looksNavi(String str) {
        String strX0 = E1.i.x0(str);
        if (strX0.length() == 0 || E1.i.g0(strX0, '$') || strX0.length() > 32) {
            return false;
        }
        String lowerCase = str.toLowerCase(Locale.ROOT);
        i.d(lowerCase, "toLowerCase(...)");
        return E1.i.f0(lowerCase, "navi", false) || E1.i.f0(lowerCase, "guide", false) || E1.i.f0(lowerCase, "route", false) || E1.i.f0(lowerCase, "transit", false);
    }

    private final void reportNavi(String str) {
        try {
            D d2 = D.f2571a;
            D.f("navi_direct", "pkg=" + pkg + "|" + str);
        } catch (Throwable th) {
            p000a.a.k(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1, types: [int] */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3, types: [int] */
    /* JADX WARN: Type inference failed for: r16v4 */
    /* JADX WARN: Type inference failed for: r4v3, types: [int] */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v8 */
    private final void scan() {
        Object objK;
        Object objK2;
        Object objK3;
        boolean z2;
        char c2;
        int iHookClass;
        ClassLoader classLoader = loader;
        if (classLoader == null) {
            return;
        }
        try {
            objK = AndroidAppHelper.currentApplication();
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        List<String> listClassNames = DexScan.INSTANCE.classNames((Application) objK, classLoader);
        if (listClassNames.isEmpty()) {
            boolean z3 = I.f2592a;
            I.d("NAV-09", "scan|empty|pkg=" + pkg);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        char c3 = '\f';
        ArrayList arrayList = new ArrayList(12);
        boolean z4 = false;
        int i2 = 0;
        int i3 = 0;
        for (String str : listClassNames) {
            if (i3 >= MAX_HOOK_CLASSES) {
                break;
            }
            if (looksNavi(str)) {
                int i4 = i2 + 1;
                try {
                    objK2 = Class.forName(str, z4, classLoader);
                } catch (Throwable th2) {
                    objK2 = p000a.a.k(th2);
                }
                if (objK2 instanceof h) {
                    objK2 = null;
                }
                Class<?> cls = (Class) objK2;
                if (cls == null) {
                    z2 = z4;
                    c2 = c3;
                } else {
                    try {
                        Method[] declaredMethods = cls.getDeclaredMethods();
                        i.d(declaredMethods, "getDeclaredMethods(...)");
                        int length = declaredMethods.length;
                        boolean z5 = z4;
                        ?? r16 = z5;
                        ?? r4 = z5;
                        while (r4 < length) {
                            if (ALL_GETTERS.contains(declaredMethods[r4].getName())) {
                                r16++;
                            }
                            r4++;
                            r16 = r16;
                        }
                        objK3 = Integer.valueOf((int) r16);
                    } catch (Throwable th3) {
                        objK3 = p000a.a.k(th3);
                    }
                    z2 = false;
                    if (objK3 instanceof h) {
                        objK3 = 0;
                    }
                    if (((Number) objK3).intValue() < 2 || (iHookClass = hookClass(cls)) <= 0) {
                        c2 = '\f';
                    } else {
                        i3++;
                        c2 = '\f';
                        if (arrayList.size() < 12) {
                            arrayList.add(cls.getSimpleName() + "(" + iHookClass + ")");
                        }
                    }
                }
                c3 = c2;
                i2 = i4;
                z4 = z2;
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (i3 <= 0) {
            boolean z6 = I.f2592a;
            I.d("NAV-09", "scan|miss|classes=" + listClassNames.size() + "|probed=" + i2 + "|ms=" + jCurrentTimeMillis2 + "|pkg=" + pkg);
            reportNavi(AbstractC0026n.g("scan|miss|classes=", listClassNames.size(), "|probed=", i2));
            return;
        }
        boolean z7 = I.f2592a;
        I.d("NAV-02", "scan|ok|classes=" + listClassNames.size() + "|probed=" + i2 + "|hooked=" + i3 + "|ms=" + jCurrentTimeMillis2 + "|" + l.k0(arrayList, ",", null, null, null, 62));
        String strK0 = l.k0(arrayList, ",", null, null, null, 62);
        StringBuilder sb = new StringBuilder("scan|ok|hooked=");
        sb.append(i3);
        sb.append("|probed=");
        sb.append(i2);
        sb.append("|");
        sb.append(strK0);
        reportNavi(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String stationNameOf(Object obj) {
        Object objK;
        String string;
        int length;
        Iterator<String> it = NAME_GETTERS.iterator();
        while (true) {
            if (!it.hasNext()) {
                return null;
            }
            try {
                Object objInvoke = obj.getClass().getMethod(it.next(), null).invoke(obj, null);
                objK = objInvoke instanceof String ? (String) objInvoke : null;
            } catch (Throwable th) {
                objK = p000a.a.k(th);
            }
            String str = (String) (objK instanceof h ? null : objK);
            if (str != null && 2 <= (length = (string = E1.i.A0(str).toString()).length()) && length < 15) {
                for (int i2 = 0; i2 < string.length(); i2++) {
                    if (!Character.isDigit(string.charAt(i2))) {
                    }
                }
                return string;
            }
        }
    }

    public final boolean active() {
        return latest != null || guideStations.size() >= 2;
    }

    public final void install(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        int iHookClass;
        int i2 = 0;
        i.e(loadPackageParam, "lpparam");
        List list = C0128b.f2601a;
        if (!C0128b.f) {
            boolean z2 = I.f2592a;
            I.d("NAV-00", "install|skip|bridge_off|pkg=" + loadPackageParam.packageName);
            return;
        }
        pkg = loadPackageParam.packageName;
        loader = loadPackageParam.classLoader;
        int i3 = 0;
        int i4 = 0;
        for (String str : KNOWN_CLASSES) {
            Class<?> clsFindClassIfExists = XposedHelpers.findClassIfExists(str, loadPackageParam.classLoader);
            if (clsFindClassIfExists != null && (iHookClass = hookClass(clsFindClassIfExists)) > 0) {
                i3++;
                i4 += iHookClass;
                boolean z3 = I.f2592a;
                I.d("NAV-01", "hit|" + str + "|methods=" + iHookClass);
            }
        }
        boolean z4 = I.f2592a;
        String str2 = pkg;
        List<String> list2 = KNOWN_CLASSES;
        I.d("NAV-00", "install|pkg=" + str2 + "|known=" + i3 + "/" + list2.size() + "|methods=" + i4);
        int size = list2.size();
        StringBuilder sb = new StringBuilder("install|known=");
        sb.append(i3);
        sb.append("/");
        sb.append(size);
        sb.append("|methods=");
        sb.append(i4);
        reportNavi(sb.toString());
        if (i3 == 0) {
            Thread thread = new Thread(new a(i2));
            thread.setName("subwayisland-navi-scan");
            thread.setDaemon(true);
            thread.setPriority(1);
            thread.start();
        }
    }

    public final p latest() {
        p pVar = latest;
        if (pVar != null && System.currentTimeMillis() - pVar.f2689s <= 20000) {
            return pVar;
        }
        return null;
    }

    public final void reset() {
        synchronized (lock) {
            values.clear();
        }
        guideStations = t.f3712d;
        guideAt = 0L;
        lastSig = "";
        latest = null;
    }

    public final List<String> stations() {
        return guideStations;
    }
}
