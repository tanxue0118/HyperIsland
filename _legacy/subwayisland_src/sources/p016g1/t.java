package p016g1;

import C.AbstractC0026n;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2702a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2703b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f2704c;

    public t(int i2, long j2, String str) {
        this.f2702a = str;
        this.f2703b = i2;
        this.f2704c = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return i.a(this.f2702a, tVar.f2702a) && this.f2703b == tVar.f2703b && this.f2704c == tVar.f2704c;
    }

    public final int hashCode() {
        String str = this.f2702a;
        return Long.hashCode(this.f2704c) + AbstractC0026n.b(this.f2703b, (str == null ? 0 : str.hashCode()) * 31, 31);
    }

    public final String toString() {
        return "Session(line=" + this.f2702a + ", maxRemain=" + this.f2703b + ", updatedAt=" + this.f2704c + ")";
    }
}
