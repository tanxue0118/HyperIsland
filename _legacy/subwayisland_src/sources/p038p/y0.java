package p038p;

import C.G;
import F1.InterfaceC0075w;
import o1.a;
import p010d0.D;
import p025j1.l;
import p032m1.b;
import p033n.C0280y;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class y0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4423h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4424i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ D f4425j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0280y f4426k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ G f4427l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ P f4428m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y0(D d2, C0280y c0280y, G g2, P p2, d dVar) {
        super(2, dVar);
        this.f4425j = d2;
        this.f4426k = c0280y;
        this.f4427l = g2;
        this.f4428m = p2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        G g2 = this.f4427l;
        P p2 = this.f4428m;
        y0 y0Var = new y0(this.f4425j, this.f4426k, g2, p2, dVar);
        y0Var.f4424i = obj;
        return y0Var;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((y0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4423h;
        if (i2 == 0) {
            p000a.a.V(obj);
            x0 x0Var = new x0((InterfaceC0075w) this.f4424i, this.f4426k, this.f4427l, this.f4428m, null);
            this.f4423h = 1;
            if (b.d(this.f4425j, x0Var, this) == aVar) {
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
