package J1;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1239h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f1240i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ h f1241j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(h hVar, p035n1.d dVar) {
        super(2, dVar);
        this.f1241j = hVar;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        f fVar = new f(this.f1241j, dVar);
        fVar.f1240i = obj;
        return fVar;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((f) b((H1.o) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1239h;
        p025j1.l lVar = p025j1.l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            H1.o oVar = (H1.o) this.f1240i;
            this.f1239h = 1;
            h hVar = this.f1241j;
            hVar.getClass();
            Object objC = hVar.c(new w(oVar), this);
            if (objC != aVar) {
                objC = lVar;
            }
            if (objC == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return lVar;
    }
}
