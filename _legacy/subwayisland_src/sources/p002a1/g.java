package p002a1;

import android.content.Context;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p016g1.AbstractC0135i;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class g implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f2031d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f2032e;

    public /* synthetic */ g(Context context, int i2) {
        this.f2031d = i2;
        this.f2032e = context;
    }

    @Override // java.lang.Runnable
    public final void run() throws Throwable {
        switch (this.f2031d) {
            case 0:
                new ThreadPoolExecutor(0, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue()).execute(new g(this.f2032e, 1));
                break;
            case 1:
                f.s(this.f2032e, new d(), f.f2022a, false);
                break;
            default:
                if (System.currentTimeMillis() - AbstractC0135i.f2631d >= 150000) {
                    AbstractC0135i.a("stale", this.f2032e.getApplicationContext());
                }
                break;
        }
    }
}
