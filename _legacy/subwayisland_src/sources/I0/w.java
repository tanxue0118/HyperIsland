package I0;

/* JADX INFO: loaded from: classes.dex */
public final class w extends w1.j implements v1.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w1.s f1084e;
    public final /* synthetic */ x f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ E0.h f1085g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f1086h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f1087i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(w1.s sVar, x xVar, E0.h hVar, long j2, long j3) {
        super(0);
        this.f1084e = sVar;
        this.f = xVar;
        this.f1085g = hVar;
        this.f1086h = j2;
        this.f1087i = j3;
    }

    @Override // v1.a
    public final Object d() {
        x xVar = this.f;
        z positionProvider = xVar.getPositionProvider();
        E0.j parentLayoutDirection = xVar.getParentLayoutDirection();
        this.f1084e.f5164d = positionProvider.a(this.f1085g, this.f1086h, parentLayoutDirection, this.f1087i);
        return p025j1.l.f3281a;
    }
}
