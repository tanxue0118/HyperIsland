package p054x;

import C.C0024m;
import C.r;
import O.o;
import v1.a;
import v1.c;
import v1.f;
import w1.j;

/* JADX INFO: renamed from: x.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0337i extends j implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f5306e;
    public final /* synthetic */ boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0337i(a aVar, boolean z2) {
        super(3);
        this.f5306e = aVar;
        this.f = z2;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        o oVar = (o) obj;
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.Q(-196777734);
        long j2 = ((h0) rVar.k(i0.f5307a)).f5304a;
        boolean zE = rVar.e(j2);
        a aVar = this.f5306e;
        boolean zF = zE | rVar.f(aVar);
        boolean z2 = this.f;
        boolean zG = zF | rVar.g(z2);
        Object objH = rVar.H();
        if (zG || objH == C0024m.f475a) {
            objH = new C0336h(j2, aVar, z2);
            rVar.Y(objH);
        }
        o oVarB = androidx.compose.ui.draw.a.b(oVar, (c) objH);
        rVar.q(false);
        return oVarB;
    }
}
