package p038p;

import B0.b;
import C.C0012g;
import F1.AbstractC0077y;
import F1.InterfaceC0075w;
import I0.k;
import java.util.concurrent.CancellationException;
import o1.a;
import p010d0.D;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;
import w1.s;

/* JADX INFO: loaded from: classes.dex */
public final class C extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4174h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4175i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ i0 f4176j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ D f4177k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ b f4178l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ C0012g f4179m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ D f4180n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ D f4181o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final /* synthetic */ k f4182p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C(i0 i0Var, D d2, b bVar, C0012g c0012g, D d3, D d4, k kVar, d dVar) {
        super(2, dVar);
        this.f4176j = i0Var;
        this.f4177k = d2;
        this.f4178l = bVar;
        this.f4179m = c0012g;
        this.f4180n = d3;
        this.f4181o = d4;
        this.f4182p = kVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        D d2 = this.f4181o;
        k kVar = this.f4182p;
        C c2 = new C(this.f4176j, this.f4177k, this.f4178l, this.f4179m, this.f4180n, d2, kVar, dVar);
        c2.f4175i = obj;
        return c2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:24:0x005c  */
    /* JADX WARN: Code duplicated, block: B:28:0x0068  */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        InterfaceC0075w interfaceC0075w;
        H1.b bVar;
        a aVar = a.f4158d;
        int i2 = this.f4174h;
        l lVar = l.f3281a;
        i0 i0Var = this.f4176j;
        if (i2 == 0) {
            p000a.a.V(obj);
            InterfaceC0075w interfaceC0075w2 = (InterfaceC0075w) this.f4175i;
            try {
                M m2 = i0Var.f4316s;
                D d2 = this.f4177k;
                b bVar2 = this.f4178l;
                C0012g c0012g = this.f4179m;
                D d3 = this.f4180n;
                D d4 = this.f4181o;
                k kVar = this.f4182p;
                this.f4175i = interfaceC0075w2;
                this.f4174h = 1;
                float f = B.f4171a;
                Object objD = p032m1.b.d(d2, new C0311z(d4, new s(), m2, bVar2, kVar, d3, c0012g, null), this);
                if (objD != aVar) {
                    objD = lVar;
                }
                if (objD == aVar) {
                    return aVar;
                }
            } catch (CancellationException e2) {
                e = e2;
                interfaceC0075w = interfaceC0075w2;
                bVar = i0Var.f4320w;
                if (bVar != null) {
                    bVar.x(C0302p.f4373a);
                }
                if (!AbstractC0077y.l(interfaceC0075w)) {
                    throw e;
                }
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            interfaceC0075w = (InterfaceC0075w) this.f4175i;
            try {
                p000a.a.V(obj);
            } catch (CancellationException e3) {
                e = e3;
                bVar = i0Var.f4320w;
                if (bVar != null) {
                    bVar.x(C0302p.f4373a);
                }
                if (!AbstractC0077y.l(interfaceC0075w)) {
                    throw e;
                }
            }
        }
        return lVar;
    }
}
