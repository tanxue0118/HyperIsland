package p042r;

import C.AbstractC0026n;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class B {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public float f4601a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public boolean f4602b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof B)) {
            return false;
        }
        B b2 = (B) obj;
        return Float.compare(this.f4601a, b2.f4601a) == 0 && this.f4602b == b2.f4602b && i.a(null, null) && i.a(null, null);
    }

    public final int hashCode() {
        return AbstractC0026n.c(Float.hashCode(this.f4601a) * 31, 961, this.f4602b);
    }

    public final String toString() {
        return "RowColumnParentData(weight=" + this.f4601a + ", fill=" + this.f4602b + ", crossAxisAlignment=null, flowLayoutData=null)";
    }
}
