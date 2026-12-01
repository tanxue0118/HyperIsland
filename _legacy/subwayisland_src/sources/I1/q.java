package I1;

/* JADX INFO: loaded from: classes.dex */
public final class q extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1169h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1170i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0084e f1171j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ G f1172k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Float f1173l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(InterfaceC0084e interfaceC0084e, G g2, Float f, p035n1.d dVar) {
        super(2, dVar);
        this.f1171j = interfaceC0084e;
        this.f1172k = g2;
        this.f1173l = f;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        q qVar = new q(this.f1171j, this.f1172k, this.f1173l, dVar);
        qVar.f1170i = obj;
        return qVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((q) b((y) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1169h;
        if (i2 == 0) {
            p000a.a.V(obj);
            int iOrdinal = ((y) this.f1170i).ordinal();
            G g2 = this.f1172k;
            if (iOrdinal == 0) {
                this.f1169h = 1;
                if (this.f1171j.f(g2, this) == aVar) {
                    return aVar;
                }
            } else if (iOrdinal == 2) {
                K1.u uVar = w.f1198a;
                Float f = this.f1173l;
                if (f == uVar) {
                    throw new UnsupportedOperationException("MutableStateFlow.resetReplayCache is not supported");
                }
                g2.h(null, f);
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return p025j1.l.f3281a;
    }
}
