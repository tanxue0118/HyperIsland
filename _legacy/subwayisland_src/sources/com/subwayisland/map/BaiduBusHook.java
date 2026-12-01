package com.subwayisland.map;

import C.AbstractC0026n;
import E1.d;
import E1.e;
import E1.i;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import p016g1.H;
import p016g1.I;
import p016g1.n;
import p016g1.p;
import p025j1.h;
import p028k1.l;
import p028k1.t;

/* JADX INFO: loaded from: classes.dex */
public final class BaiduBusHook {
    private static final String GUIDE = "r1.a";
    private static final String OEM = "com.baidu.baidumaps.route.busnavi.util.OEMUtil";
    private static final String REMIND = "com.baidu.baidumaps.route.bus.reminder.strategy.BusNaviRemindStrategy2";
    private static ClassLoader classLoader;
    private static long lastAt;
    private static volatile p latest;
    private static volatile long latestAt;
    private static boolean remindHit;
    private static boolean subway;
    public static final BaiduBusHook INSTANCE = new BaiduBusHook();
    private static List<String> stations = t.f3712d;
    private static String line = "";
    private static String direction = "";
    private static String current = "";
    private static int remain = -1;
    private static int waitMinutes = -1;
    private static String exitPort = "";
    private static String walkTo = "";
    private static int lastIdx = -1;
    private static String lastSig = "";
    public static final int $stable = 8;

    private BaiduBusHook() {
    }

    private final boolean bool(Object obj, String str) {
        Object objInvoke = invoke(obj, str);
        Boolean bool = objInvoke instanceof Boolean ? (Boolean) objInvoke : null;
        if (bool != null) {
            return bool.booleanValue();
        }
        return false;
    }

    private final String cleanExit(String str) {
        String string = i.A0(E1.p.c0(E1.p.c0(E1.p.c0(i.A0(str).toString(), "(", ""), ")", ""), "出", "")).toString();
        if (string.length() == 0) {
            return "";
        }
        if (string.endsWith("口")) {
            return string;
        }
        for (int i2 = 0; i2 < string.length(); i2++) {
            if (!Character.isDigit(string.charAt(i2))) {
                return string;
            }
        }
        return string.concat("号口");
    }

