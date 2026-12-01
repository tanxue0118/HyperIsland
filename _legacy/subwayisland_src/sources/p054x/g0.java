package p054x;

import C.AbstractC0026n;
import p023j.m;
import p023j.v;
import v1.c;

/* JADX INFO: loaded from: classes.dex */
public final class g0 implements K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5297a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5298b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f5299c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final C0344p f5300d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final C0342n f5301e;

    public g0(boolean z2, int i2, int i3, C0344p c0344p, C0342n c0342n) {
        this.f5297a = z2;
        this.f5298b = i2;
        this.f5299c = i3;
        this.f5300d = c0344p;
        this.f5301e = c0342n;
    }

    @Override // p054x.K
    public final boolean a() {
        return this.f5297a;
    }

    @Override // p054x.K
    public final C0342n b() {
        return this.f5301e;
    }

    @Override // p054x.K
    public final C0342n c() {
        return this.f5301e;
    }

    @Override // p054x.K
    public final int d() {
        return this.f5298b;
    }

    @Override // p054x.K
    public final int e() {
        int i2 = this.f5298b;
        int i3 = this.f5299c;
        if (i2 < i3) {
            return 2;
        }
        if (i2 > i3) {
            return 1;
        }
        return this.f5301e.b();
    }

    @Override // p054x.K
    public final boolean f(K k2) {
        if (this.f5300d != null && k2 != null && (k2 instanceof g0)) {
            g0 g0Var = (g0) k2;
            if (this.f5298b == g0Var.f5298b && this.f5299c == g0Var.f5299c && this.f5297a == g0Var.f5297a) {
                C0342n c0342n = this.f5301e;
                c0342n.getClass();
                C0342n c0342n2 = g0Var.f5301e;
                if (c0342n.f5322a == c0342n2.f5322a && c0342n.f5324c == c0342n2.f5324c && c0342n.f5325d == c0342n2.f5325d) {
                    return false;
                }
            }
        }
        return true;
    }

    @Override // p054x.K
    public final C0344p g() {
        return this.f5300d;
    }

    @Override // p054x.K
    public final int h() {
        return this.f5299c;
    }

    @Override // p054x.K
    public final v i(C0344p c0344p) {
        boolean z2 = c0344p.f5332c;
        C0343o c0343o = c0344p.f5331b;
        C0343o c0343o2 = c0344p.f5330a;
        if ((!z2 && c0343o2.f5328b > c0343o.f5328b) || (z2 && c0343o2.f5328b <= c0343o.f5328b)) {
            c0344p = C0344p.a(c0344p, null, null, !z2, 3);
        }
        long j2 = this.f5301e.f5322a;
        v vVar = m.f2970a;
        v vVar2 = new v();
        int iC = vVar2.c(j2);
        vVar2.f3001b[iC] = j2;
        vVar2.f3002c[iC] = c0344p;
        return vVar2;
    }

    @Override // p054x.K
    public final int j() {
        return 1;
    }

    @Override // p054x.K
    public final C0342n k() {
        return this.f5301e;
    }

    @Override // p054x.K
    public final C0342n l() {
        return this.f5301e;
    }

    @Override // p054x.K
    public final void m(c cVar) {
    }

    public final String toString() {
        return "SingleSelectionLayout(isStartHandle=" + this.f5297a + ", crossed=" + AbstractC0026n.r(e()) + ", info=\n\t" + this.f5301e + ')';
    }
}
