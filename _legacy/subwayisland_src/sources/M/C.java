package M;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class C implements ListIterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1367d = 1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object f1368e;
    public final /* synthetic */ Object f;

    public C(E1.d dVar, int i2) {
        this.f = dVar;
        List list = (List) dVar.f751e;
        if (i2 >= 0 && i2 <= dVar.size()) {
            this.f1368e = list.listIterator(dVar.size() - i2);
            return;
        }
        throw new IndexOutOfBoundsException("Position index " + i2 + " must be in range [" + new B1.d(0, dVar.size(), 1) + "].");
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f1367d) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1367d) {
            case 0:
                return ((w1.r) this.f1368e).f5163d < ((D) this.f).f1371g - 1;
            default:
                return ((ListIterator) this.f1368e).hasPrevious();
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f1367d) {
            case 0:
                return ((w1.r) this.f1368e).f5163d >= 0;
            default:
                return ((ListIterator) this.f1368e).hasNext();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f1367d) {
            case 0:
                w1.r rVar = (w1.r) this.f1368e;
                int i2 = rVar.f5163d + 1;
                D d2 = (D) this.f;
                u.a(i2, d2.f1371g);
                rVar.f5163d = i2;
                return d2.get(i2);
            default:
                return ((ListIterator) this.f1368e).previous();
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f1367d) {
            case 0:
                return ((w1.r) this.f1368e).f5163d + 1;
            default:
                return p028k1.m.X((E1.d) this.f) - ((ListIterator) this.f1368e).previousIndex();
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f1367d) {
            case 0:
                w1.r rVar = (w1.r) this.f1368e;
                int i2 = rVar.f5163d;
                D d2 = (D) this.f;
                u.a(i2, d2.f1371g);
                rVar.f5163d = i2 - 1;
                return d2.get(i2);
            default:
                return ((ListIterator) this.f1368e).next();
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f1367d) {
            case 0:
                return ((w1.r) this.f1368e).f5163d;
            default:
                return p028k1.m.X((E1.d) this.f) - ((ListIterator) this.f1368e).nextIndex();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f1367d) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f1367d) {
            case 0:
                throw new IllegalStateException("Cannot modify a state list through an iterator");
            default:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
        }
    }

    public C(w1.r rVar, D d2) {
        this.f1368e = rVar;
        this.f = d2;
    }
}
