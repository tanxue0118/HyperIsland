package G;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class d extends a {
    public final /* synthetic */ int f = 1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f859g;

    public d(Object[] objArr, int i2, int i3) {
        super(i2, i3);
        this.f859g = objArr;
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f) {
            case 0:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.f856d;
                this.f856d = i2 + 1;
                return ((Object[]) this.f859g)[i2];
            default:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                this.f856d++;
                return this.f859g;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f) {
            case 0:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                int i2 = this.f856d - 1;
                this.f856d = i2;
                return ((Object[]) this.f859g)[i2];
            default:
                if (!hasPrevious()) {
                    throw new NoSuchElementException();
                }
                this.f856d--;
                return this.f859g;
        }
    }

    public d(int i2, Object obj) {
        super(i2, 1);
        this.f859g = obj;
    }
}
