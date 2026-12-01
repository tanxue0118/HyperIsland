package androidx.compose.material3;

import O.n;
import p024j0.O;
import p030m.AbstractC0246e;
import p040q.i;
import p058z.K;

/* JADX INFO: loaded from: classes.dex */
final class ThumbElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final i f2146a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f2147b;

    public ThumbElement(i iVar, boolean z2) {
        this.f2146a = iVar;
        this.f2147b = z2;
    }

    @Override // p024j0.O
    public final n e() {
        K k2 = new K();
        k2.f5560q = this.f2146a;
        k2.f5561r = this.f2147b;
        k2.f5565v = Float.NaN;
        k2.f5566w = Float.NaN;
        return k2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ThumbElement)) {
            return false;
        }
        ThumbElement thumbElement = (ThumbElement) obj;
        return w1.i.a(this.f2146a, thumbElement.f2146a) && this.f2147b == thumbElement.f2147b;
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        K k2 = (K) nVar;
        k2.f5560q = this.f2146a;
        boolean z2 = k2.f5561r;
        boolean z3 = this.f2147b;
        if (z2 != z3) {
            p000a.a.y(k2);
        }
        k2.f5561r = z3;
        if (k2.f5564u == null && !Float.isNaN(k2.f5566w)) {
            k2.f5564u = AbstractC0246e.a(k2.f5566w);
        }
        if (k2.f5563t != null || Float.isNaN(k2.f5565v)) {
            return;
        }
        k2.f5563t = AbstractC0246e.a(k2.f5565v);
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f2147b) + (this.f2146a.hashCode() * 31);
    }

    public final String toString() {
        return "ThumbElement(interactionSource=" + this.f2146a + ", checked=" + this.f2147b + ')';
    }
}
