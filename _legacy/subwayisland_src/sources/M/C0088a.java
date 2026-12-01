package M;

/* JADX INFO: renamed from: M.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0088a extends w1.j implements v1.c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f1381e;
    public final /* synthetic */ v1.c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ v1.c f1382g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C0088a(v1.c cVar, v1.c cVar2, int i2) {
        super(1);
        this.f1381e = i2;
        this.f = cVar;
        this.f1382g = cVar2;
    }

    @Override // v1.c
    public final Object j(Object obj) {
        int i2;
        switch (this.f1381e) {
            case 0:
                m mVar = (m) obj;
                synchronized (p.f1419b) {
                    i2 = p.f1421d;
                    p.f1421d = i2 + 1;
                }
                return new C0090c(i2, mVar, this.f, this.f1382g);
            case 1:
                this.f.j(obj);
                this.f1382g.j(obj);
                return p025j1.l.f3281a;
            default:
                this.f.j(obj);
                this.f1382g.j(obj);
                return p025j1.l.f3281a;
        }
    }
}
