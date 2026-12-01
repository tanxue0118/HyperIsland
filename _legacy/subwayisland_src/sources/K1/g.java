package K1;

import F1.AbstractC0071s;
import F1.AbstractC0077y;
import F1.C0066m;
import F1.C0067n;
import F1.D;
import F1.M;
import F1.o0;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* JADX INFO: loaded from: classes.dex */
public final class g extends D implements p1.d, p035n1.d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final AtomicReferenceFieldUpdater f1311k = AtomicReferenceFieldUpdater.newUpdater(g.class, Object.class, "_reusableCancellableContinuation");
    private volatile Object _reusableCancellableContinuation;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final AbstractC0071s f1312g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final p1.c f1313h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object f1314i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final Object f1315j;

    public g(AbstractC0071s abstractC0071s, p1.c cVar) {
        super(-1);
        this.f1312g = abstractC0071s;
        this.f1313h = cVar;
        this.f1314i = a.f1302c;
        this.f1315j = a.l(cVar.w());
    }

    @Override // F1.D
    public final void b(Object obj, CancellationException cancellationException) {
        if (obj instanceof C0067n) {
            ((C0067n) obj).f832b.j(cancellationException);
        }
    }

    @Override // F1.D
    public final p035n1.d c() {
        return this;
    }

    @Override // p035n1.d
    public final void e(Object obj) {
        p1.c cVar = this.f1313h;
        p035n1.i iVarW = cVar.w();
        Throwable thA = p025j1.i.a(obj);
        Object c0066m = thA == null ? obj : new C0066m(thA, false);
        AbstractC0071s abstractC0071s = this.f1312g;
        if (abstractC0071s.g()) {
            this.f1314i = c0066m;
            this.f = 0;
            abstractC0071s.f(iVarW, this);
            return;
        }
        M mA = o0.a();
        if (mA.w()) {
            this.f1314i = c0066m;
            this.f = 0;
            mA.q(this);
            return;
        }
        mA.u(true);
        try {
            p035n1.i iVarW2 = cVar.w();
            Object objM = a.m(iVarW2, this.f1315j);
            try {
                cVar.e(obj);
                a.g(iVarW2, objM);
                while (mA.y()) {
                }
            } catch (Throwable th) {
                a.g(iVarW2, objM);
                throw th;
            }
        } catch (Throwable th2) {
            try {
                g(th2, null);
            } finally {
                mA.h(true);
            }
        }
    }

    @Override // F1.D
    public final Object i() {
        Object obj = this.f1314i;
        this.f1314i = a.f1302c;
        return obj;
    }

    @Override // p1.d
    public final p1.d q() {
        p1.c cVar = this.f1313h;
        if (cVar != null) {
            return cVar;
        }
        return null;
    }

    public final String toString() {
        return "DispatchedContinuation[" + this.f1312g + ", " + AbstractC0077y.s(this.f1313h) + ']';
    }

    @Override // p035n1.d
    public final p035n1.i w() {
        return this.f1313h.w();
    }
}
