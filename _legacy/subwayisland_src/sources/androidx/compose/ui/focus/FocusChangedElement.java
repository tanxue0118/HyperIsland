package androidx.compose.ui.focus;

import O.n;
import p024j0.O;
import p054x.C0352y;

/* JADX INFO: loaded from: classes.dex */
final class FocusChangedElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0352y f2160a;

    public FocusChangedElement(C0352y c0352y) {
        this.f2160a = c0352y;
    }

    @Override // p024j0.O
    public final n e() {
        T.a aVar = new T.a();
        aVar.f1632q = this.f2160a;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof FocusChangedElement) && this.f2160a.equals(((FocusChangedElement) obj).f2160a);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((T.a) nVar).f1632q = this.f2160a;
    }

    public final int hashCode() {
        return this.f2160a.hashCode();
    }

    public final String toString() {
        return "FocusChangedElement(onFocusChanged=" + this.f2160a + ')';
    }
}