    private final String enumName(Object obj) {
        Object objK;
        try {
            w1.i.b(obj);
            Object objInvoke = obj.getClass().getMethod("name", null).invoke(obj, null);
            w1.i.c(objInvoke, "null cannot be cast to non-null type kotlin.String");
            objK = (String) objInvoke;
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        if (objK instanceof h) {
            objK = "";
        }
        return (String) objK;
    }

    private final void fillLine(Object obj, Object obj2, Object obj3) {
        Object objInvokeStatic = invokeStatic(OEM, "getInstance");
        if (objInvokeStatic == null || obj3 == null || obj == null) {
            return;
        }
        String strText = text(invoke2(objInvokeStatic, "getLineNameDesc", obj3, obj));
        if (!i.o0(strText)) {
            line = i.A0(E1.p.c0(E1.p.c0(strText, "乘坐", ""), "乘", "")).toString();
        }
        String strText2 = text(invoke2(objInvokeStatic, "getDirectionDesc", obj3, obj));
        if (!i.o0(strText2)) {
            direction = strText2;
        }
        if (i.f0(line, "号线", false) || E1.p.Z(line, "线")) {
            subway = true;
        }
    }

    private final Class<?> findClass(String str, ClassLoader classLoader2) {
        Object objK;
        if (classLoader2 == null) {
            try {
                classLoader2 = classLoader;
            } catch (Throwable th) {
                objK = p000a.a.k(th);
            }
        }
        objK = Class.forName(str, false, classLoader2);
        if (objK instanceof h) {
            objK = null;
        }
        return (Class) objK;
    }

    private final boolean hasMethod(Object obj, String str) {
        Object objK;
        Object objK2;
        boolean z2;
        if (obj == null) {
            return false;
        }
        try {
            Method method = obj.getClass().getMethod(str, null);
            method.setAccessible(true);
            objK = method;
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        if (objK instanceof h) {
            try {
                Method[] declaredMethods = obj.getClass().getDeclaredMethods();
                w1.i.d(declaredMethods, "getDeclaredMethods(...)");
                int length = declaredMethods.length;
                int i2 = 0;
                while (true) {
                    if (i2 >= length) {
                        z2 = false;
                        break;
                    }
                    Method method2 = declaredMethods[i2];
                    if (w1.i.a(method2.getName(), str) && method2.getParameterCount() == 0) {
                        z2 = true;
                        break;
                    }
                    i2++;
                }
                objK2 = Boolean.valueOf(z2);
            } catch (Throwable th2) {
                objK2 = p000a.a.k(th2);
            }
            Object obj2 = Boolean.FALSE;
            if (objK2 instanceof h) {
                objK2 = obj2;
            }
            if (!((Boolean) objK2).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    private final boolean hookEnd(ClassLoader classLoader2) {
        XC_MethodHook.Unhook unhookK;
        XC_MethodHook.Unhook unhookK2;
        Class<?> clsFindClass = findClass(GUIDE, classLoader2);
        boolean z2 = false;
        if (clsFindClass == null) {
            return false;
        }
        p028k1.b bVarG = w1.i.g(clsFindClass.getDeclaredMethods());
        while (bVarG.hasNext()) {
            Method method = (Method) bVarG.next();
            String name = method.getName();
            if (w1.i.a(name, "onNavEnd")) {
                try {
                    method.setAccessible(true);
                    unhookK = XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.subwayisland.map.BaiduBusHook$hookEnd$1$1
                        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                            w1.i.e(methodHookParam, "param");
                            boolean z3 = I.f2592a;
                            I.d("BD-06", "nav_end|line=" + BaiduBusHook.line + "|stations=" + BaiduBusHook.stations.size());
                            this.$this_runCatching.publishState(true);
                        }
                    });
                } catch (Throwable th) {
                    unhookK = p000a.a.k(th);
                }
                Throwable thA = p025j1.i.a(unhookK);
                if (thA != null) {
                    I.b("BD-06", "hook|onNavEnd|fail", thA);
                }
            } else if (w1.i.a(name, "onBusNavMgs")) {
                try {
                    method.setAccessible(true);
                    unhookK2 = XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.subwayisland.map.BaiduBusHook$hookEnd$3$1
                        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                            w1.i.e(methodHookParam, "param");
                            BaiduBusHook baiduBusHook = this.$this_runCatching;
                            Object[] objArr = methodHookParam.args;
                            w1.i.d(objArr, "args");
                            for (Object obj : objArr) {
                                if (obj != null) {
                                    baiduBusHook.onGuide(obj);
                                }
                            }
                            obj = null;
                            baiduBusHook.onGuide(obj);
                        }
                    });
                } catch (Throwable th2) {
                    unhookK2 = p000a.a.k(th2);
                }
                Throwable thA2 = p025j1.i.a(unhookK2);
                if (thA2 != null) {
                    I.b("BD-07", "hook|onBusNavMgs|fail", thA2);
                }
            }
            z2 = true;
        }
        return z2;
    }

    private final boolean hookRemind(ClassLoader classLoader2) {
        XC_MethodHook.Unhook unhookK;
        Class<?> clsFindClass = findClass(REMIND, classLoader2);
        boolean z2 = false;
        if (clsFindClass == null) {
            I.d("BD-01", "miss|com.baidu.baidumaps.route.bus.reminder.strategy.BusNaviRemindStrategy2");
            return false;
        }
        p028k1.b bVarG = w1.i.g(clsFindClass.getDeclaredMethods());
        while (bVarG.hasNext()) {
            Method method = (Method) bVarG.next();
            if (w1.i.a(method.getName(), "doRemind") && method.getParameterTypes().length >= 3) {
                z2 = true;
                try {
                    method.setAccessible(true);
                    unhookK = XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.subwayisland.map.BaiduBusHook$hookRemind$1$1
                        public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                            w1.i.e(methodHookParam, "param");
                            BaiduBusHook baiduBusHook = this.$this_runCatching;
                            Object[] objArr = methodHookParam.args;
                            w1.i.d(objArr, "args");
                            baiduBusHook.onRemind(objArr);
                        }
                    });
                } catch (Throwable th) {
                    unhookK = p000a.a.k(th);
                }
                Throwable thA = p025j1.i.a(unhookK);
                if (thA != null) {
                    I.b("BD-01", "hook|doRemind|fail", thA);
                }
            }
        }
        if (!z2) {
            boolean z3 = I.f2592a;
            I.d("BD-01", "miss|doRemind|sig=" + clsFindClass.getDeclaredMethods().length);
        }
        return z2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0026  */
    private final Integer indexOfCurrent() {
        Integer numValueOf;
        String str = current;
        List<String> list = stations;
        int i2 = lastIdx;
        w1.i.e(str, "current");
        w1.i.e(list, "stations");
        String string = i.A0(str).toString();
        if (string.length() == 0 || list.isEmpty()) {
            numValueOf = null;
        } else {
            if (i2 < 0 || i2 >= list.size()) {
                i2 = -1;
            }
            int iIndexOf = list.indexOf(string);
            if (iIndexOf < 0) {
                numValueOf = Integer.valueOf(i2);
                if (i2 < 0) {
                    numValueOf = null;
                }
            } else {
                numValueOf = (i2 < 0 || iIndexOf >= i2) ? Integer.valueOf(iIndexOf) : Integer.valueOf(i2);
            }
        }
        if (numValueOf == null) {
            return null;
        }
        lastIdx = numValueOf.intValue();
        return numValueOf;
    }

    /* JADX INFO: renamed from: int, reason: not valid java name */
    private final int m2int(Object obj, String str, int i2) {
        Object objInvoke = invoke(obj, str);
        Number number = objInvoke instanceof Number ? (Number) objInvoke : null;
        return number != null ? number.intValue() : i2;
    }

    private final Object invoke(Object obj, String str) {
        Object objK;
        if (obj == null) {
            return null;
        }
        try {
            Method method = obj.getClass().getMethod(str, null);
            w1.i.d(method, "getMethod(...)");
            method.setAccessible(true);
            objK = method.invoke(obj, null);
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        if (objK instanceof h) {
            return null;
        }
        return objK;
    }

    private final Object invoke2(Object obj, String str, Object obj2, Object obj3) {
        Object objK;
        Method method;
        try {
            w1.i.b(obj);
            Method[] methods = obj.getClass().getMethods();
            w1.i.d(methods, "getMethods(...)");
            int length = methods.length;
            int i2 = 0;
            int i3 = 0;
            while (true) {
                if (i3 >= length) {
                    method = null;
                    break;
                }
                method = methods[i3];
                if (w1.i.a(method.getName(), str) && method.getParameterCount() == 2 && method.getParameterTypes()[0].isInstance(obj2) && method.getParameterTypes()[1].isInstance(obj3)) {
                    break;
                }
                i3++;
            }
            if (method == null) {
                Method[] methods2 = obj.getClass().getMethods();
                w1.i.d(methods2, "getMethods(...)");
                int length2 = methods2.length;
                while (true) {
                    if (i2 >= length2) {
                        method = null;
                        break;
                    }
                    Method method2 = methods2[i2];
                    if (w1.i.a(method2.getName(), str) && method2.getParameterCount() == 2) {
                        method = method2;
                        break;
                    }
                    i2++;
                }
            }
            if (method != null) {
                method.setAccessible(true);
                objK = method.invoke(obj, obj2, obj3);
            } else {
                objK = null;
            }
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        if (objK instanceof h) {
            return null;
        }
        return objK;
    }

    private final Object invokeStatic(String str, String str2) {
        Object objK;
        try {
            Class<?> clsFindClass = findClass(str, null);
            if (clsFindClass == null) {
                return null;
            }
            Method method = clsFindClass.getMethod(str2, null);
            method.setAccessible(true);
            objK = method.invoke(null, null);
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        if (objK instanceof h) {
            return null;
        }
        return objK;
    }

    private final int minutesOf(String str) {
        String str2;
        Integer numE0;
        Pattern patternCompile = Pattern.compile("(\\d{1,3})");
        w1.i.d(patternCompile, "compile(...)");
        w1.i.e(str, "input");
        Matcher matcher = patternCompile.matcher(str);
        w1.i.d(matcher, "matcher(...)");
        e eVar = !matcher.find(0) ? null : new e(matcher, str);
        if (eVar == null || (str2 = (String) ((d) eVar.a()).get(1)) == null || (numE0 = E1.p.e0(str2)) == null) {
            return -1;
        }
        return numE0.intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onGuide(Object obj) {
        int iM2int;
        int iMinutesOf;
        if (obj != null && (iM2int = m2int(obj, "getStatus", -1)) >= 0) {
            String str = str(obj, "getLineName");
            if (i.o0(str)) {
                str = INSTANCE.str(obj, "getLineNameDesc");
            }
            if (!i.o0(str) && !remindHit) {
                line = i.A0(E1.p.c0(E1.p.c0(str, "乘坐", ""), "乘", "")).toString();
            }
            String str2 = str(obj, "getDirectionDesc");
            if (!i.o0(str2)) {
                direction = str2;
            }
            if (bool(obj, "getIsSubWay")) {
                subway = true;
            }
            if (!remindHit) {
                String str3 = str(obj, "getStationName");
                if (!i.o0(str3)) {
                    current = str3;
                }
                int iM2int2 = m2int(obj, "getRemainStopCount", -1);
                if (iM2int2 >= 0) {
                    remain = iM2int2;
                }
            }
            if (iM2int == 0) {
                walkTo = "";
                publishState(true);
                return;
            }
            if (iM2int != 1) {
                if (iM2int == 2) {
                    waitMinutes = -1;
                } else if (iM2int == 4) {
                    walkTo = walkDesc(str(obj, "getWalkToEndDesc"), str(obj, "getmExitPort"));
                    waitMinutes = -1;
                } else if (iM2int != 5) {
                    if (iM2int == 7 && (iMinutesOf = minutesOf(str(obj, "getWaiteTime"))) > 0) {
                        waitMinutes = iMinutesOf;
                    }
                    walkTo = "";
                } else {
                    String strCleanExit = cleanExit(str(obj, "getmExitPort"));
                    if (!i.o0(strCleanExit)) {
                        exitPort = strCleanExit;
                    }
                    walkTo = "";
                    waitMinutes = -1;
                }
            } else if (!remindHit) {
                String str4 = str(obj, "getNaviStartDesc");
                if (i.f0(str4, "步行至", false)) {
                    walkTo = str4;
                    current = i.A0(i.w0(str4, "步行至", str4)).toString();
                }
            }
            publishState(iM2int == 5 && remain <= 0);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onRemind(Object[] objArr) {
        Object obj;
        Object obj2;
        Object obj3;
        remindHit = true;
        int length = objArr.length;
        int i2 = 0;
        while (true) {
            obj = null;
            if (i2 >= length) {
                obj2 = null;
                break;
            }
            obj2 = objArr[i2];
            if (INSTANCE.hasMethod(obj2, "getBusStationBeanList")) {
                break;
            } else {
                i2++;
            }
        }
        int length2 = objArr.length;
        int i3 = 0;
        while (true) {
            if (i3 >= length2) {
                obj3 = null;
                break;
            }
            obj3 = objArr[i3];
            if (INSTANCE.hasMethod(obj3, "getRemainStopCountInStep")) {
                break;
            } else {
                i3++;
            }
        }
        if (obj3 == null) {
            for (Object obj4 : objArr) {
                if (INSTANCE.hasMethod(obj4, "isWaitingStatus")) {
                    obj = obj4;
                    break;
                }
            }
        } else {
            obj = obj3;
        }
        List<String> listStationList = stationList(obj2);
        if (!listStationList.isEmpty()) {
            boolean zSameEnds = sameEnds(listStationList, stations);
            if (listStationList.size() >= stations.size() || !zSameEnds) {
                if (!listStationList.equals(stations)) {
                    boolean z2 = I.f2592a;
                    I.a("BD-03", "stations|n=" + listStationList.size() + "|first=" + l.g0(listStationList) + "|last=" + l.l0(listStationList));
                }
                if (!zSameEnds) {
                    resetTrip();
                }
                stations = listStationList;
            }
        }
        if (stations.isEmpty()) {
            return;
        }
        boolean zBool = bool(obj, "isWaitingStatus");
        Object objInvoke = invoke(obj, zBool ? "getWaitingStationBean" : "getBindStationBean");
        String str = str(objInvoke, "getName");
        if (!i.o0(str)) {
            current = str;
        }
        if (objInvoke != null && !zBool) {
            walkTo = "";
        }
        int iM2int = m2int(obj, "getRemainStopCountInStep", -1);
        if (iM2int >= 0) {
            remain = iM2int;
        }
        fillLine(obj2, obj, objInvoke);
        publishState(E1.p.d0(enumName(invoke(objInvoke, "getBindStatus4DuHelper")), "ARRIVE") && remain <= 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:26:0x0064 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:30:0x006e  */
    /* JADX WARN: Code duplicated, block: B:33:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:38:0x00dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:44:0x011f  */
    /* JADX WARN: Code duplicated, block: B:45:0x0121  */
    /* JADX WARN: Code duplicated, block: B:48:0x012a  */
    /* JADX WARN: Code duplicated, block: B:49:0x012d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0139  */
    /* JADX WARN: Code duplicated, block: B:54:0x0141  */
    /* JADX WARN: Code duplicated, block: B:57:0x0151  */
    /* JADX WARN: Code duplicated, block: B:58:0x0154  */
    /* JADX WARN: Code duplicated, block: B:61:0x015a  */
    /* JADX WARN: Code duplicated, block: B:63:0x015f  */
    /* JADX WARN: Code duplicated, block: B:66:0x016c  */
    /* JADX WARN: Code duplicated, block: B:67:0x016f  */
    /* JADX WARN: Code duplicated, block: B:70:0x0179  */
    /* JADX WARN: Code duplicated, block: B:71:0x017c  */
    public final void publishState(boolean z2) {
        Integer num;
        Integer numValueOf;
        int i2;
        Integer num2;
        String str;
        long jCurrentTimeMillis;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        int size;
        Integer numValueOf2;
        Integer num3;
        H h2;
        String str7;
        String str8;
        String str9;
        String str10;
        if (stations.isEmpty() && i.o0(current)) {
            return;
        }
        Integer numIndexOfCurrent = indexOfCurrent();
        List<String> list = stations;
        int i3 = remain;
        w1.i.e(list, "stations");
        if (i3 < 0) {
            if (numIndexOfCurrent != null && list.size() >= 3) {
                B1.d dVar = new B1.d(0, list.size() - 1, 1);
                int iIntValue = numIndexOfCurrent.intValue();
                if (iIntValue >= 0 && iIntValue <= dVar.f262e) {
                    int size2 = (list.size() - 1) - numIndexOfCurrent.intValue();
                    numValueOf = Integer.valueOf(size2 >= 0 ? size2 : 0);
                }
                i2 = waitMinutes;
                Integer numValueOf3 = Integer.valueOf(i2);
                if (i2 > 0 || !(numIndexOfCurrent == null || numIndexOfCurrent.intValue() == 0)) {
                    num2 = null;
                } else {
                    num2 = numValueOf3;
                }
                str = line + "|" + current + "|" + num + "|" + stations.size() + "|" + numIndexOfCurrent + "|" + z2 + "|" + walkTo + "|" + exitPort + "|" + num2;
                jCurrentTimeMillis = System.currentTimeMillis();
                if (w1.i.a(str, lastSig) || jCurrentTimeMillis - lastAt >= 800) {
                    lastSig = str;
                    lastAt = jCurrentTimeMillis;
                    if (numIndexOfCurrent != null && num != null && (stations.size() - 1) - numIndexOfCurrent.intValue() != num.intValue()) {
                        boolean z3 = I.f2592a;
                        I.a("BD-05", "mismatch|idx=" + numIndexOfCurrent + "|remain=" + num + "|n=" + stations.size());
                    }
                    str2 = line;
                    if (i.o0(str2)) {
                        str3 = null;
                    } else {
                        str3 = str2;
                    }
                    str4 = current;
                    if (i.o0(str4)) {
                        str5 = null;
                    } else {
                        str5 = str4;
                    }
                    str6 = (String) l.m0(stations);
                    if (str6 == null) {
                        str6 = direction;
                        if (i.o0(str6)) {
                            str6 = null;
                        }
                    }
                    String str11 = str6;
                    size = stations.size();
                    numValueOf2 = Integer.valueOf(size);
                    if (size >= 2) {
                        num3 = numValueOf2;
                    } else {
                        num3 = null;
                    }
                    if (subway) {
                        h2 = H.f2590d;
                    } else {
                        h2 = H.f2591e;
                    }
                    H h3 = h2;
                    List<String> list2 = stations;
                    str7 = walkTo;
                    if (i.o0(str7)) {
                        str8 = null;
                    } else {
                        str8 = str7;
                    }
                    str9 = exitPort;
                    if (i.o0(str9)) {
                        str10 = null;
                    } else {
                        str10 = str9;
                    }
                    Integer num4 = num2;
                    p pVar = new p("com.baidu.BaiduMap", str3, str5, str11, num, null, null, num3, null, h3, null, null, null, null, str8, str10, num4, z2, 0L, "hook", list2, numIndexOfCurrent, 277856);
                    n.b(pVar);
                    latest = pVar;
                    latestAt = jCurrentTimeMillis;
                    boolean z4 = I.f2592a;
                    String str12 = line;
                    String str13 = current;
                    int i4 = remain;
                    int size3 = stations.size();
                    String str14 = walkTo;
                    String str15 = exitPort;
                    StringBuilder sbI = AbstractC0026n.i("pub|line=", str12, "|cur=", str13, "|remain=");
                    sbI.append(i4);
                    sbI.append("|n=");
                    sbI.append(size3);
                    sbI.append("|idx=");
                    sbI.append(numIndexOfCurrent);
                    sbI.append("|end=");
                    sbI.append(z2);
                    sbI.append("|walk=");
                    sbI.append(str14);
                    sbI.append("|exit=");
                    sbI.append(str15);
                    sbI.append("|wait=");
                    sbI.append(num4);
                    I.a("BD-04", sbI.toString());
                }
                return;
            }
            num = null;
            i2 = waitMinutes;
            Integer numValueOf4 = Integer.valueOf(i2);
            if (i2 > 0) {
                num2 = null;
            } else {
                num2 = null;
            }
            str = line + "|" + current + "|" + num + "|" + stations.size() + "|" + numIndexOfCurrent + "|" + z2 + "|" + walkTo + "|" + exitPort + "|" + num2;
            jCurrentTimeMillis = System.currentTimeMillis();
            if (w1.i.a(str, lastSig)) {
            }
            lastSig = str;
            lastAt = jCurrentTimeMillis;
            if (numIndexOfCurrent != null) {
                boolean z5 = I.f2592a;
                I.a("BD-05", "mismatch|idx=" + numIndexOfCurrent + "|remain=" + num + "|n=" + stations.size());
            }
            str2 = line;
            if (i.o0(str2)) {
                str3 = null;
            } else {
                str3 = str2;
            }
            str4 = current;
            if (i.o0(str4)) {
                str5 = null;
            } else {
                str5 = str4;
            }
            str6 = (String) l.m0(stations);
            if (str6 == null) {
                str6 = direction;
                if (i.o0(str6)) {
                    str6 = null;
                }
            }
            String str16 = str6;
            size = stations.size();
            numValueOf2 = Integer.valueOf(size);
            if (size >= 2) {
                num3 = numValueOf2;
            } else {
                num3 = null;
            }
            if (subway) {
                h2 = H.f2590d;
            } else {
                h2 = H.f2591e;
            }
            H h4 = h2;
            List<String> list3 = stations;
            str7 = walkTo;
            if (i.o0(str7)) {
                str8 = null;
            } else {
                str8 = str7;
            }
            str9 = exitPort;
            if (i.o0(str9)) {
                str10 = null;
            } else {
                str10 = str9;
            }
            Integer num5 = num2;
            p pVar2 = new p("com.baidu.BaiduMap", str3, str5, str16, num, null, null, num3, null, h4, null, null, null, null, str8, str10, num5, z2, 0L, "hook", list3, numIndexOfCurrent, 277856);
            n.b(pVar2);
            latest = pVar2;
            latestAt = jCurrentTimeMillis;
            boolean z6 = I.f2592a;
            String str17 = line;
            String str18 = current;
            int i5 = remain;
            int size4 = stations.size();
            String str19 = walkTo;
            String str110 = exitPort;
            StringBuilder sbI2 = AbstractC0026n.i("pub|line=", str17, "|cur=", str18, "|remain=");
            sbI2.append(i5);
            sbI2.append("|n=");
            sbI2.append(size4);
            sbI2.append("|idx=");
            sbI2.append(numIndexOfCurrent);
            sbI2.append("|end=");
            sbI2.append(z2);
            sbI2.append("|walk=");
            sbI2.append(str19);
            sbI2.append("|exit=");
            sbI2.append(str110);
            sbI2.append("|wait=");
            sbI2.append(num5);
            I.a("BD-04", sbI2.toString());
        }
        numValueOf = Integer.valueOf(i3);
        num = numValueOf;
        i2 = waitMinutes;
        Integer numValueOf5 = Integer.valueOf(i2);
        if (i2 > 0) {
            num2 = null;
        } else {
            num2 = null;
        }
        str = line + "|" + current + "|" + num + "|" + stations.size() + "|" + numIndexOfCurrent + "|" + z2 + "|" + walkTo + "|" + exitPort + "|" + num2;
        jCurrentTimeMillis = System.currentTimeMillis();
        if (w1.i.a(str, lastSig)) {
        }
        lastSig = str;
        lastAt = jCurrentTimeMillis;
        if (numIndexOfCurrent != null) {
            boolean z7 = I.f2592a;
            I.a("BD-05", "mismatch|idx=" + numIndexOfCurrent + "|remain=" + num + "|n=" + stations.size());
        }
        str2 = line;
        if (i.o0(str2)) {
            str3 = null;
        } else {
            str3 = str2;
        }
        str4 = current;
        if (i.o0(str4)) {
            str5 = null;
        } else {
            str5 = str4;
        }
        str6 = (String) l.m0(stations);
        if (str6 == null) {
            str6 = direction;
            if (i.o0(str6)) {
                str6 = null;
            }
        }
        String str111 = str6;
        size = stations.size();
        numValueOf2 = Integer.valueOf(size);
        if (size >= 2) {
            num3 = numValueOf2;
        } else {
            num3 = null;
        }
        if (subway) {
            h2 = H.f2590d;
        } else {
            h2 = H.f2591e;
        }
        H h5 = h2;
        List<String> list4 = stations;
        str7 = walkTo;
        if (i.o0(str7)) {
            str8 = null;
        } else {
            str8 = str7;
        }
        str9 = exitPort;
        if (i.o0(str9)) {
            str10 = null;
        } else {
            str10 = str9;
        }
        Integer num6 = num2;
        p pVar3 = new p("com.baidu.BaiduMap", str3, str5, str111, num, null, null, num3, null, h5, null, null, null, null, str8, str10, num6, z2, 0L, "hook", list4, numIndexOfCurrent, 277856);
        n.b(pVar3);
        latest = pVar3;
        latestAt = jCurrentTimeMillis;
        boolean z8 = I.f2592a;
        String str112 = line;
        String str113 = current;
        int i6 = remain;
        int size5 = stations.size();
        String str114 = walkTo;
        String str115 = exitPort;
        StringBuilder sbI3 = AbstractC0026n.i("pub|line=", str112, "|cur=", str113, "|remain=");
        sbI3.append(i6);
        sbI3.append("|n=");
        sbI3.append(size5);
        sbI3.append("|idx=");
        sbI3.append(numIndexOfCurrent);
        sbI3.append("|end=");
        sbI3.append(z2);
        sbI3.append("|walk=");
        sbI3.append(str114);
        sbI3.append("|exit=");
        sbI3.append(str115);
        sbI3.append("|wait=");
        sbI3.append(num6);
        I.a("BD-04", sbI3.toString());
    }

    private final void resetTrip() {
        line = "";
        direction = "";
        current = "";
        remain = -1;
        subway = false;
        waitMinutes = -1;
        exitPort = "";
        walkTo = "";
        lastIdx = -1;
        lastSig = "";
    }

    private final boolean sameEnds(List<String> list, List<String> list2) {
        return list2.isEmpty() || (w1.i.a(l.h0(list), l.h0(list2)) && w1.i.a(l.m0(list), l.m0(list2)));
    }

    private final List<String> stationList(Object obj) {
        Object objInvoke = invoke(obj, "getBusStationBeanList");
        List list = objInvoke instanceof List ? (List) objInvoke : null;
        if (list == null) {
            return t.f3712d;
        }
        ArrayList arrayList = new ArrayList(p028k1.n.b0(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(INSTANCE.str(it.next(), "getName"));
        }
        ArrayList arrayList2 = new ArrayList(arrayList.size());
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            String string = i.A0((String) it2.next()).toString();
            if (string.length() != 0 && (arrayList2.isEmpty() || !w1.i.a(l.l0(arrayList2), string))) {
                arrayList2.add(string);
            }
        }
        return arrayList2;
    }

    private final String str(Object obj, String str) {
        return text(invoke(obj, str));
    }

    private final String text(Object obj) {
        String str = obj instanceof String ? (String) obj : null;
        String string = str != null ? i.A0(str).toString() : null;
        return string == null ? "" : string;
    }

    private final String walkDesc(String str, String str2) {
        String strCleanExit = cleanExit(str2);
        if (i.o0(strCleanExit)) {
            return i.o0(str) ? "步行中" : str;
        }
        return "步行至 " + strCleanExit;
    }

    public final void install(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        w1.i.e(loadPackageParam, "lpparam");
        ClassLoader classLoader2 = loadPackageParam.classLoader;
        classLoader = classLoader2;
        w1.i.b(classLoader2);
        boolean zHookRemind = hookRemind(classLoader2);
        boolean zHookEnd = hookEnd(classLoader2);
        boolean z2 = I.f2592a;
        I.d("BD-00", "install|pkg=" + loadPackageParam.packageName + "|doRemind=" + zHookRemind + "|navEnd=" + zHookEnd);
    }

    public final p latest() {
        p pVar = latest;
        if (pVar == null) {
            return null;
        }
        if (System.currentTimeMillis() - latestAt <= (pVar.f2688r ? 15000L : 180000L)) {
            return pVar;
        }
        latest = null;
        return null;
    }
}
