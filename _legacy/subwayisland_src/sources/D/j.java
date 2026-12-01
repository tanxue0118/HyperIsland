package D;

import C.C0004c;
import C.C0043w;
import C.O0;

/* JADX INFO: loaded from: classes.dex */
public final class j extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final j f631c;

    static {
        int i2 = 1;
        f631c = new j(0, i2, i2);
    }

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        C0004c c0004c = (C0004c) b2.b(0);
        c0004c.getClass();
        o2.k(o2.c(c0004c));
    }

    @Override // D.A
    public final String c(int i2) {
        return p000a.a.l(i2, 0) ? "anchor" : super.c(i2);
    }
}
