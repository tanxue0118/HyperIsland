package p051v0;

import android.graphics.Paint;
import android.text.style.LineHeightSpan;

/* JADX INFO: loaded from: classes.dex */
public final class g implements LineHeightSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final float f5018a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5019b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final boolean f5020c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final boolean f5021d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final float f5022e;
    public int f = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f5023g = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f5024h = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f5025i = Integer.MIN_VALUE;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public int f5026j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f5027k;

    public g(float f, int i2, boolean z2, boolean z3, float f2) {
        this.f5018a = f;
        this.f5019b = i2;
        this.f5020c = z2;
        this.f5021d = z3;
        this.f5022e = f2;
        if ((0.0f > f2 || f2 > 1.0f) && f2 != -1.0f) {
            throw new IllegalStateException("topRatio should be in [0..1] range or -1");
        }
    }

    @Override // android.text.style.LineHeightSpan
    public final void chooseHeight(CharSequence charSequence, int i2, int i3, int i4, int i5, Paint.FontMetricsInt fontMetricsInt) {
        int i6 = fontMetricsInt.descent;
        int i7 = fontMetricsInt.ascent;
        if (i6 - i7 <= 0) {
            return;
        }
        boolean z2 = i2 == 0;
        boolean z3 = i3 == this.f5019b;
        boolean z4 = this.f5021d;
        boolean z5 = this.f5020c;
        if (z2 && z3 && z5 && z4) {
            return;
        }
        if (this.f == Integer.MIN_VALUE) {
            int i8 = i6 - i7;
            int iCeil = (int) Math.ceil(this.f5018a);
            int i9 = iCeil - i8;
            float fAbs = this.f5022e;
            if (fAbs == -1.0f) {
                fAbs = Math.abs(fontMetricsInt.ascent) / (fontMetricsInt.descent - fontMetricsInt.ascent);
            }
            int iCeil2 = (int) (i9 <= 0 ? Math.ceil(i9 * fAbs) : Math.ceil((1.0f - fAbs) * i9));
            int i10 = fontMetricsInt.descent;
            int i11 = iCeil2 + i10;
            this.f5024h = i11;
            int i12 = i11 - iCeil;
            this.f5023g = i12;
            if (z5) {
                i12 = fontMetricsInt.ascent;
            }
            this.f = i12;
            if (z4) {
                i11 = i10;
            }
            this.f5025i = i11;
            this.f5026j = fontMetricsInt.ascent - i12;
            this.f5027k = i11 - i10;
        }
        fontMetricsInt.ascent = z2 ? this.f : this.f5023g;
        fontMetricsInt.descent = z3 ? this.f5025i : this.f5024h;
    }
}
