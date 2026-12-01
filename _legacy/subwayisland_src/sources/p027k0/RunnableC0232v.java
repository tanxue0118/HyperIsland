package p027k0;

import android.view.MotionEvent;

/* JADX INFO: renamed from: k0.v, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class RunnableC0232v implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0234w f3609d;

    public RunnableC0232v(C0234w c0234w) {
        this.f3609d = c0234w;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0234w c0234w = this.f3609d;
        c0234w.removeCallbacks(this);
        MotionEvent motionEvent = c0234w.f3662p0;
        if (motionEvent != null) {
            boolean z2 = motionEvent.getToolType(0) == 3;
            int actionMasked = motionEvent.getActionMasked();
            if (z2) {
                if (actionMasked == 10 || actionMasked == 1) {
                    return;
                }
            } else if (actionMasked == 1) {
                return;
            }
            int i2 = 7;
            if (actionMasked != 7 && actionMasked != 9) {
                i2 = 2;
            }
            C0234w c0234w2 = this.f3609d;
            c0234w2.F(motionEvent, i2, c0234w2.f3664q0, false);
        }
    }
}
