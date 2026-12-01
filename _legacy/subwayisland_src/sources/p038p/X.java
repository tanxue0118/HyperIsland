package p038p;

import C.G;
import o1.a;
import p025j1.l;
import p027k0.T;
import p030m.AbstractC0246e;
import p030m.C0252k;
import p030m.C0253l;
import p030m.E;
import p030m.J;
import p030m.M;
import p035n1.d;
import p1.i;
import v1.e;
import w1.q;

/* JADX INFO: loaded from: classes.dex */
public final class X extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4252h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public /* synthetic */ Object f4253i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ q0 f4254j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final /* synthetic */ long f4255k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final /* synthetic */ q f4256l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public X(q0 q0Var, long j2, q qVar, d dVar) {
        super(2, dVar);
        this.f4254j = q0Var;
        this.f4255k = j2;
        this.f4256l = qVar;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        X x2 = new X(this.f4254j, this.f4255k, this.f4256l, dVar);
        x2.f4253i = obj;
        return x2;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((X) b((n0) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        a aVar = a.f4158d;
        int i2 = this.f4252h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            n0 n0Var = (n0) this.f4253i;
            q0 q0Var = this.f4254j;
            float f = q0Var.f(this.f4255k);
            T t2 = new T(this.f4256l, q0Var, n0Var, 2);
            this.f4252h = 1;
            E eG = AbstractC0246e.g();
            I1.i iVar = M.f3784a;
            Float f2 = new Float(0.0f);
            Float f3 = new Float(f);
            C0253l c0253l = new C0253l(new Float(0.0f).floatValue());
            Object objB = AbstractC0246e.b(new C0252k(iVar, f2, c0253l, 56), new J(eG, iVar, f2, f3, c0253l), Long.MIN_VALUE, new G(t2), this);
            if (objB != aVar) {
                objB = lVar;
            }
            if (objB != aVar) {
                objB = lVar;
            }
            if (objB == aVar) {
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
