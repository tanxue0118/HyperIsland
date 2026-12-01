package M;

import java.util.AbstractList;
import java.util.ConcurrentModificationException;
import java.util.ListIterator;
import java.util.NoSuchElementException;
import p024j0.C0179n;

/* JADX INFO: loaded from: classes.dex */
public final class y implements ListIterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f1456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1457e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1458g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final Object f1459h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public y(C0179n c0179n, int i2, int i3) {
        this(c0179n, (i3 & 1) != 0 ? 0 : i2, 0, c0179n.f3218g);
        this.f1456d = 1;
    }

    public void a() {
        if (((AbstractList) ((l1.a) this.f1459h).f3728h).modCount != this.f1458g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator
    public final void add(Object obj) {
        switch (this.f1456d) {
            case 0:
                c();
                int i2 = this.f1457e + 1;
                t tVar = (t) this.f1459h;
                tVar.add(i2, obj);
                this.f = -1;
                this.f1457e++;
                this.f1458g = tVar.e();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                a();
                int i3 = this.f1457e;
                this.f1457e = i3 + 1;
                l1.a aVar = (l1.a) this.f1459h;
                aVar.add(i3, obj);
                this.f = -1;
                this.f1458g = ((AbstractList) aVar).modCount;
                return;
            default:
                b();
                int i4 = this.f1457e;
                this.f1457e = i4 + 1;
                l1.b bVar = (l1.b) this.f1459h;
                bVar.add(i4, obj);
                this.f = -1;
                this.f1458g = ((AbstractList) bVar).modCount;
                return;
        }
    }

    public void b() {
        if (((AbstractList) ((l1.b) this.f1459h)).modCount != this.f1458g) {
            throw new ConcurrentModificationException();
        }
    }

    public void c() {
        if (((t) this.f1459h).e() != this.f1458g) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final boolean hasNext() {
        switch (this.f1456d) {
            case 0:
                return this.f1457e < ((t) this.f1459h).size() - 1;
            case 1:
                return this.f1457e < this.f1458g;
            case 2:
                return this.f1457e < ((l1.a) this.f1459h).f;
            default:
                return this.f1457e < ((l1.b) this.f1459h).f3731e;
        }
    }

    @Override // java.util.ListIterator
    public final boolean hasPrevious() {
        switch (this.f1456d) {
            case 0:
                return this.f1457e >= 0;
            case 1:
                return this.f1457e > this.f;
            case 2:
                return this.f1457e > 0;
            default:
                return this.f1457e > 0;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        switch (this.f1456d) {
            case 0:
                c();
                int i2 = this.f1457e + 1;
                this.f = i2;
                t tVar = (t) this.f1459h;
                u.a(i2, tVar.size());
                Object obj = tVar.get(i2);
                this.f1457e = i2;
                return obj;
            case 1:
                Object[] objArr = ((C0179n) this.f1459h).f3216d;
                int i3 = this.f1457e;
                this.f1457e = i3 + 1;
                Object obj2 = objArr[i3];
                w1.i.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (O.n) obj2;
            case 2:
                a();
                int i4 = this.f1457e;
                l1.a aVar = (l1.a) this.f1459h;
                if (i4 >= aVar.f) {
                    throw new NoSuchElementException();
                }
                this.f1457e = i4 + 1;
                this.f = i4;
                return aVar.f3725d[aVar.f3726e + i4];
            default:
                b();
                int i5 = this.f1457e;
                l1.b bVar = (l1.b) this.f1459h;
                if (i5 >= bVar.f3731e) {
                    throw new NoSuchElementException();
                }
                this.f1457e = i5 + 1;
                this.f = i5;
                return bVar.f3730d[i5];
        }
    }

    @Override // java.util.ListIterator
    public final int nextIndex() {
        switch (this.f1456d) {
            case 0:
                return this.f1457e + 1;
            case 1:
                return this.f1457e - this.f;
            case 2:
                return this.f1457e;
            default:
                return this.f1457e;
        }
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        switch (this.f1456d) {
            case 0:
                c();
                int i2 = this.f1457e;
                t tVar = (t) this.f1459h;
                u.a(i2, tVar.size());
                int i3 = this.f1457e;
                this.f = i3;
                Object obj = tVar.get(i3);
                this.f1457e--;
                return obj;
            case 1:
                Object[] objArr = ((C0179n) this.f1459h).f3216d;
                int i4 = this.f1457e - 1;
                this.f1457e = i4;
                Object obj2 = objArr[i4];
                w1.i.c(obj2, "null cannot be cast to non-null type androidx.compose.ui.Modifier.Node");
                return (O.n) obj2;
            case 2:
                a();
                int i5 = this.f1457e;
                if (i5 <= 0) {
                    throw new NoSuchElementException();
                }
                int i6 = i5 - 1;
                this.f1457e = i6;
                this.f = i6;
                l1.a aVar = (l1.a) this.f1459h;
                return aVar.f3725d[aVar.f3726e + i6];
            default:
                b();
                int i7 = this.f1457e;
                if (i7 <= 0) {
                    throw new NoSuchElementException();
                }
                int i8 = i7 - 1;
                this.f1457e = i8;
                this.f = i8;
                return ((l1.b) this.f1459h).f3730d[i8];
        }
    }

    @Override // java.util.ListIterator
    public final int previousIndex() {
        switch (this.f1456d) {
            case 0:
                return this.f1457e;
            case 1:
                return (this.f1457e - this.f) - 1;
            case 2:
                return this.f1457e - 1;
            default:
                return this.f1457e - 1;
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final void remove() {
        switch (this.f1456d) {
            case 0:
                c();
                int i2 = this.f1457e;
                t tVar = (t) this.f1459h;
                tVar.remove(i2);
                this.f1457e--;
                this.f = -1;
                this.f1458g = tVar.e();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                a();
                int i3 = this.f;
                if (i3 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                l1.a aVar = (l1.a) this.f1459h;
                aVar.b(i3);
                this.f1457e = this.f;
                this.f = -1;
                this.f1458g = ((AbstractList) aVar).modCount;
                return;
            default:
                b();
                int i4 = this.f;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before removing element from the iterator.");
                }
                l1.b bVar = (l1.b) this.f1459h;
                bVar.b(i4);
                this.f1457e = this.f;
                this.f = -1;
                this.f1458g = ((AbstractList) bVar).modCount;
                return;
        }
    }

    @Override // java.util.ListIterator
    public final void set(Object obj) {
        switch (this.f1456d) {
            case 0:
                c();
                int i2 = this.f;
                if (i2 < 0) {
                    throw new IllegalStateException("Cannot call set before the first call to next() or previous() or immediately after a call to add() or remove()");
                }
                t tVar = (t) this.f1459h;
                tVar.set(i2, obj);
                this.f1458g = tVar.e();
                return;
            case 1:
                throw new UnsupportedOperationException("Operation is not supported for read-only collection");
            case 2:
                a();
                int i3 = this.f;
                if (i3 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((l1.a) this.f1459h).set(i3, obj);
                return;
            default:
                b();
                int i4 = this.f;
                if (i4 == -1) {
                    throw new IllegalStateException("Call next() or previous() before replacing element from the iterator.");
                }
                ((l1.b) this.f1459h).set(i4, obj);
                return;
        }
    }

    public y(C0179n c0179n, int i2, int i3, int i4) {
        this.f1456d = 1;
        this.f1459h = c0179n;
        this.f1457e = i2;
        this.f = i3;
        this.f1458g = i4;
    }

    public y(l1.b bVar, int i2) {
        this.f1456d = 3;
        w1.i.e(bVar, "list");
        this.f1459h = bVar;
        this.f1457e = i2;
        this.f = -1;
        this.f1458g = ((AbstractList) bVar).modCount;
    }

    public y(t tVar, int i2) {
        this.f1456d = 0;
        this.f1459h = tVar;
        this.f1457e = i2 - 1;
        this.f = -1;
        this.f1458g = tVar.e();
    }

    public y(l1.a aVar, int i2) {
        this.f1456d = 2;
        w1.i.e(aVar, "list");
        this.f1459h = aVar;
        this.f1457e = i2;
        this.f = -1;
        this.f1458g = ((AbstractList) aVar).modCount;
    }
}
