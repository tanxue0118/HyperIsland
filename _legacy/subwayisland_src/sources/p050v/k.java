package p050v;

import C.C0;
import C.G;
import F1.InterfaceC0075w;
import o1.a;
import p010d0.D;
import p025j1.l;
import p032m1.b;
import p035n1.d;
import p038p.B;
import p038p.C0309x;
import p038p.C0310y;
import p038p.C0311z;
import p1.i;
import v1.e;
import w1.s;

/* JADX INFO: loaded from: classes.dex */
public final class k extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4977h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ D f4978i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q f4979j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(D d2, q qVar, d dVar) {
        super(2, dVar);
        this.f4978i = d2;
        this.f4979j = qVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new k(this.f4978i, this.f4979j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((k) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        int i2 = 0;
        a aVar = a.f4158d;
        int i3 = this.f4977h;
        l lVar = l.f3281a;
        if (i3 == 0) {
            p000a.a.V(obj);
            this.f4977h = 1;
            q qVar = this.f4979j;
            m mVar = new m(qVar, 0);
            n nVar = new n(qVar, 0);
            n nVar2 = new n(qVar, 1);
            C0 c2 = new C0(11, qVar);
            float f = B.f4171a;
            Object objD = b.d(this.f4978i, new C0311z(C0310y.f4422e, new s(), null, new C0309x(i2, mVar), c2, nVar2, new G(25, nVar), null), this);
            if (objD != aVar) {
                objD = lVar;
            }
            if (objD != aVar) {
                objD = lVar;
            }
            if (objD != aVar) {
                objD = lVar;
            }
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i3 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            p000a.a.V(obj);
        }
        return lVar;
    }
}
