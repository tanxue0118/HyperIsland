package D;

import C.C0034r0;
import C.C0043w;
import C.O0;
import p024j0.C0190z;

/* JADX INFO: loaded from: classes.dex */
public final class p extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final p f640c = new p(3, 0, 2);

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        int iA = b2.a(0);
        int iA2 = b2.a(1);
        int iA3 = b2.a(2);
        C0190z c0190z = (C0190z) oVar.f42c;
        c0190z.getClass();
        if (iA == iA2) {
            return;
        }
        for (int i2 = 0; i2 < iA3; i2++) {
            int i3 = iA > iA2 ? iA + i2 : iA;
            int i4 = iA > iA2 ? iA2 + i2 : (iA2 + iA3) - 2;
            I1.i iVar = c0190z.f3253h;
            Object objM = ((E.d) iVar.f1145e).m(i3);
            C0034r0 c0034r0 = (C0034r0) iVar.f;
            c0034r0.d();
            ((E.d) iVar.f1145e).a(i4, (C0190z) objM);
            c0034r0.d();
        }
        c0190z.E();
        c0190z.z();
        c0190z.x();
    }

    @Override // D.A
    public final String b(int i2) {
        if (p028k1.w.x(i2, 0)) {
            return "from";
        }
        if (p028k1.w.x(i2, 1)) {
            return "to";
        }
        return p028k1.w.x(i2, 2) ? "count" : super.b(i2);
    }
}
