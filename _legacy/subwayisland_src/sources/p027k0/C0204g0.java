package p027k0;

import V.AbstractC0106m;
import android.graphics.Matrix;
import android.view.View;
import android.view.ViewParent;

/* JADX INFO: renamed from: k0.g0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0204g0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Matrix f3519a = new Matrix();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f3520b = new int[2];

    public void a(View view, float[] fArr) {
        Matrix matrix = this.f3519a;
        matrix.reset();
        view.transformMatrixToGlobal(matrix);
        ViewParent parent = view.getParent();
        while (parent instanceof View) {
            view = parent;
            parent = view.getParent();
        }
        int[] iArr = this.f3520b;
        view.getLocationOnScreen(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        view.getLocationInWindow(iArr);
        matrix.postTranslate(iArr[0] - i2, iArr[1] - i3);
        AbstractC0106m.u(fArr, matrix);
    }
}
