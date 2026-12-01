package androidx.compose.foundation;

import C.C0024m;
import C.r;
import I1.i;
import O.o;
import android.content.Context;
import p027k0.X;
import p033n.B;
import p033n.C0269m;
import p033n.e0;
import p033n.f0;
import p033n.g0;
import p033n.h0;
import p033n.n0;
import p038p.M;
import v1.f;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class e extends j implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f2078e;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ i f2079g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f2080h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(n0 n0Var, boolean z2, i iVar, boolean z3) {
        super(3);
        this.f2078e = n0Var;
        this.f = z2;
        this.f2079g = iVar;
        this.f2080h = z3;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        h0 h0Var;
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.Q(1478351300);
        n0 n0Var = this.f2078e;
        boolean z2 = this.f;
        i iVar = this.f2079g;
        boolean z3 = this.f2080h;
        ScrollSemanticsElement scrollSemanticsElement = new ScrollSemanticsElement(n0Var, z2, iVar, z3);
        M m2 = M.f4233d;
        p040q.i iVar2 = n0Var.f4021c;
        Context context = (Context) rVar.k(X.f3447b);
        f0 f0Var = (f0) rVar.k(g0.f3988a);
        if (f0Var != null) {
            rVar.Q(1586021609);
            boolean zF = rVar.f(context) | rVar.f(f0Var);
            Object objH = rVar.H();
            if (zF || objH == C0024m.f475a) {
                objH = new C0269m(context, f0Var);
                rVar.Y(objH);
            }
            h0Var = (C0269m) objH;
            rVar.q(false);
        } else {
            rVar.Q(1586120933);
            rVar.q(false);
            h0Var = e0.f;
        }
        o oVarD = scrollSemanticsElement.d(B.f3878b).d(h0Var.d());
        o oVarD2 = androidx.compose.foundation.gestures.a.b(oVarD, n0Var, m2, h0Var, z3, !z2, iVar, iVar2, null).d(new ScrollingLayoutElement(n0Var, z2));
        rVar.q(false);
        return oVarD2;
    }
}
