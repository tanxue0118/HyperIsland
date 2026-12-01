package D1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h implements Iterator, p035n1.d, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f693d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f694e;
    public p035n1.d f;

    public final RuntimeException a() {
        int i2 = this.f693d;
        if (i2 == 4) {
            return new NoSuchElementException();
        }
        if (i2 == 5) {
            return new IllegalStateException("Iterator has failed.");
        }
        return new IllegalStateException("Unexpected state of the iterator: " + this.f693d);
    }

    public final void b(Object obj, p1.h hVar) {
        this.f694e = obj;
        this.f693d = 3;
        this.f = hVar;
    }

    @Override // p035n1.d
    public final void e(Object obj) throws Throwable {
        p000a.a.V(obj);
        this.f693d = 4;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        int i2;
        while (true) {
            i2 = this.f693d;
            if (i2 != 0) {
                break;
            }
            this.f693d = 5;
            p035n1.d dVar = this.f;
            w1.i.b(dVar);
            this.f = null;
            dVar.e(p025j1.l.f3281a);
        }
        if (i2 == 1) {
            w1.i.b(null);
            throw null;
        }
        if (i2 == 2 || i2 == 3) {
            return true;
        }
        if (i2 == 4) {
            return false;
        }
        throw a();
    }

    @Override // java.util.Iterator
    public final Object next() {
        int i2 = this.f693d;
        if (i2 == 0 || i2 == 1) {
            if (hasNext()) {
                return next();
            }
            throw new NoSuchElementException();
        }
        if (i2 == 2) {
            this.f693d = 1;
            w1.i.b(null);
            throw null;
        }
        if (i2 != 3) {
            throw a();
        }
        this.f693d = 0;
        Object obj = this.f694e;
        this.f694e = null;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override // p035n1.d
    public final p035n1.i w() {
        return p035n1.j.f4096d;
    }
}
