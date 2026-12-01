package F1;

import java.lang.reflect.InvocationTargetException;
import java.util.concurrent.CancellationException;

/* JADX INFO: loaded from: classes.dex */
public abstract class D extends M1.h {
    public int f;

    public D(int i2) {
        super(0L, M1.k.f1491g);
        this.f = i2;
    }

    public abstract void b(Object obj, CancellationException cancellationException);

    public abstract p035n1.d c();

    public Throwable d(Object obj) {
        C0066m c0066m = obj instanceof C0066m ? (C0066m) obj : null;
        if (c0066m != null) {
            return c0066m.f830a;
        }
        return null;
    }

    public Object f(Object obj) {
        return obj;
    }

    public final void g(Throwable th, Throwable th2) throws IllegalAccessException, InvocationTargetException {
        if (th == null && th2 == null) {
            return;
        }
        if (th != null && th2 != null) {
            p004b0.c.m(th, th2);
        }
        if (th == null) {
            th = th2;
        }
        w1.i.b(th);
        AbstractC0077y.j(new C0076x("Fatal exception in coroutines machinery for " + this + ". Please read KDoc to 'handleFatalException' method and report this incident to maintainers", th), c().w());
    }

    public abstract Object i();

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, InvocationTargetException {
        Object objK = p025j1.l.f3281a;
        M1.i iVar = this.f1484e;
        try {
            p035n1.d dVarC = c();
            w1.i.c(dVarC, "null cannot be cast to non-null type kotlinx.coroutines.internal.DispatchedContinuation<T of kotlinx.coroutines.DispatchedTask>");
            K1.g gVar = (K1.g) dVarC;
            p1.c cVar = gVar.f1313h;
            Object obj = gVar.f1315j;
            p035n1.i iVarW = cVar.w();
            Object objM = K1.a.m(iVarW, obj);
            r0 r0VarU = objM != K1.a.f ? AbstractC0077y.u(cVar, iVarW, objM) : null;
            try {
                p035n1.i iVarW2 = cVar.w();
                Object objI = i();
                Throwable thD = d(objI);
                V v2 = (thD == null && AbstractC0077y.n(this.f)) ? (V) iVarW2.k(C0072t.f843e) : null;
                if (v2 != null && !v2.b()) {
                    CancellationException cancellationExceptionI = v2.i();
                    b(objI, cancellationExceptionI);
                    cVar.e(p000a.a.k(cancellationExceptionI));
                } else if (thD != null) {
                    cVar.e(p000a.a.k(thD));
                } else {
                    cVar.e(f(objI));
                }
                if (r0VarU == null || r0VarU.h0()) {
                    K1.a.g(iVarW, objM);
                }
                try {
                    iVar.getClass();
                } catch (Throwable th) {
                    objK = p000a.a.k(th);
                }
                g(null, p025j1.i.a(objK));
            } catch (Throwable th2) {
                if (r0VarU == null || r0VarU.h0()) {
                    K1.a.g(iVarW, objM);
                }
                throw th2;
            }
        } catch (Throwable th3) {
            try {
                iVar.getClass();
            } catch (Throwable th4) {
                objK = p000a.a.k(th4);
            }
            g(th3, p025j1.i.a(objK));
        }
    }
}
