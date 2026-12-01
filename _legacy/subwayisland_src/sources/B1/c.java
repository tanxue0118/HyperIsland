package B1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f263d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f264e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f265g;

    public c(int i2, int i3, int i4) {
        this.f263d = i4;
        this.f264e = i3;
        boolean z2 = false;
        if (i4 <= 0 ? i2 >= i3 : i2 <= i3) {
            z2 = true;
        }
        this.f = z2;
        this.f265g = z2 ? i2 : i3;
    }

    public final int a() {
        int i2 = this.f265g;
        if (i2 != this.f264e) {
            this.f265g = this.f263d + i2;
        } else {
            if (!this.f) {
                throw new NoSuchElementException();
            }
            this.f = false;
        }
        return i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        return Integer.valueOf(a());
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
