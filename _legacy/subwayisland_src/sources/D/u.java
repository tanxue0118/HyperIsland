package D;

import C.C0043w;
import C.O0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class u extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final u f645c;

    static {
        int i2 = 1;
        f645c = new u(0, i2, i2);
    }

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        ((ArrayList) c0043w.f551e).add((v1.a) b2.b(0));
    }

    @Override // D.A
    public final String c(int i2) {
        return p000a.a.l(i2, 0) ? "effect" : super.c(i2);
    }
}
