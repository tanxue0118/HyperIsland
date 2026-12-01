package p027k0;

import android.view.MotionEvent;

/* JADX INFO: renamed from: k0.w0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0235w0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final C0235w0 f3683a = new C0235w0();

    public final boolean a(MotionEvent motionEvent, int i2) {
        float rawX = motionEvent.getRawX(i2);
        if (!Float.isInfinite(rawX) && !Float.isNaN(rawX)) {
            float rawY = motionEvent.getRawY(i2);
            if (!Float.isInfinite(rawY) && !Float.isNaN(rawY)) {
                return true;
            }
        }
        return false;
    }
}
