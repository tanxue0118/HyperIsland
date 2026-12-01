package C;

import p038p.C0290e;

/* JADX INFO: loaded from: classes.dex */
public final class E implements a1 {
    @Override // C.a1
    public final Object a(InterfaceC0038t0 interfaceC0038t0) {
        return C0290e.f.j(interfaceC0038t0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof E)) {
            return false;
        }
        Object obj2 = C0290e.f;
        ((E) obj).getClass();
        return obj2.equals(obj2);
    }

    public final int hashCode() {
        return C0290e.f.hashCode();
    }

    public final String toString() {
        return "ComputedValueHolder(compute=" + C0290e.f + ')';
    }
}
