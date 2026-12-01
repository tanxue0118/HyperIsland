package com.subwayisland.map;

import C.AbstractC0026n;
import android.app.Application;
import android.content.Context;
import android.os.Build;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedHelpers;
import java.util.HashSet;
import java.util.List;
import p016g1.C0128b;
import p016g1.D;
import p016g1.I;
import p016g1.x;
import p025j1.l;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class MapBoot {
    private static volatile boolean hookInstalled;
    public static final MapBoot INSTANCE = new MapBoot();
    private static final HashSet<String> done = new HashSet<>();
    public static final int $stable = 8;

    private MapBoot() {
    }

    private final boolean mark(String str) {
        boolean zAdd;
        HashSet<String> hashSet = done;
        synchronized (hashSet) {
            zAdd = hashSet.add(str);
        }
        return zAdd;
    }

    private final void report(String str) {
        boolean z2 = I.f2592a;
        int i2 = Build.VERSION.SDK_INT;
        List list = C0128b.f2601a;
        I.d("MAP-00", "boot|pkg=" + str + "|api=" + i2 + "|inApp=" + C0128b.f2604d);
        D d2 = D.f2571a;
        D.f("map_loaded", "pkg=" + str + "|api=" + i2 + "|inApp=" + C0128b.f2604d);
    }

    public final void ensureLater(final String str) {
        XC_MethodHook.Unhook unhookK;
        i.e(str, "pkg");
        if (done.contains(str) || hookInstalled) {
            return;
        }
        hookInstalled = true;
        try {
            unhookK = XposedHelpers.findAndHookMethod(Application.class, "onCreate", new Object[]{new XC_MethodHook() { // from class: com.subwayisland.map.MapBoot$ensureLater$1$1
                public void afterHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    i.e(methodHookParam, "param");
                    Object obj = methodHookParam.thisObject;
                    Context context = obj instanceof Application ? (Application) obj : null;
                    if (context == null) {
                        return;
                    }
                    MapBoot mapBoot = this.$this_runCatching;
                    String str2 = str;
                    Context applicationContext = context.getApplicationContext();
                    if (applicationContext != null) {
                        context = applicationContext;
                    }
                    mapBoot.ensureNow(str2, context);
                }
            }});
        } catch (Throwable th) {
            unhookK = p000a.a.k(th);
        }
        Throwable thA = p025j1.i.a(unhookK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            AbstractC0026n.n("boot_hook|fail|", thA.getMessage(), "MAP-00");
        }
    }

    public final void ensureNow(String str, Context context) {
        Object objK;
        i.e(str, "pkg");
        if (context != null && mark(str)) {
            try {
                x xVar = x.f2711a;
                x.a(context);
                D d2 = D.f2571a;
                D.a(context);
                objK = l.f3281a;
            } catch (Throwable th) {
                objK = p000a.a.k(th);
            }
            Throwable thA = p025j1.i.a(objK);
            if (thA != null) {
                boolean z2 = I.f2592a;
                I.a("MAP-00", "attach|fail|pkg=" + str + "|" + thA.getMessage());
            }
            report(str);
        }
    }
}
