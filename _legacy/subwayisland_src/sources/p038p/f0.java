package p038p;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class f0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4285h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f4286i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f4287j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(i0 i0Var, long j2, d dVar) {
        super(2, dVar);
        this.f4286i = i0Var;
        this.f4287j = j2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new f0(this.f4286i, this.f4287j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((f0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4285h;
        if (i2 == 0) {
            p000a.a.V(obj);
            q0 q0Var = this.f4286i.f4310F;
            C0291e0 c0291e0 = new C0291e0(this.f4287j, null);
            this.f4285h = 1;
            if (q0Var.e(2, c0291e0, this) == aVar) {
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
