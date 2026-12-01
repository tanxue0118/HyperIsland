package androidx.compose.foundation.layout;

import E0.e;
import O.n;
import p024j0.O;
import p042r.G;

/* JADX INFO: loaded from: classes.dex */
final class UnspecifiedConstraintsElement extends O {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f2105a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f2106b;

    public UnspecifiedConstraintsElement(float f, float f2) {
        this.f2105a = f;
        this.f2106b = f2;
    }

    @Override // p024j0.O
    public final n e() {
        G g2 = new G();
        g2.f4612q = this.f2105a;
        g2.f4613r = this.f2106b;
        return g2;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof UnspecifiedConstraintsElement)) {
            return false;
        }
        UnspecifiedConstraintsElement unspecifiedConstraintsElement = (UnspecifiedConstraintsElement) obj;
        return e.a(this.f2105a, unspecifiedConstraintsElement.f2105a) && e.a(this.f2106b, unspecifiedConstraintsElement.f2106b);
    }

    @Override // p024j0.O
    public final void f(n nVar) {
        G g2 = (G) nVar;
        g2.f4612q = this.f2105a;
        g2.f4613r = this.f2106b;
    }

    public final int hashCode() {
        return Float.hashCode(this.f2106b) + (Float.hashCode(this.f2105a) * 31);
    }
}
