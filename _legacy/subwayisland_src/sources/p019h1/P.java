package p019h1;

import C.AbstractC0026n;
import C.C0006d;
import C.C0024m;
import C.InterfaceC0038t0;
import C.Y0;
import C.r;
import F1.C0068o;
import O.o;
import V.AbstractC0106m;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p025j1.l;
import p028k1.w;
import p042r.AbstractC0313b;
import p042r.AbstractC0320i;
import p042r.C;
import p042r.D;
import p042r.E;
import p042r.m;
import p042r.q;
import p042r.s;
import p042r.t;
import p042r.y;
import p045s0.F;
import p048u.d;
import p048u.e;
import p054x.Y;
import p058z.AbstractC0360b;
import p058z.AbstractC0369k;
import p058z.C0367i;
import p058z.G;
import p058z.L;
import p058z.M;
import p058z.v;
import v1.a;
import v1.f;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class P implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2819d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f2820e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f2821g;

    public P(V v2, a aVar, String str) {
        this.f = v2;
        this.f2820e = aVar;
        this.f2821g = str;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        long j2;
        String str;
        l lVar = l.f3281a;
        Object obj4 = this.f2821g;
        Object obj5 = this.f;
        O.l lVar2 = O.l.f1545a;
        switch (this.f2819d) {
            case 0:
                r rVar = (r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                i.e((t) obj, "$this$MiuixCard");
                if ((iIntValue & 17) == 16 && rVar.y()) {
                    rVar.L();
                } else {
                    o oVarB = b.b(16);
                    s sVarA = q.a(AbstractC0320i.f4630b, rVar, 0);
                    int i2 = rVar.f507N;
                    InterfaceC0038t0 interfaceC0038t0M = rVar.m();
                    o oVarD = O.a.d(rVar, oVarB);
                    InterfaceC0171f.f3196c.getClass();
                    C0175j c0175j = C0170e.f3192b;
                    rVar.S();
                    if (rVar.f506M) {
                        rVar.l(c0175j);
                    } else {
                        rVar.b0();
                    }
                    C0169d c0169d = C0170e.f3195e;
                    C0006d.L(rVar, sVarA, c0169d);
                    C0169d c0169d2 = C0170e.f3194d;
                    C0006d.L(rVar, interfaceC0038t0M, c0169d2);
                    C0169d c0169d3 = C0170e.f;
                    if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i2))) {
                        AbstractC0026n.k(i2, rVar, i2, c0169d3);
                    }
                    C0169d c0169d4 = C0170e.f3193c;
                    C0006d.L(rVar, oVarD, c0169d4);
                    F f = ((L) rVar.k(M.f5581a)).f5577l;
                    Y0 y1 = AbstractC0369k.f5664a;
                    G.b("不需要地图 App。点一下会发一条模拟导航，系统界面把它变成岛。地铁样例带换乘，公交样例带全程进度——两种形态都能单独验证。", null, ((C0367i) rVar.k(y1)).f5644s, 0L, null, null, null, 0L, null, null, p000a.a.w(19), 0, false, 0, 0, null, f, rVar, 6, 6, 64506);
                    AbstractC0313b.a(rVar, c.b(lVar2, 14));
                    D dA = C.a(AbstractC0320i.f4629a, O.b.f1530m, rVar, 0);
                    int i3 = rVar.f507N;
                    InterfaceC0038t0 interfaceC0038t0M2 = rVar.m();
                    o oVarD2 = O.a.d(rVar, lVar2);
                    rVar.S();
                    if (rVar.f506M) {
                        rVar.l(c0175j);
                    } else {
                        rVar.b0();
                    }
                    C0006d.L(rVar, dA, c0169d);
                    C0006d.L(rVar, interfaceC0038t0M2, c0169d2);
                    if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i3))) {
                        AbstractC0026n.k(i3, rVar, i3, c0169d3);
                    }
                    C0006d.L(rVar, oVarD2, c0169d4);
                    float f2 = 12;
                    d dVarA = e.a(f2);
                    y yVar = AbstractC0360b.f5586a;
                    float f3 = 42;
                    v.a((a) obj5, c.b(E.a(), f3), false, dVarA, AbstractC0360b.a(((C0367i) rVar.k(y1)).f5627a, 0L, rVar, 14), null, null, null, AbstractC0141f.f2844a, rVar, 805306368, 484);
                    float f4 = 10;
                    AbstractC0313b.a(rVar, c.h(f4));
                    v.a((a) obj4, c.b(E.a(), f3), false, e.a(f2), AbstractC0360b.a(((C0367i) rVar.k(y1)).f5627a, 0L, rVar, 14), null, null, null, AbstractC0141f.f2845b, rVar, 805306368, 484);
                    rVar.q(true);
                    AbstractC0313b.a(rVar, c.b(lVar2, f4));
                    v.a(this.f2820e, c.b(c.f2112a, f3), false, e.a(f2), AbstractC0360b.a(((C0367i) rVar.k(y1)).f5643r, ((C0367i) rVar.k(y1)).f5642q, rVar, 12), null, null, null, AbstractC0141f.f2846c, rVar, 805306416, 484);
                    rVar.q(true);
                }
                return lVar;
            default:
                r rVar2 = (r) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                i.e((t) obj, "$this$MiuixCard");
                if ((iIntValue2 & 17) == 16 && rVar2.y()) {
                    rVar2.L();
                } else {
                    o oVarB2 = b.b(16);
                    s sVarA2 = q.a(AbstractC0320i.f4630b, rVar2, 0);
                    int i4 = rVar2.f507N;
                    InterfaceC0038t0 interfaceC0038t0M3 = rVar2.m();
                    o oVarD3 = O.a.d(rVar2, oVarB2);
                    InterfaceC0171f.f3196c.getClass();
                    C0175j c0175j2 = C0170e.f3192b;
                    rVar2.S();
                    if (rVar2.f506M) {
                        rVar2.l(c0175j2);
                    } else {
                        rVar2.b0();
                    }
                    C0169d c0169d5 = C0170e.f3195e;
                    C0006d.L(rVar2, sVarA2, c0169d5);
                    C0169d c0169d6 = C0170e.f3194d;
                    C0006d.L(rVar2, interfaceC0038t0M3, c0169d6);
                    C0169d c0169d7 = C0170e.f;
                    if (rVar2.f506M || !i.a(rVar2.H(), Integer.valueOf(i4))) {
                        AbstractC0026n.k(i4, rVar2, i4, c0169d7);
                    }
                    C0169d c0169d8 = C0170e.f3193c;
                    C0006d.L(rVar2, oVarD3, c0169d8);
                    D dA2 = C.a(AbstractC0320i.f4629a, O.b.f1531n, rVar2, 48);
                    int i5 = rVar2.f507N;
                    InterfaceC0038t0 interfaceC0038t0M4 = rVar2.m();
                    o oVarD4 = O.a.d(rVar2, lVar2);
                    rVar2.S();
                    if (rVar2.f506M) {
                        rVar2.l(c0175j2);
                    } else {
                        rVar2.b0();
                    }
                    C0006d.L(rVar2, dA2, c0169d5);
                    C0006d.L(rVar2, interfaceC0038t0M4, c0169d6);
                    if (rVar2.f506M || !i.a(rVar2.H(), Integer.valueOf(i5))) {
                        AbstractC0026n.k(i5, rVar2, i5, c0169d7);
                    }
                    C0006d.L(rVar2, oVarD4, c0169d8);
                    rVar2.Q(1810985735);
                    V v2 = (V) obj5;
                    if (v2 == V.f2828d) {
                        j2 = p022i1.a.f2914c;
                    } else if (v2 == V.f2829e) {
                        j2 = p022i1.a.f2915d;
                    } else {
                        if (v2 != V.f) {
                            throw new C0068o();
                        }
                        j2 = ((C0367i) rVar2.k(AbstractC0369k.f5664a)).f5644s;
                    }
                    rVar2.q(false);
                    float f5 = 8;
                    m.a(androidx.compose.foundation.a.b(w.r(c.e(f5), e.f4948a), j2, AbstractC0106m.f1767a), rVar2, 0);
                    AbstractC0313b.a(rVar2, c.h(f5));
                    int iOrdinal = v2.ordinal();
                    if (iOrdinal == 0) {
                        str = "链路正常";
                    } else if (iOrdinal == 1) {
                        str = "已加载，但有落差";
                    } else {
                        if (iOrdinal != 2) {
                            throw new C0068o();
                        }
                        str = "尚未收到回报";
                    }
                    String str2 = str;
                    Y0 y2 = M.f5581a;
                    F f6 = ((L) rVar2.k(y2)).f5574i;
                    Y0 y3 = AbstractC0369k.f5664a;
                    G.b(str2, null, ((C0367i) rVar2.k(y3)).f5642q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, f6, rVar2, 0, 0, 65530);
                    AbstractC0313b.a(rVar2, E.a());
                    F f7 = ((L) rVar2.k(y2)).f5577l;
                    long j3 = ((C0367i) rVar2.k(y3)).f5627a;
                    o oVarR = w.r(lVar2, e.a(f5));
                    rVar2.Q(1811024171);
                    a aVar = this.f2820e;
                    boolean zF = rVar2.f(aVar);
                    Object objH = rVar2.H();
                    if (zF || objH == C0024m.f475a) {
                        objH = new r(aVar, 1);
                        rVar2.Y(objH);
                    }
                    rVar2.q(false);
                    o oVarD5 = androidx.compose.foundation.a.d(oVarR, false, null, (a) objH, 7);
                    float f8 = 10;
                    G.b("刷新", b.c(oVarD5, f8, 4), j3, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, f7, rVar2, 6, 0, 65528);
                    rVar2.q(true);
                    AbstractC0313b.a(rVar2, c.b(lVar2, f8));
                    Y.b(null, K.f.b(-2032819615, new M((String) obj4, 1), rVar2), rVar2, 48);
                    rVar2.q(true);
                }
                return lVar;
        }
    }

    public P(a aVar, a aVar2, a aVar3) {
        this.f2820e = aVar;
        this.f = aVar2;
        this.f2821g = aVar3;
    }
}
