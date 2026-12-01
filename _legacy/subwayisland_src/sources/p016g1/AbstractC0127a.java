package p016g1;

import C.AbstractC0026n;
import D1.d;
import E1.p;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.provider.Settings;
import android.widget.RemoteViews;
import com.subwayisland.map.b;
import com.subwayisland.ui.MainActivity;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;
import org.json.JSONObject;
import p000a.a;
import p004b0.c;
import p019h1.AbstractC0142g;
import p025j1.f;
import p025j1.h;
import p028k1.l;
import p028k1.m;
import p033n.AbstractC0274s;
import p033n.AbstractC0278w;
import w1.i;

/* JADX INFO: renamed from: g1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0127a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static volatile File f2596a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Object f2597b = new Object();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final Object f2598c = new Object();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float[] f2599d = {0.175f, 0.5f, 0.825f};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static String f2600e;
    public static Bitmap f;

    public static String a(long j2) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        if (jCurrentTimeMillis < 0) {
            return "刚刚";
        }
        long j3 = jCurrentTimeMillis / ((long) 60000);
        if (j3 < 1) {
            return "刚刚";
        }
        if (j3 < 60) {
            return j3 + " 分钟前";
        }
        if (j3 < 1440) {
            return (j3 / ((long) 60)) + " 小时前";
        }
        return (j3 / ((long) 1440)) + " 天前";
    }

    public static int b(Notification notification, p pVar, int i2, String str, Context context) {
        C0133g c0133gN;
        Object objK;
        i.e(notification, "n");
        i.e(pVar, "state");
        Bundle bundle = notification.extras;
        boolean z2 = false;
        if (bundle == null || (c0133gN = n(notification, pVar, i2, context)) == null) {
            return 0;
        }
        e(bundle);
        boolean z3 = c0133gN.f2626d;
        if (z3) {
            if (context != null) {
                try {
                    Notification.Action actionI = i(notification);
                    PendingIntent pendingIntent = actionI != null ? actionI.actionIntent : null;
                    SimpleDateFormat simpleDateFormat = AbstractC0129c.f2612a;
                    objK = new f[]{new f("miui.focus.rv", AbstractC0129c.a(context, pVar, pendingIntent, true)), new f("miui.focus.rvNight", AbstractC0129c.a(context, pVar, pendingIntent, false)), new f("miui.focus.rv.fullAod", AbstractC0129c.b(context, pVar)), new f("miui.focus.rv.island.expand", AbstractC0129c.a(context, pVar, pendingIntent, false))};
                } catch (Throwable th) {
                    objK = a.k(th);
                }
                Throwable thA = p025j1.i.a(objK);
                if (thA == null) {
                    for (f fVar : (f[]) objK) {
                        bundle.putParcelable((String) fVar.f3275d, (RemoteViews) fVar.f3276e);
                    }
                    bundle.putString("miui.focus.ticker", t(pVar));
                    z2 = z3;
                } else {
                    I.b("PAY-05", "custom_rv|fail", thA);
                }
            }
            I.b("PAY-07", "custom_rv|empty|fallback=standard", null);
            e(bundle);
            c0133gN = n(notification, pVar, i2, null);
            if (c0133gN == null) {
                return 0;
            }
        } else {
            z2 = z3;
        }
        if (z2) {
            bundle.putString("miui.focus.param.custom", c0133gN.f2623a);
            Icon smallIcon = notification.getSmallIcon();
            if (smallIcon != null) {
                bundle.putParcelable("miui.appIcon", smallIcon);
            }
        } else {
            bundle.putString("miui.focus.param", c0133gN.f2623a);
            List list = C0128b.f2601a;
            if (C0128b.f2609j) {
                bundle.putString("miui.focus.param.channeltype", "travel01");
            }
        }
        if (!c0133gN.f2624b.isEmpty()) {
            bundle.putBundle("miui.focus.pics", c0133gN.f2624b);
        }
        Bundle bundle2 = c0133gN.f2625c;
        if (bundle2 != null) {
            bundle.putBundle("miui.focus.actions", bundle2);
        }
        bundle.putString("subwayisland.origin", str);
        List list2 = C0128b.f2601a;
        if (C0128b.f2605e) {
            bundle.putBoolean("android.requestPromotedOngoing", true);
            bundle.putString("android.shortCriticalText", pVar.f());
        }
        if (Build.VERSION.SDK_INT >= 31) {
            bundle.putBoolean("android.colorized", true);
        }
        byte[] bytes = c0133gN.f2623a.getBytes(E1.a.f740a);
        i.d(bytes, "getBytes(...)");
        return bytes.length;
    }

    /* JADX WARN: Code duplicated, block: B:104:0x036c  */
    /* JADX WARN: Code duplicated, block: B:48:0x016d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v31, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v47 */
    /* JADX WARN: Type inference failed for: r5v49 */
    /* JADX WARN: Type inference failed for: r5v50 */
    public static String c(p pVar, C0130d c0130d) throws JSONException {
        JSONObject jSONObject;
        String str;
        String string;
        String str2;
        String strConcat;
        String strConcat2;
        Integer numValueOf;
        int iIntValue;
        int i2;
        JSONObject jSONObject2;
        Integer num;
        String str3;
        String strConcat3;
        String str4;
        boolean z2;
        String str5;
        ?? r5;
        String str6;
        i.e(pVar, "state");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("protocol", 3);
        jSONObject3.put("business", "subway_navi");
        jSONObject3.put("updatable", true);
        boolean z3 = c0130d.f2615c;
        boolean z4 = pVar.f2688r;
        boolean z5 = z3 && (pVar.d() || z4);
        jSONObject3.put("enableFloat", z5);
        jSONObject3.put("islandFirstFloat", z5);
        jSONObject3.put("isShowNotification", true);
        jSONObject3.put("timeout", z4 ? 8 : 3600);
        Object objT = t(pVar);
        jSONObject3.put("ticker", objT);
        jSONObject3.put("tickerPic", "miui.focus.pic_ticker");
        jSONObject3.put("aodTitle", objT);
        jSONObject3.put("aodPic", "miui.focus.pic_aod");
        String str7 = "";
        jSONObject3.put("outEffectSrc", "");
        JSONObject jSONObject4 = new JSONObject();
        String str8 = c0130d.f2616d;
        if (str8 == null) {
            str8 = "com.subwayisland.MainActivity";
        }
        jSONObject3.put("smallWindowInfo", jSONObject4.put("targetPage", str8));
        int i3 = c0130d.f2613a;
        String str9 = pVar.f2681k;
        Integer num2 = pVar.f2676e;
        String str10 = pVar.f2675d;
        if (i3 >= 3) {
            JSONObject jSONObject5 = new JSONObject();
            jSONObject5.put("islandProperty", 1);
            jSONObject5.put("islandOrder", false);
            jSONObject5.put("dismissIsland", false);
            jSONObject5.put("needCloseAnimation", true);
            jSONObject5.put("islandTimeout", z4 ? 8 : 3600);
            String strF = f(pVar);
            String str11 = c0130d.f;
            if (str11 == null) {
                str11 = str10 == null ? "" : str10;
            }
            JSONObject jSONObjectPut = new JSONObject().put("pic", "miui.focus.pic_icon_main").put("title", l(pVar));
            if (str11.length() > 0) {
                str4 = strF + " → " + str11;
            } else {
                str4 = strF;
            }
            jSONObject5.put("shareData", jSONObjectPut.put("content", str4).put("shareContent", strF));
            JSONObject jSONObject6 = new JSONObject();
            JSONObject jSONObject7 = new JSONObject();
            if (z4) {
                str5 = "已到达";
            } else {
                if (pVar.d()) {
                    str5 = "换乘";
                } else {
                    if (num2 == null) {
                        z2 = true;
                    } else {
                        z2 = true;
                        r5 = 1;
                        if (num2.intValue() == 1) {
                            str5 = "下一站";
                        }
                    }
                    str5 = "当前站";
                    r5 = z2;
                }
                jSONObject7.put("title", str5);
                jSONObject7.put("content", "");
                jSONObject7.put("showHighlightColor", false);
                jSONObject7.put("narrowFont", (boolean) r5);
                JSONObject jSONObjectPut2 = new JSONObject().put("type", (int) r5);
                JSONObject jSONObjectPut3 = new JSONObject().put("type", (int) r5);
                if (pVar.d() || str9 == null) {
                    str6 = "miui.focus.pic_line_badge";
                } else {
                    str6 = "miui.focus.pic_line_badge_next";
                }
                jSONObject6.put("imageTextInfoLeft", jSONObjectPut2.put("picInfo", jSONObjectPut3.put("pic", str6).put("loop", false).put("autoplay", false).put("number", 0)).put("textInfo", jSONObject7));
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("frontTitle", "");
                jSONObject8.put("title", f(pVar));
                jSONObject8.put("content", "");
                jSONObject8.put("showHighlightColor", false);
                jSONObject8.put("narrowFont", false);
                jSONObject6.put("textInfo", jSONObject8);
                jSONObject5.put("bigIslandArea", jSONObject6);
                JSONObject jSONObject9 = new JSONObject();
                jSONObject9.put("title", f(pVar));
                jSONObject9.put("showHighlightColor", false);
                jSONObject9.put("narrowFont", true);
                Object objPut = new JSONObject().put("imageTextInfoRight", new JSONObject().put("type", 6).put("textInfo", jSONObject9).put("picInfo", new JSONObject().put("type", 4).put("pic", "miui.focus.pic_icon_main")));
                i.d(objPut, "put(...)");
                jSONObject5.put("smallIslandArea", objPut);
                JSONObject jSONObject10 = jSONObject3;
                jSONObject10.put("param_island", jSONObject5);
                jSONObject = jSONObject10;
            }
            r5 = 1;
            jSONObject7.put("title", str5);
            jSONObject7.put("content", "");
            jSONObject7.put("showHighlightColor", false);
            jSONObject7.put("narrowFont", (boolean) r5);
            JSONObject jSONObjectPut4 = new JSONObject().put("type", (int) r5);
            JSONObject jSONObjectPut5 = new JSONObject().put("type", (int) r5);
            if (pVar.d()) {
                str6 = "miui.focus.pic_line_badge";
            } else {
                str6 = "miui.focus.pic_line_badge";
            }
            jSONObject6.put("imageTextInfoLeft", jSONObjectPut4.put("picInfo", jSONObjectPut5.put("pic", str6).put("loop", false).put("autoplay", false).put("number", 0)).put("textInfo", jSONObject7));
            JSONObject jSONObject11 = new JSONObject();
            jSONObject11.put("frontTitle", "");
            jSONObject11.put("title", f(pVar));
            jSONObject11.put("content", "");
            jSONObject11.put("showHighlightColor", false);
            jSONObject11.put("narrowFont", false);
            jSONObject6.put("textInfo", jSONObject11);
            jSONObject5.put("bigIslandArea", jSONObject6);
            JSONObject jSONObject12 = new JSONObject();
            jSONObject12.put("title", f(pVar));
            jSONObject12.put("showHighlightColor", false);
            jSONObject12.put("narrowFont", true);
            Object objPut2 = new JSONObject().put("imageTextInfoRight", new JSONObject().put("type", 6).put("textInfo", jSONObject12).put("picInfo", new JSONObject().put("type", 4).put("pic", "miui.focus.pic_icon_main")));
            i.d(objPut2, "put(...)");
            jSONObject5.put("smallIslandArea", objPut2);
            JSONObject jSONObject13 = jSONObject3;
            jSONObject13.put("param_island", jSONObject5);
            jSONObject = jSONObject13;
        } else {
            jSONObject = jSONObject3;
        }
        String str12 = pVar.f2673b;
        H h2 = pVar.f2680j;
        String str13 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(AbstractC0142g.f(str12, h2) & 16777215)}, 1));
        JSONObject jSONObject14 = new JSONObject();
        jSONObject14.put("picCover", h2 == H.f2591e ? "miui.focus.pic_bus" : "miui.focus.pic_metro");
        jSONObject14.put("title", l(pVar));
        if (z4 != 0) {
            strConcat = "已到达 ".concat(str10 == 0 ? "终点" : str10);
            str2 = "picInfo";
            str = str10;
            str7 = "";
        } else {
            if (str10 != 0) {
                StringBuilder sb = new StringBuilder("往");
                str = str10;
                sb.append(str);
                sb.append("方向");
                string = sb.toString();
            } else {
                str = str10;
                string = null;
            }
            String strF2 = f(pVar);
            str2 = "picInfo";
            if (string != null) {
                strConcat = string + "·当前" + strF2;
            } else {
                strConcat = "当前".concat(strF2);
            }
        }
        jSONObject14.put("content", strConcat);
        if (z4 != 0) {
            strConcat2 = "请拿好您的随身物品";
        } else if (pVar.d() && str9 != 0) {
            strConcat2 = "本站可换乘 ".concat(str9);
        } else if (str9 != null) {
            String str14 = pVar.f2682l;
            if (str14 == null) {
                str14 = "前方";
            }
            strConcat2 = str14 + "换乘 " + str9;
        } else {
            strConcat2 = "后续无换乘 · 直达终点";
        }
        jSONObject14.put("subContent", strConcat2);
        jSONObject14.put("colorTitle", str13);
        jSONObject14.put("colorTitleDark", str13);
        jSONObject14.put("colorContent", "#000000");
        jSONObject14.put("colorContentDark", "#FFFFFF");
        jSONObject14.put("colorSubContent", "#8A000000");
        jSONObject14.put("colorSubContentDark", "#CCFFFFFF");
        jSONObject.put("coverInfo", jSONObject14);
        if (z4 != 0) {
            numValueOf = 100;
        } else {
            Integer num3 = pVar.f2679i;
            if (num3 != null) {
                numValueOf = Integer.valueOf(c.s(num3.intValue(), 0, 100));
            } else {
                Integer num4 = pVar.f2692v;
                if (num4 != null) {
                    int iIntValue2 = num4.intValue();
                    Integer num5 = pVar.f2678h;
                    if (num5 != null) {
                        iIntValue = num5.intValue();
                    } else {
                        int size = pVar.f2691u.size();
                        Integer numValueOf2 = Integer.valueOf(size);
                        if (size < 2) {
                            numValueOf2 = null;
                        }
                        if (numValueOf2 != null) {
                            iIntValue = numValueOf2.intValue();
                        } else {
                            numValueOf = null;
                        }
                    }
                    numValueOf = iIntValue <= 1 ? 0 : Integer.valueOf(c.s(((iIntValue2 - 1) * 100) / (iIntValue - 1), 0, 100));
                } else {
                    numValueOf = null;
                }
            }
        }
        if (numValueOf != null) {
            int iIntValue3 = numValueOf.intValue();
            String str15 = String.format("#%06X", Arrays.copyOf(new Object[]{Integer.valueOf(AbstractC0142g.f(str12, h2) & 16777215)}, 1));
            jSONObject2 = new JSONObject();
            if (num2 == 0 || num2.intValue() <= 0) {
                num = num2;
                str3 = str7;
            } else {
                str3 = " · 剩余 " + num + " 站";
            }
            if (z4) {
                if (str == null) {
                    str = "终点";
                }
                strConcat3 = "已到达 ".concat(str);
            } else {
                Integer num6 = pVar.f;
                if (num6 == null || num6.intValue() <= 0) {
                    num = num2;
                    num = num2;
                    String str16 = pVar.f2677g;
                    if (str16 != null) {
                        strConcat3 = "预计 " + str16 + " 到达" + str3;
                    } else if (num == null || num.intValue() <= 0) {
                        strConcat3 = "行程进行中";
                    } else {
                        strConcat3 = "剩余 " + num + " 站" + str3;
                    }
                } else {
                    num = num2;
                    strConcat3 = "预计 " + num6 + " 分钟到达" + str3;
                }
            }
            jSONObject2.put("title", strConcat3);
            jSONObject2.put("progress", iIntValue3);
            jSONObject2.put("color", str15);
            i2 = 1;
            jSONObject2.put("points", 1);
        } else {
            i2 = 1;
            jSONObject2 = null;
        }
        if (jSONObject2 != null) {
            jSONObject.put("multiProgressInfo", jSONObject2);
        }
        jSONObject.put(str2, new JSONObject().put("type", i2).put("pic", c0130d.f2617e ? "miui.focus.pic_weak_signal" : "miui.focus.pic_app"));
        String string2 = new JSONObject().put("param_v2", jSONObject).toString();
        i.d(string2, "toString(...)");
        return string2;
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0031  */
    public static String d(p pVar, C0130d c0130d) throws JSONException {
        boolean z2;
        i.e(pVar, "state");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("protocol", 1);
        jSONObject.put("scene", "template_v2");
        boolean zD = pVar.d();
        boolean z3 = pVar.f2688r;
        if (zD || z3) {
            z2 = true;
        } else {
            Integer num = pVar.f2676e;
            if ((num != null ? num.intValue() : 99) <= 0) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        jSONObject.put("islandFirstFloat", z2);
        jSONObject.put("enableFloat", z2);
        jSONObject.put("updatable", true);
        jSONObject.put("ticker", t(pVar));
        jSONObject.put("reopen", "reopen");
        jSONObject.put("aodTitle", t(pVar));
        jSONObject.put("aodPic", "miui.focus.pic_aod");
        jSONObject.put("picInfo", new JSONObject().put("type", 1).put("pic", c0130d.f2617e ? "miui.focus.pic_weak_signal" : "miui.focus.pic_line_badge_circle"));
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("islandProperty", 1);
        jSONObject2.put("islandTimeout", z3 ? 8 : 7200);
        JSONObject jSONObjectPut = new JSONObject().put("type", 1);
        JSONObject jSONObjectPut2 = new JSONObject().put("type", 1);
        boolean zD2 = pVar.d();
        String str = pVar.f2681k;
        JSONObject jSONObjectPut3 = jSONObjectPut.put("picInfo", jSONObjectPut2.put("pic", (!zD2 || str == null) ? "miui.focus.pic_line_badge" : "miui.focus.pic_line_badge_next")).put("textInfo", new JSONObject().put("title", l(pVar)));
        JSONObject jSONObjectPut4 = new JSONObject().put("type", 2).put("textInfo", new JSONObject().put("title", f(pVar)));
        if (pVar.d() && str != null) {
            jSONObjectPut4.put("picInfo", new JSONObject().put("type", 1).put("pic", "miui.focus.pic_line_badge_next"));
        }
        JSONObject jSONObjectPut5 = new JSONObject().put("imageTextInfoLeft", jSONObjectPut3).put("imageTextInfoRight", jSONObjectPut4);
        i.d(jSONObjectPut5, "put(...)");
        jSONObject2.put("bigIslandArea", jSONObjectPut5);
        jSONObject2.put("shareData", new JSONObject().put("title", l(pVar)).put("pic", "miui.focus.pic_icon_light").put("content", f(pVar)).put("shareContent", t(pVar)));
        jSONObject.put("param_island", jSONObject2);
        String string = jSONObject.toString();
        i.d(string, "toString(...)");
        return string;
    }

    public static void e(Bundle bundle) {
        bundle.remove("miui.focus.param");
        bundle.remove("miui.focus.param.custom");
        bundle.remove("miui.focus.param.channeltype");
        bundle.remove("miui.appIcon");
        bundle.remove("miui.focus.pics");
        bundle.remove("miui.focus.actions");
        bundle.remove("miui.focus.rv");
        bundle.remove("miui.focus.rvNight");
        bundle.remove("miui.focus.rv.fullAod");
        bundle.remove("miui.focus.rv.island.expand");
        bundle.remove("miui.focus.ticker");
    }

    public static String f(p pVar) {
        String strB = pVar.b();
        if (strB != null) {
            return strB;
        }
        String str = pVar.f2674c;
        if (str != null) {
            return str;
        }
        String str2 = pVar.f2675d;
        if (str2 != null) {
            return str2;
        }
        String str3 = pVar.f2673b;
        return str3 == null ? pVar.f2680j.a() : str3;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static String g(Context context) {
        String str;
        String str2;
        Object objK;
        Object objK2;
        String str3;
        String str4;
        Context context2;
        String str5;
        Object objK3;
        String str6;
        Object objK4;
        String str7;
        String str8;
        String str9;
        String str10;
        Object objK5;
        String str11;
        long j2;
        Object objK6;
        String strConcat;
        String str12;
        String string;
        Context context3 = context;
        i.e(context3, "ctx");
        String str13 = "status";
        int i2 = 0;
        SharedPreferences sharedPreferences = context3.getSharedPreferences("status", 0);
        F f2 = null;
        String string2 = sharedPreferences.getString("stage", null);
        long j3 = 0;
        if (string2 != null) {
            String string3 = sharedPreferences.getString("detail", "");
            f2 = new F(string2, string3 == null ? "" : string3, sharedPreferences.getLong("at", 0L), sharedPreferences.getInt("proto", 0));
        }
        Object obj = 0L;
        if (f2 == null) {
            str2 = "系统界面进程：未收到任何回报\n说明模块还没在 SystemUI 里跑起来（LSPosed 总开关 / 作用域 / 重启）";
        } else {
            String str14 = f2.f2581a;
            switch (str14.hashCode()) {
                case -1323260728:
                    if (str14.equals("live_island")) {
                        str14 = "已加载 · 自建岛已发出";
                    }
                    break;
                case -1184061039:
                    if (str14.equals("inject")) {
                        str14 = "已加载 · 注入过地图通知";
                    }
                    break;
                case -1097519099:
                    if (str14.equals("loaded")) {
                        str14 = "已加载";
                    }
                    break;
                case -532842018:
                    if (str14.equals("test_inject")) {
                        str14 = "已加载 · 自测注入成功";
                    }
                    break;
                case -230185320:
                    if (str14.equals("hook_miss")) {
                        str14 = "已加载 · 注入点未命中（走兜底）";
                    }
                    break;
                case 1094731384:
                    if (str14.equals("hook_ok")) {
                        str14 = "已加载 · 注入点命中";
                    }
                    break;
            }
            long j4 = f2.f2583c;
            if (j4 <= 0) {
                str = "时间未知";
            } else {
                String str15 = new SimpleDateFormat("MM-dd HH:mm:ss", Locale.getDefault()).format(new Date(j4));
                i.d(str15, "format(...)");
                str = str15 + "（" + a(j4) + "）";
            }
            String str16 = f2.f2582b;
            str2 = "系统界面进程：" + str14 + "\n最近回报：" + str + (E1.i.o0(str16) ? "" : "\n细节：".concat(str16));
        }
        String str17 = str2;
        StringBuilder sb = new StringBuilder();
        Iterator it = C0128b.f2601a.iterator();
        while (it.hasNext()) {
            String str18 = (String) it.next();
            i.e(str18, "pkg");
            try {
                objK = Long.valueOf(context3.getSharedPreferences(str13, i2).getLong("map_at_".concat(str18), j3));
            } catch (Throwable th) {
                objK = a.k(th);
            }
            if (objK instanceof h) {
                objK = obj;
            }
            long jLongValue = ((Number) objK).longValue();
            List list = C0128b.f2601a;
            sb.append(C0128b.b(str18));
            sb.append("：");
            if (jLongValue <= j3) {
                sb.append("从未回报\n");
            } else {
                sb.append("已加载（");
                sb.append(a(jLongValue));
                sb.append("）");
                try {
                    objK2 = context3.getSharedPreferences(str13, i2).getString("map_parse_" + str18, "");
                    if (objK2 == null) {
                        objK2 = "";
                    }
                } catch (Throwable th2) {
                    objK2 = a.k(th2);
                }
                if (objK2 instanceof h) {
                    objK2 = "";
                }
                String str19 = (String) objK2;
                Object obj2 = obj;
                Iterator it2 = it;
                String str20 = str17;
                if (E1.i.o0(str19)) {
                    str3 = "line=";
                    str4 = "next=";
                    context2 = context;
                    try {
                        SharedPreferences sharedPreferences2 = context2.getSharedPreferences(str13, 0);
                        StringBuilder sb2 = new StringBuilder("map_detail_");
                        str5 = str18;
                        try {
                            sb2.append(str5);
                            objK3 = sharedPreferences2.getString(sb2.toString(), "");
                            if (objK3 == null) {
                                objK3 = "";
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            objK3 = a.k(th);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        str5 = str18;
                    }
                    if (objK3 instanceof h) {
                        objK3 = "";
                    }
                    String str21 = (String) objK3;
                    if (E1.i.o0(str21)) {
                        str6 = " · ";
                    } else {
                        str6 = " · ";
                        sb.append(str6);
                        sb.append(E1.i.z0(str21, 80));
                    }
                } else {
                    sb.append("\n  最近一条通知：");
                    if (E1.i.f0(str19, "terminal", false)) {
                        String strY0 = E1.i.y0(E1.i.w0(str19, "line=", ""), '|');
                        if (E1.i.o0(strY0)) {
                            strY0 = "线路未知";
                        }
                        string = "行程结束（" + ((Object) strY0) + "）";
                    } else {
                        if (E1.i.f0(str19, "not_navi", false)) {
                            String strY1 = E1.i.y0(E1.i.w0(str19, "title=", ""), '|');
                            String strY2 = E1.i.y0(E1.i.w0(str19, "card=", ""), '|');
                            String string4 = E1.i.A0(p.b0(E1.i.o0(strY2) ? strY1 : strY2, (char) 166)).toString();
                            string = "未识别" + (E1.i.o0(string4) ? "" : "（原文：" + E1.i.z0(string4, 40) + "）");
                        } else {
                            String strY3 = E1.i.y0(E1.i.w0(str19, "line=", ""), '|');
                            str3 = "line=";
                            String strY4 = E1.i.y0(E1.i.w0(str19, "next=", ""), '|');
                            str4 = "next=";
                            String strY5 = E1.i.y0(E1.i.w0(str19, "remain=", ""), '|');
                            str12 = str13;
                            String strY6 = E1.i.y0(E1.i.w0(str19, "stations=", ""), '|');
                            if (E1.i.o0(strY3) && E1.i.o0(strY4)) {
                                string = "已处理（" + E1.i.z0(str19, 50) + "）";
                            } else {
                                StringBuilder sb3 = new StringBuilder("已识别 · ");
                                if (E1.i.o0(strY3)) {
                                    strY3 = "线路未知";
                                }
                                sb3.append(strY3);
                                sb3.append(" / ");
                                if (E1.i.o0(strY4)) {
                                    strY4 = "站名未知";
                                }
                                sb3.append(strY4);
                                if (!strY5.equals("null") && !E1.i.o0(strY5)) {
                                    sb3.append(" · 剩");
                                    sb3.append(strY5);
                                    sb3.append("站");
                                }
                                if (!strY6.equals("null") && !E1.i.o0(strY6) && !strY6.equals("0")) {
                                    sb3.append(" · 站序");
                                    sb3.append(strY6);
                                    sb3.append("站");
                                }
                                string = sb3.toString();
                                i.d(string, "toString(...)");
                            }
                        }
                        sb.append(string);
                        context2 = context;
                        str6 = " · ";
                        str5 = str18;
                        str13 = str12;
                    }
                    str12 = str13;
                    str3 = "line=";
                    str4 = "next=";
                    sb.append(string);
                    context2 = context;
                    str6 = " · ";
                    str5 = str18;
                    str13 = str12;
                }
                String str22 = str6;
                try {
                    objK4 = context2.getSharedPreferences(str13, 0).getString("map_navi_" + str5, "");
                    if (objK4 == null) {
                        objK4 = "";
                    }
                } catch (Throwable th5) {
                    objK4 = a.k(th5);
                }
                if (objK4 instanceof h) {
                    objK4 = "";
                }
                String str23 = (String) objK4;
                if (E1.i.o0(str23)) {
                    str7 = str5;
                    str8 = str4;
                    str9 = "stations=";
                } else {
                    sb.append("\n  ");
                    if (E1.i.f0(str23, "state|", false)) {
                        String strY7 = E1.i.y0(E1.i.w0(str23, str3, ""), '|');
                        str7 = str5;
                        str8 = str4;
                        String strY8 = E1.i.y0(E1.i.w0(str23, str8, ""), '|');
                        String strY9 = E1.i.y0(E1.i.w0(str23, "stations=", ""), '|');
                        str9 = "stations=";
                        StringBuilder sb4 = new StringBuilder("直连导航数据：已读到 · ");
                        if (E1.i.o0(strY7)) {
                            strY7 = "线路未知";
                        }
                        sb4.append(strY7);
                        sb4.append(" / ");
                        if (E1.i.o0(strY8)) {
                            strY8 = "站名未知";
                        }
                        sb4.append(strY8);
                        if (!E1.i.o0(strY9) && !strY9.equals("0") && !strY9.equals("null")) {
                            sb4.append(" · 站序");
                            sb4.append(strY9);
                            sb4.append("站");
                        }
                        strConcat = sb4.toString();
                        i.d(strConcat, "toString(...)");
                    } else {
                        str7 = str5;
                        str8 = str4;
                        str9 = "stations=";
                        if (E1.i.f0(str23, "scan|miss", false)) {
                            strConcat = "直连导航数据：未找到导航对象（已退回通知解析）";
                        } else if (E1.i.f0(str23, "scan|ok", false)) {
                            strConcat = "直连导航数据：已装配（" + E1.i.z0(E1.i.w0(str23, "scan|ok|", ""), 60) + "）";
                        } else {
                            strConcat = E1.i.f0(str23, "install|", false) ? "直连导航数据：".concat(E1.i.z0(E1.i.w0(str23, "install|", ""), 60)) : "直连导航数据：".concat(E1.i.z0(str23, 60));
                        }
                    }
                    sb.append(strConcat);
                }
                try {
                    SharedPreferences sharedPreferences3 = context.getSharedPreferences(str13, 0);
                    StringBuilder sb5 = new StringBuilder("map_screen_");
                    str10 = str7;
                    try {
                        sb5.append(str10);
                        objK5 = sharedPreferences3.getString(sb5.toString(), "");
                        if (objK5 == null) {
                            objK5 = "";
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        objK5 = a.k(th);
                    }
                } catch (Throwable th7) {
                    th = th7;
                    str10 = str7;
                }
                if (objK5 instanceof h) {
                    objK5 = "";
                }
                String str24 = (String) objK5;
                if (E1.i.o0(str24)) {
                    str11 = str13;
                    j2 = 0;
                } else {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    try {
                        str11 = str13;
                        j2 = 0;
                        try {
                            objK6 = Long.valueOf(context.getSharedPreferences(str13, 0).getLong("map_screen_at_" + str10, 0L));
                        } catch (Throwable th8) {
                            th = th8;
                            objK6 = a.k(th);
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        str11 = str13;
                        j2 = 0;
                    }
                    if (objK6 instanceof h) {
                        objK6 = obj2;
                    }
                    if (jCurrentTimeMillis - ((Number) objK6).longValue() < 300000) {
                        sb.append("\n  ");
                        String strY10 = E1.i.y0(E1.i.w0(str24, str3, ""), '|');
                        String strY11 = E1.i.y0(E1.i.w0(str24, "dest=", ""), '|');
                        String strY12 = E1.i.y0(E1.i.w0(str24, str8, ""), '|');
                        String strY13 = E1.i.y0(E1.i.w0(str24, str9, ""), '|');
                        String strY14 = E1.i.y0(E1.i.w0(str24, "raw=", ""), '|');
                        StringBuilder sb6 = new StringBuilder("屏幕抓站点：");
                        sb6.append(E1.i.o0(strY13) ? "0" : strY13);
                        sb6.append(" 站");
                        if (!E1.i.o0(strY11) && !strY11.equals("null")) {
                            sb6.append(" · 终点 ");
                            sb6.append(E1.i.z0(strY11, 12));
                        }
                        if (!E1.i.o0(strY12) && !strY12.equals("null")) {
                            sb6.append(" · 下一站 ");
                            sb6.append(E1.i.z0(strY12, 10));
                        }
                        if (!E1.i.o0(strY10) && !strY10.equals("null")) {
                            sb6.append(str22);
                            sb6.append(strY10);
                        }
                        if (!E1.i.o0(strY14)) {
                            sb6.append("\n    原文：");
                            sb6.append(p.b0(E1.i.z0(strY14, 90), (char) 166));
                        }
                        String string5 = sb6.toString();
                        i.d(string5, "toString(...)");
                        sb.append(string5);
                    }
                }
                sb.append('\n');
                j3 = j2;
                obj = obj2;
                it = it2;
                str17 = str20;
                str13 = str11;
                i2 = 0;
                context3 = context;
            }
        }
        String string6 = sb.toString();
        i.d(string6, "toString(...)");
        return str17 + "\n" + E1.i.C0(string6).toString();
    }

    /* JADX WARN: Code duplicated, block: B:49:0x0267  */
    public static Bitmap h(p pVar, int i2, int i3, float f2, G g2, String str, float f3) {
        int i4;
        int i5;
        float f4;
        int i6;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i3, Bitmap.Config.ARGB_8888);
        i.d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f5 = 33.0f * f2;
        float f6 = (12.0f * f2) / 2.0f;
        String str2 = pVar.f2673b;
        H h2 = pVar.f2680j;
        int iF = AbstractC0142g.f(str2, h2);
        float f7 = i2;
        float[] fArr = f2599d;
        float[] fArr2 = {fArr[0] * f7, fArr[1] * f7, fArr[2] * f7};
        int i7 = g2.f2586b;
        float f8 = fArr2[i7];
        float fR = c.r(f7 * f3, 0.0f, f7);
        float f9 = f5 - f6;
        float f10 = f5 + f6;
        canvas.drawRoundRect(new RectF(0.0f, f9, f7, f10), f6, f6, AbstractC0026n.e(1, 788529151));
        if (fR > 1.0f) {
            int i8 = iF | (-16777216);
            RectF rectF = new RectF(0.0f, f9, fR, f10);
            Paint paint = new Paint(1);
            i4 = iF;
            paint.setShader(new LinearGradient(0.0f, f5, fR, f5, new int[]{i8, i8, iF & 16777215}, new float[]{0.0f, 0.78f, 1.0f}, Shader.TileMode.CLAMP));
            canvas.drawRoundRect(rectF, f6, f6, paint);
        } else {
            i4 = iF;
        }
        Paint paint2 = new Paint(1);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_IN));
        paint2.setShader(new LinearGradient(0.0f, 0.0f, f7, 0.0f, new int[]{0, -16777216, -16777216, 0}, new float[]{0.0f, 0.12f, 0.88f, 1.0f}, Shader.TileMode.CLAMP));
        canvas.drawRect(0.0f, 0.0f, f7, i3, paint2);
        String strK = k(pVar.f2673b);
        if (strK.length() == 0) {
            i5 = 1;
        } else {
            float f11 = 15.0f * f2;
            float f12 = f2 * 6.0f;
            Paint paintE = AbstractC0026n.e(1, -1);
            paintE.setTextSize(f2 * 10.0f);
            paintE.setTypeface(Typeface.DEFAULT_BOLD);
            float f13 = 1.0f * f2;
            float f14 = f11 / 2.0f;
            float f15 = f5 - f14;
            RectF rectF2 = new RectF(f13, f15, (2 * f12) + paintE.measureText(strK) + f13, f11 + f15);
            i5 = 1;
            canvas.drawRoundRect(rectF2, f14, f14, AbstractC0026n.e(1, i4));
            canvas.drawText(strK, f13 + f12, f5 - ((paintE.ascent() + paintE.descent()) / 2.0f), paintE);
        }
        Paint paint3 = new Paint(i5);
        paint3.setStyle(Paint.Style.FILL);
        Paint paint4 = new Paint(i5);
        paint4.setStyle(Paint.Style.STROKE);
        int i9 = 0;
        while (true) {
            if (i9 >= 3) {
                break;
            }
            if (g2.f2585a[i9] >= 0) {
                boolean z2 = i9 == i7;
                paint4.setColor(z2 ? -855638017 : 1728053247);
                paint4.setStrokeWidth((z2 ? 2.2f : 1.6f) * f2);
                canvas.drawCircle(fArr2[i9], f5, (z2 ? 6.0f : 4.0f) * f2, paint4);
                if (z2) {
                    paint3.setColor(872415231);
                    canvas.drawCircle(fArr2[i9], f5, f2 * 2.2f, paint3);
                }
            }
            i9++;
        }
        if (fR > 0.0f) {
            Paint paintE2 = AbstractC0026n.e(1, -2130706433);
            paintE2.setMaskFilter(new BlurMaskFilter(7.0f * f2, BlurMaskFilter.Blur.NORMAL));
            canvas.drawCircle(fR, f5, 9.0f * f2, paintE2);
            paint3.setColor(-1);
            canvas.drawCircle(fR, f5, 5.2f * f2, paint3);
            paint3.setColor(i4);
            canvas.drawCircle(fR, f5, 2.1f * f2, paint3);
        }
        if (pVar.f2691u.size() == 2 && (i6 = g2.f2589e) > 2 && !pVar.f2688r) {
            Paint paintE3 = AbstractC0026n.e(1, -1711276033);
            paintE3.setTextSize(10.5f * f2);
            paintE3.setTypeface(Typeface.DEFAULT_BOLD);
            paintE3.setTextAlign(Paint.Align.CENTER);
            canvas.drawText(i6 + "站", f7 / 2.0f, f5 - ((paintE3.ascent() + paintE3.descent()) / 2.0f), paintE3);
        }
        if (str == null || E1.i.o0(str)) {
            f4 = f8;
        } else {
            String strK2 = k(str);
            if (strK2.length() == 0) {
                f4 = f8;
            } else {
                Paint paintE4 = AbstractC0026n.e(1, -1);
                paintE4.setTextSize(9.5f * f2);
                paintE4.setTypeface(Typeface.DEFAULT_BOLD);
                float f16 = 5.0f * f2;
                float f17 = 17.0f * f2;
                float fMeasureText = ((2 * f16) + paintE4.measureText(strK2)) / 2.0f;
                float f18 = f2 * 2.0f;
                float f19 = fMeasureText + f18;
                float f20 = (f7 - fMeasureText) - f18;
                f4 = f8;
                float fR2 = c.r(f4, f19, f20);
                float f21 = (f9 - f17) - (4.0f * f2);
                RectF rectF3 = new RectF(fR2 - fMeasureText, f21, fR2 + fMeasureText, f21 + f17);
                float f22 = 4.5f * f2;
                Paint paint5 = new Paint(1);
                paint5.setColor(AbstractC0142g.f(str, h2));
                canvas.drawRoundRect(rectF3, f22, f22, paint5);
                canvas.drawText(strK2, rectF3.left + f16, ((f17 / 2.0f) + f21) - ((paintE4.ascent() + paintE4.descent()) / 2.0f), paintE4);
            }
        }
        if (pVar.e() && str != null && !E1.i.o0(str)) {
            float f23 = 8.0f * f2;
            float f24 = 24.0f * f2;
            float f25 = 10.0f * f2;
            float f26 = f4 + f23;
            float f27 = (f7 - f25) - f26;
            float f28 = f4 - f23;
            float f29 = f28 - f25;
            boolean z3 = f27 >= f24 || f27 >= f29;
            float f30 = z3 ? f26 : f28;
            if (!z3) {
                f27 = f29;
            }
            float fMin = Math.min(50.0f * f2, f27);
            if (fMin >= f24 * 0.6f) {
                float f31 = z3 ? fMin + f30 : f30 - fMin;
                Paint paintE5 = AbstractC0026n.e(1, -1275068417);
                paintE5.setStyle(Paint.Style.STROKE);
                float f32 = f2 * 2.0f;
                paintE5.setStrokeWidth(f32);
                paintE5.setStrokeCap(Paint.Cap.ROUND);
                float f33 = 3.2f * f2;
                paintE5.setPathEffect(new DashPathEffect(new float[]{f33, f33}, 0.0f));
                canvas.drawLine(f30, f5, f31, f5, paintE5);
                canvas.drawCircle(f31, f5, 2.6f * f2, AbstractC0026n.e(1, -855638017));
                int i10 = (int) (12 * f2);
                Bitmap bitmapH = q.h(i10);
                if (bitmapH != null) {
                    float f34 = i10;
                    canvas.drawBitmap(bitmapH, f31 - (f34 / 2.0f), (f9 - f34) - f32, (Paint) null);
                }
            }
        }
        return bitmapCreateBitmap;
    }

    public static Notification.Action i(Notification notification) {
        String string;
        Notification.Action[] actionArr = notification.actions;
        if (actionArr == null) {
            return null;
        }
        String[] strArr = {"结束", "退出", "停止", "End", "Stop", "Exit"};
        for (Notification.Action action : actionArr) {
            CharSequence charSequence = action.title;
            if (charSequence != null && (string = charSequence.toString()) != null) {
                for (int i2 = 0; i2 < 6; i2++) {
                    if (E1.i.f0(string, strArr[i2], true)) {
                        return action;
                    }
                }
            }
        }
        return null;
    }

    public static boolean j(MainActivity mainActivity) {
        Object objK;
        ComponentName componentNameUnflattenFromString;
        boolean z2 = true;
        try {
            String string = Settings.Secure.getString(mainActivity.getContentResolver(), "enabled_notification_listeners");
            if (string == null) {
                return false;
            }
            List listV0 = E1.i.v0(string, new char[]{':'});
            if (!listV0.isEmpty()) {
                Iterator it = listV0.iterator();
                do {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    componentNameUnflattenFromString = ComponentName.unflattenFromString((String) it.next());
                } while (!i.a(componentNameUnflattenFromString != null ? componentNameUnflattenFromString.getPackageName() : null, mainActivity.getPackageName()));
            } else {
                z2 = false;
                break;
            }
            objK = Boolean.valueOf(z2);
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Object obj = Boolean.FALSE;
        if (objK instanceof h) {
            objK = obj;
        }
        return ((Boolean) objK).booleanValue();
    }

    public static String k(String str) {
        String string = str != null ? E1.i.A0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        return string.length() == 0 ? "" : E1.i.s0(E1.i.s0(string, "地铁"), "公交");
    }

    public static String l(p pVar) {
        String str = pVar.f2673b;
        String string = str != null ? E1.i.A0(str).toString() : null;
        if (string == null) {
            string = "";
        }
        int length = string.length();
        H h2 = pVar.f2680j;
        if (length == 0) {
            return h2.a();
        }
        if (h2 == H.f2591e) {
            return p.d0(string, "公交") ? string : "公交".concat(string);
        }
        return p.d0(string, "地铁") ? string : "地铁".concat(string);
    }

    public static String m(String str) {
        List listSubList;
        List listA0 = D1.i.a0(new d(E1.i.q0(str), true, new b(1)));
        List listA1 = D1.i.a0(new D1.f(new d(E1.i.q0(""), true, new b(2)), new b(3)));
        if (listA1.isEmpty()) {
            return l.k0(listA0, "\n", null, null, null, 62);
        }
        ArrayList arrayList = new ArrayList(listA1.size() + listA0.size());
        arrayList.addAll(listA0);
        arrayList.addAll(listA1);
        if (arrayList.size() > 1000) {
            listSubList = arrayList;
            listSubList = arrayList.subList(arrayList.size() - 1000, arrayList.size());
        }
        listSubList = arrayList;
        List list = listSubList;
        i.b(list);
        return l.k0(list, "\n", null, null, null, 62);
    }

    /* JADX WARN: Code duplicated, block: B:130:0x0242  */
    /* JADX WARN: Code duplicated, block: B:151:0x030b  */
    /* JADX WARN: Code duplicated, block: B:61:0x0149  */
    /* JADX WARN: Code duplicated, block: B:86:0x01bc  */
    public static C0133g n(Notification notification, p pVar, int i2, Context context) {
        Object objK;
        Bitmap bitmap;
        Icon iconCreateWithBitmap;
        Object objK2;
        Object objK3;
        PendingIntent pendingIntent;
        Object objK4;
        Bundle bundle;
        Object objK5;
        Object objK6;
        Object objK7;
        Object objK8;
        i.e(notification, "n");
        i.e(pVar, "state");
        C0130d c0130d = new C0130d(i2);
        List list = C0128b.f2601a;
        boolean z2 = C0128b.f2610k && context != null;
        try {
            objK = z2 ? d(pVar, c0130d) : c(pVar, c0130d);
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            I.b("PAY-01", "build_fail|fallback=standard", thA);
            try {
                objK8 = c(pVar, c0130d);
            } catch (Throwable th2) {
                objK8 = a.k(th2);
            }
            Throwable thA2 = p025j1.i.a(objK8);
            if (thA2 != null) {
                I.b("PAY-06", "build_fail|standard", thA2);
                return null;
            }
            objK = (String) objK8;
            z2 = false;
        }
        String str = (String) objK;
        byte[] bytes = str.getBytes(E1.a.f740a);
        i.d(bytes, "getBytes(...)");
        int length = bytes.length;
        if (length > 6000) {
            boolean z3 = I.f2592a;
            I.b("PAY-02", "too_large|bytes=" + length + "|limit=6000", null);
            return null;
        }
        Object objK9 = p025j1.l.f3281a;
        Bundle bundle2 = new Bundle();
        Icon smallIcon = notification.getSmallIcon();
        if (smallIcon == null) {
            HashMap map = q.f2693a;
            smallIcon = q.e(pVar.f2680j);
        }
        if (smallIcon != null) {
            bundle2.putParcelable("miui.focus.pic_icon_main", smallIcon);
            bundle2.putParcelable("miui.focus.pic_icon_light", smallIcon);
            bundle2.putParcelable("miui.focus.pic_icon_dark", smallIcon);
            bundle2.putParcelable("miui.focus.pic_app", smallIcon);
            bundle2.putParcelable("miui.focus.pic_ticker", smallIcon);
            bundle2.putParcelable("miui.focus.pic_im_badge", smallIcon);
            bundle2.putParcelable("miui.focus.pic_open", smallIcon);
            bundle2.putParcelable("miui.focus.pic_stop", smallIcon);
        }
        HashMap map2 = q.f2693a;
        H h2 = pVar.f2680j;
        i.e(h2, "mode");
        Icon iconE = q.e(h2);
        if (iconE != null) {
            bundle2.putParcelable("miui.focus.pic_aod", iconE);
        }
        Icon iconE2 = q.e(H.f2590d);
        if (iconE2 != null) {
            bundle2.putParcelable("miui.focus.pic_metro", iconE2);
            bundle2.putParcelable("miui.focus.pic_subway", iconE2);
        }
        Icon iconE3 = q.e(H.f2591e);
        if (iconE3 != null) {
            bundle2.putParcelable("miui.focus.pic_bus", iconE3);
        }
        H h3 = pVar.f2680j;
        i.e(h3, "mode");
        HashMap map3 = AbstractC0134h.f2627a;
        String str2 = pVar.f2673b;
        if (str2 == null || E1.i.o0(str2)) {
            bitmap = null;
        } else {
            String str3 = h3.name() + "|" + str2 + "|96|0";
            HashMap map4 = AbstractC0134h.f2627a;
            bitmap = (Bitmap) map4.get(str3);
            if (bitmap == null) {
                try {
                    objK7 = AbstractC0134h.a(str2, h3, 96, null);
                } catch (Throwable th3) {
                    objK7 = a.k(th3);
                }
                if (objK7 instanceof h) {
                    objK7 = null;
                }
                bitmap = (Bitmap) objK7;
                if (bitmap == null) {
                    bitmap = null;
                } else {
                    if (map4.size() > 24) {
                        map4.clear();
                    }
                    map4.put(str3, bitmap);
                }
            }
        }
        Icon iconCreateWithBitmap2 = bitmap != null ? Icon.createWithBitmap(bitmap) : null;
        if (iconCreateWithBitmap2 != null) {
            bundle2.putParcelable("miui.focus.pic_line_badge", iconCreateWithBitmap2);
        } else {
            HashMap map5 = q.f2693a;
            Icon iconCreateWithBitmap3 = Icon.createWithBitmap(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888));
            i.d(iconCreateWithBitmap3, "createWithBitmap(...)");
            bundle2.putParcelable("miui.focus.pic_line_badge", iconCreateWithBitmap3);
        }
        HashMap map6 = q.f2693a;
        String str4 = "circle|" + h3.name() + "|" + str2;
        HashMap map7 = q.f2693a;
        Bitmap bitmap2 = (Bitmap) map7.get(str4);
        if (bitmap2 == null) {
            if (str2 != null) {
                try {
                    String str5 = !E1.i.o0(str2) ? str2 : null;
                    if (str5 != null) {
                        objK6 = q.a(str5, h3);
                    } else {
                        objK6 = null;
                    }
                } catch (Throwable th4) {
                    objK6 = a.k(th4);
                }
            } else {
                objK6 = null;
            }
            if (objK6 instanceof h) {
                objK6 = null;
            }
            bitmap2 = (Bitmap) objK6;
            if (bitmap2 == null) {
                bitmap2 = null;
            } else {
                if (map7.size() > 40) {
                    map7.clear();
                }
                map7.put(str4, bitmap2);
            }
        }
        Icon iconCreateWithBitmap4 = bitmap2 != null ? Icon.createWithBitmap(bitmap2) : null;
        if (iconCreateWithBitmap4 != null) {
            bundle2.putParcelable("miui.focus.pic_line_badge_circle", iconCreateWithBitmap4);
        }
        String str6 = pVar.f2681k;
        if (str6 != null) {
            HashMap map8 = q.f2693a;
            String str7 = "next|" + h3.name() + "|" + str6;
            HashMap map9 = q.f2693a;
            Bitmap bitmap3 = (Bitmap) map9.get(str7);
            if (bitmap3 == null) {
                try {
                    if (E1.i.o0(str6)) {
                        str6 = null;
                    }
                    objK5 = str6 != null ? q.b(str6, h3) : null;
                } catch (Throwable th5) {
                    objK5 = a.k(th5);
                }
                if (objK5 instanceof h) {
                    objK5 = null;
                }
                bitmap3 = (Bitmap) objK5;
                if (bitmap3 == null) {
                    bitmap3 = null;
                } else {
                    if (map9.size() > 40) {
                        map9.clear();
                    }
                    map9.put(str7, bitmap3);
                }
            }
            if (bitmap3 != null) {
                iconCreateWithBitmap = Icon.createWithBitmap(bitmap3);
            } else {
                iconCreateWithBitmap = null;
            }
        } else {
            iconCreateWithBitmap = null;
        }
        if (iconCreateWithBitmap == null) {
            HashMap map10 = q.f2693a;
            iconCreateWithBitmap = Icon.createWithBitmap(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888));
            i.d(iconCreateWithBitmap, "createWithBitmap(...)");
        }
        bundle2.putParcelable("miui.focus.pic_line_badge_next", iconCreateWithBitmap);
        try {
            bundle2.putParcelable("miui.focus.pic_walker", q.g());
            bundle2.putParcelable("miui.focus.pic_weak_signal", q.i());
            Icon iconCreateWithBitmap5 = Icon.createWithBitmap(Bitmap.createBitmap(1, 1, Bitmap.Config.ARGB_8888));
            i.d(iconCreateWithBitmap5, "createWithBitmap(...)");
            bundle2.putParcelable("miui.focus.pic_none", iconCreateWithBitmap5);
            objK2 = objK9;
        } catch (Throwable th6) {
            objK2 = a.k(th6);
        }
        Throwable thA3 = p025j1.i.a(objK2);
        if (thA3 != null) {
            boolean z4 = I.f2592a;
            AbstractC0026n.n("glyphs|fail|", thA3.getMessage(), "PAY-03");
        }
        float f2 = Resources.getSystem().getDisplayMetrics().density;
        int iF = AbstractC0142g.f(str2, h3);
        try {
            bundle2.putParcelable("miui.focus.pic_forward", Icon.createWithBitmap(r.c(h3, iF, f2)));
            bundle2.putParcelable("miui.focus.pic_middle", Icon.createWithBitmap(r.d(true, iF, f2)));
            bundle2.putParcelable("miui.focus.pic_middle_off", Icon.createWithBitmap(r.d(false, iF, f2)));
            bundle2.putParcelable("miui.focus.pic_end", Icon.createWithBitmap(r.b(true, iF, f2)));
            bundle2.putParcelable("miui.focus.pic_end_off", Icon.createWithBitmap(r.b(false, iF, f2)));
        } catch (Throwable th7) {
            objK9 = a.k(th7);
        }
        Throwable thA4 = p025j1.i.a(objK9);
        if (thA4 != null) {
            boolean z5 = I.f2592a;
            AbstractC0026n.n("progress|fail|", thA4.getMessage(), "PAY-04");
        }
        Notification.Action actionI = i(notification);
        if (actionI == null) {
            bundle = null;
        } else {
            try {
                objK3 = actionI.getIcon();
            } catch (Throwable th8) {
                objK3 = a.k(th8);
            }
            if (objK3 instanceof h) {
                objK3 = null;
            }
            Icon smallIcon2 = (Icon) objK3;
            if ((smallIcon2 == null && (smallIcon2 = notification.getSmallIcon()) == null) || (pendingIntent = actionI.actionIntent) == null) {
                bundle = null;
            } else {
                try {
                    objK4 = new Notification.Action.Builder(smallIcon2, "结束行程", pendingIntent).build();
                    i.d(objK4, "build(...)");
                } catch (Throwable th9) {
                    objK4 = a.k(th9);
                }
                if (objK4 instanceof h) {
                    objK4 = null;
                }
                Notification.Action action = (Notification.Action) objK4;
                if (action == null) {
                    bundle = null;
                } else {
                    bundle = new Bundle();
                    bundle.putParcelable("miui.focus.action_complete", action);
                }
            }
        }
        return new C0133g(str, bundle2, bundle, z2);
    }

    public static String o(Notification notification) {
        Bundle bundle;
        String string;
        if (notification == null || (bundle = notification.extras) == null || (string = bundle.getString("subwayisland.origin")) == null) {
            return null;
        }
        if (notification.extras.containsKey("miui.focus.param") || notification.extras.containsKey("miui.focus.param.custom")) {
            return string;
        }
        return null;
    }

    public static String p(String str, Context context) {
        Object objK;
        try {
            PackageManager packageManager = context.getPackageManager();
            PackageInfo packageInfo = Build.VERSION.SDK_INT >= 33 ? packageManager.getPackageInfo(str, PackageManager.PackageInfoFlags.of(0L)) : packageManager.getPackageInfo(str, 0);
            String str2 = packageInfo.versionName;
            if (str2 == null) {
                str2 = "?";
            }
            objK = str2 + " (" + String.valueOf(packageInfo.getLongVersionCode()) + ")";
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (p025j1.i.a(objK) != null) {
            objK = "未安装";
        }
        return (String) objK;
    }

    public static String q(Context context, int i2) {
        Object objK;
        i.e(context, "ctx");
        try {
            File file = new File(context.getFilesDir(), "cross.log");
            objK = !file.exists() ? "" : AbstractC0274s.m(file);
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = "";
        }
        String str = (String) objK;
        if (E1.i.o0(str)) {
            return "";
        }
        List listA0 = D1.i.a0(E1.i.q0(str));
        return listA0.size() <= i2 ? E1.i.C0(str).toString() : l.k0(l.s0(i2, listA0), "\n", null, null, null, 62);
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0029  */
    /* JADX WARN: Code duplicated, block: B:17:0x0030  */
    /* JADX WARN: Code duplicated, block: B:19:0x0033  */
    /* JADX WARN: Code duplicated, block: B:20:0x0039  */
    /* JADX WARN: Code duplicated, block: B:23:0x003f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0044  */
    /* JADX WARN: Code duplicated, block: B:27:0x0049  */
    /* JADX WARN: Code duplicated, block: B:28:0x004b  */
    /* JADX WARN: Code duplicated, block: B:34:0x005a  */
    /* JADX WARN: Code duplicated, block: B:37:0x005e  */
    /* JADX WARN: Code duplicated, block: B:39:0x006a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x006c  */
    /* JADX WARN: Code duplicated, block: B:42:0x0074  */
    /* JADX WARN: Code duplicated, block: B:43:0x0076  */
    /* JADX WARN: Code duplicated, block: B:46:0x007c  */
    /* JADX WARN: Code duplicated, block: B:48:0x0081  */
    /* JADX WARN: Code duplicated, block: B:51:0x008a  */
    /* JADX WARN: Code duplicated, block: B:53:0x008d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0092  */
    public static G r(p pVar) {
        int i2;
        int iIntValue;
        int iIntValue2;
        int i3;
        Integer num;
        int iIntValue3;
        int i4;
        int i5;
        int iS;
        boolean z2;
        int[] iArr;
        int i6;
        Integer numValueOf;
        int iIntValue4;
        int i7;
        i.e(pVar, "state");
        int size = pVar.f2691u.size();
        Integer numValueOf2 = Integer.valueOf(size);
        if (size < 2) {
            numValueOf2 = null;
        }
        Integer num2 = pVar.f2678h;
        if (numValueOf2 == null) {
            if (num2 != null) {
                iIntValue = num2.intValue();
            } else {
                i2 = 2;
            }
            if (num2 == null) {
                iIntValue2 = i2;
            } else {
                if (num2.intValue() < i2) {
                    num2 = null;
                }
                if (num2 != null) {
                    iIntValue2 = num2.intValue();
                } else {
                    iIntValue2 = i2;
                }
            }
            num = pVar.f2692v;
            if (num != null) {
                iIntValue3 = num.intValue();
            } else {
                iIntValue3 = 0;
            }
            i4 = i2 - 1;
            if (i4 < 0) {
                i5 = 0;
            } else {
                i5 = i4;
            }
            iS = c.s(iIntValue3, 0, i5);
            if (!pVar.f2688r || iS >= i4) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (size < 2) {
                return new G(new int[]{-1, -1, -1}, 0, z2, i2, iIntValue2);
            }
            if (size == 2) {
                int[] iArr2 = {0, -1, 1};
                if (z2) {
                    i7 = 2;
                } else {
                    i7 = 0;
                }
                return new G(iArr2, i7, z2, i2, iIntValue2);
            }
            iArr = new int[3];
            for (i3 = 0; i3 < 3; i3++) {
                i6 = iS + i3;
                numValueOf = Integer.valueOf(i6);
                if (i6 >= size) {
                    numValueOf = null;
                }
                if (numValueOf != null) {
                    iIntValue4 = numValueOf.intValue();
                } else {
                    iIntValue4 = -1;
                }
                iArr[i3] = iIntValue4;
            }
            return new G(iArr, 0, z2, i2, iIntValue2);
        }
        iIntValue = numValueOf2.intValue();
        i2 = iIntValue;
        if (num2 == null) {
            iIntValue2 = i2;
        } else {
            if (num2.intValue() < i2) {
                num2 = null;
            }
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = i2;
            }
        }
        num = pVar.f2692v;
        if (num != null) {
            iIntValue3 = num.intValue();
        } else {
            iIntValue3 = 0;
        }
        i4 = i2 - 1;
        if (i4 < 0) {
            i5 = 0;
        } else {
            i5 = i4;
        }
        iS = c.s(iIntValue3, 0, i5);
        if (pVar.f2688r) {
            z2 = true;
        } else {
            z2 = true;
        }
        if (size < 2) {
            return new G(new int[]{-1, -1, -1}, 0, z2, i2, iIntValue2);
        }
        if (size == 2) {
            int[] iArr3 = {0, -1, 1};
            if (z2) {
                i7 = 2;
            } else {
                i7 = 0;
            }
            return new G(iArr3, i7, z2, i2, iIntValue2);
        }
        iArr = new int[3];
        while (i3 < 3) {
            i6 = iS + i3;
            numValueOf = Integer.valueOf(i6);
            if (i6 >= size) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                iIntValue4 = numValueOf.intValue();
            } else {
                iIntValue4 = -1;
            }
            iArr[i3] = iIntValue4;
        }
        return new G(iArr, 0, z2, i2, iIntValue2);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x00ee  */
    /* JADX WARN: Code duplicated, block: B:28:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:41:0x0108  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a4 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static String s(Context context) {
        Object objK;
        Object obj;
        BufferedReader bufferedReader;
        String strL;
        Object objK2;
        i.e(context, "ctx");
        StringBuilder sb = new StringBuilder("地铁岛 0.10.1\n设备: ");
        sb.append(Build.MANUFACTURER);
        sb.append(' ');
        sb.append(Build.MODEL);
        sb.append("\n系统: ");
        sb.append(Build.VERSION.RELEASE);
        sb.append(" (API ");
        sb.append(Build.VERSION.SDK_INT);
        sb.append(")\n协议: ");
        C0132f c0132f = C0132f.f2619a;
        sb.append(C0132f.a(context));
        sb.append(" · 超级岛: ");
        sb.append(c0132f.b() ? "支持" : "不支持/未知");
        sb.append("\nRoot: ");
        List list = l.f2642a;
        List listY = m.Y("/system/bin/su", "/system/xbin/su", "/sbin/su", "/data/adb/ksu/bin/su", "/debug_ramdisk/su");
        boolean zBooleanValue = true;
        if (listY.isEmpty()) {
            try {
                Process processStart = new ProcessBuilder("sh", "-c", "command -v su").redirectErrorStream(true).start();
                InputStream inputStream = processStart.getInputStream();
                i.d(inputStream, "getInputStream(...)");
                bufferedReader = new BufferedReader(new InputStreamReader(inputStream, E1.a.f740a), 8192);
                try {
                    strL = AbstractC0278w.l(bufferedReader);
                    bufferedReader.close();
                    processStart.waitFor(3L, TimeUnit.SECONDS);
                    if (E1.i.A0(strL).toString().length() > 0) {
                        zBooleanValue = false;
                    }
                    objK = Boolean.valueOf(zBooleanValue);
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        p032m1.b.e(bufferedReader, th);
                        throw th2;
                    }
                }
            } catch (Throwable th3) {
                objK = a.k(th3);
            }
            obj = Boolean.FALSE;
            if (objK instanceof h) {
                objK = obj;
            }
            zBooleanValue = ((Boolean) objK).booleanValue();
        } else {
            Iterator it = listY.iterator();
            while (true) {
                if (it.hasNext()) {
                    try {
                        objK2 = Boolean.valueOf(new File((String) it.next()).exists());
                    } catch (Throwable th4) {
                        objK2 = a.k(th4);
                    }
                    Object obj2 = Boolean.FALSE;
                    if (objK2 instanceof h) {
                        objK2 = obj2;
                    }
                    if (((Boolean) objK2).booleanValue()) {
                    }
                } else {
                    Process processStart2 = new ProcessBuilder("sh", "-c", "command -v su").redirectErrorStream(true).start();
                    InputStream inputStream2 = processStart2.getInputStream();
                    i.d(inputStream2, "getInputStream(...)");
                    bufferedReader = new BufferedReader(new InputStreamReader(inputStream2, E1.a.f740a), 8192);
                    strL = AbstractC0278w.l(bufferedReader);
                    bufferedReader.close();
                    processStart2.waitFor(3L, TimeUnit.SECONDS);
                    if (E1.i.A0(strL).toString().length() > 0) {
                        zBooleanValue = false;
                    }
                    objK = Boolean.valueOf(zBooleanValue);
                    obj = Boolean.FALSE;
                    if (objK instanceof h) {
                        objK = obj;
                    }
                    zBooleanValue = ((Boolean) objK).booleanValue();
                }
            }
        }
        sb.append(zBooleanValue ? "有 su" : "未检测到 su");
        sb.append("\n开关: 总=");
        List list2 = C0128b.f2601a;
        sb.append(C0128b.f2602b);
        sb.append(" 系统侧=");
        sb.append(C0128b.f2603c);
        sb.append(" 地图侧=");
        sb.append(C0128b.f2604d);
        sb.append(" 屏幕抓取=");
        sb.append(C0128b.f2607h);
        sb.append(" 自建岛=");
        sb.append(C0128b.f2608i);
        sb.append('\n');
        for (String str : C0128b.f2601a) {
            List list3 = C0128b.f2601a;
            sb.append(C0128b.b(str));
            sb.append(": ");
            sb.append(p(str, context));
            sb.append('\n');
        }
        sb.append("系统界面: ");
        sb.append(p("com.android.systemui", context));
        String string = sb.toString();
        i.d(string, "toString(...)");
        return string;
    }

    public static String t(p pVar) {
        i.e(pVar, "state");
        if (pVar.f2688r) {
            String str = pVar.f2675d;
            if (str == null) {
                str = "终点";
            }
            return "已到达 ".concat(str);
        }
        if (!pVar.d()) {
            Integer num = pVar.f2676e;
            return (num != null && num.intValue() == 1) ? "下一站 ".concat(f(pVar)) : "当前站 ".concat(f(pVar));
        }
        boolean zE = pVar.e();
        String str2 = pVar.f2681k;
        if (zE) {
            return "步行换乘 " + str2;
        }
        return "换乘 " + str2;
    }
}
