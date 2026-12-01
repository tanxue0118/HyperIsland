package p018h0;

import E0.a;
import E0.i;
import p004b0.c;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class v {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2760d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2761e;
    public long f = w.b(0, 0);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public long f2762g = x.f2766a;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public long f2763h = 0;

    public Object H() {
        return null;
    }

    public final int P() {
        return (int) (this.f >> 32);
    }

    public final void Q() {
        this.f2760d = c.s((int) (this.f >> 32), a.j(this.f2762g), a.h(this.f2762g));
        int iS = c.s((int) (this.f & 4294967295L), a.i(this.f2762g), a.g(this.f2762g));
        this.f2761e = iS;
        int i2 = this.f2760d;
        long j2 = this.f;
        this.f2763h = c.d((i2 - ((int) (j2 >> 32))) / 2, (iS - ((int) (j2 & 4294967295L))) / 2);
    }

    public abstract void R(long j2, float f, v1.c cVar);

    public final void T(long j2) {
        if (i.a(this.f, j2)) {
            return;
        }
        this.f = j2;
        Q();
    }

    public final void U(long j2) {
        if (a.b(this.f2762g, j2)) {
            return;
        }
        this.f2762g = j2;
        Q();
    }
}
