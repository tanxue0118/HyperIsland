package C;

import F1.AbstractC0077y;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class Z implements H0 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final v1.e f435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final K1.d f436e;
    public F1.l0 f;

    public Z(p035n1.i iVar, v1.e eVar) {
        this.f435d = eVar;
        this.f436e = AbstractC0077y.a(iVar);
    }

    @Override // C.H0
    public final void a() throws IllegalAccessException, InvocationTargetException {
        F1.l0 l0Var = this.f;
        if (l0Var != null) {
            l0Var.F(new C0003b0());
        }
        this.f = null;
    }

    @Override // C.H0
    public final void b() throws IllegalAccessException, InvocationTargetException {
        F1.l0 l0Var = this.f;
        if (l0Var != null) {
            CancellationException cancellationException = new CancellationException("Old job was still running!");
            cancellationException.initCause(null);
            l0Var.a(cancellationException);
        }
        this.f = AbstractC0077y.o(this.f436e, null, 0, this.f435d, 3);
    }

    @Override // C.H0
    public final void d() throws IllegalAccessException, InvocationTargetException {
        F1.l0 l0Var = this.f;
        if (l0Var != null) {
            l0Var.F(new C0003b0());
        }
        this.f = null;
    }
}
