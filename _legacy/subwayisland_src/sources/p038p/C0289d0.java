package p038p;

import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: p.d0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0289d0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4277h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f4278i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f4279j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0289d0(i0 i0Var, long j2, d dVar) {
        super(2, dVar);
        this.f4278i = i0Var;
        this.f4279j = j2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0289d0(this.f4278i, this.f4279j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0289d0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4277h;
        if (i2 == 0) {
            p000a.a.V(obj);
            q0 q0Var = this.f4278i.f4310F;
            C0287c0 c0287c0 = new C0287c0(this.f4279j, null);
            this.f4277h = 1;
            if (q0Var.e(2, c0287c0, this) == aVar) {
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
