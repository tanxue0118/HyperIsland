package com.subwayisland;

import C.AbstractC0026n;
import android.app.Application;
import android.os.Build;
import android.os.Process;
import com.subwayisland.map.MapNotifyHook;
import com.subwayisland.systemui.SystemUiHook;
import de.robv.android.xposed.IXposedHookLoadPackage;
import de.robv.android.xposed.IXposedHookZygoteInit;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.List;
import p000a.a;
import p016g1.C0128b;
import p016g1.C0132f;
import p016g1.I;
import p025j1.h;
import p025j1.i;
import p025j1.l;

/* JADX INFO: loaded from: classes.dex */
public final class XposedInit implements IXposedHookLoadPackage, IXposedHookZygoteInit {
    public static final int $stable = 8;
    private int procLogCount;

    private final void installMap(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        Object objK;
        List list = C0128b.f2601a;
        if (C0128b.f2602b) {
            try {
                MapNotifyHook.INSTANCE.install(loadPackageParam);
                objK = l.f3281a;
            } catch (Throwable th) {
                objK = a.k(th);
            }
            Throwable thA = i.a(objK);
            if (thA != null) {
                boolean z2 = I.f2592a;
                I.b("INIT-06", "map|hook_fail|pkg=" + loadPackageParam.packageName, thA);
            }
        }
    }

    private final void installSystemUi(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        Object objK;
        List list = C0128b.f2601a;
        if (!C0128b.f2602b) {
            I.d("INIT-02", "skip|disabled");
            return;
        }
        C0132f c0132f = C0132f.f2619a;
        if (!((Boolean) C0132f.f2622d.getValue()).booleanValue()) {
            boolean z2 = I.f2592a;
            I.d("INIT-03", "skip|not_xiaomi|brand=" + Build.BRAND + "|manufacturer=" + Build.MANUFACTURER);
            return;
        }
        boolean z3 = I.f2592a;
        I.d("INIT-01", "systemui|loaded|api=" + Build.VERSION.SDK_INT + "|sdk=" + Build.VERSION.RELEASE + "|proto=" + C0132f.a(null) + "|island=" + c0132f.b() + "|enrich=" + C0128b.f2603c + "|inApp=" + C0128b.f2604d);
        try {
            SystemUiHook systemUiHook = SystemUiHook.INSTANCE;
            ClassLoader classLoader = loadPackageParam.classLoader;
            w1.i.d(classLoader, "classLoader");
            systemUiHook.install(classLoader);
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = i.a(objK);
        if (thA != null) {
            I.b("INIT-04", "systemui|hook_fail", thA);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public void handleLoadPackage(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        Object objK;
        w1.i.e(loadPackageParam, "lpparam");
        C0128b.d(false);
        boolean z2 = I.f2592a;
        I.f2593b = true;
        try {
            objK = Application.getProcessName();
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        String str = (String) objK;
        int i2 = this.procLogCount;
        if (i2 < 24) {
            this.procLogCount = i2 + 1;
            boolean z3 = I.f2592a;
            String str2 = loadPackageParam.packageName;
            String str3 = (String) I.f2594c.getValue();
            int iMyPid = Process.myPid();
            StringBuilder sbI = AbstractC0026n.i("load|pkg=", str2, "|proc=", str, "|tag=");
            sbI.append(str3);
            sbI.append("|v=0.10.1|pid=");
            sbI.append(iMyPid);
            I.d("INIT-07", sbI.toString());
        }
        String str4 = loadPackageParam.packageName;
        if (str4 != null) {
            switch (str4.hashCode()) {
                case -103524794:
                    if (!str4.equals("com.tencent.map")) {
                        return;
                    }
                    break;
                case 744792033:
                    if (!str4.equals("com.baidu.BaiduMap")) {
                        return;
                    }
                    break;
                case 1254578009:
                    if (!str4.equals("com.autonavi.minimap")) {
                        return;
                    }
                    break;
                case 1698344559:
                    if (str4.equals("com.android.systemui")) {
                        installSystemUi(loadPackageParam);
                        return;
                    }
                    return;
                default:
                    return;
            }
            installMap(loadPackageParam);
        }
    }

    public void initZygote(IXposedHookZygoteInit.StartupParam startupParam) {
        w1.i.e(startupParam, "startupParam");
        List list = C0128b.f2601a;
    }
}
