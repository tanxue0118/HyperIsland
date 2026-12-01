package W;

/* JADX INFO: loaded from: classes.dex */
public final class q extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1899e;
    public final /* synthetic */ r f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q(r rVar, int i2) {
        super(1);
        this.f1899e = i2;
        this.f = rVar;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f1899e) {
            case 0:
                double dDoubleValue = ((Number) obj).doubleValue();
                r rVar = this.f;
                return Double.valueOf(rVar.f1910n.a(p004b0.c.q(dDoubleValue, rVar.f1902e, rVar.f)));
            default:
                double dDoubleValue2 = ((Number) obj).doubleValue();
                r rVar2 = this.f;
                return Double.valueOf(p004b0.c.q(rVar2.f1907k.a(dDoubleValue2), rVar2.f1902e, rVar2.f));
        }
    }
}
