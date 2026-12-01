package V0;

import C.AbstractC0026n;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Handler;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes.dex */
public final class q implements g {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Context f1822d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final P0.b f1823e;
    public final A0.n f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f1824g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Handler f1825h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public ThreadPoolExecutor f1826i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public ThreadPoolExecutor f1827j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public p000a.a f1828k;

    public q(Context context, P0.b bVar) {
        A0.n nVar = r.f1829d;
        this.f1824g = new Object();
        p000a.a.j(context, "Context cannot be null");
        this.f1822d = context.getApplicationContext();
        this.f1823e = bVar;
        this.f = nVar;
    }

    public final void a() {
        synchronized (this.f1824g) {
            try {
                this.f1828k = null;
                Handler handler = this.f1825h;
                if (handler != null) {
                    handler.removeCallbacks(null);
                }
                this.f1825h = null;
                ThreadPoolExecutor threadPoolExecutor = this.f1827j;
                if (threadPoolExecutor != null) {
                    threadPoolExecutor.shutdown();
                }
                this.f1826i = null;
                this.f1827j = null;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // V0.g
    public final void b(p000a.a aVar) {
        synchronized (this.f1824g) {
            this.f1828k = aVar;
        }
        synchronized (this.f1824g) {
            try {
                if (this.f1828k == null) {
                    return;
                }
                if (this.f1826i == null) {
                    ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new a("emojiCompat"));
                    threadPoolExecutor.allowCoreThreadTimeOut(true);
                    this.f1827j = threadPoolExecutor;
                    this.f1826i = threadPoolExecutor;
                }
                this.f1826i.execute(new H0.a(3, this));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final P0.c c() {
        try {
            A0.n nVar = this.f;
            Context context = this.f1822d;
            P0.b bVar = this.f1823e;
            nVar.getClass();
            H.m mVarA = P0.a.a(context, bVar);
            int i2 = mVarA.f902a;
            if (i2 != 0) {
                throw new RuntimeException(AbstractC0026n.f("fetchFonts failed (", i2, ")"));
            }
            P0.c[] cVarArr = (P0.c[]) mVarA.f903b;
            if (cVarArr == null || cVarArr.length == 0) {
                throw new RuntimeException("fetchFonts failed (empty result)");
            }
            return cVarArr[0];
        } catch (PackageManager.NameNotFoundException e2) {
            throw new RuntimeException("provider not found", e2);
        }
    }
}
