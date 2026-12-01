package p033n;

import o1.a;
import p010d0.D;
import p025j1.l;
import p032m1.b;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.l, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0268l extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4005h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4006i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0269m f4007j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0268l(C0269m c0269m, d dVar) {
        super(2, dVar);
        this.f4007j = c0269m;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0268l c0268l = new C0268l(this.f4007j, dVar);
        c0268l.f4006i = obj;
        return c0268l;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0268l) b((D) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4005h;
        if (i2 == 0) {
            p000a.a.V(obj);
            D d2 = (D) this.f4006i;
            C0267k c0267k = new C0267k(this.f4007j, null);
            this.f4005h = 1;
            if (b.d(d2, c0267k, this) == aVar) {
                return aVar;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return l.f3281a;
    }
}
