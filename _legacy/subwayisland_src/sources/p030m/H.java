package p030m;

import I1.i;
import p025j1.l;
import v1.c;
import w1.j;
import w1.t;

/* JADX INFO: loaded from: classes.dex */
public final class H extends j implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f3759e;
    public final /* synthetic */ Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0247f f3760g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ p f3761h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0252k f3762i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ float f3763j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ c f3764k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(t tVar, Object obj, InterfaceC0247f interfaceC0247f, p pVar, C0252k c0252k, float f, c cVar) {
        super(1);
        this.f3759e = tVar;
        this.f = obj;
        this.f3760g = interfaceC0247f;
        this.f3761h = pVar;
        this.f3762i = c0252k;
        this.f3763j = f;
        this.f3764k = cVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        InterfaceC0247f interfaceC0247f = this.f3760g;
        i iVarI = interfaceC0247f.i();
        Object objD = interfaceC0247f.d();
        G g2 = new G(this.f3762i, 0);
        C0250i c0250i = new C0250i(this.f, iVarI, this.f3761h, jLongValue, objD, jLongValue, g2);
        AbstractC0246e.e(c0250i, jLongValue, this.f3763j, this.f3760g, this.f3762i, this.f3764k);
        this.f3759e.f5165d = c0250i;
        return l.f3281a;
    }
}
