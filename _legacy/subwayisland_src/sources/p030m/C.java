package p030m;

import I1.i;

/* JADX INFO: loaded from: classes.dex */
public final class C implements InterfaceC0251j {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f3742a = 0;

    @Override // p030m.InterfaceC0251j
    public final O a(i iVar) {
        return new M1.i(this.f3742a);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof C) && ((C) obj).f3742a == this.f3742a;
    }

    public final int hashCode() {
        return this.f3742a;
    }
}
