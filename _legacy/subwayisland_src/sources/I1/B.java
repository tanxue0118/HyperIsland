package I1;

import F1.AbstractC0077y;

/* JADX INFO: loaded from: classes.dex */
public final class B extends p1.i implements v1.f {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f1108h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ InterfaceC0085f f1109i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ int f1110j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ D f1111k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B(D d2, p035n1.d dVar) {
        super(3, dVar);
        this.f1111k = d2;
    }

    @Override // v1.f
    public final Object f(Object obj, Object obj2, Object obj3) {
        int iIntValue = ((Number) obj2).intValue();
        B b2 = new B(this.f1111k, (p035n1.d) obj3);
        b2.f1109i = (InterfaceC0085f) obj;
        b2.f1110j = iIntValue;
        return b2.k(p025j1.l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x005f  */
    /* JADX WARN: Code duplicated, block: B:28:0x006b A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:31:0x0078 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        InterfaceC0085f interfaceC0085f;
        y yVar;
        long j2;
        y yVar2;
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f1108h;
        D d2 = this.f1111k;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    interfaceC0085f = this.f1109i;
                    p000a.a.V(obj);
                    if (d2.f1114b > 0) {
                        yVar = y.f1204e;
                        this.f1109i = interfaceC0085f;
                        this.f1108h = 3;
                        if (interfaceC0085f.a(yVar, this) == aVar) {
                            return aVar;
                        }
                        j2 = d2.f1114b;
                        this.f1109i = interfaceC0085f;
                        this.f1108h = 4;
                        if (AbstractC0077y.d(j2, this) == aVar) {
                            return aVar;
                        }
                    }
                } else if (i2 == 3) {
                    interfaceC0085f = this.f1109i;
                    p000a.a.V(obj);
                    j2 = d2.f1114b;
                    this.f1109i = interfaceC0085f;
                    this.f1108h = 4;
                    if (AbstractC0077y.d(j2, this) == aVar) {
                        return aVar;
                    }
                } else if (i2 == 4) {
                    interfaceC0085f = this.f1109i;
                    p000a.a.V(obj);
                } else if (i2 != 5) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                yVar2 = y.f;
                this.f1109i = null;
                this.f1108h = 5;
                if (interfaceC0085f.a(yVar2, this) == aVar) {
                    return aVar;
                }
            }
            p000a.a.V(obj);
        } else {
            p000a.a.V(obj);
            interfaceC0085f = this.f1109i;
            if (this.f1110j > 0) {
                y yVar3 = y.f1203d;
                this.f1108h = 1;
                if (interfaceC0085f.a(yVar3, this) == aVar) {
                    return aVar;
                }
            } else {
                long j3 = d2.f1113a;
                this.f1109i = interfaceC0085f;
                this.f1108h = 2;
                if (AbstractC0077y.d(j3, this) == aVar) {
                    return aVar;
                }
                if (d2.f1114b > 0) {
                    yVar = y.f1204e;
                    this.f1109i = interfaceC0085f;
                    this.f1108h = 3;
                    if (interfaceC0085f.a(yVar, this) == aVar) {
                        return aVar;
                    }
                    j2 = d2.f1114b;
                    this.f1109i = interfaceC0085f;
                    this.f1108h = 4;
                    if (AbstractC0077y.d(j2, this) == aVar) {
                        return aVar;
                    }
                }
                yVar2 = y.f;
                this.f1109i = null;
                this.f1108h = 5;
                if (interfaceC0085f.a(yVar2, this) == aVar) {
                    return aVar;
                }
            }
        }
        return p025j1.l.f3281a;
    }
}
