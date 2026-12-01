package p027k0;

import C.N;
import android.content.ComponentCallbacks2;
import android.content.Context;

/* JADX INFO: loaded from: classes.dex */
public final class U implements N {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f3434a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f3435b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ComponentCallbacks2 f3436c;

    public /* synthetic */ U(Context context, ComponentCallbacks2 componentCallbacks2, int i2) {
        this.f3434a = i2;
        this.f3435b = context;
        this.f3436c = componentCallbacks2;
    }

    @Override // C.N
    public final void a() {
        switch (this.f3434a) {
            case 0:
                this.f3435b.getApplicationContext().unregisterComponentCallbacks((V) this.f3436c);
                break;
            default:
                this.f3435b.getApplicationContext().unregisterComponentCallbacks((W) this.f3436c);
                break;
        }
    }
}
