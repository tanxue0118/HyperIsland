package V0;

import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: loaded from: classes.dex */
public final class k extends p000a.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p000a.a f1811a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ThreadPoolExecutor f1812b;

    public k(p000a.a aVar, ThreadPoolExecutor threadPoolExecutor) {
        this.f1811a = aVar;
        this.f1812b = threadPoolExecutor;
    }

    @Override // p000a.a
    public final void E(Throwable th) {
        ThreadPoolExecutor threadPoolExecutor = this.f1812b;
        try {
            this.f1811a.E(th);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }

    @Override // p000a.a
    public final void F(P0.b bVar) {
        ThreadPoolExecutor threadPoolExecutor = this.f1812b;
        try {
            this.f1811a.F(bVar);
        } finally {
            threadPoolExecutor.shutdown();
        }
    }
}
