package p038p;

import E0.n;
import F1.InterfaceC0075w;
import o1.a;
import p025j1.l;
import p033n.h0;
import p035n1.d;
import p1.i;
import v1.e;

/* JADX INFO: renamed from: p.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0285b0 extends i implements e {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f4268h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ i0 f4269i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final /* synthetic */ long f4270j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0285b0(i0 i0Var, long j2, d dVar) {
        super(2, dVar);
        this.f4269i = i0Var;
        this.f4270j = j2;
    }

    @Override // p1.a
    public final d b(Object obj, d dVar) {
        return new C0285b0(this.f4269i, this.f4270j, dVar);
    }

    @Override // v1.e
    public final Object g(Object obj, Object obj2) {
        return ((C0285b0) b((InterfaceC0075w) obj, (d) obj2)).k(l.f3281a);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0054  */
    @Override // p1.a
    public final Object k(Object obj) throws Throwable {
        Object objK;
        a aVar = a.f4158d;
        int i2 = this.f4268h;
        l lVar = l.f3281a;
        if (i2 == 0) {
            p000a.a.V(obj);
            q0 q0Var = this.f4269i.f4310F;
            this.f4268h = 1;
            M m2 = q0Var.f4382d;
            M m3 = M.f4234e;
            long j2 = this.f4270j;
            long jA = m2 == m3 ? n.a(j2, 0.0f, 0.0f, 1) : n.a(j2, 0.0f, 0.0f, 2);
            o0 o0Var = new o0(q0Var, null);
            h0 h0Var = q0Var.f4380b;
            if (h0Var == null || !(q0Var.f4379a.a() || q0Var.f4379a.d())) {
                o0 o0Var2 = new o0(o0Var.f4372k, this);
                o0Var2.f4371j = jA;
                objK = o0Var2.k(lVar);
                if (objK != aVar) {
                    objK = lVar;
                }
            } else {
                objK = h0Var.f(jA, o0Var, this);
                if (objK != aVar) {
                    objK = lVar;
                }
            }
            if (objK == aVar) {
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
