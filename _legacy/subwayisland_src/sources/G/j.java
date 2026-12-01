package G;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class j extends a {
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Object[] f876g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public boolean f877h;

    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v3 */
    public j(Object[] objArr, int i2, int i3, int i4) {
        super(i2, i3);
        this.f = i4;
        Object[] objArr2 = new Object[i4];
        this.f876g = objArr2;
        ?? r5 = i2 == i3 ? 1 : 0;
        this.f877h = r5;
        objArr2[0] = objArr;
        b(i2 - r5, 1);
    }

    public final Object a() {
        int i2 = this.f856d & 31;
        Object obj = this.f876g[this.f - 1];
        w1.i.c(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[i2];
    }

    public final void b(int i2, int i3) {
        int i4 = (this.f - i3) * 5;
        while (i3 < this.f) {
            Object[] objArr = this.f876g;
            Object obj = objArr[i3 - 1];
            w1.i.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i3] = ((Object[]) obj)[p004b0.c.F(i2, i4)];
            i4 -= 5;
            i3++;
        }
    }

    public final void c(int i2) {
        int i3 = 0;
        while (p004b0.c.F(this.f856d, i3) == i2) {
            i3 += 5;
        }
        if (i3 > 0) {
            b(this.f856d, ((this.f - 1) - (i3 / 5)) + 1);
        }
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object objA = a();
        int i2 = this.f856d + 1;
        this.f856d = i2;
        if (i2 == this.f857e) {
            this.f877h = true;
            return objA;
        }
        c(0);
        return objA;
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        this.f856d--;
        if (this.f877h) {
            this.f877h = false;
            return a();
        }
        c(31);
        return a();
    }
}
