package D0;

import V.AbstractC0106m;
import V.G;
import V.q;

/* JADX INFO: loaded from: classes.dex */
public final class b implements k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final G f652a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f653b;

    public b(G g2, float f) {
        this.f652a = g2;
        this.f653b = f;
    }

    @Override // D0.k
    public final long a() {
        int i2 = q.f1775h;
        return q.f1774g;
    }

    @Override // D0.k
    public final AbstractC0106m b() {
        return this.f652a;
    }

    @Override // D0.k
    public final float c() {
        return this.f653b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return w1.i.a(this.f652a, bVar.f652a) && Float.compare(this.f653b, bVar.f653b) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f653b) + (this.f652a.hashCode() * 31);
    }

    public final String toString() {
        return "BrushStyle(value=" + this.f652a + ", alpha=" + this.f653b + ')';
    }
}
