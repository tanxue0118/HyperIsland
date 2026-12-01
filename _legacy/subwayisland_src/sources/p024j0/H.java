package p024j0;

import C.C0034r0;
import p004b0.c;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class H {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final C0190z f3081a;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public boolean f3083c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public boolean f3084d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public boolean f3085e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3086g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3087h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f3088i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f3089j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public boolean f3090k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public boolean f3091l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f3092m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f3093n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public boolean f3094o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public int f3095p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public F f3097r;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f3082b = 5;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final G f3096q = new G(this);

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public long f3098s = c.b(0, 0, 15);

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final C0034r0 f3099t = new C0034r0(11, this);

    public H(C0190z c0190z) {
        this.f3081a = c0190z;
    }

    public final X a() {
        return (X) this.f3081a.f3271z.f550d;
    }

    public final void b(int i2) {
        int i3 = this.f3092m;
        this.f3092m = i2;
        if ((i3 == 0) != (i2 == 0)) {
            C0190z c0190zQ = this.f3081a.q();
            H h2 = c0190zQ != null ? c0190zQ.f3239A : null;
            if (h2 != null) {
                if (i2 == 0) {
                    h2.b(h2.f3092m - 1);
                } else {
                    h2.b(h2.f3092m + 1);
                }
            }
        }
    }

    public final void c(int i2) {
        int i3 = this.f3095p;
        this.f3095p = i2;
        if ((i3 == 0) != (i2 == 0)) {
            C0190z c0190zQ = this.f3081a.q();
            H h2 = c0190zQ != null ? c0190zQ.f3239A : null;
            if (h2 != null) {
                if (i2 == 0) {
                    h2.c(h2.f3095p - 1);
                } else {
                    h2.c(h2.f3095p + 1);
                }
            }
        }
    }

    public final void d(boolean z2) {
        if (this.f3091l != z2) {
            this.f3091l = z2;
            if (z2 && !this.f3090k) {
                b(this.f3092m + 1);
            } else {
                if (z2 || this.f3090k) {
                    return;
                }
                b(this.f3092m - 1);
            }
        }
    }

    public final void e(boolean z2) {
        if (this.f3090k != z2) {
            this.f3090k = z2;
            if (z2 && !this.f3091l) {
                b(this.f3092m + 1);
            } else {
                if (z2 || this.f3091l) {
                    return;
                }
                b(this.f3092m - 1);
            }
        }
    }

    public final void f(boolean z2) {
        if (this.f3094o != z2) {
            this.f3094o = z2;
            if (z2 && !this.f3093n) {
                c(this.f3095p + 1);
            } else {
                if (z2 || this.f3093n) {
                    return;
                }
                c(this.f3095p - 1);
            }
        }
    }

    public final void g(boolean z2) {
        if (this.f3093n != z2) {
            this.f3093n = z2;
            if (z2 && !this.f3094o) {
                c(this.f3095p + 1);
            } else {
                if (z2 || this.f3094o) {
                    return;
                }
                c(this.f3095p - 1);
            }
        }
    }

    public final void h() {
        G g2 = this.f3096q;
        Object obj = g2.f3073s;
        C0190z c0190z = this.f3081a;
        H h2 = g2.f3062H;
        if ((obj != null || h2.a().H() != null) && g2.f3072r) {
            g2.f3072r = false;
            g2.f3073s = h2.a().H();
            C0190z c0190zQ = c0190z.q();
            if (c0190zQ != null) {
                C0190z.J(c0190zQ, false, 7);
            }
        }
        F f = this.f3097r;
        if (f != null) {
            Object obj2 = f.f3052x;
            H h3 = f.f3054z;
            if (obj2 == null) {
                L lA0 = h3.a().A0();
                i.b(lA0);
                if (lA0.f3119o.H() == null) {
                    return;
                }
            }
            if (f.f3051w) {
                f.f3051w = false;
                L lA1 = h3.a().A0();
                i.b(lA1);
                f.f3052x = lA1.f3119o.H();
                if (c.J(c0190z)) {
                    C0190z c0190zQ2 = c0190z.q();
                    if (c0190zQ2 != null) {
                        C0190z.J(c0190zQ2, false, 7);
                        return;
                    }
                    return;
                }
                C0190z c0190zQ3 = c0190z.q();
                if (c0190zQ3 != null) {
                    C0190z.H(c0190zQ3, false, 7);
                }
            }
        }
    }
}
