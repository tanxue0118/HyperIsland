package D;

import C.C0034r0;
import C.C0043w;
import C.O0;
import p024j0.C0190z;

/* JADX INFO: loaded from: classes.dex */
public final class s extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final s f643c = new s(2, 0, 2);

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        int iA = b2.a(0);
        int iA2 = b2.a(1);
        C0190z c0190z = (C0190z) oVar.f42c;
        c0190z.getClass();
        if (iA2 < 0) {
            p000a.a.S("count (" + iA2 + ") must be greater than 0");
            throw null;
        }
        int i2 = (iA2 + iA) - 1;
        if (iA > i2) {
            return;
        }
        while (true) {
            I1.i iVar = c0190z.f3253h;
            c0190z.D((C0190z) ((E.d) iVar.f1145e).f706d[i2]);
            Object objM = ((E.d) iVar.f1145e).m(i2);
            ((C0034r0) iVar.f).d();
            if (i2 == iA) {
                return;
            } else {
                i2--;
            }
        }
    }

    @Override // D.A
    public final String b(int i2) {
        if (p028k1.w.x(i2, 0)) {
            return "removeIndex";
        }
        return p028k1.w.x(i2, 1) ? "count" : super.b(i2);
    }
}
