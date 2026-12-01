package I1;

import F1.InterfaceC0075w;

/* JADX INFO: loaded from: classes.dex */
public final class r extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f1175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0084e f1176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ G f1177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ Float f1178l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(D d2, InterfaceC0084e interfaceC0084e, G g2, Float f, p035n1.d dVar) {
        super(2, dVar);
        this.f1175i = d2;
        this.f1176j = interfaceC0084e;
        this.f1177k = g2;
        this.f1178l = f;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        return new r(this.f1175i, this.f1176j, this.f1177k, this.f1178l, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((r) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x005e A[RETURN] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1174h;
        p025j1.l lVar = p025j1.l.f3281a;
        InterfaceC0084e interfaceC0084e = this.f1176j;
        G g2 = this.f1177k;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    p000a.a.V(obj);
                    this.f1174h = 3;
                    if (interfaceC0084e.f(g2, this) == aVar) {
                        return aVar;
                    }
                } else if (i2 != 3 && i2 != 4) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            p000a.a.V(obj);
        } else {
            p000a.a.V(obj);
            A a2 = z.f1206a;
            D d2 = this.f1175i;
            if (d2 == a2) {
                this.f1174h = 1;
                if (interfaceC0084e.f(g2, this) == aVar) {
                    return aVar;
                }
            } else if (d2 == z.f1207b) {
                J1.y yVarG = g2.g();
                p pVar = new p(2, null);
                this.f1174h = 2;
                if (w.d(yVarG, pVar, this) == aVar) {
                    return aVar;
                }
                this.f1174h = 3;
                if (interfaceC0084e.f(g2, this) == aVar) {
                    return aVar;
                }
            } else {
                J1.y yVarG2 = g2.g();
                B b2 = new B(d2, null);
                int i3 = l.f1155a;
                p035n1.j jVar = p035n1.j.f4096d;
                InterfaceC0084e interfaceC0084eB = w.b(w.b(new i(new J1.n(b2, yVarG2, jVar, -2, 1), 0, new C(2, null))));
                q qVar = new q(interfaceC0084e, g2, this.f1178l, null);
                this.f1174h = 4;
                Object objF = new J1.n(new k(qVar, null), interfaceC0084eB, jVar, -2, 1).k(jVar, 0, 1).f(J1.r.f1269d, this);
                if (objF != aVar) {
                    objF = lVar;
                }
                if (objF != aVar) {
                    objF = lVar;
                }
                if (objF == aVar) {
                    return aVar;
                }
            }
        }
        return lVar;
    }
}
