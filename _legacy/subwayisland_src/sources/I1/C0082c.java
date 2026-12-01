package I1;

/* JADX INFO: renamed from: I1.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0082c implements InterfaceC0085f {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1133d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1134e;
    public final Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f1135g;

    public C0082c(C0083d c0083d, w1.t tVar, InterfaceC0085f interfaceC0085f) {
        this.f = c0083d;
        this.f1135g = tVar;
        this.f1134e = interfaceC0085f;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x002e  */
    /* JADX WARN: Code duplicated, block: B:36:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:61:? A[RETURN, SYNTHETIC] */
    @Override // I1.InterfaceC0085f
    public final Object a(Object obj, p035n1.d dVar) throws Throwable {
        C0081b c0081b;
        j jVar;
        switch (this.f1133d) {
            case 0:
                if (dVar instanceof C0081b) {
                    c0081b = (C0081b) dVar;
                    int i2 = c0081b.f1132i;
                    if ((i2 & Integer.MIN_VALUE) != 0) {
                        c0081b.f1132i = i2 - Integer.MIN_VALUE;
                    } else {
                        c0081b = new C0081b(this, dVar);
                    }
                } else {
                    c0081b = new C0081b(this, dVar);
                }
                Object obj2 = c0081b.f1130g;
                o1.a aVar = o1.a.f4158d;
                int i3 = c0081b.f1132i;
                p025j1.l lVar = p025j1.l.f3281a;
                if (i3 == 0) {
                    p000a.a.V(obj2);
                    ((C0083d) this.f).getClass();
                    w1.t tVar = (w1.t) this.f1135g;
                    Object obj3 = tVar.f5165d;
                    if (obj3 == J1.c.f1234b || !((Boolean) C0087h.f1143e.g(obj3, obj)).booleanValue()) {
                        tVar.f5165d = obj;
                        c0081b.f1132i = 1;
                        if (((InterfaceC0085f) this.f1134e).a(obj, c0081b) == aVar) {
                            return aVar;
                        }
                    }
                } else {
                    if (i3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    p000a.a.V(obj2);
                }
                return lVar;
            case 1:
                if (dVar instanceof j) {
                    jVar = (j) dVar;
                    int i4 = jVar.f1150k;
                    if ((i4 & Integer.MIN_VALUE) != 0) {
                        jVar.f1150k = i4 - Integer.MIN_VALUE;
                    } else {
                        jVar = new j(this, dVar);
                    }
                } else {
                    jVar = new j(this, dVar);
                }
                Object objG = jVar.f1148i;
                o1.a aVar2 = o1.a.f4158d;
                int i5 = jVar.f1150k;
                p025j1.l lVar2 = p025j1.l.f3281a;
                if (i5 != 0) {
                    if (i5 != 1) {
                        if (i5 == 2) {
                            obj = jVar.f1147h;
                            this = jVar.f1146g;
                            p000a.a.V(objG);
                            if (!((Boolean) objG).booleanValue()) {
                                ((w1.p) this.f).f5161d = true;
                                jVar.f1146g = null;
                                jVar.f1147h = null;
                                jVar.f1150k = 3;
                                if (((InterfaceC0085f) this.f1134e).a(obj, jVar) == aVar2) {
                                    return aVar2;
                                }
                            }
                        } else if (i5 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                    }
                    p000a.a.V(objG);
                } else {
                    p000a.a.V(objG);
                    if (((w1.p) this.f).f5161d) {
                        jVar.f1150k = 1;
                        if (((InterfaceC0085f) this.f1134e).a(obj, jVar) == aVar2) {
                            return aVar2;
                        }
                    } else {
                        jVar.f1146g = this;
                        jVar.f1147h = obj;
                        jVar.f1150k = 2;
                        objG = ((C) this.f1135g).g(obj, jVar);
                        if (objG == aVar2) {
                            return aVar2;
                        }
                        if (!((Boolean) objG).booleanValue()) {
                            ((w1.p) this.f).f5161d = true;
                            jVar.f1146g = null;
                            jVar.f1147h = null;
                            jVar.f1150k = 3;
                            if (((InterfaceC0085f) this.f1134e).a(obj, jVar) == aVar2) {
                                return aVar2;
                            }
                        }
                    }
                }
                return lVar2;
            default:
                Object objA = J1.c.a((p035n1.i) this.f, obj, this.f1135g, (J1.z) this.f1134e, dVar);
                return objA == o1.a.f4158d ? objA : p025j1.l.f3281a;
        }
    }

    public C0082c(w1.p pVar, InterfaceC0085f interfaceC0085f, C c2) {
        this.f = pVar;
        this.f1134e = interfaceC0085f;
        this.f1135g = c2;
    }

    public C0082c(InterfaceC0085f interfaceC0085f, p035n1.i iVar) {
        this.f = iVar;
        this.f1135g = K1.a.l(iVar);
        this.f1134e = new J1.z(interfaceC0085f, null);
    }
}
