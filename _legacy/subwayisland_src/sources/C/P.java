package C;

/* JADX INFO: loaded from: classes.dex */
public final class P implements a1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0029o0 f395a;

    public P(C0029o0 c0029o0) {
        this.f395a = c0029o0;
    }

    @Override // C.a1
    public final Object a(InterfaceC0038t0 interfaceC0038t0) {
        return this.f395a.getValue();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof P) && this.f395a.equals(((P) obj).f395a);
    }

    public final int hashCode() {
        return this.f395a.hashCode();
    }

    public final String toString() {
        return "DynamicValueHolder(state=" + this.f395a + ')';
    }
}
