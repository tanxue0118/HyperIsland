package p016g1;

import java.util.Iterator;
import java.util.List;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class z {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f2732a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f2733b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f2734c;

    public z(String str, String str2, long j2) {
        i.e(str, "text");
        i.e(str2, "idName");
        this.f2732a = str;
        this.f2733b = str2;
        this.f2734c = j2;
    }

    public final boolean a() {
        List list = A.f2544c;
        if (list != null && list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (E1.i.f0(this.f2733b, (String) it.next(), true)) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return i.a(this.f2732a, zVar.f2732a) && i.a(this.f2733b, zVar.f2733b) && this.f2734c == zVar.f2734c;
    }

    public final int hashCode() {
        return Long.hashCode(this.f2734c) + ((this.f2733b.hashCode() + (this.f2732a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ScreenText(text=" + this.f2732a + ", idName=" + this.f2733b + ", at=" + this.f2734c + ")";
    }
}
