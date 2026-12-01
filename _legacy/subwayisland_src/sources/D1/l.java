package D1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class l implements Iterable, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ E1.c f697d;

    public l(E1.c cVar) {
        this.f697d = cVar;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new E1.b(this.f697d);
    }
}
