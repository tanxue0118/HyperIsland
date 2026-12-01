package p016g1;

import C.AbstractC0026n;
import E1.p;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Shader;
import android.graphics.Typeface;
import java.util.HashMap;
import p025j1.f;
import w1.i;

/* JADX INFO: renamed from: g1.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0134h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f2627a = new HashMap();

    static {
        new HashMap();
    }

    public static Bitmap a(String str, H h2, int i2, Integer num) {
        int iIntValue;
        int iRgb;
        f fVar;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
        i.d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f = i2;
        float f2 = f / 144.0f;
        H h3 = H.f2591e;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = h2 == h3 ? -15484794 : -13865985;
        }
        int i3 = iIntValue;
        if (num != null) {
            int iIntValue2 = num.intValue();
            iRgb = Color.rgb((int) (((255 - Color.red(iIntValue2)) * 0.34f) + Color.red(iIntValue2)), (int) (((255 - Color.green(iIntValue2)) * 0.34f) + Color.green(iIntValue2)), (int) (((255 - Color.blue(iIntValue2)) * 0.34f) + Color.blue(iIntValue2)));
        } else {
            iRgb = h2 == h3 ? -12263260 : -13250305;
        }
        int i4 = iRgb;
        Paint paint = new Paint(1);
        paint.setShader(new LinearGradient(0.0f, 0.0f, f, f, i3, i4, Shader.TileMode.CLAMP));
        float f3 = 46.0f * f2;
        canvas.drawRoundRect(new RectF(0.0f, 0.0f, f, f), f3, f3, paint);
        float f4 = 4.0f * f2;
        Paint paint2 = new Paint(1);
        paint2.setStyle(Paint.Style.STROKE);
        paint2.setStrokeWidth(3.0f * f2);
        paint2.setColor(872415231);
        float f5 = f - f4;
        float f6 = f3 - f4;
        canvas.drawRoundRect(new RectF(f4, f4, f5, f5), f6, f6, paint2);
        if (p.Z(str, "号线")) {
            fVar = new f(E1.i.h0(str, 2), "号线");
        } else if (str.endsWith("路")) {
            fVar = new f(E1.i.h0(str, 1), "路");
        } else {
            fVar = str.endsWith("线") ? new f(E1.i.h0(str, 1), "线") : new f(str, "");
        }
        String str2 = (String) fVar.f3275d;
        String str3 = (String) fVar.f3276e;
        Paint paintE = AbstractC0026n.e(1, -1);
        paintE.setTextAlign(Paint.Align.CENTER);
        paintE.setTypeface(Typeface.DEFAULT_BOLD);
        float f7 = f / 2.0f;
        float f8 = 42.0f;
        if (str3.length() == 0) {
            int length = str2.length();
            if (length <= 1) {
                f8 = 78.0f;
            } else if (length == 2) {
                f8 = 66.0f;
            } else if (length == 3) {
                f8 = 54.0f;
            }
            paintE.setTextSize(f8 * f2);
            canvas.drawText(str2, f7, f7 - ((paintE.ascent() + paintE.descent()) / 2.0f), paintE);
        } else {
            int length2 = str2.length();
            if (length2 <= 1) {
                f8 = 78.0f;
            } else if (length2 == 2) {
                f8 = 66.0f;
            } else if (length2 == 3) {
                f8 = 54.0f;
            }
            paintE.setTextSize(f8 * 0.82f * f2);
            canvas.drawText(str2, f7, (0.455f * f) - ((paintE.ascent() + paintE.descent()) / 2.0f), paintE);
            paintE.setTextSize(f2 * 26.0f);
            paintE.setAlpha(225);
            canvas.drawText(str3, f7, (f * 0.775f) - ((paintE.ascent() + paintE.descent()) / 2.0f), paintE);
        }
        return bitmapCreateBitmap;
    }
}
