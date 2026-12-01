package A;

import C.C0006d;
import C.C0042v0;
import C.C0046x0;
import C.D;
import C.r;
import V.q;
import p045s0.F;
import p045s0.t;
import p045s0.u;
import p058z.AbstractC0371m;
import p058z.G;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u f0a = new u(new t());

    public static final void a(long j2, F f, K.a aVar, r rVar, int i2) {
        int i3;
        rVar.R(-716124955);
        if ((i2 & 6) == 0) {
            i3 = (rVar.e(j2) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.f(f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.h(aVar) ? 256 : 128;
        }
        if ((i3 & 147) == 146 && rVar.y()) {
            rVar.L();
        } else {
            D d2 = G.f5551a;
            C0006d.b(new C0042v0[]{AbstractC0371m.f5667a.a(new q(j2)), d2.a(((F) rVar.k(d2)).c(f))}, aVar, rVar, ((i3 >> 3) & 112) | 8);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new c(j2, f, aVar, i2);
        }
    }
}
