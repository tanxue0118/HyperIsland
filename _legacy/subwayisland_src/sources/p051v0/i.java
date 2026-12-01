package p051v0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class i extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5032a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f5033b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final float f5034c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float f5035d;

    public i(int i2, float f, float f2, float f3) {
        this.f5032a = i2;
        this.f5033b = f;
        this.f5034c = f2;
        this.f5035d = f3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setShadowLayer(this.f5035d, this.f5033b, this.f5034c, this.f5032a);
    }
}
