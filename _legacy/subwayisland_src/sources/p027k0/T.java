package p027k0;

import B0.b;
import C.C0012g;
import C.r;
import I0.k;
import K.a;
import K.f;
import O.o;
import p010d0.y;
import p025j1.l;
import p033n.a0;
import p036o.c;
import p038p.C0309x;
import p038p.n0;
import p038p.q0;
import p054x.C0344p;
import p054x.C0350w;
import p054x.C0352y;
import p054x.H;
import p054x.V;
import p054x.W;
import p054x.Y;
import v1.e;
import w1.i;
import w1.j;
import w1.q;

/* JADX INFO: loaded from: classes.dex */
public final class T extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3429e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f3430g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f3431h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ T(Object obj, Object obj2, Object obj3, int i2) {
        super(2);
        this.f3429e = i2;
        this.f = obj;
        this.f3430g = obj2;
        this.f3431h = obj3;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        int i2 = 1;
        Object obj3 = this.f3431h;
        Object obj4 = this.f;
        Object obj5 = this.f3430g;
        l lVar = l.f3281a;
        int i3 = 2;
        switch (this.f3429e) {
            case 0:
                r rVar = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
                    rVar.L();
                } else {
                    AbstractC0214l0.a((C0234w) obj4, (C0198d0) obj5, (a) obj3, rVar, 0);
                }
                break;
            case 1:
                r rVar2 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.y()) {
                    rVar2.L();
                } else {
                    c cVar = (c) obj4;
                    p036o.r.a(cVar, (o) obj5, f.b(1156688164, new b((C0012g) obj3, i3, cVar), rVar2), rVar2, 384);
                }
                break;
            case 2:
                float fFloatValue = ((Number) obj).floatValue();
                ((Number) obj2).floatValue();
                q qVar = (q) obj4;
                q0 q0Var = (q0) obj5;
                long jG = q0Var.g(q0Var.c(fFloatValue - qVar.f5162d));
                q0 q0Var2 = ((n0) obj3).f4367a;
                qVar.f5162d += q0Var.c(q0Var.f(q0.a(q0Var2, q0Var2.f4385h, jG, 1)));
                break;
            default:
                r rVar3 = (r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.y()) {
                    rVar3.L();
                } else {
                    W w2 = (W) obj5;
                    o oVarB = O.l.f1545a;
                    o oVarA = androidx.compose.ui.input.key.a.a(y.a(androidx.compose.foundation.c.a(androidx.compose.ui.focus.a.b(androidx.compose.ui.focus.a.a(androidx.compose.ui.layout.a.a(w2.d() ? y.a(oVarB, lVar, new V(w2, new C0350w(w2, 3), null)) : oVarB, new C0352y(w2, 4)), w2.f5240h), new C0352y(w2, 5))), 8675309, new H(new C0352y(w2, 6), null)), new C0352y(w2, 7));
                    if (w2.c() != null && w2.g()) {
                        C0344p c0344pE = w2.e();
                        if (!(c0344pE == null ? true : i.a(c0344pE.f5330a, c0344pE.f5331b))) {
                            p041q0.r rVar4 = a0.f3946a;
                            oVarB = O.a.b(oVarB, new C0309x(i2, w2));
                        }
                    }
                    Y.f(((o) obj4).d(oVarA.d(oVarB)), f.b(1375295262, new k((a) obj3, i3, w2), rVar3), rVar3, 48);
                }
                break;
        }
        return lVar;
    }
}
