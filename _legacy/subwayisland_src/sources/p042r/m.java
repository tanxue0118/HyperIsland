package p042r;

import C.AbstractC0026n;
import C.C0006d;
import C.C0046x0;
import C.InterfaceC0038t0;
import C.r;
import E0.j;
import I0.u;
import O.a;
import O.b;
import O.g;
import O.o;
import java.util.HashMap;
import p018h0.n;
import p018h0.v;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p028k1.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f4639a = c(true);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final HashMap f4640b = c(false);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final l f4641c = l.f4636b;

    public static final void a(o oVar, r rVar, int i2) {
        int i3;
        rVar.R(-211209833);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(oVar) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i3 & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            int i4 = rVar.f507N;
            o oVarD = a.d(rVar, oVar);
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, f4641c, C0170e.f3195e);
            C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
            C0006d.L(rVar, oVarD, C0170e.f3193c);
            C0169d c0169d = C0170e.f;
            if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i4))) {
                AbstractC0026n.k(i4, rVar, i4, c0169d);
            }
            rVar.q(true);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new u(i2, 2, oVar);
        }
    }

    public static final void b(p018h0.u uVar, v vVar, p018h0.m mVar, j jVar, int i2, int i3, g gVar) {
        g gVar2;
        Object objH = mVar.H();
        j jVar2 = objH instanceof j ? (j) objH : null;
        p018h0.u.e(uVar, vVar, ((jVar2 == null || (gVar2 = jVar2.f4632q) == null) ? gVar : gVar2).a(w.b(vVar.f2760d, vVar.f2761e), w.b(i2, i3), jVar));
    }

    public static final HashMap c(boolean z2) {
        HashMap map = new HashMap(9);
        d(map, z2, b.f1522d);
        d(map, z2, b.f1523e);
        d(map, z2, b.f);
        d(map, z2, b.f1524g);
        d(map, z2, b.f1525h);
        d(map, z2, b.f1526i);
        d(map, z2, b.f1527j);
        d(map, z2, b.f1528k);
        d(map, z2, b.f1529l);
        return map;
    }

    public static final void d(HashMap map, boolean z2, g gVar) {
        map.put(gVar, new p(gVar, z2));
    }

    public static final n e(g gVar, boolean z2) {
        n nVar = (n) (z2 ? f4639a : f4640b).get(gVar);
        return nVar == null ? new p(gVar, z2) : nVar;
    }
}
