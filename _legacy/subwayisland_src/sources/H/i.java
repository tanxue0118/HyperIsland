package H;

import java.util.AbstractCollection;
import java.util.Collection;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class i extends AbstractCollection implements Collection, x1.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final K.c f898d;

    public i(K.c cVar) {
        this.f898d = cVar;
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean add(Object obj) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final void clear() {
        this.f898d.clear();
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f898d.containsValue(obj);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        o[] oVarArr = new o[8];
        for (int i2 = 0; i2 < 8; i2++) {
            oVarArr[i2] = new p(2);
        }
        return new h(this.f898d, oVarArr);
    }

    @Override // java.util.AbstractCollection, java.util.Collection
    public final int size() {
        K.c cVar = this.f898d;
        cVar.getClass();
        return cVar.f1292h;
    }
}
