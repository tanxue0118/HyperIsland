package p038p;

import C.A0;
import C.C0005c0;
import C.C0006d;
import C.C0024m;
import C.InterfaceC0017i0;
import C.r;
import E0.b;
import E0.i;
import O.o;
import p010d0.s;
import p025j1.l;
import p027k0.AbstractC0214l0;
import p030m.C0254m;
import p050v.m;
import p054x.P;
import p054x.W;
import p054x.a0;
import v1.a;
import v1.c;
import v1.f;
import w1.j;

/* JADX INFO: renamed from: p.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0309x extends j implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4416e;
    public final /* synthetic */ Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0309x(int i2, Object obj) {
        super(3);
        this.f4416e = i2;
        this.f = obj;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        Object obj4 = this.f;
        switch (this.f4416e) {
            case 0:
                ((m) obj4).f.c(((s) obj2).f2462c);
                return l.f3281a;
            default:
                o oVar = (o) obj;
                r rVar = (r) obj2;
                ((Number) obj3).intValue();
                rVar.Q(-1914520728);
                b bVar = (b) rVar.k(AbstractC0214l0.f);
                Object objH = rVar.H();
                C0005c0 c0005c0 = C0024m.f475a;
                if (objH == c0005c0) {
                    objH = C0006d.E(new i(0L), C0005c0.f448i);
                    rVar.Y(objH);
                }
                InterfaceC0017i0 interfaceC0017i0 = (InterfaceC0017i0) objH;
                W w2 = (W) obj4;
                boolean zH = rVar.h(w2);
                Object objH2 = rVar.H();
                if (zH || objH2 == c0005c0) {
                    objH2 = new A0(w2, 11, interfaceC0017i0);
                    rVar.Y(objH2);
                }
                a aVar = (a) objH2;
                boolean zF = rVar.f(bVar);
                Object objH3 = rVar.H();
                if (zF || objH3 == c0005c0) {
                    objH3 = new a0(bVar, interfaceC0017i0, 1);
                    rVar.Y(objH3);
                }
                C0254m c0254m = P.f5220a;
                o oVarB = O.a.b(oVar, new B0.b(aVar, 4, (c) objH3));
                rVar.q(false);
                return oVarB;
        }
    }
}
