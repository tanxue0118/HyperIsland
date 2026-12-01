package p033n;

import C.G;
import E0.b;
import E0.j;
import O.l;
import O.o;
import U.c;
import U.d;
import U.f;
import V.A;
import V.C;
import V.I;
import o1.a;
import p024j0.B;
import p038p.o0;
import p038p.q0;

/* JADX INFO: loaded from: classes.dex */
public final class e0 implements S, h0, I {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final e0 f3979e = new e0(0);
    public static final e0 f = new e0(1);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final e0 f3980g = new e0(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3981d;

    public /* synthetic */ e0(int i2) {
        this.f3981d = i2;
    }

    @Override // p033n.h0
    public long a(long j2, int i2, G g2) {
        g2.getClass();
        q0 q0Var = (q0) g2.f;
        return new c(q0.a(q0Var, q0Var.f4385h, j2, q0Var.f4384g)).f1681a;
    }

    @Override // V.I
    public C b(long j2, j jVar, b bVar) {
        switch (this.f3981d) {
            case 4:
                float fL = bVar.l(B.f3877a);
                return new A(new d(0.0f, -fL, f.d(j2), f.b(j2) + fL));
            default:
                float fL2 = bVar.l(B.f3877a);
                return new A(new d(-fL2, 0.0f, f.d(j2) + fL2, f.b(j2)));
        }
    }

    @Override // p033n.S
    public void c(B b2) {
        b2.b();
    }

    @Override // p033n.h0
    public o d() {
        return l.f1545a;
    }

    @Override // p033n.h0
    public boolean e() {
        return false;
    }

    @Override // p033n.h0
    public Object f(long j2, o0 o0Var, p035n1.d dVar) {
        o0 o0Var2 = new o0(o0Var.f4372k, dVar);
        o0Var2.f4371j = j2;
        p025j1.l lVar = p025j1.l.f3281a;
        Object objK = o0Var2.k(lVar);
        return objK == a.f4158d ? objK : lVar;
    }
}
