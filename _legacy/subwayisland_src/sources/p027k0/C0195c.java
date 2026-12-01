package p027k0;

import D0.f;
import java.text.BreakIterator;
import p045s0.C;
import w1.i;

/* JADX INFO: renamed from: k0.c, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0195c extends AbstractC0193b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static C0195c f3487e;
    public static C0195c f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static C0195c f3488g;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f3489c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object f3490d;

    @Override // p027k0.AbstractC0193b
    public final int[] a(int i2) {
        int iE;
        switch (this.f3489c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i2 >= length) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f3490d;
                    if (breakIterator == null) {
                        i.i("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i2)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f3490d;
                        if (breakIterator2 == null) {
                            i.i("impl");
                            throw null;
                        }
                        int iFollowing = breakIterator2.following(i2);
                        if (iFollowing == -1) {
                            return null;
                        }
                        return b(i2, iFollowing);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f3490d;
                    if (breakIterator3 == null) {
                        i.i("impl");
                        throw null;
                    }
                    i2 = breakIterator3.following(i2);
                } while (i2 != -1);
                return null;
            case 1:
                if (c().length() <= 0 || i2 >= c().length()) {
                    return null;
                }
                if (i2 < 0) {
                    i2 = 0;
                }
                while (!h(i2) && (!h(i2) || (i2 != 0 && h(i2 - 1)))) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f3490d;
                    if (breakIterator4 == null) {
                        i.i("impl");
                        throw null;
                    }
                    i2 = breakIterator4.following(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f3490d;
                if (breakIterator5 == null) {
                    i.i("impl");
                    throw null;
                }
                int iFollowing2 = breakIterator5.following(i2);
                if (iFollowing2 == -1 || !g(iFollowing2)) {
                    return null;
                }
                return b(i2, iFollowing2);
            default:
                if (c().length() <= 0 || i2 >= c().length()) {
                    return null;
                }
                f fVar = f.f662e;
                if (i2 < 0) {
                    C c2 = (C) this.f3490d;
                    if (c2 == null) {
                        i.i("layoutResult");
                        throw null;
                    }
                    iE = c2.e(0);
                } else {
                    C c3 = (C) this.f3490d;
                    if (c3 == null) {
                        i.i("layoutResult");
                        throw null;
                    }
                    int iE2 = c3.e(i2);
                    iE = e(iE2, fVar) == i2 ? iE2 : iE2 + 1;
                }
                C c4 = (C) this.f3490d;
                if (c4 == null) {
                    i.i("layoutResult");
                    throw null;
                }
                if (iE >= c4.f4713b.f) {
                    return null;
                }
                return b(e(iE, fVar), e(iE, f.f661d) + 1);
        }
    }

    @Override // p027k0.AbstractC0193b
    public final int[] d(int i2) {
        int iE;
        switch (this.f3489c) {
            case 0:
                int length = c().length();
                if (length <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length) {
                    i2 = length;
                }
                do {
                    BreakIterator breakIterator = (BreakIterator) this.f3490d;
                    if (breakIterator == null) {
                        i.i("impl");
                        throw null;
                    }
                    if (breakIterator.isBoundary(i2)) {
                        BreakIterator breakIterator2 = (BreakIterator) this.f3490d;
                        if (breakIterator2 == null) {
                            i.i("impl");
                            throw null;
                        }
                        int iPreceding = breakIterator2.preceding(i2);
                        if (iPreceding == -1) {
                            return null;
                        }
                        return b(iPreceding, i2);
                    }
                    BreakIterator breakIterator3 = (BreakIterator) this.f3490d;
                    if (breakIterator3 == null) {
                        i.i("impl");
                        throw null;
                    }
                    i2 = breakIterator3.preceding(i2);
                } while (i2 != -1);
                return null;
            case 1:
                int length2 = c().length();
                if (length2 <= 0 || i2 <= 0) {
                    return null;
                }
                if (i2 > length2) {
                    i2 = length2;
                }
                while (i2 > 0 && !h(i2 - 1) && !g(i2)) {
                    BreakIterator breakIterator4 = (BreakIterator) this.f3490d;
                    if (breakIterator4 == null) {
                        i.i("impl");
                        throw null;
                    }
                    i2 = breakIterator4.preceding(i2);
                    if (i2 == -1) {
                        return null;
                    }
                }
                BreakIterator breakIterator5 = (BreakIterator) this.f3490d;
                if (breakIterator5 == null) {
                    i.i("impl");
                    throw null;
                }
                int iPreceding2 = breakIterator5.preceding(i2);
                if (iPreceding2 == -1 || !h(iPreceding2)) {
                    return null;
                }
                if (iPreceding2 == 0 || !h(iPreceding2 - 1)) {
                    return b(iPreceding2, i2);
                }
                return null;
            default:
                if (c().length() <= 0 || i2 <= 0) {
                    return null;
                }
                int length3 = c().length();
                f fVar = f.f661d;
                if (i2 > length3) {
                    C c2 = (C) this.f3490d;
                    if (c2 == null) {
                        i.i("layoutResult");
                        throw null;
                    }
                    iE = c2.e(c().length());
                } else {
                    C c3 = (C) this.f3490d;
                    if (c3 == null) {
                        i.i("layoutResult");
                        throw null;
                    }
                    int iE2 = c3.e(i2);
                    iE = e(iE2, fVar) + 1 == i2 ? iE2 : iE2 - 1;
                }
                if (iE < 0) {
                    return null;
                }
                return b(e(iE, f.f662e), e(iE, fVar) + 1);
        }
    }

    public int e(int i2, f fVar) {
        C c2 = (C) this.f3490d;
        if (c2 == null) {
            i.i("layoutResult");
            throw null;
        }
        int iH = c2.h(i2);
        C c3 = (C) this.f3490d;
        if (c3 == null) {
            i.i("layoutResult");
            throw null;
        }
        if (fVar != c3.j(iH)) {
            C c4 = (C) this.f3490d;
            if (c4 != null) {
                return c4.h(i2);
            }
            i.i("layoutResult");
            throw null;
        }
        C c5 = (C) this.f3490d;
        if (c5 != null) {
            return c5.d(i2, false) - 1;
        }
        i.i("layoutResult");
        throw null;
    }

    public void f(String str) {
        switch (this.f3489c) {
            case 0:
                this.f3483a = str;
                BreakIterator breakIterator = (BreakIterator) this.f3490d;
                if (breakIterator != null) {
                    breakIterator.setText(str);
                    return;
                } else {
                    i.i("impl");
                    throw null;
                }
            default:
                this.f3483a = str;
                BreakIterator breakIterator2 = (BreakIterator) this.f3490d;
                if (breakIterator2 != null) {
                    breakIterator2.setText(str);
                    return;
                } else {
                    i.i("impl");
                    throw null;
                }
        }
    }

    public boolean g(int i2) {
        return i2 > 0 && h(i2 + (-1)) && (i2 == c().length() || !h(i2));
    }

    public boolean h(int i2) {
        if (i2 < 0 || i2 >= c().length()) {
            return false;
        }
        return Character.isLetterOrDigit(c().codePointAt(i2));
    }
}
