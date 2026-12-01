package D1;

import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: loaded from: classes.dex */
public final class a implements g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final AtomicReference f679a;

    public a(g gVar) {
        this.f679a = new AtomicReference(gVar);
    }

    @Override // D1.g
    public final Iterator iterator() {
        g gVar = (g) this.f679a.getAndSet(null);
        if (gVar != null) {
            return gVar.iterator();
        }
        throw new IllegalStateException("This sequence can be consumed only once.");
    }
}
