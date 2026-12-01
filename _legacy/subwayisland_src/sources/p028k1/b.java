package p028k1;

import java.util.Iterator;
import java.util.NoSuchElementException;
import w1.i;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public class b implements Iterator, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f3701d = 0;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f3702e;
    public final Object f;

    public b(Object[] objArr) {
        i.e(objArr, "array");
        this.f = objArr;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f3701d) {
            case 0:
                return this.f3702e < ((e) this.f).a();
            default:
                return this.f3702e < ((Object[]) this.f).length;
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f3701d) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.f3702e;
                this.f3702e = i2 + 1;
                return ((e) this.f).get(i2);
            default:
                try {
                    Object[] objArr = (Object[]) this.f;
                    int i3 = this.f3702e;
                    this.f3702e = i3 + 1;
                    return objArr[i3];
                } catch (ArrayIndexOutOfBoundsException e2) {
                    this.f3702e--;
                    throw new NoSuchElementException(e2.getMessage());
                }
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f3701d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public b(e eVar) {
        this.f = eVar;
    }
}
