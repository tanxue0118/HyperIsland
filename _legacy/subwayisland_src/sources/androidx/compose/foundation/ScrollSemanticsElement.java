package androidx.compose.foundation;

import C.AbstractC0026n;
import I1.i;
import O.n;
import p024j0.O;
import p033n.k0;
import p033n.n0;

/* JADX INFO: loaded from: classes.dex */
final class ScrollSemanticsElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final n0 f2067a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2068b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final i f2069c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2070d;

    public ScrollSemanticsElement(n0 n0Var, boolean z2, i iVar, boolean z3) {
        this.f2067a = n0Var;
        this.f2068b = z2;
        this.f2069c = iVar;
        this.f2070d = z3;
    }

    @Override // p024j0.O
    public final n e() {
        k0 k0Var = new k0();
        k0Var.f4002q = this.f2067a;
        k0Var.f4003r = this.f2068b;
        k0Var.f4004s = true;
        return k0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ScrollSemanticsElement)) {
            return false;
        }
        ScrollSemanticsElement scrollSemanticsElement = (ScrollSemanticsElement) obj;
        return w1.i.a(this.f2067a, scrollSemanticsElement.f2067a) && this.f2068b == scrollSemanticsElement.f2068b && w1.i.a(this.f2069c, scrollSemanticsElement.f2069c) && this.f2070d == scrollSemanticsElement.f2070d;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        k0 k0Var = (k0) nVar;
        k0Var.f4002q = this.f2067a;
        k0Var.f4003r = this.f2068b;
        k0Var.f4004s = true;
    }

    public final int hashCode() {
        int iC = AbstractC0026n.c(this.f2067a.hashCode() * 31, 31, this.f2068b);
        i iVar = this.f2069c;
        return Boolean.hashCode(true) + AbstractC0026n.c((iC + (iVar == null ? 0 : iVar.hashCode())) * 31, 31, this.f2070d);
    }

    public final String toString() {
        return "ScrollSemanticsElement(state=" + this.f2067a + ", reverseScrolling=" + this.f2068b + ", flingBehavior=" + this.f2069c + ", isScrollable=" + this.f2070d + ", isVertical=true)";
    }
}
