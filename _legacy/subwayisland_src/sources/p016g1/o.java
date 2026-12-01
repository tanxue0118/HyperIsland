package p016g1;

import E1.d;
import E1.e;
import E1.h;
import E1.i;
import E1.p;
import F1.C0068o;
import M.C;
import android.app.Notification;
import android.os.Bundle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.regex.Matcher;
import p000a.a;
import p004b0.c;
import p028k1.k;
import p028k1.l;
import p028k1.m;
import p028k1.n;
import p028k1.t;

/* JADX INFO: loaded from: classes.dex */
public final class o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final o f2647a = new o();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h f2648b = new h("([0-9]{1,2}|[一二三四五六七八九十]{1,3}|APM|apm|磁浮)\\s*号线");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final h f2649c = new h("((?:[A-Za-z]{1,3}|特|快|专|夜)?\\s*[0-9]{1,4})\\s*路");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final h f2650d = new h("换乘\\s*(?:地铁)?\\s*([0-9]{1,2}|[一二三四五六七八九十]{1,3}|APM|apm|磁浮)\\s*号线");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f2651e = new h("换乘\\s*((?:[A-Za-z]{1,3}|特|快|专|夜)?\\s*[0-9]{1,4})\\s*路");
    public static final h f = new h("(?:(?:在|到|至)\\s*)?([^\\s，,。;；|｜、]{2,12}?)站\\s*换乘");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f2652g = new h("换乘\\s*[^\\s，,。;；|｜、]{1,12}");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f2653h = new h("步行\\s*(?:约|大约)?\\s*([0-9]{1,4})\\s*米");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f2654i = new h("步行\\s*(?:约|大约)?\\s*([0-9]{1,2})\\s*分钟");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f2655j = new h("(?:下一站|下站|前方到站|即将到达|即将抵达|即将进站|即将到站)[：:，,\\s]*([^\\s，,。;；|｜、]{1,12})");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h f2656k = new h("(?:当前站|本站|正在通过|即将通过|已经过)[：:，,\\s]*([^\\s，,。;；|｜、0-9]{1,12})");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final h f2657l = new h("([\\u4e00-\\u9fa5]{2,8})站");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h f2658m = new h("(?:距离|距|离)\\s*([^\\s，,。;；|｜、0-9]{2,12}?)\\s*(?:还|尚)?有?\\s*[0-9]{1,2}\\s*站");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h f2659n = new h("(?:还)?(?:有)?\\s*([0-9]{1,2})\\s*站\\s*[，,·|\\s]*([0-9]{1,3})\\s*分钟(?:后)?\\s*(?:在)?\\s*([\\u4e00-\\u9fa5A-Za-z0-9]{2,12}?)\\s*站?\\s*下车");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final h f2660o = new h("(?:开往|往|去往)[：:，,\\s]*([^\\s，,。;；|｜、]{1,12}?)(?:方向)?(?:[\\s，,。;；|｜]|$)");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final h f2661p = new h("(?:剩余|还剩|剩|还有|余)\\s*([0-9]{1,2})\\s*站");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final h f2662q = new h("(?:共|全程|一共|计)\\s*([0-9]{1,2})\\s*站");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final h f2663r = new h("([0-9]{1,2})\\s*/\\s*([0-9]{1,2})\\s*站");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final h f2664s = new h("(?:约|预计|还需|还需约)?\\s*([0-9]{1,3})\\s*分钟(?:后)?(?:到达|抵达)?");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final h f2665t = new h("([0-9]{1,2}:[0-9]{2})\\s*(?:到达|抵达)");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final List f2666u = m.Y("已到达", "已抵达", "导航结束", "行程结束", "已结束", "已退出导航", "退出导航", "已停止导航");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final List f2667v = m.Y("navi", "navigation", "guide", "gps", "daohang", "navigate");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final List f2668w = m.Y("导航", "下一站", "开往", "号线", "地铁", "公交", "巴士", "换乘", "剩余", "到达", "乘车", "步行");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final char[] f2669x = {65292, ',', 12290, '.', 65307, ';', 65306, ':', 65281, '!', 65311, '?', 65288, 65289, '(', ')', 12304, 12305, '/', '\\', '%', 65374, '~', 12289};

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final List f2670y = m.Y("剩余", "还有", "开往", "下一站", "预计", "分钟", "到达", "导航", "公里", "米", "换乘", "步行", "骑行", "驾车", "已到", "即将", "距离", "全程", "票价", "元", "终点", "起始", "站台", "候车", "上车", "下车", "地铁", "公交");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final Set f2671z = a.P("下一", "本站", "终点", "起始", "换乘", "地铁", "公交", "火车", "高铁", "候车", "站台", "上车", "下车", "进站", "出站", "各站", "每站");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final String[] f2646A = {"即将到达", "即将抵达", "即将进站", "到达", "抵达", "前往", "开往", "还有", "剩余", "剩", "约", "在", "从", "由", "经", "至", "往", "距", "离", "是", "的", "过"};

    public static String a(String str) {
        boolean z2;
        String string = i.A0(str).toString();
        while (true) {
            for (boolean z3 = true; z3; z3 = z2) {
                int i2 = 0;
                z2 = false;
                for (String str2 : f2646A) {
                    if (p.d0(string, str2) && string.length() - str2.length() >= 2) {
                        string = string.substring(str2.length());
                        w1.i.d(string, "substring(...)");
                        z2 = true;
                    }
                }
                char[] cArr = {21518, 22312, 21040, 33267, 24448, 36317, 31163, 30340, 36807, 36817};
                while (true) {
                    if (i2 < 10) {
                        int iP0 = i.p0(string, cArr[i2]);
                        if (iP0 < 0 || iP0 > string.length() - 3) {
                            i2++;
                        } else {
                            string = string.substring(iP0 + 1);
                            w1.i.d(string, "substring(...)");
                        }
                    }
                }
            }
            return i.B0(i.A0(string).toString(), 183, 65306, ':', 65292, ',', ' ', 12289);
        }
    }

    public static p b(p pVar) {
        String str;
        Integer num;
        return (pVar.f2681k == null || pVar.f2682l != null || (str = pVar.f2674c) == null || (num = pVar.f2676e) == null || num.intValue() > 1) ? pVar : p.a(pVar, null, null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, false, 0L, null, null, null, 4192255);
    }

    public static boolean c(String str) {
        int length = str.length();
        if (2 > length || length >= 11) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (Character.isDigit(str.charAt(i2))) {
                return false;
            }
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (k.Z(f2669x, str.charAt(i3))) {
                return false;
            }
        }
        List list = f2670y;
        if (list != null && list.isEmpty()) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (i.f0(str, (String) it.next(), false)) {
                return false;
            }
        }
        return true;
    }

    public static /* synthetic */ p e(String str, Notification notification, int i2, String str2) {
        o oVar = f2647a;
        if ((i2 & 4) != 0) {
            str2 = "notif";
        }
        return oVar.d(str, notification, str2, null);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:130:0x022a  */
    /* JADX WARN: Code duplicated, block: B:132:0x022e  */
    /* JADX WARN: Code duplicated, block: B:135:0x024e  */
    /* JADX WARN: Code duplicated, block: B:152:0x02bc  */
    /* JADX WARN: Code duplicated, block: B:155:0x02d4  */
    /* JADX WARN: Code duplicated, block: B:158:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:162:0x02f2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:163:0x02f4  */
    /* JADX WARN: Code duplicated, block: B:166:0x0308  */
    /* JADX WARN: Code duplicated, block: B:169:0x0317  */
    /* JADX WARN: Code duplicated, block: B:173:0x032c A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:186:0x0357  */
    /* JADX WARN: Code duplicated, block: B:189:0x036f  */
    /* JADX WARN: Code duplicated, block: B:191:0x0373 A[EDGE_INSN: B:191:0x0373->B:219:0x0413 BREAK  A[LOOP:8: B:201:0x03a3->B:385:0x03a3]] */
    /* JADX WARN: Code duplicated, block: B:192:0x0376  */
    /* JADX WARN: Code duplicated, block: B:194:0x037a  */
    /* JADX WARN: Code duplicated, block: B:196:0x038d  */
    /* JADX WARN: Code duplicated, block: B:200:0x0398  */
    /* JADX WARN: Code duplicated, block: B:203:0x03a9  */
    /* JADX WARN: Code duplicated, block: B:205:0x03d2  */
    /* JADX WARN: Code duplicated, block: B:206:0x03d4  */
    /* JADX WARN: Code duplicated, block: B:209:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:220:0x0415  */
    /* JADX WARN: Code duplicated, block: B:222:0x041c  */
    /* JADX WARN: Code duplicated, block: B:223:0x0420  */
    /* JADX WARN: Code duplicated, block: B:226:0x0433  */
    /* JADX WARN: Code duplicated, block: B:229:0x044d  */
    /* JADX WARN: Code duplicated, block: B:232:0x0467  */
    /* JADX WARN: Code duplicated, block: B:238:0x0497  */
    /* JADX WARN: Code duplicated, block: B:243:0x04b7  */
    /* JADX WARN: Code duplicated, block: B:245:0x04c0  */
    /* JADX WARN: Code duplicated, block: B:248:0x04c9  */
    /* JADX WARN: Code duplicated, block: B:249:0x04cc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:250:0x04ce  */
    /* JADX WARN: Code duplicated, block: B:253:0x04d9  */
    /* JADX WARN: Code duplicated, block: B:256:0x04e6 A[LOOP:3: B:251:0x04d3->B:256:0x04e6, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:260:0x04f1  */
    /* JADX WARN: Code duplicated, block: B:261:0x04f4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:262:0x04f6  */
    /* JADX WARN: Code duplicated, block: B:264:0x0505  */
    /* JADX WARN: Code duplicated, block: B:268:0x050f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:271:0x0515  */
    /* JADX WARN: Code duplicated, block: B:273:0x051b  */
    /* JADX WARN: Code duplicated, block: B:284:0x053f A[EDGE_INSN: B:284:0x053f->B:285:0x0540 BREAK  A[LOOP:1: B:279:0x052a->B:359:?]] */
    /* JADX WARN: Code duplicated, block: B:287:0x0544  */
    /* JADX WARN: Code duplicated, block: B:291:0x054d  */
    /* JADX WARN: Code duplicated, block: B:294:0x0558  */
    /* JADX WARN: Code duplicated, block: B:302:0x0574 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:304:0x0578  */
    /* JADX WARN: Code duplicated, block: B:306:0x057b  */
    /* JADX WARN: Code duplicated, block: B:312:0x0588  */
    /* JADX WARN: Code duplicated, block: B:314:0x058b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:316:0x058e  */
    /* JADX WARN: Code duplicated, block: B:318:0x0594 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:319:0x0596  */
    /* JADX WARN: Code duplicated, block: B:321:0x0599  */
    /* JADX WARN: Code duplicated, block: B:332:0x05c5  */
    /* JADX WARN: Code duplicated, block: B:334:0x05c9  */
    /* JADX WARN: Code duplicated, block: B:345:0x05f3  */
    /* JADX WARN: Code duplicated, block: B:347:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:348:0x05f9  */
    /* JADX WARN: Code duplicated, block: B:351:0x060e  */
    /* JADX WARN: Code duplicated, block: B:352:0x0610  */
    /* JADX WARN: Code duplicated, block: B:361:0x0565 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:364:0x0552 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:366:0x04e9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:367:0x04eb A[EDGE_INSN: B:367:0x04eb->B:258:0x04eb BREAK  A[LOOP:3: B:251:0x04d3->B:256:0x04e6], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:371:0x047b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:373:0x0461 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:376:0x04ac A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:378:0x0491 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:380:0x0373 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:381:0x040c A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:388:0x02b2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:389:0x026d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:396:0x0241 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:402:0x0173 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:403:0x018d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:404:? A[LOOP:10: B:87:0x017a->B:404:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x011d  */
    /* JADX WARN: Code duplicated, block: B:67:0x0145  */
    /* JADX WARN: Code duplicated, block: B:70:0x014a  */
    /* JADX WARN: Code duplicated, block: B:71:0x014d  */
    /* JADX WARN: Code duplicated, block: B:80:0x0168  */
    /* JADX WARN: Code duplicated, block: B:86:0x0176  */
    /* JADX WARN: Code duplicated, block: B:89:0x0180  */
    public static p f(o oVar, String str, ArrayList arrayList, String str2, String str3, List list, int i2) {
        String strConcat;
        String strC0;
        t tVar;
        String string;
        String strReplaceAll;
        e eVarB;
        e eVarB2;
        String strC1;
        H h2;
        H h3;
        List list2;
        Iterator it;
        boolean z2;
        e eVarB3;
        String strA;
        e eVarB4;
        int i3;
        String str4;
        Iterator it2;
        ListIterator listIterator;
        e eVarB5;
        String string2;
        e eVarB6;
        Integer numE0;
        String str5;
        e eVarB7;
        e eVarB8;
        Integer numE1;
        String str6;
        int iIntValue;
        e eVarB9;
        String strConcat2;
        D1.e eVar;
        int length;
        int i4;
        String strSubstring;
        Integer numE2;
        char c2;
        int iIntValue2;
        List list3;
        int size;
        Integer num;
        Iterator it3;
        int i5;
        Integer numValueOf;
        boolean z3;
        List list4;
        Iterator it4;
        int i6;
        int iOrdinal;
        Integer num2;
        Integer num3;
        Integer numE3;
        String str7;
        e eVarB10;
        String str8;
        Integer numE4;
        int iIntValue3;
        e eVarB11;
        String str9;
        Integer numE5;
        int iIntValue4;
        List list5;
        ArrayList arrayList2;
        Iterator it5;
        ArrayList arrayList3;
        Iterator it6;
        List listR0;
        String str10;
        Iterator it7;
        Iterator it8;
        String string3;
        String str11;
        String str12;
        String str13;
        String str14;
        String str15;
        String string4;
        CharSequence charSequenceSubSequence;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20 = (i2 & 8) != 0 ? "" : str3;
        int i7 = i2 & 16;
        t tVar2 = t.f3712d;
        List list6 = i7 != 0 ? tVar2 : list;
        boolean z4 = (i2 & 32) != 0;
        oVar.getClass();
        w1.i.e(str, "pkg");
        w1.i.e(str2, "source");
        w1.i.e(str20, "channelId");
        w1.i.e(list6, "extraChunks");
        if (!arrayList.isEmpty() || !list6.isEmpty()) {
            String strK0 = l.k0(l.n0(arrayList, list6), " | ", null, null, null, 62);
            e eVarB12 = h.b(f2650d, strK0);
            String strConcat3 = "APM线";
            if (eVarB12 == null || (strConcat = (String) ((d) eVarB12.a()).get(1)) == null) {
                strConcat = null;
            } else if (strConcat.equalsIgnoreCase("apm")) {
                strConcat = "APM线";
            } else if (!strConcat.endsWith("号线")) {
                strConcat = strConcat.concat("号线");
            }
            e eVarB13 = h.b(f2651e, strK0);
            if (eVarB13 == null || (str19 = (String) ((d) eVarB13.a()).get(1)) == null) {
                strC0 = null;
            } else {
                strC0 = p.c0(str19, " ", "");
                if (!strC0.endsWith("路")) {
                    strC0 = strC0.concat("路");
                }
            }
            e eVarB14 = h.b(f, strK0);
            if (eVarB14 != null) {
                tVar = tVar2;
                String str21 = (String) ((d) eVarB14.a()).get(1);
                string = str21 != null ? i.A0(str21).toString() : null;
                h hVar = f2652g;
                hVar.getClass();
                strReplaceAll = hVar.f758d.matcher(strK0).replaceAll(" ");
                w1.i.d(strReplaceAll, "replaceAll(...)");
                eVarB = h.b(f2648b, strReplaceAll);
                if (eVarB != null || (str18 = (String) ((d) eVarB.a()).get(1)) == null) {
                    strConcat3 = null;
                } else if (!str18.equalsIgnoreCase("apm")) {
                    strConcat3 = str18.endsWith("号线") ? str18 : str18.concat("号线");
                }
                eVarB2 = h.b(f2649c, strReplaceAll);
                if (eVarB2 != null || (str17 = (String) ((d) eVarB2.a()).get(1)) == null) {
                    strC1 = null;
                } else {
                    strC1 = p.c0(str17, " ", "");
                    if (!strC1.endsWith("路")) {
                        strC1 = strC1.concat("路");
                    }
                }
                h2 = H.f2590d;
                if (strConcat3 != null) {
                    h3 = h2;
                } else {
                    H h4 = H.f2591e;
                    if (strC1 != null || i.f0(strReplaceAll, "公交", false) || i.f0(strReplaceAll, "巴士", false)) {
                        h3 = h4;
                    } else {
                        h3 = h2;
                    }
                }
                if (strConcat3 == null) {
                    strConcat3 = strC1;
                }
                list2 = f2666u;
                if (list2 == null || !list2.isEmpty()) {
                    it = list2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z2 = false;
                            break;
                        }
                        if (i.f0(strK0, (String) it.next(), false)) {
                            z2 = true;
                            break;
                        }
                    }
                } else {
                    z2 = false;
                    break;
                }
                eVarB3 = h.b(f2659n, strK0);
                if (eVarB3 != null || (str16 = (String) ((d) eVarB3.a()).get(3)) == null || (strA = a(str16)) == null || !c(strA)) {
                    strA = null;
                }
                eVarB4 = h.b(f2655j, strReplaceAll);
                if (eVarB4 == null && (eVarB4 = h.b(f2658m, strReplaceAll)) == null) {
                    eVarB4 = h.b(f2656k, strReplaceAll);
                }
                if (eVarB4 != null || (str15 = (String) ((d) eVarB4.a()).get(1)) == null || (string4 = i.A0(str15).toString()) == null) {
                    i3 = -1;
                } else {
                    char[] cArr = {12290};
                    i3 = -1;
                    int length2 = string4.length() - 1;
                    if (length2 < 0) {
                        charSequenceSubSequence = "";
                        break;
                    }
                    while (true) {
                        int i8 = length2 - 1;
                        if (!k.Z(cArr, string4.charAt(length2))) {
                            charSequenceSubSequence = string4.subSequence(0, length2 + 1);
                            break;
                        }
                        if (i8 < 0) {
                            charSequenceSubSequence = "";
                            break;
                        }
                        length2 = i8;
                    }
                    String string5 = charSequenceSubSequence.toString();
                    if (string5 != null) {
                        if (i.o0(string5)) {
                            string5 = null;
                        }
                        if (string5 != null) {
                            str4 = string5;
                        }
                    }
                    eVarB5 = h.b(f2660o, strReplaceAll);
                    if (eVarB5 != null || (str14 = (String) ((d) eVarB5.a()).get(1)) == null) {
                        string2 = null;
                    } else {
                        string2 = i.A0(str14).toString();
                    }
                    eVarB6 = h.b(f2661p, strReplaceAll);
                    if (eVarB6 != null || (str13 = (String) ((d) eVarB6.a()).get(1)) == null || (numE0 = p.e0(str13)) == null) {
                        if (eVarB3 != null || (str5 = (String) ((d) eVarB3.a()).get(1)) == null) {
                            numE0 = null;
                        } else {
                            numE0 = p.e0(str5);
                        }
                    }
                    eVarB7 = h.b(f2663r, strReplaceAll);
                    eVarB8 = h.b(f2662q, strReplaceAll);
                    if ((eVarB8 != null || (str12 = (String) ((d) eVarB8.a()).get(1)) == null || (numE1 = p.e0(str12)) == null) && (eVarB7 == null || (str6 = (String) ((d) eVarB7.a()).get(2)) == null || (numE1 = p.e0(str6)) == null || 2 > (iIntValue = numE1.intValue()) || iIntValue >= 61)) {
                    }
                    eVarB9 = h.b(f2665t, strReplaceAll);
                    if (eVarB9 != null || (str11 = (String) ((d) eVarB9.a()).get(1)) == null) {
                        strConcat2 = null;
                    } else {
                        strConcat2 = str11.concat(" 到达");
                    }
                    if (strConcat2 != null) {
                        numE2 = null;
                        break;
                    }
                    if (eVarB3 == null) {
                        eVar = new D1.e(h.c(f2664s, strReplaceAll));
                        while (true) {
                            if (!eVar.hasNext()) {
                                numE2 = null;
                                break;
                            }
                            e eVar2 = (e) eVar.next();
                            Matcher matcher = eVar2.f752a;
                            eVar = eVar;
                            String strSubstring2 = strReplaceAll.substring(0, c.V(matcher.start(), matcher.end()).f261d);
                            w1.i.d(strSubstring2, "substring(...)");
                            length = strSubstring2.length();
                            strReplaceAll = strReplaceAll;
                            if (3 > length) {
                                i4 = length;
                            } else {
                                i4 = 3;
                            }
                            strSubstring = strSubstring2.substring(length - i4);
                            w1.i.d(strSubstring, "substring(...)");
                            if (i.f0(strSubstring, "全程", false) && (numE2 = p.e0((String) ((d) eVar2.a()).get(1))) != null) {
                                int iIntValue5 = numE2.intValue();
                                if (1 <= iIntValue5) {
                                    c2 = 301;
                                    if (iIntValue5 < 301) {
                                        break;
                                    }
                                } else {
                                    c2 = 301;
                                }
                            }
                        }
                    } else {
                        numE2 = p.e0((String) ((d) eVarB3.a()).get(2));
                        if (numE2 != null || 1 > (iIntValue2 = numE2.intValue()) || iIntValue2 >= 301) {
                            numE2 = null;
                            break;
                        }
                    }
                    if (z4) {
                        if (arrayList.size() < 3) {
                            listR0 = tVar;
                        } else {
                            arrayList2 = new ArrayList(arrayList.size());
                            it5 = arrayList.iterator();
                            while (it5.hasNext()) {
                                it7 = i.v0((String) it5.next(), new char[]{'\n', '\r'}).iterator();
                                while (it7.hasNext()) {
                                    it8 = i.v0((String) it7.next(), new char[]{'|', 183, 8594, '-', '>'}).iterator();
                                    while (it8.hasNext()) {
                                        string3 = i.A0((String) it8.next()).toString();
                                        if (c(string3)) {
                                            arrayList2.add(string3);
                                        }
                                    }
                                }
                            }
                            arrayList3 = new ArrayList(arrayList2.size());
                            it6 = arrayList2.iterator();
                            w1.i.d(it6, "iterator(...)");
                            while (it6.hasNext()) {
                                Object next = it6.next();
                                w1.i.d(next, "next(...)");
                                str10 = (String) next;
                                if (!w1.i.a(l.m0(arrayList3), str10)) {
                                    arrayList3.add(str10);
                                }
                            }
                            if (arrayList3.size() >= 3) {
                                listR0 = l.r0(120, arrayList3);
                            } else {
                                listR0 = tVar;
                            }
                        }
                        list3 = listR0;
                    } else {
                        list3 = tVar;
                    }
                    if (list3.size() < 2) {
                        num = null;
                    } else if (str4 != null) {
                        it3 = list3.iterator();
                        i5 = 0;
                        while (true) {
                            if (!it3.hasNext()) {
                                i5 = i3;
                                break;
                            }
                            if (w1.i.a((String) it3.next(), str4)) {
                                break;
                            }
                            i5++;
                        }
                        numValueOf = Integer.valueOf(i5);
                        if (i5 >= 0) {
                            num = numValueOf;
                        } else {
                            num = null;
                        }
                    } else if (numE0 != null) {
                        size = list3.size() - numE0.intValue();
                        Integer numValueOf2 = Integer.valueOf(size);
                        if (size >= 0 || size >= list3.size()) {
                            num = null;
                        } else {
                            num = numValueOf2;
                        }
                    } else {
                        num = null;
                    }
                    if (z2 || strConcat3 != null || str4 != null) {
                        if (str20.length() <= 0 && ((list5 = f2667v) == null || !list5.isEmpty())) {
                            Iterator it9 = list5.iterator();
                            while (true) {
                                if (!it9.hasNext()) {
                                    z3 = false;
                                    break;
                                }
                                if (i.f0(str20, (String) it9.next(), true)) {
                                    z3 = true;
                                    break;
                                }
                            }
                        } else {
                            z3 = false;
                            break;
                        }
                        list4 = f2668w;
                        if (list4 == null && list4.isEmpty()) {
                            i6 = 0;
                        } else {
                            it4 = list4.iterator();
                            i6 = 0;
                            while (it4.hasNext()) {
                                if (!i.f0(strK0, (String) it4.next(), false) && (i6 = i6 + 1) < 0) {
                                    throw new ArithmeticException("Count overflow has happened.");
                                }
                            }
                        }
                        boolean z5 = strConcat3 == null || str4 != null || z2;
                        if (!z3 || i6 >= 2 || z5) {
                            iOrdinal = h3.ordinal();
                            if (iOrdinal != 0) {
                                if (iOrdinal != 1) {
                                    throw new C0068o();
                                }
                                if (strConcat != null) {
                                    strC0 = strConcat;
                                }
                            } else if (strC0 == null) {
                                strC0 = strConcat;
                            }
                            if (strC0 != null || (eVarB11 = h.b(f2653h, strK0)) == null || (str9 = (String) ((d) eVarB11.a()).get(1)) == null || (numE5 = p.e0(str9)) == null || 20 > (iIntValue4 = numE5.intValue()) || iIntValue4 >= 3001) {
                                num2 = null;
                            } else {
                                num2 = numE5;
                            }
                            if (strC0 != null || (eVarB10 = h.b(f2654i, strK0)) == null || (str8 = (String) ((d) eVarB10.a()).get(1)) == null || (numE4 = p.e0(str8)) == null || 1 > (iIntValue3 = numE4.intValue()) || iIntValue3 >= 31) {
                                num3 = null;
                            } else {
                                num3 = numE4;
                            }
                            if (numE0 != null) {
                                numE3 = numE0;
                            } else if (eVarB7 != null || (str7 = (String) ((d) eVarB7.a()).get(1)) == null) {
                                numE3 = null;
                            } else {
                                numE3 = p.e0(str7);
                            }
                            return new p(str, strConcat3, str4, string2, numE3, numE2, strConcat2, numE1, null, h3, strC0, string, num2, num3, null, null, null, z2, 0L, str2, list3, num, 377088);
                        }
                    }
                }
                if (strA == null) {
                    it2 = new d(D1.i.a0(h.c(f2657l, strReplaceAll))).iterator();
                    while (true) {
                        listIterator = (ListIterator) ((C) it2).f1368e;
                        if (!listIterator.hasPrevious()) {
                            strA = null;
                            break;
                        }
                        e eVar3 = (e) listIterator.previous();
                        strA = a((String) ((d) eVar3.a()).get(1));
                        if (f2671z.contains(strA) && c(strA)) {
                            Matcher matcher2 = eVar3.f752a;
                            String strSubstring3 = strReplaceAll.substring(c.V(matcher2.start(), matcher2.end()).f262e + 1);
                            w1.i.d(strSubstring3, "substring(...)");
                            String strZ0 = i.z0(strSubstring3, 4);
                            if (!p.d0(strZ0, "上车") && !p.d0(strZ0, "下车") && !p.d0(strZ0, "乘车") && !p.d0(strZ0, "候车")) {
                                break;
                            }
                        }
                    }
                }
                str4 = strA;
                eVarB5 = h.b(f2660o, strReplaceAll);
                if (eVarB5 != null) {
                    string2 = null;
                } else {
                    string2 = null;
                }
                eVarB6 = h.b(f2661p, strReplaceAll);
                if (eVarB6 != null) {
                    if (eVarB3 != null) {
                        numE0 = null;
                    } else {
                        numE0 = null;
                    }
                } else if (eVarB3 != null) {
                    numE0 = null;
                } else {
                    numE0 = null;
                }
                eVarB7 = h.b(f2663r, strReplaceAll);
                eVarB8 = h.b(f2662q, strReplaceAll);
                numE1 = eVarB8 != null ? null : null;
                eVarB9 = h.b(f2665t, strReplaceAll);
                if (eVarB9 != null) {
                    strConcat2 = null;
                } else {
                    strConcat2 = null;
                }
                if (strConcat2 != null) {
                    numE2 = null;
                    break;
                }
                if (eVarB3 == null) {
                    eVar = new D1.e(h.c(f2664s, strReplaceAll));
                    while (true) {
                        if (!eVar.hasNext()) {
                            numE2 = null;
                            break;
                        }
                        e eVar4 = (e) eVar.next();
                        Matcher matcher3 = eVar4.f752a;
                        eVar = eVar;
                        String strSubstring4 = strReplaceAll.substring(0, c.V(matcher3.start(), matcher3.end()).f261d);
                        w1.i.d(strSubstring4, "substring(...)");
                        length = strSubstring4.length();
                        strReplaceAll = strReplaceAll;
                        if (3 > length) {
                            i4 = length;
                        } else {
                            i4 = 3;
                        }
                        strSubstring = strSubstring4.substring(length - i4);
                        w1.i.d(strSubstring, "substring(...)");
                        if (i.f0(strSubstring, "全程", false)) {
                        }
                    }
                } else {
                    numE2 = p.e0((String) ((d) eVarB3.a()).get(2));
                    if (numE2 != null) {
                        numE2 = null;
                        break;
                    }
                    numE2 = null;
                    break;
                }
                if (z4) {
                    if (arrayList.size() < 3) {
                        listR0 = tVar;
                    } else {
                        arrayList2 = new ArrayList(arrayList.size());
                        it5 = arrayList.iterator();
                        while (it5.hasNext()) {
                            it7 = i.v0((String) it5.next(), new char[]{'\n', '\r'}).iterator();
                            while (it7.hasNext()) {
                                it8 = i.v0((String) it7.next(), new char[]{'|', 183, 8594, '-', '>'}).iterator();
                                while (it8.hasNext()) {
                                    string3 = i.A0((String) it8.next()).toString();
                                    if (c(string3)) {
                                        arrayList2.add(string3);
                                    }
                                }
                            }
                        }
                        arrayList3 = new ArrayList(arrayList2.size());
                        it6 = arrayList2.iterator();
                        w1.i.d(it6, "iterator(...)");
                        while (it6.hasNext()) {
                            Object next2 = it6.next();
                            w1.i.d(next2, "next(...)");
                            str10 = (String) next2;
                            if (!w1.i.a(l.m0(arrayList3), str10)) {
                                arrayList3.add(str10);
                            }
                        }
                        if (arrayList3.size() >= 3) {
                            listR0 = l.r0(120, arrayList3);
                        } else {
                            listR0 = tVar;
                        }
                    }
                    list3 = listR0;
                } else {
                    list3 = tVar;
                }
                if (list3.size() < 2) {
                    num = null;
                } else if (str4 != null) {
                    it3 = list3.iterator();
                    i5 = 0;
                    while (true) {
                        if (!it3.hasNext()) {
                            i5 = i3;
                            break;
                        }
                        if (w1.i.a((String) it3.next(), str4)) {
                            break;
                            break;
                        }
                        i5++;
                    }
                    numValueOf = Integer.valueOf(i5);
                    if (i5 >= 0) {
                        num = numValueOf;
                    } else {
                        num = null;
                    }
                } else if (numE0 != null) {
                    size = list3.size() - numE0.intValue();
                    Integer numValueOf3 = Integer.valueOf(size);
                    if (size >= 0) {
                        num = null;
                    } else {
                        num = null;
                    }
                } else {
                    num = null;
                }
                if (z2) {
                    if (str20.length() <= 0) {
                        z3 = false;
                        break;
                    }
                    z3 = false;
                    break;
                    list4 = f2668w;
                    if (list4 == null) {
                        it4 = list4.iterator();
                        i6 = 0;
                        while (it4.hasNext()) {
                            if (!i.f0(strK0, (String) it4.next(), false)) {
                            }
                        }
                    } else {
                        it4 = list4.iterator();
                        i6 = 0;
                        while (it4.hasNext()) {
                            if (!i.f0(strK0, (String) it4.next(), false)) {
                            }
                        }
                    }
                    if (strConcat3 == null) {
                    }
                    if (!z3) {
                    }
                    iOrdinal = h3.ordinal();
                    if (iOrdinal != 0) {
                        if (iOrdinal != 1) {
                            throw new C0068o();
                        }
                        if (strConcat != null) {
                            strC0 = strConcat;
                        }
                    } else if (strC0 == null) {
                        strC0 = strConcat;
                    }
                    if (strC0 != null) {
                        num2 = null;
                    } else {
                        num2 = null;
                    }
                    if (strC0 != null) {
                        num3 = null;
                    } else {
                        num3 = null;
                    }
                    if (numE0 != null) {
                        numE3 = numE0;
                    } else if (eVarB7 != null) {
                        numE3 = null;
                    } else {
                        numE3 = null;
                    }
                    return new p(str, strConcat3, str4, string2, numE3, numE2, strConcat2, numE1, null, h3, strC0, string, num2, num3, null, null, null, z2, 0L, str2, list3, num, 377088);
                }
                if (str20.length() <= 0) {
                    z3 = false;
                    break;
                }
                z3 = false;
                break;
                list4 = f2668w;
                if (list4 == null) {
                    it4 = list4.iterator();
                    i6 = 0;
                    while (it4.hasNext()) {
                        if (!i.f0(strK0, (String) it4.next(), false)) {
                        }
                    }
                } else {
                    it4 = list4.iterator();
                    i6 = 0;
                    while (it4.hasNext()) {
                        if (!i.f0(strK0, (String) it4.next(), false)) {
                        }
                    }
                }
                if (strConcat3 == null) {
                }
                if (!z3) {
                }
                iOrdinal = h3.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        throw new C0068o();
                    }
                    if (strConcat != null) {
                        strC0 = strConcat;
                    }
                } else if (strC0 == null) {
                    strC0 = strConcat;
                }
                if (strC0 != null) {
                    num2 = null;
                } else {
                    num2 = null;
                }
                if (strC0 != null) {
                    num3 = null;
                } else {
                    num3 = null;
                }
                if (numE0 != null) {
                    numE3 = numE0;
                } else if (eVarB7 != null) {
                    numE3 = null;
                } else {
                    numE3 = null;
                }
                return new p(str, strConcat3, str4, string2, numE3, numE2, strConcat2, numE1, null, h3, strC0, string, num2, num3, null, null, null, z2, 0L, str2, list3, num, 377088);
            }
            tVar = tVar2;
            h hVar2 = f2652g;
            hVar2.getClass();
            strReplaceAll = hVar2.f758d.matcher(strK0).replaceAll(" ");
            w1.i.d(strReplaceAll, "replaceAll(...)");
            eVarB = h.b(f2648b, strReplaceAll);
            if (eVarB != null) {
                strConcat3 = null;
            } else {
                strConcat3 = null;
            }
            eVarB2 = h.b(f2649c, strReplaceAll);
            if (eVarB2 != null) {
                strC1 = null;
            } else {
                strC1 = null;
            }
            h2 = H.f2590d;
            if (strConcat3 != null) {
                h3 = h2;
            } else {
                H h5 = H.f2591e;
                if (strC1 != null) {
                    h3 = h2;
                }
                h3 = h5;
            }
            if (strConcat3 == null) {
                strConcat3 = strC1;
            }
            list2 = f2666u;
            if (list2 == null) {
                it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (i.f0(strK0, (String) it.next(), false)) {
                        z2 = true;
                        break;
                    }
                }
            } else {
                it = list2.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z2 = false;
                        break;
                    }
                    if (i.f0(strK0, (String) it.next(), false)) {
                        z2 = true;
                        break;
                    }
                }
            }
            eVarB3 = h.b(f2659n, strK0);
            if (eVarB3 != null) {
                strA = null;
            } else {
                strA = null;
            }
            eVarB4 = h.b(f2655j, strReplaceAll);
            if (eVarB4 == null) {
                eVarB4 = h.b(f2656k, strReplaceAll);
            }
            if (eVarB4 != null) {
                i3 = -1;
                if (strA == null) {
                    it2 = new d(D1.i.a0(h.c(f2657l, strReplaceAll))).iterator();
                    while (true) {
                        listIterator = (ListIterator) ((C) it2).f1368e;
                        if (!listIterator.hasPrevious()) {
                            strA = null;
                            break;
                        }
                        e eVar5 = (e) listIterator.previous();
                        strA = a((String) ((d) eVar5.a()).get(1));
                        if (f2671z.contains(strA)) {
                        }
                    }
                }
                str4 = strA;
            } else {
                i3 = -1;
                if (strA == null) {
                    it2 = new d(D1.i.a0(h.c(f2657l, strReplaceAll))).iterator();
                    while (true) {
                        listIterator = (ListIterator) ((C) it2).f1368e;
                        if (!listIterator.hasPrevious()) {
                            strA = null;
                            break;
                        }
                        e eVar6 = (e) listIterator.previous();
                        strA = a((String) ((d) eVar6.a()).get(1));
                        if (f2671z.contains(strA)) {
                        }
                    }
                }
                str4 = strA;
            }
            eVarB5 = h.b(f2660o, strReplaceAll);
            if (eVarB5 != null) {
                string2 = null;
            } else {
                string2 = null;
            }
            eVarB6 = h.b(f2661p, strReplaceAll);
            if (eVarB6 != null) {
                if (eVarB3 != null) {
                    numE0 = null;
                } else {
                    numE0 = null;
                }
            } else if (eVarB3 != null) {
                numE0 = null;
            } else {
                numE0 = null;
            }
            eVarB7 = h.b(f2663r, strReplaceAll);
            eVarB8 = h.b(f2662q, strReplaceAll);
            if (eVarB8 != null) {
            }
            eVarB9 = h.b(f2665t, strReplaceAll);
            if (eVarB9 != null) {
                strConcat2 = null;
            } else {
                strConcat2 = null;
            }
            if (strConcat2 != null) {
                numE2 = null;
                break;
            }
            if (eVarB3 == null) {
                eVar = new D1.e(h.c(f2664s, strReplaceAll));
                while (true) {
                    if (!eVar.hasNext()) {
                        numE2 = null;
                        break;
                    }
                    e eVar7 = (e) eVar.next();
                    Matcher matcher4 = eVar7.f752a;
                    eVar = eVar;
                    String strSubstring5 = strReplaceAll.substring(0, c.V(matcher4.start(), matcher4.end()).f261d);
                    w1.i.d(strSubstring5, "substring(...)");
                    length = strSubstring5.length();
                    strReplaceAll = strReplaceAll;
                    if (3 > length) {
                        i4 = length;
                    } else {
                        i4 = 3;
                    }
                    strSubstring = strSubstring5.substring(length - i4);
                    w1.i.d(strSubstring, "substring(...)");
                    if (i.f0(strSubstring, "全程", false)) {
                    }
                }
            } else {
                numE2 = p.e0((String) ((d) eVarB3.a()).get(2));
                if (numE2 != null) {
                    numE2 = null;
                    break;
                }
                numE2 = null;
                break;
            }
            if (z4) {
                if (arrayList.size() < 3) {
                    listR0 = tVar;
                } else {
                    arrayList2 = new ArrayList(arrayList.size());
                    it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        it7 = i.v0((String) it5.next(), new char[]{'\n', '\r'}).iterator();
                        while (it7.hasNext()) {
                            it8 = i.v0((String) it7.next(), new char[]{'|', 183, 8594, '-', '>'}).iterator();
                            while (it8.hasNext()) {
                                string3 = i.A0((String) it8.next()).toString();
                                if (c(string3)) {
                                    arrayList2.add(string3);
                                }
                            }
                        }
                    }
                    arrayList3 = new ArrayList(arrayList2.size());
                    it6 = arrayList2.iterator();
                    w1.i.d(it6, "iterator(...)");
                    while (it6.hasNext()) {
                        Object next3 = it6.next();
                        w1.i.d(next3, "next(...)");
                        str10 = (String) next3;
                        if (!w1.i.a(l.m0(arrayList3), str10)) {
                            arrayList3.add(str10);
                        }
                    }
                    if (arrayList3.size() >= 3) {
                        listR0 = l.r0(120, arrayList3);
                    } else {
                        listR0 = tVar;
                    }
                }
                list3 = listR0;
            } else {
                list3 = tVar;
            }
            if (list3.size() < 2) {
                num = null;
            } else if (str4 != null) {
                it3 = list3.iterator();
                i5 = 0;
                while (true) {
                    if (!it3.hasNext()) {
                        i5 = i3;
                        break;
                    }
                    if (w1.i.a((String) it3.next(), str4)) {
                        break;
                        break;
                    }
                    i5++;
                }
                numValueOf = Integer.valueOf(i5);
                if (i5 >= 0) {
                    num = numValueOf;
                } else {
                    num = null;
                }
            } else if (numE0 != null) {
                size = list3.size() - numE0.intValue();
                Integer numValueOf4 = Integer.valueOf(size);
                if (size >= 0) {
                    num = null;
                } else {
                    num = null;
                }
            } else {
                num = null;
            }
            if (z2) {
                if (str20.length() <= 0) {
                    z3 = false;
                    break;
                }
                z3 = false;
                break;
                list4 = f2668w;
                if (list4 == null) {
                    it4 = list4.iterator();
                    i6 = 0;
                    while (it4.hasNext()) {
                        if (!i.f0(strK0, (String) it4.next(), false)) {
                        }
                    }
                } else {
                    it4 = list4.iterator();
                    i6 = 0;
                    while (it4.hasNext()) {
                        if (!i.f0(strK0, (String) it4.next(), false)) {
                        }
                    }
                }
                if (strConcat3 == null) {
                }
                if (!z3) {
                }
                iOrdinal = h3.ordinal();
                if (iOrdinal != 0) {
                    if (iOrdinal != 1) {
                        throw new C0068o();
                    }
                    if (strConcat != null) {
                        strC0 = strConcat;
                    }
                } else if (strC0 == null) {
                    strC0 = strConcat;
                }
                if (strC0 != null) {
                    num2 = null;
                } else {
                    num2 = null;
                }
                if (strC0 != null) {
                    num3 = null;
                } else {
                    num3 = null;
                }
                if (numE0 != null) {
                    numE3 = numE0;
                } else if (eVarB7 != null) {
                    numE3 = null;
                } else {
                    numE3 = null;
                }
                return new p(str, strConcat3, str4, string2, numE3, numE2, strConcat2, numE1, null, h3, strC0, string, num2, num3, null, null, null, z2, 0L, str2, list3, num, 377088);
            }
            if (str20.length() <= 0) {
                z3 = false;
                break;
            }
            z3 = false;
            break;
            list4 = f2668w;
            if (list4 == null) {
                it4 = list4.iterator();
                i6 = 0;
                while (it4.hasNext()) {
                    if (!i.f0(strK0, (String) it4.next(), false)) {
                    }
                }
            } else {
                it4 = list4.iterator();
                i6 = 0;
                while (it4.hasNext()) {
                    if (!i.f0(strK0, (String) it4.next(), false)) {
                    }
                }
            }
            if (strConcat3 == null) {
            }
            if (!z3) {
            }
            iOrdinal = h3.ordinal();
            if (iOrdinal != 0) {
                if (iOrdinal != 1) {
                    throw new C0068o();
                }
                if (strConcat != null) {
                    strC0 = strConcat;
                }
            } else if (strC0 == null) {
                strC0 = strConcat;
            }
            if (strC0 != null) {
                num2 = null;
            } else {
                num2 = null;
            }
            if (strC0 != null) {
                num3 = null;
            } else {
                num3 = null;
            }
            if (numE0 != null) {
                numE3 = numE0;
            } else if (eVarB7 != null) {
                numE3 = null;
            } else {
                numE3 = null;
            }
            return new p(str, strConcat3, str4, string2, numE3, numE2, strConcat2, numE1, null, h3, strC0, string, num2, num3, null, null, null, z2, 0L, str2, list3, num, 377088);
        }
        return null;
    }

    public final p d(String str, Notification notification, String str2, String str3) {
        List listR0;
        Object objK;
        w1.i.e(str, "pkg");
        w1.i.e(notification, "n");
        w1.i.e(str2, "source");
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(8);
        String[] strArr = {"android.title", "android.title.big", "android.text", "android.bigText", "android.subText", "android.infoText", "android.summaryText"};
        for (int i2 = 0; i2 < 7; i2++) {
            CharSequence charSequence = bundle.getCharSequence(strArr[i2]);
            String string = charSequence != null ? charSequence.toString() : null;
            if (string != null && !i.o0(string)) {
                arrayList.add(string);
            }
        }
        CharSequence[] charSequenceArray = bundle.getCharSequenceArray("android.textLines");
        if (charSequenceArray != null) {
            int length = charSequenceArray.length;
            for (int i3 = 0; i3 < length; i3++) {
                CharSequence charSequence2 = charSequenceArray[i3];
                String string2 = charSequence2 != null ? charSequence2.toString() : null;
                if (string2 != null && !i.o0(string2)) {
                    arrayList.add(string2);
                }
            }
        }
        if (str3 != null) {
            List listV0 = i.v0(str3, new char[]{65372, '\n'});
            ArrayList arrayList2 = new ArrayList(n.b0(listV0, 10));
            Iterator it = listV0.iterator();
            while (it.hasNext()) {
                arrayList2.add(i.A0((String) it.next()).toString());
            }
            ArrayList arrayList3 = new ArrayList();
            for (Object obj : arrayList2) {
                int length2 = ((String) obj).length();
                if (2 <= length2 && length2 < 41) {
                    arrayList3.add(obj);
                }
            }
            listR0 = l.r0(12, arrayList3);
        } else {
            listR0 = null;
        }
        if (listR0 == null) {
            listR0 = t.f3712d;
        }
        List list = listR0;
        if (arrayList.isEmpty() && list.isEmpty()) {
            return null;
        }
        try {
            objK = notification.getChannelId();
        } catch (Throwable th) {
            objK = a.k(th);
        }
        String str4 = (String) (objK instanceof p025j1.h ? null : objK);
        return f(this, str, arrayList, str2, str4 == null ? "" : str4, list, 32);
    }
}
