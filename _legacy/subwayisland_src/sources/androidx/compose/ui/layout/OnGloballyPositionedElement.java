package androidx.compose.ui.layout;

import O.n;
import p018h0.q;
import p024j0.O;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
final class OnGloballyPositionedElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f2194a;

    public OnGloballyPositionedElement(c cVar) {
        this.f2194a = cVar;
    }

    @Override // p024j0.O
    public final n e() {
        q qVar = new q();
        qVar.f2754q = this.f2194a;
        return qVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof OnGloballyPositionedElement) {
            return this.f2194a == ((OnGloballyPositionedElement) obj).f2194a;
        }
        return false;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((q) nVar).f2754q = this.f2194a;
    }

    public final int hashCode() {
        return this.f2194a.hashCode();
    }
}
