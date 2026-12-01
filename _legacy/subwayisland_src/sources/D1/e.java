package D1;

import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import p023j.B;
import p023j.D;

/* JADX INFO: loaded from: classes.dex */
public final class e implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f687d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object f688e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final Object f689g;

    public e(Object obj, Map map) {
        this.f687d = 1;
        this.f688e = obj;
        this.f689g = map;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, v1.c] */
    /* JADX WARN: Type inference failed for: r0v8, types: [v1.a, w1.j] */
    public void a() {
        Object objJ;
        int i2 = this.f;
        f fVar = (f) this.f689g;
        if (i2 == -2) {
            objJ = ((w1.j) fVar.f691b).d();
        } else {
            ?? r2 = fVar.f692c;
            Object obj = this.f688e;
            w1.i.b(obj);
            objJ = r2.j(obj);
        }
        this.f688e = objJ;
        this.f = objJ == null ? 0 : 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f687d) {
            case 0:
                if (this.f < 0) {
                    a();
                }
                return this.f == 1;
            case 1:
                return this.f < ((Map) this.f689g).size();
            default:
                return ((h) this.f688e).hasNext();
        }
    }

    @Override // java.util.Iterator
    public final Object next() {
        switch (this.f687d) {
            case 0:
                if (this.f < 0) {
                    a();
                }
                if (this.f == 0) {
                    throw new NoSuchElementException();
                }
                Object obj = this.f688e;
                w1.i.c(obj, "null cannot be cast to non-null type T of kotlin.sequences.GeneratorSequence");
                this.f = -1;
                return obj;
            case 1:
                if (!hasNext()) {
                    throw new NoSuchElementException();
                }
                Object obj2 = this.f688e;
                this.f++;
                Object obj3 = ((Map) this.f689g).get(obj2);
                if (obj3 != null) {
                    this.f688e = ((I.a) obj3).f1032b;
                    return obj2;
                }
                throw new ConcurrentModificationException("Hash code of an element (" + obj2 + ") has changed after it was added to the persistent set.");
            default:
                return ((h) this.f688e).next();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f687d) {
            case 0:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            default:
                int i2 = this.f;
                if (i2 != -1) {
                    ((D) this.f689g).k(i2);
                    this.f = -1;
                    return;
                }
                return;
        }
    }

    public e(f fVar) {
        this.f687d = 0;
        this.f689g = fVar;
        this.f = -2;
    }

    public e(D d2) {
        this.f687d = 2;
        this.f689g = d2;
        this.f = -1;
        this.f688e = p004b0.c.K(new B(d2, this, null));
    }
}
