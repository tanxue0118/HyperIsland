package H;

import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public abstract class o implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f909d = n.f904e.f908d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f910e;
    public int f;

    public final void a(Object[] objArr, int i2, int i3) {
        this.f909d = objArr;
        this.f910e = i2;
        this.f = i3;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f < this.f910e;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
