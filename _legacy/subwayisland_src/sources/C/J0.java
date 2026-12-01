package C;

import F1.AbstractC0077y;
import F1.InterfaceC0075w;

/* JADX INFO: loaded from: classes.dex */
public final class J0 extends p1.i implements v1.e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f338h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ v1.c f339i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public J0(v1.c cVar, p035n1.d dVar) {
        super(2, dVar);
        this.f339i = cVar;
    }

    @Override // p1.a
    public final p035n1.d b(Object obj, p035n1.d dVar) {
        return new J0(this.f339i, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((J0) b((InterfaceC0075w) obj, (p035n1.d) obj2)).k(p025j1.l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f338h;
        if (i2 == 0) {
            p000a.a.V(obj);
            this.f338h = 1;
            if (AbstractC0077y.d(16L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return this.f339i.j(new Long(System.nanoTime()));
    }
}
