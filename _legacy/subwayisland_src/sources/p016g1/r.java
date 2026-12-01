package p016g1;

import C.AbstractC0026n;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import java.util.HashMap;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f2694a = new HashMap();

    public static Bitmap a(boolean z2, int i2, float f, boolean z3) {
        int i3 = (int) (30.0f * f);
        if (i3 < 1) {
            i3 = 1;
        }
        int i4 = (int) (47.0f * f);
        if (i4 < 1) {
            i4 = 1;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
        i.d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f2 = i3 / 2.0f;
        if (z2) {
            float f3 = (z3 ? 6.5f : 5.0f) * f;
            float f4 = i4;
            float f5 = f4 - (15.0f * f);
            canvas.drawCircle(f2, f5, (1.2f * f) + f3, AbstractC0026n.e(1, 1073741824));
            canvas.drawCircle(f2, f5, f3, AbstractC0026n.e(1, i2));
            canvas.drawCircle(f2, f5, f3 * 0.34f, AbstractC0026n.e(1, -1));
            canvas.drawCircle(f2, f4 - (3.0f * f), f * 2.4f, AbstractC0026n.e(1, i2));
        } else {
            float f6 = (z3 ? 9.0f : 7.0f) * f;
            float f7 = i4 - f6;
            float f8 = f * 1.2f;
            canvas.drawCircle(f2, f7, f6 + f8, AbstractC0026n.e(1, 855638016));
            canvas.drawCircle(f2, f7, f6, AbstractC0026n.e(1, 1308622847));
            Paint paint = new Paint(1);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(f8);
            paint.setColor(-1929379841);
            canvas.drawCircle(f2, f7, f6, paint);
        }
        return bitmapCreateBitmap;
    }

    public static Bitmap b(boolean z2, int i2, float f) {
        String str = "e|" + z2 + "|" + i2 + "|" + f;
        HashMap map = f2694a;
        Object objA = map.get(str);
        if (objA == null) {
            objA = a(z2, i2, f, true);
            map.put(str, objA);
        }
        return (Bitmap) objA;
    }

    public static Bitmap c(H h2, int i2, float f) {
        i.e(h2, "mode");
        String str = "f|" + h2 + "|" + i2 + "|" + f;
        HashMap map = f2694a;
        Object obj = map.get(str);
        if (obj == null) {
            int i3 = (int) (60.0f * f);
            if (i3 < 1) {
                i3 = 1;
            }
            int i4 = (int) (47.0f * f);
            if (i4 < 1) {
                i4 = 1;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i3, i4, Bitmap.Config.ARGB_8888);
            i.d(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            float f2 = i3 / 2.0f;
            float f3 = (30.0f * f) / 2.0f;
            float f4 = i4 - f3;
            canvas.drawCircle(f2, f4, (f * 2.5f) + f3, AbstractC0026n.e(1, 855638016));
            canvas.drawCircle(f2, f4, f3, AbstractC0026n.e(1, -1));
            float f5 = f3 * 0.58f;
            Paint paintE = AbstractC0026n.e(1, i2);
            if (h2 == H.f2591e) {
                Paint paintE2 = AbstractC0026n.e(1, -1);
                float f6 = 0.88f * f5;
                float f7 = 0.3f * f5;
                canvas.drawRoundRect(new RectF(f2 - f6, f4 - f6, f2 + f6, (0.7f * f6) + f4), f7, f7, paintE);
                float f8 = 0.66f * f6;
                RectF rectF = new RectF(f2 - f8, f4 - (0.64f * f6), f8 + f2, f4 - (0.06f * f6));
                float f9 = 0.12f * f5;
                canvas.drawRoundRect(rectF, f9, f9, paintE2);
                float f10 = f5 * 0.18f;
                float f11 = 0.48f * f6;
                float f12 = (f6 * 0.72f) + f4;
                canvas.drawCircle(f2 - f11, f12, f10, paintE);
                canvas.drawCircle(f2 + f11, f12, f10, paintE);
            } else {
                Paint paintE3 = AbstractC0026n.e(1, -1);
                float f13 = 0.84f * f5;
                float f14 = 0.42f * f5;
                canvas.drawRoundRect(new RectF(f2 - f13, f4 - f5, f2 + f13, f4 + f5), f14, f14, paintE);
                float f15 = 0.62f * f13;
                RectF rectF2 = new RectF(f2 - f15, f4 - (0.6f * f5), f15 + f2, f4 - (0.04f * f5));
                float f16 = 0.16f * f5;
                canvas.drawRoundRect(rectF2, f16, f16, paintE3);
                float f17 = f13 * 0.44f;
                float f18 = (0.5f * f5) + f4;
                float f19 = f5 * 0.13f;
                canvas.drawCircle(f2 - f17, f18, f19, paintE3);
                canvas.drawCircle(f2 + f17, f18, f19, paintE3);
            }
            map.put(str, bitmapCreateBitmap);
            obj = bitmapCreateBitmap;
        }
        return (Bitmap) obj;
    }

    public static Bitmap d(boolean z2, int i2, float f) {
        String str = "m|" + z2 + "|" + i2 + "|" + f;
        HashMap map = f2694a;
        Object objA = map.get(str);
        if (objA == null) {
            objA = a(z2, i2, f, false);
            map.put(str, objA);
        }
        return (Bitmap) objA;
    }
}
