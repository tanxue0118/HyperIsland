package V;

import android.graphics.Canvas;

/* JADX INFO: loaded from: classes.dex */
public final class p {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final p f1769a = new p();

    public final void a(Canvas canvas, boolean z2) {
        if (z2) {
            canvas.enableZ();
        } else {
            canvas.disableZ();
        }
    }
}
