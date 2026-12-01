package V;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.graphics.Region;

/* JADX INFO: renamed from: V.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0095b implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public Canvas f1748a = AbstractC0096c.f1751a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Rect f1749b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Rect f1750c;

    @Override // V.o
    public final void a() {
        this.f1748a.restore();
    }

    @Override // V.o
    public final void b(long j2, long j3, C0099f c0099f) {
        this.f1748a.drawLine(U.c.d(j2), U.c.e(j2), U.c.d(j3), U.c.e(j3), c0099f.f1753a);
    }

    @Override // V.o
    public final void c(float f, long j2, C0099f c0099f) {
        this.f1748a.drawCircle(U.c.d(j2), U.c.e(j2), f, c0099f.f1753a);
    }

    @Override // V.o
    public final void d(C0098e c0098e, long j2, C0099f c0099f) {
        this.f1748a.drawBitmap(c0098e.f1752a, U.c.d(j2), U.c.e(j2), c0099f.f1753a);
    }

    @Override // V.o
    public final void e(float[] fArr) {
        int i2 = 0;
        while (i2 < 4) {
            int i3 = 0;
            while (i3 < 4) {
                if (fArr[(i2 * 4) + i3] != (i2 == i3 ? 1.0f : 0.0f)) {
                    Matrix matrix = new Matrix();
                    float f = fArr[0];
                    float f2 = fArr[1];
                    float f3 = fArr[2];
                    float f4 = fArr[3];
                    float f5 = fArr[4];
                    float f6 = fArr[5];
                    float f7 = fArr[6];
                    float f8 = fArr[7];
                    float f9 = fArr[8];
                    float f10 = fArr[12];
                    float f11 = fArr[13];
                    float f12 = fArr[15];
                    fArr[0] = f;
                    fArr[1] = f5;
                    fArr[2] = f10;
                    fArr[3] = f2;
                    fArr[4] = f6;
                    fArr[5] = f11;
                    fArr[6] = f4;
                    fArr[7] = f8;
                    fArr[8] = f12;
                    matrix.setValues(fArr);
                    fArr[0] = f;
                    fArr[1] = f2;
                    fArr[2] = f3;
                    fArr[3] = f4;
                    fArr[4] = f5;
                    fArr[5] = f6;
                    fArr[6] = f7;
                    fArr[7] = f8;
                    fArr[8] = f9;
                    this.f1748a.concat(matrix);
                    return;
                }
                i3++;
            }
            i2++;
        }
    }

    @Override // V.o
    public final void f(D d2, int i2) {
        Canvas canvas = this.f1748a;
        if (!(d2 instanceof C0101h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.clipPath(((C0101h) d2).f1759a, i2 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // V.o
    public final void g() {
        p.f1769a.a(this.f1748a, true);
    }

    @Override // V.o
    public final void h(float f, float f2) {
        this.f1748a.scale(f, f2);
    }

    @Override // V.o
    public final void i() {
        this.f1748a.save();
    }

    @Override // V.o
    public final void j(C0098e c0098e, long j2, long j3, long j4, long j5, C0099f c0099f) {
        if (this.f1749b == null) {
            this.f1749b = new Rect();
            this.f1750c = new Rect();
        }
        Canvas canvas = this.f1748a;
        if (c0098e == null) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Bitmap");
        }
        Rect rect = this.f1749b;
        w1.i.b(rect);
        int i2 = (int) (j2 >> 32);
        rect.left = i2;
        int i3 = (int) (j2 & 4294967295L);
        rect.top = i3;
        rect.right = i2 + ((int) (j3 >> 32));
        rect.bottom = i3 + ((int) (j3 & 4294967295L));
        Rect rect2 = this.f1750c;
        w1.i.b(rect2);
        int i4 = (int) (j4 >> 32);
        rect2.left = i4;
        int i5 = (int) (j4 & 4294967295L);
        rect2.top = i5;
        rect2.right = i4 + ((int) (j5 >> 32));
        rect2.bottom = i5 + ((int) (j5 & 4294967295L));
        canvas.drawBitmap(c0098e.f1752a, rect, rect2, c0099f.f1753a);
    }

    @Override // V.o
    public final void l(D d2, C0099f c0099f) {
        Canvas canvas = this.f1748a;
        if (!(d2 instanceof C0101h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        canvas.drawPath(((C0101h) d2).f1759a, c0099f.f1753a);
    }

    @Override // V.o
    public final void m() {
        p.f1769a.a(this.f1748a, false);
    }

    @Override // V.o
    public final void n(float f, float f2, float f3, float f4, int i2) {
        this.f1748a.clipRect(f, f2, f3, f4, i2 == 0 ? Region.Op.DIFFERENCE : Region.Op.INTERSECT);
    }

    @Override // V.o
    public final void o(float f, float f2, float f3, float f4, float f5, float f6, C0099f c0099f) {
        this.f1748a.drawRoundRect(f, f2, f3, f4, f5, f6, c0099f.f1753a);
    }

    @Override // V.o
    public final void p(float f, float f2) {
        this.f1748a.translate(f, f2);
    }

    @Override // V.o
    public final void q(float f, float f2, float f3, float f4, C0099f c0099f) {
        this.f1748a.drawRect(f, f2, f3, f4, c0099f.f1753a);
    }
}
