package D;

import C.C0043w;
import C.O0;

/* JADX INFO: loaded from: classes.dex */
public final class f extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final f f627c = new f(0, 1, 1);

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        w1.i.c(oVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
        for (Object obj : (Object[]) b2.b(0)) {
            oVar.d(obj);
        }
    }

    @Override // D.A
    public final String c(int i2) {
        return p000a.a.l(i2, 0) ? "nodes" : super.c(i2);
    }
}
