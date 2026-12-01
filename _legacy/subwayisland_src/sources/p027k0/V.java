package p027k0;

import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import p037o0.a;

/* JADX INFO: loaded from: classes.dex */
public final class V implements ComponentCallbacks2 {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Configuration f3438d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f3439e;

    public V(Configuration configuration, a aVar) {
        this.f3438d = configuration;
        this.f3439e = aVar;
    }

    @Override // android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration configuration) {
        Configuration configuration2 = this.f3438d;
        configuration2.updateFrom(configuration);
        Iterator it = this.f3439e.f4156a.entrySet().iterator();
        while (it.hasNext()) {
            if (((WeakReference) ((Map.Entry) it.next()).getValue()).get() != null) {
                throw new ClassCastException();
            }
            it.remove();
        }
        configuration2.setTo(configuration);
    }

    @Override // android.content.ComponentCallbacks
    public final void onLowMemory() {
        this.f3439e.f4156a.clear();
    }

    @Override // android.content.ComponentCallbacks2
    public final void onTrimMemory(int i2) {
        this.f3439e.f4156a.clear();
    }
}
