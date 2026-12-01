package p047t0;

import android.os.Build;
import android.text.BoringLayout;
import android.text.Layout;
import android.text.Spanned;
import android.text.TextDirectionHeuristic;
import android.text.TextPaint;
import p051v0.e;
import p051v0.f;

/* JADX INFO: loaded from: classes.dex */
public final class k {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CharSequence f4893a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final TextPaint f4894b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4895c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float f4896d = Float.NaN;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float f4897e = Float.NaN;
    public BoringLayout.Metrics f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f4898g;

    public k(CharSequence charSequence, TextPaint textPaint, int i2) {
        this.f4893a = charSequence;
        this.f4894b = textPaint;
        this.f4895c = i2;
    }

    public final BoringLayout.Metrics a() {
        if (!this.f4898g) {
            TextDirectionHeuristic textDirectionHeuristicA = w.a(this.f4895c);
            int i2 = Build.VERSION.SDK_INT;
            CharSequence charSequence = this.f4893a;
            TextPaint textPaint = this.f4894b;
            this.f = i2 >= 33 ? a.b(charSequence, textPaint, textDirectionHeuristicA) : b.b(charSequence, textPaint, textDirectionHeuristicA);
            this.f4898g = true;
        }
        return this.f;
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0052  */
    public final float b() {
        if (!Float.isNaN(this.f4896d)) {
            return this.f4896d;
        }
        BoringLayout.Metrics metricsA = a();
        float fCeil = metricsA != null ? metricsA.width : -1;
        TextPaint textPaint = this.f4894b;
        CharSequence charSequence = this.f4893a;
        if (fCeil < 0.0f) {
            fCeil = (float) Math.ceil(Layout.getDesiredWidth(charSequence, 0, charSequence.length(), textPaint));
        }
        if (fCeil != 0.0f) {
            if (charSequence instanceof Spanned) {
                Spanned spanned = (Spanned) charSequence;
                if (q.b(spanned, f.class) || q.b(spanned, e.class)) {
                    fCeil += 0.5f;
                } else if (textPaint.getLetterSpacing() != 0.0f) {
                    fCeil += 0.5f;
                }
            } else if (textPaint.getLetterSpacing() != 0.0f) {
                fCeil += 0.5f;
            }
        }
        this.f4896d = fCeil;
        return fCeil;
    }
}
