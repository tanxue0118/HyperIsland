package p023j;

import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import w1.h;
import w1.i;
import x1.a;
import x1.e;

/* JADX INFO: loaded from: classes.dex */
public final class C implements e, Set, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ D f2936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final /* synthetic */ D f2937e;

    public C(D d2) {
        this.f2937e = d2;
        this.f2936d = d2;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean add(Object obj) {
        return this.f2937e.a(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean addAll(Collection collection) {
        i.e(collection, "elements");
        D d2 = this.f2937e;
        int i2 = d2.f2941d;
        for (Object obj : collection) {
            d2.f2939b[d2.d(obj)] = obj;
        }
        return i2 != d2.f2941d;
    }

    @Override // java.util.Set, java.util.Collection
    public final void clear() {
        this.f2937e.b();
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f2936d.c(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean containsAll(Collection collection) {
        i.e(collection, "elements");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!this.f2936d.c(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean isEmpty() {
        return this.f2936d.g();
    }

    @Override // java.util.Set, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new D1.e(this.f2937e);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f2937e.j(obj);
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean removeAll(Collection collection) {
        int iHashCode;
        int iNumberOfTrailingZeros;
        i.e(collection, "elements");
        D d2 = this.f2937e;
        int i2 = d2.f2941d;
        Iterator it = collection.iterator();
        while (true) {
            int i3 = 1;
            int i4 = 0;
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (next != null) {
                d2.getClass();
                iHashCode = next.hashCode();
            } else {
                iHashCode = 0;
            }
            int i5 = iHashCode * (-862048943);
            int i6 = i5 ^ (i5 << 16);
            int i7 = i6 & 127;
            int i8 = d2.f2940c;
            int i9 = (i6 >>> 7) & i8;
            while (true) {
                long[] jArr = d2.f2938a;
                int i10 = i9 >> 3;
                int i11 = (i9 & 7) << 3;
                long j2 = ((jArr[i10 + i3] << (64 - i11)) & ((-i11) >> 63)) | (jArr[i10] >>> i11);
                long j3 = (((long) i7) * 72340172838076673L) ^ j2;
                for (long j4 = (~j3) & (j3 - 72340172838076673L) & (-9187201950435737472L); j4 != 0; j4 &= j4 - 1) {
                    iNumberOfTrailingZeros = ((Long.numberOfTrailingZeros(j4) >> 3) + i9) & i8;
                    if (i.a(d2.f2939b[iNumberOfTrailingZeros], next)) {
                        break;
                    }
                }
                if ((j2 & ((~j2) << 6) & (-9187201950435737472L)) != 0) {
                    iNumberOfTrailingZeros = -1;
                    break;
                }
                i4 += 8;
                i9 = (i9 + i4) & i8;
                i3 = 1;
            }
            if (iNumberOfTrailingZeros >= 0) {
                d2.k(iNumberOfTrailingZeros);
            }
        }
        return i2 != d2.f2941d;
    }

    @Override // java.util.Set, java.util.Collection
    public final boolean retainAll(Collection collection) {
        i.e(collection, "elements");
        D d2 = this.f2937e;
        long[] jArr = d2.f2938a;
        int length = jArr.length - 2;
        boolean z2 = false;
        if (length >= 0) {
            int i2 = 0;
            boolean z3 = false;
            while (true) {
                long j2 = jArr[i2];
                if ((((~j2) << 7) & j2 & (-9187201950435737472L)) != -9187201950435737472L) {
                    int i3 = 8 - ((~(i2 - length)) >>> 31);
                    for (int i4 = 0; i4 < i3; i4++) {
                        if ((255 & j2) < 128) {
                            int i5 = (i2 << 3) + i4;
                            if (!collection.contains(d2.f2939b[i5])) {
                                d2.k(i5);
                                z3 = true;
                            }
                        }
                        j2 >>= 8;
                    }
                    if (i3 != 8) {
                        return z3;
                    }
                }
                if (i2 != length) {
                    i2++;
                } else {
                    z2 = z3;
                }
            }
        }
        return z2;
    }

    @Override // java.util.Set, java.util.Collection
    public final int size() {
        return this.f2936d.f2941d;
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray() {
        return h.a(this);
    }

    @Override // java.util.Set, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        i.e(objArr, "array");
        return h.b(this, objArr);
    }
}
