package p027k0;

import android.os.Handler;
import android.os.Looper;
import android.view.Choreographer;
import java.util.Random;
import p033n.AbstractC0274s;

/* JADX INFO: renamed from: k0.a0, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0192a0 extends ThreadLocal {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3481a;

    public /* synthetic */ C0192a0(int i2) {
        this.f3481a = i2;
    }

    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        switch (this.f3481a) {
            case 0:
                Choreographer choreographer = Choreographer.getInstance();
                Looper looperMyLooper = Looper.myLooper();
                if (looperMyLooper == null) {
                    throw new IllegalStateException("no Looper on this thread");
                }
                C0196c0 c0196c0 = new C0196c0(choreographer, Handler.createAsync(looperMyLooper));
                return AbstractC0274s.k(c0196c0, c0196c0.f3501o);
            default:
                return new Random();
        }
    }
}
