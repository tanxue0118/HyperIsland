package p058z;

import C.C0001a0;
import C.C0006d;
import C.C0024m;
import C.C0042v0;
import C.C0046x0;
import C.r;
import I0.k;
import K.a;
import K.f;
import V.q;
import androidx.compose.foundation.d;
import p033n.Q;
import p054x.h0;
import p054x.i0;
import p056y.z;

/* JADX INFO: loaded from: classes.dex */
public abstract class s {
    static {
        new C0001a0(C0368j.f5656k);
    }

    public static final void a(C0367i c0367i, z zVar, L l2, a aVar, r rVar, int i2) {
        int i3;
        z zVar2;
        rVar.R(-2127166334);
        if ((i2 & 6) == 0) {
            i3 = (rVar.f(c0367i) ? 4 : 2) | i2;
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= 16;
        }
        if ((i2 & 384) == 0) {
            i3 |= rVar.f(l2) ? 256 : 128;
        }
        if ((i2 & 3072) == 0) {
            i3 |= rVar.h(aVar) ? 2048 : 1024;
        }
        if ((i3 & 1171) == 1170 && rVar.y()) {
            rVar.L();
            zVar2 = zVar;
        } else {
            rVar.N();
            if ((i2 & 1) == 0 || rVar.x()) {
                zVar2 = (z) rVar.k(A.f5499a);
            } else {
                rVar.L();
                zVar2 = zVar;
            }
            rVar.r();
            Q qA = w.a(0.0f, rVar, 0, 7);
            long j2 = c0367i.f5627a;
            boolean zE = rVar.e(j2);
            Object objH = rVar.H();
            if (zE || objH == C0024m.f475a) {
                objH = new h0(j2, q.b(0.4f, j2));
                rVar.Y(objH);
            }
            C0006d.b(new C0042v0[]{AbstractC0369k.f5664a.a(c0367i), d.f2077a.a(qA), z.f5483a.a(C0370l.f5666a), A.f5499a.a(zVar2), i0.f5307a.a((h0) objH), M.f5581a.a(l2)}, f.b(-1066563262, new k(l2, 4, aVar), rVar), rVar, 56);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new p036o.q(c0367i, zVar2, l2, aVar, i2, 2);
        }
    }
}
