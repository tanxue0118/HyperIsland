package p033n;

import O.n;
import p000a.a;
import p024j0.InterfaceC0177l;
import p024j0.X;
import p024j0.n0;

/* JADX INFO: loaded from: classes.dex */
public final class N extends n implements n0, InterfaceC0177l {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public static final e0 f3911s = new e0(6);

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public boolean f3912q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public X f3913r;

    @Override // p024j0.n0
    public final Object M() {
        return f3911s;
    }

    @Override // p024j0.InterfaceC0177l
    public final void h0(X x2) {
        O oV0;
        this.f3913r = x2;
        if (this.f3912q) {
            if (!x2.C0().f1557p) {
                O oV1 = v0();
                if (oV1 != null) {
                    oV1.v0(null);
                    return;
                }
                return;
            }
            X x3 = this.f3913r;
            if (x3 == null || !x3.C0().f1557p || (oV0 = v0()) == null) {
                return;
            }
            oV0.v0(this.f3913r);
        }
    }

    @Override // O.n
    public final boolean l0() {
        return false;
    }

    public final O v0() {
        if (!this.f1557p) {
            return null;
        }
        n0 n0VarQ = a.q(this, O.f3914r);
        if (n0VarQ instanceof O) {
            return (O) n0VarQ;
        }
        return null;
    }
}
