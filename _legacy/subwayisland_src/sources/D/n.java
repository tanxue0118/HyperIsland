package D;

import C.C0004c;
import C.C0006d;
import C.C0043w;
import C.M0;
import C.O0;

/* JADX INFO: loaded from: classes.dex */
public final class n extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final n f638c = new n(0, 3, 1);

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        M0 m2 = (M0) b2.b(1);
        C0004c c0004c = (C0004c) b2.b(0);
        C0053c c0053c = (C0053c) b2.b(2);
        O0 o0D = m2.d();
        try {
            if (!c0053c.f624b.c0()) {
                C0006d.s("FixupList has pending fixup operations that were not realized. Were there mismatched insertNode() and endNodeInsert() calls?");
                throw null;
            }
            c0053c.f623a.b0(oVar, o0D, c0043w);
            o0D.e(true);
            o2.d();
            c0004c.getClass();
            o2.t(m2, m2.a(c0004c));
            o2.j();
        } catch (Throwable th) {
            o0D.e(false);
            throw th;
        }
    }

    @Override // D.A
    public final String c(int i2) {
        if (p000a.a.l(i2, 0)) {
            return "anchor";
        }
        if (p000a.a.l(i2, 1)) {
            return "from";
        }
        return p000a.a.l(i2, 2) ? "fixups" : super.c(i2);
    }
}
