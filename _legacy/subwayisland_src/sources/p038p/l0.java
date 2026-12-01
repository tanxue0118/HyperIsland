package p038p;

import p033n.h0;

/* JADX INFO: loaded from: classes.dex */
public final class l0 implements Q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q0 f4349a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ n0 f4350b;

    public l0(q0 q0Var, n0 n0Var) {
        this.f4349a = q0Var;
        this.f4350b = n0Var;
    }

    @Override // p038p.Q
    public final float a(float f) {
        q0 q0Var = this.f4349a;
        long jD = q0Var.d(q0Var.g(f));
        q0 q0Var2 = this.f4350b.f4367a;
        q0Var2.f4384g = 2;
        h0 h0Var = q0Var2.f4380b;
        return q0Var.c(q0Var.f((h0Var == null || !(q0Var2.f4379a.a() || q0Var2.f4379a.d())) ? q0.a(q0Var2, q0Var2.f4385h, jD, 2) : h0Var.a(jD, q0Var2.f4384g, q0Var2.f4387j)));
    }
}
