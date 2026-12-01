package androidx.compose.foundation.layout;

import O.n;
import p024j0.O;
import p030m.AbstractC0248g;
import p042r.u;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: loaded from: classes.dex */
public final class FillElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f2091a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2092b;

    public FillElement(float f, int i2) {
        this.f2091a = i2;
        this.f2092b = f;
    }

    @Override // p024j0.O
    public final n e() {
        u uVar = new u();
        uVar.f4661q = this.f2091a;
        uVar.f4662r = this.f2092b;
        return uVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FillElement)) {
            return false;
        }
        FillElement fillElement = (FillElement) obj;
        return this.f2091a == fillElement.f2091a && this.f2092b == fillElement.f2092b;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        u uVar = (u) nVar;
        uVar.f4661q = this.f2091a;
        uVar.f4662r = this.f2092b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2092b) + (AbstractC0248g.b(this.f2091a) * 31);
    }
}
