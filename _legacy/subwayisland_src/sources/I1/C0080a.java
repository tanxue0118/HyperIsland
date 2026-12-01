package I1;

/* JADX INFO: renamed from: I1.a, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0080a extends p1.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public J1.t f1126g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public /* synthetic */ Object f1127h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ A0.i f1128i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f1129j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0080a(A0.i iVar, p035n1.d dVar) {
        super(dVar);
        this.f1128i = iVar;
    }

    @Override // p1.a
    public final Object k(Object obj) {
        this.f1127h = obj;
        this.f1129j |= Integer.MIN_VALUE;
        return this.f1128i.f(null, this);
    }
}
