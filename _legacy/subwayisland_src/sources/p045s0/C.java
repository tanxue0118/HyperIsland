package p045s0;

import C.AbstractC0026n;
import D0.f;
import U.c;
import U.d;
import android.graphics.RectF;
import android.text.Layout;
import java.text.BreakIterator;
import java.util.ArrayList;
import p000a.a;
import p028k1.l;
import p028k1.m;
import p033n.AbstractC0274s;
import p033n.AbstractC0278w;
import p047t0.v;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class C {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final B f4712a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f4713b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final long f4714c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f4715d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f4716e;
    public final ArrayList f;

    public C(B b2, l lVar, long j2) {
        this.f4712a = b2;
        this.f4713b = lVar;
        this.f4714c = j2;
        ArrayList arrayList = lVar.f4772h;
        float fD = 0.0f;
        this.f4715d = arrayList.isEmpty() ? 0.0f : ((o) arrayList.get(0)).f4779a.f4733d.d(0);
        if (!arrayList.isEmpty()) {
            o oVar = (o) l.l0(arrayList);
            v vVar = oVar.f4779a.f4733d;
            fD = vVar.d(vVar.f4928g - 1) + oVar.f;
        }
        this.f4716e = fD;
        this.f = lVar.f4771g;
    }

    public final f a(int i2) {
        l lVar = this.f4713b;
        lVar.b(i2);
        int length = ((C0325e) lVar.f4766a.f4775b).f4747a.length();
        ArrayList arrayList = lVar.f4772h;
        o oVar = (o) arrayList.get(i2 == length ? m.X(arrayList) : AbstractC0278w.f(i2, arrayList));
        return oVar.f4779a.f4733d.f.isRtlCharAt(oVar.a(i2)) ? f.f662e : f.f661d;
    }

    public final d b(int i2) {
        float fI;
        float fI2;
        float fH;
        float fH2;
        l lVar = this.f4713b;
        C0325e c0325e = (C0325e) lVar.f4766a.f4775b;
        if (i2 < 0 || i2 >= c0325e.f4747a.length()) {
            throw new IllegalArgumentException(("offset(" + i2 + ") is out of bounds [0, " + c0325e.f4747a.length() + ')').toString());
        }
        ArrayList arrayList = lVar.f4772h;
        o oVar = (o) arrayList.get(AbstractC0278w.f(i2, arrayList));
        C0321a c0321a = oVar.f4779a;
        int iA = oVar.a(i2);
        CharSequence charSequence = c0321a.f4734e;
        if (iA < 0 || iA >= charSequence.length()) {
            throw new IllegalArgumentException(("offset(" + iA + ") is out of bounds [0," + charSequence.length() + ')').toString());
        }
        v vVar = c0321a.f4733d;
        Layout layout = vVar.f;
        int lineForOffset = layout.getLineForOffset(iA);
        float fG = vVar.g(lineForOffset);
        float fE = vVar.e(lineForOffset);
        boolean z2 = layout.getParagraphDirection(lineForOffset) == 1;
        boolean zIsRtlCharAt = layout.isRtlCharAt(iA);
        if (!z2 || zIsRtlCharAt) {
            if (z2 && zIsRtlCharAt) {
                fH = vVar.i(iA, false);
                fH2 = vVar.i(iA + 1, true);
            } else if (zIsRtlCharAt) {
                fH = vVar.h(iA, false);
                fH2 = vVar.h(iA + 1, true);
            } else {
                fI = vVar.i(iA, false);
                fI2 = vVar.i(iA + 1, true);
            }
            float f = fH;
            fI = fH2;
            fI2 = f;
        } else {
            fI = vVar.h(iA, false);
            fI2 = vVar.h(iA + 1, true);
        }
        RectF rectF = new RectF(fI, fG, fI2, fE);
        float f2 = rectF.left;
        float f3 = rectF.top;
        float f4 = rectF.right;
        float f5 = rectF.bottom;
        long jB = a.b(0.0f, oVar.f);
        return new d(c.d(jB) + f2, c.e(jB) + f3, c.d(jB) + f4, c.e(jB) + f5);
    }

    public final float c(int i2) {
        l lVar = this.f4713b;
        lVar.c(i2);
        ArrayList arrayList = lVar.f4772h;
        o oVar = (o) arrayList.get(AbstractC0278w.g(i2, arrayList));
        C0321a c0321a = oVar.f4779a;
        return c0321a.f4733d.e(i2 - oVar.f4782d) + oVar.f;
    }

    public final int d(int i2, boolean z2) {
        int iF;
        l lVar = this.f4713b;
        lVar.c(i2);
        ArrayList arrayList = lVar.f4772h;
        o oVar = (o) arrayList.get(AbstractC0278w.g(i2, arrayList));
        C0321a c0321a = oVar.f4779a;
        int i3 = i2 - oVar.f4782d;
        v vVar = c0321a.f4733d;
        if (z2) {
            Layout layout = vVar.f;
            if (layout.getEllipsisStart(i3) == 0) {
                n nVarC = vVar.c();
                Layout layout2 = (Layout) nVarC.f4775b;
                iF = nVarC.f(layout2.getLineEnd(i3), layout2.getLineStart(i3));
            } else {
                iF = layout.getEllipsisStart(i3) + layout.getLineStart(i3);
            }
        } else {
            iF = vVar.f(i3);
        }
        return iF + oVar.f4780b;
    }

    public final int e(int i2) {
        int iF;
        l lVar = this.f4713b;
        int length = ((C0325e) lVar.f4766a.f4775b).f4747a.length();
        ArrayList arrayList = lVar.f4772h;
        if (i2 >= length) {
            iF = m.X(arrayList);
        } else {
            iF = i2 < 0 ? 0 : AbstractC0278w.f(i2, arrayList);
        }
        o oVar = (o) arrayList.get(iF);
        return oVar.f4779a.f4733d.f.getLineForOffset(oVar.a(i2)) + oVar.f4782d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C)) {
            return false;
        }
        C c2 = (C) obj;
        return i.a(this.f4712a, c2.f4712a) && this.f4713b.equals(c2.f4713b) && E0.i.a(this.f4714c, c2.f4714c) && this.f4715d == c2.f4715d && this.f4716e == c2.f4716e && i.a(this.f, c2.f);
    }

    public final int f(float f) {
        ArrayList arrayList = this.f4713b.f4772h;
        o oVar = (o) arrayList.get(AbstractC0278w.h(arrayList, f));
        int i2 = oVar.f4781c - oVar.f4780b;
        int i3 = oVar.f4782d;
        if (i2 == 0) {
            return i3;
        }
        float f2 = f - oVar.f;
        v vVar = oVar.f4779a.f4733d;
        return i3 + vVar.f.getLineForVertical(((int) f2) - vVar.f4929h);
    }

    public final float g(int i2) {
        l lVar = this.f4713b;
        lVar.c(i2);
        ArrayList arrayList = lVar.f4772h;
        o oVar = (o) arrayList.get(AbstractC0278w.g(i2, arrayList));
        C0321a c0321a = oVar.f4779a;
        int i3 = i2 - oVar.f4782d;
        v vVar = c0321a.f4733d;
        return vVar.f.getLineLeft(i3) + (i3 == vVar.f4928g + (-1) ? vVar.f4931j : 0.0f);
    }

    public final int h(int i2) {
        l lVar = this.f4713b;
        lVar.c(i2);
        ArrayList arrayList = lVar.f4772h;
        o oVar = (o) arrayList.get(AbstractC0278w.g(i2, arrayList));
        C0321a c0321a = oVar.f4779a;
        return c0321a.f4733d.f.getLineStart(i2 - oVar.f4782d) + oVar.f4780b;
    }

    public final int hashCode() {
        return this.f.hashCode() + AbstractC0026n.a(this.f4716e, AbstractC0026n.a(this.f4715d, AbstractC0026n.d(this.f4714c, (this.f4713b.hashCode() + (this.f4712a.hashCode() * 31)) * 31, 31), 31), 31);
    }

    public final float i(int i2) {
        l lVar = this.f4713b;
        lVar.c(i2);
        ArrayList arrayList = lVar.f4772h;
        o oVar = (o) arrayList.get(AbstractC0278w.g(i2, arrayList));
        C0321a c0321a = oVar.f4779a;
        return c0321a.f4733d.g(i2 - oVar.f4782d) + oVar.f;
    }

    public final f j(int i2) {
        l lVar = this.f4713b;
        lVar.b(i2);
        int length = ((C0325e) lVar.f4766a.f4775b).f4747a.length();
        ArrayList arrayList = lVar.f4772h;
        o oVar = (o) arrayList.get(i2 == length ? m.X(arrayList) : AbstractC0278w.f(i2, arrayList));
        C0321a c0321a = oVar.f4779a;
        int iA = oVar.a(i2);
        v vVar = c0321a.f4733d;
        return vVar.f.getParagraphDirection(vVar.f.getLineForOffset(iA)) == 1 ? f.f661d : f.f662e;
    }

    public final long k(int i2) {
        int iPreceding;
        int iFollowing;
        int iFollowing2;
        l lVar = this.f4713b;
        lVar.b(i2);
        int length = ((C0325e) lVar.f4766a.f4775b).f4747a.length();
        ArrayList arrayList = lVar.f4772h;
        o oVar = (o) arrayList.get(i2 == length ? m.X(arrayList) : AbstractC0278w.f(i2, arrayList));
        C0321a c0321a = oVar.f4779a;
        int iA = oVar.a(i2);
        v vVar = c0321a.f4733d;
        p049u0.a aVar = vVar.f4927e;
        if (aVar == null) {
            Layout layout = vVar.f;
            aVar = new p049u0.a(layout.getText(), layout.getText().length(), vVar.f4923a.getTextLocale());
            vVar.f4927e = aVar;
        }
        aVar.a(iA);
        BreakIterator breakIterator = aVar.f4952d;
        if (aVar.e(breakIterator.preceding(iA))) {
            aVar.a(iA);
            iPreceding = iA;
            while (iPreceding != -1 && (!aVar.e(iPreceding) || aVar.c(iPreceding))) {
                aVar.a(iPreceding);
                iPreceding = breakIterator.preceding(iPreceding);
            }
        } else {
            aVar.a(iA);
            if (aVar.d(iA)) {
                iPreceding = (!breakIterator.isBoundary(iA) || aVar.b(iA)) ? breakIterator.preceding(iA) : iA;
            } else {
                iPreceding = aVar.b(iA) ? breakIterator.preceding(iA) : -1;
            }
        }
        if (iPreceding == -1) {
            iPreceding = iA;
        }
        aVar.a(iA);
        if (aVar.c(breakIterator.following(iA))) {
            aVar.a(iA);
            iFollowing = iA;
            while (iFollowing != -1 && (aVar.e(iFollowing) || !aVar.c(iFollowing))) {
                aVar.a(iFollowing);
                iFollowing = breakIterator.following(iFollowing);
            }
        } else {
            aVar.a(iA);
            if (aVar.b(iA)) {
                iFollowing2 = (!breakIterator.isBoundary(iA) || aVar.d(iA)) ? breakIterator.following(iA) : iA;
            } else if (aVar.d(iA)) {
                iFollowing2 = breakIterator.following(iA);
            } else {
                iFollowing = -1;
            }
            iFollowing = iFollowing2;
        }
        if (iFollowing != -1) {
            iA = iFollowing;
        }
        long jB = AbstractC0274s.b(iPreceding, iA);
        int i3 = E.f4722c;
        int i4 = oVar.f4780b;
        return AbstractC0274s.b(((int) (jB >> 32)) + i4, ((int) (jB & 4294967295L)) + i4);
    }

    public final String toString() {
        return "TextLayoutResult(layoutInput=" + this.f4712a + ", multiParagraph=" + this.f4713b + ", size=" + ((Object) E0.i.b(this.f4714c)) + ", firstBaseline=" + this.f4715d + ", lastBaseline=" + this.f4716e + ", placeholderRects=" + this.f + ')';
    }
}
