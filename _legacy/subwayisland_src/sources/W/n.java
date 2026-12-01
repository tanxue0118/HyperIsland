package W;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class n implements j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ r f1894b;

    public /* synthetic */ n(r rVar, int i2) {
        this.f1893a = i2;
        this.f1894b = rVar;
    }

    @Override // W.j
    public final double a(double d2) {
        switch (this.f1893a) {
            case 0:
                r rVar = this.f1894b;
                return p004b0.c.q(rVar.f1907k.a(d2), rVar.f1902e, rVar.f);
            default:
                r rVar2 = this.f1894b;
                return rVar2.f1910n.a(p004b0.c.q(d2, rVar2.f1902e, rVar2.f));
        }
    }
}
