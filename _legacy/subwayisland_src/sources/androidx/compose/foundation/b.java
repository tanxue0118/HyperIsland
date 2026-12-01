package androidx.compose.foundation;

import C.C0024m;
import C.r;
import O.l;
import O.o;
import p033n.Q;
import p040q.i;
import v1.f;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class b extends j implements f {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Q f2073e;
    public final /* synthetic */ boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f2074g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p041q0.e f2075h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v1.a f2076i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(Q q2, boolean z2, String str, p041q0.e eVar, v1.a aVar) {
        super(3);
        this.f2073e = q2;
        this.f = z2;
        this.f2074g = str;
        this.f2075h = eVar;
        this.f2076i = aVar;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        r rVar = (r) obj2;
        ((Number) obj3).intValue();
        rVar.Q(-1525724089);
        Object objH = rVar.H();
        if (objH == C0024m.f475a) {
            objH = new i();
            rVar.Y(objH);
        }
        i iVar = (i) objH;
        o oVarD = d.a(l.f1545a, iVar, this.f2073e).d(new ClickableElement(iVar, null, this.f, this.f2074g, this.f2075h, this.f2076i));
        rVar.q(false);
        return oVarD;
    }
}
