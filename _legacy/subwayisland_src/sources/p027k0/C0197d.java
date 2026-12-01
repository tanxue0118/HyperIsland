package p027k0;

import D0.f;
import p041q0.l;
import p045s0.C;
import w1.i;

/* JADX INFO: renamed from: k0.d, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0197d extends AbstractC0193b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0197d f3504e;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public C f3505c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public l f3506d;

    @Override // p027k0.AbstractC0193b
    public final int[] a(int i2) {
        int iF;
        if (c().length() <= 0 || i2 >= c().length()) {
            return null;
        }
        try {
            l lVar = this.f3506d;
            if (lVar == null) {
                i.i("node");
                throw null;
            }
            int iRound = Math.round(lVar.e().b());
            if (i2 <= 0) {
                i2 = 0;
            }
            C c2 = this.f3505c;
            if (c2 == null) {
                i.i("layoutResult");
                throw null;
            }
            int iE = c2.e(i2);
            C c3 = this.f3505c;
            if (c3 == null) {
                i.i("layoutResult");
                throw null;
            }
            float fI = c3.i(iE) + iRound;
            C c4 = this.f3505c;
            if (c4 == null) {
                i.i("layoutResult");
                throw null;
            }
            if (c4 == null) {
                i.i("layoutResult");
                throw null;
            }
            if (fI < c4.i(c4.f4713b.f - 1)) {
                C c5 = this.f3505c;
                if (c5 == null) {
                    i.i("layoutResult");
                    throw null;
                }
                iF = c5.f(fI);
            } else {
                C c6 = this.f3505c;
                if (c6 == null) {
                    i.i("layoutResult");
                    throw null;
                }
                iF = c6.f4713b.f;
            }
            return b(i2, e(iF - 1, f.f661d) + 1);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    @Override // p027k0.AbstractC0193b
    public final int[] d(int i2) {
        int iF;
        if (c().length() <= 0 || i2 <= 0) {
            return null;
        }
        try {
            l lVar = this.f3506d;
            if (lVar == null) {
                i.i("node");
                throw null;
            }
            int iRound = Math.round(lVar.e().b());
            int length = c().length();
            if (length <= i2) {
                i2 = length;
            }
            C c2 = this.f3505c;
            if (c2 == null) {
                i.i("layoutResult");
                throw null;
            }
            int iE = c2.e(i2);
            C c3 = this.f3505c;
            if (c3 == null) {
                i.i("layoutResult");
                throw null;
            }
            float fI = c3.i(iE) - iRound;
            if (fI > 0.0f) {
                C c4 = this.f3505c;
                if (c4 == null) {
                    i.i("layoutResult");
                    throw null;
                }
                iF = c4.f(fI);
            } else {
                iF = 0;
            }
            if (i2 == c().length() && iF < iE) {
                iF++;
            }
            return b(e(iF, f.f662e), i2);
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public final int e(int i2, f fVar) {
        C c2 = this.f3505c;
        if (c2 == null) {
            i.i("layoutResult");
            throw null;
        }
        int iH = c2.h(i2);
        C c3 = this.f3505c;
        if (c3 == null) {
            i.i("layoutResult");
            throw null;
        }
        if (fVar != c3.j(iH)) {
            C c4 = this.f3505c;
            if (c4 != null) {
                return c4.h(i2);
            }
            i.i("layoutResult");
            throw null;
        }
        C c5 = this.f3505c;
        if (c5 != null) {
            return c5.d(i2, false) - 1;
        }
        i.i("layoutResult");
        throw null;
    }
}
