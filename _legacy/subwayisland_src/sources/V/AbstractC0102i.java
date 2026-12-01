package V;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;

/* JADX INFO: renamed from: V.i, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0102i {
    public static final W.c a(Bitmap bitmap) {
        W.c cVarB;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (cVarB = t.b(colorSpace)) == null) ? W.e.f1859c : cVarB;
    }

    public static final Bitmap b(int i2, int i3, int i4, boolean z2, W.c cVar) {
        return Bitmap.createBitmap((DisplayMetrics) null, i2, i3, AbstractC0106m.A(i4), z2, t.a(cVar));
    }
}
