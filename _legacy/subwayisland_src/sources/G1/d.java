package G1;

import C.C0012g;
import F1.AbstractC0071s;
import F1.B;
import F1.C0059f;
import F1.C0072t;
import F1.E;
import F1.V;
import K1.n;
import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import p035n1.i;

/* JADX INFO: loaded from: classes.dex */
public final class d extends AbstractC0071s implements B {
    private volatile d _immediate;
    public final Handler f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final String f880g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final boolean f881h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final d f882i;

    public d(Handler handler, String str, boolean z2) {
        this.f = handler;
        this.f880g = str;
        this.f881h = z2;
        this._immediate = z2 ? this : null;
        d dVar = this._immediate;
        if (dVar == null) {
            dVar = new d(handler, str, true);
            this._immediate = dVar;
        }
        this.f882i = dVar;
    }

    @Override // F1.B
    public final void e(long j2, C0059f c0059f) {
        c cVar = new c(c0059f, this);
        if (j2 > 4611686018427387903L) {
            j2 = 4611686018427387903L;
        }
        if (this.f.postDelayed(cVar, j2)) {
            c0059f.t(new C0012g(this, 4, cVar));
        } else {
            h(c0059f.f817h, cVar);
        }
    }

    public final boolean equals(Object obj) {
        return (obj instanceof d) && ((d) obj).f == this.f;
    }

    @Override // F1.AbstractC0071s
    public final void f(i iVar, Runnable runnable) {
        if (this.f.post(runnable)) {
            return;
        }
        h(iVar, runnable);
    }

    @Override // F1.AbstractC0071s
    public final boolean g() {
        return (this.f881h && w1.i.a(Looper.myLooper(), this.f.getLooper())) ? false : true;
    }

    public final void h(i iVar, Runnable runnable) {
        CancellationException cancellationException = new CancellationException("The task was rejected, the handler underlying the dispatcher '" + this + "' was closed");
        V v2 = (V) iVar.k(C0072t.f843e);
        if (v2 != null) {
            v2.a(cancellationException);
        }
        E.f772b.f(iVar, runnable);
    }

    public final int hashCode() {
        return System.identityHashCode(this.f);
    }

    @Override // F1.AbstractC0071s
    public final String toString() {
        d dVar;
        String str;
        M1.d dVar2 = E.f771a;
        d dVar3 = n.f1331a;
        if (this == dVar3) {
            str = "Dispatchers.Main";
        } else {
            try {
                dVar = dVar3.f882i;
            } catch (UnsupportedOperationException unused) {
                dVar = null;
            }
            str = this == dVar ? "Dispatchers.Main.immediate" : null;
        }
        if (str != null) {
            return str;
        }
        String string = this.f880g;
        if (string == null) {
            string = this.f.toString();
        }
        if (!this.f881h) {
            return string;
        }
        return string + ".immediate";
    }

    public d(Handler handler) {
        this(handler, null, false);
    }
}
