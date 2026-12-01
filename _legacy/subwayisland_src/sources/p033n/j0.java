package p033n;

import C.C0025m0;
import C.Q0;
import M.p;
import v1.a;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class j0 extends j implements a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f3999e;
    public final /* synthetic */ k0 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j0(k0 k0Var, int i2) {
        super(0);
        this.f3999e = i2;
        this.f = k0Var;
    }

    @Override // v1.a
    public final Object d() {
        switch (this.f3999e) {
            case 0:
                return Float.valueOf(this.f.f4002q.f());
            default:
                C0025m0 c0025m0 = this.f.f4002q.f4022d;
                return Float.valueOf(((Q0) p.t(c0025m0.f476e, c0025m0)).f400c);
        }
    }
}
