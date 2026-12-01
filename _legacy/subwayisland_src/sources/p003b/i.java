package p003b;

import H0.a;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes.dex */
public final class i implements ViewTreeObserver.OnDrawListener, Runnable, Executor {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f2289d = SystemClock.uptimeMillis() + ((long) 10000);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Runnable f2290e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l f2291g;

    public i(l lVar) {
        this.f2291g = lVar;
    }

    public final void a(View view) {
        if (this.f) {
            return;
        }
        this.f = true;
        view.getViewTreeObserver().addOnDrawListener(this);
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        w1.i.e(runnable, "runnable");
        this.f2290e = runnable;
        View decorView = this.f2291g.getWindow().getDecorView();
        w1.i.d(decorView, "window.decorView");
        if (!this.f) {
            decorView.postOnAnimation(new a(5, this));
        } else if (w1.i.a(Looper.myLooper(), Looper.getMainLooper())) {
            decorView.invalidate();
        } else {
            decorView.postInvalidate();
        }
    }

    @Override // android.view.ViewTreeObserver.OnDrawListener
    public final void onDraw() {
        boolean z2;
        Runnable runnable = this.f2290e;
        if (runnable == null) {
            if (SystemClock.uptimeMillis() > this.f2289d) {
                this.f = false;
                this.f2291g.getWindow().getDecorView().post(this);
                return;
            }
            return;
        }
        runnable.run();
        this.f2290e = null;
        m mVar = (m) this.f2291g.f2307j.getValue();
        synchronized (mVar.f2319a) {
            z2 = mVar.f2320b;
        }
        if (z2) {
            this.f = false;
            this.f2291g.getWindow().getDecorView().post(this);
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f2291g.getWindow().getDecorView().getViewTreeObserver().removeOnDrawListener(this);
    }
}
