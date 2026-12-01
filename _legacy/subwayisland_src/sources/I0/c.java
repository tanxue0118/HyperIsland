package I0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f1045e;
    public final /* synthetic */ v1.a f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ A f1046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f1047h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ E0.j f1048i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(x xVar, v1.a aVar, A a2, String str, E0.j jVar) {
        super(1);
        this.f1045e = xVar;
        this.f = aVar;
        this.f1046g = a2;
        this.f1047h = str;
        this.f1048i = jVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        x xVar = this.f1045e;
        xVar.f1097q.addView(xVar, xVar.f1098r);
        xVar.i(this.f, this.f1046g, this.f1047h, this.f1048i);
        return new b(0, xVar);
    }
}
