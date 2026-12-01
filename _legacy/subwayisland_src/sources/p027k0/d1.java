package p027k0;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class d1 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3507h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ f1 f3508i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d1(f1 f1Var, d dVar) {
        super(2, dVar);
        this.f3508i = f1Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new d1(this.f3508i, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((d1) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3507h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            C0234w c0234w = this.f3508i.f3515d;
            this.f3507h = 1;
            Object objE = c0234w.f3663q.e(this);
            if (objE != aVar) {
                objE = lVar;
            }
            if (objE == aVar) {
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
