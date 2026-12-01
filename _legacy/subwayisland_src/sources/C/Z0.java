package C;

/* JADX INFO: loaded from: classes.dex */
public final class Z0 implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Object f437a;

    public Z0(Object obj) {
        this.f437a = obj;
    }

    @Override // C.a1
    public final Object a(InterfaceC0038t0 interfaceC0038t0) {
        return this.f437a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof Z0) && w1.i.a(this.f437a, ((Z0) obj).f437a);
    }

    public final int hashCode() {
        Object obj = this.f437a;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    public final String toString() {
        return "StaticValueHolder(value=" + this.f437a + ')';
    }
}
