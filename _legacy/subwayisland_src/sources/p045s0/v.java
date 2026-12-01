package p045s0;

import D0.a;
import D0.g;
import D0.h;
import F1.C0068o;
import I1.i;
import L.b;
import U.c;
import V.AbstractC0106m;
import V.H;
import V.q;
import com.subwayisland.XposedInit;
import java.util.ArrayList;
import java.util.List;
import p028k1.m;
import p028k1.t;
import p055x0.l;
import v1.e;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class v extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4820e;
    public static final v f = new v(2, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final v f4800g = new v(2, 1);

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final v f4801h = new v(2, 2);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public static final v f4802i = new v(2, 3);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public static final v f4803j = new v(2, 4);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final v f4804k = new v(2, 5);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public static final v f4805l = new v(2, 6);

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public static final v f4806m = new v(2, 7);

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public static final v f4807n = new v(2, 8);

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final v f4808o = new v(2, 9);

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final v f4809p = new v(2, 10);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final v f4810q = new v(2, 11);

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final v f4811r = new v(2, 12);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final v f4812s = new v(2, 13);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public static final v f4813t = new v(2, 14);

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public static final v f4814u = new v(2, 15);

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public static final v f4815v = new v(2, 16);

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final v f4816w = new v(2, 17);

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public static final v f4817x = new v(2, 18);

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final v f4818y = new v(2, 19);

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final v f4819z = new v(2, 20);

    /* JADX INFO: renamed from: A, reason: collision with root package name */
    public static final v f4799A = new v(2, 21);

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ v(int i2, int i3) {
        super(i2);
        this.f4820e = i3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        EnumC0327g enumC0327g;
        int i2 = 0;
        switch (this.f4820e) {
            case 0:
                b bVar = (b) obj;
                C0325e c0325e = (C0325e) obj2;
                String str = c0325e.f4747a;
                i iVar = y.f4845a;
                List listA = c0325e.a();
                i iVar2 = y.f4845a;
                Object objA = y.a(listA, iVar2, bVar);
                Object obj3 = c0325e.f4749c;
                if (obj3 == null) {
                    obj3 = t.f3712d;
                }
                return m.W(str, objA, y.a(obj3, iVar2, bVar), y.a(c0325e.f4750d, iVar2, bVar));
            case 1:
                b bVar2 = (b) obj;
                List list = (List) obj2;
                ArrayList arrayList = new ArrayList(list.size());
                int size = list.size();
                while (i2 < size) {
                    arrayList.add(y.a((C0324d) list.get(i2), y.f4846b, bVar2));
                    i2++;
                }
                return arrayList;
            case 2:
                b bVar3 = (b) obj;
                C0324d c0324d = (C0324d) obj2;
                Object obj4 = c0324d.f4743a;
                if (obj4 instanceof r) {
                    enumC0327g = EnumC0327g.f4752d;
                } else if (obj4 instanceof z) {
                    enumC0327g = EnumC0327g.f4753e;
                } else if (obj4 instanceof H) {
                    enumC0327g = EnumC0327g.f;
                } else if (obj4 instanceof G) {
                    enumC0327g = EnumC0327g.f4754g;
                } else if (obj4 instanceof i) {
                    enumC0327g = EnumC0327g.f4755h;
                } else {
                    enumC0327g = obj4 instanceof C0328h ? EnumC0327g.f4756i : EnumC0327g.f4757j;
                }
                int iOrdinal = enumC0327g.ordinal();
                Object objA2 = c0324d.f4743a;
                switch (iOrdinal) {
                    case 0:
                        w1.i.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.ParagraphStyle");
                        objA2 = y.a((r) objA2, y.f4850g, bVar3);
                        break;
                    case 1:
                        w1.i.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.SpanStyle");
                        objA2 = y.a((z) objA2, y.f4851h, bVar3);
                        break;
                    case 2:
                        w1.i.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.VerbatimTtsAnnotation");
                        objA2 = y.a((H) objA2, y.f4847c, bVar3);
                        break;
                    case 3:
                        w1.i.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.UrlAnnotation");
                        objA2 = y.a((G) objA2, y.f4848d, bVar3);
                        break;
                    case 4:
                        w1.i.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Url");
                        objA2 = y.a((i) objA2, y.f4849e, bVar3);
                        break;
                    case 5:
                        w1.i.c(objA2, "null cannot be cast to non-null type androidx.compose.ui.text.LinkAnnotation.Clickable");
                        objA2 = y.a((C0328h) objA2, y.f, bVar3);
                        break;
                    case 6:
                        i iVar3 = y.f4845a;
                        break;
                    default:
                        throw new C0068o();
                }
                return m.W(enumC0327g, objA2, Integer.valueOf(c0324d.f4744b), Integer.valueOf(c0324d.f4745c), c0324d.f4746d);
            case 3:
                return Float.valueOf(((a) obj2).f651a);
            case 4:
                C0328h c0328h = (C0328h) obj2;
                return m.W(c0328h.f4759a, y.a(c0328h.f4760b, y.f4852i, (b) obj));
            case 5:
                long j2 = ((q) obj2).f1776a;
                return j2 == 16 ? Boolean.FALSE : Integer.valueOf(AbstractC0106m.z(j2));
            case 6:
                return Integer.valueOf(((l) obj2).f5373d);
            case 7:
                i iVar4 = (i) obj2;
                return m.W(iVar4.f4761a, y.a(iVar4.f4762b, y.f4852i, (b) obj));
            case XposedInit.$stable /* 8 */:
                b bVar4 = (b) obj;
                List list2 = ((p059z0.b) obj2).f5701d;
                ArrayList arrayList2 = new ArrayList(list2.size());
                int size2 = list2.size();
                while (i2 < size2) {
                    arrayList2.add(y.a((p059z0.a) list2.get(i2), y.f4863t, bVar4));
                    i2++;
                }
                return arrayList2;
            case 9:
                return ((p059z0.a) obj2).f5700a.toLanguageTag();
            case 10:
                long j3 = ((c) obj2).f1681a;
                if (c.b(j3, 9205357640488583168L)) {
                    return Boolean.FALSE;
                }
                Float fValueOf = Float.valueOf(c.d(j3));
                i iVar5 = y.f4845a;
                return m.W(fValueOf, Float.valueOf(c.e(j3)));
            case 11:
                b bVar5 = (b) obj;
                r rVar = (r) obj2;
                g gVar = new g(rVar.f4788a);
                i iVar6 = y.f4845a;
                D0.i iVar7 = new D0.i(rVar.f4789b);
                Object objA3 = y.a(new E0.l(rVar.f4790c), y.f4860q, bVar5);
                D0.m mVar = D0.m.f672c;
                return m.W(gVar, iVar7, objA3, y.a(rVar.f4791d, y.f4855l, bVar5));
            case 12:
                b bVar6 = (b) obj;
                H h2 = (H) obj2;
                return m.W(y.a(new q(h2.f1722a), y.f4859p, bVar6), y.a(new c(h2.f1723b), y.f4861r, bVar6), Float.valueOf(h2.f1724c));
            case 13:
                b bVar7 = (b) obj;
                z zVar = (z) obj2;
                q qVar = new q(zVar.f4864a.a());
                x xVar = y.f4859p;
                Object objA4 = y.a(qVar, xVar, bVar7);
                E0.l lVar = new E0.l(zVar.f4865b);
                x xVar2 = y.f4860q;
                Object objA5 = y.a(lVar, xVar2, bVar7);
                l lVar2 = l.f5369e;
                Object objA6 = y.a(zVar.f4866c, y.f4856m, bVar7);
                Object objA7 = y.a(new E0.l(zVar.f4870h), xVar2, bVar7);
                Object objA8 = y.a(zVar.f4871i, y.f4857n, bVar7);
                Object objA9 = y.a(zVar.f4872j, y.f4854k, bVar7);
                p059z0.b bVar8 = p059z0.b.f;
                Object objA10 = y.a(zVar.f4873k, y.f4862s, bVar7);
                Object objA11 = y.a(new q(zVar.f4874l), xVar, bVar7);
                Object objA12 = y.a(zVar.f4875m, y.f4853j, bVar7);
                H h3 = H.f1721d;
                return m.W(objA4, objA5, objA6, zVar.f4867d, zVar.f4868e, -1, zVar.f4869g, objA7, objA8, objA9, objA10, objA11, objA12, y.a(zVar.f4876n, y.f4858o, bVar7));
            case 14:
                return Integer.valueOf(((h) obj2).f666a);
            case 15:
                D0.l lVar3 = (D0.l) obj2;
                return m.W(Float.valueOf(lVar3.f670a), Float.valueOf(lVar3.f671b));
            case 16:
                b bVar9 = (b) obj;
                D0.m mVar2 = (D0.m) obj2;
                E0.l lVar4 = new E0.l(mVar2.f673a);
                x xVar3 = y.f4860q;
                return m.W(y.a(lVar4, xVar3, bVar9), y.a(new E0.l(mVar2.f674b), xVar3, bVar9));
            case 17:
                b bVar10 = (b) obj;
                D d2 = (D) obj2;
                z zVar2 = d2.f4717a;
                i iVar8 = y.f4851h;
                return m.W(y.a(zVar2, iVar8, bVar10), y.a(d2.f4718b, iVar8, bVar10), y.a(d2.f4719c, iVar8, bVar10), y.a(d2.f4720d, iVar8, bVar10));
            case 18:
                long j4 = ((E) obj2).f4723a;
                int i3 = E.f4722c;
                Integer numValueOf = Integer.valueOf((int) (j4 >> 32));
                i iVar9 = y.f4845a;
                return m.W(numValueOf, Integer.valueOf((int) (j4 & 4294967295L)));
            case 19:
                long j5 = ((E0.l) obj2).f737a;
                if (E0.l.a(j5, E0.l.f736c)) {
                    return Boolean.FALSE;
                }
                Float fValueOf2 = Float.valueOf(E0.l.c(j5));
                i iVar10 = y.f4845a;
                return m.W(fValueOf2, new E0.m(E0.l.b(j5)));
            case 20:
                String str2 = ((G) obj2).f4728a;
                i iVar11 = y.f4845a;
                return str2;
            default:
                String str3 = ((H) obj2).f4729a;
                i iVar12 = y.f4845a;
                return str3;
        }
    }
}
