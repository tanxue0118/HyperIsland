package H1;

import F1.AbstractC0054a;
import F1.AbstractC0077y;
import F1.C0066m;
import F1.W;
import F1.c0;
import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public final class n extends AbstractC0054a implements o, f {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final b f1029g;

    public n(p035n1.i iVar, b bVar) {
        super(iVar, true);
        this.f1029g = bVar;
    }

    @Override // F1.e0
    public final void F(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        this.f1029g.h(cancellationException, true);
        E(cancellationException);
    }

    @Override // F1.e0, F1.V
    public final void a(CancellationException cancellationException) throws IllegalAccessException, InvocationTargetException {
        Object objQ = Q();
        if (objQ instanceof C0066m) {
            return;
        }
        if ((objQ instanceof c0) && ((c0) objQ).e()) {
            return;
        }
        if (cancellationException == null) {
            cancellationException = new W(H(), null, this);
        }
        F(cancellationException);
    }

    @Override // F1.AbstractC0054a
    public final void e0(Throwable th, boolean z2) throws IllegalAccessException, InvocationTargetException {
        if (this.f1029g.h(th, false) || z2) {
            return;
        }
        AbstractC0077y.j(th, this.f);
    }

    @Override // H1.p
    public final Object f(p1.i iVar) {
        return this.f1029g.f(iVar);
    }

    @Override // F1.AbstractC0054a
    public final void f0(Object obj) throws IllegalAccessException, InvocationTargetException {
        this.f1029g.h(null, false);
    }

    @Override // H1.q
    public final Object g(Object obj, p035n1.d dVar) {
        return this.f1029g.g(obj, dVar);
    }

    @Override // H1.p
    public final Object r() {
        return this.f1029g.r();
    }

    @Override // H1.q
    public final Object x(Object obj) {
        return this.f1029g.x(obj);
    }
}
