package D;

import C.C0006d;
import C.C0043w;
import C.C0046x0;
import C.I0;
import C.O0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final w f647c = new w(1, 0, 2);

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        int iA = b2.a(0);
        int iO = o2.o();
        int i2 = o2.f392v;
        int iD = o2.D(o2.f373b, o2.p(i2));
        int iF = o2.f(o2.f373b, o2.p(i2 + 1));
        for (int iMax = Math.max(iD, iF - iA); iMax < iF; iMax++) {
            Object obj = o2.f374c[o2.g(iMax)];
            if (obj instanceof I0) {
                c0043w.h(((I0) obj).f331a, iO - iMax, -1, -1);
            } else if (obj instanceof C0046x0) {
                ((C0046x0) obj).d();
            }
        }
        C0006d.J(iA > 0);
        int i3 = o2.f392v;
        int iD2 = o2.D(o2.f373b, o2.p(i3));
        int iF2 = o2.f(o2.f373b, o2.p(i3 + 1)) - iA;
        C0006d.J(iF2 >= iD2);
        o2.B(iF2, iA, i3);
        int i4 = o2.f379i;
        if (i4 >= iD2) {
            o2.f379i = i4 - iA;
        }
    }

    @Override // D.A
    public final String b(int i2) {
        return p028k1.w.x(i2, 0) ? "count" : super.b(i2);
    }
}
