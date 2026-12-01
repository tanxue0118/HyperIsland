package p024j0;

import M.y;
import O.n;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.function.UnaryOperator;
import p004b0.c;
import p028k1.m;
import p028k1.w;
import w1.h;
import w1.i;
import x1.a;

/* JADX INFO: renamed from: j0.n, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0179n implements List, a {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f3218g;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f3216d = new Object[16];

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public long[] f3217e = new long[16];
    public int f = -1;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f3219h = true;

    public final long a() {
        long jG = c.g(Float.POSITIVE_INFINITY, false);
        int i2 = this.f + 1;
        int iX = m.X(this);
        if (i2 <= iX) {
            while (true) {
                long j2 = this.f3217e[i2];
                if (w.s(j2, jG) < 0) {
                    jG = j2;
                }
                if (Float.intBitsToFloat((int) (jG >> 32)) < 0.0f && ((int) (4294967295L & jG)) != 0) {
                    return jG;
                }
                if (i2 != iX) {
                    i2++;
                }
            }
        }
        return jG;
    }

    @Override // java.util.List
    public final /* bridge */ /* synthetic */ void add(int i2, Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public final void b(n nVar, float f, boolean z2, v1.a aVar) {
        int i2 = this.f;
        int i3 = i2 + 1;
        this.f = i3;
        Object[] objArr = this.f3216d;
        if (i3 >= objArr.length) {
            int length = objArr.length + 16;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, length);
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f3216d = objArrCopyOf;
            long[] jArrCopyOf = Arrays.copyOf(this.f3217e, length);
            i.d(jArrCopyOf, "copyOf(this, newSize)");
            this.f3217e = jArrCopyOf;
        }
        Object[] objArr2 = this.f3216d;
        int i4 = this.f;
        objArr2[i4] = nVar;
        this.f3217e[i4] = c.g(f, z2);
        c();
        aVar.d();
        this.f = i2;
    }

    public final void c() {
        int i2 = this.f + 1;
        int iX = m.X(this);
        if (i2 <= iX) {
            while (true) {
                this.f3216d[i2] = null;
                if (i2 == iX) {
                    break;
                } else {
                    i2++;
                }
            }
        }
        this.f3218g = this.f + 1;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f = -1;
        c();
        this.f3219h = true;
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
        Object obj = this.f3216d[i2];
        i.c(obj, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
        return (n) obj;
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        if (!(obj instanceof n)) {
            return -1;
        }
        n nVar = (n) obj;
        int iX = m.X(this);
        if (iX < 0) {
            return -1;
        }
        int i2 = 0;
        while (!i.a(this.f3216d[i2], nVar)) {
            if (i2 == iX) {
                return -1;
            }
            i2++;
        }
        return i2;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f3218g == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new y(this, 0, 7);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        if (!(obj instanceof n)) {
            return -1;
        }
        n nVar = (n) obj;
        for (int iX = m.X(this); -1 < iX; iX--) {
            if (i.a(this.f3216d[iX], nVar)) {
                return iX;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new y(this, 0, 7);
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
        return this.f3218g;
    }

    @Override // java.util.List
    public final void sort(Comparator comparator) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        return new C0178m(this, i2, i3);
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
        return new y(this, i2, 6);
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
