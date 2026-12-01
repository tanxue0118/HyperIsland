package G;

import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class g extends a {
    public final Object[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final j f870g;

    public g(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        super(i2, i3);
        this.f = objArr2;
        int i5 = (i3 - 1) & (-32);
        this.f870g = new j(objArr, i2 > i5 ? i5 : i2, i5, i4);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        j jVar = this.f870g;
        if (jVar.hasNext()) {
            this.f856d++;
            return jVar.next();
        }
        int i2 = this.f856d;
        this.f856d = i2 + 1;
        return this.f[i2 - jVar.f857e];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f856d;
        j jVar = this.f870g;
        int i3 = jVar.f857e;
        if (i2 <= i3) {
            this.f856d = i2 - 1;
            return jVar.previous();
        }
        int i4 = i2 - 1;
        this.f856d = i4;
        return this.f[i4 - i3];
    }
}
