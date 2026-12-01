package l1;

import C.AbstractC0026n;
import M.y;
import java.io.Serializable;
import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import p028k1.g;
import p028k1.k;
import p028k1.w;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a extends g implements RandomAccess, Serializable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f3725d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f3726e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final a f3727g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final b f3728h;

    public a(Object[] objArr, int i2, int i3, a aVar, b bVar) {
        i.e(objArr, "backing");
        i.e(bVar, "root");
        this.f3725d = objArr;
        this.f3726e = i2;
        this.f = i3;
        this.f3727g = aVar;
        this.f3728h = bVar;
        ((AbstractList) this).modCount = ((AbstractList) bVar).modCount;
    }

    @Override // p028k1.g
    public final int a() {
        f();
        return this.f;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        g();
        f();
        e(this.f3726e + this.f, obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        i.e(collection, "elements");
        g();
        f();
        int size = collection.size();
        d(this.f3726e + this.f, collection, size);
        return size > 0;
    }

    @Override // p028k1.g
    public final Object b(int i2) {
        g();
        f();
        int i3 = this.f;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
        return h(this.f3726e + i2);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        g();
        f();
        i(this.f3726e, this.f);
    }

    public final void d(int i2, Collection collection, int i3) {
        ((AbstractList) this).modCount++;
        b bVar = this.f3728h;
        a aVar = this.f3727g;
        if (aVar != null) {
            aVar.d(i2, collection, i3);
        } else {
            b bVar2 = b.f3729g;
            bVar.d(i2, collection, i3);
        }
        this.f3725d = bVar.f3730d;
        this.f += i3;
    }

    public final void e(int i2, Object obj) {
        ((AbstractList) this).modCount++;
        b bVar = this.f3728h;
        a aVar = this.f3727g;
        if (aVar != null) {
            aVar.e(i2, obj);
        } else {
            b bVar2 = b.f3729g;
            bVar.e(i2, obj);
        }
        this.f3725d = bVar.f3730d;
        this.f++;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final boolean equals(Object obj) {
        f();
        if (obj != this) {
            if (obj instanceof List) {
                if (w.h(this.f3725d, this.f3726e, this.f, (List) obj)) {
                }
            }
            return false;
        }
        return true;
    }

    public final void f() {
        if (((AbstractList) this.f3728h).modCount != ((AbstractList) this).modCount) {
            throw new ConcurrentModificationException();
        }
    }

    public final void g() {
        if (this.f3728h.f) {
            throw new UnsupportedOperationException();
        }
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        f();
        int i3 = this.f;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
        return this.f3725d[this.f3726e + i2];
    }

    public final Object h(int i2) {
        Object objH;
        ((AbstractList) this).modCount++;
        a aVar = this.f3727g;
        if (aVar != null) {
            objH = aVar.h(i2);
        } else {
            b bVar = b.f3729g;
            objH = this.f3728h.h(i2);
        }
        this.f--;
        return objH;
    }

    @Override // java.util.AbstractList, java.util.Collection, java.util.List
    public final int hashCode() {
        f();
        Object[] objArr = this.f3725d;
        int i2 = this.f;
        int iHashCode = 1;
        for (int i3 = 0; i3 < i2; i3++) {
            Object obj = objArr[this.f3726e + i3];
            iHashCode = (iHashCode * 31) + (obj != null ? obj.hashCode() : 0);
        }
        return iHashCode;
    }

    public final void i(int i2, int i3) {
        if (i3 > 0) {
            ((AbstractList) this).modCount++;
        }
        a aVar = this.f3727g;
        if (aVar != null) {
            aVar.i(i2, i3);
        } else {
            b bVar = b.f3729g;
            this.f3728h.i(i2, i3);
        }
        this.f -= i3;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        f();
        for (int i2 = 0; i2 < this.f; i2++) {
            if (i.a(this.f3725d[this.f3726e + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        f();
        return this.f == 0;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final int j(int i2, int i3, Collection collection, boolean z2) {
        int iJ;
        a aVar = this.f3727g;
        if (aVar != null) {
            iJ = aVar.j(i2, i3, collection, z2);
        } else {
            b bVar = b.f3729g;
            iJ = this.f3728h.j(i2, i3, collection, z2);
        }
        if (iJ > 0) {
            ((AbstractList) this).modCount++;
        }
        this.f -= iJ;
        return iJ;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        f();
        for (int i2 = this.f - 1; i2 >= 0; i2--) {
            if (i.a(this.f3725d[this.f3726e + i2], obj)) {
                return i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        g();
        f();
        int iIndexOf = indexOf(obj);
        if (iIndexOf >= 0) {
            b(iIndexOf);
        }
        return iIndexOf >= 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        i.e(collection, "elements");
        g();
        f();
        return j(this.f3726e, this.f, collection, false) > 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        i.e(collection, "elements");
        g();
        f();
        return j(this.f3726e, this.f, collection, true) > 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        g();
        f();
        int i3 = this.f;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
        Object[] objArr = this.f3725d;
        int i4 = this.f3726e;
        Object obj2 = objArr[i4 + i2];
        objArr[i4 + i2] = obj;
        return obj2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final List subList(int i2, int i3) {
        w.p(i2, i3, this.f);
        return new a(this.f3725d, this.f3726e + i2, i3 - i2, this, this.f3728h);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        i.e(objArr, "array");
        f();
        int length = objArr.length;
        int i2 = this.f;
        int i3 = this.f3726e;
        if (length < i2) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(this.f3725d, i3, i2 + i3, objArr.getClass());
            i.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        k.b0(this.f3725d, objArr, 0, i3, i2 + i3);
        int i4 = this.f;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractCollection
    public final String toString() {
        f();
        return w.i(this.f3725d, this.f3726e, this.f, this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        f();
        int i3 = this.f;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
        return new y(this, i2);
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        g();
        f();
        int i3 = this.f;
        if (i2 >= 0 && i2 <= i3) {
            e(this.f3726e + i2, obj);
            return;
        }
        throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        i.e(collection, "elements");
        g();
        f();
        int i3 = this.f;
        if (i2 >= 0 && i2 <= i3) {
            int size = collection.size();
            d(this.f3726e + i2, collection, size);
            return size > 0;
        }
        throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        f();
        Object[] objArr = this.f3725d;
        int i2 = this.f;
        int i3 = this.f3726e;
        return k.e0(objArr, i3, i2 + i3);
    }
}
