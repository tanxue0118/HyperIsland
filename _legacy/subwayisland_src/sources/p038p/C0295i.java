package p038p;

import F1.V;
import H0.f;
import o1.a;
import p024j0.D;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: p.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0295i extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4299h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4300i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ E0 f4301j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ C0297k f4302k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ InterfaceC0288d f4303l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ V f4304m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0295i(E0 e2, C0297k c0297k, InterfaceC0288d interfaceC0288d, V v2, d dVar) {
        super(2, dVar);
        this.f4301j = e2;
        this.f4302k = c0297k;
        this.f4303l = interfaceC0288d;
        this.f4304m = v2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0295i c0295i = new C0295i(this.f4301j, this.f4302k, this.f4303l, this.f4304m, dVar);
        c0295i.f4300i = obj;
        return c0295i;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0295i) b((n0) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4299h;
        if (i2 == 0) {
            p000a.a.V(obj);
            n0 n0Var = (n0) this.f4300i;
            InterfaceC0288d interfaceC0288d = this.f4303l;
            C0297k c0297k = this.f4302k;
            float fV0 = C0297k.v0(c0297k, interfaceC0288d);
            E0 e2 = this.f4301j;
            e2.f4201e = fV0;
            f fVar = new f(c0297k, this.f4304m, n0Var, 4);
            D d2 = new D(c0297k, e2, interfaceC0288d, 4);
            this.f4299h = 1;
            if (e2.a(fVar, d2, this) == aVar) {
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
