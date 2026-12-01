package p054x;

import o1.a;
import p010d0.D;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class H extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5190h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f5191i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0352y f5192j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public H(C0352y c0352y, d dVar) {
        super(2, dVar);
        this.f5192j = c0352y;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        H h2 = new H(this.f5192j, dVar);
        h2.f5191i = obj;
        return h2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((H) b((D) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f5190h;
        if (i2 == 0) {
            p000a.a.V(obj);
            D d2 = (D) this.f5191i;
            G g2 = new G(this.f5192j, null);
            this.f5190h = 1;
            if (d2.v0(g2, this) == aVar) {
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
