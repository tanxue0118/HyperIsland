package I0;

import C.AbstractC0026n;
import C.D;

/* JADX INFO: loaded from: classes.dex */
public final class A {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f1036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f1037b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f1038c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f1039d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final boolean f1040e;

    public A(boolean z2, boolean z3, boolean z4, int i2, boolean z5, boolean z6) {
        D d2 = o.f1074a;
        int i3 = !z2 ? 262152 : 262144;
        i3 = i2 == 2 ? i3 | 8192 : i3;
        i3 = z6 ? i3 : i3 | 512;
        boolean z7 = i2 == 1;
        this.f1036a = i3;
        this.f1037b = z7;
        this.f1038c = z3;
        this.f1039d = z4;
        this.f1040e = z5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof A)) {
            return false;
        }
        A a2 = (A) obj;
        return this.f1036a == a2.f1036a && this.f1037b == a2.f1037b && this.f1038c == a2.f1038c && this.f1039d == a2.f1039d && this.f1040e == a2.f1040e;
    }

    public final int hashCode() {
        return Boolean.hashCode(false) + AbstractC0026n.c(AbstractC0026n.c(AbstractC0026n.c(AbstractC0026n.c(this.f1036a * 31, 31, this.f1037b), 31, this.f1038c), 31, this.f1039d), 31, this.f1040e);
    }
}
