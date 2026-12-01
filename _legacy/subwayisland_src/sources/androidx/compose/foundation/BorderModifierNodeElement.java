package androidx.compose.foundation;

import B.g;
import O.n;
import V.I;
import V.K;
import p024j0.O;
import p033n.C0277v;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class BorderModifierNodeElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final K f2048a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final I f2049b;

    public BorderModifierNodeElement(K k2, I i2) {
        float f = g.f163a;
        this.f2048a = k2;
        this.f2049b = i2;
    }

    @Override // p024j0.O
    public final n e() {
        float f = g.f163a;
        return new C0277v(this.f2048a, this.f2049b);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderModifierNodeElement)) {
            return false;
        }
        BorderModifierNodeElement borderModifierNodeElement = (BorderModifierNodeElement) obj;
        borderModifierNodeElement.getClass();
        float f = g.f167e;
        return E0.e.a(f, f) && this.f2048a.equals(borderModifierNodeElement.f2048a) && i.a(this.f2049b, borderModifierNodeElement.f2049b);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        C0277v c0277v = (C0277v) nVar;
        float f = c0277v.f4058t;
        float f2 = g.f167e;
        boolean zA = E0.e.a(f, f2);
        S.b bVar = c0277v.f4061w;
        if (!zA) {
            c0277v.f4058t = f2;
            bVar.v0();
        }
        K k2 = c0277v.f4059u;
        K k3 = this.f2048a;
        if (!i.a(k2, k3)) {
            c0277v.f4059u = k3;
            bVar.v0();
        }
        I i2 = c0277v.f4060v;
        I i3 = this.f2049b;
        if (i.a(i2, i3)) {
            return;
        }
        c0277v.f4060v = i3;
        bVar.v0();
    }

    public final int hashCode() {
        return this.f2049b.hashCode() + ((this.f2048a.hashCode() + (Float.hashCode(g.f167e) * 31)) * 31);
    }

    public final String toString() {
        return "BorderModifierNodeElement(width=" + ((Object) E0.e.b(g.f167e)) + ", brush=" + this.f2048a + ", shape=" + this.f2049b + ')';
    }
}
