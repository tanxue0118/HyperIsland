package p038p;

import C.G;
import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import o1.a;
import p010d0.B;
import p010d0.j;
import p010d0.s;
import p025j1.l;
import p033n.C0280y;
import p033n.C0281z;
import p035n1.d;
import p1.h;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class x0 extends h implements e {
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ Object f4417g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0075w f4418h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ C0280y f4419i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ G f4420j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ P f4421k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(InterfaceC0075w interfaceC0075w, C0280y c0280y, G g2, P p2, d dVar) {
        super(dVar);
        this.f4418h = interfaceC0075w;
        this.f4419i = c0280y;
        this.f4420j = g2;
        this.f4421k = p2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        G g2 = this.f4420j;
        P p2 = this.f4421k;
        x0 x0Var = new x0(this.f4418h, this.f4419i, g2, p2, dVar);
        x0Var.f4417g = obj;
        return x0Var;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((x0) b((B) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0066  */
    /* JADX WARN: Code duplicated, block: B:22:0x006f  */
    /* JADX WARN: Code duplicated, block: B:24:0x0084  */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        B b2;
        s sVar;
        C0281z c0281z;
        a aVar = a.f4158d;
        int i2 = this.f;
        P p2 = this.f4421k;
        InterfaceC0075w interfaceC0075w = this.f4418h;
        if (i2 != 0) {
            if (i2 == 1) {
                b2 = (B) this.f4417g;
                p000a.a.V(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                p000a.a.V(obj);
            }
            sVar = (s) obj;
            if (sVar == null) {
                AbstractC0077y.o(interfaceC0075w, null, 0, new v0(p2, null), 3);
            } else {
                sVar.a();
                AbstractC0077y.o(interfaceC0075w, null, 0, new w0(p2, null), 3);
                c0281z = (C0281z) this.f4420j.f;
                if (c0281z.f4083w) {
                    c0281z.f4084x.d();
                }
            }
            return l.f3281a;
        }
        p000a.a.V(obj);
        b2 = (B) this.f4417g;
        AbstractC0077y.o(interfaceC0075w, null, 0, new t0(p2, null), 3);
        this.f4417g = b2;
        this.f = 1;
        obj = A0.a(b2, (2 & 1) != 0, j.f2450e, this);
        if (obj == aVar) {
            return aVar;
        }
        s sVar2 = (s) obj;
        sVar2.a();
        r0 r0Var = A0.f4170a;
        C0280y c0280y = this.f4419i;
        if (c0280y != r0Var) {
            AbstractC0077y.o(interfaceC0075w, null, 0, new u0(c0280y, p2, sVar2, null), 3);
        }
        this.f4417g = null;
        this.f = 2;
        obj = A0.c(b2, j.f2450e, this);
        if (obj == aVar) {
            return aVar;
        }
        sVar = (s) obj;
        if (sVar == null) {
            AbstractC0077y.o(interfaceC0075w, null, 0, new v0(p2, null), 3);
        } else {
            sVar.a();
            AbstractC0077y.o(interfaceC0075w, null, 0, new w0(p2, null), 3);
            c0281z = (C0281z) this.f4420j.f;
            if (c0281z.f4083w) {
                c0281z.f4084x.d();
            }
        }
        return l.f3281a;
    }
}
