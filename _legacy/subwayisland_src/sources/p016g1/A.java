package p016g1;

import D1.e;
import D1.f;
import E1.d;
import E1.h;
import E1.i;
import E1.p;
import com.subwayisland.map.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Set;
import java.util.regex.Pattern;
import p000a.a;
import p004b0.c;
import p028k1.l;
import p028k1.m;
import p028k1.n;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final A f2542a = new A();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f2543b = m.Y("station", "stop", "zhan", "site_name", "st_name", "stname", "stopname");

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final List f2544c = m.Y("dest", "terminal", "end_station", "endpoint", "direction", "fangxiang", "zhongdian");

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final List f2545d = m.Y("eta", "remain", "arrive", "duration", "left_time", "time_left", "yuji");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h f2546e = new h("([0-9]{1,2}|[一二三四五六七八九十]{1,3}|APM|apm|磁浮)\\s*号线");
    public static final h f = new h("((?:[A-Za-z]{1,3}|特|快|专|夜)?\\s*[0-9]{1,4})\\s*路");

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final h f2547g = new h("(?:乘|乘坐|搭乘)\\s*((?:[A-Za-z]{1,3}|特|快|专|夜)?\\s*[0-9]{1,4}\\s*路|(?:[0-9]{1,2}|[一二三四五六七八九十]{1,3}|APM|apm|磁浮)\\s*号线)");

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final h f2548h = new h("(?:换乘|转乘|换乘至|转)\\s*((?:[A-Za-z]{1,3}|特|快|专|夜)?\\s*[0-9]{1,4}\\s*路|(?:[0-9]{1,2}|[一二三四五六七八九十]{1,3}|APM|apm|磁浮)\\s*号线)|[→>-]\\s*((?:[A-Za-z]{1,3}|特|快|专|夜)?\\s*[0-9]{1,4}\\s*路|(?:[0-9]{1,2}|[一二三四五六七八九十]{1,3}|APM|apm|磁浮)\\s*号线)");

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final h f2549i = new h("([^，,。;；|｜、()（）…\\.\\s]{2,14}?)\\s*(?:方向|方向行驶)?\\s*[)）]?\\s*$");

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final h f2550j = new h("开往\\s*([^，,。;；|｜、()（）\\s]{2,14}?)(?:方向)?(?:[\\s，,。;；|｜]|$)");

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final h f2551k = new h("(?:在|于|从)?\\s*([\\u4e00-\\u9fa5A-Za-z]{2,12}?)站?\\s*(?:上车|发车|始发|乘车|候车|等车)");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final h f2552l = new h("(?:下一站|下站|前方到站|即将到达)[：:，,\\s]*([\\u4e00-\\u9fa5A-Za-z]{2,12})");

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final h f2553m = new h("(?:(?:在|到|至)\\s*)?([\\u4e00-\\u9fa5]{2,12}站?)\\s*换乘");

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final h f2554n = new h("(?:行程剩|还剩|剩余|剩|还需|约)\\s*([0-9]{1,3})\\s*分钟");

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final h f2555o = new h("(?:还剩|剩余|剩|还有|余)\\s*([0-9]{1,2})\\s*站");

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final h f2556p = new h("(?:共|全程|途经|一共)\\s*([0-9]{1,2})\\s*站");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final h f2557q = new h("(?:约|预计)?\\s*([0-9]{1,2}:[0-9]{2})\\s*(?:到|到达|抵达)");

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final h f2558r = new h("^([0-9]{1,2}:[0-9]{2})$");

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final h f2559s = new h("步行\\s*(?:约)?\\s*([0-9]{1,2})\\s*分钟");

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final h f2560t = new h("步行\\s*(?:约)?\\s*([0-9]{1,4})\\s*米");

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final h f2561u = new h("[（(]\\s*([0-9]{1,2})\\s*分钟\\s*[）)]");

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final h f2562v = new h("([0-9]{1,2})\\s*站\\s*[（(]\\s*([0-9]{1,3})\\s*分钟");

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final h f2563w = new h("终点\\s*[（(]\\s*([^）)]{2,16})\\s*[）)]");

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final h f2564x = new h("([\\u4e00-\\u9fa5]{2,10}站)");

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final h f2565y = new h("[\\u4e00-\\u9fa5A-Za-z0-9]{2,12}站?");

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final List f2566z = m.Y("推荐路线", "打车组合", "地铁优先", "少步行", "感受如何", "您对本次", "无堵车", "低价特惠", "最高减", "拼车", "接驾", "现在出发", "糟糕", "超赞", "最快", "打车", "快车预估");

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final h f2533A = new h("[0-9]{1,2}\\s*站\\s*[0-9]{1,2}\\s*元|[0-9]{1,3}\\s*元|[0-9]{1,2}\\s*小时[0-9]{1,2}分|[0-9.]+\\s*公里|分钟\\s*/\\s*趟|当前车辆");

    /* JADX INFO: renamed from: B, reason: collision with root package name */
    public static final List f2534B = m.Y("关闭导航", "语音播报", "到站时刻表", "第1辆", "第2辆", "左侧车门", "右侧车门", "车门下车", "起点（", "起点(", "终点（", "终点(", "方案时长包括", "悬浮窗", "更多设置", "站内通道换乘", "乘车码", "刷码");

    /* JADX INFO: renamed from: C, reason: collision with root package name */
    public static final List f2535C = m.Y("到站时刻表", "左侧车门", "右侧车门", "车门下车", "∨", "站（", "站(", "终点（", "终点(", "起点（", "起点(", "站内通道换乘");

    /* JADX INFO: renamed from: D, reason: collision with root package name */
    public static final List f2536D = m.Y("左侧车门下车", "右侧车门下车", "车门下车", "左侧车门", "右侧车门", "继续乘坐", "请勿下车", "站内通道换乘");

    /* JADX INFO: renamed from: E, reason: collision with root package name */
    public static final List f2537E = m.Y("导航", "剩余", "分钟", "到达", "换乘", "步行", "骑行", "驾车", "已到", "即将", "距离", "全程", "票价", "乘车码", "刷码", "关闭", "分享", "设置", "播报", "悬浮", "更多", "路线", "详情", "刷新", "收藏", "语音", "预计", "行程", "站点列表", "途经", "等待", "发车", "开往", "提醒", "复制", "反馈", "搜索", "首页", "确定", "取消", "返回", "方向");

    /* JADX INFO: renamed from: F, reason: collision with root package name */
    public static final List f2538F = m.Y("上车", "下车", "位置", "起点", "终点", "我的", "车门", "号门", "更便捷", "到站时刻表", "站内通道", "方案时长", "碳排放", "预估", "感受", "换乘", "候车", "等待", "发车", "播报", "乘车码", "刷码", "当前车辆", "方向", "第1辆", "第2辆", "继续乘坐", "大放价", "放价", "长按", "说话", "路况", "始发", "特惠", "优惠", "广告", "活动", "推荐", "红包", "抽奖", "领券", "免费", "满减", "拼团", "秒杀", "语音输入", "按住", "松手", "图层", "定位", "刷新", "信号", "温度", "电量", "收藏", "分享", "反馈", "更多", "悬浮", "全景", "站点全景");

    /* JADX INFO: renamed from: G, reason: collision with root package name */
    public static final Set f2539G = a.P("下一", "本站", "终点", "起始", "换乘", "候车", "站台", "上车", "下车", "进站", "出站", "各站", "每站", "当前", "目的", "方向", "到达", "附近", "列表", "站点", "等待", "发车", "位置", "我的位置", "起点", "终点", "地铁站", "公交站", "汽车站", "枢纽站", "火车站台", "大放价", "长按说话", "路况", "始发站", "特惠", "优惠", "广告", "活动", "推荐", "红包", "抽奖", "领券", "免费", "满减", "图层", "定位", "全景");

    /* JADX INFO: renamed from: H, reason: collision with root package name */
    public static final List f2540H = m.Y("乘", "号线", "路", "站", "方向", "开往", "换乘", "发车", "上车", "下车", "剩余", "分钟", "到达", "导航", "步行", "途经", "等待");

    /* JADX INFO: renamed from: I, reason: collision with root package name */
    public static final String[] f2541I = {"即将到达", "即将抵达", "即将进站", "到达", "抵达", "前往", "开往", "还有", "剩余", "剩", "约", "在", "从", "由", "经", "至", "往", "距", "离", "是", "的", "过", "乘", "上车", "下车", "起点", "终点", "我的", "位置", "站内通道", "换乘"};

    public static String b(String str) {
        boolean z2;
        String strB0 = i.B0(i.A0(str).toString(), 183, 65306, ':', 65292, ',', ' ', 12289, '(', ')', 65288, 65289, 8230, '.');
        while (true) {
            for (boolean z3 = true; z3; z3 = z2) {
                int i2 = 0;
                z2 = false;
                for (String str2 : f2541I) {
                    if (p.d0(strB0, str2) && strB0.length() - str2.length() >= 2) {
                        strB0 = strB0.substring(str2.length());
                        w1.i.d(strB0, "substring(...)");
                        z2 = true;
                    }
                }
                char[] cArr = {21518, 22312, 21040, 33267, 24448, 36317, 31163, 30340, 36807, 36817};
                while (true) {
                    if (i2 < 10) {
                        int iP0 = i.p0(strB0, cArr[i2]);
                        if (iP0 < 0 || iP0 > strB0.length() - 3) {
                            i2++;
                        } else {
                            strB0 = strB0.substring(iP0 + 1);
                            w1.i.d(strB0, "substring(...)");
                        }
                    }
                }
            }
            return i.A0(strB0).toString();
        }
    }

    public static ArrayList c(List list) {
        ArrayList arrayList = new ArrayList(6);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            e eVar = new e(h.c(f2546e, str));
            while (eVar.hasNext()) {
                arrayList.add(k((String) ((d) ((E1.e) eVar.next()).a()).get(1)));
            }
            e eVar2 = new e(h.c(f, str));
            while (eVar2.hasNext()) {
                arrayList.add(i((String) ((d) ((E1.e) eVar2.next()).a()).get(1)));
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0097  */
    public static String d(ArrayList arrayList, List list) {
        Object objPrevious;
        String strB;
        Object objPrevious2;
        String strB2;
        Object objPrevious3;
        String str;
        ListIterator listIterator = arrayList.listIterator(arrayList.size());
        do {
            if (!listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!i.f0((String) objPrevious, "方向", false));
        String strSubstring = (String) objPrevious;
        if (strSubstring == null) {
            strB = null;
        } else {
            int iM0 = i.m0(strSubstring, "方向", 0, false, 6);
            if (iM0 != -1) {
                strSubstring = strSubstring.substring(0, iM0);
                w1.i.d(strSubstring, "substring(...)");
            }
            List listV0 = i.v0(i.A0(strSubstring).toString(), new char[]{8230, '.', 65374, '~', '(', 65288, ')', 65289});
            ListIterator listIterator2 = listV0.listIterator(listV0.size());
            do {
                if (!listIterator2.hasPrevious()) {
                    objPrevious3 = null;
                    break;
                }
                objPrevious3 = listIterator2.previous();
            } while (i.o0((String) objPrevious3));
            String str2 = (String) objPrevious3;
            if (str2 == null) {
                str2 = "";
            }
            E1.e eVarB = h.b(f2549i, str2);
            if (eVarB == null || (str = (String) ((d) eVarB.a()).get(1)) == null || (strB = b(str)) == null) {
                strB = b(str2);
            }
            if (strB == null || !g(strB)) {
                strB = null;
            }
        }
        if (strB != null) {
            return strB;
        }
        ListIterator listIterator3 = list.listIterator(list.size());
        do {
            if (!listIterator3.hasPrevious()) {
                objPrevious2 = null;
                break;
            }
            objPrevious2 = listIterator3.previous();
        } while (!((z) objPrevious2).a());
        z zVar = (z) objPrevious2;
        if (zVar == null || (strB2 = b(zVar.f2732a)) == null || !g(strB2)) {
            return null;
        }
        return strB2;
    }

    public static Integer e(ArrayList arrayList, String str, Integer num, Integer num2) {
        if (arrayList.isEmpty()) {
            return null;
        }
        if (num != null && num2 != null && num2.intValue() >= 2) {
            if (arrayList.size() >= num2.intValue()) {
                return Integer.valueOf(c.s(num2.intValue() - num.intValue(), 0, m.X(arrayList)));
            }
            if (num.intValue() >= num2.intValue()) {
                return 0;
            }
            if (num.intValue() <= 1) {
                return Integer.valueOf(m.X(arrayList));
            }
            return null;
        }
        if (str == null) {
            return null;
        }
        Iterator it = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            }
            String str2 = (String) it.next();
            if (w1.i.a(str2, str) || i.f0(str2, str, false) || i.f0(str, str2, false)) {
                break;
            }
            i2++;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if (i2 >= 0) {
            return numValueOf;
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:20:? A[RETURN, SYNTHETIC] */
    public static boolean f(String str) {
        List list = f2566z;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (i.f0(str, (String) it.next(), false)) {
                }
            }
            if (f2533A.a(str)) {
                return false;
            }
        } else if (f2533A.a(str)) {
            return false;
        }
        return true;
    }

    public static boolean g(String str) {
        int length = str.length();
        if (2 > length || length >= 13) {
            return false;
        }
        for (int i2 = 0; i2 < str.length(); i2++) {
            if (Character.isDigit(str.charAt(i2))) {
                return false;
            }
        }
        for (int i3 = 0; i3 < str.length(); i3++) {
            if (i.g0("，,。.;；:：!！?？()（）【】/\\%～~、|｜", str.charAt(i3))) {
                return false;
            }
        }
        if (f2539G.contains(str)) {
            return false;
        }
        List list = f2538F;
        if (list == null || !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (i.f0(str, (String) it.next(), false)) {
                    return false;
                }
            }
        }
        List list2 = f2537E;
        if (list2 != null && list2.isEmpty()) {
            return true;
        }
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            if (i.f0(str, (String) it2.next(), false)) {
                return false;
            }
        }
        return true;
    }

    public static String i(String str) {
        String strC0 = p.c0(str, " ", "");
        return strC0.endsWith("路") ? strC0 : strC0.concat("路");
    }

    public static String j(String str) {
        String strC0 = p.c0(i.A0(str).toString(), " ", "");
        if (strC0.endsWith("号线")) {
            return k(i.t0(strC0, "号线"));
        }
        return strC0.endsWith("路") ? i(strC0) : strC0;
    }

    public static String k(String str) {
        if (str == null ? false : str.equalsIgnoreCase("apm")) {
            return "APM线";
        }
        return p.Z(str, "号线") ? str : str.concat("号线");
    }

    public static ArrayList l(y yVar, List list) {
        int iIndexOf;
        ArrayList arrayList = new ArrayList(list);
        String str = yVar.f2718c;
        if (str != null) {
            if (!arrayList.contains(str)) {
                arrayList.add(0, str);
            } else if (arrayList.indexOf(str) > 0 && arrayList.size() >= 2) {
                arrayList.remove(str);
                arrayList.add(0, str);
            }
        }
        String str2 = yVar.f2720e;
        if (str2 != null) {
            if (!arrayList.contains(str2) && !arrayList.isEmpty()) {
                arrayList.add(str2);
            } else if (!arrayList.isEmpty() && !w1.i.a(l.l0(arrayList), str2) && yVar.f2731q && (iIndexOf = arrayList.indexOf(str2)) >= 0) {
                arrayList.remove(iIndexOf);
                arrayList.add(str2);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Code duplicated, block: B:111:0x01e3 A[PHI: r6
  0x01e3: PHI (r6v43 java.lang.String) = (r6v17 java.lang.String), (r6v49 java.lang.String) binds: [B:126:0x021c, B:110:0x01e1] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:112:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:115:0x01ef  */
    /* JADX WARN: Code duplicated, block: B:117:0x0200  */
    /* JADX WARN: Code duplicated, block: B:123:0x0210  */
    /* JADX WARN: Code duplicated, block: B:138:0x0244  */
    /* JADX WARN: Code duplicated, block: B:142:0x0253  */
    /* JADX WARN: Code duplicated, block: B:153:0x0275  */
    /* JADX WARN: Code duplicated, block: B:163:0x029b  */
    /* JADX WARN: Code duplicated, block: B:166:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:167:0x02a6  */
    /* JADX WARN: Code duplicated, block: B:172:0x02b6 A[PHI: r6
  0x02b6: PHI (r6v33 java.lang.String) = (r6v23 java.lang.String), (r6v35 java.lang.String) binds: [B:167:0x02a6, B:171:0x02b4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:174:0x02ba  */
    /* JADX WARN: Code duplicated, block: B:184:0x02de  */
    /* JADX WARN: Code duplicated, block: B:188:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:193:0x02fe  */
    /* JADX WARN: Code duplicated, block: B:196:0x0308  */
    /* JADX WARN: Code duplicated, block: B:199:0x0319 A[LOOP:6: B:194:0x0302->B:199:0x0319, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:204:0x0325  */
    /* JADX WARN: Code duplicated, block: B:209:0x0340  */
    /* JADX WARN: Code duplicated, block: B:212:0x0344  */
    /* JADX WARN: Code duplicated, block: B:214:0x034a  */
    /* JADX WARN: Code duplicated, block: B:217:0x035d  */
    /* JADX WARN: Code duplicated, block: B:223:0x037b  */
    /* JADX WARN: Code duplicated, block: B:229:0x0397  */
    /* JADX WARN: Code duplicated, block: B:236:0x03b4  */
    /* JADX WARN: Code duplicated, block: B:238:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:239:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:246:0x03df  */
    /* JADX WARN: Code duplicated, block: B:249:0x03e9  */
    /* JADX WARN: Code duplicated, block: B:24:0x007e  */
    /* JADX WARN: Code duplicated, block: B:252:0x0413 A[LOOP:8: B:247:0x03e3->B:252:0x0413, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:256:0x041b  */
    /* JADX WARN: Code duplicated, block: B:258:0x0429  */
    /* JADX WARN: Code duplicated, block: B:260:0x0435  */
    /* JADX WARN: Code duplicated, block: B:263:0x044b  */
    /* JADX WARN: Code duplicated, block: B:269:0x0468  */
    /* JADX WARN: Code duplicated, block: B:273:0x0478  */
    /* JADX WARN: Code duplicated, block: B:282:0x049d  */
    /* JADX WARN: Code duplicated, block: B:288:0x04ac  */
    /* JADX WARN: Code duplicated, block: B:290:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:296:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:298:0x04c5  */
    /* JADX WARN: Code duplicated, block: B:29:0x0092  */
    /* JADX WARN: Code duplicated, block: B:303:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:305:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:310:0x04e2  */
    /* JADX WARN: Code duplicated, block: B:316:0x0154 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:325:? A[LOOP:1: B:76:0x0140->B:325:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:327:0x0186 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:329:0x0174 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:337:0x0261 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:340:0x031f A[EDGE_INSN: B:340:0x031f->B:202:0x031f BREAK  A[LOOP:5: B:186:0x02e3->B:200:0x031b, LOOP_LABEL: LOOP:5: B:186:0x02e3->B:200:0x031b], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:341:0x031e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:345:0x0485 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:347:0x0472 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:349:0x0416 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:350:0x0410 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:353:0x0438 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:354:0x020b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:355:0x020c A[EDGE_INSN: B:355:0x020c->B:121:0x020c BREAK  A[LOOP:10: B:113:0x01e9->B:357:?], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:359:0x00f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:43:0x00b2  */
    /* JADX WARN: Code duplicated, block: B:46:0x00cb A[LOOP:11: B:44:0x00c5->B:46:0x00cb, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:50:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:70:0x0128  */
    /* JADX WARN: Code duplicated, block: B:78:0x0146  */
    /* JADX WARN: Code duplicated, block: B:87:0x0170  */
    /* JADX WARN: Code duplicated, block: B:90:0x017a  */
    /* JADX WARN: Code duplicated, block: B:95:0x0197  */
    public static y m(List list, ArrayList arrayList, String str) {
        String strJ;
        String str2;
        String str3;
        ArrayList arrayList2;
        Iterator it;
        Iterator it2;
        Object next;
        H h2;
        H h3;
        ArrayList arrayList3;
        Iterator it3;
        E1.e eVarB;
        Iterator it4;
        Object next2;
        z zVar;
        String str4;
        String strB;
        z zVar2;
        E1.e eVarB2;
        String str5;
        ListIterator listIterator;
        Object objPrevious;
        z zVar3;
        String strB2;
        E1.e eVarB3;
        String strB3;
        String strD;
        E1.e eVarB4;
        String strB4;
        Iterator it5;
        Object next3;
        z zVar4;
        h hVar;
        E1.e eVarB5;
        Integer numE0;
        String str6;
        E1.e eVarB6;
        String strConcat;
        E1.e eVarB7;
        Integer numE1;
        E1.e eVarB8;
        int size;
        Integer numValueOf;
        Integer numE2;
        E1.e eVarB9;
        Iterator it6;
        Object obj;
        z zVar5;
        Integer numE3;
        StringBuilder sb;
        String str7;
        int length;
        int i2;
        char cCharAt;
        Object next4;
        String str8;
        Iterator it7;
        Pattern patternCompile;
        E1.e eVarB10;
        Integer numE4;
        ArrayList arrayList4;
        Integer num;
        Integer num2;
        int i3;
        Integer num3;
        Integer num4;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iIntValue5;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        E1.e eVarB11;
        String str14;
        z zVar6;
        List list2;
        Iterator it8;
        String str15;
        String str16;
        String str17;
        String strB5;
        String str18;
        Iterator it9;
        String str19;
        e eVar;
        String strB6;
        z zVar7;
        List list3;
        Iterator it10;
        String strB7;
        String strJ2;
        E1.e eVarB12 = h.b(f2547g, str);
        String str20 = eVarB12 != null ? (String) ((d) eVarB12.a()).get(1) : null;
        List listA0 = D1.i.a0(new f(h.c(f2546e, str), new b(5)));
        List listA1 = D1.i.a0(new f(h.c(f, str), new b(6)));
        if ((str20 == null || (strJ = j(str20)) == null) && (strJ = (String) l.h0(listA0)) == null) {
            strJ = (String) l.h0(listA1);
        }
        String str21 = strJ;
        E1.e eVarB13 = h.b(f2548h, str);
        if (eVarB13 == null) {
            str2 = null;
        } else {
            str2 = (String) l.i0(1, eVarB13.a());
            if (str2 == null) {
                str2 = (String) l.i0(2, eVarB13.a());
                if (str2 != null || i.o0(str2)) {
                    str2 = null;
                }
            } else {
                if (i.o0(str2)) {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = (String) l.i0(2, eVarB13.a());
                    if (str2 != null) {
                        str2 = null;
                    } else {
                        str2 = null;
                    }
                }
            }
        }
        if (str2 != null && (strJ2 = j(str2)) != null) {
            if (strJ2.equals(str21)) {
                strJ2 = null;
            }
            if (strJ2 != null) {
                str3 = strJ2;
            } else if (i.f0(str, "换乘", false)) {
                ArrayList arrayListN0 = l.n0(listA0, listA1);
                arrayList2 = new ArrayList(n.b0(arrayListN0, 10));
                it = arrayListN0.iterator();
                while (it.hasNext()) {
                    arrayList2.add(j((String) it.next()));
                }
                it2 = arrayList2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                    if (w1.i.a((String) next, str21)) {
                    }
                }
                str3 = (String) next;
            } else {
                str3 = null;
            }
        } else if (i.f0(str, "换乘", false)) {
            ArrayList arrayListN1 = l.n0(listA0, listA1);
            arrayList2 = new ArrayList(n.b0(arrayListN1, 10));
            it = arrayListN1.iterator();
            while (it.hasNext()) {
                arrayList2.add(j((String) it.next()));
            }
            it2 = arrayList2.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = null;
                    break;
                }
                next = it2.next();
                if (w1.i.a((String) next, str21) && str21 != null) {
                    break;
                }
            }
            str3 = (String) next;
        } else {
            str3 = null;
        }
        if (str21 == null || !str21.endsWith("路")) {
            if (str21 == null || !str21.endsWith("线")) {
                h2 = null;
            } else {
                h3 = H.f2590d;
            }
            arrayList3 = new ArrayList(24);
            it3 = list.iterator();
            while (it3.hasNext()) {
                zVar7 = (z) it3.next();
                zVar7.getClass();
                list3 = f2543b;
                if (list3 != null || !list3.isEmpty()) {
                    it10 = list3.iterator();
                    while (it10.hasNext()) {
                        if (i.f0(zVar7.f2733b, (String) it10.next(), true)) {
                            strB7 = b(zVar7.f2732a);
                            if (g(strB7) && !arrayList3.contains(strB7)) {
                                arrayList3.add(strB7);
                                break;
                            }
                            break;
                        }
                    }
                }
            }
            if (arrayList3.size() < 2) {
                it9 = arrayList.iterator();
                while (it9.hasNext()) {
                    str19 = (String) it9.next();
                    if (!f(str19)) {
                        eVar = new e(h.c(f2564x, str19));
                        while (eVar.hasNext()) {
                            strB6 = b((String) ((d) ((E1.e) eVar.next()).a()).get(1));
                            if (!g(strB6) && !arrayList3.contains(strB6)) {
                                arrayList3.add(strB6);
                            }
                        }
                    }
                }
            }
            eVarB = h.b(f2551k, str);
            if (eVarB != null || (str18 = (String) ((d) eVarB.a()).get(1)) == null || (strB = b(str18)) == null) {
                it4 = list.iterator();
                do {
                    if (it4.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it4.next();
                    zVar2 = (z) next2;
                    if (!i.f0(zVar2.f2733b, "start", true)) {
                        break;
                    }
                } while (!i.f0(zVar2.f2733b, "board", true));
                zVar = (z) next2;
                if (zVar == null && (strB = b(zVar.f2732a)) != null && g(strB)) {
                    str4 = strB;
                } else {
                    str4 = null;
                }
            } else {
                if (!g(strB)) {
                    strB = null;
                }
                if (strB != null) {
                    str4 = strB;
                } else {
                    it4 = list.iterator();
                    do {
                        if (it4.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it4.next();
                        zVar2 = (z) next2;
                        if (!i.f0(zVar2.f2733b, "start", true)) {
                            break;
                            break;
                        }
                    } while (!i.f0(zVar2.f2733b, "board", true));
                    zVar = (z) next2;
                    if (zVar == null) {
                    }
                    str4 = null;
                }
            }
            eVarB2 = h.b(f2552l, str);
            if (eVarB2 != null || (str17 = (String) ((d) eVarB2.a()).get(1)) == null || (strB5 = b(str17)) == null || !g(strB5)) {
                str5 = null;
            } else {
                str5 = strB5;
            }
            listIterator = list.listIterator(list.size());
            do {
                if (listIterator.hasPrevious()) {
                    objPrevious = null;
                    break;
                }
                objPrevious = listIterator.previous();
            } while (!((z) objPrevious).a());
            zVar3 = (z) objPrevious;
            if (zVar3 != null || (strB2 = b(zVar3.f2732a)) == null || !g(strB2)) {
                strB2 = null;
            }
            eVarB3 = h.b(f2550j, str);
            if (eVarB3 != null || (str16 = (String) ((d) eVarB3.a()).get(1)) == null || (strB3 = b(str16)) == null || !g(strB3)) {
                strB3 = null;
            }
            strD = d(arrayList, list);
            if (strD == null) {
                strB3 = strD;
            } else if (strB3 == null) {
                if (strB2 == null || ((strB2 = (String) l.m0(arrayList3)) != null && arrayList3.size() >= 2)) {
                    strB3 = strB2;
                } else {
                    strB3 = null;
                }
            }
            eVarB4 = h.b(f2553m, str);
            if (eVarB4 != null || (str15 = (String) ((d) eVarB4.a()).get(1)) == null || (strB4 = b(str15)) == null || !g(strB4)) {
                strB4 = null;
            }
            it5 = list.iterator();
            loop5: while (true) {
                if (it5.hasNext()) {
                    next3 = null;
                    break;
                }
                next3 = it5.next();
                zVar6 = (z) next3;
                zVar6.getClass();
                list2 = f2545d;
                if (list2 == null || !list2.isEmpty()) {
                    it8 = list2.iterator();
                    while (it8.hasNext()) {
                        if (i.f0(zVar6.f2733b, (String) it8.next(), true)) {
                            break loop5;
                        }
                    }
                }
            }
            zVar4 = (z) next3;
            hVar = f2554n;
            if (zVar4 == null) {
                eVarB5 = h.b(hVar, str);
                if (eVarB5 != null || (str6 = (String) ((d) eVarB5.a()).get(1)) == null) {
                    numE0 = null;
                } else {
                    numE0 = p.e0(str6);
                }
            } else {
                eVarB11 = h.b(hVar, zVar4.f2732a);
                if (eVarB11 != null || (str14 = (String) ((d) eVarB11.a()).get(1)) == null) {
                    numE0 = null;
                } else {
                    numE0 = p.e0(str14);
                }
                if (numE0 == null) {
                    eVarB5 = h.b(hVar, str);
                    if (eVarB5 != null) {
                        numE0 = null;
                    } else {
                        numE0 = null;
                    }
                }
            }
            eVarB6 = h.b(f2557q, str);
            if (eVarB6 != null || (str13 = (String) ((d) eVarB6.a()).get(1)) == null) {
                strConcat = null;
            } else {
                strConcat = str13.concat(" 到达");
            }
            eVarB7 = h.b(f2555o, str);
            if (eVarB7 != null || (str12 = (String) ((d) eVarB7.a()).get(1)) == null) {
                numE1 = null;
            } else {
                numE1 = p.e0(str12);
            }
            eVarB8 = h.b(f2556p, str);
            if (eVarB8 != null || (str11 = (String) ((d) eVarB8.a()).get(1)) == null || (numE2 = p.e0(str11)) == null) {
                size = arrayList3.size();
                numValueOf = Integer.valueOf(size);
                if (size >= 2) {
                    numE2 = numValueOf;
                } else {
                    numE2 = null;
                }
            }
            eVarB9 = h.b(f2559s, str);
            if (eVarB9 != null || (str10 = (String) ((d) eVarB9.a()).get(1)) == null || (numE3 = p.e0(str10)) == null) {
                it6 = list.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        obj = null;
                        break;
                    }
                    next4 = it6.next();
                    str8 = ((z) next4).f2732a;
                    it7 = it6;
                    patternCompile = Pattern.compile("🚶?\\s*[0-9]{1,2}");
                    w1.i.d(patternCompile, "compile(...)");
                    w1.i.e(str8, "input");
                    if (patternCompile.matcher(str8).matches()) {
                        obj = next4;
                        break;
                    }
                    it6 = it7;
                }
                zVar5 = (z) obj;
                if (zVar5 != null) {
                    sb = new StringBuilder();
                    str7 = zVar5.f2732a;
                    length = str7.length();
                    i2 = 0;
                    while (i2 < length) {
                        int i4 = length;
                        cCharAt = str7.charAt(i2);
                        if (Character.isDigit(cCharAt)) {
                            sb.append(cCharAt);
                        }
                        i2++;
                        length = i4;
                    }
                    String string = sb.toString();
                    w1.i.d(string, "toString(...)");
                    numE3 = p.e0(string);
                } else {
                    numE3 = null;
                }
            }
            eVarB10 = h.b(f2560t, str);
            if (eVarB10 != null || (str9 = (String) ((d) eVarB10.a()).get(1)) == null) {
                numE4 = null;
            } else {
                numE4 = p.e0(str9);
            }
            arrayList4 = new ArrayList();
            for (Object obj2 : arrayList3) {
                if (g((String) obj2)) {
                    arrayList4.add(obj2);
                }
            }
            List listR0 = l.r0(60, arrayList4);
            if (numE1 != null || (iIntValue5 = numE1.intValue()) < 0 || iIntValue5 >= 61) {
                num = null;
            } else {
                num = numE1;
            }
            if (numE2 != null || 2 > (iIntValue4 = numE2.intValue()) || iIntValue4 >= 61) {
                num2 = null;
            } else {
                num2 = numE2;
            }
            if (numE0 != null) {
                iIntValue3 = numE0.intValue();
                i3 = 1;
                if (1 > iIntValue3 && iIntValue3 < 301) {
                    num3 = numE0;
                }
                if (numE3 != null || i3 > (iIntValue2 = numE3.intValue()) || iIntValue2 >= 31) {
                    numE3 = null;
                }
                if (numE4 != null || 20 > (iIntValue = numE4.intValue()) || iIntValue >= 3001) {
                    num4 = null;
                } else {
                    num4 = numE4;
                }
                return new y(str21, h2, str4, str5, strB3, strB4, listR0, num, num2, num3, strConcat, str3, numE3, num4, arrayList.size(), listR0.size(), 65536);
            }
            i3 = 1;
            num3 = null;
            if (numE3 != null) {
                numE3 = null;
            } else {
                numE3 = null;
            }
            if (numE4 != null) {
                num4 = null;
            } else {
                num4 = null;
            }
            return new y(str21, h2, str4, str5, strB3, strB4, listR0, num, num2, num3, strConcat, str3, numE3, num4, arrayList.size(), listR0.size(), 65536);
        }
        h3 = H.f2591e;
        h2 = h3;
        arrayList3 = new ArrayList(24);
        it3 = list.iterator();
        while (it3.hasNext()) {
            zVar7 = (z) it3.next();
            zVar7.getClass();
            list3 = f2543b;
            if (list3 != null) {
            }
            it10 = list3.iterator();
            while (it10.hasNext()) {
                if (i.f0(zVar7.f2733b, (String) it10.next(), true)) {
                    strB7 = b(zVar7.f2732a);
                    if (g(strB7)) {
                        break;
                    }
                    break;
                    break;
                }
            }
        }
        if (arrayList3.size() < 2) {
            it9 = arrayList.iterator();
            while (it9.hasNext()) {
                str19 = (String) it9.next();
                if (!f(str19)) {
                    eVar = new e(h.c(f2564x, str19));
                    while (eVar.hasNext()) {
                        strB6 = b((String) ((d) ((E1.e) eVar.next()).a()).get(1));
                        if (!g(strB6)) {
                        }
                    }
                }
            }
        }
        eVarB = h.b(f2551k, str);
        if (eVarB != null) {
            it4 = list.iterator();
            do {
                if (it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                zVar2 = (z) next2;
                if (!i.f0(zVar2.f2733b, "start", true)) {
                    break;
                    break;
                }
            } while (!i.f0(zVar2.f2733b, "board", true));
            zVar = (z) next2;
            if (zVar == null) {
            }
            str4 = null;
        } else {
            it4 = list.iterator();
            do {
                if (it4.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it4.next();
                zVar2 = (z) next2;
                if (!i.f0(zVar2.f2733b, "start", true)) {
                    break;
                    break;
                }
            } while (!i.f0(zVar2.f2733b, "board", true));
            zVar = (z) next2;
            if (zVar == null) {
            }
            str4 = null;
        }
        eVarB2 = h.b(f2552l, str);
        if (eVarB2 != null) {
            str5 = null;
        } else {
            str5 = null;
        }
        listIterator = list.listIterator(list.size());
        do {
            if (listIterator.hasPrevious()) {
                objPrevious = null;
                break;
            }
            objPrevious = listIterator.previous();
        } while (!((z) objPrevious).a());
        zVar3 = (z) objPrevious;
        if (zVar3 != null) {
            strB2 = null;
        } else {
            strB2 = null;
        }
        eVarB3 = h.b(f2550j, str);
        if (eVarB3 != null) {
            strB3 = null;
        } else {
            strB3 = null;
        }
        strD = d(arrayList, list);
        if (strD == null) {
            strB3 = strD;
        } else if (strB3 == null) {
            if (strB2 == null) {
                strB3 = strB2;
            } else {
                strB3 = strB2;
            }
        }
        eVarB4 = h.b(f2553m, str);
        if (eVarB4 != null) {
            strB4 = null;
        } else {
            strB4 = null;
        }
        it5 = list.iterator();
        loop5: while (true) {
            if (it5.hasNext()) {
                next3 = null;
                break;
            }
            next3 = it5.next();
            zVar6 = (z) next3;
            zVar6.getClass();
            list2 = f2545d;
            if (list2 == null) {
                it8 = list2.iterator();
                while (it8.hasNext()) {
                    if (i.f0(zVar6.f2733b, (String) it8.next(), true)) {
                        break loop5;
                        break loop5;
                    }
                }
            } else {
                it8 = list2.iterator();
                while (it8.hasNext()) {
                    if (i.f0(zVar6.f2733b, (String) it8.next(), true)) {
                        break loop5;
                        break loop5;
                    }
                }
            }
        }
        zVar4 = (z) next3;
        hVar = f2554n;
        if (zVar4 == null) {
            eVarB5 = h.b(hVar, str);
            if (eVarB5 != null) {
                numE0 = null;
            } else {
                numE0 = null;
            }
        } else {
            eVarB11 = h.b(hVar, zVar4.f2732a);
            if (eVarB11 != null) {
                numE0 = null;
            } else {
                numE0 = null;
            }
            if (numE0 == null) {
                eVarB5 = h.b(hVar, str);
                if (eVarB5 != null) {
                    numE0 = null;
                } else {
                    numE0 = null;
                }
            }
        }
        eVarB6 = h.b(f2557q, str);
        if (eVarB6 != null) {
            strConcat = null;
        } else {
            strConcat = null;
        }
        eVarB7 = h.b(f2555o, str);
        if (eVarB7 != null) {
            numE1 = null;
        } else {
            numE1 = null;
        }
        eVarB8 = h.b(f2556p, str);
        if (eVarB8 != null) {
            size = arrayList3.size();
            numValueOf = Integer.valueOf(size);
            if (size >= 2) {
                numE2 = numValueOf;
            } else {
                numE2 = null;
            }
        } else {
            size = arrayList3.size();
            numValueOf = Integer.valueOf(size);
            if (size >= 2) {
                numE2 = numValueOf;
            } else {
                numE2 = null;
            }
        }
        eVarB9 = h.b(f2559s, str);
        if (eVarB9 != null) {
            it6 = list.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    obj = null;
                    break;
                }
                next4 = it6.next();
                str8 = ((z) next4).f2732a;
                it7 = it6;
                patternCompile = Pattern.compile("🚶?\\s*[0-9]{1,2}");
                w1.i.d(patternCompile, "compile(...)");
                w1.i.e(str8, "input");
                if (patternCompile.matcher(str8).matches()) {
                    obj = next4;
                    break;
                }
                it6 = it7;
            }
            zVar5 = (z) obj;
            if (zVar5 != null) {
                sb = new StringBuilder();
                str7 = zVar5.f2732a;
                length = str7.length();
                i2 = 0;
                while (i2 < length) {
                    int i5 = length;
                    cCharAt = str7.charAt(i2);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                    i2++;
                    length = i5;
                }
                String string2 = sb.toString();
                w1.i.d(string2, "toString(...)");
                numE3 = p.e0(string2);
            } else {
                numE3 = null;
            }
        } else {
            it6 = list.iterator();
            while (true) {
                if (!it6.hasNext()) {
                    obj = null;
                    break;
                }
                next4 = it6.next();
                str8 = ((z) next4).f2732a;
                it7 = it6;
                patternCompile = Pattern.compile("🚶?\\s*[0-9]{1,2}");
                w1.i.d(patternCompile, "compile(...)");
                w1.i.e(str8, "input");
                if (patternCompile.matcher(str8).matches()) {
                    obj = next4;
                    break;
                }
                it6 = it7;
            }
            zVar5 = (z) obj;
            if (zVar5 != null) {
                sb = new StringBuilder();
                str7 = zVar5.f2732a;
                length = str7.length();
                i2 = 0;
                while (i2 < length) {
                    int i6 = length;
                    cCharAt = str7.charAt(i2);
                    if (Character.isDigit(cCharAt)) {
                        sb.append(cCharAt);
                    }
                    i2++;
                    length = i6;
                }
                String string3 = sb.toString();
                w1.i.d(string3, "toString(...)");
                numE3 = p.e0(string3);
            } else {
                numE3 = null;
            }
        }
        eVarB10 = h.b(f2560t, str);
        if (eVarB10 != null) {
            numE4 = null;
        } else {
            numE4 = null;
        }
        arrayList4 = new ArrayList();
        while (r5.hasNext()) {
            if (g((String) obj2)) {
                arrayList4.add(obj2);
            }
        }
        List listR1 = l.r0(60, arrayList4);
        if (numE1 != null) {
            num = null;
        } else {
            num = null;
        }
        if (numE2 != null) {
            num2 = null;
        } else {
            num2 = null;
        }
        if (numE0 != null) {
            iIntValue3 = numE0.intValue();
            i3 = 1;
            if (1 > iIntValue3) {
            }
            if (numE3 != null) {
                numE3 = null;
            } else {
                numE3 = null;
            }
            if (numE4 != null) {
                num4 = null;
            } else {
                num4 = null;
            }
            return new y(str21, h2, str4, str5, strB3, strB4, listR1, num, num2, num3, strConcat, str3, numE3, num4, arrayList.size(), listR1.size(), 65536);
        }
        i3 = 1;
        num3 = null;
        if (numE3 != null) {
            numE3 = null;
        } else {
            numE3 = null;
        }
        if (numE4 != null) {
            num4 = null;
        } else {
            num4 = null;
        }
        return new y(str21, h2, str4, str5, strB3, strB4, listR1, num, num2, num3, strConcat, str3, numE3, num4, arrayList.size(), listR1.size(), 65536);
    }

    /* JADX WARN: Code duplicated, block: B:47:0x007c  */
    public final p a(p pVar, y yVar, String str, long j2) {
        String str2;
        Integer num;
        Integer num2;
        String str3;
        String str4;
        String str5;
        Integer num3;
        String str6;
        H h2;
        String str7;
        String str8;
        Integer num4;
        Integer num5;
        w1.i.e(yVar, "screen");
        w1.i.e(str, "pkg");
        ArrayList arrayListL = l(yVar, yVar.f2721g);
        if (pVar == null || (str2 = pVar.f2673b) == null) {
            str2 = yVar.f2716a;
        }
        String str9 = str2;
        Integer num6 = yVar.f2722h;
        if (num6 != null) {
            num = num6;
        } else if (pVar != null) {
            num6 = pVar.f2676e;
            num = num6;
        } else {
            num = null;
        }
        int size = ((pVar == null || (num2 = pVar.f2678h) == null) && (num2 = yVar.f2723i) == null) ? arrayListL.size() : num2.intValue();
        boolean z2 = arrayListL.size() < size;
        String str10 = yVar.f2720e;
        if (str10 == null) {
            str3 = pVar != null ? pVar.f2675d : null;
        } else {
            str3 = str10;
        }
        String str11 = pVar != null ? pVar.f2674c : null;
        String str12 = yVar.f2719d;
        String str13 = yVar.f2718c;
        if (str11 == null || str3 == null || num == null || num.intValue() <= 1 || !(i.f0(str3, str11, false) || i.f0(str11, str3, false))) {
            if (str11 != null) {
                str13 = str11;
            } else if (num != null && num.intValue() <= 1 && str3 != null) {
                str13 = str3;
            } else if (z2) {
                if (num != null && num.intValue() < size) {
                    str13 = null;
                }
            } else if (str13 == null) {
                str13 = str12;
            }
        } else if (str13 == null) {
            str13 = str12;
        }
        Integer numE = e(arrayListL, str13, num, Integer.valueOf(size));
        if (pVar == null || (str4 = pVar.f2672a) == null) {
            str4 = str;
        }
        if (str10 == null) {
            str5 = pVar != null ? pVar.f2675d : null;
        } else {
            str5 = str10;
        }
        if (pVar == null || (num3 = pVar.f) == null) {
            num3 = yVar.f2724j;
        }
        Integer num7 = num3;
        if (pVar == null || (str6 = pVar.f2677g) == null) {
            str6 = yVar.f2725k;
        }
        String str14 = str6;
        if ((pVar != null ? pVar.f2673b : null) != null) {
            h2 = pVar.f2680j;
        } else {
            h2 = yVar.f2717b;
            if (h2 == null) {
                h2 = H.f2590d;
            }
        }
        H h3 = h2;
        String str15 = yVar.f2726l;
        if (str15 != null) {
            str7 = str15;
        } else if (pVar != null) {
            str15 = pVar.f2681k;
            str7 = str15;
        } else {
            str7 = null;
        }
        String str16 = yVar.f;
        if (str16 != null) {
            str8 = str16;
        } else if (pVar != null) {
            str16 = pVar.f2682l;
            str8 = str16;
        } else {
            str8 = null;
        }
        Integer num8 = yVar.f2728n;
        if (num8 != null) {
            num4 = num8;
        } else if (pVar != null) {
            num8 = pVar.f2683m;
            num4 = num8;
        } else {
            num4 = null;
        }
        Integer num9 = yVar.f2727m;
        if (num9 == null) {
            num5 = pVar != null ? pVar.f2684n : null;
        } else {
            num5 = num9;
        }
        return new p(str4, str9, str13, str5, num, num7, str14, Integer.valueOf(size), null, h3, str7, str8, num4, num5, null, null, null, false, j2, "screen", arrayListL, numE, 114688);
    }

    public final p h(p pVar, y yVar, long j2) {
        w1.i.e(pVar, "base");
        w1.i.e(yVar, "screen");
        if (!yVar.a()) {
            return pVar;
        }
        List list = yVar.f2721g;
        String str = yVar.f2716a;
        boolean z2 = yVar.f2731q;
        if (z2 && str != null && list.size() >= 2) {
            return a(pVar, yVar, pVar.f2672a, j2);
        }
        int size = list.size();
        List list2 = pVar.f2691u;
        ArrayList arrayListL = l(yVar, (size < list2.size() || list.size() < 2) ? list2 : list);
        String str2 = yVar.f2720e;
        String str3 = yVar.f2718c;
        String str4 = pVar.f2674c;
        if (!z2 || str3 == null || str4 == null || str2 == null || (!i.f0(str2, str4, false) && !i.f0(str4, str2, false))) {
            if (str4 == null) {
                String str5 = yVar.f2719d;
                if (str5 != null) {
                    str3 = str5;
                }
            } else {
                str3 = str4;
            }
        }
        Integer num = pVar.f2676e;
        Integer num2 = yVar.f2722h;
        Integer num3 = num == null ? num2 : num;
        Integer numValueOf = pVar.f2678h;
        Integer num4 = yVar.f2723i;
        Integer numE = e(arrayListL, str3, num3, numValueOf == null ? num4 : numValueOf);
        String str6 = pVar.f2673b;
        if (str6 != null) {
            str = str6;
        }
        String str7 = pVar.f2675d;
        if (str7 == null) {
            str7 = str2;
        }
        String str8 = pVar.f2682l;
        if (str8 == null) {
            str8 = yVar.f;
        }
        String str9 = str8;
        if (num != null) {
            num2 = num;
        }
        if (numValueOf == null) {
            if (num4 == null) {
                int size2 = arrayListL.size();
                numValueOf = size2 >= 2 ? Integer.valueOf(size2) : null;
            } else {
                numValueOf = num4;
            }
        }
        Integer num5 = pVar.f;
        if (num5 == null) {
            num5 = yVar.f2724j;
        }
        String str10 = pVar.f2677g;
        if (str10 == null) {
            str10 = yVar.f2725k;
        }
        String str11 = pVar.f2681k;
        if (str11 == null) {
            str11 = yVar.f2726l;
        }
        String str12 = str11;
        Integer num6 = pVar.f2684n;
        if (num6 == null) {
            num6 = yVar.f2727m;
        }
        Integer num7 = num6;
        Integer num8 = pVar.f2683m;
        if (num8 == null) {
            num8 = yVar.f2728n;
        }
        Integer num9 = num8;
        H h2 = yVar.f2717b;
        if (h2 == null || str6 != null) {
            h2 = pVar.f2680j;
        }
        return p.a(pVar, str, str3, str7, num2, num5, str10, numValueOf, null, h2, str12, str9, num9, num7, null, null, null, false, j2, list.size() < 2 ? pVar.f2690t : "screen", arrayListL.size() >= 2 ? arrayListL : list2, (arrayListL.size() < 2 || numE == null) ? pVar.f2692v : numE, 246017);
    }
}
