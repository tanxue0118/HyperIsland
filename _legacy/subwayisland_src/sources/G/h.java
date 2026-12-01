package G;

import java.util.ConcurrentModificationException;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
public final class h extends a {
    public final f f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f871g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public j f872h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public int f873i;

    public h(f fVar, int i2) {
        super(i2, fVar.a());
        this.f = fVar;
        this.f871g = fVar.e();
        this.f873i = -1;
        b();
    }

    public final void a() {
        if (this.f871g != this.f.e()) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // G.a, java.util.ListIterator
    public final void add(Object obj) {
        a();
        int i2 = this.f856d;
        f fVar = this.f;
        fVar.add(i2, obj);
        this.f856d++;
        this.f857e = fVar.a();
        this.f871g = fVar.e();
        this.f873i = -1;
        b();
    }

    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    public final void b() {
        f fVar = this.f;
        Object[] objArr = fVar.f867i;
        if (objArr == null) {
            this.f872h = null;
            return;
        }
        int i2 = (fVar.f869k - 1) & (-32);
        int i3 = this.f856d;
        if (i3 > i2) {
            i3 = i2;
        }
        int i4 = (fVar.f865g / 5) + 1;
        j jVar = this.f872h;
        if (jVar == null) {
            this.f872h = new j(objArr, i3, i2, i4);
            return;
        }
        jVar.f856d = i3;
        jVar.f857e = i2;
        jVar.f = i4;
        if (jVar.f876g.length < i4) {
            jVar.f876g = new Object[i4];
        }
        jVar.f876g[0] = objArr;
        ?? r2 = i3 == i2 ? 1 : 0;
        jVar.f877h = r2;
        jVar.b(i3 - r2, 1);
    }

    @Override // java.util.ListIterator, java.util.Iterator
    public final Object next() {
        a();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f856d;
        this.f873i = i2;
        j jVar = this.f872h;
        f fVar = this.f;
        if (jVar == null) {
            Object[] objArr = fVar.f868j;
            this.f856d = i2 + 1;
            return objArr[i2];
        }
        if (jVar.hasNext()) {
            this.f856d++;
            return jVar.next();
        }
        Object[] objArr2 = fVar.f868j;
        int i3 = this.f856d;
        this.f856d = i3 + 1;
        return objArr2[i3 - jVar.f857e];
    }

    @Override // java.util.ListIterator
    public final Object previous() {
        a();
        if (!hasPrevious()) {
            throw new NoSuchElementException();
        }
        int i2 = this.f856d;
        this.f873i = i2 - 1;
        j jVar = this.f872h;
        f fVar = this.f;
        if (jVar == null) {
            Object[] objArr = fVar.f868j;
            int i3 = i2 - 1;
            this.f856d = i3;
            return objArr[i3];
        }
        int i4 = jVar.f857e;
        if (i2 <= i4) {
            this.f856d = i2 - 1;
            return jVar.previous();
        }
        Object[] objArr2 = fVar.f868j;
        int i5 = i2 - 1;
        this.f856d = i5;
        return objArr2[i5 - i4];
    }

    @Override // G.a, java.util.ListIterator, java.util.Iterator
    public final void remove() {
        a();
        int i2 = this.f873i;
        if (i2 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f;
        fVar.b(i2);
        int i3 = this.f873i;
        if (i3 < this.f856d) {
            this.f856d = i3;
        }
        this.f857e = fVar.a();
        this.f871g = fVar.e();
        this.f873i = -1;
        b();
    }

    @Override // G.a, java.util.ListIterator
    public final void set(Object obj) {
        a();
        int i2 = this.f873i;
        if (i2 == -1) {
            throw new IllegalStateException();
        }
        f fVar = this.f;
        fVar.set(i2, obj);
        this.f871g = fVar.e();
        b();
    }
}
