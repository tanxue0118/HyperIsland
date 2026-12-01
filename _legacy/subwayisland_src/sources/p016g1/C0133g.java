package p016g1;

import android.os.Bundle;
import w1.i;

/* JADX INFO: renamed from: g1.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0133g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2623a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Bundle f2624b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Bundle f2625c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f2626d;

    public C0133g(String str, Bundle bundle, Bundle bundle2, boolean z2) {
        this.f2623a = str;
        this.f2624b = bundle;
        this.f2625c = bundle2;
        this.f2626d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0133g)) {
            return false;
        }
        C0133g c0133g = (C0133g) obj;
        return i.a(this.f2623a, c0133g.f2623a) && i.a(this.f2624b, c0133g.f2624b) && i.a(this.f2625c, c0133g.f2625c) && this.f2626d == c0133g.f2626d;
    }

    public final int hashCode() {
        int iHashCode = (this.f2624b.hashCode() + (this.f2623a.hashCode() * 31)) * 31;
        Bundle bundle = this.f2625c;
        return Boolean.hashCode(this.f2626d) + ((iHashCode + (bundle == null ? 0 : bundle.hashCode())) * 31);
    }

    public final String toString() {
        return "Result(json=" + this.f2623a + ", pics=" + this.f2624b + ", actions=" + this.f2625c + ", custom=" + this.f2626d + ")";
    }
}
