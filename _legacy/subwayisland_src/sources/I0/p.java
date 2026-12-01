package I0;

import android.window.OnBackInvokedCallback;

/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class p implements OnBackInvokedCallback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1075a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ v1.a f1076b;

    public /* synthetic */ p(v1.a aVar, int i2) {
        this.f1075a = i2;
        this.f1076b = aVar;
    }

    public final void onBackInvoked() {
        int i2 = this.f1075a;
        v1.a aVar = this.f1076b;
        switch (i2) {
            case 0:
                if (aVar != null) {
                    aVar.d();
                }
                break;
            default:
                w1.i.e(aVar, "$onBackInvoked");
                aVar.d();
                break;
        }
    }
}
