package p041q0;

import p033n.j0;

/* JADX INFO: loaded from: classes.dex */
public final class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j0 f4515a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final j0 f4516b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4517c;

    public f(j0 j0Var, j0 j0Var2, boolean z2) {
        this.f4515a = j0Var;
        this.f4516b = j0Var2;
        this.f4517c = z2;
    }

    public final String toString() {
        return "ScrollAxisRange(value=" + ((Number) this.f4515a.d()).floatValue() + ", maxValue=" + ((Number) this.f4516b.d()).floatValue() + ", reverseScrolling=" + this.f4517c + ')';
    }
}
