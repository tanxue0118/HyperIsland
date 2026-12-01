package p042r;

import C.AbstractC0026n;
import E0.e;

/* JADX INFO: loaded from: classes.dex */
public final class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4672a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4673b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f4674c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4675d;

    public y(float f, float f2, float f3, float f4) {
        this.f4672a = f;
        this.f4673b = f2;
        this.f4674c = f3;
        this.f4675d = f4;
        if (f < 0.0f) {
            throw new IllegalArgumentException("Start padding must be non-negative");
        }
        if (f2 < 0.0f) {
            throw new IllegalArgumentException("Top padding must be non-negative");
        }
        if (f3 < 0.0f) {
            throw new IllegalArgumentException("End padding must be non-negative");
        }
        if (f4 < 0.0f) {
            throw new IllegalArgumentException("Bottom padding must be non-negative");
        }
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        return e.a(this.f4672a, yVar.f4672a) && e.a(this.f4673b, yVar.f4673b) && e.a(this.f4674c, yVar.f4674c) && e.a(this.f4675d, yVar.f4675d);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4675d) + AbstractC0026n.a(this.f4674c, AbstractC0026n.a(this.f4673b, Float.hashCode(this.f4672a) * 31, 31), 31);
    }

    public final String toString() {
        return "PaddingValues(start=" + ((Object) e.b(this.f4672a)) + ", top=" + ((Object) e.b(this.f4673b)) + ", end=" + ((Object) e.b(this.f4674c)) + ", bottom=" + ((Object) e.b(this.f4675d)) + ')';
    }
}
