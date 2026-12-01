package p016g1;

import C.AbstractC0026n;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import com.subwayisland.R;
import java.util.HashMap;
import p000a.a;
import p019h1.AbstractC0142g;
import p025j1.h;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final HashMap f2693a = new HashMap();

    public static Bitmap a(String str, H h2) {
        float f;
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
        i.d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f2 = 96 / 2.0f;
        canvas.drawCircle(f2, f2, f2 - 1.0f, AbstractC0026n.e(1, AbstractC0142g.f(str, h2)));
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.STROKE);
        paint.setStrokeWidth(3.0f);
        paint.setColor(872415231);
        canvas.drawCircle(f2, f2, f2 - 4.0f, paint);
        Paint paintE = AbstractC0026n.e(1, -1);
        paintE.setTextAlign(Paint.Align.CENTER);
        paintE.setTypeface(Typeface.DEFAULT_BOLD);
        String strT0 = E1.i.t0(E1.i.t0(E1.i.t0(str, "号线"), "线"), "路");
        int length = strT0.length();
        if (length == 1) {
            f = 52.0f;
        } else if (length != 2) {
            f = length != 3 ? 26.0f : 34.0f;
        } else {
            f = 44.0f;
        }
        paintE.setTextSize(f);
        canvas.drawText(strT0, f2, f2 - ((paintE.ascent() + paintE.descent()) / 2.0f), paintE);
        return bitmapCreateBitmap;
    }

    public static Bitmap b(String str, H h2) {
        Paint paint = new Paint(1);
        paint.setColor(-1);
        paint.setTextSize(22.0f);
        paint.setTypeface(Typeface.DEFAULT_BOLD);
        String strS0 = E1.i.s0(E1.i.s0(str, "地铁"), "公交");
        int iMeasureText = (int) (paint.measureText(strS0) + 24);
        if (iMeasureText < 30) {
            iMeasureText = 30;
        }
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iMeasureText, 30, Bitmap.Config.ARGB_8888);
        i.d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        float f = 30;
        RectF rectF = new RectF(0.0f, 0.0f, iMeasureText, f);
        float f2 = f / 2.0f;
        Paint paint2 = new Paint(1);
        paint2.setColor(AbstractC0142g.f(str, h2));
        canvas.drawRoundRect(rectF, f2, f2, paint2);
        canvas.drawText(strS0, 12, f2 - ((paint.ascent() + paint.descent()) / 2.0f), paint);
        return bitmapCreateBitmap;
    }

    public static Bitmap c() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
        i.d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paintE = AbstractC0026n.e(1, -1);
        paintE.setStyle(Paint.Style.FILL);
        paintE.setStrokeWidth(9.0f);
        paintE.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawCircle(54.0f, 18.0f, 9.0f, paintE);
        canvas.drawLine(54.0f, 28.0f, 50.0f, 54.0f, paintE);
        Path path = new Path();
        path.moveTo(50.0f, 54.0f);
        path.lineTo(34.0f, 80.0f);
        path.moveTo(50.0f, 54.0f);
        path.lineTo(70.0f, 78.0f);
        canvas.drawPath(path, paintE);
        Path path2 = new Path();
        path2.moveTo(53.0f, 36.0f);
        path2.lineTo(72.0f, 46.0f);
        path2.moveTo(53.0f, 36.0f);
        path2.lineTo(34.0f, 44.0f);
        canvas.drawPath(path2, paintE);
        return bitmapCreateBitmap;
    }

    public static Bitmap d() {
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(96, 96, Bitmap.Config.ARGB_8888);
        i.d(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        Paint paintE = AbstractC0026n.e(1, -855638017);
        int i2 = 0;
        while (i2 < 3) {
            float f = i2;
            float f2 = (20.0f * f) + 18.0f;
            float f3 = (f * 14.0f) + 16.0f;
            paintE.setAlpha(i2 == 0 ? 255 : 70);
            canvas.drawRoundRect(new RectF(f2, 66.0f - f3, 12.0f + f2, 66.0f), 4.0f, 4.0f, paintE);
            i2++;
        }
        Paint paint = new Paint(1);
        paint.setColor(-38037);
        paint.setStrokeWidth(7.0f);
        paint.setStrokeCap(Paint.Cap.ROUND);
        canvas.drawLine(16.0f, 16.0f, 80.0f, 80.0f, paint);
        return bitmapCreateBitmap;
    }

    public static Icon e(H h2) {
        Object objK;
        i.e(h2, "mode");
        try {
            objK = Icon.createWithResource("com.subwayisland", h2 == H.f2591e ? R.drawable.ic_island_bus : R.drawable.ic_island_subway);
        } catch (Throwable th) {
            objK = a.k(th);
        }
        if (objK instanceof h) {
            objK = null;
        }
        return (Icon) objK;
    }

    public static Bitmap f(Context context, H h2, int i2) {
        Object objK;
        i.e(context, "ctx");
        i.e(h2, "mode");
        String str = "transit|" + h2.name() + "|" + i2;
        HashMap map = f2693a;
        Bitmap bitmap = (Bitmap) map.get(str);
        if (bitmap != null) {
            return bitmap;
        }
        try {
            Drawable drawable = context.getDrawable(h2 == H.f2591e ? R.drawable.ic_island_bus : R.drawable.ic_island_subway);
            if (drawable == null) {
                return null;
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(i2, i2, Bitmap.Config.ARGB_8888);
            i.d(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            drawable.setBounds(0, 0, i2, i2);
            drawable.draw(canvas);
            map.put(str, bitmapCreateBitmap);
            objK = bitmapCreateBitmap;
        } catch (Throwable th) {
            objK = a.k(th);
        }
        return (Bitmap) (objK instanceof h ? null : objK);
    }

    public static Icon g() {
        Object objK;
        HashMap map = f2693a;
        Bitmap bitmap = (Bitmap) map.get("walker");
        if (bitmap == null) {
            try {
                objK = c();
            } catch (Throwable th) {
                objK = a.k(th);
            }
            if (objK instanceof h) {
                objK = null;
            }
            bitmap = (Bitmap) objK;
            if (bitmap == null) {
                bitmap = null;
            } else {
                if (map.size() > 40) {
                    map.clear();
                }
                map.put("walker", bitmap);
            }
        }
        i.b(bitmap);
        Icon iconCreateWithBitmap = Icon.createWithBitmap(bitmap);
        i.d(iconCreateWithBitmap, "let(...)");
        return iconCreateWithBitmap;
    }

    public static Bitmap h(int i2) {
        Object objK;
        if (i2 <= 0) {
            return null;
        }
        String str = "walker:" + i2;
        HashMap map = f2693a;
        Bitmap bitmap = (Bitmap) map.get(str);
        if (bitmap == null) {
            try {
                Bitmap bitmapC = c();
                objK = bitmapC.getWidth() == i2 ? bitmapC : Bitmap.createScaledBitmap(bitmapC, i2, i2, true);
            } catch (Throwable th) {
                objK = a.k(th);
            }
            boolean z2 = objK instanceof h;
            Object obj = objK;
            if (z2) {
                obj = null;
            }
            bitmap = (Bitmap) obj;
            if (bitmap == null) {
                return null;
            }
            if (map.size() > 40) {
                map.clear();
            }
            map.put(str, bitmap);
        }
        return bitmap;
    }

    public static Icon i() {
        Object objK;
        HashMap map = f2693a;
        Bitmap bitmap = (Bitmap) map.get("weak");
        if (bitmap == null) {
            try {
                objK = d();
            } catch (Throwable th) {
                objK = a.k(th);
            }
            if (objK instanceof h) {
                objK = null;
            }
            bitmap = (Bitmap) objK;
            if (bitmap == null) {
                bitmap = null;
            } else {
                if (map.size() > 40) {
                    map.clear();
                }
                map.put("weak", bitmap);
            }
        }
        i.b(bitmap);
        Icon iconCreateWithBitmap = Icon.createWithBitmap(bitmap);
        i.d(iconCreateWithBitmap, "let(...)");
        return iconCreateWithBitmap;
    }
}
