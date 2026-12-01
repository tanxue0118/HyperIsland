package p051v0;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import android.text.style.LeadingMarginSpan;
import p033n.AbstractC0278w;
import p047t0.u;
import p047t0.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class c implements LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(Canvas canvas, Paint paint, int i2, int i3, int i4, int i5, int i6, CharSequence charSequence, int i7, int i8, boolean z2, Layout layout) {
        int lineForOffset;
        if (layout == null || paint == null || (lineForOffset = layout.getLineForOffset(i7)) != layout.getLineCount() - 1) {
            return;
        }
        u uVar = w.f4939a;
        if (layout.getEllipsisCount(lineForOffset) > 0) {
            float fJ = AbstractC0278w.j(layout, lineForOffset, paint) + AbstractC0278w.i(layout, lineForOffset, paint);
            if (fJ == 0.0f) {
                return;
            }
            i.b(canvas);
            canvas.translate(fJ, 0.0f);
        }
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean z2) {
        return 0;
    }
}
