package p048u;

import E0.b;
import U.f;

/* JADX INFO: loaded from: classes.dex */
public final class c implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4944a;

    public c(float f) {
        this.f4944a = f;
        if (f < 0.0f || f > 100.0f) {
            throw new IllegalArgumentException("The percent should be in the range of [0, 100]");
        }
    }

    @Override // p048u.a
    public final float a(long j2, b bVar) {
        return (this.f4944a / 100.0f) * f.c(j2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof c) && Float.compare(this.f4944a, ((c) obj).f4944a) == 0;
    }

    public final int hashCode() {
        return Float.hashCode(this.f4944a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f4944a + "%)";
    }
}
