package F1;

import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class h0 extends p035n1.a implements V {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final h0 f821e = new h0(C0072t.f843e);

    @Override // F1.V
    public final void a(CancellationException cancellationException) {
    }

    @Override // F1.V
    public final boolean b() {
        return true;
    }

    @Override // F1.V
    public final F c(boolean z2, boolean z3, v1.c cVar) {
        return i0.f822d;
    }

    @Override // F1.V
    public final V getParent() {
        return null;
    }

    @Override // F1.V
    public final CancellationException i() {
        throw new IllegalStateException("This job is always active");
    }

    @Override // F1.V
    public final Object j(p1.c cVar) {
        throw new UnsupportedOperationException("This job is always active");
    }

    @Override // F1.V
    public final F l(v1.c cVar) {
        return i0.f822d;
    }

    @Override // F1.V
    public final boolean n() {
        return false;
    }

    public final String toString() {
        return "NonCancellable";
    }

    @Override // F1.V
    public final InterfaceC0062i v(e0 e0Var) {
        return i0.f822d;
    }
}
