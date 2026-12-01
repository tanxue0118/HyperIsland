package B0;

import A0.c;
import A0.d;
import A0.o;
import C.C0005c0;
import C.C0006d;
import C.C0012g;
import C.C0024m;
import C.X0;
import F1.AbstractC0077y;
import android.graphics.Typeface;
import android.text.Spannable;
import p010d0.s;
import p028k1.w;
import p030m.C0245d;
import p030m.C0252k;
import p030m.G;
import p033n.Q;
import p033n.S;
import p033n.U;
import p038p.J;
import p038p.i0;
import p045s0.z;
import p054x.O;
import p054x.P;
import p055x0.e;
import p055x0.k;
import p055x0.l;
import p055x0.r;
import p055x0.t;
import v1.f;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f259e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f260g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ b(Object obj, int i2, Object obj2) {
        super(3);
        this.f259e = i2;
        this.f = obj;
        this.f260g = obj2;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Typeface typeface;
        switch (this.f259e) {
            case 0:
                z zVar = (z) obj;
                int iIntValue = ((Number) obj2).intValue();
                int iIntValue2 = ((Number) obj3).intValue();
                r rVar = zVar.f;
                l lVar = zVar.f4866c;
                if (lVar == null) {
                    lVar = l.f;
                }
                p055x0.j jVar = zVar.f4867d;
                int i2 = jVar != null ? jVar.f5367a : 0;
                k kVar = zVar.f4868e;
                int i3 = kVar != null ? kVar.f5368a : 1;
                d dVar = (d) ((c) this.f260g).f8e;
                t tVarB = ((e) dVar.f13e).b(rVar, lVar, i2, i3);
                if (tVarB instanceof t) {
                    Object obj4 = tVarB.f5386d;
                    i.c(obj4, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj4;
                } else {
                    o oVar = new o(tVarB, dVar.f17j);
                    dVar.f17j = oVar;
                    Object obj5 = oVar.f42c;
                    i.c(obj5, "null cannot be cast to non-null type android.graphics.Typeface");
                    typeface = (Typeface) obj5;
                }
                ((Spannable) this.f).setSpan(new p051v0.b(1, typeface), iIntValue, iIntValue2, 33);
                return p025j1.l.f3281a;
            case 1:
                C.r rVar2 = (C.r) obj2;
                ((Number) obj3).intValue();
                rVar2.Q(-353972293);
                S sA = ((Q) this.f).a((p040q.i) this.f260g, rVar2);
                boolean zF = rVar2.f(sA);
                Object objH = rVar2.H();
                if (zF || objH == C0024m.f475a) {
                    objH = new U(sA);
                    rVar2.Y(objH);
                }
                U u2 = (U) objH;
                rVar2.q(false);
                return u2;
            case 2:
                C.r rVar3 = (C.r) obj2;
                if ((((Number) obj3).intValue() & 17) == 16 && rVar3.y()) {
                    rVar3.L();
                } else {
                    Object objH2 = rVar3.H();
                    if (objH2 == C0024m.f475a) {
                        objH2 = new p036o.j();
                        rVar3.Y(objH2);
                    }
                    p036o.j jVar2 = (p036o.j) objH2;
                    jVar2.f4130a.clear();
                    ((C0012g) this.f).j(jVar2);
                    jVar2.a((p036o.c) this.f260g, rVar3, 0);
                }
                return p025j1.l.f3281a;
            case 3:
                s sVar = (s) obj;
                s sVar2 = (s) obj2;
                U.c cVar = (U.c) obj3;
                i0 i0Var = (i0) this.f;
                if (((Boolean) i0Var.f4317t.j(sVar)).booleanValue()) {
                    if (!i0Var.f4322y) {
                        if (i0Var.f4320w == null) {
                            i0Var.f4320w = H1.i.a(Integer.MAX_VALUE, 0, 6);
                        }
                        i0Var.f4322y = true;
                        AbstractC0077y.o(i0Var.k0(), null, 0, new J(i0Var, null), 3);
                    }
                    w.j((p012e0.c) this.f260g, sVar);
                    long jG = U.c.g(sVar2.f2462c, cVar.f1681a);
                    H1.b bVar = i0Var.f4320w;
                    if (bVar != null) {
                        bVar.x(new p038p.r(jG));
                    }
                }
                return p025j1.l.f3281a;
            default:
                C.r rVar4 = (C.r) obj2;
                ((Number) obj3).intValue();
                rVar4.Q(759876635);
                Object objH3 = rVar4.H();
                C0005c0 c0005c0 = C0024m.f475a;
                if (objH3 == c0005c0) {
                    objH3 = C0006d.y((v1.a) this.f);
                    rVar4.Y(objH3);
                }
                X0 x2 = (X0) objH3;
                Object objH4 = rVar4.H();
                if (objH4 == c0005c0) {
                    objH4 = new C0245d(new U.c(((U.c) x2.getValue()).f1681a), P.f5221b, new U.c(P.f5222c), 8);
                    rVar4.Y(objH4);
                }
                C0245d c0245d = (C0245d) objH4;
                p025j1.l lVar2 = p025j1.l.f3281a;
                boolean zH = rVar4.h(c0245d);
                Object objH5 = rVar4.H();
                if (zH || objH5 == c0005c0) {
                    objH5 = new O(x2, c0245d, null);
                    rVar4.Y(objH5);
                }
                C0006d.d(rVar4, lVar2, (v1.e) objH5);
                C0252k c0252k = c0245d.f3802c;
                boolean zF2 = rVar4.f(c0252k);
                Object objH6 = rVar4.H();
                if (zF2 || objH6 == c0005c0) {
                    objH6 = new G(c0252k, 2);
                    rVar4.Y(objH6);
                }
                O.o oVar2 = (O.o) ((v1.c) this.f260g).j((v1.a) objH6);
                rVar4.q(false);
                return oVar2;
        }
    }
}
