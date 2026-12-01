package D;

import C.C0006d;
import C.C0043w;
import C.O0;

/* JADX INFO: loaded from: classes.dex */
public final class i extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final i f630c;

    static {
        int i2 = 0;
        f630c = new i(i2, i2, 3);
    }

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        w1.i.c(oVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        while (true) {
            int i2 = o2.f392v;
            if ((i2 < 0 && o2.f391u > 0) || i2 == 0) {
                break;
            }
            o2.C();
            if (C0006d.k(o2.f373b, o2.p(o2.f392v))) {
                oVar.t();
            }
            o2.i();
        }
        o2.i();
    }
}
