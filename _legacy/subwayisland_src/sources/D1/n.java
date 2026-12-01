package D1;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class n implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f699d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f700e;

    public n(f fVar) {
        this.f700e = fVar;
        this.f699d = ((g) fVar.f691b).iterator();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f699d.hasNext();
    }

    @Override // java.util.Iterator
    public final Object next() {
        return ((v1.c) this.f700e.f692c).j(this.f699d.next());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
