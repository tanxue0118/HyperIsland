package androidx.compose.ui.input.rotary;

import O.n;
import p024j0.O;
import p027k0.C0217n;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
final class RotaryInputElement extends O {
    @Override // p024j0.O
    public final n e() {
        p014f0.a aVar = new p014f0.a();
        aVar.f2532q = C0217n.f3560h;
        return aVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RotaryInputElement)) {
            return false;
        }
        ((RotaryInputElement) obj).getClass();
        Object obj2 = C0217n.f3560h;
        return obj2.equals(obj2) && i.a(null, null);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        ((p014f0.a) nVar).f2532q = C0217n.f3560h;
    }

    public final int hashCode() {
        return C0217n.f3560h.hashCode() * 31;
    }

    public final String toString() {
        return "RotaryInputElement(onRotaryScrollEvent=" + C0217n.f3560h + ", onPreRotaryScrollEvent=null)";
    }
}
