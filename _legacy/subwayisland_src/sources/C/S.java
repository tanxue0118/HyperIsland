package C;

import java.util.ConcurrentModificationException;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class S implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f402d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final M0 f403e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f405h;

    public S(M0 m2, int i2, int i3) {
        this.f403e = m2;
        this.f = i3;
        this.f404g = i2;
        this.f405h = m2.f366j;
        if (m2.f365i) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f402d) {
            case 0:
                return this.f404g < this.f;
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f402d) {
            case 0:
                M0 m2 = this.f403e;
                int i2 = m2.f366j;
                int i3 = this.f405h;
                if (i2 != i3) {
                    throw new ConcurrentModificationException();
                }
                int i4 = this.f404g;
                this.f404g = C0006d.h(m2.f361d, i4) + i4;
                return new N0(m2, i4, i3);
            default:
                throw null;
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f402d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public S(M0 m2, int i2, T t2, C0006d c0006d) {
        this.f403e = m2;
        this.f = i2;
        this.f404g = m2.f366j;
    }
}
