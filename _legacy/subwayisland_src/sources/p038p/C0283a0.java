package p038p;

import C.C0012g;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: p.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0283a0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4264h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4265i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ I f4266j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ q0 f4267k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0283a0(I i2, q0 q0Var, d dVar) {
        super(2, dVar);
        this.f4266j = i2;
        this.f4267k = q0Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        C0283a0 c0283a0 = new C0283a0(this.f4266j, this.f4267k, dVar);
        c0283a0.f4265i = obj;
        return c0283a0;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0283a0) b((n0) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4264h;
        if (i2 == 0) {
            p000a.a.V(obj);
            C0012g c0012g = new C0012g((n0) this.f4265i, 19, this.f4267k);
            this.f4264h = 1;
            if (this.f4266j.g(c0012g, this) == aVar) {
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
