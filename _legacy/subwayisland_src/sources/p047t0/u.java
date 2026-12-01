package p047t0;

import android.graphics.Bitmap;
import android.graphics.BlendMode;
import android.graphics.Canvas;
import android.graphics.DrawFilter;
import android.graphics.Matrix;
import android.graphics.NinePatch;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Picture;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.RenderNode;
import android.graphics.fonts.Font;
import android.graphics.text.MeasuredText;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class u extends Canvas {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f4922a;

    @Override // android.graphics.Canvas
    public final boolean clipOutPath(Path path) {
        d dVar = d.f4883a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return dVar.a(canvas, path);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(RectF rectF) {
        d dVar = d.f4883a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return dVar.e(canvas, rectF);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path, Region.Op op) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.clipPath(path, op);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF, Region.Op op) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.clipRect(rectF, op);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void concat(Matrix matrix) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.concat(matrix);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void disableZ() {
        e eVar = e.f4884a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            eVar.a(canvas);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawARGB(int i2, int i3, int i4, int i5) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawARGB(i2, i3, i4, i5);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawArc(RectF rectF, float f, float f2, boolean z2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawArc(rectF, f, f2, z2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, float f, float f2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, f, f2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmapMesh(Bitmap bitmap, int i2, int i3, float[] fArr, int i4, int[] iArr, int i5, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawBitmapMesh(bitmap, i2, i3, fArr, i4, iArr, i5, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawCircle(float f, float f2, float f3, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawCircle(f, f2, f3, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawColor(i2);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float f, float f2, RectF rectF2, float f3, float f4, Paint paint) {
        e eVar = e.f4884a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            eVar.e(canvas, rectF, f, f2, rectF2, f3, f4, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawGlyphs(int[] iArr, int i2, float[] fArr, int i3, int i4, Font font, Paint paint) {
        g gVar = g.f4886a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            gVar.a(canvas, iArr, i2, fArr, i3, i4, font, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLine(float f, float f2, float f3, float f4, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawLine(f, f2, f3, f4, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, int i2, int i3, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawLines(fArr, i2, i3, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(RectF rectF, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawOval(rectF, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPaint(Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPaint(paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, Rect rect, Paint paint) {
        g gVar = g.f4886a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            gVar.b(canvas, ninePatch, rect, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPath(Path path, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPath(path, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPicture(picture);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoint(float f, float f2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPoint(f, f2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, int i2, int i3, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPoints(fArr, i2, i3, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(char[] cArr, int i2, int i3, float[] fArr, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPosText(cArr, i2, i3, fArr, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRGB(int i2, int i3, int i4) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawRGB(i2, i3, i4);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(RectF rectF, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawRect(rectF, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRenderNode(RenderNode renderNode) {
        e eVar = e.f4884a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            eVar.g(canvas, renderNode);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(RectF rectF, float f, float f2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawRoundRect(rectF, f, f2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(char[] cArr, int i2, int i3, float f, float f2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawText(cArr, i2, i3, f, f2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(char[] cArr, int i2, int i3, Path path, float f, float f2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawTextOnPath(cArr, i2, i3, path, f, f2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(char[] cArr, int i2, int i3, int i4, int i5, float f, float f2, boolean z2, Paint paint) {
        c cVar = c.f4882a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            cVar.b(canvas, cArr, i2, i3, i4, i5, f, f2, z2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawVertices(Canvas.VertexMode vertexMode, int i2, float[] fArr, int i3, float[] fArr2, int i4, int[] iArr, int i5, short[] sArr, int i6, int i7, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawVertices(vertexMode, i2, fArr, i3, fArr2, i4, iArr, i5, sArr, i6, i7, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void enableZ() {
        e eVar = e.f4884a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            eVar.i(canvas);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean getClipBounds(Rect rect) {
        Canvas canvas = this.f4922a;
        if (canvas == null) {
            i.i("nativeCanvas");
            throw null;
        }
        boolean clipBounds = canvas.getClipBounds(rect);
        if (clipBounds) {
            rect.set(0, 0, rect.width(), Integer.MAX_VALUE);
        }
        return clipBounds;
    }

    @Override // android.graphics.Canvas
    public final int getDensity() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.getDensity();
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final DrawFilter getDrawFilter() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.getDrawFilter();
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getHeight() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.getHeight();
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void getMatrix(Matrix matrix) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.getMatrix(matrix);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapHeight() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.getMaximumBitmapHeight();
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getMaximumBitmapWidth() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.getMaximumBitmapWidth();
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getSaveCount() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.getSaveCount();
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int getWidth() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.getWidth();
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean isOpaque() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.isOpaque();
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.quickReject(rectF, edgeType);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void restore() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.restore();
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void restoreToCount(int i2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.restoreToCount(i2);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void rotate(float f) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.rotate(f);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final int save() {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.save();
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint, int i2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint, i2);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i2, int i3) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i2, i3);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void scale(float f, float f2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.scale(f, f2);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setBitmap(Bitmap bitmap) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.setBitmap(bitmap);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDensity(int i2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.setDensity(i2);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setDrawFilter(DrawFilter drawFilter) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.setDrawFilter(drawFilter);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void setMatrix(Matrix matrix) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.setMatrix(matrix);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void skew(float f, float f2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.skew(f, f2);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void translate(float f, float f2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.translate(f, f2);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(Rect rect) {
        d dVar = d.f4883a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return dVar.d(canvas, rect);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipPath(Path path) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.clipPath(path);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect, Region.Op op) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.clipRect(rect, op);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawArc(float f, float f2, float f3, float f4, float f5, float f6, boolean z2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawArc(f, f2, f3, f4, f5, f6, z2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, RectF rectF, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rectF, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j2) {
        e eVar = e.f4884a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            eVar.c(canvas, j2);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawLines(float[] fArr, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawLines(fArr, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawOval(float f, float f2, float f3, float f4, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawOval(f, f2, f3, f4, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPatch(NinePatch ninePatch, RectF rectF, Paint paint) {
        g gVar = g.f4886a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            gVar.c(canvas, ninePatch, rectF, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, RectF rectF) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPicture(picture, rectF);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPoints(float[] fArr, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPoints(fArr, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPosText(String str, float[] fArr, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPosText(str, fArr, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(Rect rect, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawRect(rect, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRoundRect(float f, float f2, float f3, float f4, float f5, float f6, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawRoundRect(f, f2, f3, f4, f5, f6, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, float f, float f2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawText(str, f, f2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextOnPath(String str, Path path, float f, float f2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawTextOnPath(str, path, f, f2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(RectF rectF) {
        f fVar = f.f4885a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return fVar.c(canvas, rectF);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(RectF rectF, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.saveLayer(rectF, paint);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(RectF rectF, int i2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(rectF, i2);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(float f, float f2, float f3, float f4) {
        d dVar = d.f4883a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return dVar.b(canvas, f, f2, f3, f4);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(RectF rectF) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.clipRect(rectF);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Rect rect, Rect rect2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, rect, rect2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i2, PorterDuff.Mode mode) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawColor(i2, mode);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawPicture(Picture picture, Rect rect) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawPicture(picture, rect);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawRect(float f, float f2, float f3, float f4, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawRect(f, f2, f3, f4, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(String str, int i2, int i3, float f, float f2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawText(str, i2, i3, f, f2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.quickReject(path, edgeType);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f, float f2, float f3, float f4, Paint paint, int i2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.saveLayer(f, f2, f3, f4, paint, i2);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f, float f2, float f3, float f4, int i2, int i3) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f, f2, f3, f4, i2, i3);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipOutRect(int i2, int i3, int i4, int i5) {
        d dVar = d.f4883a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return dVar.c(canvas, i2, i3, i4, i5);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(Rect rect) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.clipRect(rect);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i2, int i3, float f, float f2, int i4, int i5, boolean z2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i2, i3, f, f2, i4, i5, z2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(int i2, BlendMode blendMode) {
        e eVar = e.f4884a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            eVar.b(canvas, i2, blendMode);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawText(CharSequence charSequence, int i2, int i3, float f, float f2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawText(charSequence, i2, i3, f, f2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(Path path) {
        f fVar = f.f4885a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return fVar.b(canvas, path);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayer(float f, float f2, float f3, float f4, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.saveLayer(f, f2, f3, f4, paint);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final int saveLayerAlpha(float f, float f2, float f3, float f4, int i2) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.saveLayerAlpha(f, f2, f3, f4, i2);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f, float f2, float f3, float f4, Region.Op op) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.clipRect(f, f2, f3, f4, op);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(int[] iArr, int i2, int i3, int i4, int i5, int i6, int i7, boolean z2, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawBitmap(iArr, i2, i3, i4, i5, i6, i7, z2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawColor(long j2, BlendMode blendMode) {
        e eVar = e.f4884a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            eVar.d(canvas, j2, blendMode);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawDoubleRoundRect(RectF rectF, float[] fArr, RectF rectF2, float[] fArr2, Paint paint) {
        e eVar = e.f4884a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            eVar.f(canvas, rectF, fArr, rectF2, fArr2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(CharSequence charSequence, int i2, int i3, int i4, int i5, float f, float f2, boolean z2, Paint paint) {
        c cVar = c.f4882a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            cVar.a(canvas, charSequence, i2, i3, i4, i5, f, f2, z2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f, float f2, float f3, float f4, Canvas.EdgeType edgeType) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.quickReject(f, f2, f3, f4, edgeType);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(float f, float f2, float f3, float f4) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.clipRect(f, f2, f3, f4);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawBitmap(Bitmap bitmap, Matrix matrix, Paint paint) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            canvas.drawBitmap(bitmap, matrix, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }

    @Override // android.graphics.Canvas
    public final boolean quickReject(float f, float f2, float f3, float f4) {
        f fVar = f.f4885a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return fVar.a(canvas, f, f2, f3, f4);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final boolean clipRect(int i2, int i3, int i4, int i5) {
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            return canvas.clipRect(i2, i3, i4, i5);
        }
        i.i("nativeCanvas");
        throw null;
    }

    @Override // android.graphics.Canvas
    public final void drawTextRun(MeasuredText measuredText, int i2, int i3, int i4, int i5, float f, float f2, boolean z2, Paint paint) {
        e eVar = e.f4884a;
        Canvas canvas = this.f4922a;
        if (canvas != null) {
            eVar.h(canvas, measuredText, i2, i3, i4, i5, f, f2, z2, paint);
        } else {
            i.i("nativeCanvas");
            throw null;
        }
    }
}
