package p030m;

import C.AbstractC0026n;
import I1.i;
import w1.j;

/* JADX INFO: loaded from: classes.dex */
public final class E implements InterfaceC0251j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f3749a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f3750b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object f3751c;

    public E(float f, float f2, Object obj) {
        this.f3749a = f;
        this.f3750b = f2;
        this.f3751c = obj;
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [v1.c, w1.j] */
    @Override // p030m.InterfaceC0251j
    public final O a(i iVar) {
        Object obj = this.f3751c;
        return new A0.i(this.f3749a, this.f3750b, obj == null ? null : (p) ((j) iVar.f1145e).j(obj));
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof E)) {
            return false;
        }
        E e2 = (E) obj;
        return e2.f3749a == this.f3749a && e2.f3750b == this.f3750b && w1.i.a(e2.f3751c, this.f3751c);
    }

    public final int hashCode() {
        Object obj = this.f3751c;
        return Float.hashCode(this.f3750b) + AbstractC0026n.a(this.f3749a, (obj != null ? obj.hashCode() : 0) * 31, 31);
    }

    public /* synthetic */ E(Object obj) {
        this(1.0f, 1500.0f, obj);
    }
}
