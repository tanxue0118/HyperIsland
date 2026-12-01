package p033n;

import C.C0024m;
import C.r;
import O.l;
import O.o;
import androidx.compose.foundation.d;
import p040q.i;
import p041q0.e;
import v1.a;
import v1.f;
import w1.j;

/* JADX INFO: renamed from: n.x, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0279x extends j implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f4062e;
    public final /* synthetic */ String f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f4063g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ a f4064h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0279x(boolean z2, String str, e eVar, a aVar) {
        super(3);
        this.f4062e = z2;
        this.f = str;
        this.f4063g = eVar;
        this.f4064h = aVar;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        i iVar;
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.Q(-756081143);
        Q q2 = (Q) rVar.k(d.f2077a);
        if (q2 instanceof W) {
            rVar.Q(617140216);
            rVar.q(false);
            iVar = null;
        } else {
            rVar.Q(617248189);
            Object objH = rVar.H();
            if (objH == C0024m.f475a) {
                objH = new i();
                rVar.Y(objH);
            }
            iVar = (i) objH;
            rVar.q(false);
        }
        i iVar2 = iVar;
        o oVarC = androidx.compose.foundation.a.c(l.f1545a, iVar2, q2, this.f4062e, this.f, this.f4063g, this.f4064h);
        rVar.q(false);
        return oVarC;
    }
}
