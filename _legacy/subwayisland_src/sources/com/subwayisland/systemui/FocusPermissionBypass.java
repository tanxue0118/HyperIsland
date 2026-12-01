package com.subwayisland.systemui;

import C.AbstractC0026n;
import android.os.SystemClock;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.XposedHelpers;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;
import p000a.a;
import p016g1.C0128b;
import p016g1.I;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class FocusPermissionBypass {
    private static final long ARM_WINDOW_MS = 3000;
    public static final FocusPermissionBypass INSTANCE = new FocusPermissionBypass();
    private static final AtomicLong armedAt = new AtomicLong(0);
    private static volatile String lastDecision = "";
    public static final int $stable = 8;

    private FocusPermissionBypass() {
    }

    private final void hookBoolean(ClassLoader classLoader, final String str, String... strArr) {
        int i2;
        Throwable th;
        Object objK;
        Class clsFindClassIfExists = XposedHelpers.findClassIfExists(str, classLoader);
        if (clsFindClassIfExists == null) {
            boolean z2 = I.f2592a;
            AbstractC0026n.n("missing|", str, "PERM-02");
            return;
        }
        int length = strArr.length;
        int i3 = 0;
        int i4 = 0;
        while (i3 < length) {
            final String str2 = strArr[i3];
            try {
                XposedBridge.hookAllMethods(clsFindClassIfExists, str2, new XC_MethodHook() { // from class: com.subwayisland.systemui.FocusPermissionBypass$hookBoolean$1$1
                    /* JADX WARN: Code duplicated, block: B:18:0x0031  */
                    /* JADX WARN: Code duplicated, block: B:25:0x0048  */
                    public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                        Object obj;
                        boolean z3;
                        boolean z4;
                        i.e(methodHookParam, "param");
                        Object[] objArr = methodHookParam.args;
                        i.d(objArr, "args");
                        int length2 = objArr.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 >= length2) {
                                obj = null;
                                break;
                            }
                            obj = objArr[i5];
                            if (obj instanceof String) {
                                break;
                            } else {
                                i5++;
                            }
                        }
                        String str3 = obj instanceof String ? (String) obj : null;
                        if (str3 != null) {
                            List list = C0128b.f2601a;
                            if (C0128b.c(str3)) {
                                z3 = true;
                            } else {
                                z3 = false;
                            }
                        } else {
                            z3 = false;
                        }
                        if (str3 != null) {
                            List list2 = C0128b.f2601a;
                            if (str3.equals("com.subwayisland") && this.$this_runCatching.recentlyArmed()) {
                                z4 = true;
                            } else {
                                z4 = false;
                            }
                        } else {
                            z4 = false;
                        }
                        boolean z5 = str3 == null && this.$this_runCatching.recentlyArmed();
                        if (!z3 && !z4 && !z5) {
                            FocusPermissionBypass focusPermissionBypass = this.$this_runCatching;
                            StringBuilder sbI = AbstractC0026n.i("deny|", str, "#", str2, "|pkg=");
                            sbI.append(str3);
                            focusPermissionBypass.logDecision("PERM-04", sbI.toString());
                            return;
                        }
                        Member member = methodHookParam.method;
                        Method method = member instanceof Method ? (Method) member : null;
                        Class<?> returnType = method != null ? method.getReturnType() : null;
                        if (i.a(returnType, Boolean.TYPE)) {
                            methodHookParam.setResult(Boolean.TRUE);
                        } else if (i.a(returnType, Integer.TYPE)) {
                            methodHookParam.setResult(0);
                        }
                        FocusPermissionBypass focusPermissionBypass2 = this.$this_runCatching;
                        StringBuilder sbI2 = AbstractC0026n.i("allow|", str, "#", str2, "|pkg=");
                        sbI2.append(str3);
                        sbI2.append("|byPkg=");
                        sbI2.append(z3);
                        sbI2.append("|bySelf=");
                        sbI2.append(z4);
                        sbI2.append("|byWindow=");
                        sbI2.append(z5);
                        focusPermissionBypass2.logDecision("PERM-03", sbI2.toString());
                    }
                });
                i2 = i4 + 1;
                try {
                    objK = Integer.valueOf(i4);
                } catch (Throwable th2) {
                    th = th2;
                    objK = a.k(th);
                }
            } catch (Throwable th3) {
                i2 = i4;
                th = th3;
            }
            Throwable thA = p025j1.i.a(objK);
            if (thA != null) {
                boolean z3 = I.f2592a;
                String message = thA.getMessage();
                StringBuilder sbI = AbstractC0026n.i("hook_fail|", str, "#", str2, "|");
                sbI.append(message);
                I.a("PERM-02", sbI.toString());
            }
            i3++;
            i4 = i2;
        }
        if (i4 > 0) {
            boolean z4 = I.f2592a;
            I.d("PERM-01", "hook|" + str + "|methods=" + i4);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void logDecision(String str, String str2) {
        boolean z2 = I.f2592a;
        if (I.f2592a && !i.a(str2, lastDecision)) {
            lastDecision = str2;
            I.a(str, str2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean recentlyArmed() {
        long j2 = armedAt.get();
        return j2 != 0 && SystemClock.elapsedRealtime() - j2 <= ARM_WINDOW_MS;
    }

    public final void arm() {
        armedAt.set(SystemClock.elapsedRealtime());
    }

    public final void install(ClassLoader classLoader) {
        i.e(classLoader, "cl");
        hookBoolean(classLoader, "miui.systemui.notification.NotificationSettingsManager", "canShowFocus", "canCustomFocus");
        hookBoolean(classLoader, "miui.systemui.notification.focus.SignatureChecker", "checkSignatures");
    }
}
