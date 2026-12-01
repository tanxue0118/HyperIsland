package androidx.compose.foundation;

import O.n;
import p024j0.InterfaceC0173h;
import p024j0.O;
import p033n.V;
import p033n.W;
import p040q.i;

/* JADX INFO: loaded from: classes.dex */
final class IndicationModifierElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f2056a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final W f2057b;

    public IndicationModifierElement(i iVar, W w2) {
        this.f2056a = iVar;
        this.f2057b = w2;
    }

    @Override // p024j0.O
    public final n e() {
        InterfaceC0173h interfaceC0173hB = this.f2057b.b(this.f2056a);
        V v2 = new V();
        v2.f3921s = interfaceC0173hB;
        v2.v0(interfaceC0173hB);
        return v2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IndicationModifierElement)) {
            return false;
        }
        IndicationModifierElement indicationModifierElement = (IndicationModifierElement) obj;
        return w1.i.a(this.f2056a, indicationModifierElement.f2056a) && w1.i.a(this.f2057b, indicationModifierElement.f2057b);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        V v2 = (V) nVar;
        InterfaceC0173h interfaceC0173hB = this.f2057b.b(this.f2056a);
        v2.w0(v2.f3921s);
        v2.f3921s = interfaceC0173hB;
        v2.v0(interfaceC0173hB);
    }

    public final int hashCode() {
        return this.f2057b.hashCode() + (this.f2056a.hashCode() * 31);
    }
}
