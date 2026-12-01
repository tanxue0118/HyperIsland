package E;

import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class c implements ListIterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object f704d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f705e;

    public c(int i2, List list) {
        this.f704d = list;
        this.f705e = i2;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void add(Object obj) {
        this.f704d.add(this.f705e, obj);
        this.f705e++;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        return this.f705e < this.f704d.size();
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        return this.f705e > 0;
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        int i2 = this.f705e;
        this.f705e = i2 + 1;
        return this.f704d.get(i2);
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        return this.f705e;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final Object previous() {
        int i2 = this.f705e - 1;
        this.f705e = i2;
        return this.f704d.get(i2);
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        return this.f705e - 1;
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        int i2 = this.f705e - 1;
        this.f705e = i2;
        this.f704d.remove(i2);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [java.lang.Object, java.util.List] */
    @Override // java.util.ListIterator
    public final void set(Object obj) {
        this.f704d.set(this.f705e, obj);
    }
}
