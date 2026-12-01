package p016g1;

import C.AbstractC0026n;
import java.util.Arrays;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class G {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int[] f2585a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2586b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f2587c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f2588d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f2589e;

    public G(int[] iArr, int i2, boolean z2, int i3, int i4) {
        this.f2585a = iArr;
        this.f2586b = i2;
        this.f2587c = z2;
        this.f2588d = i3;
        this.f2589e = i4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof G)) {
            return false;
        }
        G g2 = (G) obj;
        return i.a(this.f2585a, g2.f2585a) && this.f2586b == g2.f2586b && this.f2587c == g2.f2587c && this.f2588d == g2.f2588d && this.f2589e == g2.f2589e;
    }

    public final int hashCode() {
        return Integer.hashCode(this.f2589e) + AbstractC0026n.b(this.f2588d, AbstractC0026n.c(AbstractC0026n.b(this.f2586b, Arrays.hashCode(this.f2585a) * 31, 31), 31, this.f2587c), 31);
    }

    public final String toString() {
        return "Slots(idx=" + Arrays.toString(this.f2585a) + ", cur=" + this.f2586b + ", atEnd=" + this.f2587c + ", total=" + this.f2588d + ", tripTotal=" + this.f2589e + ")";
    }
}
