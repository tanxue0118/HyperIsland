package com.subwayisland.map;

import C.AbstractC0026n;
import android.app.AndroidAppHelper;
import android.app.Application;
import android.app.Notification;
import android.app.NotificationManager;
import android.app.Service;
import android.content.Context;
import android.os.Bundle;
import de.robv.android.xposed.XC_MethodHook;
import de.robv.android.xposed.XposedBridge;
import de.robv.android.xposed.callbacks.XC_LoadPackage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p016g1.AbstractC0127a;
import p016g1.C0128b;
import p016g1.C0132f;
import p016g1.D;
import p016g1.I;
import p016g1.n;
import p016g1.o;
import p016g1.p;
import p016g1.x;
import p025j1.h;
import p028k1.l;
import p028k1.m;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class MapNotifyHook {
    private static int dumpCount;
    private static long lastDumpAt;
    private static volatile int lastNavId;
    private static volatile String lastNavTag;
    private static long lastPartialAt;
    private static long lastRvAt;
    private static volatile p lastState;
    private static boolean nativeParamLogged;
    public static final MapNotifyHook INSTANCE = new MapNotifyHook();
    private static String lastSignature = "";
    private static String lastMissSignature = "";
    private static String lastPartial = "";
    private static final List<String> NAV_WORDS = m.Y("号线", "路", "站", "地铁", "公交", "导航", "换乘", "剩余");
    private static final List<String> NAV_CHANNEL_HINTS = m.Y("navi", "navigation", "guide", "gps", "daohang", "navigate");
    public static final int $stable = 8;

    private MapNotifyHook() {
    }

    private final void dumpExtras(String str, Notification notification, String str2) {
        int i2;
        Object objK;
        String string;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastDumpAt < 5000 || (i2 = dumpCount) >= 40) {
            return;
        }
        lastDumpAt = jCurrentTimeMillis;
        dumpCount = i2 + 1;
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (String str3 : bundle.keySet()) {
            i.b(str3);
            if (!E1.p.d0(str3, "miui.focus.") && !E1.p.d0(str3, "android.")) {
                try {
                    objK = bundle.get(str3);
                } catch (Throwable th) {
                    objK = p000a.a.k(th);
                }
                if (objK instanceof h) {
                    objK = null;
                }
                if (objK != null) {
                    if (objK instanceof CharSequence) {
                        string = objK.toString();
                    } else if (objK instanceof Object[]) {
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : (Object[]) objK) {
                            if (obj != null) {
                                arrayList.add(obj);
                            }
                        }
                        string = l.k0(arrayList, "¦", null, null, null, 62);
                    } else {
                        string = ((objK instanceof int[]) || (objK instanceof long[]) || (objK instanceof float[])) ? "..." : objK.toString();
                    }
                    if (!E1.i.o0(string)) {
                        sb.append(str3);
                        sb.append('=');
                        sb.append(E1.i.z0(string, 100));
                        sb.append(" ;; ");
                    }
                }
            }
        }
        if (!E1.i.o0(str2)) {
            sb.append("card=");
            sb.append(E1.i.z0(E1.p.b0(str2, '\n'), 200));
        }
        if (sb.length() == 0) {
            return;
        }
        boolean z2 = I.f2592a;
        StringBuilder sbI = AbstractC0026n.i("extras|pkg=", str, "|ch=", notification.getChannelId(), "|");
        sbI.append((Object) sb);
        I.d("MAP-08", sbI.toString());
    }

    public static /* synthetic */ void dumpExtras$default(MapNotifyHook mapNotifyHook, String str, Notification notification, String str2, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        mapNotifyHook.dumpExtras(str, notification, str2);
    }

    private final void dumpNativeParam(String str, Notification notification) {
        Bundle bundle;
        String string;
        if (nativeParamLogged || (bundle = notification.extras) == null || (string = bundle.getString("miui.focus.param")) == null || bundle.getString("subwayisland.origin") != null) {
            return;
        }
        nativeParamLogged = true;
        boolean z2 = I.f2592a;
        I.d("MAP-10", "native_param|pkg=" + str + "|len=" + string.length() + "|" + E1.i.z0(string, 1200));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:146:0x0372 A[Catch: all -> 0x007c, TryCatch #4 {all -> 0x007c, blocks: (B:8:0x0021, B:11:0x0026, B:21:0x003a, B:24:0x003f, B:26:0x0051, B:54:0x009a, B:56:0x00a2, B:58:0x00ac, B:65:0x00c5, B:68:0x00d2, B:70:0x00ea, B:73:0x00f4, B:75:0x00fc, B:80:0x0145, B:82:0x014d, B:84:0x0155, B:86:0x015d, B:89:0x0168, B:91:0x0184, B:103:0x01ca, B:106:0x01cf, B:110:0x01d7, B:113:0x0214, B:115:0x021a, B:121:0x0227, B:123:0x022c, B:125:0x0232, B:102:0x01c6, B:127:0x0239, B:130:0x027d, B:132:0x029b, B:133:0x029d, B:135:0x0354, B:137:0x035a, B:141:0x0363, B:143:0x036a, B:144:0x036e, B:146:0x0372, B:150:0x0385, B:152:0x038b, B:154:0x038f, B:156:0x0395, B:158:0x039d, B:164:0x03af, B:168:0x03b6, B:170:0x03c0, B:174:0x03db, B:163:0x03ab, B:175:0x0428, B:177:0x042c, B:147:0x037a, B:149:0x0380, B:66:0x00cd, B:30:0x0058, B:32:0x0066, B:37:0x0074, B:40:0x0079, B:44:0x0080, B:46:0x0086, B:51:0x0093, B:36:0x0070, B:20:0x0036, B:7:0x001d, B:93:0x01b1, B:95:0x01b5, B:97:0x01bd, B:16:0x002f, B:159:0x03a4, B:3:0x0016, B:33:0x0068), top: B:187:0x0016, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:147:0x037a A[Catch: all -> 0x007c, TryCatch #4 {all -> 0x007c, blocks: (B:8:0x0021, B:11:0x0026, B:21:0x003a, B:24:0x003f, B:26:0x0051, B:54:0x009a, B:56:0x00a2, B:58:0x00ac, B:65:0x00c5, B:68:0x00d2, B:70:0x00ea, B:73:0x00f4, B:75:0x00fc, B:80:0x0145, B:82:0x014d, B:84:0x0155, B:86:0x015d, B:89:0x0168, B:91:0x0184, B:103:0x01ca, B:106:0x01cf, B:110:0x01d7, B:113:0x0214, B:115:0x021a, B:121:0x0227, B:123:0x022c, B:125:0x0232, B:102:0x01c6, B:127:0x0239, B:130:0x027d, B:132:0x029b, B:133:0x029d, B:135:0x0354, B:137:0x035a, B:141:0x0363, B:143:0x036a, B:144:0x036e, B:146:0x0372, B:150:0x0385, B:152:0x038b, B:154:0x038f, B:156:0x0395, B:158:0x039d, B:164:0x03af, B:168:0x03b6, B:170:0x03c0, B:174:0x03db, B:163:0x03ab, B:175:0x0428, B:177:0x042c, B:147:0x037a, B:149:0x0380, B:66:0x00cd, B:30:0x0058, B:32:0x0066, B:37:0x0074, B:40:0x0079, B:44:0x0080, B:46:0x0086, B:51:0x0093, B:36:0x0070, B:20:0x0036, B:7:0x001d, B:93:0x01b1, B:95:0x01b5, B:97:0x01bd, B:16:0x002f, B:159:0x03a4, B:3:0x0016, B:33:0x0068), top: B:187:0x0016, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:149:0x0380 A[Catch: all -> 0x007c, TryCatch #4 {all -> 0x007c, blocks: (B:8:0x0021, B:11:0x0026, B:21:0x003a, B:24:0x003f, B:26:0x0051, B:54:0x009a, B:56:0x00a2, B:58:0x00ac, B:65:0x00c5, B:68:0x00d2, B:70:0x00ea, B:73:0x00f4, B:75:0x00fc, B:80:0x0145, B:82:0x014d, B:84:0x0155, B:86:0x015d, B:89:0x0168, B:91:0x0184, B:103:0x01ca, B:106:0x01cf, B:110:0x01d7, B:113:0x0214, B:115:0x021a, B:121:0x0227, B:123:0x022c, B:125:0x0232, B:102:0x01c6, B:127:0x0239, B:130:0x027d, B:132:0x029b, B:133:0x029d, B:135:0x0354, B:137:0x035a, B:141:0x0363, B:143:0x036a, B:144:0x036e, B:146:0x0372, B:150:0x0385, B:152:0x038b, B:154:0x038f, B:156:0x0395, B:158:0x039d, B:164:0x03af, B:168:0x03b6, B:170:0x03c0, B:174:0x03db, B:163:0x03ab, B:175:0x0428, B:177:0x042c, B:147:0x037a, B:149:0x0380, B:66:0x00cd, B:30:0x0058, B:32:0x0066, B:37:0x0074, B:40:0x0079, B:44:0x0080, B:46:0x0086, B:51:0x0093, B:36:0x0070, B:20:0x0036, B:7:0x001d, B:93:0x01b1, B:95:0x01b5, B:97:0x01bd, B:16:0x002f, B:159:0x03a4, B:3:0x0016, B:33:0x0068), top: B:187:0x0016, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:166:0x03b3  */
    /* JADX WARN: Code duplicated, block: B:167:0x03b5  */
    /* JADX WARN: Code duplicated, block: B:170:0x03c0 A[Catch: all -> 0x007c, TryCatch #4 {all -> 0x007c, blocks: (B:8:0x0021, B:11:0x0026, B:21:0x003a, B:24:0x003f, B:26:0x0051, B:54:0x009a, B:56:0x00a2, B:58:0x00ac, B:65:0x00c5, B:68:0x00d2, B:70:0x00ea, B:73:0x00f4, B:75:0x00fc, B:80:0x0145, B:82:0x014d, B:84:0x0155, B:86:0x015d, B:89:0x0168, B:91:0x0184, B:103:0x01ca, B:106:0x01cf, B:110:0x01d7, B:113:0x0214, B:115:0x021a, B:121:0x0227, B:123:0x022c, B:125:0x0232, B:102:0x01c6, B:127:0x0239, B:130:0x027d, B:132:0x029b, B:133:0x029d, B:135:0x0354, B:137:0x035a, B:141:0x0363, B:143:0x036a, B:144:0x036e, B:146:0x0372, B:150:0x0385, B:152:0x038b, B:154:0x038f, B:156:0x0395, B:158:0x039d, B:164:0x03af, B:168:0x03b6, B:170:0x03c0, B:174:0x03db, B:163:0x03ab, B:175:0x0428, B:177:0x042c, B:147:0x037a, B:149:0x0380, B:66:0x00cd, B:30:0x0058, B:32:0x0066, B:37:0x0074, B:40:0x0079, B:44:0x0080, B:46:0x0086, B:51:0x0093, B:36:0x0070, B:20:0x0036, B:7:0x001d, B:93:0x01b1, B:95:0x01b5, B:97:0x01bd, B:16:0x002f, B:159:0x03a4, B:3:0x0016, B:33:0x0068), top: B:187:0x0016, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:172:0x03d6  */
    /* JADX WARN: Code duplicated, block: B:173:0x03d9  */
    /* JADX WARN: Code duplicated, block: B:177:0x042c A[Catch: all -> 0x007c, TRY_LEAVE, TryCatch #4 {all -> 0x007c, blocks: (B:8:0x0021, B:11:0x0026, B:21:0x003a, B:24:0x003f, B:26:0x0051, B:54:0x009a, B:56:0x00a2, B:58:0x00ac, B:65:0x00c5, B:68:0x00d2, B:70:0x00ea, B:73:0x00f4, B:75:0x00fc, B:80:0x0145, B:82:0x014d, B:84:0x0155, B:86:0x015d, B:89:0x0168, B:91:0x0184, B:103:0x01ca, B:106:0x01cf, B:110:0x01d7, B:113:0x0214, B:115:0x021a, B:121:0x0227, B:123:0x022c, B:125:0x0232, B:102:0x01c6, B:127:0x0239, B:130:0x027d, B:132:0x029b, B:133:0x029d, B:135:0x0354, B:137:0x035a, B:141:0x0363, B:143:0x036a, B:144:0x036e, B:146:0x0372, B:150:0x0385, B:152:0x038b, B:154:0x038f, B:156:0x0395, B:158:0x039d, B:164:0x03af, B:168:0x03b6, B:170:0x03c0, B:174:0x03db, B:163:0x03ab, B:175:0x0428, B:177:0x042c, B:147:0x037a, B:149:0x0380, B:66:0x00cd, B:30:0x0058, B:32:0x0066, B:37:0x0074, B:40:0x0079, B:44:0x0080, B:46:0x0086, B:51:0x0093, B:36:0x0070, B:20:0x0036, B:7:0x001d, B:93:0x01b1, B:95:0x01b5, B:97:0x01bd, B:16:0x002f, B:159:0x03a4, B:3:0x0016, B:33:0x0068), top: B:187:0x0016, inners: #0, #1, #2, #3, #5 }] */
    /* JADX WARN: Code duplicated, block: B:192:? A[RETURN, SYNTHETIC] */
    public final void handle(String str, Notification notification, int i2, String str2) {
        Object objK;
        Object objK2;
        String str3;
        String str4;
        p pVarD;
        Object objK3;
        p pVar;
        p pVar2;
        Object objK4;
        Object obj;
        int iB;
        String str5;
        Notification notification2;
        Object objK5;
        CharSequence charSequence;
        p pVarLatest;
        String str6 = "|total=";
        String str7 = "|remain=";
        String str8 = "|card=";
        String str9 = "state|pkg=";
        try {
            try {
                objK = notification.getChannelId();
            } catch (Throwable th) {
                objK = p000a.a.k(th);
            }
            if (objK instanceof h) {
                objK = null;
            }
            String str10 = (String) objK;
            String str11 = str10 == null ? "" : str10;
            try {
                objK2 = AndroidAppHelper.currentApplication();
            } catch (Throwable th2) {
                objK2 = p000a.a.k(th2);
            }
            if (objK2 instanceof h) {
                objK2 = null;
            }
            Application application = (Application) objK2;
            MapBoot.INSTANCE.ensureNow(str, application);
            dumpNativeParam(str, notification);
            p pVarE = o.e(str, notification, 8, "hook");
            if (pVarE == null || pVarE.f2674c == null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (jCurrentTimeMillis - lastRvAt >= 800) {
                    lastRvAt = jCurrentTimeMillis;
                    try {
                        objK3 = RemoteViewsText.INSTANCE.extract(application, notification);
                    } catch (Throwable th3) {
                        objK3 = p000a.a.k(th3);
                    }
                    boolean z2 = objK3 instanceof h;
                    Object obj2 = objK3;
                    if (z2) {
                        obj2 = "";
                    }
                    str3 = (String) obj2;
                } else {
                    str3 = "";
                }
                if (!E1.i.o0(str3) && (pVarD = o.f2647a.d(str, notification, "hook", str3)) != null) {
                    pVarE = pVarE == null ? pVarD : pVarD.c(pVarE);
                }
                str4 = str3;
            } else {
                str4 = "";
            }
            p pVarD2 = pVarE != null ? x.f2711a.d(pVarE) : null;
            p pVarLatest2 = NaviBridge.INSTANCE.latest();
            boolean z3 = pVarLatest2 != null && isNaviCarrier(notification, str11);
            if (z3) {
                if (pVarD2 != null) {
                    i.b(pVarLatest2);
                    pVarLatest2 = pVarLatest2.c(pVarD2);
                } else {
                    i.b(pVarLatest2);
                }
                if (pVarLatest2 != pVarD2) {
                    boolean z4 = I.f2592a;
                    I.a("MAP-11", "merge|by=navi|line=" + pVarLatest2.f2673b + "|next=" + pVarLatest2.f2674c + "|stations=" + pVarLatest2.f2691u.size() + "|idx=" + pVarLatest2.f2692v + "|notif=" + (pVarD2 != null ? pVarD2.f2673b : null) + "/" + (pVarD2 != null ? pVarD2.f2674c : null));
                } else {
                    str8 = "|card=";
                    pVarLatest2 = pVarLatest2;
                }
                pVarD2 = pVarLatest2;
            } else {
                str6 = "|total=";
                str7 = "|remain=";
                str8 = "|card=";
                str9 = "state|pkg=";
            }
            p pVarDecorate = pVarD2 != null ? ScreenHarvest.INSTANCE.decorate(pVarD2) : null;
            if (str.equals("com.baidu.BaiduMap") && (pVarLatest = BaiduBusHook.INSTANCE.latest()) != null) {
                pVarDecorate = pVarLatest.c(pVarDecorate);
            }
            p pVar3 = pVarDecorate;
            if (pVar3 == null) {
                String str12 = str + "|" + str11;
                if (i.a(str12, lastMissSignature)) {
                    notification2 = notification;
                } else {
                    lastMissSignature = str12;
                    boolean z5 = I.f2592a;
                    String strZ0 = E1.i.z0(str4, 40);
                    StringBuilder sb = new StringBuilder("not_navi|pkg=");
                    sb.append(str);
                    sb.append("|ch=");
                    sb.append(str11);
                    String str13 = str8;
                    sb.append(str13);
                    sb.append(strZ0);
                    I.a("MAP-04", sb.toString());
                    notification2 = notification;
                    try {
                        Bundle bundle = notification2.extras;
                        objK5 = (bundle == null || (charSequence = bundle.getCharSequence("android.title")) == null) ? null : charSequence.toString();
                    } catch (Throwable th4) {
                        objK5 = p000a.a.k(th4);
                    }
                    if (objK5 instanceof h) {
                        objK5 = null;
                    }
                    String str14 = (String) objK5;
                    String str15 = str14 == null ? "" : str14;
                    D d2 = D.f2571a;
                    D.f("map_parse", "pkg=" + str + "|not_navi|ch=" + str11 + "|title=" + E1.i.z0(str15, 40) + str13 + E1.i.z0(E1.p.b0(str4, '\n'), 80));
                }
                boolean z6 = looksLikeNavigation(notification2) || !E1.i.o0(str4);
                if (z6) {
                    dumpExtras(str, notification2, str4);
                }
                if (z6 || isNaviCarrier(notification2, str11)) {
                    ScreenHarvest.INSTANCE.arm(null);
                    return;
                }
                return;
            }
            String str16 = str4;
            String strK0 = l.k0(m.Y(pVar3.f2673b, pVar3.f2674c, pVar3.f2675d, pVar3.f2676e, pVar3.f, pVar3.f2677g, Boolean.valueOf(pVar3.f2688r)), "|", null, null, null, 62);
            if (strK0.equals(lastSignature)) {
                pVar = pVar3;
            } else {
                lastSignature = strK0;
                boolean z7 = I.f2592a;
                String str17 = pVar3.f2673b;
                String str18 = pVar3.f2674c;
                String str19 = pVar3.f2675d;
                Integer num = pVar3.f2676e;
                Integer num2 = pVar3.f2678h;
                int size = pVar3.f2691u.size();
                Integer num3 = pVar3.f2692v;
                Object obj3 = pVar3.f2677g;
                if (obj3 == null) {
                    obj3 = pVar3.f;
                }
                boolean z8 = pVar3.f2688r;
                StringBuilder sb2 = new StringBuilder(str9);
                sb2.append(str);
                sb2.append("|line=");
                sb2.append(str17);
                sb2.append("|next=");
                sb2.append(str18);
                sb2.append("|dest=");
                sb2.append(str19);
                String str20 = str7;
                sb2.append(str20);
                sb2.append(num);
                String str21 = str6;
                sb2.append(str21);
                sb2.append(num2);
                sb2.append("|stations=");
                sb2.append(size);
                sb2.append("|idx=");
                sb2.append(num3);
                sb2.append("|eta=");
                sb2.append(obj3);
                sb2.append("|terminal=");
                sb2.append(z8);
                I.d("MAP-02", sb2.toString());
                D d3 = D.f2571a;
                String str22 = pVar3.f2673b;
                String str23 = pVar3.f2674c;
                Integer num4 = pVar3.f2676e;
                Integer num5 = pVar3.f2678h;
                int size2 = pVar3.f2691u.size();
                Integer num6 = pVar3.f2692v;
                List list = C0128b.f2601a;
                pVar = pVar3;
                D.f("map_parse", "pkg=" + str + "|line=" + str22 + "|next=" + str23 + str20 + num4 + str21 + num5 + "|stations=" + size2 + "|idx=" + num6 + "|inject=" + (C0128b.f2604d ? 1 : 0));
            }
            if (pVar.g()) {
                pVar2 = pVar;
            } else {
                pVar2 = pVar;
                if (!pVar2.f2688r) {
                    if (pVar2.f2688r) {
                        ScreenHarvest.INSTANCE.disarm("terminal");
                    } else if (pVar2.g()) {
                        ScreenHarvest.INSTANCE.arm(pVar2);
                    }
                    List list2 = C0128b.f2601a;
                    if (C0128b.f2604d && !C0128b.f2608i && pVar2.g() && C0132f.f2619a.b()) {
                        int iA = C0132f.a(null);
                        try {
                            objK4 = AndroidAppHelper.currentApplication();
                        } catch (Throwable th5) {
                            objK4 = p000a.a.k(th5);
                        }
                        if (objK4 instanceof h) {
                            obj = null;
                        } else {
                            obj = objK4;
                        }
                        iB = AbstractC0127a.b(notification, pVar2, iA, "map", (Context) obj);
                        if (iB > 0) {
                            boolean z9 = I.f2592a;
                            String str24 = pVar2.f2673b;
                            String str25 = pVar2.f2674c;
                            int size3 = pVar2.f2691u.size();
                            Integer num7 = pVar2.f2692v;
                            Integer num8 = pVar2.f2679i;
                            String str26 = pVar2.f2690t;
                            if (z3) {
                                str5 = "navi";
                            } else {
                                str5 = "notif";
                            }
                            I.d("MAP-07", "inapp_inject|ok|pkg=" + str + "|bytes=" + iB + "|line=" + str24 + "|next=" + str25 + "|stations=" + size3 + "|idx=" + num7 + "|pct=" + num8 + "|src=" + str26 + "|by=" + str5);
                            pVar2 = pVar2;
                        }
                    }
                    if (pVar2.f2674c == null) {
                        logPartial(str, pVar2, str16);
                        return;
                    }
                    return;
                }
            }
            n.b(pVar2);
            lastState = pVar2;
            if (i2 != 0) {
                lastNavId = i2;
                lastNavTag = str2;
            }
            if (pVar2.f2688r) {
                ScreenHarvest.INSTANCE.disarm("terminal");
            } else if (pVar2.g()) {
                ScreenHarvest.INSTANCE.arm(pVar2);
            }
            List list3 = C0128b.f2601a;
            if (C0128b.f2604d) {
                int iA2 = C0132f.a(null);
                objK4 = AndroidAppHelper.currentApplication();
                if (objK4 instanceof h) {
                    obj = null;
                } else {
                    obj = objK4;
                }
                iB = AbstractC0127a.b(notification, pVar2, iA2, "map", (Context) obj);
                if (iB > 0) {
                    boolean z10 = I.f2592a;
                    String str27 = pVar2.f2673b;
                    String str28 = pVar2.f2674c;
                    int size4 = pVar2.f2691u.size();
                    Integer num9 = pVar2.f2692v;
                    Integer num10 = pVar2.f2679i;
                    String str29 = pVar2.f2690t;
                    if (z3) {
                        str5 = "navi";
                    } else {
                        str5 = "notif";
                    }
                    I.d("MAP-07", "inapp_inject|ok|pkg=" + str + "|bytes=" + iB + "|line=" + str27 + "|next=" + str28 + "|stations=" + size4 + "|idx=" + num9 + "|pct=" + num10 + "|src=" + str29 + "|by=" + str5);
                    pVar2 = pVar2;
                }
            }
            if (pVar2.f2674c == null) {
                logPartial(str, pVar2, str16);
                return;
            }
            return;
        } catch (Throwable th6) {
            boolean z11 = I.f2592a;
            I.b("MAP-03", "handle|fail|pkg=" + str, th6);
        }
        boolean z12 = I.f2592a;
        I.b("MAP-03", "handle|fail|pkg=" + str, th6);
    }

    public static /* synthetic */ void handle$default(MapNotifyHook mapNotifyHook, String str, Notification notification, int i2, String str2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            i2 = 0;
        }
        if ((i3 & 8) != 0) {
            str2 = null;
        }
        mapNotifyHook.handle(str, notification, i2, str2);
    }

    private final void hookCancel(final String str) {
        Object objK;
        try {
            objK = XposedBridge.hookAllMethods(NotificationManager.class, "cancel", new XC_MethodHook() { // from class: com.subwayisland.map.MapNotifyHook$hookCancel$1$1
                public void beforeHookedMethod(XC_MethodHook.MethodHookParam methodHookParam) {
                    i.e(methodHookParam, "param");
                    int iIdOf = this.$this_runCatching.idOf(methodHookParam);
                    String strTagOf = this.$this_runCatching.tagOf(methodHookParam);
                    if (iIdOf == 0 || iIdOf != MapNotifyHook.lastNavId) {
                        return;
                    }
                    if (MapNotifyHook.lastNavTag == null || strTagOf == null || strTagOf.equals(MapNotifyHook.lastNavTag)) {
                        this.$this_runCatching.publishTerminal(str);
                    }
                }
            });
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            I.b("MAP-13", "hook|cancel|fail|pkg=" + str, thA);
        }
    }

    private final void hookNotify(final String str) {
        Object objK;
        try {
            XposedBridge.hookAllMethods(NotificationManager.class, "notify", new XC_MethodHook() { // from class: com.subwayisland.map.MapNotifyHook$hookNotify$1$1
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
                        if (obj instanceof Notification) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    Notification notification = obj instanceof Notification ? (Notification) obj : null;
                    if (notification == null) {
                        return;
                    }
                    MapNotifyHook mapNotifyHook = this.$this_runCatching;
                    mapNotifyHook.handle(str, notification, mapNotifyHook.idOf(methodHookParam), this.$this_runCatching.tagOf(methodHookParam));
                }
            });
            objK = XposedBridge.hookAllMethods(NotificationManager.class, "notifyAsPackage", new XC_MethodHook() { // from class: com.subwayisland.map.MapNotifyHook$hookNotify$1$2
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
                        if (obj instanceof Notification) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    Notification notification = obj instanceof Notification ? (Notification) obj : null;
                    if (notification == null) {
                        return;
                    }
                    MapNotifyHook mapNotifyHook = this.$this_runCatching;
                    mapNotifyHook.handle(str, notification, mapNotifyHook.idOf(methodHookParam), this.$this_runCatching.tagOf(methodHookParam));
                }
            });
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            I.b("MAP-05", "hook|notify|fail|pkg=" + str, thA);
        }
    }

    private final void hookStartForeground(final String str) {
        Object objK;
        try {
            objK = XposedBridge.hookAllMethods(Service.class, "startForeground", new XC_MethodHook() { // from class: com.subwayisland.map.MapNotifyHook$hookStartForeground$1$1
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
                        if (obj instanceof Notification) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                    Notification notification = obj instanceof Notification ? (Notification) obj : null;
                    if (notification == null) {
                        return;
                    }
                    MapNotifyHook mapNotifyHook = this.$this_runCatching;
                    mapNotifyHook.handle(str, notification, mapNotifyHook.idOf(methodHookParam), null);
                }
            });
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            I.b("MAP-06", "hook|startForeground|fail|pkg=" + str, thA);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int idOf(XC_MethodHook.MethodHookParam methodHookParam) {
        Object obj;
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
            if (obj instanceof Integer) {
                break;
            }
            i2++;
        }
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            return num.intValue();
        }
        return 0;
    }

    private final boolean isNaviCarrier(Notification notification, String str) {
        Object objK;
        List<String> list;
        try {
            objK = notification.category;
        } catch (Throwable th) {
            objK = p000a.a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        if (i.a((String) objK, "navigation")) {
            return true;
        }
        if (str.length() > 0 && ((list = NAV_CHANNEL_HINTS) == null || !list.isEmpty())) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (E1.i.f0(str, (String) it.next(), true)) {
                    return true;
                }
            }
        }
        return looksLikeNavigation(notification);
    }

    private final void logPartial(String str, p pVar, String str2) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - lastPartialAt < 8000) {
            return;
        }
        String str3 = pVar.f2673b;
        String strZ0 = E1.i.z0(E1.p.b0(str2, '\n'), 160);
        StringBuilder sbI = AbstractC0026n.i("pkg=", str, "|line=", str3, "|card=");
        sbI.append(strZ0);
        String string = sbI.toString();
        if (i.a(string, lastPartial)) {
            return;
        }
        lastPartial = string;
        lastPartialAt = jCurrentTimeMillis;
        boolean z2 = I.f2592a;
        I.d("MAP-09", "partial|" + string);
    }

    private final boolean looksLikeNavigation(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return false;
        }
        StringBuilder sb = new StringBuilder();
        String[] strArr = {"android.title", "android.title.big", "android.text", "android.bigText", "android.subText", "android.infoText"};
        for (int i2 = 0; i2 < 6; i2++) {
            CharSequence charSequence = bundle.getCharSequence(strArr[i2]);
            if (charSequence != null) {
                sb.append(charSequence);
                sb.append(' ');
            }
        }
        CharSequence[] charSequenceArray = bundle.getCharSequenceArray("android.textLines");
        if (charSequenceArray != null) {
            for (CharSequence charSequence2 : charSequenceArray) {
                sb.append(charSequence2);
                sb.append(' ');
            }
        }
        String string = sb.toString();
        i.d(string, "toString(...)");
        if (E1.i.o0(string)) {
            return false;
        }
        List<String> list = NAV_WORDS;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (E1.i.f0(string, (String) it.next(), false)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void publishTerminal(String str) {
        p pVar = lastState;
        if (pVar == null) {
            return;
        }
        ScreenHarvest.INSTANCE.disarm("cancel");
        p pVarA = p.a(pVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, true, System.currentTimeMillis(), null, null, null, 3801087);
        try {
            n.b(pVarA);
            boolean z2 = I.f2592a;
            I.d("MAP-12", "terminal|pkg=" + str + "|id=" + lastNavId + "|line=" + pVarA.f2673b + "|next=" + pVarA.f2674c);
            D d2 = D.f2571a;
            D.f("map_parse", "pkg=" + str + "|terminal|line=" + pVarA.f2673b + "|next=" + pVarA.f2674c);
        } catch (Throwable th) {
            p000a.a.k(th);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String tagOf(XC_MethodHook.MethodHookParam methodHookParam) {
        Object obj;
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
            if (obj instanceof String) {
                break;
            }
            i2++;
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }

    public final void install(XC_LoadPackage.LoadPackageParam loadPackageParam) {
        Object objK;
        Object objK2;
        i.e(loadPackageParam, "lpparam");
        String str = loadPackageParam.packageName;
        i.b(str);
        hookNotify(str);
        hookStartForeground(str);
        hookCancel(str);
        NavRecon.INSTANCE.installIfEnabled(loadPackageParam);
        List list = C0128b.f2601a;
        if (C0128b.f2606g && str.equals("com.baidu.BaiduMap")) {
            try {
                BaiduBusHook.INSTANCE.install(loadPackageParam);
                objK2 = p025j1.l.f3281a;
            } catch (Throwable th) {
                objK2 = p000a.a.k(th);
            }
            Throwable thA = p025j1.i.a(objK2);
            if (thA != null) {
                I.b("BD-01", "install|fail", thA);
            }
        }
        NaviBridge.INSTANCE.install(loadPackageParam);
        ScreenHarvest.INSTANCE.install(loadPackageParam);
        MapBoot mapBoot = MapBoot.INSTANCE;
        mapBoot.ensureLater(str);
        try {
            objK = AndroidAppHelper.currentApplication();
        } catch (Throwable th2) {
            objK = p000a.a.k(th2);
        }
        if (objK instanceof h) {
            objK = null;
        }
        mapBoot.ensureNow(str, (Context) objK);
        boolean z2 = I.f2592a;
        List list2 = C0128b.f2601a;
        I.d("MAP-01", "hook|notify+foreground|pkg=" + str + "|inApp=" + C0128b.f2604d + "|bridge=" + C0128b.f);
    }
}
