package C0;

import V.AbstractC0106m;
import X.c;
import X.f;
import X.g;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.style.CharacterStyle;
import android.text.style.UpdateAppearance;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends CharacterStyle implements UpdateAppearance {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f593a;

    public a(c cVar) {
        this.f593a = cVar;
    }

    @Override // android.text.style.CharacterStyle
    public final void updateDrawState(TextPaint textPaint) {
        Paint.Join join;
        Paint.Cap cap;
        if (textPaint != null) {
            f fVar = f.f1934b;
            c cVar = this.f593a;
            if (i.a(cVar, fVar)) {
                textPaint.setStyle(Paint.Style.FILL);
                return;
            }
            if (cVar instanceof g) {
                textPaint.setStyle(Paint.Style.STROKE);
                g gVar = (g) cVar;
                textPaint.setStrokeWidth(gVar.f1935b);
                textPaint.setStrokeMiter(gVar.f1936c);
                int i2 = gVar.f1938e;
                if (AbstractC0106m.o(i2, 0)) {
                    join = Paint.Join.MITER;
                } else if (AbstractC0106m.o(i2, 1)) {
                    join = Paint.Join.ROUND;
                } else {
                    join = AbstractC0106m.o(i2, 2) ? Paint.Join.BEVEL : Paint.Join.MITER;
                }
                textPaint.setStrokeJoin(join);
                int i3 = gVar.f1937d;
                if (AbstractC0106m.n(i3, 0)) {
                    cap = Paint.Cap.BUTT;
                } else if (AbstractC0106m.n(i3, 1)) {
                    cap = Paint.Cap.ROUND;
                } else {
                    cap = AbstractC0106m.n(i3, 2) ? Paint.Cap.SQUARE : Paint.Cap.BUTT;
                }
                textPaint.setStrokeCap(cap);
                gVar.getClass();
                textPaint.setPathEffect(null);
            }
        }
    }
}
