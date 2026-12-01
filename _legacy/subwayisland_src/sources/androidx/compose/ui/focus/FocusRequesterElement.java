package androidx.compose.ui.focus;

import O.n;
import T.o;
import T.q;
import p024j0.O;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
final class FocusRequesterElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final o f2163a;

    public FocusRequesterElement(o oVar) {
        this.f2163a = oVar;
    }

    @Override // p024j0.O
    public final n e() {
        q qVar = new q();
        qVar.f1663q = this.f2163a;
        return qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusRequesterElement) && i.a(this.f2163a, ((FocusRequesterElement) obj).f2163a);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        q qVar = (q) nVar;
        qVar.f1663q.f1662a.l(qVar);
        o oVar = this.f2163a;
        qVar.f1663q = oVar;
        oVar.f1662a.b(qVar);
    }

    public final int hashCode() {
        return this.f2163a.hashCode();
    }

    public final String toString() {
        return "FocusRequesterElement(focusRequester=" + this.f2163a + ')';
    }
}
