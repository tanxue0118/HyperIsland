package p024j0;

import M.y;
import O.n;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import w1.h;
import w1.i;
import x1.a;

/* JADX INFO: renamed from: j0.m, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0178m implements List, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f3211d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3212e;
    public final /* synthetic */ C0179n f;

    public C0178m(C0179n c0179n, int i2, int i3) {
        this.f = c0179n;
        this.f3211d = i2;
        this.f3212e = i3;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i2, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return (obj instanceof n) && indexOf((n) obj) != -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains((n) it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Object obj = this.f.f3216d[i2 + this.f3211d];
        i.c(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (n) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof n)) {
            return -1;
        }
        n nVar = (n) obj;
        int i2 = this.f3211d;
        int i3 = this.f3212e;
        if (i2 > i3) {
            return -1;
        }
        int i4 = i2;
        while (!i.a(this.f.f3216d[i4], nVar)) {
            if (i4 == i3) {
                return -1;
            }
            i4++;
        }
        return i4 - i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return size() == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        int i2 = this.f3211d;
        return new y(this.f, i2, i2, this.f3212e);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof n)) {
            return -1;
        }
        n nVar = (n) obj;
        int i2 = this.f3212e;
        int i3 = this.f3211d;
        if (i3 > i2) {
            return -1;
        }
        while (!i.a(this.f.f3216d[i2], nVar)) {
            if (i2 == i3) {
                return -1;
            }
            i2--;
        }
        return i2 - i3;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        int i2 = this.f3211d;
        return new y(this.f, i2, i2, this.f3212e);
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i2) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final void replaceAll(UnaryOperator unaryOperator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i2, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f3212e - this.f3211d;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        int i4 = this.f3211d;
        return new C0178m(this.f, i2 + i4, i4 + i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return h.a(this);
    }

    @Override // java.util.List, java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        int i3 = this.f3211d;
        int i4 = this.f3212e;
        return new y(this.f, i2 + i3, i3, i4);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return h.b(this, objArr);
    }
}
