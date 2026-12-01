package p051v0;

import android.text.TextPaint;
import android.text.style.CharacterStyle;

/* JADX INFO: loaded from: classes.dex */
public final class j extends CharacterStyle {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5036a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final boolean f5037b;

    public j(boolean z2, boolean z3) {
        this.f5036a = z2;
        this.f5037b = z3;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        textPaint.setUnderlineText(this.f5036a);
        textPaint.setStrikeThruText(this.f5037b);
    }
}
