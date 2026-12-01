package p019h1;

import C.AbstractC0026n;
import C.C0006d;
import C.InterfaceC0038t0;
import C.r;
import K.f;
import O.l;
import O.o;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import p000a.a;
import p018h0.n;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p042r.AbstractC0313b;
import p042r.AbstractC0320i;
import p042r.m;
import p042r.q;
import p042r.s;
import p054x.Y;
import p058z.AbstractC0369k;
import p058z.C0367i;
import p058z.G;
import p058z.L;
import p058z.M;
import v1.e;
import w1.i;

/* JADX INFO: renamed from: h1.t, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0154t implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2883d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ C0155u f2884e;

    public /* synthetic */ C0154t(C0155u c0155u, int i2) {
        this.f2883d = i2;
        this.f2884e = c0155u;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        switch (this.f2883d) {
            case 0:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
                    rVar.L();
                } else {
                    G.b(this.f2884e.f2887c, null, ((C0367i) rVar.k(AbstractC0369k.f5664a)).f5642q, 0L, null, null, null, 0L, null, null, a.w(19), 0, false, 0, 0, null, ((L) rVar.k(M.f5581a)).f5577l, rVar, 0, 6, 64506);
                }
                break;
            case 1:
                r rVar2 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.y()) {
                    rVar2.L();
                } else {
                    l lVar = l.f1545a;
                    o oVarB = b.b(15);
                    s sVarA = q.a(AbstractC0320i.f4630b, rVar2, 0);
                    int i2 = rVar2.f507N;
                    InterfaceC0038t0 interfaceC0038t0M = rVar2.m();
                    o oVarD = O.a.d(rVar2, oVarB);
                    InterfaceC0171f.f3196c.getClass();
                    C0175j c0175j = C0170e.f3192b;
                    rVar2.S();
                    if (rVar2.f506M) {
                        rVar2.l(c0175j);
                    } else {
                        rVar2.b0();
                    }
                    C0006d.L(rVar2, sVarA, C0170e.f3195e);
                    C0006d.L(rVar2, interfaceC0038t0M, C0170e.f3194d);
                    C0169d c0169d = C0170e.f;
                    if (rVar2.f506M || !i.a(rVar2.H(), Integer.valueOf(i2))) {
                        AbstractC0026n.k(i2, rVar2, i2, c0169d);
                    }
                    C0006d.L(rVar2, oVarD, C0170e.f3193c);
                    G.b("运行状态", null, ((C0367i) rVar2.k(AbstractC0369k.f5664a)).f5644s, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, ((L) rVar2.k(M.f5581a)).f5580o, rVar2, 6, 0, 65530);
                    AbstractC0313b.a(rVar2, c.b(lVar, 8));
                    Y.b(null, f.b(-1550036239, new C0154t(this.f2884e, 0), rVar2), rVar2, 48);
                    rVar2.q(true);
                }
                break;
            case 2:
                r rVar3 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.y()) {
                    rVar3.L();
                } else {
                    C0155u c0155u = this.f2884e;
                    String str = c0155u.f2888d;
                    if (E1.i.o0(str)) {
                        str = c0155u.f2885a ? "" : "没有读到系统日志。上面的「运行状态」仍然有效，点「复制反馈」会把它和本机日志一起带出去。";
                    }
                    G.b(str, null, ((C0367i) rVar3.k(AbstractC0369k.f5664a)).f5642q, a.w(11), null, null, p055x0.r.f5380c, 0L, null, null, a.w(16), 0, false, 0, 0, null, null, rVar3, 3072, 6, 129970);
                }
                break;
            default:
                r rVar4 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar4.y()) {
                    rVar4.L();
                } else {
                    o oVarB2 = b.b(14);
                    n nVarE = m.e(O.b.f1522d, false);
                    int i3 = rVar4.f507N;
                    InterfaceC0038t0 interfaceC0038t0M2 = rVar4.m();
                    o oVarD2 = O.a.d(rVar4, oVarB2);
                    InterfaceC0171f.f3196c.getClass();
                    C0175j c0175j2 = C0170e.f3192b;
                    rVar4.S();
                    if (rVar4.f506M) {
                        rVar4.l(c0175j2);
                    } else {
                        rVar4.b0();
                    }
                    C0006d.L(rVar4, nVarE, C0170e.f3195e);
                    C0006d.L(rVar4, interfaceC0038t0M2, C0170e.f3194d);
                    C0169d c0169d2 = C0170e.f;
                    if (rVar4.f506M || !i.a(rVar4.H(), Integer.valueOf(i3))) {
                        AbstractC0026n.k(i3, rVar4, i3, c0169d2);
                    }
                    C0006d.L(rVar4, oVarD2, C0170e.f3193c);
                    Y.b(null, f.b(-74556186, new C0154t(this.f2884e, 2), rVar4), rVar4, 48);
                    rVar4.q(true);
                }
                break;
        }
        return p025j1.l.f3281a;
    }
}
