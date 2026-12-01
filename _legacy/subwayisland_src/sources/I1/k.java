package I1;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p1.i implements v1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1151h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ InterfaceC0085f f1152i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ Object f1153j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ q f1154k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(q qVar, p035n1.d dVar) {
        super(3, dVar);
        this.f1154k = qVar;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        k kVar = new k(this.f1154k, (p035n1.d) obj3);
        kVar.f1152i = (InterfaceC0085f) obj;
        kVar.f1153j = obj2;
        return kVar.k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        InterfaceC0085f interfaceC0085f;
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1151h;
        if (i2 != 0) {
            if (i2 == 1) {
                interfaceC0085f = this.f1152i;
                p000a.a.V(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            return p025j1.l.f3281a;
        }
        p000a.a.V(obj);
        interfaceC0085f = this.f1152i;
        Object obj2 = this.f1153j;
        this.f1152i = interfaceC0085f;
        this.f1151h = 1;
        obj = this.f1154k.g(obj2, this);
        if (obj == aVar) {
            return aVar;
        }
        this.f1152i = null;
        this.f1151h = 2;
        if (interfaceC0085f.a(obj, this) == aVar) {
            return aVar;
        }
        return p025j1.l.f3281a;
    }
}
