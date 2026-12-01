package I0;

import C.AbstractC0026n;
import C.C0;
import C.C0005c0;
import C.C0006d;
import C.C0024m;
import C.InterfaceC0017i0;
import C.InterfaceC0038t0;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p038p.C0303q;
import p038p.i0;
import p042r.AbstractC0320i;
import p042r.C;
import p042r.D;
import p042r.E;
import p054x.C0344p;
import p054x.C0349v;
import p054x.C0350w;
import p054x.T;
import p054x.W;
import p054x.Y;
import p058z.AbstractC0360b;
import p058z.G;
import p058z.L;

/* JADX INFO: loaded from: classes.dex */
public final class k extends w1.j implements v1.e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1069e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f1070g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ k(Object obj, int i2, Object obj2) {
        super(2);
        this.f1069e = i2;
        this.f = obj;
        this.f1070g = obj2;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x01ca  */
    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        Object obj3;
        C0005c0 c0005c0 = C0024m.f475a;
        boolean z2 = false;
        z2 = false;
        p025j1.l lVar = p025j1.l.f3281a;
        Object obj4 = this.f1070g;
        Object obj5 = this.f;
        int i2 = 2;
        switch (this.f1069e) {
            case 0:
                C.r rVar = (C.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
                    rVar.L();
                } else {
                    f fVar = f.f1054h;
                    AtomicInteger atomicInteger = p041q0.i.f4544a;
                    AppendedSemanticsElement appendedSemanticsElement = new AppendedSemanticsElement(fVar, false);
                    x xVar = (x) obj5;
                    boolean zH = rVar.h(xVar);
                    Object objH = rVar.H();
                    Object obj6 = objH;
                    if (zH || objH == c0005c0) {
                        h hVar = new h(xVar, 1);
                        rVar.Y(hVar);
                        obj6 = hVar;
                    }
                    O.o oVarB = androidx.compose.ui.layout.a.b(appendedSemanticsElement, (v1.c) obj6);
                    float f = xVar.getCanCalculatePosition() ? 1.0f : 0.0f;
                    if (f != 1.0f) {
                        oVarB = androidx.compose.ui.graphics.a.a(oVarB, f, 0.0f, null, true, 126971);
                    }
                    K.a aVarB = K.f.b(606497925, new C0(i2, (InterfaceC0017i0) obj4), rVar);
                    n nVar = n.f1073a;
                    int i3 = rVar.f507N;
                    InterfaceC0038t0 interfaceC0038t0M = rVar.m();
                    O.o oVarD = O.a.d(rVar, oVarB);
                    InterfaceC0171f.f3196c.getClass();
                    C0175j c0175j = C0170e.f3192b;
                    rVar.S();
                    if (rVar.f506M) {
                        rVar.l(c0175j);
                    } else {
                        rVar.b0();
                    }
                    C0006d.L(rVar, nVar, C0170e.f3195e);
                    C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
                    C0169d c0169d = C0170e.f;
                    if (rVar.f506M || !w1.i.a(rVar.H(), Integer.valueOf(i3))) {
                        AbstractC0026n.k(i3, rVar, i3, c0169d);
                    }
                    C0006d.L(rVar, oVarD, C0170e.f3193c);
                    aVarB.g(rVar, 6);
                    rVar.q(true);
                }
                break;
            case 1:
                long j2 = ((U.c) obj2).f1681a;
                p028k1.w.j((p012e0.c) obj5, (p010d0.s) obj);
                H1.b bVar = ((i0) obj4).f4320w;
                if (bVar != null) {
                    bVar.x(new C0303q(j2));
                }
                break;
            case 2:
                C.r rVar2 = (C.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar2.y()) {
                    rVar2.L();
                } else {
                    ((K.a) obj5).g(rVar2, 0);
                    W w2 = (W) obj4;
                    if (w2.g() && w2.d()) {
                        C0344p c0344pE = w2.e();
                        if (!(c0344pE == null ? true : w1.i.a(c0344pE.f5330a, c0344pE.f5331b))) {
                            rVar2.Q(-882227523);
                            C0344p c0344pE2 = w2.e();
                            if (c0344pE2 == null) {
                                rVar2.Q(-882188681);
                            } else {
                                rVar2.Q(-882188680);
                                rVar2.Q(1495564482);
                                List listY = p028k1.m.Y(Boolean.TRUE, Boolean.FALSE);
                                int size = listY.size();
                                int i4 = 0;
                                while (i4 < size) {
                                    boolean zBooleanValue = ((Boolean) listY.get(i4)).booleanValue();
                                    boolean zG = rVar2.g(zBooleanValue);
                                    Object objH2 = rVar2.H();
                                    if (zG || objH2 == c0005c0) {
                                        obj3 = objH2;
                                        T t2 = new T(zBooleanValue, w2);
                                        rVar2.Y(t2);
                                        obj3 = t2;
                                    }
                                    p050v.q qVar = (p050v.q) obj3;
                                    boolean zG2 = rVar2.g(zBooleanValue);
                                    Object objH3 = rVar2.H();
                                    if (zG2 || objH3 == c0005c0) {
                                        objH3 = zBooleanValue ? new C0350w(w2, z2 ? 1 : 0) : new C0350w(w2, 1);
                                        rVar2.Y(objH3);
                                    }
                                    v1.a aVar = (v1.a) objH3;
                                    D0.f fVar2 = zBooleanValue ? c0344pE2.f5330a.f5327a : c0344pE2.f5331b.f5327a;
                                    p054x.A a2 = new p054x.A(aVar);
                                    O.l lVar2 = O.l.f1545a;
                                    boolean zH2 = rVar2.h(qVar);
                                    Object objH4 = rVar2.H();
                                    if (zH2 || objH4 == c0005c0) {
                                        objH4 = new C0349v(qVar, null);
                                        rVar2.Y(objH4);
                                    }
                                    Y.d(a2, zBooleanValue, fVar2, c0344pE2.f5332c, 0L, p010d0.y.a(lVar2, qVar, (v1.e) objH4), rVar2, 0);
                                    i4++;
                                    z2 = false;
                                }
                                rVar2.q(z2);
                            }
                            rVar2.q(z2);
                            rVar2.q(z2);
                        } else {
                            rVar2.Q(-880741817);
                            rVar2.q(false);
                        }
                    } else {
                        rVar2.Q(-880741817);
                        rVar2.q(false);
                    }
                }
                break;
            case 3:
                C.r rVar3 = (C.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar3.y()) {
                    rVar3.L();
                } else {
                    O.o oVarA = androidx.compose.foundation.layout.b.a(androidx.compose.foundation.layout.c.a(AbstractC0360b.f5587b, AbstractC0360b.f5588c), (p042r.y) obj5);
                    D dA = C.a(AbstractC0320i.f4631c, O.b.f1531n, rVar3, 54);
                    int i5 = rVar3.f507N;
                    InterfaceC0038t0 interfaceC0038t0M2 = rVar3.m();
                    O.o oVarD2 = O.a.d(rVar3, oVarA);
                    InterfaceC0171f.f3196c.getClass();
                    C0175j c0175j2 = C0170e.f3192b;
                    rVar3.S();
                    if (rVar3.f506M) {
                        rVar3.l(c0175j2);
                    } else {
                        rVar3.b0();
                    }
                    C0006d.L(rVar3, dA, C0170e.f3195e);
                    C0006d.L(rVar3, interfaceC0038t0M2, C0170e.f3194d);
                    C0169d c0169d2 = C0170e.f;
                    if (rVar3.f506M || !w1.i.a(rVar3.H(), Integer.valueOf(i5))) {
                        AbstractC0026n.k(i5, rVar3, i5, c0169d2);
                    }
                    C0006d.L(rVar3, oVarD2, C0170e.f3193c);
                    ((K.a) obj4).f(E.f4606a, rVar3, 6);
                    rVar3.q(true);
                }
                break;
            default:
                C.r rVar4 = (C.r) obj;
                if ((((Number) obj2).intValue() & 3) == 2 && rVar4.y()) {
                    rVar4.L();
                } else {
                    G.a(((L) obj5).f5575j, (K.a) obj4, rVar4, 0);
                }
                break;
        }
        return lVar;
    }
}
