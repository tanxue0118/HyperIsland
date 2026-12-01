package p048u;

import E0.e;

/* JADX INFO: loaded from: classes.dex */
public final class b implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f4943a;

    public b(float f) {
        this.f4943a = f;
    }

    @Override // p048u.a
    public final float a(long j2, E0.b bVar) {
        return bVar.j0(this.f4943a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof b) && e.a(this.f4943a, ((b) obj).f4943a);
    }

    public final int hashCode() {
        return Float.hashCode(this.f4943a);
    }

    public final String toString() {
        return "CornerSize(size = " + this.f4943a + ".dp)";
    }
}
