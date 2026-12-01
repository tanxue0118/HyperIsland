package I1;

/* JADX INFO: renamed from: I1.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0081b extends p1.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f1130g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ C0082c f1131h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f1132i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0081b(C0082c c0082c, p035n1.d dVar) {
        super(dVar);
        this.f1131h = c0082c;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f1130g = obj;
        this.f1132i |= Integer.MIN_VALUE;
        return this.f1131h.a(null, this);
    }
}
