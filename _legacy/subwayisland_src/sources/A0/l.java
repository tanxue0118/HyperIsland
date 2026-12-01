package A0;

import V.AbstractC0106m;
import V.H;
import android.text.TextPaint;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
public abstract class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final m f36a = new m(false);

    public static final void a(p045s0.l lVar, V.o oVar, AbstractC0106m abstractC0106m, float f, H h2, D0.h hVar, X.c cVar, int i2) {
        ArrayList arrayList = lVar.f4772h;
        int size = arrayList.size();
        for (int i3 = 0; i3 < size; i3++) {
            p045s0.o oVar2 = (p045s0.o) arrayList.get(i3);
            oVar2.f4779a.f(oVar, abstractC0106m, f, h2, hVar, cVar, i2);
            oVar.p(0.0f, oVar2.f4779a.b());
        }
    }

    public static final void b(TextPaint textPaint, float f) {
        if (Float.isNaN(f)) {
            return;
        }
        if (f < 0.0f) {
            f = 0.0f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        textPaint.setAlpha(Math.round(f * 255));
    }
}
