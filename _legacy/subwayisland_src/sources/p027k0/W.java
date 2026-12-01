package p027k0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import p037o0.b;

/* JADX INFO: loaded from: classes.dex */
public final class W implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b f3442d;

    public W(b bVar) {
        this.f3442d = bVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        b bVar = this.f3442d;
        synchronized (bVar) {
            bVar.f4157a.a();
        }
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        b bVar = this.f3442d;
        synchronized (bVar) {
            bVar.f4157a.a();
        }
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        b bVar = this.f3442d;
        synchronized (bVar) {
            bVar.f4157a.a();
        }
    }
}
