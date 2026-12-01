package p033n;

import C.A0;
import F1.InterfaceC0075w;
import p024j0.X;
import p025j1.l;
import p035n1.d;
import p044s.a;
import p044s.f;
import p044s.g;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class K extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3905h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ L f3906i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public K(L l2, d dVar) {
        super(2, dVar);
        this.f3906i = l2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new K(this.f3906i, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((K) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0024  */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a gVar;
        Object objR;
        o1.a aVar = o1.a.f4158d;
        int i2 = this.f3905h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            this.f3905h = 1;
            L l2 = this.f3906i;
            if (l2.f1546d.f1557p) {
                X xK = p000a.a.K(l2);
                if (l2.f1546d.f1557p) {
                    gVar = (a) p000a.a.q(l2, f.f4695s);
                    if (gVar == null) {
                        gVar = new g(l2);
                    }
                } else {
                    gVar = null;
                }
                if (gVar == null || (objR = gVar.R(xK, new A0(null, 10, xK), this)) != aVar) {
                    objR = lVar;
                }
            } else {
                objR = lVar;
            }
            if (objR == aVar) {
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
