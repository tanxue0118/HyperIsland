package V;

import android.graphics.Paint;
import android.graphics.Shader;

/* JADX INFO: renamed from: V.f, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0099f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Paint f1753a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f1754b = 3;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Shader f1755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public C0103j f1756d;

    public C0099f(Paint paint) {
        this.f1753a = paint;
    }

    public final int a() {
        Paint.Cap strokeCap = this.f1753a.getStrokeCap();
        int i2 = strokeCap == null ? -1 : AbstractC0100g.f1757a[strokeCap.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 2;
        }
        return 1;
    }

    public final int b() {
        Paint.Join strokeJoin = this.f1753a.getStrokeJoin();
        int i2 = strokeJoin == null ? -1 : AbstractC0100g.f1758b[strokeJoin.ordinal()];
        if (i2 == 1) {
            return 0;
        }
        if (i2 != 2) {
            return i2 != 3 ? 0 : 1;
        }
        return 2;
    }

    public final void c(float f) {
        this.f1753a.setAlpha((int) Math.rint(f * 255.0f));
    }

    public final void d(int i2) {
        if (AbstractC0106m.l(this.f1754b, i2)) {
            return;
        }
        this.f1754b = i2;
        N.f1746a.a(this.f1753a, i2);
    }

    public final void e(long j2) {
        this.f1753a.setColor(AbstractC0106m.z(j2));
    }

    public final void f(C0103j c0103j) {
        this.f1756d = c0103j;
        this.f1753a.setColorFilter(c0103j != null ? c0103j.f1762a : null);
    }

    public final void g(Shader shader) {
        this.f1755c = shader;
        this.f1753a.setShader(shader);
    }

    public final void h(int i2) {
        Paint.Cap cap;
        if (AbstractC0106m.n(i2, 2)) {
            cap = Paint.Cap.SQUARE;
        } else if (AbstractC0106m.n(i2, 1)) {
            cap = Paint.Cap.ROUND;
        } else {
            cap = AbstractC0106m.n(i2, 0) ? Paint.Cap.BUTT : Paint.Cap.BUTT;
        }
        this.f1753a.setStrokeCap(cap);
    }

    public final void i(int i2) {
        Paint.Join join;
        if (AbstractC0106m.o(i2, 0)) {
            join = Paint.Join.MITER;
        } else if (AbstractC0106m.o(i2, 2)) {
            join = Paint.Join.BEVEL;
        } else {
            join = AbstractC0106m.o(i2, 1) ? Paint.Join.ROUND : Paint.Join.MITER;
        }
        this.f1753a.setStrokeJoin(join);
    }

    public final void j(int i2) {
        this.f1753a.setStyle(i2 == 1 ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
