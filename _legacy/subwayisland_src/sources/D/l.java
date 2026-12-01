package D;

import C.C0004c;
import C.C0006d;
import C.C0034r0;
import C.C0043w;
import C.C0046x0;
import C.I0;
import C.O0;
import java.util.ArrayList;
import p024j0.C0190z;
import p024j0.H;
import p027k0.C0234w;

/* JADX INFO: loaded from: classes.dex */
public final class l extends A {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final l f634e;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final l f635g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f636c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static final l f633d = new l(1, 2, 0);
    public static final l f = new l(1, 2, 2);

    static {
        int i2 = 1;
        f634e = new l(i2, i2, 1);
        int i3 = 1;
        f635g = new l(i3, i3, 3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ l(int i2, int i3, int i4) {
        super(i2, i3);
        this.f636c = i4;
    }

    @Override // D.A
    public final void a(B b2, A0.o oVar, O0 o2, C0043w c0043w) {
        int iC;
        int iO;
        switch (this.f636c) {
            case 0:
                Object objD = ((v1.a) b2.b(0)).d();
                C0004c c0004c = (C0004c) b2.b(1);
                b2.a(0);
                w1.i.c(oVar, "null cannot be cast to non-null type androidx.compose.runtime.Applier<kotlin.Any?>");
                c0004c.getClass();
                o2.L(o2.c(c0004c), objD);
                oVar.getClass();
                oVar.d(objD);
                return;
            case 1:
                C0004c c0004c2 = (C0004c) b2.b(0);
                int iA = b2.a(0);
                oVar.t();
                c0004c2.getClass();
                int iP = o2.p(o2.c(c0004c2));
                Object obj = C0006d.k(o2.f373b, iP) ? o2.f374c[o2.g(o2.f(o2.f373b, iP))] : null;
                oVar.getClass();
                C0190z c0190z = (C0190z) obj;
                C0190z c0190z2 = (C0190z) oVar.f42c;
                c0190z2.getClass();
                if (!(c0190z.f3256k == null)) {
                    StringBuilder sb = new StringBuilder("Cannot insert ");
                    sb.append(c0190z);
                    sb.append(" because it already has a parent. This tree: ");
                    sb.append(c0190z2.h(0));
                    sb.append(" Other tree: ");
                    C0190z c0190z3 = c0190z.f3256k;
                    sb.append(c0190z3 != null ? c0190z3.h(0) : null);
                    p000a.a.T(sb.toString());
                    throw null;
                }
                if (c0190z.f3257l != null) {
                    p000a.a.T("Cannot insert " + c0190z + " because it already has an owner. This tree: " + c0190z2.h(0) + " Other tree: " + c0190z.h(0));
                    throw null;
                }
                c0190z.f3256k = c0190z2;
                I1.i iVar = c0190z2.f3253h;
                ((E.d) iVar.f1145e).a(iA, c0190z);
                ((C0034r0) iVar.f).d();
                c0190z2.E();
                if (c0190z.f3250d) {
                    c0190z2.f3252g++;
                }
                c0190z2.z();
                C0234w c0234w = c0190z2.f3257l;
                if (c0234w != null) {
                    c0190z.d(c0234w);
                }
                if (c0190z.f3239A.f3092m > 0) {
                    H h2 = c0190z2.f3239A;
                    h2.b(h2.f3092m + 1);
                    return;
                }
                return;
            case 2:
                Object objB = b2.b(0);
                C0004c c0004c3 = (C0004c) b2.b(1);
                int iA2 = b2.a(0);
                if (objB instanceof I0) {
                    ((ArrayList) c0043w.f549c).add(((I0) objB).f331a);
                }
                int iC2 = o2.c(c0004c3);
                int iG = o2.g(o2.E(iC2, iA2));
                Object[] objArr = o2.f374c;
                Object obj2 = objArr[iG];
                objArr[iG] = objB;
                if (!(obj2 instanceof I0)) {
                    if (obj2 instanceof C0046x0) {
                        ((C0046x0) obj2).d();
                        return;
                    }
                    return;
                }
                int iO2 = o2.o() - o2.E(iC2, iA2);
                I0 i2 = (I0) obj2;
                C0004c c0004c4 = i2.f332b;
                if (c0004c4 == null || !c0004c4.a()) {
                    iC = -1;
                    iO = -1;
                } else {
                    iC = o2.c(c0004c4);
                    iO = o2.o() - o2.f(o2.f373b, o2.p(o2.q(iC) + iC));
                }
                c0043w.h(i2.f331a, iO2, iC, iO);
                return;
            default:
                Object objB2 = b2.b(0);
                int iA3 = b2.a(0);
                if (objB2 instanceof I0) {
                    ((ArrayList) c0043w.f549c).add(((I0) objB2).f331a);
                }
                int iG2 = o2.g(o2.E(o2.f390t, iA3));
                Object[] objArr2 = o2.f374c;
                Object obj3 = objArr2[iG2];
                objArr2[iG2] = objB2;
                if (obj3 instanceof I0) {
                    c0043w.h(((I0) obj3).f331a, o2.o() - o2.E(o2.f390t, iA3), -1, -1);
                    return;
                } else {
                    if (obj3 instanceof C0046x0) {
                        ((C0046x0) obj3).d();
                        return;
                    }
                    return;
                }
        }
    }

    @Override // D.A
    public final String b(int i2) {
        switch (this.f636c) {
            case 0:
                return p028k1.w.x(i2, 0) ? "insertIndex" : super.b(i2);
            case 1:
                return p028k1.w.x(i2, 0) ? "insertIndex" : super.b(i2);
            case 2:
                return p028k1.w.x(i2, 0) ? "groupSlotIndex" : super.b(i2);
            default:
                return p028k1.w.x(i2, 0) ? "groupSlotIndex" : super.b(i2);
        }
    }

    @Override // D.A
    public final String c(int i2) {
        switch (this.f636c) {
            case 0:
                if (p000a.a.l(i2, 0)) {
                    return "factory";
                }
                return p000a.a.l(i2, 1) ? "groupAnchor" : super.c(i2);
            case 1:
                return p000a.a.l(i2, 0) ? "groupAnchor" : super.c(i2);
            case 2:
                if (p000a.a.l(i2, 0)) {
                    return "value";
                }
                return p000a.a.l(i2, 1) ? "anchor" : super.c(i2);
            default:
                return p000a.a.l(i2, 0) ? "value" : super.c(i2);
        }
    }
}
