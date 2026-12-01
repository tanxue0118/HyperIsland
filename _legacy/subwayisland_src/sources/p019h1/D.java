package p019h1;

import C.C;
import C.C0005c0;
import C.C0006d;
import C.C0024m;
import C.C0029o0;
import C.InterfaceC0017i0;
import C.r;
import K1.d;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Intent;
import android.content.SharedPreferences;
import com.subwayisland.ui.LogActivity;
import com.subwayisland.ui.MainActivity;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p000a.a;
import p016g1.AbstractC0127a;
import p016g1.C0128b;
import p016g1.F;
import p016g1.I;
import p022i1.b;
import p025j1.f;
import p025j1.l;
import p028k1.n;
import p028k1.w;
import v1.e;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class D implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2779d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MainActivity f2780e;
    public final /* synthetic */ MainActivity f;

    public /* synthetic */ D(MainActivity mainActivity, MainActivity mainActivity2, int i2) {
        this.f2779d = i2;
        this.f2780e = mainActivity;
        this.f = mainActivity2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        V v2;
        boolean z2;
        Object obj3;
        boolean z3;
        Object obj4;
        l lVar = l.f3281a;
        final MainActivity mainActivity = this.f;
        final MainActivity mainActivity2 = this.f2780e;
        int i2 = 0;
        switch (this.f2779d) {
            case 0:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
                    rVar.L();
                } else {
                    rVar.Q(976132550);
                    Object objH = rVar.H();
                    C0005c0 c0005c0 = C0024m.f475a;
                    C0005c0 c0005c1 = C0005c0.f448i;
                    Object obj5 = objH;
                    if (objH == c0005c0) {
                        C0029o0 c0029o0E = C0006d.E("正在检测…", c0005c1);
                        rVar.Y(c0029o0E);
                        obj5 = c0029o0E;
                    }
                    InterfaceC0017i0 interfaceC0017i0 = (InterfaceC0017i0) obj5;
                    rVar.q(false);
                    rVar.Q(976134717);
                    Object objH2 = rVar.H();
                    Object obj6 = objH2;
                    if (objH2 == c0005c0) {
                        C0029o0 c0029o0E2 = C0006d.E(AbstractC0127a.g(mainActivity2), c0005c1);
                        rVar.Y(c0029o0E2);
                        obj6 = c0029o0E2;
                    }
                    InterfaceC0017i0 interfaceC0017i1 = (InterfaceC0017i0) obj6;
                    rVar.q(false);
                    rVar.Q(976137546);
                    Object objH3 = rVar.H();
                    F f = null;
                    Object obj7 = objH3;
                    if (objH3 == c0005c0) {
                        int i3 = MainActivity.f2398A;
                        mainActivity.getClass();
                        List list = T.f2826a;
                        int iH = w.H(n.b0(list, 10));
                        if (iH < 16) {
                            iH = 16;
                        }
                        LinkedHashMap linkedHashMap = new LinkedHashMap(iH);
                        Iterator it = list.iterator();
                        while (it.hasNext()) {
                            ((U) it.next()).getClass();
                            SharedPreferences sharedPreferences = mainActivity.f2399w;
                            if (sharedPreferences == null) {
                                i.i("prefs");
                                throw null;
                            }
                            Boolean bool = (Boolean) T.f2827b.get("enabled");
                            linkedHashMap.put("enabled", Boolean.valueOf(sharedPreferences.getBoolean("enabled", bool != null ? bool.booleanValue() : false)));
                        }
                        C0029o0 c0029o0E3 = C0006d.E(linkedHashMap, c0005c1);
                        rVar.Y(c0029o0E3);
                        obj7 = c0029o0E3;
                    }
                    final InterfaceC0017i0 interfaceC0017i2 = (InterfaceC0017i0) obj7;
                    rVar.q(false);
                    rVar.Q(976139968);
                    Object objH4 = rVar.H();
                    Object obj8 = objH4;
                    if (objH4 == c0005c0) {
                        C0029o0 c0029o0E4 = C0006d.E(0, c0005c1);
                        rVar.Y(c0029o0E4);
                        obj8 = c0029o0E4;
                    }
                    final InterfaceC0017i0 interfaceC0017i3 = (InterfaceC0017i0) obj8;
                    rVar.q(false);
                    Object objH5 = rVar.H();
                    if (objH5 == c0005c0) {
                        C c2 = new C(C0006d.v(rVar));
                        rVar.Y(c2);
                        objH5 = c2;
                    }
                    d dVar = ((C) objH5).f275d;
                    rVar.Q(976145357);
                    boolean zH = rVar.h(mainActivity2);
                    Object objH6 = rVar.H();
                    Object obj9 = objH6;
                    if (zH || objH6 == c0005c0) {
                        z zVar = new z(mainActivity2, interfaceC0017i0, null);
                        rVar.Y(zVar);
                        obj9 = zVar;
                    }
                    rVar.q(false);
                    C0006d.d(rVar, lVar, (e) obj9);
                    rVar.Q(976151616);
                    boolean zH2 = rVar.h(mainActivity2);
                    Object objH7 = rVar.H();
                    Object obj10 = objH7;
                    if (zH2 || objH7 == c0005c0) {
                        A a2 = new A(mainActivity2, interfaceC0017i1, null);
                        rVar.Y(a2);
                        obj10 = a2;
                    }
                    rVar.q(false);
                    C0006d.d(rVar, lVar, (e) obj10);
                    Integer numValueOf = Integer.valueOf(((Number) interfaceC0017i3.getValue()).intValue());
                    rVar.Q(976158190);
                    boolean zH3 = rVar.h(mainActivity2);
                    Object objH8 = rVar.H();
                    Object obj11 = objH8;
                    if (zH3 || objH8 == c0005c0) {
                        B b2 = new B(mainActivity2, interfaceC0017i3, interfaceC0017i1, null);
                        rVar.Y(b2);
                        obj11 = b2;
                    }
                    rVar.q(false);
                    C0006d.d(rVar, numValueOf, (e) obj11);
                    String str = (String) interfaceC0017i1.getValue();
                    rVar.Q(976166609);
                    boolean zF = rVar.f(str);
                    Object objH9 = rVar.H();
                    if (zF || objH9 == c0005c0) {
                        i.e(mainActivity2, "ctx");
                        SharedPreferences sharedPreferences2 = mainActivity2.getSharedPreferences("status", 0);
                        String string = sharedPreferences2.getString("stage", null);
                        if (string != null) {
                            String string2 = sharedPreferences2.getString("detail", "");
                            f = new F(string, string2 == null ? "" : string2, sharedPreferences2.getLong("at", 0L), sharedPreferences2.getInt("proto", 0));
                        }
                        rVar.Y(f);
                        objH9 = f;
                    }
                    F f2 = (F) objH9;
                    rVar.q(false);
                    if (f2 == null) {
                        v2 = V.f;
                    } else {
                        v2 = f2.f2581a.equals("hook_miss") ? V.f2829e : V.f2828d;
                    }
                    String str2 = (String) interfaceC0017i0.getValue();
                    String str3 = (String) interfaceC0017i1.getValue();
                    Map map = (Map) interfaceC0017i2.getValue();
                    boolean zBooleanValue = ((Boolean) mainActivity.f2401y.getValue()).booleanValue();
                    rVar.Q(976184463);
                    boolean zH4 = rVar.h(mainActivity);
                    Object objH10 = rVar.H();
                    Object obj12 = objH10;
                    if (zH4 || objH10 == c0005c0) {
                        e eVar = new e() { // from class: h1.v
                            @Override // v1.e
                            public final Object g(Object obj13, Object obj14) {
                                Map mapI;
                                String str4 = (String) obj13;
                                Boolean bool2 = (Boolean) obj14;
                                boolean zBooleanValue2 = bool2.booleanValue();
                                i.e(str4, "key");
                                MainActivity mainActivity3 = mainActivity;
                                SharedPreferences sharedPreferences3 = mainActivity3.f2399w;
                                if (sharedPreferences3 == null) {
                                    i.i("prefs");
                                    throw null;
                                }
                                sharedPreferences3.edit().putBoolean(str4, zBooleanValue2).apply();
                                List list2 = C0128b.f2601a;
                                SharedPreferences sharedPreferences4 = mainActivity3.f2399w;
                                if (sharedPreferences4 == null) {
                                    i.i("prefs");
                                    throw null;
                                }
                                try {
                                    C0128b.a(sharedPreferences4);
                                } catch (Throwable th) {
                                    a.k(th);
                                }
                                C0128b.f2611l = System.currentTimeMillis();
                                InterfaceC0017i0 interfaceC0017i4 = interfaceC0017i2;
                                Map map2 = (Map) interfaceC0017i4.getValue();
                                f fVar = new f(str4, bool2);
                                i.e(map2, "<this>");
                                if (map2.isEmpty()) {
                                    mapI = w.I(fVar);
                                } else {
                                    LinkedHashMap linkedHashMap2 = new LinkedHashMap(map2);
                                    linkedHashMap2.put(str4, bool2);
                                    mapI = linkedHashMap2;
                                }
                                interfaceC0017i4.setValue(mapI);
                                boolean z4 = I.f2592a;
                                I.d("UI-02", "switch|" + str4 + "=" + zBooleanValue2);
                                return l.f3281a;
                            }
                        };
                        rVar.Y(eVar);
                        obj12 = eVar;
                    }
                    e eVar2 = (e) obj12;
                    rVar.q(false);
                    rVar.Q(976194329);
                    boolean zH5 = rVar.h(mainActivity2) | rVar.h(dVar);
                    Object objH11 = rVar.H();
                    Object obj13 = objH11;
                    if (zH5 || objH11 == c0005c0) {
                        C0144i c0144i = new C0144i(mainActivity2, dVar, interfaceC0017i1, 1);
                        rVar.Y(c0144i);
                        obj13 = c0144i;
                    }
                    v1.a aVar = (v1.a) obj13;
                    rVar.q(false);
                    rVar.Q(976203220);
                    boolean zH6 = rVar.h(mainActivity);
                    Object objH12 = rVar.H();
                    if (zH6 || objH12 == c0005c0) {
                        z2 = false;
                        final boolean z4 = false ? 1 : 0;
                        v1.a aVar2 = new v1.a() { // from class: h1.w
                            @Override // v1.a
                            public final Object d() throws Exception {
                                switch (z4) {
                                    case 0:
                                        MainActivity.g(mainActivity, false);
                                        InterfaceC0017i0 interfaceC0017i4 = interfaceC0017i3;
                                        interfaceC0017i4.setValue(Integer.valueOf(((Number) interfaceC0017i4.getValue()).intValue() + 1));
                                        break;
                                    default:
                                        MainActivity.g(mainActivity, true);
                                        InterfaceC0017i0 interfaceC0017i5 = interfaceC0017i3;
                                        interfaceC0017i5.setValue(Integer.valueOf(((Number) interfaceC0017i5.getValue()).intValue() + 1));
                                        break;
                                }
                                return l.f3281a;
                            }
                        };
                        rVar.Y(aVar2);
                        obj3 = aVar2;
                    } else {
                        z2 = false;
                        obj3 = objH12;
                    }
                    v1.a aVar3 = (v1.a) obj3;
                    rVar.q(z2);
                    rVar.Q(976208083);
                    boolean zH7 = rVar.h(mainActivity);
                    Object objH13 = rVar.H();
                    Object obj14 = objH13;
                    if (zH7 || objH13 == c0005c0) {
                        final int i4 = 1;
                        v1.a aVar4 = new v1.a() { // from class: h1.w
                            @Override // v1.a
                            public final Object d() throws Exception {
                                switch (i4) {
                                    case 0:
                                        MainActivity.g(mainActivity, false);
                                        InterfaceC0017i0 interfaceC0017i4 = interfaceC0017i3;
                                        interfaceC0017i4.setValue(Integer.valueOf(((Number) interfaceC0017i4.getValue()).intValue() + 1));
                                        break;
                                    default:
                                        MainActivity.g(mainActivity, true);
                                        InterfaceC0017i0 interfaceC0017i5 = interfaceC0017i3;
                                        interfaceC0017i5.setValue(Integer.valueOf(((Number) interfaceC0017i5.getValue()).intValue() + 1));
                                        break;
                                }
                                return l.f3281a;
                            }
                        };
                        rVar.Y(aVar4);
                        obj14 = aVar4;
                    }
                    v1.a aVar5 = (v1.a) obj14;
                    rVar.q(false);
                    rVar.Q(976212954);
                    boolean zH8 = rVar.h(mainActivity2) | rVar.h(mainActivity);
                    Object objH14 = rVar.H();
                    Object obj15 = objH14;
                    if (zH8 || objH14 == c0005c0) {
                        C0144i c0144i2 = new C0144i(mainActivity2, mainActivity, interfaceC0017i3, 2);
                        rVar.Y(c0144i2);
                        obj15 = c0144i2;
                    }
                    v1.a aVar6 = (v1.a) obj15;
                    rVar.q(false);
                    rVar.Q(976229726);
                    boolean zH9 = rVar.h(mainActivity) | rVar.h(mainActivity2);
                    Object objH15 = rVar.H();
                    if (zH9 || objH15 == c0005c0) {
                        z3 = false;
                        final boolean z5 = false ? 1 : 0;
                        v1.a aVar7 = new v1.a() { // from class: h1.x
                            @Override // v1.a
                            public final Object d() {
                                l lVar2 = l.f3281a;
                                MainActivity mainActivity3 = mainActivity;
                                MainActivity mainActivity4 = mainActivity2;
                                switch (z5) {
                                    case 0:
                                        mainActivity3.startActivity(new Intent(mainActivity4, (Class<?>) LogActivity.class));
                                        break;
                                    default:
                                        i.e(mainActivity4, "ctx");
                                        String str4 = "===== 地铁岛反馈 0.10.1 =====\n" + AbstractC0127a.s(mainActivity4) + "\n----------------------------------------\n";
                                        i.d(str4, "toString(...)");
                                        int i5 = MainActivity.f2398A;
                                        Object systemService = mainActivity3.getSystemService("clipboard");
                                        i.c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                                        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("SubwayIsland", str4));
                                        mainActivity3.i("环境信息已复制");
                                        break;
                                }
                                return lVar2;
                            }
                        };
                        rVar.Y(aVar7);
                        obj4 = aVar7;
                    } else {
                        z3 = false;
                        obj4 = objH15;
                    }
                    v1.a aVar8 = (v1.a) obj4;
                    rVar.q(z3);
                    rVar.Q(976221138);
                    boolean zH10 = rVar.h(mainActivity);
                    Object objH16 = rVar.H();
                    Object obj16 = objH16;
                    if (zH10 || objH16 == c0005c0) {
                        C0145j c0145j = new C0145j(mainActivity, 1);
                        rVar.Y(c0145j);
                        obj16 = c0145j;
                    }
                    v1.a aVar9 = (v1.a) obj16;
                    rVar.q(false);
                    rVar.Q(976232797);
                    boolean zH11 = rVar.h(mainActivity) | rVar.h(mainActivity2);
                    Object objH17 = rVar.H();
                    Object obj17 = objH17;
                    if (zH11 || objH17 == c0005c0) {
                        final int i5 = 1;
                        v1.a aVar10 = new v1.a() { // from class: h1.x
                            @Override // v1.a
                            public final Object d() {
                                l lVar2 = l.f3281a;
                                MainActivity mainActivity3 = mainActivity;
                                MainActivity mainActivity4 = mainActivity2;
                                switch (i5) {
                                    case 0:
                                        mainActivity3.startActivity(new Intent(mainActivity4, (Class<?>) LogActivity.class));
                                        break;
                                    default:
                                        i.e(mainActivity4, "ctx");
                                        String str4 = "===== 地铁岛反馈 0.10.1 =====\n" + AbstractC0127a.s(mainActivity4) + "\n----------------------------------------\n";
                                        i.d(str4, "toString(...)");
                                        int i6 = MainActivity.f2398A;
                                        Object systemService = mainActivity3.getSystemService("clipboard");
                                        i.c(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
                                        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText("SubwayIsland", str4));
                                        mainActivity3.i("环境信息已复制");
                                        break;
                                }
                                return lVar2;
                            }
                        };
                        rVar.Y(aVar10);
                        obj17 = aVar10;
                    }
                    rVar.q(false);
                    T.g(str2, str3, v2, map, eVar2, aVar, aVar3, aVar5, aVar6, aVar8, zBooleanValue, aVar9, (v1.a) obj17, false, rVar, 6, 0);
                }
                return lVar;
            default:
                r rVar2 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.y()) {
                    rVar2.L();
                } else {
                    b.a(false, K.f.b(-1105746152, new D(mainActivity2, mainActivity, i2), rVar2), rVar2, 48);
                }
                return lVar;
        }
    }
}
