package p019h1;

import C.AbstractC0026n;
import C.C0006d;
import C.C0046x0;
import C.InterfaceC0038t0;
import C.Y0;
import C.r;
import O.l;
import O.o;
import V.AbstractC0106m;
import V.q;
import androidx.compose.foundation.layout.b;
import java.util.List;
import java.util.Map;
import p004b0.c;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p025j1.f;
import p028k1.m;
import p028k1.w;
import p042r.AbstractC0313b;
import p042r.AbstractC0320i;
import p042r.C;
import p042r.D;
import p042r.s;
import p042r.t;
import p045s0.F;
import p058z.AbstractC0369k;
import p058z.C0367i;
import p058z.G;
import p058z.L;
import p058z.M;
import v1.a;
import v1.e;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class T {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final List f2826a = c.L(new U());

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Map f2827b = w.I(new f("enabled", Boolean.TRUE));

    public static final void a(boolean z2, a aVar, r rVar, int i2) {
        int i3;
        rVar.R(2067009619);
        if ((i2 & 6) == 0) {
            i3 = (rVar.g(z2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            h(K.f.b(2010096080, new L(aVar, z2), rVar), rVar, 6);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new I(z2, aVar, i2, 0);
        }
    }

    public static final void b(String str, r rVar, int i2) {
        int i3;
        rVar.R(-1453760724);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            h(K.f.b(67019599, new N(0, str), rVar), rVar, 6);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new F(i2, 0, str);
        }
    }

    public static final void c(int i2, r rVar) {
        rVar.R(-866252942);
        if (i2 == 0 && rVar.y()) {
            rVar.L();
        } else {
            float f = 8;
            G.b("注入、直读、自建岛、出行频道与展开卡已按推荐组合固定开启；关掉其中任何一个都只会让岛变差，所以不再提供单独开关。", b.f(l.f1545a, f, 10, f, 0.0f, 8), q.b(0.8f, ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5644s), 0L, null, null, null, 0L, null, null, p000a.a.w(18), 0, false, 0, 0, null, ((L) rVar.k(M.f5581a)).f5577l, rVar, 6, 6, 64504);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new G(i2, 2);
        }
    }

    public static final void d(int i2, r rVar) {
        int i3;
        rVar.R(1665051474);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f("0.10.1") ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            G.b("v0.10.1 · MIT License · 仅用于个人学习，请勿用于商业用途", b.f(l.f1545a, 8, 28, 0.0f, 0.0f, 12), q.b(0.7f, ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5644s), 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar.k(M.f5581a)).f5577l, rVar, 48, 0, 65528);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new G(i2, 1);
        }
    }

    public static final void e(int i2, r rVar) {
        int i3;
        rVar.R(-482257376);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f("0.10.1") ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            O.f fVar = O.b.f1532o;
            l lVar = l.f1545a;
            D dA = C.a(AbstractC0320i.f4629a, fVar, rVar, 48);
            int i4 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD = O.a.d(rVar, lVar);
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, dA, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i4))) {
                AbstractC0026n.k(i4, rVar, i4, c0169d);
            }
            C0006d.L(rVar, oVarD, C0170e.f3193c);
            Y0 y1 = M.f5581a;
            F f = ((L) rVar.k(y1)).f5570d;
            Y0 y2 = AbstractC0369k.f5664a;
            G.b("地铁岛", null, ((C0367i) rVar.k(y2)).f5640o, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, f, rVar, 6, 0, 65530);
            AbstractC0313b.a(rVar, androidx.compose.foundation.layout.c.h(8));
            G.b("v0.10.1", b.f(lVar, 0.0f, 0.0f, 0.0f, 5, 7), ((C0367i) rVar.k(y2)).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar.k(y1)).f5580o, rVar, 48, 0, 65528);
            rVar.q(true);
            G.b("把地铁与公交导航送上澎湃超级岛", b.f(lVar, 0.0f, 4, 0.0f, 0.0f, 13), ((C0367i) rVar.k(y2)).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar.k(y1)).f5577l, rVar, 54, 0, 65528);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new G(i2, 3);
        }
    }

    public static final void f(a aVar, a aVar2, r rVar, int i2) {
        int i3;
        rVar.R(-381617532);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar2) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            h(K.f.b(-1919105215, new O(aVar, aVar2, 0), rVar), rVar, 6);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new J(aVar, aVar2, i2, 0);
        }
    }

    public static final void g(final String str, final String str2, final V v2, final Map map, final e eVar, final a aVar, final a aVar2, final a aVar3, final a aVar4, final a aVar5, final boolean z2, final a aVar6, final a aVar7, boolean z3, r rVar, final int i2, final int i3) {
        int i4;
        int i5;
        a aVar8;
        Object obj;
        boolean z4;
        i.e(str, "env");
        i.e(str2, "status");
        i.e(map, "flags");
        i.e(eVar, "onToggle");
        i.e(aVar, "onRefreshStatus");
        i.e(aVar2, "onSelfTest");
        i.e(aVar3, "onSelfTestBus");
        i.e(aVar4, "onEndSelfTest");
        i.e(aVar5, "onOpenLog");
        i.e(aVar7, "onCopyEnv");
        rVar.R(-654724328);
        if ((i2 & 6) == 0) {
            i4 = (rVar.f("0.10.1") ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.f(str) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar.f(str2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i4 |= rVar.f(v2) ? 2048 : 1024;
        }
        if ((i2 & 24576) == 0) {
            i4 |= rVar.h(map) ? 16384 : 8192;
        }
        if ((196608 & i2) == 0) {
            i4 |= rVar.h(eVar) ? 131072 : 65536;
        }
        if ((1572864 & i2) == 0) {
            i4 |= rVar.h(aVar) ? 1048576 : 524288;
        }
        if ((12582912 & i2) == 0) {
            i4 |= rVar.h(aVar2) ? 8388608 : 4194304;
        }
        if ((100663296 & i2) == 0) {
            i4 |= rVar.h(aVar3) ? 67108864 : 33554432;
        }
        if ((805306368 & i2) == 0) {
            i4 |= rVar.h(aVar4) ? 536870912 : 268435456;
        }
        if ((i3 & 6) == 0) {
            i5 = i3 | (rVar.h(aVar5) ? 4 : 2);
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= rVar.g(z2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            aVar8 = aVar6;
            i5 |= rVar.h(aVar8) ? 256 : 128;
        } else {
            aVar8 = aVar6;
        }
        if ((i3 & 3072) == 0) {
            obj = aVar7;
            i5 |= rVar.h(obj) ? 2048 : 1024;
        } else {
            obj = aVar7;
        }
        if ((i4 & 306783379) == 306783378 && (i5 & 1171) == 1170 && rVar.y()) {
            rVar.L();
            z4 = z3;
        } else {
            o oVarF = b.f(b.d(p032m1.b.l(androidx.compose.foundation.a.b(androidx.compose.foundation.layout.c.f2113b, ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5639n, AbstractC0106m.f1767a), p032m1.b.k(rVar)), 18, 0.0f, 2), 0.0f, 28, 0.0f, 40, 5);
            s sVarA = p042r.q.a(AbstractC0320i.f4630b, rVar, 0);
            int i6 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD = O.a.d(rVar, oVarF);
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, sVarA, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i6))) {
                AbstractC0026n.k(i6, rVar, i6, c0169d);
            }
            C0006d.L(rVar, oVarD, C0170e.f3193c);
            int i7 = i4 & 14;
            e(i7, rVar);
            AbstractC0142g.d(null, rVar, 0);
            i("运行状态", rVar, 6);
            int i8 = i4 >> 12;
            l(str2, v2, aVar, rVar, ((i4 >> 6) & 126) | (i8 & 896));
            i("自测出岛", rVar, 6);
            j(aVar2, aVar3, aVar4, rVar, (i4 >> 21) & 1022);
            i("数据通道", rVar, 6);
            a(z2, aVar8, rVar, (i5 >> 3) & 126);
            i("日志与反馈", rVar, 6);
            f(aVar5, aVar7, rVar, (i5 & 14) | ((i5 >> 6) & 112));
            i("模块", rVar, 6);
            k(map, eVar, rVar, i8 & 126);
            c(0, rVar);
            i("环境", rVar, 6);
            b(str, rVar, (i4 >> 3) & 14);
            i("使用步骤", rVar, 6);
            m(0, rVar);
            d(i7, rVar);
            rVar.q(true);
            z4 = false;
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            final boolean z5 = z4;
            c0046x0S.f578d = new e() { // from class: h1.E
                @Override // v1.e
                public final Object g(Object obj2, Object obj3) {
                    ((Integer) obj3).getClass();
                    int iO = C0006d.O(i2 | 1);
                    int iO2 = C0006d.O(i3);
                    V v3 = v2;
                    a aVar9 = aVar7;
                    boolean z6 = z5;
                    T.g(str, str2, v3, map, eVar, aVar, aVar2, aVar3, aVar4, aVar5, z2, aVar6, aVar9, z6, (r) obj2, iO, iO2);
                    return p025j1.l.f3281a;
                }
            };
        }
    }

    public static final void h(K.a aVar, r rVar, int i2) {
        int i3;
        rVar.R(593158896);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            o oVarB = androidx.compose.foundation.a.b(w.r(androidx.compose.foundation.layout.c.f2112a, p048u.e.a(20)), ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5641p, AbstractC0106m.f1767a);
            int i4 = (i3 << 9) & 7168;
            s sVarA = p042r.q.a(AbstractC0320i.f4630b, rVar, 0);
            int i5 = rVar.f507N;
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
            C0006d.L(rVar, sVarA, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i5))) {
                AbstractC0026n.k(i5, rVar, i5, c0169d);
            }
            C0006d.L(rVar, oVarD, C0170e.f3193c);
            aVar.f(t.f4660a, rVar, Integer.valueOf(((i4 >> 6) & 112) | 6));
            rVar.q(true);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0152q(i2, 1, aVar);
        }
    }

    public static final void i(String str, r rVar, int i2) {
        int i3;
        rVar.R(1539227130);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            float f = 8;
            G.b(str, b.f(l.f1545a, f, 24, 0.0f, f, 4), ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar.k(M.f5581a)).f5580o, rVar, (i3 & 14) | 48, 0, 65528);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new F(i2, 1, str);
        }
    }

    public static final void j(a aVar, a aVar2, a aVar3, r rVar, int i2) {
        int i3;
        rVar.R(1736831974);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(aVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(aVar2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(aVar3) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.y()) {
            rVar.L();
        } else {
            h(K.f.b(-414616183, new P(aVar3, aVar, aVar2), rVar), rVar, 6);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new H(aVar, aVar2, aVar3, i2);
        }
    }

    public static final void k(Map map, e eVar, r rVar, int i2) {
        int i3;
        rVar.R(6060613);
        if ((i2 & 6) == 0) {
            i3 = (rVar.h(map) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(eVar) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            h(K.f.b(-182083096, new O(map, eVar, 1), rVar), rVar, 6);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new J(map, eVar, i2, 1);
        }
    }

    public static final void l(String str, V v2, a aVar, r rVar, int i2) {
        int i3;
        rVar.R(1791411485);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(str) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.f(v2) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(aVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.y()) {
            rVar.L();
        } else {
            h(K.f.b(-561226150, new P(v2, aVar, str), rVar), rVar, 6);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new H(str, v2, aVar, i2);
        }
    }

    public static final void m(int i2, r rVar) {
        rVar.R(-1126526399);
        if (i2 == 0 && rVar.y()) {
            rVar.L();
        } else {
            h(K.f.b(1119182820, new N(1, m.Y("先用「自测地铁 / 公交」确认模块本身可用", "LSPosed 启用模块（总开关），作用域勾 com.android.systemui", "地图 App 按需勾选：百度 / 高德 / 腾讯", "强制停止「系统界面」，或直接重启手机", "打开地图，开始一次地铁或公交路线导航")), rVar), rVar, 6);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new G(i2, 0);
        }
    }
}
