package p023j;

import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import p026k.a;
import p028k1.k;
import p028k1.l;
import w1.i;
import x1.b;
import x1.e;

/* JADX INFO: renamed from: j.g, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0163g implements Collection, Set, b, e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f2963d = a.f3284a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f2964e = a.f3286c;
    public int f;

    public final Object a(int i2) {
        int i3 = this.f;
        Object[] objArr = this.f2964e;
        Object obj = objArr[i2];
        if (i3 <= 1) {
            clear();
        } else {
            int i4 = i3 - 1;
            int[] iArr = this.f2963d;
            if (iArr.length <= 8 || i3 >= iArr.length / 3) {
                if (i2 < i4) {
                    int i5 = i2 + 1;
                    k.a0(iArr, iArr, i2, i5, i3);
                    Object[] objArr2 = this.f2964e;
                    k.b0(objArr2, objArr2, i2, i5, i3);
                }
                this.f2964e[i4] = null;
            } else {
                p.a(this, i3 > 8 ? i3 + (i3 >> 1) : 8);
                if (i2 > 0) {
                    k.c0(iArr, this.f2963d, 0, i2, 6);
                    k.d0(objArr, this.f2964e, 0, i2, 6);
                }
                if (i2 < i4) {
                    int i6 = i2 + 1;
                    k.a0(iArr, this.f2963d, i2, i6, i3);
                    k.b0(objArr, this.f2964e, i2, i6, i3);
                }
            }
            if (i3 != this.f) {
                throw new ConcurrentModificationException();
            }
            this.f = i4;
        }
        return obj;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean add(Object obj) {
        int i2;
        int iB;
        int i3 = this.f;
        if (obj == null) {
            iB = p.b(this, null, 0);
            i2 = 0;
        } else {
            int iHashCode = obj.hashCode();
            i2 = iHashCode;
            iB = p.b(this, obj, iHashCode);
        }
        if (iB >= 0) {
            return false;
        }
        int i4 = ~iB;
        int[] iArr = this.f2963d;
        if (i3 >= iArr.length) {
            int i5 = 8;
            if (i3 >= 8) {
                i5 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.f2964e;
            p.a(this, i5);
            if (i3 != this.f) {
                throw new ConcurrentModificationException();
            }
            int[] iArr2 = this.f2963d;
            if (iArr2.length != 0) {
                k.c0(iArr, iArr2, 0, iArr.length, 6);
                k.d0(objArr, this.f2964e, 0, objArr.length, 6);
            }
        }
        if (i4 < i3) {
            int[] iArr3 = this.f2963d;
            int i6 = i4 + 1;
            k.a0(iArr3, iArr3, i6, i4, i3);
            Object[] objArr2 = this.f2964e;
            k.b0(objArr2, objArr2, i6, i4, i3);
        }
        int i7 = this.f;
        if (i3 == i7) {
            int[] iArr4 = this.f2963d;
            if (i4 < iArr4.length) {
                iArr4[i4] = i2;
                this.f2964e[i4] = obj;
                this.f = i7 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean addAll(Collection collection) {
        i.e(collection, "elements");
        int size = collection.size() + this.f;
        int i2 = this.f;
        int[] iArr = this.f2963d;
        boolean zAdd = false;
        if (iArr.length < size) {
            Object[] objArr = this.f2964e;
            p.a(this, size);
            int i3 = this.f;
            if (i3 > 0) {
                k.c0(iArr, this.f2963d, 0, i3, 6);
                k.d0(objArr, this.f2964e, 0, this.f, 6);
            }
        }
        if (this.f != i2) {
            throw new ConcurrentModificationException();
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            zAdd |= add(it.next());
        }
        return zAdd;
    }

    @Override // java.util.Collection, java.util.Set
    public final void clear() {
        if (this.f != 0) {
            this.f2963d = a.f3284a;
            this.f2964e = a.f3286c;
            this.f = 0;
        }
        if (this.f != 0) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean contains(Object obj) {
        return (obj == null ? p.b(this, null, 0) : p.b(this, obj, obj.hashCode())) >= 0;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean containsAll(Collection collection) {
        i.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this.f == ((Set) obj).size()) {
            try {
                int i2 = this.f;
                for (int i3 = 0; i3 < i2; i3++) {
                    if (((Set) obj).contains(this.f2964e[i3])) {
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public final int hashCode() {
        int[] iArr = this.f2963d;
        int i2 = this.f;
        int i3 = 0;
        for (int i4 = 0; i4 < i2; i4++) {
            i3 += iArr[i4];
        }
        return i3;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean isEmpty() {
        return this.f <= 0;
    }

    @Override // java.util.Collection, java.lang.Iterable, java.util.Set
    public final Iterator iterator() {
        return new C0158b(this);
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean remove(Object obj) {
        int iB = obj == null ? p.b(this, null, 0) : p.b(this, obj, obj.hashCode());
        if (iB < 0) {
            return false;
        }
        a(iB);
        return true;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean removeAll(Collection collection) {
        i.e(collection, "elements");
        Iterator it = collection.iterator();
        boolean zRemove = false;
        while (it.hasNext()) {
            zRemove |= remove(it.next());
        }
        return zRemove;
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean retainAll(Collection collection) {
        i.e(collection, "elements");
        boolean z2 = false;
        for (int i2 = this.f - 1; -1 < i2; i2--) {
            if (!l.e0(collection, this.f2964e[i2])) {
                a(i2);
                z2 = true;
            }
        }
        return z2;
    }

    @Override // java.util.Collection, java.util.Set
    public final int size() {
        return this.f;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray() {
        return k.e0(this.f2964e, 0, this.f);
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f * 14);
        sb.append('{');
        int i2 = this.f;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = this.f2964e[i3];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    @Override // java.util.Collection, java.util.Set
    public final Object[] toArray(Object[] objArr) {
        i.e(objArr, "array");
        int i2 = this.f;
        if (objArr.length < i2) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i2);
        } else if (objArr.length > i2) {
            objArr[i2] = null;
        }
        k.b0(this.f2964e, objArr, 0, 0, this.f);
        return objArr;
    }
}
