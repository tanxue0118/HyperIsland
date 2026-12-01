package M;

/* JADX INFO: loaded from: classes.dex */
public final class o extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1417e;
    public final /* synthetic */ w1.j f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public o(int i2, v1.c cVar) {
        super(1);
        this.f1417e = i2;
        switch (i2) {
            case 1:
                this.f = (w1.j) cVar;
                super(1);
                break;
            default:
                this.f = (w1.j) cVar;
                break;
        }
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [v1.c, w1.j] */
    /* JADX WARN: Type inference failed for: r2v5, types: [v1.c, w1.j] */
    @Override // v1.c
    public final Object j(Object obj) {
        switch (this.f1417e) {
            case 0:
                h hVar = (h) this.f.j((m) obj);
                synchronized (p.f1419b) {
                    p.f1420c = p.f1420c.e(hVar.d());
                }
                return hVar;
            default:
                return this.f.j(Long.valueOf(((Number) obj).longValue()));
        }
    }
}
