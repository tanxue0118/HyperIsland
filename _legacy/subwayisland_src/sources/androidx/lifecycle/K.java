package androidx.lifecycle;

import java.util.Iterator;
import java.util.LinkedHashMap;

/* JADX INFO: loaded from: classes.dex */
public final class K {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final Z0.a f2233a = new Z0.a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final LinkedHashMap f2234b = new LinkedHashMap();

    public final void a() {
        Z0.a aVar = this.f2233a;
        if (aVar == null || aVar.f2000d) {
            return;
        }
        aVar.f2000d = true;
        synchronized (aVar.f1997a) {
            try {
                Iterator it = aVar.f1998b.values().iterator();
                while (it.hasNext()) {
                    Z0.a.a((AutoCloseable) it.next());
                }
                Iterator it2 = aVar.f1999c.iterator();
                while (it2.hasNext()) {
                    Z0.a.a((AutoCloseable) it2.next());
                }
                aVar.f1999c.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
