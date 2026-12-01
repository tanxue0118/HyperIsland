package androidx.compose.ui.focus;

import O.n;
import T.l;
import p024j0.O;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
final class FocusPropertiesElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final l f2162a;

    public FocusPropertiesElement(l lVar) {
        this.f2162a = lVar;
    }

    @Override // p024j0.O
    public final n e() {
        T.n nVar = new T.n();
        nVar.f1659q = this.f2162a;
        return nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusPropertiesElement) && i.a(this.f2162a, ((FocusPropertiesElement) obj).f2162a);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((T.n) nVar).f1659q = this.f2162a;
    }

    public final int hashCode() {
        return T.i.f.hashCode();
    }

    public final String toString() {
        return "FocusPropertiesElement(scope=" + this.f2162a + ')';
    }
}
