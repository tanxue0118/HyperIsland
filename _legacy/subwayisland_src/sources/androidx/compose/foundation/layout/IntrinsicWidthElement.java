package androidx.compose.foundation.layout;

import O.n;
import p024j0.O;
import p030m.AbstractC0248g;
import p042r.v;

/* JADX INFO: loaded from: classes.dex */
final class IntrinsicWidthElement extends O {
    @Override // p024j0.O
    public final n e() {
        v vVar = new v();
        vVar.f4663q = 2;
        vVar.f4664r = true;
        return vVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof IntrinsicWidthElement ? (IntrinsicWidthElement) obj : null) != null;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        v vVar = (v) nVar;
        vVar.f4663q = 2;
        vVar.f4664r = true;
    }

    public final int hashCode() {
        return Boolean.hashCode(true) + (AbstractC0248g.b(2) * 31);
    }
}
