package com.subwayisland.map;

import C.AbstractC0026n;
import E1.d;
import E1.e;
import android.content.Context;
import android.widget.FrameLayout;
import p016g1.A;
import p016g1.AbstractC0135i;
import p016g1.I;
import p016g1.p;
import p016g1.z;
import p025j1.h;
import p025j1.l;
import v1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class b implements c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2396d;

    public /* synthetic */ b(int i2) {
        this.f2396d = i2;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        p pVar;
        Object objK;
        switch (this.f2396d) {
            case 0:
                return ScreenHarvest.flush$lambda$13((z) obj);
            case 1:
                String str = (String) obj;
                i.e(str, "it");
                return Boolean.valueOf(!E1.i.o0(str));
            case 2:
                String str2 = (String) obj;
                i.e(str2, "it");
                return Boolean.valueOf(!E1.i.o0(str2));
            case 3:
                String str3 = (String) obj;
                i.e(str3, "it");
                return str3.length() > 420 ? E1.i.z0(str3, 420).concat("…") : str3;
            case 4:
                int iIntValue = ((Integer) obj).intValue();
                Context context = AbstractC0135i.f2636j;
                l lVar = l.f3281a;
                if (context != null && (pVar = AbstractC0135i.f2633g) != null && AbstractC0135i.f) {
                    int iS = p004b0.c.s(((p004b0.c.s(iIntValue, 0, 100) * AbstractC0135i.f2635i) / 100) + AbstractC0135i.f2634h, 0, 99);
                    Integer num = pVar.f2679i;
                    if (num == null || num.intValue() != iS) {
                        p pVarA = p.a(pVar, null, null, null, null, null, null, null, Integer.valueOf(iS), null, null, null, null, null, null, null, null, false, System.currentTimeMillis(), null, null, null, 3931903);
                        AbstractC0135i.f2633g = pVarA;
                        try {
                            AbstractC0135i.d(context, pVarA, true);
                            objK = lVar;
                        } catch (Throwable th) {
                            objK = p000a.a.k(th);
                        }
                        if (!(objK instanceof h)) {
                            AbstractC0135i.f2631d = System.currentTimeMillis();
                            AbstractC0135i.e(context);
                        }
                        Throwable thA = p025j1.i.a(objK);
                        if (thA != null) {
                            boolean z2 = I.f2592a;
                            AbstractC0026n.n("repost|fail|", thA.getMessage(), "LIVE-06");
                        }
                    }
                }
                return lVar;
            case 5:
                e eVar = (e) obj;
                i.e(eVar, "it");
                A a2 = A.f2542a;
                return A.k((String) ((d) eVar.a()).get(1));
            case 6:
                e eVar2 = (e) obj;
                i.e(eVar2, "it");
                A a3 = A.f2542a;
                return A.i((String) ((d) eVar2.a()).get(1));
            case 7:
                Context context2 = (Context) obj;
                i.e(context2, "c");
                return new FrameLayout(context2);
            default:
                Context context3 = (Context) obj;
                i.e(context3, "c");
                return new FrameLayout(context3);
        }
    }
}
