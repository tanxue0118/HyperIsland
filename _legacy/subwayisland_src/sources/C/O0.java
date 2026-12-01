package C;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public final class O0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final M0 f372a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int[] f373b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object[] f374c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public ArrayList f375d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashMap f376e;
    public p023j.s f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f377g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f378h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f379i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f380j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f381k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public int f382l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public int f383m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public int f384n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public int f385o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final U f386p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final U f387q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final U f388r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public p023j.s f389s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public int f390t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public int f391u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public int f392v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public boolean f393w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public A0.i f394x;

    public O0(M0 m2) {
        this.f372a = m2;
        int[] iArr = m2.f361d;
        this.f373b = iArr;
        Object[] objArr = m2.f;
        this.f374c = objArr;
        this.f375d = m2.f367k;
        this.f376e = m2.f368l;
        this.f = m2.f369m;
        int i2 = m2.f362e;
        this.f377g = i2;
        this.f378h = (iArr.length / 5) - i2;
        int i3 = m2.f363g;
        this.f381k = i3;
        this.f382l = objArr.length - i3;
        this.f383m = i2;
        this.f386p = new U();
        this.f387q = new U();
        this.f388r = new U();
        this.f391u = i2;
        this.f392v = -1;
    }

    public static int h(int i2, int i3, int i4, int i5) {
        return i2 > i3 ? -(((i5 - i4) - i2) + 1) : i2;
    }

    public final boolean A(int i2, int i3) {
        boolean z2 = false;
        if (i3 > 0) {
            ArrayList arrayList = this.f375d;
            u(i2);
            if (!arrayList.isEmpty()) {
                HashMap map = this.f376e;
                int i4 = i2 + i3;
                int iL = C0006d.l(this.f375d, i4, m() - this.f378h);
                if (iL >= this.f375d.size()) {
                    iL--;
                }
                int i5 = iL + 1;
                int i6 = 0;
                while (iL >= 0) {
                    C0004c c0004c = (C0004c) this.f375d.get(iL);
                    int iC = c(c0004c);
                    if (iC < i2) {
                        break;
                    }
                    if (iC < i4) {
                        c0004c.f444a = Integer.MIN_VALUE;
                        if (map != null) {
                        }
                        if (i6 == 0) {
                            i6 = iL + 1;
                        }
                        i5 = iL;
                    }
                    iL--;
                }
                z2 = i5 < i6;
                if (z2) {
                    this.f375d.subList(i5, i6).clear();
                }
            }
            this.f377g = i2;
            this.f378h += i3;
            int i7 = this.f383m;
            if (i7 > i2) {
                this.f383m = Math.max(i2, i7 - i3);
            }
            int i8 = this.f391u;
            if (i8 >= this.f377g) {
                this.f391u = i8 - i3;
            }
            int i9 = this.f392v;
            if (i9 >= 0 && C0006d.f(this.f373b, p(i9))) {
                K(i9);
            }
        }
        return z2;
    }

    public final void B(int i2, int i3, int i4) {
        if (i3 > 0) {
            int i5 = this.f382l;
            int i6 = i2 + i3;
            v(i6, i4);
            this.f381k = i2;
            this.f382l = i5 + i3;
            p028k1.k.f0(this.f374c, i2, i6);
            int i7 = this.f380j;
            if (i7 >= i2) {
                this.f380j = i7 - i3;
            }
        }
    }

    public final void C() {
        int i2 = this.f391u;
        this.f390t = i2;
        this.f379i = f(this.f373b, p(i2));
    }

    public final int D(int[] iArr, int i2) {
        if (i2 >= m()) {
            return this.f374c.length - this.f382l;
        }
        int iP = C0006d.p(iArr, i2);
        return iP < 0 ? (this.f374c.length - this.f382l) + iP + 1 : iP;
    }

    public final int E(int i2, int i3) {
        int iD = D(this.f373b, p(i2));
        int i4 = iD + i3;
        if (i4 >= iD && i4 < f(this.f373b, p(i2 + 1))) {
            return i4;
        }
        C0006d.s("Write to an invalid slot index " + i3 + " for group " + i2);
        throw null;
    }

    public final T F(int i2) {
        C0004c c0004cI;
        HashMap map = this.f376e;
        if (map == null || (c0004cI = I(i2)) == null) {
            return null;
        }
        return (T) map.get(c0004cI);
    }

    public final void G() {
        if (this.f384n != 0) {
            C0006d.s("Key must be supplied when inserting");
            throw null;
        }
        C0005c0 c0005c0 = C0024m.f475a;
        H(0, c0005c0, false, c0005c0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void H(int i2, Object obj, boolean z2, Object obj2) {
        int i3;
        int i4 = this.f392v;
        Object[] objArr = this.f384n > 0;
        this.f388r.b(this.f385o);
        C0005c0 c0005c0 = C0024m.f475a;
        if (objArr == true) {
            int i5 = this.f390t;
            int iF = f(this.f373b, p(i5));
            r(1);
            this.f379i = iF;
            this.f380j = iF;
            int iP = p(i5);
            int i6 = obj != c0005c0 ? 1 : 0;
            int i7 = (z2 || obj2 == c0005c0) ? 0 : 1;
            int iH = h(iF, this.f381k, this.f382l, this.f374c.length);
            if (iH >= 0 && this.f383m < i5) {
                iH = -(((this.f374c.length - this.f382l) - iH) + 1);
            }
            int[] iArr = this.f373b;
            int i8 = this.f392v;
            int i9 = z2 ? 1073741824 : 0;
            int i10 = i6 != 0 ? 536870912 : 0;
            int i11 = i7 != 0 ? 268435456 : 0;
            int i12 = iP * 5;
            iArr[i12] = i2;
            iArr[i12 + 1] = i9 | i10 | i11;
            iArr[i12 + 2] = i8;
            iArr[i12 + 3] = 0;
            iArr[i12 + 4] = iH;
            int i13 = (z2 ? 1 : 0) + i6 + i7;
            if (i13 > 0) {
                s(i13, i5);
                Object[] objArr2 = this.f374c;
                int i14 = this.f379i;
                if (z2) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                if (i6 != 0) {
                    objArr2[i14] = obj;
                    i14++;
                }
                if (i7 != 0) {
                    objArr2[i14] = obj2;
                    i14++;
                }
                this.f379i = i14;
            }
            this.f385o = 0;
            i3 = i5 + 1;
            this.f392v = i5;
            this.f390t = i3;
            if (i4 >= 0) {
                F(i4);
            }
        } else {
            this.f386p.b(i4);
            this.f387q.b((m() - this.f378h) - this.f391u);
            int i15 = this.f390t;
            int iP2 = p(i15);
            if (!w1.i.a(obj2, c0005c0)) {
                if (z2) {
                    L(this.f390t, obj2);
                } else {
                    J(obj2);
                }
            }
            this.f379i = D(this.f373b, iP2);
            this.f380j = f(this.f373b, p(this.f390t + 1));
            this.f385o = C0006d.m(this.f373b, iP2);
            this.f392v = i15;
            this.f390t = i15 + 1;
            i3 = i15 + this.f373b[(iP2 * 5) + 3];
        }
        this.f391u = i3;
    }

    public final C0004c I(int i2) {
        ArrayList arrayList;
        int iK;
        if (i2 < 0 || i2 >= n() || (iK = C0006d.K((arrayList = this.f375d), i2, n())) < 0) {
            return null;
        }
        return (C0004c) arrayList.get(iK);
    }

    public final void J(Object obj) {
        int iP = p(this.f390t);
        if (!C0006d.i(this.f373b, iP)) {
            C0006d.s("Updating the data of a group that was not created with a data slot");
            throw null;
        }
        Object[] objArr = this.f374c;
        int[] iArr = this.f373b;
        objArr[g(C0006d.u(iArr[(iP * 5) + 1] >> 29) + f(iArr, iP))] = obj;
    }

    public final void K(int i2) {
        if (i2 >= 0) {
            A0.i iVar = this.f394x;
            if (iVar == null) {
                iVar = new A0.i(1);
                this.f394x = iVar;
            }
            iVar.m(i2);
        }
    }

    public final void L(int i2, Object obj) {
        int iP = p(i2);
        int[] iArr = this.f373b;
        if (iP < iArr.length && C0006d.k(iArr, iP)) {
            this.f374c[g(f(this.f373b, iP))] = obj;
            return;
        }
        C0006d.s("Updating the node of a group at " + i2 + " that was not created with as a node group");
        throw null;
    }

    public final void a(int i2) {
        boolean z2 = false;
        if (!(i2 >= 0)) {
            C0006d.s("Cannot seek backwards");
            throw null;
        }
        if (!(this.f384n <= 0)) {
            C0006d.N("Cannot call seek() while inserting");
            throw null;
        }
        if (i2 == 0) {
            return;
        }
        int i3 = this.f390t + i2;
        if (i3 >= this.f392v && i3 <= this.f391u) {
            z2 = true;
        }
        if (z2) {
            this.f390t = i3;
            int iF = f(this.f373b, p(i3));
            this.f379i = iF;
            this.f380j = iF;
            return;
        }
        C0006d.s("Cannot seek outside the current group (" + this.f392v + '-' + this.f391u + ')');
        throw null;
    }

    public final C0004c b(int i2) {
        ArrayList arrayList = this.f375d;
        int iK = C0006d.K(arrayList, i2, n());
        if (iK >= 0) {
            return (C0004c) arrayList.get(iK);
        }
        if (i2 > this.f377g) {
            i2 = -(n() - i2);
        }
        C0004c c0004c = new C0004c(i2);
        arrayList.add(-(iK + 1), c0004c);
        return c0004c;
    }

    public final int c(C0004c c0004c) {
        int i2 = c0004c.f444a;
        return i2 < 0 ? i2 + n() : i2;
    }

    public final void d() {
        int i2 = this.f384n;
        this.f384n = i2 + 1;
        if (i2 == 0) {
            this.f387q.b((m() - this.f378h) - this.f391u);
        }
    }

    public final void e(boolean z2) {
        this.f393w = true;
        if (z2 && this.f386p.f410b == 0) {
            u(n());
            v(this.f374c.length - this.f382l, this.f377g);
            int i2 = this.f381k;
            p028k1.k.f0(this.f374c, i2, this.f382l + i2);
            y();
        }
        int[] iArr = this.f373b;
        int i3 = this.f377g;
        Object[] objArr = this.f374c;
        int i4 = this.f381k;
        ArrayList arrayList = this.f375d;
        HashMap map = this.f376e;
        p023j.s sVar = this.f;
        M0 m2 = this.f372a;
        m2.getClass();
        if (!m2.f365i) {
            C0006d.M("Unexpected writer close()");
            throw null;
        }
        m2.f365i = false;
        m2.f361d = iArr;
        m2.f362e = i3;
        m2.f = objArr;
        m2.f363g = i4;
        m2.f367k = arrayList;
        m2.f368l = map;
        m2.f369m = sVar;
    }

    public final int f(int[] iArr, int i2) {
        if (i2 >= m()) {
            return this.f374c.length - this.f382l;
        }
        int iG = C0006d.g(iArr, i2);
        return iG < 0 ? (this.f374c.length - this.f382l) + iG + 1 : iG;
    }

    public final int g(int i2) {
        return i2 < this.f381k ? i2 : i2 + this.f382l;
    }

    public final void i() {
        p023j.z zVar;
        boolean z2 = this.f384n > 0;
        int i2 = this.f390t;
        int i3 = this.f391u;
        int i4 = this.f392v;
        int iP = p(i4);
        int i5 = this.f385o;
        int i6 = i2 - i4;
        boolean zK = C0006d.k(this.f373b, iP);
        U u2 = this.f388r;
        if (z2) {
            p023j.s sVar = this.f389s;
            if (sVar != null && (zVar = (p023j.z) sVar.e(i4)) != null) {
                Object[] objArr = zVar.f3020a;
                int i7 = zVar.f3021b;
                for (int i8 = 0; i8 < i7; i8++) {
                    x(objArr[i8]);
                }
            }
            C0006d.q(this.f373b, iP, i6);
            C0006d.r(this.f373b, iP, i5);
            int iA = u2.a();
            if (zK) {
                i5 = 1;
            }
            this.f385o = iA + i5;
            int iW = w(this.f373b, i4);
            this.f392v = iW;
            int iN = iW < 0 ? n() : p(iW + 1);
            int iF = iN >= 0 ? f(this.f373b, iN) : 0;
            this.f379i = iF;
            this.f380j = iF;
            return;
        }
        if (i2 != i3) {
            C0006d.s("Expected to be at the end of a group");
            throw null;
        }
        int[] iArr = this.f373b;
        int i9 = iArr[(iP * 5) + 3];
        int iM = C0006d.m(iArr, iP);
        C0006d.q(this.f373b, iP, i6);
        C0006d.r(this.f373b, iP, i5);
        int iA2 = this.f386p.a();
        this.f391u = (m() - this.f378h) - this.f387q.a();
        this.f392v = iA2;
        int iW2 = w(this.f373b, i4);
        int iA3 = u2.a();
        this.f385o = iA3;
        if (iW2 == iA2) {
            this.f385o = iA3 + (zK ? 0 : i5 - iM);
            return;
        }
        int i10 = i6 - i9;
        int i11 = zK ? 0 : i5 - iM;
        if (i10 != 0 || i11 != 0) {
            while (iW2 != 0 && iW2 != iA2 && (i11 != 0 || i10 != 0)) {
                int iP2 = p(iW2);
                if (i10 != 0) {
                    int[] iArr2 = this.f373b;
                    C0006d.q(iArr2, iP2, iArr2[(iP2 * 5) + 3] + i10);
                }
                if (i11 != 0) {
                    int[] iArr3 = this.f373b;
                    C0006d.r(iArr3, iP2, C0006d.m(iArr3, iP2) + i11);
                }
                if (C0006d.k(this.f373b, iP2)) {
                    i11 = 0;
                }
                iW2 = w(this.f373b, iW2);
            }
        }
        this.f385o += i11;
    }

    public final void j() {
        int i2 = this.f384n;
        if (!(i2 > 0)) {
            C0006d.N("Unbalanced begin/end insert");
            throw null;
        }
        int i3 = i2 - 1;
        this.f384n = i3;
        if (i3 == 0) {
            if (this.f388r.f410b == this.f386p.f410b) {
                this.f391u = (m() - this.f378h) - this.f387q.a();
            } else {
                C0006d.s("startGroup/endGroup mismatch while inserting");
                throw null;
            }
        }
    }

    public final void k(int i2) {
        boolean z2 = false;
        if (!(this.f384n <= 0)) {
            C0006d.s("Cannot call ensureStarted() while inserting");
            throw null;
        }
        int i3 = this.f392v;
        if (i3 != i2) {
            if (i2 >= i3 && i2 < this.f391u) {
                z2 = true;
            }
            if (!z2) {
                C0006d.s("Started group at " + i2 + " must be a subgroup of the group at " + i3);
                throw null;
            }
            int i4 = this.f390t;
            int i5 = this.f379i;
            int i6 = this.f380j;
            this.f390t = i2;
            G();
            this.f390t = i4;
            this.f379i = i5;
            this.f380j = i6;
        }
    }

    public final void l(int i2, int i3, int i4) {
        if (i2 >= this.f377g) {
            i2 = -((n() - i2) + 2);
        }
        while (i4 < i3) {
            this.f373b[(p(i4) * 5) + 2] = i2;
            int i5 = this.f373b[(p(i4) * 5) + 3] + i4;
            l(i4, i5, i4 + 1);
            i4 = i5;
        }
    }

    public final int m() {
        return this.f373b.length / 5;
    }

    public final int n() {
        return m() - this.f378h;
    }

    public final int o() {
        return this.f374c.length - this.f382l;
    }

    public final int p(int i2) {
        return i2 < this.f377g ? i2 : i2 + this.f378h;
    }

    public final int q(int i2) {
        return C0006d.h(this.f373b, p(i2));
    }

    public final void r(int i2) {
        if (i2 > 0) {
            int i3 = this.f390t;
            u(i3);
            int i4 = this.f377g;
            int i5 = this.f378h;
            int[] iArr = this.f373b;
            int length = iArr.length / 5;
            int i6 = length - i5;
            if (i5 < i2) {
                int iMax = Math.max(Math.max(length * 2, i6 + i2), 32);
                int[] iArr2 = new int[iMax * 5];
                int i7 = iMax - i6;
                p028k1.k.a0(iArr, iArr2, 0, 0, i4 * 5);
                p028k1.k.a0(iArr, iArr2, (i4 + i7) * 5, (i5 + i4) * 5, length * 5);
                this.f373b = iArr2;
                i5 = i7;
            }
            int i8 = this.f391u;
            if (i8 >= i4) {
                this.f391u = i8 + i2;
            }
            int i9 = i4 + i2;
            this.f377g = i9;
            this.f378h = i5 - i2;
            int iH = h(i6 > 0 ? f(this.f373b, p(i3 + i2)) : 0, this.f383m >= i4 ? this.f381k : 0, this.f382l, this.f374c.length);
            for (int i10 = i4; i10 < i9; i10++) {
                this.f373b[(i10 * 5) + 4] = iH;
            }
            int i11 = this.f383m;
            if (i11 >= i4) {
                this.f383m = i11 + i2;
            }
        }
    }

    public final void s(int i2, int i3) {
        if (i2 > 0) {
            v(this.f379i, i3);
            int i4 = this.f381k;
            int i5 = this.f382l;
            if (i5 < i2) {
                Object[] objArr = this.f374c;
                int length = objArr.length;
                int i6 = length - i5;
                int iMax = Math.max(Math.max(length * 2, i6 + i2), 32);
                Object[] objArr2 = new Object[iMax];
                for (int i7 = 0; i7 < iMax; i7++) {
                    objArr2[i7] = null;
                }
                int i8 = iMax - i6;
                p028k1.k.b0(objArr, objArr2, 0, 0, i4);
                p028k1.k.b0(objArr, objArr2, i4 + i8, i5 + i4, length);
                this.f374c = objArr2;
                i5 = i8;
            }
            int i9 = this.f380j;
            if (i9 >= i4) {
                this.f380j = i9 + i2;
            }
            this.f381k = i4 + i2;
            this.f382l = i5 - i2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void t(M0 m2, int i2) {
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        boolean z2 = false;
        C0006d.J(this.f384n > 0);
        if (i2 == 0 && this.f390t == 0 && this.f372a.f362e == 0) {
            int[] iArr = m2.f361d;
            int i3 = iArr[(i2 * 5) + 3];
            int i4 = m2.f362e;
            if (i3 == i4) {
                int[] iArr2 = this.f373b;
                Object[] objArr3 = this.f374c;
                ArrayList arrayList = this.f375d;
                HashMap map = this.f376e;
                p023j.s sVar = this.f;
                Object[] objArr4 = m2.f;
                int i5 = m2.f363g;
                HashMap map2 = m2.f368l;
                p023j.s sVar2 = m2.f369m;
                this.f373b = iArr;
                this.f374c = objArr4;
                this.f375d = m2.f367k;
                this.f377g = i4;
                this.f378h = (iArr.length / 5) - i4;
                this.f381k = i5;
                this.f382l = objArr4.length - i5;
                this.f383m = i4;
                this.f376e = map2;
                this.f = sVar2;
                m2.f361d = iArr2;
                m2.f362e = objArr2 == true ? 1 : 0;
                m2.f = objArr3;
                m2.f363g = objArr == true ? 1 : 0;
                m2.f367k = arrayList;
                m2.f368l = map;
                m2.f369m = sVar;
                return;
            }
        }
        O0 o0D = m2.d();
        try {
            C0006d.C(o0D, i2, this, true, true, false);
        } finally {
            o0D.e(z2);
        }
    }

    public final String toString() {
        return "SlotWriter(current = " + this.f390t + " end=" + this.f391u + " size = " + n() + " gap=" + this.f377g + '-' + (this.f377g + this.f378h) + ')';
    }

    public final void u(int i2) {
        C0004c c0004c;
        int i3;
        C0004c c0004c2;
        int i4;
        int i5;
        int i6 = this.f378h;
        int i7 = this.f377g;
        if (i7 != i2) {
            if (!this.f375d.isEmpty()) {
                int iM = m() - this.f378h;
                if (i7 < i2) {
                    for (int iL = C0006d.l(this.f375d, i7, iM); iL < this.f375d.size() && (i4 = (c0004c2 = (C0004c) this.f375d.get(iL)).f444a) < 0 && (i5 = i4 + iM) < i2; iL++) {
                        c0004c2.f444a = i5;
                    }
                } else {
                    for (int iL2 = C0006d.l(this.f375d, i2, iM); iL2 < this.f375d.size() && (i3 = (c0004c = (C0004c) this.f375d.get(iL2)).f444a) >= 0; iL2++) {
                        c0004c.f444a = -(iM - i3);
                    }
                }
            }
            if (i6 > 0) {
                int[] iArr = this.f373b;
                int i8 = i2 * 5;
                int i9 = i6 * 5;
                int i10 = i7 * 5;
                if (i2 < i7) {
                    p028k1.k.a0(iArr, iArr, i9 + i8, i8, i10);
                } else {
                    p028k1.k.a0(iArr, iArr, i10, i10 + i9, i8 + i9);
                }
            }
            if (i2 < i7) {
                i7 = i2 + i6;
            }
            int iM2 = m();
            C0006d.J(i7 < iM2);
            while (i7 < iM2) {
                int i11 = (i7 * 5) + 2;
                int i12 = this.f373b[i11];
                int iN = i12 > -2 ? i12 : (n() + i12) - (-2);
                if (iN >= i2) {
                    iN = -((n() - iN) - (-2));
                }
                if (iN != i12) {
                    this.f373b[i11] = iN;
                }
                i7++;
                if (i7 == i2) {
                    i7 += i6;
                }
            }
        }
        this.f377g = i2;
    }

    public final void v(int i2, int i3) {
        int i4 = this.f382l;
        int i5 = this.f381k;
        int i6 = this.f383m;
        if (i5 != i2) {
            Object[] objArr = this.f374c;
            if (i2 < i5) {
                p028k1.k.b0(objArr, objArr, i2 + i4, i2, i5);
            } else {
                p028k1.k.b0(objArr, objArr, i5, i5 + i4, i2 + i4);
            }
        }
        int iMin = Math.min(i3 + 1, n());
        if (i6 != iMin) {
            int length = this.f374c.length - i4;
            if (iMin < i6) {
                int iP = p(iMin);
                int iP2 = p(i6);
                int i7 = this.f377g;
                while (iP < iP2) {
                    int[] iArr = this.f373b;
                    int i8 = (iP * 5) + 4;
                    int i9 = iArr[i8];
                    if (i9 < 0) {
                        C0006d.s("Unexpected anchor value, expected a positive anchor");
                        throw null;
                    }
                    iArr[i8] = -((length - i9) + 1);
                    iP++;
                    if (iP == i7) {
                        iP += this.f378h;
                    }
                }
            } else {
                int iP3 = p(i6);
                int iP4 = p(iMin);
                while (iP3 < iP4) {
                    int[] iArr2 = this.f373b;
                    int i10 = (iP3 * 5) + 4;
                    int i11 = iArr2[i10];
                    if (i11 >= 0) {
                        C0006d.s("Unexpected anchor value, expected a negative anchor");
                        throw null;
                    }
                    iArr2[i10] = i11 + length + 1;
                    iP3++;
                    if (iP3 == this.f377g) {
                        iP3 += this.f378h;
                    }
                }
            }
            this.f383m = iMin;
        }
        this.f381k = i2;
    }

    public final int w(int[] iArr, int i2) {
        int iN = C0006d.n(iArr, p(i2));
        return iN > -2 ? iN : n() + iN + 2;
    }

    public final Object x(Object obj) {
        if (this.f384n > 0) {
            s(1, this.f392v);
        }
        Object[] objArr = this.f374c;
        int i2 = this.f379i;
        this.f379i = i2 + 1;
        Object obj2 = objArr[g(i2)];
        int i3 = this.f379i;
        if (i3 <= this.f380j) {
            this.f374c[g(i3 - 1)] = obj;
            return obj2;
        }
        C0006d.s("Writing to an invalid slot");
        throw null;
    }

    public final void y() {
        boolean z2;
        A0.i iVar = this.f394x;
        if (iVar != null) {
            while (!((List) iVar.f33e).isEmpty()) {
                int iB = iVar.B();
                int iP = p(iB);
                int iQ = iB + 1;
                int iQ2 = q(iB) + iB;
                while (true) {
                    if (iQ >= iQ2) {
                        z2 = false;
                        break;
                    } else {
                        if ((this.f373b[(p(iQ) * 5) + 1] & 201326592) != 0) {
                            z2 = true;
                            break;
                        }
                        iQ += q(iQ);
                    }
                }
                if (C0006d.f(this.f373b, iP) != z2) {
                    int[] iArr = this.f373b;
                    int i2 = (iP * 5) + 1;
                    if (z2) {
                        iArr[i2] = iArr[i2] | 67108864;
                    } else {
                        iArr[i2] = iArr[i2] & (-67108865);
                    }
                    int iW = w(iArr, iB);
                    if (iW >= 0) {
                        iVar.m(iW);
                    }
                }
            }
        }
    }

    public final boolean z() {
        if (this.f384n != 0) {
            C0006d.s("Cannot remove group while inserting");
            throw null;
        }
        int i2 = this.f390t;
        int i3 = this.f379i;
        int iF = f(this.f373b, p(i2));
        int iP = p(this.f390t);
        int iH = C0006d.h(this.f373b, iP) + this.f390t;
        this.f390t = iH;
        this.f379i = f(this.f373b, p(iH));
        int iM = C0006d.k(this.f373b, iP) ? 1 : C0006d.m(this.f373b, iP);
        F(this.f392v);
        A0.i iVar = this.f394x;
        if (iVar != null) {
            while (true) {
                List list = (List) iVar.f33e;
                if (list.isEmpty() || ((Number) p028k1.l.g0(list)).intValue() < i2) {
                    break;
                }
                iVar.B();
            }
        }
        boolean zA = A(i2, this.f390t - i2);
        B(iF, this.f379i - iF, i2 - 1);
        this.f390t = i2;
        this.f379i = i3;
        this.f385o -= iM;
        return zA;
    }
}
