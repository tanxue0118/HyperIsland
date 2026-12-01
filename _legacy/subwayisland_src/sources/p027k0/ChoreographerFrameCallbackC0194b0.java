package p027k0;

import android.view.Choreographer;
import java.util.ArrayList;

/* JADX INFO: renamed from: k0.b0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class ChoreographerFrameCallbackC0194b0 implements Choreographer.FrameCallback, Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ C0196c0 f3485d;

    public ChoreographerFrameCallbackC0194b0(C0196c0 c0196c0) {
        this.f3485d = c0196c0;
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j2) {
        this.f3485d.f3493g.removeCallbacks(this);
        C0196c0.h(this.f3485d);
        C0196c0 c0196c0 = this.f3485d;
        synchronized (c0196c0.f3494h) {
            if (c0196c0.f3499m) {
                c0196c0.f3499m = false;
                ArrayList arrayList = c0196c0.f3496j;
                c0196c0.f3496j = c0196c0.f3497k;
                c0196c0.f3497k = arrayList;
                int size = arrayList.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((Choreographer.FrameCallback) arrayList.get(i2)).doFrame(j2);
                }
                arrayList.clear();
            }
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        C0196c0.h(this.f3485d);
        C0196c0 c0196c0 = this.f3485d;
        synchronized (c0196c0.f3494h) {
            if (c0196c0.f3496j.isEmpty()) {
                c0196c0.f.removeFrameCallback(this);
                c0196c0.f3499m = false;
            }
        }
    }
}
