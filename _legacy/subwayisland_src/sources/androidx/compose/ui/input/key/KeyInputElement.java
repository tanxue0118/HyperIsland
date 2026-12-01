package androidx.compose.ui.input.key;

import O.n;
import p004b0.e;
import p024j0.O;
import v1.c;
import w1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
final class KeyInputElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f2187a;

    /* JADX WARN: Multi-variable type inference failed */
    public KeyInputElement(c cVar) {
        this.f2187a = (j) cVar;
    }

    @Override // p024j0.O
    public final n e() {
        e eVar = new e();
        eVar.f2351q = this.f2187a;
        return eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KeyInputElement) {
            return this.f2187a.equals(((KeyInputElement) obj).f2187a) && i.a(null, null);
        }
        return false;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((e) nVar).f2351q = this.f2187a;
    }

    public final int hashCode() {
        return this.f2187a.hashCode() * 31;
    }

    public final String toString() {
        return "KeyInputElement(onKeyEvent=" + this.f2187a + ", onPreKeyEvent=null)";
    }
}
