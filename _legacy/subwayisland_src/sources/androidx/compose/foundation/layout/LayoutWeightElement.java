package androidx.compose.foundation.layout;

import O.n;
import p024j0.O;
import p042r.w;

/* JADX INFO: loaded from: classes.dex */
public final class LayoutWeightElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2093a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2094b;

    public LayoutWeightElement(float f, boolean z2) {
        this.f2093a = f;
        this.f2094b = z2;
    }

    @Override // p024j0.O
    public final n e() {
        w wVar = new w();
        wVar.f4665q = this.f2093a;
        wVar.f4666r = this.f2094b;
        return wVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        LayoutWeightElement layoutWeightElement = obj instanceof LayoutWeightElement ? (LayoutWeightElement) obj : null;
        if (layoutWeightElement == null) {
            return false;
        }
        return this.f2093a == layoutWeightElement.f2093a && this.f2094b == layoutWeightElement.f2094b;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        w wVar = (w) nVar;
        wVar.f4665q = this.f2093a;
        wVar.f4666r = this.f2094b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2094b) + (Float.hashCode(this.f2093a) * 31);
    }
}
