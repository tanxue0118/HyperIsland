package p038p;

import E0.n;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: loaded from: classes.dex */
public final class o0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f4369h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f4370i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public /* synthetic */ long f4371j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ q0 f4372k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o0(q0 q0Var, d dVar) {
        super(2, dVar);
        this.f4372k = q0Var;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        o0 o0Var = new o0(this.f4372k, dVar);
        o0Var.f4371j = ((n) obj).f739a;
        return o0Var;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        long j2 = ((n) obj).f739a;
        o0 o0Var = new o0(this.f4372k, (d) obj2);
        o0Var.f4371j = j2;
        return o0Var.k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0074 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:22:0x0075  */
    @Override // p1.a
    public final Object k(Object obj) {
        long j2;
        Object objB;
        Object objB2;
        long j3;
        long j4;
        Object objA;
        long j5;
        a aVar = a.f4158d;
        int i2 = this.f4370i;
        q0 q0Var = this.f4372k;
        if (i2 != 0) {
            if (i2 == 1) {
                j2 = this.f4371j;
                p000a.a.V(obj);
                objB = obj;
            } else if (i2 == 2) {
                j3 = this.f4369h;
                j2 = this.f4371j;
                p000a.a.V(obj);
                objB2 = obj;
                j4 = ((n) objB2).f739a;
                p007c0.d dVar = q0Var.f;
                long jD = n.d(j3, j4);
                this.f4371j = j2;
                this.f4369h = j4;
                this.f4370i = 3;
                objA = dVar.a(jD, j4, this);
                if (objA == aVar) {
                    return aVar;
                }
                j5 = j2;
            } else {
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j6 = this.f4369h;
                j5 = this.f4371j;
                p000a.a.V(obj);
                j4 = j6;
                objA = obj;
            }
            return new n(n.d(j5, n.d(j4, ((n) objA).f739a)));
        }
        p000a.a.V(obj);
        j2 = this.f4371j;
        p007c0.d dVar2 = q0Var.f;
        this.f4371j = j2;
        this.f4370i = 1;
        objB = dVar2.b(j2, this);
        if (objB == aVar) {
            return aVar;
        }
        long jD2 = n.d(j2, ((n) objB).f739a);
        this.f4371j = j2;
        this.f4369h = jD2;
        this.f4370i = 2;
        objB2 = q0Var.b(jD2, this);
        if (objB2 == aVar) {
            return aVar;
        }
        j3 = jD2;
        j4 = ((n) objB2).f739a;
        p007c0.d dVar3 = q0Var.f;
        long jD3 = n.d(j3, j4);
        this.f4371j = j2;
        this.f4369h = j4;
        this.f4370i = 3;
        objA = dVar3.a(jD3, j4, this);
        if (objA == aVar) {
            return aVar;
        }
        j5 = j2;
        return new n(n.d(j5, n.d(j4, ((n) objA).f739a)));
    }
}
