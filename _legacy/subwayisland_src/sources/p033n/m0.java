package p033n;

import C.C0025m0;
import C.Q0;
import M.p;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class m0 extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f4016e;
    public final /* synthetic */ n0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ m0(n0 n0Var, int i2) {
        super(0);
        this.f4016e = i2;
        this.f = n0Var;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f4016e) {
            case 0:
                return Boolean.valueOf(this.f.f() > 0);
            default:
                n0 n0Var = this.f;
                int iF = n0Var.f();
                C0025m0 c0025m0 = n0Var.f4022d;
                return Boolean.valueOf(iF < ((Q0) p.t(c0025m0.f476e, c0025m0)).f400c);
        }
    }
}
