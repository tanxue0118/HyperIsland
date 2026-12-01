package C;

import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public final class L0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M0 f346a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f347b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f348c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f349d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f350e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f351g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f352h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f353i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final U f354j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f355k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f356l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f357m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public boolean f358n;

    public L0(M0 m2) {
        this.f346a = m2;
        this.f347b = m2.f361d;
        int i2 = m2.f362e;
        this.f348c = i2;
        this.f349d = m2.f;
        this.f350e = m2.f363g;
        this.f352h = i2;
        this.f353i = -1;
        this.f354j = new U();
    }

    public final C0004c a(int i2) {
        ArrayList arrayList = this.f346a.f367k;
        int iK = C0006d.K(arrayList, i2, this.f348c);
        if (iK >= 0) {
            return (C0004c) arrayList.get(iK);
        }
        C0004c c0004c = new C0004c(i2);
        arrayList.add(-(iK + 1), c0004c);
        return c0004c;
    }

    public final Object b(int[] iArr, int i2) {
        int iU;
        if (!C0006d.i(iArr, i2)) {
            return C0024m.f475a;
        }
        int i3 = i2 * 5;
        if (i3 >= iArr.length) {
            iU = iArr.length;
        } else {
            iU = C0006d.u(iArr[i3 + 1] >> 29) + iArr[i3 + 4];
        }
        return this.f349d[iU];
    }

    public final void c() {
        int i2;
        this.f = true;
        M0 m2 = this.f346a;
        m2.getClass();
        if (this.f346a != m2 || (i2 = m2.f364h) <= 0) {
            C0006d.s("Unexpected reader close()");
            throw null;
        }
        m2.f364h = i2 - 1;
    }

    public final void d() {
        if (this.f355k == 0) {
            if (!(this.f351g == this.f352h)) {
                C0006d.s("endGroup() not called at the end of a group");
                throw null;
            }
            int i2 = this.f353i;
            int[] iArr = this.f347b;
            int iN = C0006d.n(iArr, i2);
            this.f353i = iN;
            int i3 = this.f348c;
            this.f352h = iN < 0 ? i3 : C0006d.h(iArr, iN) + iN;
            int iA = this.f354j.a();
            if (iA < 0) {
                this.f356l = 0;
                this.f357m = 0;
            } else {
                this.f356l = iA;
                this.f357m = iN >= i3 - 1 ? this.f350e : C0006d.g(iArr, iN + 1);
            }
        }
    }

    public final Object e() {
        int i2 = this.f351g;
        if (i2 < this.f352h) {
            return b(this.f347b, i2);
        }
        return 0;
    }

    public final int f() {
        int i2 = this.f351g;
        if (i2 >= this.f352h) {
            return 0;
        }
        return this.f347b[i2 * 5];
    }

    public final Object g(int i2, int i3) {
        int[] iArr = this.f347b;
        int iP = C0006d.p(iArr, i2);
        int i4 = i2 + 1;
        int i5 = iP + i3;
        return i5 < (i4 < this.f348c ? iArr[(i4 * 5) + 4] : this.f350e) ? this.f349d[i5] : C0024m.f475a;
    }

    public final Object h() {
        int i2;
        if (this.f355k > 0 || (i2 = this.f356l) >= this.f357m) {
            this.f358n = false;
            return C0024m.f475a;
        }
        this.f358n = true;
        this.f356l = i2 + 1;
        return this.f349d[i2];
    }

    public final Object i(int i2) {
        int[] iArr = this.f347b;
        if (!C0006d.k(iArr, i2)) {
            return null;
        }
        if (!C0006d.k(iArr, i2)) {
            return C0024m.f475a;
        }
        return this.f349d[iArr[(i2 * 5) + 4]];
    }

    public final Object j(int[] iArr, int i2) {
        if (!C0006d.j(iArr, i2)) {
            return null;
        }
        int i3 = i2 * 5;
        return this.f349d[C0006d.u(iArr[i3 + 1] >> 30) + iArr[i3 + 4]];
    }

    public final void k(int i2) {
        if (!(this.f355k == 0)) {
            C0006d.s("Cannot reposition while in an empty region");
            throw null;
        }
        this.f351g = i2;
        int[] iArr = this.f347b;
        int i3 = this.f348c;
        int iN = i2 < i3 ? C0006d.n(iArr, i2) : -1;
        this.f353i = iN;
        if (iN < 0) {
            this.f352h = i3;
        } else {
            this.f352h = C0006d.h(iArr, iN) + iN;
        }
        this.f356l = 0;
        this.f357m = 0;
    }

    public final int l() {
        if (!(this.f355k == 0)) {
            C0006d.s("Cannot skip while in an empty region");
            throw null;
        }
        int i2 = this.f351g;
        int[] iArr = this.f347b;
        int iM = C0006d.k(iArr, i2) ? 1 : C0006d.m(iArr, this.f351g);
        int i3 = this.f351g;
        this.f351g = C0006d.h(iArr, i3) + i3;
        return iM;
    }

    public final void m() {
        if (!(this.f355k == 0)) {
            C0006d.s("Cannot skip the enclosing group while in an empty region");
            throw null;
        }
        this.f351g = this.f352h;
        this.f356l = 0;
        this.f357m = 0;
    }

    public final void n() {
        if (this.f355k <= 0) {
            int i2 = this.f353i;
            int i3 = this.f351g;
            int[] iArr = this.f347b;
            if (!(C0006d.n(iArr, i3) == i2)) {
                C0006d.M("Invalid slot table detected");
                throw null;
            }
            int i4 = this.f356l;
            int i5 = this.f357m;
            U u2 = this.f354j;
            if (i4 == 0 && i5 == 0) {
                u2.b(-1);
            } else {
                u2.b(i4);
            }
            this.f353i = i3;
            this.f352h = C0006d.h(iArr, i3) + i3;
            int i6 = i3 + 1;
            this.f351g = i6;
            this.f356l = C0006d.p(iArr, i3);
            this.f357m = i3 >= this.f348c - 1 ? this.f350e : C0006d.g(iArr, i6);
        }
    }

    public final String toString() {
        return "SlotReader(current=" + this.f351g + ", key=" + f() + ", parent=" + this.f353i + ", end=" + this.f352h + ')';
    }
}
