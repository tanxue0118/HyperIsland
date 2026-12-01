package p051v0;

import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class a extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5011a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5012b;

    public /* synthetic */ a(float f, int i2) {
        this.f5011a = i2;
        this.f5012b = f;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f5011a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f5012b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f5012b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f5011a) {
            case 0:
                textPaint.baselineShift += (int) Math.ceil(textPaint.ascent() * this.f5012b);
                break;
            default:
                textPaint.setTextSkewX(textPaint.getTextSkewX() + this.f5012b);
                break;
        }
    }
}
