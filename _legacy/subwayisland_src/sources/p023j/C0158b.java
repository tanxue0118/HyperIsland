package p023j;

import java.util.Iterator;
import java.util.NoSuchElementException;
import x1.a;

/* JADX INFO: renamed from: j.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public final class C0158b implements Iterator, a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f2951d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2952e;
    public boolean f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f2953g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Object f2954h;

    public C0158b(int i2) {
        this.f2951d = i2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f2952e < this.f2951d;
    }

    @Override // java.util.Iterator
    public final Object next() {
        Object objE;
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f2952e;
        switch (this.f2953g) {
            case 0:
                objE = ((C0162f) this.f2954h).e(i2);
                break;
            case 1:
                objE = ((C0162f) this.f2954h).h(i2);
                break;
            default:
                objE = ((C0163g) this.f2954h).f2964e[i2];
                break;
        }
        this.f2952e++;
        this.f = true;
        return objE;
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f) {
            throw new IllegalStateException("Call next() before removing an element.");
        }
        int i2 = this.f2952e - 1;
        this.f2952e = i2;
        switch (this.f2953g) {
            case 0:
                ((C0162f) this.f2954h).f(i2);
                break;
            case 1:
                ((C0162f) this.f2954h).f(i2);
                break;
            default:
                ((C0163g) this.f2954h).a(i2);
                break;
        }
        this.f2951d--;
        this.f = false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0158b(C0163g c0163g) {
        this(c0163g.f);
        this.f2953g = 2;
        this.f2954h = c0163g;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0158b(C0162f c0162f, int i2) {
        this(c0162f.f);
        this.f2953g = i2;
        switch (i2) {
            case 1:
                this.f2954h = c0162f;
                this(c0162f.f);
                break;
            default:
                this.f2954h = c0162f;
                break;
        }
    }
}
