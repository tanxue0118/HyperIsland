package Q;

/* JADX INFO: loaded from: classes.dex */
public final class d extends p1.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public e f1578g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public H1.a f1579h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1580i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ e f1581j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f1582k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(e eVar, p1.c cVar) {
        super(cVar);
        this.f1581j = eVar;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f1580i = obj;
        this.f1582k |= Integer.MIN_VALUE;
        return this.f1581j.e(this);
    }
}
