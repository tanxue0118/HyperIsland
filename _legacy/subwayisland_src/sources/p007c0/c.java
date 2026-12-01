package p007c0;

/* JADX INFO: loaded from: classes.dex */
public final class c extends p1.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f2366g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d f2367h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f2368i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(d dVar, p1.c cVar) {
        super(cVar);
        this.f2367h = dVar;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f2366g = obj;
        this.f2368i |= Integer.MIN_VALUE;
        return this.f2367h.b(0L, this);
    }
}
