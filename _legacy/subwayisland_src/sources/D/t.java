package D;

import C.C0006d;
import C.C0043w;
import C.O0;

/* JADX INFO: loaded from: classes.dex */
public final class t extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final t f644c;

    static {
        int i2 = 0;
        f644c = new t(i2, i2, 3);
    }

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        if (o2.f384n != 0) {
            C0006d.s("Cannot reset when inserting");
            throw null;
        }
        o2.y();
        o2.f390t = 0;
        o2.f391u = o2.m() - o2.f378h;
        o2.f379i = 0;
        o2.f380j = 0;
        o2.f385o = 0;
    }
}
