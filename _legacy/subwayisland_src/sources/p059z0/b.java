package p059z0;

import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import p028k1.t;
import w1.h;
import w1.i;
import x1.a;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Collection, a {
    public static final b f = new b(t.f3712d);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final List f5701d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f5702e;

    public b(List list) {
        this.f5701d = list;
        this.f5702e = list.size();
    }

    @Override // java.util.Collection
    public final /* bridge */ /* synthetic */ boolean add(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean addAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean contains(Object obj) {
        if (!(obj instanceof a)) {
            return false;
        }
        return this.f5701d.contains((a) obj);
    }

    @Override // java.util.Collection
    public final boolean containsAll(Collection collection) {
        return this.f5701d.containsAll(collection);
    }

    @Override // java.util.Collection
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof b) {
            return i.a(this.f5701d, ((b) obj).f5701d);
        }
        return false;
    }

    @Override // java.util.Collection
    public final int hashCode() {
        return this.f5701d.hashCode();
    }

    @Override // java.util.Collection
    public final boolean isEmpty() {
        return this.f5701d.isEmpty();
    }

    @Override // java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return this.f5701d.iterator();
    }

    @Override // java.util.Collection
    public final boolean remove(Object obj) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean removeIf(Predicate predicate) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final boolean retainAll(Collection collection) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // java.util.Collection
    public final int size() {
        return this.f5702e;
    }

    @Override // java.util.Collection
    public final Object[] toArray() {
        return h.a(this);
    }

    public final String toString() {
        return "LocaleList(localeList=" + this.f5701d + ')';
    }

    @Override // java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return h.b(this, objArr);
    }
}
