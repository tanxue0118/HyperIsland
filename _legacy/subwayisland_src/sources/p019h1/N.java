package p019h1;

import C.AbstractC0026n;
import C.AbstractC0040u0;
import C.C0006d;
import C.InterfaceC0038t0;
import C.r;
import D0.g;
import O.a;
import O.o;
import V.AbstractC0106m;
import androidx.compose.foundation.layout.b;
import androidx.compose.foundation.layout.c;
import java.util.List;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.InterfaceC0171f;
import p025j1.l;
import p028k1.m;
import p028k1.w;
import p042r.AbstractC0313b;
import p042r.AbstractC0320i;
import p042r.C;
import p042r.C0312a;
import p042r.C0316e;
import p042r.D;
import p042r.q;
import p042r.s;
import p042r.t;
import p045s0.F;
import p048u.e;
import p054x.Y;
import p058z.AbstractC0369k;
import p058z.C0367i;
import p058z.G;
import p058z.L;
import p058z.M;
import v1.f;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class N implements f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2815d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Object f2816e;

    public /* synthetic */ N(int i2, Object obj) {
        this.f2815d = i2;
        this.f2816e = obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        l lVar = l.f3281a;
        boolean z2 = true;
        int i2 = 0;
        Object obj4 = this.f2816e;
        switch (this.f2815d) {
            case 0:
                r rVar = (r) obj2;
                int iIntValue = ((Number) obj3).intValue();
                i.e((t) obj, "$this$MiuixCard");
                if ((iIntValue & 17) == 16 && rVar.y()) {
                    rVar.L();
                } else {
                    Y.b(null, K.f.b(-1614198926, new M((String) obj4, 0), rVar), rVar, 48);
                }
                return lVar;
            default:
                r rVar2 = (r) obj2;
                int iIntValue2 = ((Number) obj3).intValue();
                i.e((t) obj, "$this$MiuixCard");
                if ((iIntValue2 & 17) == 16 && rVar2.y()) {
                    rVar2.L();
                } else {
                    o oVarB = b.b(16);
                    C0312a c0312a = AbstractC0320i.f4629a;
                    float f = 10;
                    s sVarA = q.a(new C0316e(f), rVar2, 6);
                    int i3 = rVar2.f507N;
                    InterfaceC0038t0 interfaceC0038t0M = rVar2.m();
                    o oVarD = a.d(rVar2, oVarB);
                    InterfaceC0171f.f3196c.getClass();
                    v1.a aVar = C0170e.f3192b;
                    rVar2.S();
                    if (rVar2.f506M) {
                        rVar2.l(aVar);
                    } else {
                        rVar2.b0();
                    }
                    C0006d.L(rVar2, sVarA, C0170e.f3195e);
                    C0006d.L(rVar2, interfaceC0038t0M, C0170e.f3194d);
                    C0169d c0169d = C0170e.f;
                    if (rVar2.f506M || !i.a(rVar2.H(), Integer.valueOf(i3))) {
                        AbstractC0026n.k(i3, rVar2, i3, c0169d);
                    }
                    C0006d.L(rVar2, oVarD, C0170e.f3193c);
                    rVar2.Q(68016664);
                    int i4 = 0;
                    for (Object obj5 : (List) obj4) {
                        int i5 = i4 + 1;
                        if (i4 < 0) {
                            m.a0();
                            throw null;
                        }
                        String str = (String) obj5;
                        O.l lVar2 = O.l.f1545a;
                        D dA = C.a(AbstractC0320i.f4629a, O.b.f1530m, rVar2, i2);
                        int i6 = rVar2.f507N;
                        InterfaceC0038t0 interfaceC0038t0M2 = rVar2.m();
                        o oVarD2 = a.d(rVar2, lVar2);
                        InterfaceC0171f.f3196c.getClass();
                        v1.a aVar2 = C0170e.f3192b;
                        rVar2.S();
                        if (rVar2.f506M) {
                            rVar2.l(aVar2);
                        } else {
                            rVar2.b0();
                        }
                        C0006d.L(rVar2, dA, C0170e.f3195e);
                        C0006d.L(rVar2, interfaceC0038t0M2, C0170e.f3194d);
                        C0169d c0169d2 = C0170e.f;
                        if (rVar2.f506M || !i.a(rVar2.H(), Integer.valueOf(i6))) {
                            AbstractC0026n.k(i6, rVar2, i6, c0169d2);
                        }
                        C0006d.L(rVar2, oVarD2, C0170e.f3193c);
                        String strValueOf = String.valueOf(i5);
                        AbstractC0040u0 abstractC0040u0 = M.f5581a;
                        F f2 = ((L) rVar2.k(abstractC0040u0)).f5580o;
                        AbstractC0040u0 abstractC0040u1 = AbstractC0369k.f5664a;
                        r rVar3 = rVar2;
                        G.b(strValueOf, b.f(androidx.compose.foundation.a.b(w.r(c.e(18), e.f4948a), ((C0367i) rVar2.k(abstractC0040u1)).f5627a, AbstractC0106m.f1767a), 0.0f, 3, 0.0f, 0.0f, 13), ((C0367i) rVar2.k(abstractC0040u1)).f5628b, 0L, null, null, null, 0L, null, new g(3), 0L, 0, false, 0, 0, null, f2, rVar3, 0, 0, 65016);
                        AbstractC0313b.a(rVar3, c.h(f));
                        G.b(str, null, ((C0367i) rVar3.k(abstractC0040u1)).f5642q, 0L, null, null, null, 0L, null, null, p000a.a.w(18), 0, false, 0, 0, null, ((L) rVar3.k(abstractC0040u0)).f5577l, rVar3, 0, 6, 64506);
                        rVar3.q(true);
                        rVar2 = rVar3;
                        i4 = i5;
                        i2 = 0;
                        z2 = true;
                    }
                    boolean z3 = z2;
                    r rVar4 = rVar2;
                    rVar4.q(i2);
                    rVar4.q(z3);
                }
                return lVar;
        }
    }
}
