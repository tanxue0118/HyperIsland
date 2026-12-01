package p041q0;

import p025j1.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4507a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f4508b;

    public a(String str, c cVar) {
        this.f4507a = str;
        this.f4508b = cVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return i.a(this.f4507a, aVar.f4507a) && i.a(this.f4508b, aVar.f4508b);
    }

    public final int hashCode() {
        String str = this.f4507a;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        c cVar = this.f4508b;
        return iHashCode + (cVar != null ? cVar.hashCode() : 0);
    }

    public final String toString() {
        return "AccessibilityAction(label=" + this.f4507a + ", action=" + this.f4508b + ')';
    }
}
