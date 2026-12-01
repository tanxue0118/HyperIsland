package p041q0;

import B1.a;

/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static final d f4511c = new d(new a());

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final a f4512a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4513b = 0;

    public d(a aVar) {
        this.f4512a = aVar;
        if (Float.isNaN(0.0f)) {
            throw new IllegalArgumentException("current must not be NaN");
        }
    }

    public final a a() {
        return this.f4512a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        dVar.getClass();
        return this.f4512a.equals(dVar.f4512a) && this.f4513b == dVar.f4513b;
    }

    public final int hashCode() {
        return ((this.f4512a.hashCode() + (Float.hashCode(0.0f) * 31)) * 31) + this.f4513b;
    }

    public final String toString() {
        return "ProgressBarRangeInfo(current=0.0, range=" + this.f4512a + ", steps=" + this.f4513b + ')';
    }
}
