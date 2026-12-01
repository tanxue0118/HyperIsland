package p054x;

import C.AbstractC0026n;
import C.C0005c0;
import C.C0006d;
import C.C0024m;
import C.InterfaceC0038t0;
import C.r;
import O.a;
import O.b;
import O.l;
import O.o;
import androidx.compose.foundation.layout.c;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p042r.AbstractC0313b;
import p042r.C;
import p042r.C0312a;
import p042r.D;
import v1.e;
import w1.i;
import w1.j;

/* JADX INFO: renamed from: x.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0330b extends j implements e {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f5262e;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ o f5263g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ A f5264h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0330b(long j2, boolean z2, o oVar, A a2) {
        super(2);
        this.f5262e = j2;
        this.f = z2;
        this.f5263g = oVar;
        this.f5264h = a2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        r rVar = (r) obj;
        if ((((Number) obj2).intValue() & 3) == 2 && rVar.y()) {
            rVar.L();
        } else {
            long j2 = this.f5262e;
            C0005c0 c0005c0 = C0024m.f475a;
            A a2 = this.f5264h;
            boolean z2 = this.f;
            if (j2 != 9205357640488583168L) {
                rVar.Q(-837727128);
                C0312a c0312a = z2 ? AbstractC0313b.f4623b : AbstractC0313b.f4622a;
                o oVarD = c.d(this.f5263g, Float.intBitsToFloat((int) (j2 >> 32)), Float.intBitsToFloat((int) (j2 & 4294967295L)), 0.0f, 0.0f, 12);
                D dA = C.a(c0312a, b.f1530m, rVar, 0);
                int i2 = rVar.f507N;
                InterfaceC0038t0 interfaceC0038t0M = rVar.m();
                o oVarD2 = a.d(rVar, oVarD);
                InterfaceC0171f.f3196c.getClass();
                C0175j c0175j = C0170e.f3192b;
                rVar.S();
                if (rVar.f506M) {
                    rVar.l(c0175j);
                } else {
                    rVar.b0();
                }
                C0006d.L(rVar, dA, C0170e.f3195e);
                C0006d.L(rVar, interfaceC0038t0M, C0170e.f3194d);
                C0169d c0169d = C0170e.f;
                if (rVar.f506M || !i.a(rVar.H(), Integer.valueOf(i2))) {
                    AbstractC0026n.k(i2, rVar, i2, c0169d);
                }
                C0006d.L(rVar, oVarD2, C0170e.f3193c);
                l lVar = l.f1545a;
                boolean zH = rVar.h(a2);
                Object objH = rVar.H();
                if (zH || objH == c0005c0) {
                    objH = new C0329a(a2, 0);
                    rVar.Y(objH);
                }
                Y.e(lVar, (v1.a) objH, z2, rVar, 6);
                rVar.q(true);
                rVar.q(false);
            } else {
                rVar.Q(-836867312);
                boolean zH2 = rVar.h(a2);
                Object objH2 = rVar.H();
                if (zH2 || objH2 == c0005c0) {
                    objH2 = new C0329a(a2, 1);
                    rVar.Y(objH2);
                }
                Y.e(this.f5263g, (v1.a) objH2, z2, rVar, 0);
                rVar.q(false);
            }
        }
        return p025j1.l.f3281a;
    }
}
