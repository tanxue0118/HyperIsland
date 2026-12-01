package p016g1;

import B1.d;
import C.AbstractC0026n;
import E1.p;
import android.content.Context;
import android.content.SharedPreferences;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONObject;
import p000a.a;
import p004b0.c;
import p025j1.l;
import p028k1.m;
import p028k1.t;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class x {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final x f2711a = new x();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f2712b = new HashMap();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static volatile SharedPreferences f2713c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static volatile boolean f2714d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static volatile long f2715e;

    public static void a(Context context) {
        Object objK;
        i.e(context, "ctx");
        if (f2713c != null) {
            return;
        }
        try {
            f2713c = context.getSharedPreferences("route_book", 0);
            c();
            boolean z2 = I.f2592a;
            I.a("RTE-01", "attached|lines=" + f2712b.size());
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z3 = I.f2592a;
            AbstractC0026n.n("attach|fail|", thA.getMessage(), "RTE-02");
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x004e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r2v0, types: [k1.t] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v4, types: [java.util.ArrayList] */
    public static p b(p pVar, v vVar, int i2) {
        ?? arrayList;
        int iIntValue;
        Integer num = vVar.f2708b;
        if (num == null || num == null || 2 > (iIntValue = num.intValue()) || iIntValue >= 121) {
            arrayList = t.f3712d;
        } else {
            Map map = vVar.f2707a;
            if (map.size() >= iIntValue) {
                d dVarV = c.V(0, num.intValue());
                arrayList = new ArrayList();
                Iterator it = dVarV.iterator();
                while (((B1.c) it).f) {
                    String str = (String) map.get(Integer.valueOf(((B1.c) it).a()));
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            } else {
                arrayList = t.f3712d;
            }
        }
        return p.a(pVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0L, null, arrayList, Integer.valueOf(i2), 1048575);
    }

    public static void c() {
        String string;
        Object objK;
        if (f2714d) {
            return;
        }
        f2714d = true;
        SharedPreferences sharedPreferences = f2713c;
        if (sharedPreferences == null || (string = sharedPreferences.getString("lines", null)) == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Iterator<String> itKeys = jSONObject.keys();
            i.d(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(next);
                if (jSONObjectOptJSONObject != null) {
                    long jOptLong = jSONObjectOptJSONObject.optLong("at", 0L);
                    if (jCurrentTimeMillis - jOptLong <= 43200000) {
                        v vVar = new v(jOptLong, 3);
                        int iOptInt = jSONObjectOptJSONObject.optInt("total", -1);
                        Integer numValueOf = Integer.valueOf(iOptInt);
                        if (iOptInt <= 0) {
                            numValueOf = null;
                        }
                        if (numValueOf != null) {
                            vVar.f2708b = Integer.valueOf(numValueOf.intValue());
                        }
                        JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("slots");
                        if (jSONObjectOptJSONObject2 != null) {
                            Iterator<String> itKeys2 = jSONObjectOptJSONObject2.keys();
                            i.d(itKeys2, "keys(...)");
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                i.b(next2);
                                Integer numE0 = p.e0(next2);
                                if (numE0 != null) {
                                    String strOptString = jSONObjectOptJSONObject2.optString(next2, "");
                                    i.b(strOptString);
                                    if (E1.i.o0(strOptString)) {
                                        strOptString = null;
                                    }
                                    if (strOptString != null) {
                                        vVar.f2707a.put(numE0, strOptString);
                                    }
                                }
                            }
                        }
                        if (!vVar.f2707a.isEmpty()) {
                            f2712b.put(next, vVar);
                        }
                    }
                }
            }
            boolean z2 = I.f2592a;
            I.a("RTE-01", "loaded|lines=" + f2712b.size());
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z3 = I.f2592a;
            AbstractC0026n.n("load|fail|", thA.getMessage(), "RTE-02");
        }
    }

    public static void e() {
        Object objK;
        SharedPreferences sharedPreferences = f2713c;
        if (sharedPreferences == null) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - f2715e < 2000) {
            return;
        }
        f2715e = jCurrentTimeMillis;
        try {
            JSONObject jSONObject = new JSONObject();
            Set setEntrySet = f2712b.entrySet();
            i.d(setEntrySet, "<get-entries>(...)");
            for (Map.Entry entry : p028k1.l.r0(80, p028k1.l.q0(setEntrySet, new w(0)))) {
                i.b(entry);
                Object key = entry.getKey();
                i.d(key, "component1(...)");
                String str = (String) key;
                Object value = entry.getValue();
                i.d(value, "component2(...)");
                v vVar = (v) value;
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry entry2 : vVar.f2707a.entrySet()) {
                    int iIntValue = ((Number) entry2.getKey()).intValue();
                    jSONObject2.put(String.valueOf(iIntValue), (String) entry2.getValue());
                }
                JSONObject jSONObject3 = new JSONObject();
                Object obj = vVar.f2708b;
                if (obj == null) {
                    obj = JSONObject.NULL;
                }
                jSONObject.put(str, jSONObject3.put("total", obj).put("at", vVar.f2709c).put("slots", jSONObject2));
            }
            sharedPreferences.edit().putString("lines", jSONObject.toString()).apply();
            objK = l.f3281a;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        Throwable thA = p025j1.i.a(objK);
        if (thA != null) {
            boolean z2 = I.f2592a;
            AbstractC0026n.n("save|fail|", thA.getMessage(), "RTE-04");
        }
    }

    /* JADX WARN: Code duplicated, block: B:61:0x00ff A[Catch: all -> 0x0040, TryCatch #0 {all -> 0x0040, blocks: (B:4:0x0004, B:8:0x000a, B:11:0x0012, B:13:0x0034, B:16:0x0043, B:18:0x0056, B:19:0x005d, B:21:0x0063, B:23:0x006b, B:24:0x0078, B:25:0x007b, B:26:0x007c, B:28:0x008c, B:30:0x0090, B:31:0x0096, B:33:0x009c, B:38:0x00ac, B:36:0x00a9, B:43:0x00b8, B:45:0x00bd, B:48:0x00e4, B:50:0x00e8, B:53:0x00ed, B:55:0x00f3, B:69:0x010f, B:71:0x0113, B:73:0x0124, B:77:0x012c, B:78:0x0138, B:80:0x013e, B:84:0x0151, B:86:0x0155, B:92:0x0163, B:96:0x0169, B:99:0x0170, B:101:0x017a, B:104:0x0182, B:105:0x01b9, B:107:0x01c0, B:127:0x0214, B:128:0x0216, B:130:0x0223, B:132:0x0231, B:135:0x0239, B:140:0x0244, B:108:0x01c3, B:110:0x01c7, B:119:0x01fe, B:121:0x0202, B:125:0x020c, B:113:0x01e4, B:114:0x01ea, B:116:0x01f0, B:61:0x00ff, B:63:0x0103), top: B:145:0x0004 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x010c  */
    /* JADX WARN: Code duplicated, block: B:76:0x012b  */
    /* JADX WARN: Multi-variable type inference failed */
    public final synchronized p d(p pVar) {
        int iIntValue;
        Integer numValueOf;
        Object next;
        Integer num;
        p pVarA = pVar;
        boolean z2 = true;
        synchronized (this) {
            try {
                String str = pVarA.f2673b;
                if (str == null) {
                    return pVarA;
                }
                String str2 = pVarA.f2672a;
                String str3 = pVarA.f2675d;
                if (str3 == null) {
                    str3 = "-";
                }
                String str4 = str2 + "|" + str + "|" + str3;
                HashMap map = f2712b;
                Object obj = map.get(str4);
                Object obj2 = obj;
                if (obj == null) {
                    v vVar = new v(0L, 7);
                    map.put(str4, vVar);
                    obj2 = vVar;
                }
                v vVar2 = (v) obj2;
                vVar2.f2709c = System.currentTimeMillis();
                boolean z3 = false;
                int i2 = 0;
                Comparable comparable = null;
                if (pVarA.f2691u.size() >= 2) {
                    int i3 = 0;
                    for (Object obj3 : pVarA.f2691u) {
                        int i4 = i3 + 1;
                        if (i3 < 0) {
                            m.a0();
                            throw null;
                        }
                        vVar2.f2707a.put(Integer.valueOf(i3), (String) obj3);
                        i3 = i4;
                    }
                    vVar2.f2708b = Integer.valueOf(pVarA.f2691u.size());
                    Integer num2 = pVarA.f2692v;
                    if (num2 == null) {
                        String str5 = pVarA.f2674c;
                        if (str5 != null) {
                            Iterator it = pVarA.f2691u.iterator();
                            while (true) {
                                if (!it.hasNext()) {
                                    i2 = -1;
                                    break;
                                }
                                if (i.a((String) it.next(), str5)) {
                                    break;
                                }
                                i2++;
                            }
                            Integer numValueOf2 = Integer.valueOf(i2);
                            if (i2 >= 0) {
                                comparable = numValueOf2;
                            }
                        }
                        num = comparable;
                    } else {
                        num = num2;
                    }
                    e();
                    if (num != 0) {
                        pVarA = p.a(pVar, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, 0L, null, pVarA.f2691u, num, 1048575);
                    }
                    return pVarA;
                }
                String str6 = pVarA.f2674c;
                if (str6 == null) {
                    e();
                    return pVarA;
                }
                Integer num3 = pVarA.f2678h;
                if (num3 == null) {
                    num3 = vVar2.f2708b;
                    if (num3 != null || 2 > (iIntValue = num3.intValue()) || iIntValue >= 121) {
                        num3 = null;
                    }
                } else {
                    int iIntValue2 = num3.intValue();
                    if (2 > iIntValue2 || iIntValue2 >= 121) {
                        num3 = null;
                    }
                    if (num3 == null) {
                        num3 = vVar2.f2708b;
                        if (num3 != null) {
                            num3 = null;
                        } else {
                            num3 = null;
                        }
                    }
                }
                if (num3 == null || pVarA.f2676e == null) {
                    numValueOf = null;
                } else {
                    int iIntValue3 = num3.intValue() - pVarA.f2676e.intValue();
                    numValueOf = Integer.valueOf(iIntValue3);
                    if (iIntValue3 < 0 || iIntValue3 >= num3.intValue()) {
                        numValueOf = null;
                    }
                }
                Iterator it2 = vVar2.f2707a.entrySet().iterator();
                do {
                    if (!it2.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it2.next();
                } while (!i.a(((Map.Entry) next).getValue(), str6));
                Map.Entry entry = (Map.Entry) next;
                Integer num4 = entry != null ? (Integer) entry.getKey() : null;
                if (num4 != null) {
                    numValueOf = num4;
                }
                if (numValueOf == null) {
                    Integer num5 = vVar2.f2708b;
                    if (num5 != null) {
                        num3 = num5;
                    }
                    vVar2.f2708b = num3;
                    e();
                    return pVarA;
                }
                String str7 = (String) vVar2.f2707a.get(numValueOf);
                if (str7 != null && !str7.equals(str6) && num4 == null) {
                    boolean z4 = I.f2592a;
                    I.d("RTE-05", "reset|line=" + str + "|idx=" + numValueOf + "|old=" + str7 + "|new=" + str6);
                    vVar2.f2707a.clear();
                    vVar2.f2708b = null;
                }
                vVar2.f2707a.put(numValueOf, str6);
                if (num3 != null) {
                    vVar2.f2708b = num3;
                } else if (vVar2.f2708b == null) {
                    int iIntValue4 = numValueOf.intValue() + 1;
                    Set setKeySet = vVar2.f2707a.keySet();
                    i.e(setKeySet, "<this>");
                    Iterator it3 = setKeySet.iterator();
                    if (it3.hasNext()) {
                        comparable = (Comparable) it3.next();
                        while (it3.hasNext()) {
                            Comparable comparable2 = (Comparable) it3.next();
                            if (comparable.compareTo(comparable2) < 0) {
                                comparable = comparable2;
                            }
                        }
                    }
                    Integer num6 = (Integer) comparable;
                    int iIntValue5 = num6 != null ? num6.intValue() + 1 : 2;
                    if (iIntValue4 < iIntValue5) {
                        iIntValue4 = iIntValue5;
                    }
                    vVar2.f2708b = Integer.valueOf(iIntValue4);
                }
                if (num3 != null) {
                    vVar2.f2708b = num3;
                }
                p pVarB = b(pVarA, vVar2, numValueOf.intValue());
                e();
                if (pVarB != pVarA) {
                    boolean z5 = I.f2592a;
                    int size = vVar2.f2707a.size();
                    Integer num7 = vVar2.f2708b;
                    if (num7 != null) {
                        int iIntValue6 = num7.intValue();
                        if (2 > iIntValue6 || iIntValue6 >= 121 || vVar2.f2707a.size() < iIntValue6) {
                            z2 = false;
                        }
                        z3 = z2;
                    }
                    I.a("RTE-03", "learn|line=" + str + "|idx=" + numValueOf + "|filled=" + size + "/" + num7 + "|done=" + z3 + "|station=" + str6);
                }
                return pVarB;
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
