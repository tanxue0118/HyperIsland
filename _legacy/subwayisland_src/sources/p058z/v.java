package p058z;

import B.d;
import C.C0006d;
import C.C0024m;
import C.C0042v0;
import C.C0046x0;
import C.D;
import C.r;
import M.t;
import O.o;
import V.I;
import V.q;
import androidx.compose.foundation.layout.c;
import androidx.compose.ui.semantics.AppendedSemanticsElement;
import java.util.concurrent.atomic.AtomicInteger;
import p028k1.l;
import p030m.C0245d;
import p030m.C0252k;
import p030m.M;
import p033n.AbstractC0278w;
import p040q.f;
import p040q.i;
import p040q.k;
import p042r.y;
import p056y.h;
import v1.a;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final h f5682a = new h(0.16f, 0.1f, 0.08f, 0.1f);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v8 */
    public static final void a(a aVar, o oVar, boolean z2, I i2, C0359a c0359a, C0363e c0363e, y yVar, i iVar, K.a aVar2, r rVar, int i3, int i4) {
        int i5;
        C0359a c0359aB;
        y yVar2;
        int i6;
        i iVar2;
        C0363e c0363e2;
        boolean z3;
        i iVar3;
        float f;
        long j2;
        C0252k c0252k;
        ?? r4;
        y yVar3;
        C0359a c0359a2;
        i iVar4;
        rVar.R(650121315);
        if ((i3 & 6) == 0) {
            i5 = (rVar.h(aVar) ? 4 : 2) | i3;
        } else {
            i5 = i3;
        }
        if ((i3 & 48) == 0) {
            i5 |= rVar.f(oVar) ? 32 : 16;
        }
        int i7 = i5 | 384;
        if ((i3 & 3072) == 0) {
            i7 |= rVar.f(i2) ? 2048 : 1024;
        }
        if ((i3 & 24576) == 0) {
            if ((i4 & 16) == 0) {
                c0359aB = c0359a;
                int i8 = rVar.f(c0359aB) ? 16384 : 8192;
                i7 |= i8;
            } else {
                c0359aB = c0359a;
            }
            i7 |= i8;
        } else {
            c0359aB = c0359a;
        }
        if ((196608 & i3) == 0) {
            i7 |= 65536;
        }
        int i9 = i7 | 114819072;
        if ((805306368 & i3) == 0) {
            i9 |= rVar.h(aVar2) ? 536870912 : 268435456;
        }
        if ((306783379 & i9) == 306783378 && rVar.y()) {
            rVar.L();
            z3 = z2;
            c0363e2 = c0363e;
            yVar3 = yVar;
            c0359a2 = c0359aB;
            iVar4 = iVar;
        } else {
            rVar.N();
            if ((i3 & 1) == 0 || rVar.x()) {
                if ((i4 & 16) != 0) {
                    y yVar4 = AbstractC0360b.f5586a;
                    i9 &= -57345;
                    c0359aB = AbstractC0360b.b((C0367i) rVar.k(AbstractC0369k.f5664a));
                }
                y yVar5 = AbstractC0360b.f5586a;
                C0363e c0363e3 = new C0363e(d.f103a, d.f109h, d.f107e, d.f, d.f105c);
                yVar2 = AbstractC0360b.f5586a;
                i6 = i9 & (-458753);
                iVar2 = null;
                c0363e2 = c0363e3;
                z3 = true;
            } else {
                rVar.L();
                if ((i4 & 16) != 0) {
                    i9 &= -57345;
                }
                int i10 = i9 & (-458753);
                c0363e2 = c0363e;
                yVar2 = yVar;
                iVar2 = iVar;
                i6 = i10;
                z3 = z2;
            }
            rVar.r();
            rVar.Q(-239156623);
            Object obj = C0024m.f475a;
            if (iVar2 == null) {
                Object objH = rVar.H();
                if (objH == obj) {
                    objH = new i();
                    rVar.Y(objH);
                }
                iVar3 = (i) objH;
            } else {
                iVar3 = iVar2;
            }
            rVar.q(false);
            long j3 = z3 ? c0359aB.f5582a : c0359aB.f5584c;
            int i11 = i6;
            long j4 = z3 ? c0359aB.f5583b : c0359aB.f5585d;
            rVar.Q(-239150048);
            if (c0363e2 == null) {
                c0359aB = c0359aB;
                j2 = j4;
                iVar3 = iVar3;
                r4 = 0;
                c0252k = null;
            } else {
                int i12 = i11 >> 6;
                Object objH2 = rVar.H();
                if (objH2 == obj) {
                    objH2 = C0006d.D();
                    rVar.Y(objH2);
                }
                t tVar = (t) objH2;
                boolean zF = rVar.f(iVar3);
                Object objH3 = rVar.H();
                if (zF || objH3 == obj) {
                    objH3 = new C0361c(iVar3, tVar, null);
                    rVar.Y(objH3);
                }
                C0006d.d(rVar, iVar3, (e) objH3);
                p040q.h hVar = (p040q.h) l.m0(tVar);
                if (!z3) {
                    f = c0363e2.f5602e;
                } else if (hVar instanceof k) {
                    f = c0363e2.f5599b;
                } else if (hVar instanceof f) {
                    f = c0363e2.f5601d;
                } else {
                    f = hVar instanceof p040q.d ? c0363e2.f5600c : c0363e2.f5598a;
                }
                Object objH4 = rVar.H();
                if (objH4 == obj) {
                    objH4 = new C0245d(new E0.e(f), M.f3785b, null, 12);
                    rVar.Y(objH4);
                }
                C0245d c0245d = (C0245d) objH4;
                E0.e eVar = new E0.e(f);
                boolean zH = rVar.h(c0245d) | rVar.c(f) | (((i12 & 14) ^ 6) > 4 && rVar.g(z3)) | rVar.f(c0363e2) | rVar.h(hVar);
                Object objH5 = rVar.H();
                if (zH || objH5 == obj) {
                    j2 = j4;
                    objH5 = new C0362d(c0245d, f, z3, c0363e2, hVar, null);
                    rVar.Y(objH5);
                } else {
                    j2 = j4;
                }
                C0006d.d(rVar, eVar, (e) objH5);
                c0252k = c0245d.f3802c;
                r4 = 0;
            }
            rVar.q(r4);
            float f2 = c0252k != null ? ((E0.e) c0252k.f3828e.getValue()).f723d : (float) r4;
            C0364f c0364f = C0364f.f5603e;
            AtomicInteger atomicInteger = p041q0.i.f4544a;
            o oVarD = oVar.d(new AppendedSemanticsElement(c0364f, r4));
            long j5 = j2;
            K.a aVarB = K.f.b(956488494, new C0365g(j5, yVar2, aVar2), rVar);
            D d2 = C.f5508a;
            float f3 = ((float) r4) + ((E0.e) rVar.k(d2)).f723d;
            yVar3 = yVar2;
            C0006d.b(new C0042v0[]{AbstractC0371m.f5667a.a(new q(j5)), d2.a(new E0.e(f3))}, K.f.b(1279702876, new B(oVarD, i2, j3, f3, iVar3, z3, aVar, f2, aVarB), rVar), rVar, 56);
            c0359a2 = c0359aB;
            iVar4 = iVar2;
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new C0366h(aVar, oVar, z3, i2, c0359a2, c0363e2, yVar3, iVar4, aVar2, i3, i4);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x0087  */
    /* JADX WARN: Code duplicated, block: B:58:0x00a6  */
    public static final void b(o oVar, float f, long j2, r rVar, int i2, int i3) {
        int i4;
        o oVar2;
        boolean z2;
        boolean z3;
        Object objH;
        rVar.R(75144485);
        int i5 = i3 & 1;
        if (i5 != 0) {
            i4 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            i4 = (rVar.f(oVar) ? 4 : 2) | i2;
        } else {
            i4 = i2;
        }
        if ((i2 & 48) == 0) {
            i4 |= rVar.c(f) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i4 |= rVar.e(j2) ? 256 : 128;
        }
        if ((i4 & 147) == 146 && rVar.y()) {
            rVar.L();
            oVar2 = oVar;
        } else {
            rVar.N();
            if ((i2 & 1) == 0 || rVar.x()) {
                if (i5 != 0) {
                    oVar2 = O.l.f1545a;
                }
                rVar.r();
                o oVarB = c.b(oVar2.d(c.f2112a), f);
                boolean z4 = true;
                if ((i4 & 112) == 32) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if ((((i4 & 896) ^ 384) > 256 || !rVar.e(j2)) && (i4 & 384) != 256) {
                }
                z3 = z2 | z4;
                objH = rVar.H();
                if (z3 || objH == C0024m.f475a) {
                    objH = new p(f, j2);
                    rVar.Y(objH);
                }
                AbstractC0278w.a(oVarB, (v1.c) objH, rVar, 0);
            } else {
                rVar.L();
            }
            oVar2 = oVar;
            rVar.r();
            o oVarB2 = c.b(oVar2.d(c.f2112a), f);
            boolean z5 = true;
            if ((i4 & 112) == 32) {
                z2 = true;
            } else {
                z2 = false;
            }
            z5 = ((i4 & 896) ^ 384) > 256 ? false : false;
            z3 = z2 | z5;
            objH = rVar.H();
            if (z3) {
                objH = new p(f, j2);
                rVar.Y(objH);
            } else {
                objH = new p(f, j2);
                rVar.Y(objH);
            }
            AbstractC0278w.a(oVarB2, (v1.c) objH, rVar, 0);
        }
        C0046x0 c0046x0S = rVar.s();
        if (c0046x0S != null) {
            c0046x0S.f578d = new q(oVar2, f, j2, i2, i3);
        }
    }

    public static C0367i c(r rVar) {
        return (C0367i) rVar.k(AbstractC0369k.f5664a);
    }
}
