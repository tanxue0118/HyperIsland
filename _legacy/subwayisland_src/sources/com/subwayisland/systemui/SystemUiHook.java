package com.subwayisland.systemui;

import C.AbstractC0026n;
import E1.p;
import android.app.AndroidAppHelper;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import android.service.notification.NotificationListenerService;
import android.service.notification.StatusBarNotification;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;
import p000a.a;
import p016g1.C0128b;
import p016g1.C0132f;
import p016g1.D;
import p016g1.I;
import p025j1.h;
import p025j1.l;
import p028k1.b;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class SystemUiHook {
    private static volatile boolean appHookInstalled;
    private static volatile boolean genericTried;
    private static volatile boolean listenerActive;
    private static volatile boolean pipelineActive;
    private static volatile boolean pipelineReported;
    private static volatile boolean reconNeeded;
    public static final SystemUiHook INSTANCE = new SystemUiHook();
    private static final String[] PIPELINE_CLASSES = {"com.miui.systemui.notification.MiuiBaseNotifUtil", "miui.systemui.notification.MiuiBaseNotifUtil", "com.android.systemui.statusbar.notification.MiuiBaseNotifUtil", "com.miui.systemui.notification.MiuiNotifUtil"};
    private static final Set<ClassLoader> installedLoaders = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));
    private static final Set<String> hookedListeners = Collections.synchronizedSet(new HashSet());
    public static final int $stable = 8;

    private SystemUiHook() {
    }

    private final void hookApplicationCreate() {
        Object objK;
        if (appHookInstalled) {
            return;
        }
        appHookInstalled = true;
        try {
            XposedHelpers.findAndHookMethod(Application.class, "onCreate", new Object[]{new XC_MethodHook() { // from class: com.subwayisland.systemui.SystemUiHook$hookApplicationCreate$1$1
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    i.e(methodHookParam, "param");
                    Object obj = methodHookParam.thisObject;
                    Application application = obj instanceof Application ? (Application) obj : null;
                    if (application == null) {
                        return;
                    }
                    List list = C0128b.f2601a;
                    C0128b.d(true);
                    NotificationEnricher.INSTANCE.registerReceiverOn(application);
                    D d2 = D.f2571a;
                    D.a(application);
                    d2.e(application);
                    if (SystemUiHook.reconNeeded) {
                        SystemUiHook.reconNeeded = false;
                        this.$this_runCatching.reconSystemUi(application);
                    }
                    if (!this.$this_runCatching.getPipelineActive() && !SystemUiHook.genericTried) {
                        SystemUiHook.genericTried = true;
                        SystemUiHook systemUiHook = this.$this_runCatching;
                        try {
                            ClassLoader classLoader = application.getClassLoader();
                            i.d(classLoader, "getClassLoader(...)");
                            systemUiHook.hookGenericIsland(classLoader);
                        } catch (Throwable th) {
                            a.k(th);
                        }
                    }
                    if (!SystemUiHook.listenerActive) {
                        SystemUiHook systemUiHook2 = this.$this_runCatching;
                        try {
                            ClassLoader classLoader2 = application.getClassLoader();
                            i.d(classLoader2, "getClassLoader(...)");
                            systemUiHook2.hookRealListener(classLoader2);
                        } catch (Throwable th2) {
                            a.k(th2);
                        }
                    }
                    if (SystemUiHook.pipelineReported) {
                        return;
                    }
                    SystemUiHook.pipelineReported = true;
                    D d3 = D.f2571a;
                    int i2 = Build.VERSION.SDK_INT;
                    C0132f c0132f = C0132f.f2619a;
                    D.f("loaded", "api=" + i2 + "|proto=" + C0132f.a(null) + "|island=" + c0132f.b());
                }
            }});
            I.d("HOOK-05", "application|onCreate|ok");
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            I.b("HOOK-05", "application|onCreate|fail", thA);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x0078  */
    private final int hookBySignature(Class<?> cls) {
        int i2;
        Throwable th;
        Object objK;
        try {
            b bVarG = i.g(cls.getDeclaredMethods());
            i2 = 0;
            while (bVarG.hasNext()) {
                try {
                    Method method = (Method) bVarG.next();
                    Class<?>[] parameterTypes = method.getParameterTypes();
                    i.d(parameterTypes, "getParameterTypes(...)");
                    for (Class<?> cls2 : parameterTypes) {
                        if (i.a(cls2, StatusBarNotification.class)) {
                            try {
                                XposedBridge.hookMethod(method, new XC_MethodHook() { // from class: com.subwayisland.systemui.SystemUiHook$hookBySignature$1$2$1
                                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                                        Object obj;
                                        i.e(methodHookParam, "param");
                                        Object[] objArr = methodHookParam.args;
                                        i.d(objArr, "args");
                                        int length = objArr.length;
                                        int i3 = 0;
                                        while (true) {
                                            if (i3 >= length) {
                                                obj = null;
                                                break;
                                            }
                                            obj = objArr[i3];
                                            if (obj instanceof StatusBarNotification) {
                                                break;
                                            } else {
                                                i3++;
                                            }
                                        }
                                        NotificationEnricher.INSTANCE.onSbn(obj instanceof StatusBarNotification ? (StatusBarNotification) obj : null);
                                    }
                                });
                                i2++;
                                break;
                            } catch (Throwable th2) {
                                a.k(th2);
                            }
                        }
                    }
                } catch (Throwable th3) {
                    th = th3;
                    objK = a.k(th);
                    if (p025j1.i.a(objK) != null) {
                        boolean z2 = I.f2592a;
                        I.a("HOOK-09", "signature|fail|".concat(cls.getName()));
                    }
                    return i2;
                }
            }
            if (i2 > 0) {
                boolean z3 = I.f2592a;
                I.d("HOOK-09", "signature|class=" + cls.getName() + "|methods=" + i2);
            }
            objK = l.f3281a;
        } catch (Throwable th4) {
            i2 = 0;
            th = th4;
        }
        if (p025j1.i.a(objK) != null) {
            boolean z4 = I.f2592a;
            I.a("HOOK-09", "signature|fail|".concat(cls.getName()));
        }
        return i2;
    }

    private final int hookEnricher(Class<?> cls, String str) {
        int i2;
        Object objK;
        int i3 = 0;
        try {
            XposedBridge.hookAllMethods(cls, str, new XC_MethodHook() { // from class: com.subwayisland.systemui.SystemUiHook$hookEnricher$1$1
                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    Object obj;
                    i.e(methodHookParam, "param");
                    Object[] objArr = methodHookParam.args;
                    i.d(objArr, "args");
                    int length = objArr.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i4];
                        if (obj instanceof StatusBarNotification) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    NotificationEnricher.INSTANCE.onSbn(obj instanceof StatusBarNotification ? (StatusBarNotification) obj : null);
                }
            });
            Method[] declaredMethods = cls.getDeclaredMethods();
            i.d(declaredMethods, "getDeclaredMethods(...)");
            i2 = 0;
            for (Method method : declaredMethods) {
                if (i.a(method.getName(), str)) {
                    i2++;
                }
            }
            try {
                objK = l.f3281a;
            } catch (Throwable th) {
                th = th;
                i3 = i2;
                i2 = i3;
                objK = a.k(th);
            }
        } catch (Throwable th2) {
            th = th2;
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            I.b("HOOK-01", "pipeline|hook_fail|".concat(cls.getName()), thA);
        }
        return i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hookGenericIsland(ClassLoader classLoader) {
        Object objK;
        int i2;
        try {
            objK = AndroidAppHelper.currentApplication();
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        Application application = (Application) objK;
        if (application == null) {
            return;
        }
        List<String> listClassNames = DexScan.INSTANCE.classNames(application, classLoader);
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listClassNames.iterator();
        while (true) {
            i2 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            String strX0 = E1.i.x0((String) next);
            if (E1.i.f0(strX0, "Focus", false) || E1.i.f0(strX0, "Island", false) || E1.i.f0(strX0, "NotifBean", false) || E1.i.f0(strX0, "NotifUtil", false)) {
                if (!p.d0(strX0, "MiuiFocus")) {
                    arrayList.add(next);
                }
            }
        }
        List listR0 = p028k1.l.r0(40, arrayList);
        if (listR0.isEmpty()) {
            I.a("HOOK-09", "generic|no_candidate|scanned=0");
            return;
        }
        Iterator it2 = listR0.iterator();
        int i3 = 0;
        while (it2.hasNext()) {
            Class<?> clsFindClassIfExists = XposedHelpers.findClassIfExists((String) it2.next(), classLoader);
            if (clsFindClassIfExists != null) {
                int iHookBySignature = hookBySignature(clsFindClassIfExists);
                if (iHookBySignature > 0) {
                    i2++;
                    i3 += iHookBySignature;
                }
                if (i2 >= 6) {
                    break;
                }
            }
        }
        if (i2 <= 0) {
            boolean z2 = I.f2592a;
            I.d("HOOK-09", "generic|none|candidates=" + listR0.size());
            return;
        }
        pipelineActive = true;
        boolean z3 = I.f2592a;
        I.d("HOOK-09", "generic|ok|classes=" + i2 + "|methods=" + i3);
        D d2 = D.f2571a;
        D.f("hook_ok", "generic|classes=" + i2 + "|methods=" + i3);
    }

    private final void hookNotificationListener(ClassLoader classLoader) {
        Class clsFindClassIfExists = XposedHelpers.findClassIfExists("com.android.systemui.statusbar.notification.MiuiNotificationListener", classLoader);
        if (clsFindClassIfExists == null) {
            I.a("HOOK-04", "listener|MiuiNotificationListener|missing");
        } else {
            XposedBridge.hookAllMethods(clsFindClassIfExists, "onNotificationPosted", new XC_MethodHook() { // from class: com.subwayisland.systemui.SystemUiHook.hookNotificationListener.1
                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    Object obj;
                    i.e(methodHookParam, "param");
                    Object[] objArr = methodHookParam.args;
                    i.d(objArr, "args");
                    int length = objArr.length;
                    int i2 = 0;
                    while (true) {
                        if (i2 >= length) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i2];
                        if (obj instanceof StatusBarNotification) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    NotificationEnricher.INSTANCE.onSbn(obj instanceof StatusBarNotification ? (StatusBarNotification) obj : null);
                }
            });
            I.d("HOOK-03", "listener|MiuiNotificationListener|ok");
        }
    }

    private final int hookOnPosted(Class<?> cls) {
        Object objK;
        int i2;
        int i3 = 0;
        try {
            XposedBridge.hookAllMethods(cls, "onNotificationPosted", new XC_MethodHook() { // from class: com.subwayisland.systemui.SystemUiHook$hookOnPosted$1$1
                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    Object obj;
                    i.e(methodHookParam, "param");
                    Object[] objArr = methodHookParam.args;
                    i.d(objArr, "args");
                    int length = objArr.length;
                    int i4 = 0;
                    while (true) {
                        if (i4 >= length) {
                            obj = null;
                            break;
                        }
                        obj = objArr[i4];
                        if (obj instanceof StatusBarNotification) {
                            break;
                        } else {
                            i4++;
                        }
                    }
                    NotificationEnricher.INSTANCE.onSbn(obj instanceof StatusBarNotification ? (StatusBarNotification) obj : null);
                }
            });
            Method[] declaredMethods = cls.getDeclaredMethods();
            i.d(declaredMethods, "getDeclaredMethods(...)");
            i2 = 0;
            for (Method method : declaredMethods) {
                if (i.a(method.getName(), "onNotificationPosted")) {
                    i2++;
                }
            }
            if (i2 > 0) {
                try {
                    boolean z2 = I.f2592a;
                    I.d("HOOK-10", "listener|hooked|" + cls.getName() + "|n=" + i2);
                } catch (Throwable th) {
                    th = th;
                    i3 = i2;
                    objK = a.k(th);
                    i2 = i3;
                }
            }
            objK = l.f3281a;
        } catch (Throwable th2) {
            th = th2;
        }
        if (p025j1.i.a(objK) != null) {
            boolean z3 = I.f2592a;
            I.a("HOOK-10", "listener|hook_fail|".concat(cls.getName()));
        }
        return i2;
    }

    private final boolean hookPipeline(ClassLoader classLoader) {
        String str;
        Class<?> clsFindClassIfExists;
        Object objK;
        Object next;
        Class<?> clsFindClassIfExists2;
        String[] strArr = PIPELINE_CLASSES;
        int length = strArr.length;
        int i2 = 0;
        while (true) {
            if (i2 >= length) {
                str = null;
                clsFindClassIfExists = null;
                break;
            }
            str = strArr[i2];
            clsFindClassIfExists = XposedHelpers.findClassIfExists(str, classLoader);
            if (clsFindClassIfExists != null) {
                break;
            }
            i2++;
        }
        if (clsFindClassIfExists == null) {
            DexScan dexScan = DexScan.INSTANCE;
            try {
                objK = AndroidAppHelper.currentApplication();
            } catch (Throwable th) {
                objK = a.k(th);
            }
            if (objK instanceof h) {
                objK = null;
            }
            Iterator<T> it = dexScan.classNames((Context) objK, classLoader).iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!E1.i.x0((String) next).equals("MiuiBaseNotifUtil"));
            String str2 = (String) next;
            if (str2 != null && (clsFindClassIfExists2 = XposedHelpers.findClassIfExists(str2, classLoader)) != null) {
                clsFindClassIfExists = clsFindClassIfExists2;
                str = str2;
            }
        }
        if (clsFindClassIfExists == null || str == null) {
            boolean z2 = I.f2592a;
            int length2 = PIPELINE_CLASSES.length;
            String simpleName = classLoader.getClass().getSimpleName();
            int i3 = Build.VERSION.SDK_INT;
            I.d("HOOK-02", "pipeline|missing|candidates=" + length2 + "|loader=" + simpleName + "|api=" + i3);
            hookRealListener(classLoader);
            reconNeeded = true;
            D d2 = D.f2571a;
            StringBuilder sb = new StringBuilder("MiuiBaseNotifUtil 未找到|已启用 AOSP 回调兜底|api=");
            sb.append(i3);
            D.f("hook_miss", sb.toString());
            return false;
        }
        int iHookEnricher = hookEnricher(clsFindClassIfExists, "generateInnerNotifBean");
        if (iHookEnricher <= 0 && hookBySignature(clsFindClassIfExists) <= 0) {
            boolean z3 = I.f2592a;
            I.d("HOOK-02", "pipeline|method_missing|class=".concat(str));
            return false;
        }
        pipelineActive = true;
        boolean z4 = I.f2592a;
        if (iHookEnricher < 1) {
            iHookEnricher = 1;
        }
        I.d("HOOK-01", "pipeline|ok|class=" + str + "|overloads=" + iHookEnricher);
        D d3 = D.f2571a;
        String strX0 = E1.i.x0(str);
        C0132f c0132f = C0132f.f2619a;
        D.f("hook_ok", "class=" + strX0 + "|proto=" + C0132f.a(null));
        return true;
    }

    private final void hookPluginFactory(ClassLoader classLoader) {
        Object objK;
        Class clsFindClassIfExists = XposedHelpers.findClassIfExists("com.android.systemui.shared.plugins.PluginInstance$PluginFactory", classLoader);
        if (clsFindClassIfExists == null) {
            return;
        }
        try {
            objK = XposedBridge.hookAllMethods(clsFindClassIfExists, "createPluginContext", new XC_MethodHook() { // from class: com.subwayisland.systemui.SystemUiHook$hookPluginFactory$1$1
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    ClassLoader classLoader2;
                    Object objK2;
                    i.e(methodHookParam, "param");
                    Object result = methodHookParam.getResult();
                    Context context = result instanceof Context ? (Context) result : null;
                    if (context == null || (classLoader2 = context.getClassLoader()) == null) {
                        return;
                    }
                    boolean z2 = I.f2592a;
                    I.a("HOOK-06", "plugin|reinstall|loader=".concat(classLoader2.getClass().getSimpleName()));
                    try {
                        this.$this_runCatching.install(classLoader2);
                        objK2 = l.f3281a;
                    } catch (Throwable th) {
                        objK2 = a.k(th);
                    }
                    Throwable thA = p025j1.i.a(objK2);
                    if (thA != null) {
                        I.b("HOOK-06", "plugin|install_fail", thA);
                    }
                }
            });
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            AbstractC0026n.n("plugin|hook_fail|", thA.getMessage(), "HOOK-06");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void hookRealListener(ClassLoader classLoader) {
        Object objK;
        Object objK2;
        try {
            objK = AndroidAppHelper.currentApplication();
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        List<String> listClassNames = DexScan.INSTANCE.classNames((Application) objK, classLoader);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listClassNames) {
            String str = (String) obj;
            if (E1.i.f0(str, "NotificationListener", false) && !p.d0(str, "android.") && !p.d0(str, "com.subwayisland")) {
                arrayList.add(obj);
            }
        }
        int i2 = 0;
        int i3 = 0;
        for (String str2 : p028k1.l.r0(30, arrayList)) {
            try {
                objK2 = Class.forName(str2, false, classLoader);
            } catch (Throwable th2) {
                objK2 = a.k(th2);
            }
            if (objK2 instanceof h) {
                objK2 = null;
            }
            Class<?> cls = (Class) objK2;
            if (cls != null && NotificationListenerService.class.isAssignableFrom(cls) && !cls.equals(NotificationListenerService.class) && hookedListeners.add(str2)) {
                int iHookOnPosted = hookOnPosted(cls);
                if (iHookOnPosted > 0) {
                    i2++;
                    i3 += iHookOnPosted;
                }
                if (i2 >= 4) {
                    break;
                }
            }
        }
        if (i2 <= 0) {
            boolean z2 = I.f2592a;
            I.d("HOOK-10", "listener|none|scanned=" + arrayList.size());
            return;
        }
        listenerActive = true;
        pipelineActive = true;
        boolean z3 = I.f2592a;
        I.d("HOOK-10", "listener|ok|classes=" + i2 + "|methods=" + i3);
        D d2 = D.f2571a;
        D.f("hook_ok", "listener|classes=" + i2 + "|methods=" + i3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void reconSystemUi(Application application) {
        Object objK;
        try {
            List<String> listClassNames = DexScan.INSTANCE.classNames(application, application.getClassLoader());
            ArrayList arrayList = new ArrayList();
            for (String str : listClassNames) {
                String strX0 = E1.i.x0(str);
                if (E1.i.f0(strX0, "NotifUtil", false) || E1.i.f0(strX0, "FocusNotif", false) || E1.i.f0(strX0, "NotifFocus", false) || E1.i.f0(strX0, "Island", false) || E1.i.f0(strX0, "FocusManager", false) || E1.i.f0(strX0, "Focus", false) || E1.i.f0(strX0, "SuperIsland", false)) {
                    arrayList.add(str);
                    if (arrayList.size() >= 40) {
                        break;
                    }
                }
            }
            boolean z2 = I.f2592a;
            I.d("HOOK-08", "recon|classes=" + listClassNames.size() + "|hits=" + arrayList.size() + "|" + p028k1.l.k0(arrayList, ",", null, null, null, 62));
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z3 = I.f2592a;
            AbstractC0026n.n("recon|fail|", thA.getMessage(), "HOOK-08");
        }
    }

    public final boolean getPipelineActive() {
        return pipelineActive;
    }

    public final void install(ClassLoader classLoader) {
        i.e(classLoader, "cl");
        if (installedLoaders.add(classLoader)) {
            if (!hookPipeline(classLoader)) {
                hookGenericIsland(classLoader);
            }
            hookNotificationListener(classLoader);
            hookApplicationCreate();
            FocusPermissionBypass.INSTANCE.install(classLoader);
            hookPluginFactory(classLoader);
            if (pipelineReported) {
                return;
            }
            pipelineReported = true;
            D d2 = D.f2571a;
            String str = pipelineActive ? "hook_ok" : "hook_miss";
            String str2 = pipelineActive ? "on" : "off";
            D.f(str, "pipeline=" + str2 + "|api=" + Build.VERSION.SDK_INT);
        }
    }
}
