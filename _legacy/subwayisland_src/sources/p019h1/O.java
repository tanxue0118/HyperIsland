package p019h1;

import B.g;
import C.AbstractC0026n;
import C.C0006d;
import C.C0024m;
import C.InterfaceC0038t0;
import C.Y0;
import C.r;
import O.a;
import O.o;
import V.AbstractC0106m;
import androidx.compose.foundation.layout.FillElement;
import androidx.compose.foundation.layout.b;
import java.util.Iterator;
import java.util.Map;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p025j1.c;
import p025j1.l;
import p028k1.m;
import p042r.AbstractC0313b;
import p042r.AbstractC0320i;
import p042r.C;
import p042r.D;
import p042r.E;
import p042r.q;
import p042r.s;
import p042r.t;
import p042r.y;
import p045s0.F;
import p048u.d;
import p058z.AbstractC0360b;
import p058z.AbstractC0369k;
import p058z.C0367i;
import p058z.G;
import p058z.L;
import p058z.M;
import p058z.v;
import v1.e;
import v1.f;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class O implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2817d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2818e;
    public final /* synthetic */ c f;

    public /* synthetic */ O(Object obj, c cVar, int i2) {
        this.f2817d = i2;
        this.f2818e = obj;
        this.f = cVar;
    }

    /* JADX WARN: Code duplicated, block: B:41:0x0165  */
    /* JADX WARN: Code duplicated, block: B:42:0x0169  */
    /* JADX WARN: Code duplicated, block: B:47:0x0184  */
    /* JADX WARN: Code duplicated, block: B:52:0x023e  */
    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        e eVar;
        int i2;
        final e eVar2;
        boolean zF;
        Object objH;
        l lVar = l.f3281a;
        c cVar = this.f;
        Object obj4 = this.f2818e;
        boolean z2 = false;
        int i3 = 16;
        switch (this.f2817d) {
            case 0:
                r rVar = (r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                i.e((t) obj, "$this$MiuixCard");
                if ((iIntValue & 17) == 16 && rVar.y()) {
                    rVar.L();
                } else {
                    O.l lVar2 = O.l.f1545a;
                    o oVarB = b.b(16);
                    s sVarA = q.a(AbstractC0320i.f4630b, rVar, 0);
                    int i4 = rVar.f507N;
                    InterfaceC0038t0 interfaceC0038t0M = rVar.m();
                    o oVarD = a.d(rVar, oVarB);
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
                    if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i4))) {
                        AbstractC0026n.k(i4, rVar, i4, c0169d3);
                    }
                    C0169d c0169d4 = C0170e.f3193c;
                    C0006d.L(rVar, oVarD, c0169d4);
                    F f = ((L) rVar.k(M.f5581a)).f5577l;
                    Y0 y1 = AbstractC0369k.f5664a;
                    G.b("日志页会自动带上环境、运行状态与系统日志，复制后整段发即可。", null, ((C0367i) rVar.k(y1)).f5644s, 0L, null, null, null, 0L, null, null, p000a.a.w(19), 0, false, 0, 0, null, f, rVar, 6, 6, 64506);
                    AbstractC0313b.a(rVar, androidx.compose.foundation.layout.c.b(lVar2, 14));
                    D dA = C.a(AbstractC0320i.f4629a, O.b.f1530m, rVar, 0);
                    int i5 = rVar.f507N;
                    InterfaceC0038t0 interfaceC0038t0M2 = rVar.m();
                    o oVarD2 = a.d(rVar, lVar2);
                    rVar.S();
                    if (rVar.f506M) {
                        rVar.l(c0175j);
                    } else {
                        rVar.b0();
                    }
                    C0006d.L(rVar, dA, c0169d);
                    C0006d.L(rVar, interfaceC0038t0M2, c0169d2);
                    if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i5))) {
                        AbstractC0026n.k(i5, rVar, i5, c0169d3);
                    }
                    C0006d.L(rVar, oVarD2, c0169d4);
                    float f2 = 12;
                    float f3 = 42;
                    v.a((v1.a) obj4, androidx.compose.foundation.layout.c.b(lVar2, f3), false, p048u.e.a(f2), null, null, null, null, AbstractC0141f.f2847d, rVar, 805306416, 500);
                    AbstractC0313b.a(rVar, androidx.compose.foundation.layout.c.h(10));
                    d dVarA = p048u.e.a(f2);
                    y yVar = AbstractC0360b.f5586a;
                    v.a((v1.a) cVar, androidx.compose.foundation.layout.c.b(lVar2, f3), false, dVarA, AbstractC0360b.a(((C0367i) rVar.k(y1)).f5643r, ((C0367i) rVar.k(y1)).f5642q, rVar, 12), null, null, null, AbstractC0141f.f2848e, rVar, 805306416, 484);
                    rVar.q(true);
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
                    Iterator it = T.f2826a.iterator();
                    int i6 = 0;
                    while (it.hasNext()) {
                        Object next = it.next();
                        int i7 = i6 + 1;
                        if (i6 < 0) {
                            m.a0();
                            throw null;
                        }
                        final U u2 = (U) next;
                        rVar2.Q(1301449455);
                        O.l lVar3 = O.l.f1545a;
                        if (i6 > 0) {
                            v.b(b.f(lVar3, i3, 0.0f, 0.0f, 0.0f, 14), (float) 0.7d, ((C0367i) rVar2.k(AbstractC0369k.f5664a)).f5617B, rVar2, 54, 0);
                        }
                        rVar2.q(z2);
                        u2.getClass();
                        Boolean bool = (Boolean) ((Map) obj4).get("enabled");
                        final boolean zBooleanValue = bool != null ? bool.booleanValue() : z2;
                        FillElement fillElement = androidx.compose.foundation.layout.c.f2112a;
                        rVar2.Q(-824667730);
                        final e eVar3 = (e) cVar;
                        boolean zF2 = rVar2.f(eVar3) | rVar2.f(u2) | rVar2.g(zBooleanValue);
                        Object objH2 = rVar2.H();
                        Object obj5 = C0024m.f475a;
                        if (zF2 || objH2 == obj5) {
                            objH2 = new v1.a() { // from class: h1.Q
                                @Override // v1.a
                                public final Object d() {
                                    u2.getClass();
                                    eVar3.g("enabled", Boolean.valueOf(!zBooleanValue));
                                    return l.f3281a;
                                }
                            };
                            rVar2.Y(objH2);
                        }
                        rVar2.q(z2);
                        float f4 = 12;
                        o oVarC = b.c(androidx.compose.foundation.a.d(fillElement, z2, 0, (v1.a) objH2, 7), i3, f4);
                        D dA2 = C.a(AbstractC0320i.f4629a, O.b.f1531n, rVar2, 48);
                        int i8 = rVar2.f507N;
                        InterfaceC0038t0 interfaceC0038t0M3 = rVar2.m();
                        o oVarD3 = a.d(rVar2, oVarC);
                        InterfaceC0171f.f3196c.getClass();
                        C0175j c0175j2 = C0170e.f3192b;
                        rVar2.S();
                        if (rVar2.f506M) {
                            rVar2.l(c0175j2);
                        } else {
                            rVar2.b0();
                        }
                        C0169d c0169d5 = C0170e.f3195e;
                        C0006d.L(rVar2, dA2, c0169d5);
                        C0169d c0169d6 = C0170e.f3194d;
                        C0006d.L(rVar2, interfaceC0038t0M3, c0169d6);
                        C0169d c0169d7 = C0170e.f;
                        Iterator it2 = it;
                        if (rVar2.f506M) {
                            eVar = eVar3;
                        } else {
                            eVar = eVar3;
                            if (!i.a(rVar2.H(), Integer.valueOf(i8))) {
                            }
                            C0169d c0169d8 = C0170e.f3193c;
                            C0006d.L(rVar2, oVarD3, c0169d8);
                            o oVarA = E.a();
                            s sVarA2 = q.a(AbstractC0320i.f4630b, rVar2, 0);
                            i2 = rVar2.f507N;
                            InterfaceC0038t0 interfaceC0038t0M4 = rVar2.m();
                            o oVarD4 = a.d(rVar2, oVarA);
                            rVar2.S();
                            if (rVar2.f506M) {
                                rVar2.l(c0175j2);
                            } else {
                                rVar2.b0();
                            }
                            C0006d.L(rVar2, sVarA2, c0169d5);
                            C0006d.L(rVar2, interfaceC0038t0M4, c0169d6);
                            if (rVar2.f506M || !i.a(rVar2.H(), Integer.valueOf(i2))) {
                                AbstractC0026n.k(i2, rVar2, i2, c0169d7);
                            }
                            C0006d.L(rVar2, oVarD4, c0169d8);
                            Y0 y2 = M.f5581a;
                            F f5 = ((L) rVar2.k(y2)).f5573h;
                            Y0 y3 = AbstractC0369k.f5664a;
                            eVar2 = eVar;
                            G.b("启用模块", null, ((C0367i) rVar2.k(y3)).f5642q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, f5, rVar2, 0, 0, 65530);
                            AbstractC0313b.a(rVar2, androidx.compose.foundation.layout.c.b(lVar3, 2));
                            G.b("总开关，改动后需重启作用域进程", null, ((C0367i) rVar2.k(y3)).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar2.k(y2)).f5577l, rVar2, 0, 0, 65530);
                            rVar2.q(true);
                            AbstractC0313b.a(rVar2, androidx.compose.foundation.layout.c.h(f4));
                            rVar2.Q(-503673401);
                            zF = rVar2.f(eVar2) | rVar2.f(u2);
                            objH = rVar2.H();
                            if (zF || objH == obj5) {
                                objH = new v1.c() { // from class: h1.S
                                    @Override // v1.c
                                    public final Object j(Object obj6) {
                                        Boolean bool2 = (Boolean) obj6;
                                        bool2.booleanValue();
                                        u2.getClass();
                                        eVar2.g("enabled", bool2);
                                        return l.f3281a;
                                    }
                                };
                                rVar2.Y(objH);
                            }
                            rVar2.q(false);
                            long j2 = V.q.f1771c;
                            long j3 = ((C0367i) rVar2.k(y3)).f5627a;
                            long j4 = V.q.f;
                            long j5 = ((C0367i) rVar2.k(y3)).f5643r;
                            float f6 = g.f163a;
                            androidx.compose.material3.a.a(zBooleanValue, (v1.c) objH, null, null, false, new p058z.D(j2, j3, j4, AbstractC0369k.b(11, rVar2), j2, j5, j4, AbstractC0369k.b(39, rVar2), AbstractC0106m.j(V.q.b(1.0f, AbstractC0369k.b(35, rVar2)), ((C0367i) rVar2.k(y3)).f5641p), AbstractC0106m.j(V.q.b(0.12f, AbstractC0369k.b(18, rVar2)), ((C0367i) rVar2.k(y3)).f5641p), j4, AbstractC0106m.j(V.q.b(0.38f, AbstractC0369k.b(18, rVar2)), ((C0367i) rVar2.k(y3)).f5641p), AbstractC0106m.j(V.q.b(0.38f, AbstractC0369k.b(18, rVar2)), ((C0367i) rVar2.k(y3)).f5641p), AbstractC0106m.j(V.q.b(0.12f, AbstractC0369k.b(39, rVar2)), ((C0367i) rVar2.k(y3)).f5641p), AbstractC0106m.j(V.q.b(0.12f, AbstractC0369k.b(18, rVar2)), ((C0367i) rVar2.k(y3)).f5641p), AbstractC0106m.j(V.q.b(0.38f, AbstractC0369k.b(39, rVar2)), ((C0367i) rVar2.k(y3)).f5641p)), null, rVar2, 0);
                            rVar2.q(true);
                            it = it2;
                            lVar = lVar;
                            rVar2 = rVar2;
                            cVar = cVar;
                            obj4 = obj4;
                            i6 = i7;
                            z2 = false;
                            i3 = 16;
                        }
                        AbstractC0026n.k(i8, rVar2, i8, c0169d7);
                        C0169d c0169d9 = C0170e.f3193c;
                        C0006d.L(rVar2, oVarD3, c0169d9);
                        o oVarA2 = E.a();
                        s sVarA3 = q.a(AbstractC0320i.f4630b, rVar2, 0);
                        i2 = rVar2.f507N;
                        InterfaceC0038t0 interfaceC0038t0M5 = rVar2.m();
                        o oVarD5 = a.d(rVar2, oVarA2);
                        rVar2.S();
                        if (rVar2.f506M) {
                            rVar2.l(c0175j2);
                        } else {
                            rVar2.b0();
                        }
                        C0006d.L(rVar2, sVarA3, c0169d5);
                        C0006d.L(rVar2, interfaceC0038t0M5, c0169d6);
                        if (rVar2.f506M) {
                            AbstractC0026n.k(i2, rVar2, i2, c0169d7);
                        } else {
                            AbstractC0026n.k(i2, rVar2, i2, c0169d7);
                        }
                        C0006d.L(rVar2, oVarD5, c0169d9);
                        Y0 y4 = M.f5581a;
                        F f7 = ((L) rVar2.k(y4)).f5573h;
                        Y0 y5 = AbstractC0369k.f5664a;
                        eVar2 = eVar;
                        G.b("启用模块", null, ((C0367i) rVar2.k(y5)).f5642q, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, f7, rVar2, 0, 0, 65530);
                        AbstractC0313b.a(rVar2, androidx.compose.foundation.layout.c.b(lVar3, 2));
                        G.b("总开关，改动后需重启作用域进程", null, ((C0367i) rVar2.k(y5)).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar2.k(y4)).f5577l, rVar2, 0, 0, 65530);
                        rVar2.q(true);
                        AbstractC0313b.a(rVar2, androidx.compose.foundation.layout.c.h(f4));
                        rVar2.Q(-503673401);
                        zF = rVar2.f(eVar2) | rVar2.f(u2);
                        objH = rVar2.H();
                        if (zF) {
                            objH = new v1.c() { // from class: h1.S
                                @Override // v1.c
                                public final Object j(Object obj6) {
                                    Boolean bool2 = (Boolean) obj6;
                                    bool2.booleanValue();
                                    u2.getClass();
                                    eVar2.g("enabled", bool2);
                                    return l.f3281a;
                                }
                            };
                            rVar2.Y(objH);
                        } else {
                            objH = new v1.c() { // from class: h1.S
                                @Override // v1.c
                                public final Object j(Object obj6) {
                                    Boolean bool2 = (Boolean) obj6;
                                    bool2.booleanValue();
                                    u2.getClass();
                                    eVar2.g("enabled", bool2);
                                    return l.f3281a;
                                }
                            };
                            rVar2.Y(objH);
                        }
                        rVar2.q(false);
                        long j6 = V.q.f1771c;
                        long j7 = ((C0367i) rVar2.k(y5)).f5627a;
                        long j8 = V.q.f;
                        long j9 = ((C0367i) rVar2.k(y5)).f5643r;
                        float f8 = g.f163a;
                        androidx.compose.material3.a.a(zBooleanValue, (v1.c) objH, null, null, false, new p058z.D(j6, j7, j8, AbstractC0369k.b(11, rVar2), j6, j9, j8, AbstractC0369k.b(39, rVar2), AbstractC0106m.j(V.q.b(1.0f, AbstractC0369k.b(35, rVar2)), ((C0367i) rVar2.k(y5)).f5641p), AbstractC0106m.j(V.q.b(0.12f, AbstractC0369k.b(18, rVar2)), ((C0367i) rVar2.k(y5)).f5641p), j8, AbstractC0106m.j(V.q.b(0.38f, AbstractC0369k.b(18, rVar2)), ((C0367i) rVar2.k(y5)).f5641p), AbstractC0106m.j(V.q.b(0.38f, AbstractC0369k.b(18, rVar2)), ((C0367i) rVar2.k(y5)).f5641p), AbstractC0106m.j(V.q.b(0.12f, AbstractC0369k.b(39, rVar2)), ((C0367i) rVar2.k(y5)).f5641p), AbstractC0106m.j(V.q.b(0.12f, AbstractC0369k.b(18, rVar2)), ((C0367i) rVar2.k(y5)).f5641p), AbstractC0106m.j(V.q.b(0.38f, AbstractC0369k.b(39, rVar2)), ((C0367i) rVar2.k(y5)).f5641p)), null, rVar2, 0);
                        rVar2.q(true);
                        it = it2;
                        lVar = lVar;
                        rVar2 = rVar2;
                        cVar = cVar;
                        obj4 = obj4;
                        i6 = i7;
                        z2 = false;
                        i3 = 16;
                    }
                }
                return lVar;
        }
    }
}
