package p038p;

import E0.n;
import F1.AbstractC0077y;
import O.p;
import o1.a;
import p025j1.l;
import p035n1.d;
import p1.i;
import v1.e;
import w1.s;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public q0 f4355h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public s f4356i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public long f4357j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f4358k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public /* synthetic */ Object f4359l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final /* synthetic */ q0 f4360m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final /* synthetic */ s f4361n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final /* synthetic */ long f4362o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(q0 q0Var, s sVar, long j2, d dVar) {
        super(2, dVar);
        this.f4360m = q0Var;
        this.f4361n = sVar;
        this.f4362o = j2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        m0 m0Var = new m0(this.f4360m, this.f4361n, this.f4362o, dVar);
        m0Var.f4359l = obj;
        return m0Var;
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((m0) b((n0) obj, (d) obj2)).k(l.f3281a);
    }

    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        q0 q0Var;
        s sVar;
        q0 q0Var2;
        long j2;
        a aVar = a.f4158d;
        int i2 = this.f4358k;
        M m2 = M.f4234e;
        if (i2 == 0) {
            p000a.a.V(obj);
            n0 n0Var = (n0) this.f4359l;
            q0Var = this.f4360m;
            l0 l0Var = new l0(q0Var, n0Var);
            I1.i iVar = q0Var.f4381c;
            sVar = this.f4361n;
            long j3 = sVar.f5164d;
            M m3 = q0Var.f4382d;
            long j4 = this.f4362o;
            float fC = q0Var.c(m3 == m2 ? n.b(j4) : n.c(j4));
            this.f4359l = q0Var;
            this.f4355h = q0Var;
            this.f4356i = sVar;
            this.f4357j = j3;
            this.f4358k = 1;
            iVar.getClass();
            obj = AbstractC0077y.v((p) iVar.f, new C0298l(fC, iVar, l0Var, null), this);
            if (obj == aVar) {
                return aVar;
            }
            q0Var2 = q0Var;
            j2 = j3;
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            j2 = this.f4357j;
            sVar = this.f4356i;
            q0Var = this.f4355h;
            q0Var2 = (q0) this.f4359l;
            p000a.a.V(obj);
        }
        float fC2 = q0Var2.c(((Number) obj).floatValue());
        sVar.f5164d = q0Var.f4382d == m2 ? n.a(j2, fC2, 0.0f, 2) : n.a(j2, 0.0f, fC2, 1);
        return l.f3281a;
    }
}
