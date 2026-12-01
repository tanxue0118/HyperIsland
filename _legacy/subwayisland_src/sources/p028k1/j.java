package p028k1;

import C.AbstractC0026n;
import java.lang.reflect.Array;
import java.util.AbstractList;
import java.util.Collection;
import java.util.Iterator;
import java.util.NoSuchElementException;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class j extends g {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final Object[] f3708g = new Object[0];

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f3709d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f3710e = f3708g;
    public int f;

    @Override // p028k1.g
    public final int a() {
        return this.f;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        int length;
        int i3 = this.f;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
        if (i2 == i3) {
            addLast(obj);
            return;
        }
        if (i2 == 0) {
            addFirst(obj);
            return;
        }
        i();
        d(this.f + 1);
        int iH = h(this.f3709d + i2);
        int i4 = this.f;
        if (i2 < ((i4 + 1) >> 1)) {
            if (iH == 0) {
                Object[] objArr = this.f3710e;
                i.e(objArr, "<this>");
                iH = objArr.length;
            }
            int i5 = iH - 1;
            int i6 = this.f3709d;
            if (i6 == 0) {
                Object[] objArr2 = this.f3710e;
                i.e(objArr2, "<this>");
                length = objArr2.length - 1;
            } else {
                length = i6 - 1;
            }
            int i7 = this.f3709d;
            if (i5 >= i7) {
                Object[] objArr3 = this.f3710e;
                objArr3[length] = objArr3[i7];
                k.b0(objArr3, objArr3, i7, i7 + 1, i5 + 1);
            } else {
                Object[] objArr4 = this.f3710e;
                k.b0(objArr4, objArr4, i7 - 1, i7, objArr4.length);
                Object[] objArr5 = this.f3710e;
                objArr5[objArr5.length - 1] = objArr5[0];
                k.b0(objArr5, objArr5, 0, 1, i5 + 1);
            }
            this.f3710e[i5] = obj;
            this.f3709d = length;
        } else {
            int iH2 = h(i4 + this.f3709d);
            if (iH < iH2) {
                Object[] objArr6 = this.f3710e;
                k.b0(objArr6, objArr6, iH + 1, iH, iH2);
            } else {
                Object[] objArr7 = this.f3710e;
                k.b0(objArr7, objArr7, 1, 0, iH2);
                Object[] objArr8 = this.f3710e;
                objArr8[0] = objArr8[objArr8.length - 1];
                k.b0(objArr8, objArr8, iH + 1, iH, objArr8.length - 1);
            }
            this.f3710e[iH] = obj;
        }
        this.f++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        i.e(collection, "elements");
        int i3 = this.f;
        if (i2 < 0 || i2 > i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
        if (collection.isEmpty()) {
            return false;
        }
        if (i2 == this.f) {
            return addAll(collection);
        }
        i();
        d(collection.size() + this.f);
        int iH = h(this.f + this.f3709d);
        int iH2 = h(this.f3709d + i2);
        int size = collection.size();
        if (i2 < ((this.f + 1) >> 1)) {
            int i4 = this.f3709d;
            int length = i4 - size;
            if (iH2 < i4) {
                Object[] objArr = this.f3710e;
                k.b0(objArr, objArr, length, i4, objArr.length);
                if (size >= iH2) {
                    Object[] objArr2 = this.f3710e;
                    k.b0(objArr2, objArr2, objArr2.length - size, 0, iH2);
                } else {
                    Object[] objArr3 = this.f3710e;
                    k.b0(objArr3, objArr3, objArr3.length - size, 0, size);
                    Object[] objArr4 = this.f3710e;
                    k.b0(objArr4, objArr4, 0, size, iH2);
                }
            } else if (length >= 0) {
                Object[] objArr5 = this.f3710e;
                k.b0(objArr5, objArr5, length, i4, iH2);
            } else {
                Object[] objArr6 = this.f3710e;
                length += objArr6.length;
                int i5 = iH2 - i4;
                int length2 = objArr6.length - length;
                if (length2 >= i5) {
                    k.b0(objArr6, objArr6, length, i4, iH2);
                } else {
                    k.b0(objArr6, objArr6, length, i4, i4 + length2);
                    Object[] objArr7 = this.f3710e;
                    k.b0(objArr7, objArr7, 0, this.f3709d + length2, iH2);
                }
            }
            this.f3709d = length;
            c(f(iH2 - size), collection);
        } else {
            int i6 = iH2 + size;
            if (iH2 < iH) {
                int i7 = size + iH;
                Object[] objArr8 = this.f3710e;
                if (i7 <= objArr8.length) {
                    k.b0(objArr8, objArr8, i6, iH2, iH);
                } else if (i6 >= objArr8.length) {
                    k.b0(objArr8, objArr8, i6 - objArr8.length, iH2, iH);
                } else {
                    int length3 = iH - (i7 - objArr8.length);
                    k.b0(objArr8, objArr8, 0, length3, iH);
                    Object[] objArr9 = this.f3710e;
                    k.b0(objArr9, objArr9, i6, iH2, length3);
                }
            } else {
                Object[] objArr10 = this.f3710e;
                k.b0(objArr10, objArr10, size, 0, iH);
                Object[] objArr11 = this.f3710e;
                if (i6 >= objArr11.length) {
                    k.b0(objArr11, objArr11, i6 - objArr11.length, iH2, objArr11.length);
                } else {
                    k.b0(objArr11, objArr11, 0, objArr11.length - size, objArr11.length);
                    Object[] objArr12 = this.f3710e;
                    k.b0(objArr12, objArr12, i6, iH2, objArr12.length - size);
                }
            }
            c(iH2, collection);
        }
        return true;
    }

    public final void addFirst(Object obj) {
        i();
        d(this.f + 1);
        int length = this.f3709d;
        if (length == 0) {
            Object[] objArr = this.f3710e;
            i.e(objArr, "<this>");
            length = objArr.length;
        }
        int i2 = length - 1;
        this.f3709d = i2;
        this.f3710e[i2] = obj;
        this.f++;
    }

    public final void addLast(Object obj) {
        i();
        d(a() + 1);
        this.f3710e[h(a() + this.f3709d)] = obj;
        this.f = a() + 1;
    }

    @Override // p028k1.g
    public final Object b(int i2) {
        int i3 = this.f;
        if (i2 < 0 || i2 >= i3) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", i3));
        }
        if (i2 == m.X(this)) {
            return removeLast();
        }
        if (i2 == 0) {
            return removeFirst();
        }
        i();
        int iH = h(this.f3709d + i2);
        Object[] objArr = this.f3710e;
        Object obj = objArr[iH];
        if (i2 < (this.f >> 1)) {
            int i4 = this.f3709d;
            if (iH >= i4) {
                k.b0(objArr, objArr, i4 + 1, i4, iH);
            } else {
                k.b0(objArr, objArr, 1, 0, iH);
                Object[] objArr2 = this.f3710e;
                objArr2[0] = objArr2[objArr2.length - 1];
                int i5 = this.f3709d;
                k.b0(objArr2, objArr2, i5 + 1, i5, objArr2.length - 1);
            }
            Object[] objArr3 = this.f3710e;
            int i6 = this.f3709d;
            objArr3[i6] = null;
            this.f3709d = e(i6);
        } else {
            int iH2 = h(m.X(this) + this.f3709d);
            if (iH <= iH2) {
                Object[] objArr4 = this.f3710e;
                k.b0(objArr4, objArr4, iH, iH + 1, iH2 + 1);
            } else {
                Object[] objArr5 = this.f3710e;
                k.b0(objArr5, objArr5, iH, iH + 1, objArr5.length);
                Object[] objArr6 = this.f3710e;
                objArr6[objArr6.length - 1] = objArr6[0];
                k.b0(objArr6, objArr6, 0, 1, iH2 + 1);
            }
            this.f3710e[iH2] = null;
        }
        this.f--;
        return obj;
    }

    public final void c(int i2, Collection collection) {
        Iterator it = collection.iterator();
        int length = this.f3710e.length;
        while (i2 < length && it.hasNext()) {
            this.f3710e[i2] = it.next();
            i2++;
        }
        int i3 = this.f3709d;
        for (int i4 = 0; i4 < i3 && it.hasNext(); i4++) {
            this.f3710e[i4] = it.next();
        }
        this.f = collection.size() + a();
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        if (!isEmpty()) {
            i();
            g(this.f3709d, h(a() + this.f3709d));
        }
        this.f3709d = 0;
        this.f = 0;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final void d(int i2) {
        if (i2 < 0) {
            throw new IllegalStateException("Deque is too big.");
        }
        Object[] objArr = this.f3710e;
        if (i2 <= objArr.length) {
            return;
        }
        if (objArr == f3708g) {
            if (i2 < 10) {
                i2 = 10;
            }
            this.f3710e = new Object[i2];
            return;
        }
        int length = objArr.length;
        int i3 = length + (length >> 1);
        if (i3 - i2 < 0) {
            i3 = i2;
        }
        if (i3 - 2147483639 > 0) {
            i3 = i2 > 2147483639 ? Integer.MAX_VALUE : 2147483639;
        }
        Object[] objArr2 = new Object[i3];
        k.b0(objArr, objArr2, 0, this.f3709d, objArr.length);
        Object[] objArr3 = this.f3710e;
        int length2 = objArr3.length;
        int i4 = this.f3709d;
        k.b0(objArr3, objArr2, length2 - i4, 0, i4);
        this.f3709d = 0;
        this.f3710e = objArr2;
    }

    public final int e(int i2) {
        Object[] objArr = this.f3710e;
        i.e(objArr, "<this>");
        if (i2 == objArr.length - 1) {
            return 0;
        }
        return i2 + 1;
    }

    public final int f(int i2) {
        return i2 < 0 ? i2 + this.f3710e.length : i2;
    }

    public final void g(int i2, int i3) {
        if (i2 < i3) {
            k.f0(this.f3710e, i2, i3);
            return;
        }
        Object[] objArr = this.f3710e;
        k.f0(objArr, i2, objArr.length);
        k.f0(this.f3710e, 0, i3);
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        int iA = a();
        if (i2 < 0 || i2 >= iA) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", iA));
        }
        return this.f3710e[h(this.f3709d + i2)];
    }

    public final int h(int i2) {
        Object[] objArr = this.f3710e;
        return i2 >= objArr.length ? i2 - objArr.length : i2;
    }

    public final void i() {
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int indexOf(Object obj) {
        int i2;
        int iH = h(a() + this.f3709d);
        int length = this.f3709d;
        if (length < iH) {
            while (length < iH) {
                if (i.a(obj, this.f3710e[length])) {
                    i2 = this.f3709d;
                } else {
                    length++;
                }
            }
            return -1;
        }
        if (length < iH) {
            return -1;
        }
        int length2 = this.f3710e.length;
        while (length < length2) {
            if (i.a(obj, this.f3710e[length])) {
                i2 = this.f3709d;
            } else {
                length++;
            }
        }
        for (int i3 = 0; i3 < iH; i3++) {
            if (i.a(obj, this.f3710e[i3])) {
                length = i3 + this.f3710e.length;
                i2 = this.f3709d;
            }
        }
        return -1;
        return length - i2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean isEmpty() {
        return a() == 0;
    }

    @Override // java.util.AbstractList, java.util.List
    public final int lastIndexOf(Object obj) {
        int length;
        int i2;
        int iH = h(this.f + this.f3709d);
        int i3 = this.f3709d;
        if (i3 < iH) {
            length = iH - 1;
            if (i3 <= length) {
                while (!i.a(obj, this.f3710e[length])) {
                    if (length != i3) {
                        length--;
                    }
                }
                i2 = this.f3709d;
                return length - i2;
            }
            return -1;
        }
        if (i3 > iH) {
            for (int i4 = iH - 1; -1 < i4; i4--) {
                if (i.a(obj, this.f3710e[i4])) {
                    length = i4 + this.f3710e.length;
                    i2 = this.f3709d;
                    return length - i2;
                }
            }
            Object[] objArr = this.f3710e;
            i.e(objArr, "<this>");
            length = objArr.length - 1;
            int i5 = this.f3709d;
            if (i5 <= length) {
                while (!i.a(obj, this.f3710e[length])) {
                    if (length != i5) {
                        length--;
                    }
                }
                i2 = this.f3709d;
                return length - i2;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf == -1) {
            return false;
        }
        b(iIndexOf);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        int iH;
        i.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f3710e.length != 0) {
            int iH2 = h(this.f + this.f3709d);
            int i2 = this.f3709d;
            if (i2 < iH2) {
                iH = i2;
                while (i2 < iH2) {
                    Object obj = this.f3710e[i2];
                    if (collection.contains(obj)) {
                        z2 = true;
                    } else {
                        this.f3710e[iH] = obj;
                        iH++;
                    }
                    i2++;
                }
                k.f0(this.f3710e, iH, iH2);
            } else {
                int length = this.f3710e.length;
                boolean z3 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr = this.f3710e;
                    Object obj2 = objArr[i2];
                    objArr[i2] = null;
                    if (collection.contains(obj2)) {
                        z3 = true;
                    } else {
                        this.f3710e[i3] = obj2;
                        i3++;
                    }
                    i2++;
                }
                iH = h(i3);
                for (int i4 = 0; i4 < iH2; i4++) {
                    Object[] objArr2 = this.f3710e;
                    Object obj3 = objArr2[i4];
                    objArr2[i4] = null;
                    if (collection.contains(obj3)) {
                        z3 = true;
                    } else {
                        this.f3710e[iH] = obj3;
                        iH = e(iH);
                    }
                }
                z2 = z3;
            }
            if (z2) {
                i();
                this.f = f(iH - this.f3709d);
            }
        }
        return z2;
    }

    public final Object removeFirst() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        i();
        Object[] objArr = this.f3710e;
        int i2 = this.f3709d;
        Object obj = objArr[i2];
        objArr[i2] = null;
        this.f3709d = e(i2);
        this.f = a() - 1;
        return obj;
    }

    public final Object removeLast() {
        if (isEmpty()) {
            throw new NoSuchElementException("ArrayDeque is empty.");
        }
        i();
        int iH = h(m.X(this) + this.f3709d);
        Object[] objArr = this.f3710e;
        Object obj = objArr[iH];
        objArr[iH] = null;
        this.f = a() - 1;
        return obj;
    }

    @Override // java.util.AbstractList
    public final void removeRange(int i2, int i3) {
        w.p(i2, i3, this.f);
        int i4 = i3 - i2;
        if (i4 == 0) {
            return;
        }
        if (i4 == this.f) {
            clear();
            return;
        }
        if (i4 == 1) {
            b(i2);
            return;
        }
        i();
        if (i2 < this.f - i3) {
            int iH = h((i2 - 1) + this.f3709d);
            int iH2 = h((i3 - 1) + this.f3709d);
            while (i2 > 0) {
                int i5 = iH + 1;
                int iMin = Math.min(i2, Math.min(i5, iH2 + 1));
                Object[] objArr = this.f3710e;
                int i6 = iH2 - iMin;
                int i7 = iH - iMin;
                k.b0(objArr, objArr, i6 + 1, i7 + 1, i5);
                iH = f(i7);
                iH2 = f(i6);
                i2 -= iMin;
            }
            int iH3 = h(this.f3709d + i4);
            g(this.f3709d, iH3);
            this.f3709d = iH3;
        } else {
            int iH4 = h(this.f3709d + i3);
            int iH5 = h(this.f3709d + i2);
            int i8 = this.f;
            while (true) {
                i8 -= i3;
                if (i8 <= 0) {
                    break;
                }
                Object[] objArr2 = this.f3710e;
                i3 = Math.min(i8, Math.min(objArr2.length - iH4, objArr2.length - iH5));
                Object[] objArr3 = this.f3710e;
                int i9 = iH4 + i3;
                k.b0(objArr3, objArr3, iH5, iH4, i9);
                iH4 = h(i9);
                iH5 = h(iH5 + i3);
            }
            int iH6 = h(this.f + this.f3709d);
            g(f(iH6 - i4), iH6);
        }
        this.f -= i4;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean retainAll(Collection collection) {
        int iH;
        i.e(collection, "elements");
        boolean z2 = false;
        z2 = false;
        z2 = false;
        if (!isEmpty() && this.f3710e.length != 0) {
            int iH2 = h(this.f + this.f3709d);
            int i2 = this.f3709d;
            if (i2 < iH2) {
                iH = i2;
                while (i2 < iH2) {
                    Object obj = this.f3710e[i2];
                    if (collection.contains(obj)) {
                        this.f3710e[iH] = obj;
                        iH++;
                    } else {
                        z2 = true;
                    }
                    i2++;
                }
                k.f0(this.f3710e, iH, iH2);
            } else {
                int length = this.f3710e.length;
                boolean z3 = false;
                int i3 = i2;
                while (i2 < length) {
                    Object[] objArr = this.f3710e;
                    Object obj2 = objArr[i2];
                    objArr[i2] = null;
                    if (collection.contains(obj2)) {
                        this.f3710e[i3] = obj2;
                        i3++;
                    } else {
                        z3 = true;
                    }
                    i2++;
                }
                iH = h(i3);
                for (int i4 = 0; i4 < iH2; i4++) {
                    Object[] objArr2 = this.f3710e;
                    Object obj3 = objArr2[i4];
                    objArr2[i4] = null;
                    if (collection.contains(obj3)) {
                        this.f3710e[iH] = obj3;
                        iH = e(iH);
                    } else {
                        z3 = true;
                    }
                }
                z2 = z3;
            }
            if (z2) {
                i();
                this.f = f(iH - this.f3709d);
            }
        }
        return z2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        int iA = a();
        if (i2 < 0 || i2 >= iA) {
            throw new IndexOutOfBoundsException(AbstractC0026n.g("index: ", i2, ", size: ", iA));
        }
        int iH = h(this.f3709d + i2);
        Object[] objArr = this.f3710e;
        Object obj2 = objArr[iH];
        objArr[iH] = obj;
        return obj2;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray() {
        return toArray(new Object[a()]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final Object[] toArray(Object[] objArr) {
        i.e(objArr, "array");
        int length = objArr.length;
        int i2 = this.f;
        if (length < i2) {
            Object objNewInstance = Array.newInstance(objArr.getClass().getComponentType(), i2);
            i.c(objNewInstance, "null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.arrayOfNulls>");
            objArr = (Object[]) objNewInstance;
        }
        int iH = h(this.f + this.f3709d);
        int i3 = this.f3709d;
        if (i3 < iH) {
            k.d0(this.f3710e, objArr, i3, iH, 2);
        } else if (!isEmpty()) {
            Object[] objArr2 = this.f3710e;
            k.b0(objArr2, objArr, 0, this.f3709d, objArr2.length);
            Object[] objArr3 = this.f3710e;
            k.b0(objArr3, objArr, objArr3.length - this.f3709d, 0, iH);
        }
        int i4 = this.f;
        if (i4 < objArr.length) {
            objArr[i4] = null;
        }
        return objArr;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        addLast(obj);
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        i.e(collection, "elements");
        if (collection.isEmpty()) {
            return false;
        }
        i();
        d(collection.size() + a());
        c(h(a() + this.f3709d), collection);
        return true;
    }
}
