package p047t0;

import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.os.Trace;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.StaticLayout;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import android.text.TextUtils;
import java.util.NoSuchElementException;
import p033n.AbstractC0278w;
import p045s0.n;
import p049u0.a;
import p051v0.g;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final TextPaint f4923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f4924b;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f4926d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f4927e;
    public final Layout f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f4928g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final int f4929h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final int f4930i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public final float f4931j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final float f4932k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final boolean f4933l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Paint.FontMetricsInt f4934m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final int f4935n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final g[] f4936o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public n f4938q;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f4925c = true;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final Rect f4937p = new Rect();

    /* JADX WARN: Code duplicated, block: B:84:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:87:0x01d7  */
    public v(CharSequence charSequence, float f, TextPaint textPaint, int i2, TextUtils.TruncateAt truncateAt, int i3, boolean z2, int i4, int i5, int i6, int i7, int i8, int i9, k kVar) {
        boolean z3;
        m mVar;
        Layout layoutA;
        long j2;
        g[] gVarArr;
        int i10;
        Paint.FontMetricsInt fontMetricsInt;
        BoringLayout boringLayoutA;
        this.f4923a = textPaint;
        this.f4924b = z2;
        int length = charSequence.length();
        TextDirectionHeuristic textDirectionHeuristicA = w.a(i3);
        Layout.Alignment alignment = t.f4920a;
        Layout.Alignment alignment2 = i2 != 0 ? i2 != 1 ? i2 != 2 ? i2 != 3 ? i2 != 4 ? Layout.Alignment.ALIGN_NORMAL : t.f4921b : t.f4920a : Layout.Alignment.ALIGN_CENTER : Layout.Alignment.ALIGN_OPPOSITE : Layout.Alignment.ALIGN_NORMAL;
        boolean z4 = (charSequence instanceof Spanned) && ((Spanned) charSequence).nextSpanTransition(-1, length, p051v0.a.class) < length;
        Trace.beginSection("TextLayout:initLayout");
        try {
            BoringLayout.Metrics metricsA = kVar.a();
            double d2 = f;
            int iCeil = (int) Math.ceil(d2);
            m mVar2 = q.f4899a;
            if (metricsA == null || kVar.b() > f || z4) {
                z3 = true;
                this.f4933l = false;
                mVar = mVar2;
                layoutA = mVar.a(new s(charSequence, 0, charSequence.length(), textPaint, iCeil, textDirectionHeuristicA, alignment2, i4, truncateAt, (int) Math.ceil(d2), 1.0f, 0.0f, i9, z2, true, i5, i6, i7, i8, null, null));
            } else {
                this.f4933l = true;
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative width");
                }
                if (iCeil < 0) {
                    throw new IllegalArgumentException("negative ellipsized width");
                }
                if (Build.VERSION.SDK_INT >= 33) {
                    z3 = true;
                    boringLayoutA = a.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z2, true, truncateAt, iCeil);
                } else {
                    z3 = true;
                    boringLayoutA = b.a(charSequence, textPaint, iCeil, alignment2, 1.0f, 0.0f, metricsA, z2, truncateAt, iCeil);
                }
                layoutA = boringLayoutA;
                mVar = mVar2;
            }
            this.f = layoutA;
            Trace.endSection();
            int iMin = Math.min(layoutA.getLineCount(), i4);
            this.f4928g = iMin;
            int i11 = iMin - 1;
            this.f4926d = iMin >= i4 && (layoutA.getEllipsisCount(i11) > 0 || layoutA.getLineEnd(i11) != charSequence.length());
            long j3 = w.f4940b;
            if (z2) {
                j2 = j3;
            } else {
                if (this.f4933l ? Build.VERSION.SDK_INT >= 33 ? a.c((BoringLayout) layoutA) : false : Build.VERSION.SDK_INT >= 33 ? p.a((StaticLayout) layoutA) : z3) {
                    j2 = j3;
                } else {
                    TextPaint paint = layoutA.getPaint();
                    CharSequence text = layoutA.getText();
                    Rect rectA = q.a(paint, text, layoutA.getLineStart(0), layoutA.getLineEnd(0));
                    int lineAscent = layoutA.getLineAscent(0);
                    int i12 = rectA.top;
                    int topPadding = i12 < lineAscent ? lineAscent - i12 : layoutA.getTopPadding();
                    rectA = iMin != 1 ? q.a(paint, text, layoutA.getLineStart(i11), layoutA.getLineEnd(i11)) : rectA;
                    int lineDescent = layoutA.getLineDescent(i11);
                    int i13 = rectA.bottom;
                    int bottomPadding = i13 > lineDescent ? i13 - lineDescent : layoutA.getBottomPadding();
                    if (topPadding == 0 && bottomPadding == 0) {
                        j2 = j3;
                    } else {
                        j2 = (((long) topPadding) << 32) | (((long) bottomPadding) & 4294967295L);
                    }
                }
            }
            if (layoutA.getText() instanceof Spanned) {
                CharSequence text2 = layoutA.getText();
                i.c(text2, "null cannot be cast to non-null type android.text.Spanned");
                if (q.b((Spanned) text2, g.class) || layoutA.getText().length() <= 0) {
                    CharSequence text3 = layoutA.getText();
                    i.c(text3, "null cannot be cast to non-null type android.text.Spanned");
                    gVarArr = (g[]) ((Spanned) text3).getSpans(0, layoutA.getText().length(), g.class);
                } else {
                    gVarArr = null;
                }
            } else {
                gVarArr = null;
            }
            this.f4936o = gVarArr;
            if (gVarArr != null) {
                int iMax = 0;
                int iMax2 = 0;
                for (g gVar : gVarArr) {
                    int i14 = gVar.f5026j;
                    iMax = i14 < 0 ? Math.max(iMax, Math.abs(i14)) : iMax;
                    int i15 = gVar.f5027k;
                    if (i15 < 0) {
                        iMax2 = Math.max(iMax, Math.abs(i15));
                    }
                }
                j3 = (iMax == 0 && iMax2 == 0) ? w.f4940b : (((long) iMax) << 32) | (((long) iMax2) & 4294967295L);
            }
            this.f4929h = Math.max((int) (j2 >> 32), (int) (j3 >> 32));
            this.f4930i = Math.max((int) (j2 & 4294967295L), (int) (j3 & 4294967295L));
            TextPaint textPaint2 = this.f4923a;
            g[] gVarArr2 = this.f4936o;
            int i16 = this.f4928g - 1;
            Layout layout = this.f;
            if (layout.getLineStart(i16) != layout.getLineEnd(i16) || gVarArr2 == null || gVarArr2.length == 0) {
                i10 = 0;
                fontMetricsInt = null;
            } else {
                SpannableString spannableString = new SpannableString("\u200b");
                if (gVarArr2.length == 0) {
                    throw new NoSuchElementException("Array is empty.");
                }
                g gVar2 = gVarArr2[0];
                spannableString.setSpan(new g(gVar2.f5018a, spannableString.length(), (i16 == 0 || !gVar2.f5021d) ? gVar2.f5021d : false, gVar2.f5021d, gVar2.f5022e), 0, spannableString.length(), 33);
                i10 = 0;
                StaticLayout staticLayoutA = mVar.a(new s(spannableString, 0, spannableString.length(), textPaint2, Integer.MAX_VALUE, textDirectionHeuristicA, i.f4889a, Integer.MAX_VALUE, null, Integer.MAX_VALUE, 1.0f, 0.0f, 0, this.f4924b, this.f4925c, 0, 0, 0, 0, null, null));
                fontMetricsInt = new Paint.FontMetricsInt();
                fontMetricsInt.ascent = staticLayoutA.getLineAscent(0);
                fontMetricsInt.descent = staticLayoutA.getLineDescent(0);
                fontMetricsInt.top = staticLayoutA.getLineTop(0);
                fontMetricsInt.bottom = staticLayoutA.getLineBottom(0);
            }
            this.f4935n = fontMetricsInt != null ? fontMetricsInt.bottom - ((int) (e(i11) - g(i11))) : i10;
            this.f4934m = fontMetricsInt;
            Layout layout2 = this.f;
            this.f4931j = AbstractC0278w.i(layout2, i11, layout2.getPaint());
            Layout layout3 = this.f;
            this.f4932k = AbstractC0278w.j(layout3, i11, layout3.getPaint());
        } catch (Throwable th) {
            Trace.endSection();
            throw th;
        }
    }

    public final int a() {
        boolean z2 = this.f4926d;
        Layout layout = this.f;
        return (z2 ? layout.getLineBottom(this.f4928g - 1) : layout.getHeight()) + this.f4929h + this.f4930i + this.f4935n;
    }

    public final float b(int i2) {
        if (i2 == this.f4928g - 1) {
            return this.f4931j + this.f4932k;
        }
        return 0.0f;
    }

    public final n c() {
        n nVar = this.f4938q;
        if (nVar != null) {
            return nVar;
        }
        n nVar2 = new n(this.f);
        this.f4938q = nVar2;
        return nVar2;
    }

    public final float d(int i2) {
        Paint.FontMetricsInt fontMetricsInt;
        return this.f4929h + ((i2 != this.f4928g + (-1) || (fontMetricsInt = this.f4934m) == null) ? this.f.getLineBaseline(i2) : g(i2) - fontMetricsInt.ascent);
    }

    public final float e(int i2) {
        Paint.FontMetricsInt fontMetricsInt;
        int i3 = this.f4928g;
        int i4 = i3 - 1;
        Layout layout = this.f;
        if (i2 != i4 || (fontMetricsInt = this.f4934m) == null) {
            return this.f4929h + layout.getLineBottom(i2) + (i2 == i3 + (-1) ? this.f4930i : 0);
        }
        return layout.getLineBottom(i2 - 1) + fontMetricsInt.bottom;
    }

    public final int f(int i2) {
        Layout layout = this.f;
        return layout.getEllipsisStart(i2) == 0 ? layout.getLineEnd(i2) : layout.getText().length();
    }

    public final float g(int i2) {
        return this.f.getLineTop(i2) + (i2 == 0 ? 0 : this.f4929h);
    }

    public final float h(int i2, boolean z2) {
        return b(this.f.getLineForOffset(i2)) + c().e(i2, true, z2);
    }

    public final float i(int i2, boolean z2) {
        return b(this.f.getLineForOffset(i2)) + c().e(i2, false, z2);
    }
}
