package C;

/* JADX INFO: renamed from: C.x0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0046x0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public C0045x f576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C0004c f577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public v1.e f578d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f579e;
    public p023j.y f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public p023j.A f580g;

    public C0046x0(C0045x c0045x) {
        this.f576b = c0045x;
    }

    public static boolean a(L l2, p023j.A a2) {
        w1.i.c(l2, "null cannot be cast to non-null type androidx.compose.runtime.DerivedState<kotlin.Any?>");
        return !w1.i.a(l2.h().f, a2.e(l2));
    }

    public final boolean b() {
        if (this.f576b == null) {
            return false;
        }
        C0004c c0004c = this.f577c;
        return c0004c != null ? c0004c.a() : false;
    }

    public final int c(Object obj) {
        int iM;
        C0045x c0045x = this.f576b;
        if (c0045x == null || (iM = c0045x.m(this, obj)) == 0) {
            return 1;
        }
        return iM;
    }

    public final void d() {
        C0045x c0045x = this.f576b;
        if (c0045x != null) {
            c0045x.f571r = true;
        }
        this.f576b = null;
        this.f = null;
        this.f580g = null;
    }

    public final void e(boolean z2) {
        if (z2) {
            this.f575a |= 32;
        } else {
            this.f575a &= -33;
        }
    }
}
