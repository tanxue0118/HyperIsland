package p054x;

import C.AbstractC0026n;
import U.c;
import p030m.AbstractC0248g;
import p050v.e;

/* JADX INFO: loaded from: classes.dex */
public final class I {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final e f5193a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final long f5194b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5195c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5196d;

    public I(e eVar, long j2, int i2, boolean z2) {
        this.f5193a = eVar;
        this.f5194b = j2;
        this.f5195c = i2;
        this.f5196d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof I)) {
            return false;
        }
        I i2 = (I) obj;
        return this.f5193a == i2.f5193a && c.b(this.f5194b, i2.f5194b) && this.f5195c == i2.f5195c && this.f5196d == i2.f5196d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f5196d) + ((AbstractC0248g.b(this.f5195c) + AbstractC0026n.d(this.f5194b, this.f5193a.hashCode() * 31, 31)) * 31);
    }

    public final String toString() {
        String str;
        StringBuilder sb = new StringBuilder("SelectionHandleInfo(handle=");
        sb.append(this.f5193a);
        sb.append(", position=");
        sb.append((Object) c.j(this.f5194b));
        sb.append(", anchor=");
        int i2 = this.f5195c;
        if (i2 == 1) {
            str = "Left";
        } else if (i2 != 2) {
            str = i2 != 3 ? "null" : "Right";
        } else {
            str = "Middle";
        }
        sb.append(str);
        sb.append(", visible=");
        sb.append(this.f5196d);
        sb.append(')');
        return sb.toString();
    }
}
