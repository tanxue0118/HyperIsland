package V;

import android.graphics.Path;
import android.graphics.RectF;

/* JADX INFO: renamed from: V.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0101h implements D {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Path f1759a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public RectF f1760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public float[] f1761c;

    public C0101h(Path path) {
        this.f1759a = path;
    }

    public final U.d c() {
        if (this.f1760b == null) {
            this.f1760b = new RectF();
        }
        RectF rectF = this.f1760b;
        w1.i.b(rectF);
        this.f1759a.computeBounds(rectF, true);
        return new U.d(rectF.left, rectF.top, rectF.right, rectF.bottom);
    }

    public final boolean d(D d2, D d3, int i2) {
        Path.Op op;
        if (i2 == 0) {
            op = Path.Op.DIFFERENCE;
        } else if (i2 == 1) {
            op = Path.Op.INTERSECT;
        } else if (i2 == 4) {
            op = Path.Op.REVERSE_DIFFERENCE;
        } else {
            op = i2 == 2 ? Path.Op.UNION : Path.Op.XOR;
        }
        if (!(d2 instanceof C0101h)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        Path path = ((C0101h) d2).f1759a;
        if (d3 instanceof C0101h) {
            return this.f1759a.op(path, ((C0101h) d3).f1759a, op);
        }
        throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
    }

    public final void e() {
        this.f1759a.reset();
    }
}
