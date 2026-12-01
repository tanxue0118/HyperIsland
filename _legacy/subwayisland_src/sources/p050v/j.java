package p050v;

import F1.InterfaceC0075w;
import o1.a;
import p010d0.D;
import p025j1.l;
import p032m1.b;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class j extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4974h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f4975i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f4976j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(D d2, q qVar, d dVar) {
        super(2, dVar);
        this.f4975i = d2;
        this.f4976j = qVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new j(this.f4975i, this.f4976j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((j) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4974h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            this.f4974h = 1;
            Object objD = b.d(this.f4975i, new o(this.f4976j, null), this);
            if (objD != aVar) {
                objD = lVar;
            }
            if (objD == aVar) {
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
