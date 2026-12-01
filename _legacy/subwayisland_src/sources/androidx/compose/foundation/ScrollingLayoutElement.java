package androidx.compose.foundation;

import C.AbstractC0026n;
import O.n;
import p024j0.O;
import p033n.n0;
import p033n.o0;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class ScrollingLayoutElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f2071a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2072b;

    public ScrollingLayoutElement(n0 n0Var, boolean z2) {
        this.f2071a = n0Var;
        this.f2072b = z2;
    }

    @Override // p024j0.O
    public final n e() {
        o0 o0Var = new o0();
        o0Var.f4034q = this.f2071a;
        o0Var.f4035r = this.f2072b;
        o0Var.f4036s = true;
        return o0Var;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ScrollingLayoutElement)) {
            return false;
        }
        ScrollingLayoutElement scrollingLayoutElement = (ScrollingLayoutElement) obj;
        return i.a(this.f2071a, scrollingLayoutElement.f2071a) && this.f2072b == scrollingLayoutElement.f2072b;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        o0 o0Var = (o0) nVar;
        o0Var.f4034q = this.f2071a;
        o0Var.f4035r = this.f2072b;
        o0Var.f4036s = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + AbstractC0026n.c(this.f2071a.hashCode() * 31, 31, this.f2072b);
    }
}
