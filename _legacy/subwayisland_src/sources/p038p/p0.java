package p038p;

import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class p0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4374h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4375i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q0 f4376j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ i f4377k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public p0(q0 q0Var, e eVar, d dVar) {
        super(2, dVar);
        this.f4376j = q0Var;
        this.f4377k = (i) eVar;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [p1.i, v1.e] */
    @Override // p1.a
    public final d b(Object obj, d dVar) {
        p0 p0Var = new p0(this.f4376j, this.f4377k, dVar);
        p0Var.f4375i = obj;
        return p0Var;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((p0) b((Q) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Type inference failed for: r4v3, types: [p1.i, v1.e] */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4374h;
        if (i2 == 0) {
            p000a.a.V(obj);
            Q q2 = (Q) this.f4375i;
            q0 q0Var = this.f4376j;
            q0Var.f4385h = q2;
            this.f4374h = 1;
            if (this.f4377k.g(q0Var.f4386i, this) == aVar) {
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
