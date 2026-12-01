package p019h1;

import w1.i;

/* JADX INFO: renamed from: h1.u, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0155u {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2885a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2886b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final String f2887c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final String f2888d;

    public C0155u(boolean z2, String str, String str2, String str3) {
        i.e(str, "statusLine");
        i.e(str2, "report");
        i.e(str3, "logText");
        this.f2885a = z2;
        this.f2886b = str;
        this.f2887c = str2;
        this.f2888d = str3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0155u)) {
            return false;
        }
        C0155u c0155u = (C0155u) obj;
        return this.f2885a == c0155u.f2885a && i.a(this.f2886b, c0155u.f2886b) && i.a(this.f2887c, c0155u.f2887c) && i.a(this.f2888d, c0155u.f2888d);
    }

    public final int hashCode() {
        return this.f2888d.hashCode() + ((this.f2887c.hashCode() + ((this.f2886b.hashCode() + (Boolean.hashCode(this.f2885a) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "LogUiState(loading=" + this.f2885a + ", statusLine=" + this.f2886b + ", report=" + this.f2887c + ", logText=" + this.f2888d + ")";
    }
}
