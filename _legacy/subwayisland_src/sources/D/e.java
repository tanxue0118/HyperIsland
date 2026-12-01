package D;

import C.C0004c;
import C.C0006d;
import C.C0043w;
import C.I0;
import C.O0;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class e extends A {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final e f626c = new e(0, 2, 1);

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        C0004c c0004c = (C0004c) b2.b(0);
        Object objB = b2.b(1);
        if (objB instanceof I0) {
            ((ArrayList) c0043w.f549c).add(((I0) objB).f331a);
        }
        if (o2.f384n != 0) {
            C0006d.s("Can only append a slot if not current inserting");
            throw null;
        }
        int i2 = o2.f379i;
        int i3 = o2.f380j;
        int iC = o2.c(c0004c);
        int iF = o2.f(o2.f373b, o2.p(iC + 1));
        o2.f379i = iF;
        o2.f380j = iF;
        o2.s(1, iC);
        if (i2 >= iF) {
            i2++;
            i3++;
        }
        o2.f374c[iF] = objB;
        o2.f379i = i2;
        o2.f380j = i3;
    }

    @Override // D.A
    public final String c(int i2) {
        if (p000a.a.l(i2, 0)) {
            return "anchor";
        }
        return p000a.a.l(i2, 1) ? "value" : super.c(i2);
    }
}
