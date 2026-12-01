package D;

import C.C0043w;
import C.InterfaceC0037t;
import C.O0;

/* JADX INFO: loaded from: classes.dex */
public final class g extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final g f628c = new g(0, 2, 1);

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        ((v1.c) b2.b(0)).j((InterfaceC0037t) b2.b(1));
    }

    @Override // D.A
    public final String c(int i2) {
        if (p000a.a.l(i2, 0)) {
            return "anchor";
        }
        return p000a.a.l(i2, 1) ? "composition" : super.c(i2);
    }
}
