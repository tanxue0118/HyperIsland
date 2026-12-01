package androidx.compose.material3;

import B.g;
import C.AbstractC0026n;
import C.C0006d;
import C.C0024m;
import C.C0046x0;
import C.InterfaceC0038t0;
import C.Y0;
import C.r;
import O.b;
import O.l;
import O.o;
import V.I;
import V.q;
import androidx.compose.foundation.BorderModifierNodeElement;
import androidx.compose.foundation.d;
import p018h0.n;
import p024j0.C0169d;
import p024j0.C0170e;
import p024j0.C0175j;
import p024j0.InterfaceC0171f;
import p030m.C;
import p030m.K;
import p030m.u;
import p040q.i;
import p042r.m;
import p058z.A;
import p058z.AbstractC0371m;
import p058z.D;
import p058z.E;
import p058z.w;
import v1.c;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float f2148a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final float f2149b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final float f2150c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final float f2151d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final float f2152e;
    public static final C f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final K f2153g;

    static {
        float f2 = g.f164b;
        f2148a = f2;
        f2149b = g.f168g;
        f2150c = g.f;
        float f3 = g.f166d;
        f2151d = f3;
        f2152e = (f3 - f2) / 2;
        f = new C();
        f2153g = new K(100, (u) null, 6);
    }

    public static final void a(boolean z2, c cVar, o oVar, e eVar, boolean z3, D d2, i iVar, r rVar, int i2) {
        int i3;
        boolean z4;
        e eVar2;
        i iVar2;
        o oVar2;
        i iVar3;
        o oVar3;
        e eVar3;
        boolean z5;
        i iVar4;
        rVar.R(1580463220);
        if ((i2 & 6) == 0) {
            i3 = i2 | (rVar.g(z2) ? 4 : 2);
        } else {
            i3 = i2;
        }
        if ((i2 & 48) == 0) {
            i3 |= rVar.h(cVar) ? 32 : 16;
        }
        int i4 = i3 | 28032;
        if ((i2 & 196608) == 0) {
            i4 |= rVar.f(d2) ? 131072 : 65536;
        }
        int i5 = i4 | 1572864;
        if ((599187 & i5) == 599186 && rVar.y()) {
            rVar.L();
            oVar3 = oVar;
            eVar3 = eVar;
            z5 = z3;
            iVar4 = iVar;
        } else {
            rVar.N();
            int i6 = i2 & 1;
            o oVarA = l.f1545a;
            if (i6 == 0 || rVar.x()) {
                z4 = true;
                eVar2 = null;
                iVar2 = null;
                oVar2 = oVarA;
            } else {
                rVar.L();
                oVar2 = oVar;
                eVar2 = eVar;
                z4 = z3;
                iVar2 = iVar;
            }
            rVar.r();
            rVar.Q(783532531);
            if (iVar2 == null) {
                Object objH = rVar.H();
                if (objH == C0024m.f475a) {
                    objH = new i();
                    rVar.Y(objH);
                }
                iVar3 = (i) objH;
            } else {
                iVar3 = iVar2;
            }
            rVar.q(false);
            if (cVar != null) {
                Y0 y1 = p058z.r.f5679a;
                oVarA = androidx.compose.foundation.selection.a.a(MinimumInteractiveModifier.f2145a, z2, iVar3, z4, new p041q0.e(2), cVar);
            }
            o oVarC = androidx.compose.foundation.layout.c.c(androidx.compose.foundation.layout.c.i(oVar2.d(oVarA)), f2150c, f2151d);
            float f2 = g.f163a;
            int i7 = i5 << 3;
            int i8 = i5 >> 6;
            oVar3 = oVar2;
            b(oVarC, z2, z4, d2, eVar2, iVar3, A.a(5, rVar), rVar, (i7 & 57344) | (i7 & 112) | (i8 & 896) | (i8 & 7168));
            eVar3 = eVar2;
            z5 = z4;
            iVar4 = iVar2;
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new E(z2, cVar, oVar3, eVar3, z5, d2, iVar4, i2);
        }
    }

    public static final void b(o oVar, boolean z2, boolean z3, D d2, e eVar, i iVar, I i2, r rVar, int i3) {
        int i4;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        rVar.R(-1594099146);
        if ((i3 & 6) == 0) {
            i4 = (rVar.f(oVar) ? 4 : 2) | i3;
        } else {
            i4 = i3;
        }
        if ((i3 & 48) == 0) {
            i4 |= rVar.g(z2) ? 32 : 16;
        }
        if ((i3 & 384) == 0) {
            i4 |= rVar.g(z3) ? 256 : 128;
        }
        if ((i3 & 3072) == 0) {
            i4 |= rVar.f(d2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            i4 |= rVar.h(eVar) ? 16384 : 8192;
        }
        if ((196608 & i3) == 0) {
            i4 |= rVar.f(iVar) ? 131072 : 65536;
        }
        if ((1572864 & i3) == 0) {
            i4 |= rVar.f(i2) ? 1048576 : 524288;
        }
        if ((599187 & i4) == 599186 && rVar.y()) {
            rVar.L();
        } else {
            if (z3) {
                j2 = z2 ? d2.f5510b : d2.f;
            } else {
                j2 = z2 ? d2.f5517j : d2.f5521n;
            }
            if (z3) {
                j3 = z2 ? d2.f5509a : d2.f5513e;
            } else {
                j3 = z2 ? d2.f5516i : d2.f5520m;
            }
            float f2 = g.f163a;
            I iA = A.a(5, rVar);
            if (z3) {
                j4 = j2;
                j5 = z2 ? d2.f5511c : d2.f5514g;
            } else {
                j4 = j2;
                j5 = z2 ? d2.f5518k : d2.f5522o;
            }
            o oVarB = androidx.compose.foundation.a.b(oVar.d(new BorderModifierNodeElement(new V.K(j5), iA)), j4, iA);
            n nVarE = m.e(b.f1522d, false);
            int i5 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M = rVar.m();
            o oVarD = O.a.d(rVar, oVarB);
            InterfaceC0171f.f3196c.getClass();
            C0175j c0175j = C0170e.f3192b;
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0169d c0169d = C0170e.f3195e;
            C0006d.L(rVar, nVarE, c0169d);
            C0169d c0169d2 = C0170e.f3194d;
            C0006d.L(rVar, interfaceC0038t0M, c0169d2);
            C0169d c0169d3 = C0170e.f;
            int i6 = i4;
            if (rVar.f506M || !w1.i.a(rVar.H(), Integer.valueOf(i5))) {
                AbstractC0026n.k(i5, rVar, i5, c0169d3);
            }
            C0169d c0169d4 = C0170e.f3193c;
            C0006d.L(rVar, oVarD, c0169d4);
            o oVarB2 = androidx.compose.foundation.a.b(d.a(androidx.compose.foundation.layout.a.f2111a.a().d(new ThumbElement(iVar, z2)), iVar, w.a(g.f165c / 2, rVar, 54, 4)), j3, i2);
            n nVarE2 = m.e(b.f1525h, false);
            int i7 = rVar.f507N;
            InterfaceC0038t0 interfaceC0038t0M2 = rVar.m();
            o oVarD2 = O.a.d(rVar, oVarB2);
            rVar.S();
            if (rVar.f506M) {
                rVar.l(c0175j);
            } else {
                rVar.b0();
            }
            C0006d.L(rVar, nVarE2, c0169d);
            C0006d.L(rVar, interfaceC0038t0M2, c0169d2);
            if (rVar.f506M || !w1.i.a(rVar.H(), Integer.valueOf(i7))) {
                AbstractC0026n.k(i7, rVar, i7, c0169d3);
            }
            C0006d.L(rVar, oVarD2, c0169d4);
            rVar.Q(1163457794);
            if (eVar != null) {
                if (z3) {
                    j6 = z2 ? d2.f5512d : d2.f5515h;
                } else {
                    j6 = z2 ? d2.f5519l : d2.f5523p;
                }
                C0006d.a(AbstractC0371m.f5667a.a(new q(j6)), eVar, rVar, ((i6 >> 9) & 112) | 8);
            }
            rVar.q(false);
            rVar.q(true);
            rVar.q(true);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new E(oVar, z2, z3, d2, eVar, iVar, i2, i3);
        }
    }
}
