package p045s0;

import D0.a;
import D0.g;
import D0.h;
import D0.m;
import E0.l;
import F1.C0068o;
import V.AbstractC0106m;
import V.H;
import V.q;
import android.util.Log;
import com.subwayisland.XposedInit;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import p033n.AbstractC0274s;
import p055x0.k;
import p055x0.r;
import p059z0.b;
import v1.c;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class w extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4842e;
    public static final w f = new w(1, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final w f4822g = new w(1, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final w f4823h = new w(1, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final w f4824i = new w(1, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final w f4825j = new w(1, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final w f4826k = new w(1, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final w f4827l = new w(1, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final w f4828m = new w(1, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final w f4829n = new w(1, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final w f4830o = new w(1, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final w f4831p = new w(1, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final w f4832q = new w(1, 11);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final w f4833r = new w(1, 12);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final w f4834s = new w(1, 13);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final w f4835t = new w(1, 14);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final w f4836u = new w(1, 15);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final w f4837v = new w(1, 16);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final w f4838w = new w(1, 17);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final w f4839x = new w(1, 18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final w f4840y = new w(1, 19);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final w f4841z = new w(1, 20);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final w f4821A = new w(1, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ w(int i2, int i3) {
        super(i2);
        this.f4842e = i3;
    }

    /* JADX WARN: Type inference failed for: r10v5, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r11v3, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r3v31, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r3v39, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r3v62, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r4v40, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r5v24, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r5v31, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r6v13, types: [v1.c, w1.j] */
    @Override // v1.c
    public final Object j(Object obj) {
        int i2 = 0;
        List list = null;
        zVar = null;
        z zVar = null;
        lVar = null;
        l lVar = null;
        h = null;
        H h2 = null;
        mVar = null;
        m mVar = null;
        d = null;
        D d2 = null;
        d = null;
        D d3 = null;
        c0328h = null;
        C0328h c0328h = null;
        iVar = null;
        i iVar = null;
        g = null;
        G g2 = null;
        h = null;
        H h3 = null;
        zVar = null;
        z zVar2 = null;
        rVar = null;
        r rVar = null;
        list = null;
        switch (this.f4842e) {
            case 0:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list2 = (List) obj;
                Object obj2 = list2.get(1);
                I1.i iVar2 = y.f4845a;
                Boolean bool = Boolean.FALSE;
                List list3 = (i.a(obj2, bool) || obj2 == null) ? null : (List) ((c) iVar2.f).j(obj2);
                Object obj3 = list2.get(2);
                List list4 = (i.a(obj3, bool) || obj3 == null) ? null : (List) ((c) iVar2.f).j(obj3);
                Object obj4 = list2.get(0);
                String str = obj4 != null ? (String) obj4 : null;
                i.b(str);
                if (list3 == null || list3.isEmpty()) {
                    list3 = null;
                }
                if (list4 == null || list4.isEmpty()) {
                    list4 = null;
                }
                Object obj5 = list2.get(3);
                if (!i.a(obj5, bool) && obj5 != null) {
                    list = (List) ((c) iVar2.f).j(obj5);
                }
                return new C0325e(str, list3, list4, list);
            case 1:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list5 = (List) obj;
                ArrayList arrayList = new ArrayList(list5.size());
                int size = list5.size();
                while (i2 < size) {
                    Object obj6 = list5.get(i2);
                    C0324d c0324d = (i.a(obj6, Boolean.FALSE) || obj6 == null) ? null : (C0324d) ((c) y.f4846b.f).j(obj6);
                    i.b(c0324d);
                    arrayList.add(c0324d);
                    i2++;
                }
                return arrayList;
            case 2:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list6 = (List) obj;
                Object obj7 = list6.get(0);
                EnumC0327g enumC0327g = obj7 != null ? (EnumC0327g) obj7 : null;
                i.b(enumC0327g);
                Object obj8 = list6.get(2);
                Integer num = obj8 != null ? (Integer) obj8 : null;
                i.b(num);
                int iIntValue = num.intValue();
                Object obj9 = list6.get(3);
                Integer num2 = obj9 != null ? (Integer) obj9 : null;
                i.b(num2);
                int iIntValue2 = num2.intValue();
                Object obj10 = list6.get(4);
                String str2 = obj10 != null ? (String) obj10 : null;
                i.b(str2);
                switch (enumC0327g.ordinal()) {
                    case 0:
                        Object obj11 = list6.get(1);
                        I1.i iVar3 = y.f4850g;
                        if (!i.a(obj11, Boolean.FALSE) && obj11 != null) {
                            rVar = (r) ((c) iVar3.f).j(obj11);
                        }
                        i.b(rVar);
                        return new C0324d(rVar, iIntValue, iIntValue2, str2);
                    case 1:
                        Object obj12 = list6.get(1);
                        I1.i iVar4 = y.f4851h;
                        if (!i.a(obj12, Boolean.FALSE) && obj12 != null) {
                            zVar2 = (z) ((c) iVar4.f).j(obj12);
                        }
                        i.b(zVar2);
                        return new C0324d(zVar2, iIntValue, iIntValue2, str2);
                    case 2:
                        Object obj13 = list6.get(1);
                        I1.i iVar5 = y.f4847c;
                        if (!i.a(obj13, Boolean.FALSE) && obj13 != null) {
                            h3 = (H) ((c) iVar5.f).j(obj13);
                        }
                        i.b(h3);
                        return new C0324d(h3, iIntValue, iIntValue2, str2);
                    case 3:
                        Object obj14 = list6.get(1);
                        I1.i iVar6 = y.f4848d;
                        if (!i.a(obj14, Boolean.FALSE) && obj14 != null) {
                            g2 = (G) ((c) iVar6.f).j(obj14);
                        }
                        i.b(g2);
                        return new C0324d(g2, iIntValue, iIntValue2, str2);
                    case 4:
                        Object obj15 = list6.get(1);
                        I1.i iVar7 = y.f4849e;
                        if (!i.a(obj15, Boolean.FALSE) && obj15 != null) {
                            iVar = (i) ((c) iVar7.f).j(obj15);
                        }
                        i.b(iVar);
                        return new C0324d(iVar, iIntValue, iIntValue2, str2);
                    case 5:
                        Object obj16 = list6.get(1);
                        I1.i iVar8 = y.f;
                        if (!i.a(obj16, Boolean.FALSE) && obj16 != null) {
                            c0328h = (C0328h) ((c) iVar8.f).j(obj16);
                        }
                        i.b(c0328h);
                        return new C0324d(c0328h, iIntValue, iIntValue2, str2);
                    case 6:
                        Object obj17 = list6.get(1);
                        String str3 = obj17 != null ? (String) obj17 : null;
                        i.b(str3);
                        return new C0324d(str3, iIntValue, iIntValue2, str2);
                    default:
                        throw new C0068o();
                }
            case 3:
                i.c(obj, "null cannot be cast to non-null type kotlin.Float");
                return new a(((Float) obj).floatValue());
            case 4:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list7 = (List) obj;
                Object obj18 = list7.get(0);
                String str4 = obj18 != null ? (String) obj18 : null;
                i.b(str4);
                Object obj19 = list7.get(1);
                I1.i iVar9 = y.f4852i;
                if (!i.a(obj19, Boolean.FALSE) && obj19 != null) {
                    d3 = (D) ((c) iVar9.f).j(obj19);
                }
                return new C0328h(str4, d3);
            case 5:
                if (i.a(obj, Boolean.FALSE)) {
                    return new q(q.f1774g);
                }
                i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                return new q(AbstractC0106m.b(((Integer) obj).intValue()));
            case 6:
                i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                return new p055x0.l(((Integer) obj).intValue());
            case 7:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list8 = (List) obj;
                Object obj20 = list8.get(0);
                String str5 = obj20 != null ? (String) obj20 : null;
                i.b(str5);
                Object obj21 = list8.get(1);
                I1.i iVar10 = y.f4852i;
                if (!i.a(obj21, Boolean.FALSE) && obj21 != null) {
                    d2 = (D) ((c) iVar10.f).j(obj21);
                }
                return new i(str5, d2);
            case XposedInit.$stable /* 8 */:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list9 = (List) obj;
                ArrayList arrayList2 = new ArrayList(list9.size());
                int size2 = list9.size();
                while (i2 < size2) {
                    Object obj22 = list9.get(i2);
                    p059z0.a aVar = (i.a(obj22, Boolean.FALSE) || obj22 == null) ? null : (p059z0.a) ((c) y.f4863t.f).j(obj22);
                    i.b(aVar);
                    arrayList2.add(aVar);
                    i2++;
                }
                return new b(arrayList2);
            case 9:
                i.c(obj, "null cannot be cast to non-null type kotlin.String");
                String str6 = (String) obj;
                p059z0.c.f5703a.getClass();
                Locale localeForLanguageTag = Locale.forLanguageTag(str6);
                if (i.a(localeForLanguageTag.toLanguageTag(), "und")) {
                    Log.e("Locale", "The language tag " + str6 + " is not well-formed. Locale is resolved to Undetermined. Note that underscore '_' is not a valid subtag delimiter and must be replaced with '-'.");
                }
                return new p059z0.a(localeForLanguageTag);
            case 10:
                if (i.a(obj, Boolean.FALSE)) {
                    return new U.c(9205357640488583168L);
                }
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list10 = (List) obj;
                Object obj23 = list10.get(0);
                Float f2 = obj23 != null ? (Float) obj23 : null;
                i.b(f2);
                float fFloatValue = f2.floatValue();
                Object obj24 = list10.get(1);
                Float f3 = obj24 != null ? (Float) obj24 : null;
                i.b(f3);
                return new U.c(p000a.a.b(fFloatValue, f3.floatValue()));
            case 11:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list11 = (List) obj;
                Object obj25 = list11.get(0);
                g gVar = obj25 != null ? (g) obj25 : null;
                i.b(gVar);
                Object obj26 = list11.get(1);
                D0.i iVar11 = obj26 != null ? (D0.i) obj26 : null;
                i.b(iVar11);
                Object obj27 = list11.get(2);
                E0.m[] mVarArr = l.f735b;
                x xVar = y.f4860q;
                Boolean bool2 = Boolean.FALSE;
                l lVar2 = ((i.a(obj27, bool2) && xVar == null) || obj27 == null) ? null : (l) xVar.f4844e.j(obj27);
                i.b(lVar2);
                Object obj28 = list11.get(3);
                m mVar2 = m.f672c;
                I1.i iVar12 = y.f4855l;
                if (!i.a(obj28, bool2) && obj28 != null) {
                    mVar = (m) ((c) iVar12.f).j(obj28);
                }
                return new r(gVar.f663a, iVar11.f667a, lVar2.f737a, mVar, null, null, 0, Integer.MIN_VALUE, null);
            case 12:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list12 = (List) obj;
                Object obj29 = list12.get(0);
                int i3 = q.f1775h;
                x xVar2 = y.f4859p;
                Boolean bool3 = Boolean.FALSE;
                q qVar = ((i.a(obj29, bool3) && xVar2 == null) || obj29 == null) ? null : (q) xVar2.f4844e.j(obj29);
                i.b(qVar);
                Object obj30 = list12.get(1);
                x xVar3 = y.f4861r;
                U.c cVar = ((i.a(obj30, bool3) && xVar3 == null) || obj30 == null) ? null : (U.c) xVar3.f4844e.j(obj30);
                i.b(cVar);
                Object obj31 = list12.get(2);
                Float f4 = obj31 != null ? (Float) obj31 : null;
                i.b(f4);
                return new H(qVar.f1776a, cVar.f1681a, f4.floatValue());
            case 13:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list13 = (List) obj;
                Object obj32 = list13.get(0);
                int i4 = q.f1775h;
                x xVar4 = y.f4859p;
                Boolean bool4 = Boolean.FALSE;
                q qVar2 = ((i.a(obj32, bool4) && xVar4 == null) || obj32 == null) ? null : (q) xVar4.f4844e.j(obj32);
                i.b(qVar2);
                Object obj33 = list13.get(1);
                E0.m[] mVarArr2 = l.f735b;
                x xVar5 = y.f4860q;
                l lVar3 = ((i.a(obj33, bool4) && xVar5 == null) || obj33 == null) ? null : (l) xVar5.f4844e.j(obj33);
                i.b(lVar3);
                Object obj34 = list13.get(2);
                p055x0.l lVar4 = p055x0.l.f5369e;
                p055x0.l lVar5 = (i.a(obj34, bool4) || obj34 == null) ? null : (p055x0.l) ((c) y.f4856m.f).j(obj34);
                Object obj35 = list13.get(3);
                p055x0.j jVar = obj35 != null ? (p055x0.j) obj35 : null;
                Object obj36 = list13.get(4);
                k kVar = obj36 != null ? (k) obj36 : null;
                Object obj37 = list13.get(6);
                String str7 = obj37 != null ? (String) obj37 : null;
                Object obj38 = list13.get(7);
                l lVar6 = ((i.a(obj38, bool4) && xVar5 == null) || obj38 == null) ? null : (l) xVar5.f4844e.j(obj38);
                i.b(lVar6);
                Object obj39 = list13.get(8);
                a aVar2 = (i.a(obj39, bool4) || obj39 == null) ? null : (a) ((c) y.f4857n.f).j(obj39);
                Object obj40 = list13.get(9);
                D0.l lVar7 = (i.a(obj40, bool4) || obj40 == null) ? null : (D0.l) ((c) y.f4854k.f).j(obj40);
                Object obj41 = list13.get(10);
                b bVar = b.f;
                b bVar2 = (i.a(obj41, bool4) || obj41 == null) ? null : (b) ((c) y.f4862s.f).j(obj41);
                Object obj42 = list13.get(11);
                q qVar3 = ((i.a(obj42, bool4) && xVar4 == null) || obj42 == null) ? null : (q) xVar4.f4844e.j(obj42);
                i.b(qVar3);
                Object obj43 = list13.get(12);
                h hVar = (i.a(obj43, bool4) || obj43 == null) ? null : (h) ((c) y.f4853j.f).j(obj43);
                Object obj44 = list13.get(13);
                H h4 = H.f1721d;
                I1.i iVar13 = y.f4858o;
                if (!i.a(obj44, bool4) && obj44 != null) {
                    h2 = (H) ((c) iVar13.f).j(obj44);
                }
                return new z(qVar2.f1776a, lVar3.f737a, lVar5, jVar, kVar, (r) null, str7, lVar6.f737a, aVar2, lVar7, bVar2, qVar3.f1776a, hVar, h2, 49184);
            case 14:
                i.c(obj, "null cannot be cast to non-null type kotlin.Int");
                return new h(((Integer) obj).intValue());
            case 15:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Float>");
                List list14 = (List) obj;
                return new D0.l(((Number) list14.get(0)).floatValue(), ((Number) list14.get(1)).floatValue());
            case 16:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list15 = (List) obj;
                Object obj45 = list15.get(0);
                E0.m[] mVarArr3 = l.f735b;
                x xVar6 = y.f4860q;
                Boolean bool5 = Boolean.FALSE;
                l lVar8 = ((i.a(obj45, bool5) && xVar6 == null) || obj45 == null) ? null : (l) xVar6.f4844e.j(obj45);
                i.b(lVar8);
                Object obj46 = list15.get(1);
                if ((!i.a(obj46, bool5) || xVar6 != null) && obj46 != null) {
                    lVar = (l) xVar6.f4844e.j(obj46);
                }
                i.b(lVar);
                return new m(lVar8.f737a, lVar.f737a);
            case 17:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
                List list16 = (List) obj;
                Object obj47 = list16.get(0);
                I1.i iVar14 = y.f4851h;
                Boolean bool6 = Boolean.FALSE;
                z zVar3 = (i.a(obj47, bool6) || obj47 == null) ? null : (z) ((c) iVar14.f).j(obj47);
                Object obj48 = list16.get(1);
                z zVar4 = (i.a(obj48, bool6) || obj48 == null) ? null : (z) ((c) iVar14.f).j(obj48);
                Object obj49 = list16.get(2);
                z zVar5 = (i.a(obj49, bool6) || obj49 == null) ? null : (z) ((c) iVar14.f).j(obj49);
                Object obj50 = list16.get(3);
                if (!i.a(obj50, bool6) && obj50 != null) {
                    zVar = (z) ((c) iVar14.f).j(obj50);
                }
                return new D(zVar3, zVar4, zVar5, zVar);
            case 18:
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list17 = (List) obj;
                Object obj51 = list17.get(0);
                Integer num3 = obj51 != null ? (Integer) obj51 : null;
                i.b(num3);
                int iIntValue3 = num3.intValue();
                Object obj52 = list17.get(1);
                Integer num4 = obj52 != null ? (Integer) obj52 : null;
                i.b(num4);
                return new E(AbstractC0274s.b(iIntValue3, num4.intValue()));
            case 19:
                if (i.a(obj, Boolean.FALSE)) {
                    return new l(l.f736c);
                }
                i.c(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                List list18 = (List) obj;
                Object obj53 = list18.get(0);
                Float f5 = obj53 != null ? (Float) obj53 : null;
                i.b(f5);
                float fFloatValue2 = f5.floatValue();
                Object obj54 = list18.get(1);
                E0.m mVar3 = obj54 != null ? (E0.m) obj54 : null;
                i.b(mVar3);
                return new l(p000a.a.G(fFloatValue2, mVar3.f738a));
            case 20:
                String str8 = obj != null ? (String) obj : null;
                i.b(str8);
                return new G(str8);
            default:
                String str9 = obj != null ? (String) obj : null;
                i.b(str9);
                return new H(str9);
        }
    }
}
