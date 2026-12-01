package p051v0;

import android.graphics.Typeface;
import android.text.TextPaint;
import android.text.style.MetricAffectingSpan;

/* JADX INFO: loaded from: classes.dex */
public final class b extends MetricAffectingSpan {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5013a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Object f5014b;

    public /* synthetic */ b(int i2, Object obj) {
        this.f5013a = i2;
        this.f5014b = obj;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        switch (this.f5013a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f5014b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f5014b);
                break;
        }
    }

    @Override // android.text.style.MetricAffectingSpan
    public final void updateMeasureState(TextPaint textPaint) {
        switch (this.f5013a) {
            case 0:
                textPaint.setFontFeatureSettings((String) this.f5014b);
                break;
            default:
                textPaint.setTypeface((Typeface) this.f5014b);
                break;
        }
    }
}
