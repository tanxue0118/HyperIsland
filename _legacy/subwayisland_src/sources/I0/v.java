package I0;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class v implements Runnable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1082d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ v1.a f1083e;

    public /* synthetic */ v(v1.a aVar, int i2) {
        this.f1082d = i2;
        this.f1083e = aVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.f1082d) {
            case 0:
                this.f1083e.d();
                break;
            default:
                this.f1083e.d();
                break;
        }
    }
}
