package p028k1;

import C.AbstractC0026n;
import java.util.ListIterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c extends b implements ListIterator {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ e f3703g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(e eVar, int i2) {
        super(eVar);
        this.f3703g = eVar;
        int iA = eVar.a();
        if (i2 < 0 || i2 > iA) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", iA));
        }
        this.f3702e = i2;
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f3702e > 0;
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f3702e;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f3702e - 1;
        this.f3702e = i2;
        return this.f3703g.get(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f3702e - 1;
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
