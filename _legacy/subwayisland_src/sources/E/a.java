package E;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import p028k1.w;
import w1.h;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class a implements List, x1.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final d f701d;

    public a(d dVar) {
        this.f701d = dVar;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        this.f701d.b(obj);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        d dVar = this.f701d;
        return dVar.e(dVar.f, collection);
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        this.f701d.g();
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return this.f701d.h(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        d dVar = this.f701d;
        dVar.getClass();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            if (!dVar.h(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        w.e(i2, this);
        return this.f701d.f706d[i2];
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        d dVar = this.f701d;
        int i2 = dVar.f;
        if (i2 > 0) {
            Object[] objArr = dVar.f706d;
            int i3 = 0;
            while (!i.a(obj, objArr[i3])) {
                i3++;
                if (i3 >= i2) {
                }
            }
            return i3;
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f701d.j();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return new c(0, this);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        d dVar = this.f701d;
        int i2 = dVar.f;
        if (i2 > 0) {
            int i3 = i2 - 1;
            Object[] objArr = dVar.f706d;
            while (!i.a(obj, objArr[i3])) {
                i3--;
                if (i3 < 0) {
                }
            }
            return i3;
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new c(0, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        return this.f701d.l(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        d dVar = this.f701d;
        dVar.getClass();
        if (collection.isEmpty()) {
            return false;
        }
        int i2 = dVar.f;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            dVar.l(it.next());
        }
        return i2 != dVar.f;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        d dVar = this.f701d;
        int i2 = dVar.f;
        for (int i3 = i2 - 1; -1 < i3; i3--) {
            if (!collection.contains(dVar.f706d[i3])) {
                dVar.m(i3);
            }
        }
        return i2 != dVar.f;
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        w.e(i2, this);
        Object[] objArr = this.f701d.f706d;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f701d.f;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        w.f(this, i2, i3);
        return new b(this, i2, i3);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return h.a(this);
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        this.f701d.a(i2, obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new c(i2, this);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        w.e(i2, this);
        return this.f701d.m(i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return h.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        return this.f701d.e(i2, collection);
    }
}
