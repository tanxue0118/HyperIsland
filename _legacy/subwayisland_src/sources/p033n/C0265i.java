package p033n;

import C.G;
import F1.AbstractC0077y;
import o1.a;
import p010d0.D;
import p025j1.l;
import p035n1.d;
import p038p.A0;
import p038p.P;
import p038p.r0;
import p038p.y0;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: n.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0265i extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f3990h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f3991i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ C0281z f3992j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0265i(C0281z c0281z, d dVar) {
        super(2, dVar);
        this.f3992j = c0281z;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0265i c0265i = new C0265i(this.f3992j, dVar);
        c0265i.f3991i = obj;
        return c0265i;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0265i) b((D) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f3990h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            D d2 = (D) this.f3991i;
            this.f3990h = 1;
            C0281z c0281z = this.f3992j;
            c0281z.getClass();
            C0280y c0280y = new C0280y(c0281z, null);
            G g2 = new G(22, c0281z);
            r0 r0Var = A0.f4170a;
            Object objC = AbstractC0077y.c(new y0(d2, c0280y, g2, new P(d2), null), this);
            if (objC != aVar) {
                objC = lVar;
            }
            if (objC != aVar) {
                objC = lVar;
            }
            if (objC == aVar) {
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
