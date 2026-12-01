package p058z;

import B.j;
import p045s0.F;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class L {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final F f5567a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final F f5568b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final F f5569c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final F f5570d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final F f5571e;
    public final F f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final F f5572g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final F f5573h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final F f5574i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final F f5575j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final F f5576k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final F f5577l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final F f5578m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final F f5579n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final F f5580o;

    public L(F f, F f2, F f3, F f4, F f5, F f6, F f7, int i2) {
        F f8 = j.f246d;
        F f9 = j.f247e;
        F f10 = j.f;
        F f11 = (i2 & 8) != 0 ? j.f248g : f;
        F f12 = j.f249h;
        F f13 = (i2 & 32) != 0 ? j.f250i : f2;
        F f14 = j.f254m;
        F f15 = (i2 & 128) != 0 ? j.f255n : f3;
        F f16 = (i2 & 256) != 0 ? j.f256o : f4;
        F f17 = j.f243a;
        F f18 = (i2 & 1024) != 0 ? j.f244b : f5;
        F f19 = (i2 & 2048) != 0 ? j.f245c : f6;
        F f20 = j.f251j;
        F f21 = j.f252k;
        F f22 = (i2 & 16384) != 0 ? j.f253l : f7;
        this.f5567a = f8;
        this.f5568b = f9;
        this.f5569c = f10;
        this.f5570d = f11;
        this.f5571e = f12;
        this.f = f13;
        this.f5572g = f14;
        this.f5573h = f15;
        this.f5574i = f16;
        this.f5575j = f17;
        this.f5576k = f18;
        this.f5577l = f19;
        this.f5578m = f20;
        this.f5579n = f21;
        this.f5580o = f22;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof L)) {
            return false;
        }
        L l2 = (L) obj;
        return i.a(this.f5567a, l2.f5567a) && i.a(this.f5568b, l2.f5568b) && i.a(this.f5569c, l2.f5569c) && i.a(this.f5570d, l2.f5570d) && i.a(this.f5571e, l2.f5571e) && i.a(this.f, l2.f) && i.a(this.f5572g, l2.f5572g) && i.a(this.f5573h, l2.f5573h) && i.a(this.f5574i, l2.f5574i) && i.a(this.f5575j, l2.f5575j) && i.a(this.f5576k, l2.f5576k) && i.a(this.f5577l, l2.f5577l) && i.a(this.f5578m, l2.f5578m) && i.a(this.f5579n, l2.f5579n) && i.a(this.f5580o, l2.f5580o);
    }

    public final int hashCode() {
        return this.f5580o.hashCode() + ((this.f5579n.hashCode() + ((this.f5578m.hashCode() + ((this.f5577l.hashCode() + ((this.f5576k.hashCode() + ((this.f5575j.hashCode() + ((this.f5574i.hashCode() + ((this.f5573h.hashCode() + ((this.f5572g.hashCode() + ((this.f.hashCode() + ((this.f5571e.hashCode() + ((this.f5570d.hashCode() + ((this.f5569c.hashCode() + ((this.f5568b.hashCode() + (this.f5567a.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "Typography(displayLarge=" + this.f5567a + ", displayMedium=" + this.f5568b + ",displaySmall=" + this.f5569c + ", headlineLarge=" + this.f5570d + ", headlineMedium=" + this.f5571e + ", headlineSmall=" + this.f + ", titleLarge=" + this.f5572g + ", titleMedium=" + this.f5573h + ", titleSmall=" + this.f5574i + ", bodyLarge=" + this.f5575j + ", bodyMedium=" + this.f5576k + ", bodySmall=" + this.f5577l + ", labelLarge=" + this.f5578m + ", labelMedium=" + this.f5579n + ", labelSmall=" + this.f5580o + ')';
    }
}
