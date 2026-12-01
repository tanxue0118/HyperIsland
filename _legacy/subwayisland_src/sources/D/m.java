package D;

import C.C0004c;
import C.C0043w;
import C.M0;
import C.O0;

/* JADX INFO: loaded from: classes.dex */
public final class m extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final m f637c = new m(0, 2, 1);

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        M0 m2 = (M0) b2.b(1);
        C0004c c0004c = (C0004c) b2.b(0);
        o2.d();
        c0004c.getClass();
        o2.t(m2, m2.a(c0004c));
        o2.j();
    }

    @Override // D.A
    public final String c(int i2) {
        if (p000a.a.l(i2, 0)) {
            return "anchor";
        }
        return p000a.a.l(i2, 1) ? "from" : super.c(i2);
    }
}
