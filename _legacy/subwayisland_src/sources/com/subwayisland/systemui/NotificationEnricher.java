package com.subwayisland.systemui;

import C.AbstractC0026n;
import E1.p;
import android.app.AndroidAppHelper;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p000a.a;
import p016g1.AbstractC0127a;
import p016g1.B;
import p016g1.C0128b;
import p016g1.C0132f;
import p016g1.D;
import p016g1.H;
import p016g1.I;
import p016g1.n;
import p016g1.o;
import p016g1.u;
import p016g1.x;
import p025j1.h;
import p028k1.l;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class NotificationEnricher {
    private static final long GRACE_MS = 12000;
    private static volatile boolean busReady;
    private static volatile long lastMapSkip;
    public static final NotificationEnricher INSTANCE = new NotificationEnricher();
    private static final Set<String> activeKeys = Collections.synchronizedSet(new HashSet());
    private static final Set<String> doneKeys = Collections.synchronizedSet(new HashSet());
    private static final HashMap<String, Long> lastGoodAt = new HashMap<>();
    private static volatile String lastLogged = "";
    private static volatile String lastSkipLogged = "";
    public static final int $stable = 8;

    private NotificationEnricher() {
    }

    private final void dropSelfTest(Context context) {
        String str;
        Object next;
        Integer numE0;
        Object objK;
        String str2;
        Integer numE1;
        if (context == null) {
            return;
        }
        Set<String> set = activeKeys;
        i.d(set, "activeKeys");
        Iterator<T> it = set.iterator();
        while (true) {
            str = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            String str3 = (String) next;
            i.b(str3);
            List listV0 = E1.i.v0(str3, new char[]{'|'});
            if (i.a(l.i0(1, listV0), "com.subwayisland") && ((str2 = (String) l.i0(2, listV0)) == null || (numE1 = p.e0(str2)) == null || numE1.intValue() != 20011)) {
                break;
            }
        }
        String str4 = (String) next;
        if (str4 == null) {
            return;
        }
        List listV1 = E1.i.v0(str4, new char[]{'|'});
        String str5 = (String) l.i0(2, listV1);
        if (str5 == null || (numE0 = p.e0(str5)) == null) {
            return;
        }
        String str6 = (String) l.i0(3, listV1);
        if (str6 != null && !str6.equals("null") && !E1.i.o0(str6)) {
            str = str6;
        }
        try {
            Object systemService = context.getSystemService("notification");
            i.c(systemService, "null cannot be cast to non-null type android.app.NotificationManager");
            Class cls = Integer.TYPE;
            NotificationManager.class.getMethod("cancelNotificationWithTag", String.class, String.class, cls, cls).invoke((NotificationManager) systemService, "com.subwayisland", str, numE0, 0);
            activeKeys.remove(str4);
            IslandKeepAlive.INSTANCE.untrack(str4);
            boolean z2 = I.f2592a;
            I.d("ENR-11", "drop_selftest|key=" + str4);
            objK = p025j1.l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z3 = I.f2592a;
            AbstractC0026n.n("drop_selftest|fail|", thA.getMessage(), "ENR-11");
        }
    }

    private final void ensureBus() {
        Object objK;
        if (busReady) {
            return;
        }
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
        n.c(application);
        D d2 = D.f2571a;
        D.a(application);
        d2.e(application);
        x xVar = x.f2711a;
        x.a(application);
        IslandKeepAlive.INSTANCE.attach(application);
        busReady = true;
    }

    private final void handleInactive(String str, Notification notification, p016g1.p pVar) {
        Object objK;
        Object objK2;
        if (pVar == null || !pVar.f2688r || !doneKeys.add(str)) {
            if (activeKeys.remove(str)) {
                if (i.a(AbstractC0127a.o(notification), "map")) {
                    IslandKeepAlive.INSTANCE.untrack(str);
                    lastGoodAt.remove(str);
                    boolean z2 = I.f2592a;
                    AbstractC0026n.n("leave|by_map|key=", str, "ENR-06");
                    return;
                }
                try {
                    i.e(notification, "n");
                    Bundle bundle = notification.extras;
                    if (bundle != null) {
                        AbstractC0127a.e(bundle);
                        bundle.remove("subwayisland.origin");
                        bundle.remove("android.requestPromotedOngoing");
                        bundle.remove("android.shortCriticalText");
                    }
                } catch (Throwable th) {
                    a.k(th);
                }
                IslandKeepAlive.INSTANCE.untrack(str);
                lastGoodAt.remove(str);
                boolean z3 = I.f2592a;
                AbstractC0026n.n("clear|key=", str, "ENR-06");
                return;
            }
            return;
        }
        try {
            C0132f c0132f = C0132f.f2619a;
            Object obj = null;
            int iA = C0132f.a(null);
            try {
                objK2 = AndroidAppHelper.currentApplication();
            } catch (Throwable th2) {
                objK2 = a.k(th2);
            }
            if (!(objK2 instanceof h)) {
                obj = objK2;
            }
            objK = Integer.valueOf(AbstractC0127a.b(notification, pVar, iA, "systemui", (Context) obj));
        } catch (Throwable th3) {
            objK = a.k(th3);
        }
        if (objK instanceof h) {
            objK = 0;
        }
        int iIntValue = ((Number) objK).intValue();
        if (iIntValue > 0) {
            activeKeys.add(str);
            FocusPermissionBypass.INSTANCE.arm();
            logOnce("terminal|key=" + str + "|next=" + pVar.f2674c + "|bytes=" + iIntValue);
        }
        IslandKeepAlive.INSTANCE.untrack(str);
        lastGoodAt.remove(str);
    }

    private final void logMapSkipped(String str) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastMapSkip < 30000) {
            return;
        }
        lastMapSkip = jCurrentTimeMillis;
        boolean z2 = I.f2592a;
        I.a("ENR-12", "skip|by=live_island|pkg=" + str + "|自建岛接管，不再改地图通知");
    }

    private final void logOnce(String str) {
        if (i.a(str, lastLogged)) {
            return;
        }
        lastLogged = str;
        I.d("ENR-03", str);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:46:0x008a  */
    private final void logSkip(String str, String str2, StatusBarNotification statusBarNotification, p016g1.p pVar) {
        Object objK;
        Object objK2;
        CharSequence charSequence;
        Object objK3;
        CharSequence charSequence2;
        boolean z2 = I.f2592a;
        if (I.f2592a) {
            String str3 = str + "|" + str2 + "|" + (pVar != null ? Boolean.valueOf(pVar.f2688r) : null);
            if (i.a(str3, lastSkipLogged)) {
                return;
            }
            lastSkipLogged = str3;
            Notification notification = statusBarNotification.getNotification();
            if (notification != null) {
                try {
                    objK = notification.getChannelId();
                } catch (Throwable th) {
                    objK = a.k(th);
                }
            } else {
                objK = null;
            }
            if (objK instanceof h) {
                objK = null;
            }
            String str4 = (String) objK;
            if (notification != null) {
                try {
                    Bundle bundle = notification.extras;
                    if (bundle == null || (charSequence = bundle.getCharSequence("android.text")) == null) {
                        objK2 = null;
                    } else {
                        objK2 = charSequence.toString();
                    }
                } catch (Throwable th2) {
                    objK2 = a.k(th2);
                }
            } else {
                objK2 = null;
            }
            if (objK2 instanceof h) {
                objK2 = null;
            }
            String str5 = (String) objK2;
            if (notification != null) {
                try {
                    Bundle bundle2 = notification.extras;
                    if (bundle2 == null || (charSequence2 = bundle2.getCharSequence("android.title")) == null) {
                        objK3 = null;
                    } else {
                        objK3 = charSequence2.toString();
                    }
                } catch (Throwable th3) {
                    objK3 = a.k(th3);
                }
            } else {
                objK3 = null;
            }
            if (objK3 instanceof h) {
                objK3 = null;
            }
            String str6 = (String) objK3;
            boolean z3 = I.f2592a;
            String strZ0 = str6 != null ? E1.i.z0(str6, 30) : null;
            String strZ1 = str5 != null ? E1.i.z0(str5, 60) : null;
            StringBuilder sbI = AbstractC0026n.i("skip|not_navi|pkg=", str, "|key=", str2, "|ch=");
            sbI.append(str4);
            sbI.append("|title=");
            sbI.append(strZ0);
            sbI.append("|text=");
            sbI.append(strZ1);
            I.a("ENR-02", sbI.toString());
        }
    }

    /* JADX WARN: Code duplicated, block: B:176:0x03ba A[Catch: all -> 0x03aa, TryCatch #5 {all -> 0x03aa, blocks: (B:171:0x0390, B:174:0x03ac, B:176:0x03ba, B:178:0x03c1, B:180:0x03c4, B:187:0x03f3, B:185:0x03d0), top: B:199:0x0134 }] */
    /* JADX WARN: Code duplicated, block: B:177:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:180:0x03c4 A[Catch: all -> 0x03aa, TryCatch #5 {all -> 0x03aa, blocks: (B:171:0x0390, B:174:0x03ac, B:176:0x03ba, B:178:0x03c1, B:180:0x03c4, B:187:0x03f3, B:185:0x03d0), top: B:199:0x0134 }] */
    /* JADX WARN: Code duplicated, block: B:183:0x03ca  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:29:0x005e A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x0063  */
    /* JADX WARN: Code duplicated, block: B:33:0x0067  */
    /* JADX WARN: Code duplicated, block: B:40:0x0075  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c5 A[Catch: all -> 0x00d5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {all -> 0x00d5, blocks: (B:61:0x00c5, B:89:0x0125, B:92:0x0136, B:95:0x0142, B:97:0x0157, B:99:0x0163, B:101:0x016b, B:103:0x0173, B:105:0x01a9, B:118:0x01d1, B:121:0x01d6, B:125:0x0218, B:117:0x01cc, B:72:0x00e7, B:75:0x00ec, B:84:0x011a, B:79:0x0100, B:81:0x0112, B:71:0x00e3, B:67:0x00dc, B:113:0x01c2), top: B:194:0x00c3, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:66:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:74:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:79:0x0100 A[Catch: all -> 0x00d5, TryCatch #2 {all -> 0x00d5, blocks: (B:61:0x00c5, B:89:0x0125, B:92:0x0136, B:95:0x0142, B:97:0x0157, B:99:0x0163, B:101:0x016b, B:103:0x0173, B:105:0x01a9, B:118:0x01d1, B:121:0x01d6, B:125:0x0218, B:117:0x01cc, B:72:0x00e7, B:75:0x00ec, B:84:0x011a, B:79:0x0100, B:81:0x0112, B:71:0x00e3, B:67:0x00dc, B:113:0x01c2), top: B:194:0x00c3, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:81:0x0112 A[Catch: all -> 0x00d5, TryCatch #2 {all -> 0x00d5, blocks: (B:61:0x00c5, B:89:0x0125, B:92:0x0136, B:95:0x0142, B:97:0x0157, B:99:0x0163, B:101:0x016b, B:103:0x0173, B:105:0x01a9, B:118:0x01d1, B:121:0x01d6, B:125:0x0218, B:117:0x01cc, B:72:0x00e7, B:75:0x00ec, B:84:0x011a, B:79:0x0100, B:81:0x0112, B:71:0x00e3, B:67:0x00dc, B:113:0x01c2), top: B:194:0x00c3, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:82:0x0116 A[DONT_INVERT, PHI: r1 r3 r24 r25
  0x0116: PHI (r1v6 g1.p) = (r1v5 g1.p), (r1v7 g1.p) binds: [B:80:0x0110, B:78:0x00fe] A[DONT_GENERATE, DONT_INLINE]
  0x0116: PHI (r3v6 ??) = (r3v39 ??), (r3v40 ??) binds: [B:80:0x0110, B:78:0x00fe] A[DONT_GENERATE, DONT_INLINE]
  0x0116: PHI (r24v1 java.lang.String) = (r24v0 java.lang.String), (r24v2 java.lang.String) binds: [B:80:0x0110, B:78:0x00fe] A[DONT_GENERATE, DONT_INLINE]
  0x0116: PHI (r25v1 java.lang.String) = (r25v0 java.lang.String), (r25v2 java.lang.String) binds: [B:80:0x0110, B:78:0x00fe] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:83:0x0118 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:85:0x011f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:86:0x0121  */
    /* JADX WARN: Code duplicated, block: B:87:0x0122  */
    /* JADX WARN: Code duplicated, block: B:89:0x0125 A[Catch: all -> 0x00d5, TryCatch #2 {all -> 0x00d5, blocks: (B:61:0x00c5, B:89:0x0125, B:92:0x0136, B:95:0x0142, B:97:0x0157, B:99:0x0163, B:101:0x016b, B:103:0x0173, B:105:0x01a9, B:118:0x01d1, B:121:0x01d6, B:125:0x0218, B:117:0x01cc, B:72:0x00e7, B:75:0x00ec, B:84:0x011a, B:79:0x0100, B:81:0x0112, B:71:0x00e3, B:67:0x00dc, B:113:0x01c2), top: B:194:0x00c3, inners: #0, #4 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x0133  */
    /* JADX WARN: Code duplicated, block: B:92:0x0136 A[Catch: all -> 0x00d5, TryCatch #2 {all -> 0x00d5, blocks: (B:61:0x00c5, B:89:0x0125, B:92:0x0136, B:95:0x0142, B:97:0x0157, B:99:0x0163, B:101:0x016b, B:103:0x0173, B:105:0x01a9, B:118:0x01d1, B:121:0x01d6, B:125:0x0218, B:117:0x01cc, B:72:0x00e7, B:75:0x00ec, B:84:0x011a, B:79:0x0100, B:81:0x0112, B:71:0x00e3, B:67:0x00dc, B:113:0x01c2), top: B:194:0x00c3, inners: #0, #4 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v35 */
    /* JADX WARN: Type inference failed for: r3v37 */
    /* JADX WARN: Type inference failed for: r3v38 */
    /* JADX WARN: Type inference failed for: r3v39 */
    /* JADX WARN: Type inference failed for: r3v40 */
    /* JADX WARN: Type inference failed for: r3v6 */
    /* JADX WARN: Type inference failed for: r3v7 */
    /* JADX WARN: Type inference failed for: r3v8 */
    public final void onSbn(StatusBarNotification statusBarNotification) {
        String packageName;
        Notification notification;
        String str;
        boolean z2;
        String str2;
        boolean z3;
        String key;
        String str3;
        String str4;
        Object objK;
        p016g1.p pVarC;
        Map map;
        p016g1.p pVar;
        String str5;
        String str6;
        int i2;
        ?? r3;
        ?? r4;
        ?? r5;
        p016g1.p pVarD;
        p016g1.p pVar2;
        Long l2;
        long jLongValue;
        long j2;
        String str7;
        Object objK2;
        String str8;
        Object objK3;
        Bundle bundle;
        Bundle bundle2;
        String str9 = "|bytes=";
        if (statusBarNotification == null || (packageName = statusBarNotification.getPackageName()) == null || (notification = statusBarNotification.getNotification()) == null) {
            return;
        }
        List list = C0128b.f2601a;
        try {
            try {
                if (packageName.equals("com.subwayisland") && (bundle2 = notification.extras) != null) {
                    str = "grace|key=";
                    z2 = bundle2.getBoolean("subwayisland.selftest");
                    if (z2 || (bundle = notification.extras) == null) {
                        str2 = "inject|fail|pkg=";
                    } else {
                        str2 = "inject|fail|pkg=";
                        boolean z4 = bundle.getBoolean("subwayisland.live");
                        if (z2 || z4) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        if ((z2 && !C0128b.c(packageName)) || !C0128b.f2603c) {
                            return;
                        }
                        if (z2 && C0128b.f2608i) {
                            Bundle bundle3 = notification.extras;
                            if (bundle3 != null && bundle3.containsKey("miui.focus.param")) {
                                try {
                                    Bundle bundle4 = notification.extras;
                                    if (bundle4 != null) {
                                        AbstractC0127a.e(bundle4);
                                        bundle4.remove("subwayisland.origin");
                                        bundle4.remove("android.requestPromotedOngoing");
                                        bundle4.remove("android.shortCriticalText");
                                    }
                                } catch (Throwable th) {
                                    a.k(th);
                                }
                                boolean z5 = I.f2592a;
                                I.a("ENR-13", "strip|native_param|pkg=".concat(packageName));
                            }
                            logMapSkipped(packageName);
                            return;
                        }
                        ensureBus();
                        key = statusBarNotification.getKey();
                        if (key == null) {
                            key = packageName.concat(":?");
                        }
                        if (z2) {
                            List list2 = B.f2567a;
                            pVarC = B.c(notification);
                            str5 = "|bytes=";
                            str6 = "|pct=";
                            str4 = "line=";
                            r5 = str9;
                        } else {
                            str4 = "line=";
                            try {
                                objK = o.e(packageName, notification, 12, null);
                            } catch (Throwable th2) {
                                objK = a.k(th2);
                            }
                            if (objK instanceof h) {
                                objK = null;
                            }
                            pVarC = (p016g1.p) objK;
                            map = n.f2643a;
                            pVar = (p016g1.p) map.get(packageName);
                            if (pVar == null) {
                                str5 = "|bytes=";
                                str6 = "|pct=";
                                r4 = str9;
                            } else {
                                str5 = "|bytes=";
                                str6 = "|pct=";
                                i2 = ((System.currentTimeMillis() - pVar.f2689s) > 20000L ? 1 : ((System.currentTimeMillis() - pVar.f2689s) == 20000L ? 0 : -1));
                                if (i2 > 0) {
                                    r3 = i2;
                                    map.remove(packageName);
                                    r4 = i2;
                                } else if (pVar == null && pVarC != null) {
                                    pVarC = pVar.c(pVarC);
                                } else if (pVar != null) {
                                    pVarC = pVar;
                                }
                            }
                            pVar = null;
                            r3 = r4;
                            if (pVar == null) {
                                if (pVar != null) {
                                    pVarC = pVar;
                                }
                            } else if (pVar != null) {
                                pVarC = pVar;
                            }
                        }
                        if (pVarC != null) {
                            r5 = r3;
                            r5 = r3;
                            r5 = r3;
                            o oVar = o.f2647a;
                            pVarD = x.f2711a.d(o.b(pVarC));
                        } else {
                            r5 = r3;
                            r5 = r3;
                            r5 = r3;
                            pVarD = null;
                        }
                        if (pVarD != null || !pVarD.g()) {
                            pVar2 = pVarD;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            l2 = lastGoodAt.get(key);
                            if (l2 != null) {
                                jLongValue = l2.longValue();
                            } else {
                                jLongValue = 0;
                            }
                            j2 = jCurrentTimeMillis - jLongValue;
                            if ((pVar2 != null || !pVar2.f2688r) && j2 < GRACE_MS) {
                                boolean z6 = I.f2592a;
                                I.a("ENR-09", str + key + "|age=" + j2 + "ms");
                                return;
                            }
                            logSkip(packageName, key, statusBarNotification, pVar2);
                            handleInactive(key, notification, pVar2);
                            return;
                        }
                        lastGoodAt.put(key, Long.valueOf(System.currentTimeMillis()));
                        if (!C0132f.f2619a.b()) {
                            boolean z7 = I.f2592a;
                            I.a("ENR-07", "skip|no_island|pkg=".concat(packageName));
                            return;
                        }
                        Integer numA = u.f2705a.a(pVarD);
                        p016g1.p pVarA = (numA == null || numA.equals(pVarD.f2679i)) ? pVarD : p016g1.p.a(pVarD, null, null, null, null, null, null, null, numA, null, null, null, null, null, null, null, null, false, 0L, null, null, null, 4194047);
                        String strO = AbstractC0127a.o(notification);
                        String str10 = "inject|ok|";
                        int iA = C0132f.a(null);
                        if (z4) {
                            str7 = "live";
                        } else {
                            str7 = z3 ? "selftest" : "systemui";
                        }
                        String str11 = str7;
                        try {
                            objK2 = AndroidAppHelper.currentApplication();
                        } catch (Throwable th3) {
                            objK2 = a.k(th3);
                        }
                        boolean z8 = z4;
                        if (objK2 instanceof h) {
                            objK2 = null;
                        }
                        int iB = AbstractC0127a.b(notification, pVarA, iA, str11, (Context) objK2);
                        try {
                            if (iB <= 0) {
                                str10 = packageName;
                                if (strO == null) {
                                    boolean z9 = I.f2592a;
                                    try {
                                        objK3 = notification.getChannelId();
                                    } catch (Throwable th4) {
                                        objK3 = a.k(th4);
                                    }
                                    Object obj = objK3;
                                    if (obj instanceof h) {
                                        obj = null;
                                    }
                                    StringBuilder sb = new StringBuilder(str2);
                                    sb.append(str10);
                                    sb.append("|key=");
                                    sb.append(key);
                                    sb.append("|ch=");
                                    sb.append(obj);
                                    I.b("ENR-04", sb.toString(), null);
                                    return;
                                }
                                return;
                            }
                            try {
                                activeKeys.add(key);
                                doneKeys.remove(key);
                                FocusPermissionBypass.INSTANCE.arm();
                                IslandKeepAlive.INSTANCE.track(statusBarNotification, notification);
                                H h2 = pVarD.f2680j;
                                String str12 = pVarD.f2673b;
                                String str13 = pVarD.f2674c;
                                String str14 = pVarD.f2675d;
                                Integer num = pVarD.f2676e;
                                Integer num2 = pVarD.f2678h;
                                int size = pVarD.f2691u.size();
                                Integer num3 = pVarD.f2692v;
                                String str15 = pVarD.f2681k;
                                String str16 = pVarD.f2682l;
                                Object obj2 = pVarD.f2677g;
                                if (obj2 == null) {
                                    obj2 = pVarD.f;
                                }
                                Object obj3 = obj2;
                                String str17 = pVarD.f2690t;
                                C0132f c0132f = C0132f.f2619a;
                                p016g1.p pVar3 = pVarD;
                                int iA2 = C0132f.a(null);
                                String str18 = SystemUiHook.INSTANCE.getPipelineActive() ? "on" : "off";
                                String str19 = strO == null ? "none" : strO;
                                StringBuilder sb2 = new StringBuilder("pkg=");
                                sb2.append(packageName);
                                sb2.append("|key=");
                                sb2.append(key);
                                sb2.append("|mode=");
                                sb2.append(h2);
                                sb2.append("|line=");
                                sb2.append(str12);
                                sb2.append("|next=");
                                sb2.append(str13);
                                sb2.append("|dest=");
                                sb2.append(str14);
                                sb2.append("|remain=");
                                sb2.append(num);
                                sb2.append("|total=");
                                sb2.append(num2);
                                sb2.append("|stations=");
                                sb2.append(size);
                                sb2.append("|idx=");
                                sb2.append(num3);
                                String str20 = str6;
                                sb2.append(str20);
                                sb2.append(numA);
                                sb2.append("|transfer=");
                                sb2.append(str15);
                                sb2.append("@");
                                sb2.append(str16);
                                sb2.append("|eta=");
                                sb2.append(obj3);
                                sb2.append("|src=");
                                sb2.append(str17);
                                sb2.append("|proto=");
                                sb2.append(iA2);
                                String str21 = str5;
                                sb2.append(str21);
                                sb2.append(iB);
                                sb2.append("|pipeline=");
                                sb2.append(str18);
                                sb2.append("|origin=");
                                sb2.append(str19);
                                logOnce(str10 + sb2.toString());
                                D d2 = D.f2571a;
                                if (z8) {
                                    str8 = "live_island";
                                } else {
                                    str8 = z3 ? "test_inject" : "inject";
                                }
                                D.f(str8, str4 + pVar3.f2673b + "|next=" + pVar3.f2674c + "|stations=" + pVar3.f2691u.size() + str20 + numA + str21 + iB + "|key=" + key + "|by=" + (strO == null ? "none" : strO));
                                if (z3) {
                                    return;
                                }
                                dropSelfTest(AndroidAppHelper.currentApplication());
                                return;
                            } catch (Throwable th5) {
                                th = th5;
                                str10 = packageName;
                                str3 = str10;
                                boolean z10 = I.f2592a;
                                I.b("ENR-08", "exception|pkg=" + str3 + "|key=" + key, th);
                                return;
                            }
                        } catch (Throwable th6) {
                            th = th6;
                        }
                    }
                    if (z2) {
                        z3 = false;
                    } else {
                        z3 = false;
                    }
                    if (z2) {
                    }
                    if (z2) {
                    }
                    ensureBus();
                    key = statusBarNotification.getKey();
                    if (key == null) {
                        key = packageName.concat(":?");
                    }
                    if (z2) {
                        List list3 = B.f2567a;
                        pVarC = B.c(notification);
                        str5 = "|bytes=";
                        str6 = "|pct=";
                        str4 = "line=";
                        r5 = str9;
                    } else {
                        str4 = "line=";
                        objK = o.e(packageName, notification, 12, null);
                        if (objK instanceof h) {
                            objK = null;
                        }
                        pVarC = (p016g1.p) objK;
                        map = n.f2643a;
                        pVar = (p016g1.p) map.get(packageName);
                        if (pVar == null) {
                            str5 = "|bytes=";
                            str6 = "|pct=";
                            r4 = str9;
                        } else {
                            str5 = "|bytes=";
                            str6 = "|pct=";
                            i2 = ((System.currentTimeMillis() - pVar.f2689s) > 20000L ? 1 : ((System.currentTimeMillis() - pVar.f2689s) == 20000L ? 0 : -1));
                            if (i2 > 0) {
                                r3 = i2;
                                map.remove(packageName);
                                r4 = i2;
                            } else if (pVar == null) {
                                if (pVar != null) {
                                    pVarC = pVar;
                                }
                            } else if (pVar != null) {
                                pVarC = pVar;
                            }
                        }
                        pVar = null;
                        r3 = r4;
                        if (pVar == null) {
                            if (pVar != null) {
                                pVarC = pVar;
                            }
                        } else if (pVar != null) {
                            pVarC = pVar;
                        }
                    }
                    if (pVarC != null) {
                        r5 = r3;
                        r5 = r3;
                        r5 = r3;
                        o oVar2 = o.f2647a;
                        pVarD = x.f2711a.d(o.b(pVarC));
                    } else {
                        r5 = r3;
                        r5 = r3;
                        r5 = r3;
                        pVarD = null;
                    }
                    if (pVarD != null) {
                    }
                    pVar2 = pVarD;
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    l2 = lastGoodAt.get(key);
                    if (l2 != null) {
                        jLongValue = l2.longValue();
                    } else {
                        jLongValue = 0;
                    }
                    j2 = jCurrentTimeMillis2 - jLongValue;
                    if (pVar2 != null) {
                        boolean z11 = I.f2592a;
                        I.a("ENR-09", str + key + "|age=" + j2 + "ms");
                        return;
                    }
                    boolean z12 = I.f2592a;
                    I.a("ENR-09", str + key + "|age=" + j2 + "ms");
                    return;
                    logSkip(packageName, key, statusBarNotification, pVar2);
                    handleInactive(key, notification, pVar2);
                    return;
                }
                str = "grace|key=";
                if (pVarD != null) {
                }
                pVar2 = pVarD;
                long jCurrentTimeMillis3 = System.currentTimeMillis();
                l2 = lastGoodAt.get(key);
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                j2 = jCurrentTimeMillis3 - jLongValue;
                if (pVar2 != null) {
                    boolean z13 = I.f2592a;
                    I.a("ENR-09", str + key + "|age=" + j2 + "ms");
                    return;
                }
                boolean z14 = I.f2592a;
                I.a("ENR-09", str + key + "|age=" + j2 + "ms");
                return;
                logSkip(packageName, key, statusBarNotification, pVar2);
                handleInactive(key, notification, pVar2);
                return;
            } catch (Throwable th7) {
                th = th7;
                str3 = r5;
            }
            if (z2) {
                List list4 = B.f2567a;
                pVarC = B.c(notification);
                str5 = "|bytes=";
                str6 = "|pct=";
                str4 = "line=";
                r5 = str9;
            } else {
                str4 = "line=";
                objK = o.e(packageName, notification, 12, null);
                if (objK instanceof h) {
                    objK = null;
                }
                pVarC = (p016g1.p) objK;
                map = n.f2643a;
                pVar = (p016g1.p) map.get(packageName);
                if (pVar == null) {
                    str5 = "|bytes=";
                    str6 = "|pct=";
                    r4 = str9;
                } else {
                    str5 = "|bytes=";
                    str6 = "|pct=";
                    i2 = ((System.currentTimeMillis() - pVar.f2689s) > 20000L ? 1 : ((System.currentTimeMillis() - pVar.f2689s) == 20000L ? 0 : -1));
                    if (i2 > 0) {
                        r3 = i2;
                        map.remove(packageName);
                        r4 = i2;
                    } else if (pVar == null) {
                        if (pVar != null) {
                            pVarC = pVar;
                        }
                    } else if (pVar != null) {
                        pVarC = pVar;
                    }
                }
                pVar = null;
                r3 = r4;
                if (pVar == null) {
                    if (pVar != null) {
                        pVarC = pVar;
                    }
                } else if (pVar != null) {
                    pVarC = pVar;
                }
            }
            if (pVarC != null) {
                r5 = r3;
                r5 = r3;
                r5 = r3;
                o oVar3 = o.f2647a;
                pVarD = x.f2711a.d(o.b(pVarC));
            } else {
                r5 = r3;
                r5 = r3;
                r5 = r3;
                pVarD = null;
            }
        } catch (Throwable th8) {
            th = th8;
            str3 = packageName;
            boolean z15 = I.f2592a;
            I.b("ENR-08", "exception|pkg=" + str3 + "|key=" + key, th);
            return;
        }
        if (z2) {
            str2 = "inject|fail|pkg=";
        } else {
            str2 = "inject|fail|pkg=";
        }
        if (z2) {
            z3 = false;
        } else {
            z3 = false;
        }
        if (z2) {
        }
        if (z2) {
        }
        ensureBus();
        key = statusBarNotification.getKey();
        if (key == null) {
            key = packageName.concat(":?");
        }
    }

    public final void registerReceiverOn(Application application) {
        Object objK;
        i.e(application, "app");
        try {
            Context applicationContext = application.getApplicationContext();
            if (applicationContext != null) {
                application = applicationContext;
            }
            n.c(application);
            D d2 = D.f2571a;
            D.a(application);
            d2.e(application);
            x xVar = x.f2711a;
            x.a(application);
            IslandKeepAlive.INSTANCE.attach(application);
            busReady = true;
            objK = p025j1.l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            I.b("BUS-02", "receiver|fail", thA);
        }
    }
}
