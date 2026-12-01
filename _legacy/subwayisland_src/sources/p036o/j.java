package p036o;

import C.C0006d;
import C.C0046x0;
import C.C0047y;
import C.r;
import M.t;
import O.l;
import p050v.c;
import v1.a;
import v1.f;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final t f4130a = C0006d.D();

    public static void b(j jVar, c cVar, boolean z2, a aVar) {
        l lVar = l.f1545a;
        jVar.getClass();
        jVar.f4130a.add(new K.a(262103052, new i(cVar, z2, lVar, null, aVar), true));
    }

    public final void a(c cVar, r rVar, int i2) {
        rVar.R(1320309496);
        int i3 = (i2 & 6) == 0 ? (rVar.f(cVar) ? 4 : 2) | i2 : i2;
        if ((i2 & 48) == 0) {
            i3 |= rVar.f(this) ? 32 : 16;
        }
        if ((i3 & 19) == 18 && rVar.y()) {
            rVar.L();
        } else {
            t tVar = this.f4130a;
            int size = tVar.size();
            for (int i4 = 0; i4 < size; i4++) {
                ((f) tVar.get(i4)).f(cVar, rVar, Integer.valueOf(i3 & 14));
            }
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0047y(i2, 5, this, cVar);
        }
    }
}
