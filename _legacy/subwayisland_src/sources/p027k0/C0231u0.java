package p027k0;

import V.AbstractC0106m;
import android.graphics.Matrix;
import v1.e;
import w1.j;

/* JADX INFO: renamed from: k0.u0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0231u0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final j f3602a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Matrix f3603b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Matrix f3604c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public float[] f3605d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public float[] f3606e;
    public boolean f = true;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public boolean f3607g = true;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3608h = true;

    /* JADX WARN: Multi-variable type inference failed */
    public C0231u0(e eVar) {
        this.f3602a = (j) eVar;
    }

    public final float[] a(Object obj) {
        float[] fArrK = this.f3606e;
        if (fArrK == null) {
            fArrK = AbstractC0106m.k();
            this.f3606e = fArrK;
        }
        if (this.f3607g) {
            this.f3608h = P.k(b(obj), fArrK);
            this.f3607g = false;
        }
        if (this.f3608h) {
            return fArrK;
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [v1.e, w1.j] */
    public final float[] b(Object obj) {
        float[] fArrK = this.f3605d;
        if (fArrK == null) {
            fArrK = AbstractC0106m.k();
            this.f3605d = fArrK;
        }
        if (!this.f) {
            return fArrK;
        }
        Matrix matrix = this.f3603b;
        if (matrix == null) {
            matrix = new Matrix();
            this.f3603b = matrix;
        }
        this.f3602a.g(obj, matrix);
        Matrix matrix2 = this.f3604c;
        if (matrix2 == null || !matrix.equals(matrix2)) {
            AbstractC0106m.u(fArrK, matrix);
            this.f3603b = matrix2;
            this.f3604c = matrix;
        }
        this.f = false;
        return fArrK;
    }

    public final void c() {
        this.f = true;
        this.f3607g = true;
    }
}
