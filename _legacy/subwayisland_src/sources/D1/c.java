package D1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class c implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Iterator f681d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f682e = -1;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d f683g;

    public c(d dVar) {
        this.f683g = dVar;
        this.f681d = new n(dVar.f684a);
    }

    public final void a() {
        Object next;
        d dVar;
        do {
            Iterator it = this.f681d;
            if (!it.hasNext()) {
                this.f682e = 0;
                return;
            } else {
                next = it.next();
                dVar = this.f683g;
            }
        } while (((Boolean) dVar.f686c.j(next)).booleanValue() != dVar.f685b);
        this.f = next;
        this.f682e = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f682e == -1) {
            a();
        }
        return this.f682e == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f682e == -1) {
            a();
        }
        if (this.f682e == 0) {
            throw new NoSuchElementException();
        }
        Object obj = this.f;
        this.f = null;
        this.f682e = -1;
        return obj;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
