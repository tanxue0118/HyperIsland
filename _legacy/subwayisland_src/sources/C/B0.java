package C;

import F1.InterfaceC0075w;

/* JADX INFO: loaded from: classes.dex */
public final class B0 extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f271h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f272i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ F0 f273j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0007d0 f274k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B0(F0 f1, InterfaceC0007d0 interfaceC0007d0, p035n1.d dVar) {
        super(2, dVar);
        this.f273j = f1;
        this.f274k = interfaceC0007d0;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        B0 b2 = new B0(this.f273j, this.f274k, dVar);
        b2.f272i = obj;
        return b2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((B0) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f271h;
        if (i2 != 0) {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
            return p025j1.l.f3281a;
        }
        p000a.a.V(obj);
        InterfaceC0075w interfaceC0075w = (InterfaceC0075w) this.f272i;
        this.f271h = 1;
        this.f273j.f(interfaceC0075w, this.f274k, this);
        return aVar;
    }
}
