package p016g1;

import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2637a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2638b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2639c;

    public j(String str, String str2, String str3) {
        this.f2637a = str;
        this.f2638b = str2;
        this.f2639c = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return i.a(this.f2637a, jVar.f2637a) && i.a(this.f2638b, jVar.f2638b) && i.a(this.f2639c, jVar.f2639c);
    }

    public final int hashCode() {
        int iHashCode = (this.f2638b.hashCode() + (this.f2637a.hashCode() * 31)) * 31;
        String str = this.f2639c;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        return "Result(text=" + this.f2637a + ", source=" + this.f2638b + ", hint=" + this.f2639c + ")";
    }
}
