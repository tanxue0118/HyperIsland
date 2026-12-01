package p042r;

import C.C0024m;
import C.r;
import O.b;
import O.f;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final D f4603a = new D(AbstractC0320i.f4629a, b.f1530m);

    public static final D a(InterfaceC0315d interfaceC0315d, f fVar, r rVar, int i2) {
        if (i.a(interfaceC0315d, AbstractC0320i.f4629a) && i.a(fVar, b.f1530m)) {
            rVar.Q(-849081669);
            rVar.q(false);
            return f4603a;
        }
        rVar.Q(-849030798);
        boolean z2 = true;
        boolean z3 = (((i2 & 14) ^ 6) > 4 && rVar.f(interfaceC0315d)) || (i2 & 6) == 4;
        if ((((i2 & 112) ^ 48) <= 32 || !rVar.f(fVar)) && (i2 & 48) != 32) {
            z2 = false;
        }
        boolean z4 = z3 | z2;
        Object objH = rVar.H();
        if (z4 || objH == C0024m.f475a) {
            objH = new D(interfaceC0315d, fVar);
            rVar.Y(objH);
        }
        D d2 = (D) objH;
        rVar.q(false);
        return d2;
    }
}
