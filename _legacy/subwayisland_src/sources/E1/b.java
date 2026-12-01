package E1;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class b implements Iterator, x1.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f741d = -1;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f742e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public B1.d f743g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public int f744h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final /* synthetic */ c f745i;

    public b(c cVar) {
        this.f745i = cVar;
        int iS = p004b0.c.s(cVar.f747b, 0, cVar.f746a.length());
        this.f742e = iS;
        this.f = iS;
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0022 A[ADDED_TO_REGION, REMOVE] */
    /* JADX WARN: Code duplicated, block: B:17:0x006f  */
    /* JADX WARN: Code duplicated, block: B:9:0x001c  */
    /* JADX WARN: Type inference failed for: r0v1, types: [v1.e, w1.j] */
    public final void a() {
        p025j1.f fVar;
        int i2 = this.f;
        if (i2 < 0) {
            this.f741d = 0;
            this.f743g = null;
            return;
        }
        c cVar = this.f745i;
        int i3 = cVar.f748c;
        String str = cVar.f746a;
        if (i3 > 0) {
            int i4 = this.f744h + 1;
            this.f744h = i4;
            if (i4 >= i3) {
                this.f743g = new B1.d(this.f742e, i.i0(str), 1);
                this.f = -1;
            } else if (i2 > str.length() && (fVar = (p025j1.f) cVar.f749d.g(str, Integer.valueOf(this.f))) != null) {
                int iIntValue = ((Number) fVar.f3275d).intValue();
                int iIntValue2 = ((Number) fVar.f3276e).intValue();
                this.f743g = p004b0.c.V(this.f742e, iIntValue);
                int i5 = iIntValue + iIntValue2;
                this.f742e = i5;
                this.f = i5 + (iIntValue2 == 0 ? 1 : 0);
            } else {
                this.f743g = new B1.d(this.f742e, i.i0(str), 1);
                this.f = -1;
            }
        } else if (i2 > str.length()) {
            this.f743g = new B1.d(this.f742e, i.i0(str), 1);
            this.f = -1;
        } else {
            int iIntValue3 = ((Number) fVar.f3275d).intValue();
            int iIntValue4 = ((Number) fVar.f3276e).intValue();
            this.f743g = p004b0.c.V(this.f742e, iIntValue3);
            int i6 = iIntValue3 + iIntValue4;
            this.f742e = i6;
            this.f = i6 + (iIntValue4 == 0 ? 1 : 0);
        }
        this.f741d = 1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.f741d == -1) {
            a();
        }
        return this.f741d == 1;
    }

    @Override // java.util.Iterator
    public final Object next() {
        if (this.f741d == -1) {
            a();
        }
        if (this.f741d == 0) {
            throw new NoSuchElementException();
        }
        B1.d dVar = this.f743g;
        w1.i.c(dVar, "null cannot be cast to non-null type kotlin.ranges.IntRange");
        this.f743g = null;
        this.f741d = -1;
        return dVar;
    }

    @Override // java.util.Iterator
    public final void remove() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }
}
