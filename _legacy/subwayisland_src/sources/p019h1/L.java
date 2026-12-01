package p019h1;

import C.AbstractC0026n;
import C.C0006d;
import C.InterfaceC0038t0;
import C.Y0;
import C.r;
import O.l;
import O.o;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p042r.AbstractC0313b;
import p042r.AbstractC0320i;
import p042r.q;
import p042r.s;
import p042r.t;
import p042r.y;
import p045s0.F;
import p048u.d;
import p048u.e;
import p058z.AbstractC0360b;
import p058z.AbstractC0369k;
import p058z.C0367i;
import p058z.G;
import p058z.M;
import p058z.v;
import v1.a;
import v1.f;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class L implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f2811d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f2812e;

    public L(a aVar, boolean z2) {
        this.f2811d = z2;
        this.f2812e = aVar;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Y0 y1;
        boolean z2;
        long j2;
        long j3;
        r rVar = (r) obj2;
        int iIntValue = ((Number) obj3).intValue();
        i.e((t) obj, "$this$MiuixCard");
        if ((iIntValue & 17) == 16 && rVar.y()) {
            rVar.L();
        } else {
            l lVar = l.f1545a;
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
            C0006d.L(rVar, sVarA, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i2))) {
                AbstractC0026n.k(i2, rVar, i2, c0169d);
            }
            C0006d.L(rVar, oVarD, C0170e.f3193c);
            boolean z3 = this.f2811d;
            String str = z3 ? "通知使用权：已开启\n地图的导航卡会直接送到模块，模块据此自己发行程通知。" : "通知使用权：未开启\n开启后模块可以直接读取地图的导航卡，不再依赖 Hook 能否抓到那条通知——这是最稳的一条通道。";
            F f = ((p058z.L) rVar.k(M.f5581a)).f5577l;
            Y0 y2 = AbstractC0369k.f5664a;
            G.b(str, null, ((C0367i) rVar.k(y2)).f5644s, 0L, null, null, null, 0L, null, null, p000a.a.w(19), 0, false, 0, 0, null, f, rVar, 0, 6, 64506);
            AbstractC0313b.a(rVar, c.b(lVar, 14));
            d dVarA = e.a(12);
            y yVar = AbstractC0360b.f5586a;
            if (z3) {
                rVar.Q(-2117161098);
                y1 = y2;
                j2 = ((C0367i) rVar.k(y1)).f5643r;
                z2 = false;
                rVar.q(false);
            } else {
                y1 = y2;
                z2 = false;
                rVar.Q(-2117068067);
                j2 = ((C0367i) rVar.k(y1)).f5627a;
                rVar.q(false);
            }
            if (z3) {
                rVar.Q(-2116938053);
                j3 = ((C0367i) rVar.k(y1)).f5642q;
                rVar.q(z2);
            } else {
                rVar.Q(-2116849765);
                j3 = ((C0367i) rVar.k(y1)).f5628b;
                rVar.q(z2);
            }
            v.a(this.f2812e, c.b(c.f2112a, 42), false, dVarA, AbstractC0360b.a(j2, j3, rVar, 12), null, null, null, K.f.b(165939114, new K(z3), rVar), rVar, 805306416, 484);
            rVar.q(true);
        }
        return p025j1.l.f3281a;
    }
}
