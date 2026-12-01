package M;

import C.C0006d;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

/* JADX INFO: loaded from: classes.dex */
public final class D implements List, x1.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final t f1369d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f1370e;
    public int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f1371g;

    public D(t tVar, int i2, int i3) {
        this.f1369d = tVar;
        this.f1370e = i2;
        this.f = tVar.e();
        this.f1371g = i3 - i2;
    }

    public final void a() {
        if (this.f1369d.e() != this.f) {
            throw new ConcurrentModificationException();
        }
    }

    @Override // java.util.List, java.util.Collection
    public final boolean add(Object obj) {
        a();
        int i2 = this.f1370e + this.f1371g;
        t tVar = this.f1369d;
        tVar.add(i2, obj);
        this.f1371g++;
        this.f = tVar.e();
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean addAll(Collection collection) {
        return addAll(this.f1371g, collection);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0070 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void clear() {
        /*
            r11 = this;
            int r0 = r11.f1371g
            if (r0 <= 0) goto L84
            r11.a()
            M.t r0 = r11.f1369d
            int r1 = r11.f1370e
            int r2 = r11.f1371g
            int r2 = r2 + r1
            r0.getClass()
        L11:
            java.lang.Object r3 = M.u.f1433a
            monitor-enter(r3)
            M.r r4 = r0.f1432d     // Catch: java.lang.Throwable -> L81
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r4, r5)     // Catch: java.lang.Throwable -> L81
            M.B r4 = M.p.i(r4)     // Catch: java.lang.Throwable -> L81
            M.r r4 = (M.r) r4     // Catch: java.lang.Throwable -> L81
            int r5 = r4.f1429d     // Catch: java.lang.Throwable -> L81
            G.c r4 = r4.f1428c     // Catch: java.lang.Throwable -> L81
            monitor-exit(r3)
            w1.i.b(r4)
            G.f r6 = r4.e()
            java.util.List r7 = r6.subList(r1, r2)
            r7.clear()
            G.c r6 = r6.c()
            boolean r4 = w1.i.a(r6, r4)
            r7 = 0
            if (r4 != 0) goto L76
            M.r r4 = r0.f1432d
            java.lang.String r8 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r4, r8)
            java.lang.Object r8 = M.p.f1419b
            monitor-enter(r8)
            M.h r9 = M.p.k()     // Catch: java.lang.Throwable -> L70
            M.B r4 = M.p.w(r4, r0, r9)     // Catch: java.lang.Throwable -> L70
            M.r r4 = (M.r) r4     // Catch: java.lang.Throwable -> L70
            monitor-enter(r3)     // Catch: java.lang.Throwable -> L70
            int r10 = r4.f1429d     // Catch: java.lang.Throwable -> L65
            if (r10 != r5) goto L67
            r4.f1428c = r6     // Catch: java.lang.Throwable -> L65
            int r10 = r10 + 1
            r4.f1429d = r10     // Catch: java.lang.Throwable -> L65
            int r5 = r4.f1430e     // Catch: java.lang.Throwable -> L65
            r6 = 1
            int r5 = r5 + r6
            r4.f1430e = r5     // Catch: java.lang.Throwable -> L65
            goto L68
        L65:
            r11 = move-exception
            goto L72
        L67:
            r6 = r7
        L68:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            monitor-exit(r8)
            M.p.n(r9, r0)
            if (r6 == 0) goto L11
            goto L76
        L70:
            r11 = move-exception
            goto L74
        L72:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L70
            throw r11     // Catch: java.lang.Throwable -> L70
        L74:
            monitor-exit(r8)
            throw r11
        L76:
            r11.f1371g = r7
            M.t r0 = r11.f1369d
            int r0 = r0.e()
            r11.f = r0
            goto L84
        L81:
            r11 = move-exception
            monitor-exit(r3)
            throw r11
        L84:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: M.D.clear():void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        Collection collection2 = collection;
        if ((collection2 instanceof Collection) && collection2.isEmpty()) {
            return true;
        }
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    @Override // java.util.List
    public final Object get(int i2) {
        a();
        u.a(i2, this.f1371g);
        return this.f1369d.get(this.f1370e + i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        a();
        int i2 = this.f1371g;
        int i3 = this.f1370e;
        Iterator it = p004b0.c.V(i3, i2 + i3).iterator();
        while (it.hasNext()) {
            int iA = ((B1.c) it).a();
            if (w1.i.a(obj, this.f1369d.get(iA))) {
                return iA - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return this.f1371g == 0;
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator(0);
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        a();
        int i2 = this.f1371g;
        int i3 = this.f1370e;
        for (int i4 = (i2 + i3) - 1; i4 >= i3; i4--) {
            if (w1.i.a(obj, this.f1369d.get(i4))) {
                return i4 - i3;
            }
        }
        return -1;
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int iIndexOf = indexOf(obj);
        if (iIndexOf < 0) {
            return false;
        }
        remove(iIndexOf);
        return true;
    }

    @Override // java.util.List, java.util.Collection
    public final boolean removeAll(Collection collection) {
        Iterator it = collection.iterator();
        while (true) {
            boolean z2 = false;
            while (it.hasNext()) {
                if (remove(it.next()) || z2) {
                    z2 = true;
                }
            }
            return z2;
        }
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x006e */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean retainAll(java.util.Collection r14) {
        /*
            r13 = this;
            r13.a()
            M.t r0 = r13.f1369d
            int r1 = r13.f1370e
            int r2 = r13.f1371g
            int r2 = r2 + r1
            int r3 = r0.size()
        Le:
            java.lang.Object r4 = M.u.f1433a
            monitor-enter(r4)
            M.r r5 = r0.f1432d     // Catch: java.lang.Throwable -> L8d
            java.lang.String r6 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r5, r6)     // Catch: java.lang.Throwable -> L8d
            M.B r5 = M.p.i(r5)     // Catch: java.lang.Throwable -> L8d
            M.r r5 = (M.r) r5     // Catch: java.lang.Throwable -> L8d
            int r6 = r5.f1429d     // Catch: java.lang.Throwable -> L8d
            G.c r5 = r5.f1428c     // Catch: java.lang.Throwable -> L8d
            monitor-exit(r4)
            w1.i.b(r5)
            G.f r7 = r5.e()
            java.util.List r8 = r7.subList(r1, r2)
            r8.retainAll(r14)
            G.c r7 = r7.c()
            boolean r5 = w1.i.a(r7, r5)
            r8 = 1
            r9 = 0
            if (r5 != 0) goto L74
            M.r r5 = r0.f1432d
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r5, r10)
            java.lang.Object r10 = M.p.f1419b
            monitor-enter(r10)
            M.h r11 = M.p.k()     // Catch: java.lang.Throwable -> L6e
            M.B r5 = M.p.w(r5, r0, r11)     // Catch: java.lang.Throwable -> L6e
            M.r r5 = (M.r) r5     // Catch: java.lang.Throwable -> L6e
            monitor-enter(r4)     // Catch: java.lang.Throwable -> L6e
            int r12 = r5.f1429d     // Catch: java.lang.Throwable -> L63
            if (r12 != r6) goto L65
            r5.f1428c = r7     // Catch: java.lang.Throwable -> L63
            int r12 = r12 + 1
            r5.f1429d = r12     // Catch: java.lang.Throwable -> L63
            int r6 = r5.f1430e     // Catch: java.lang.Throwable -> L63
            int r6 = r6 + r8
            r5.f1430e = r6     // Catch: java.lang.Throwable -> L63
            r5 = r8
            goto L66
        L63:
            r13 = move-exception
            goto L70
        L65:
            r5 = r9
        L66:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            monitor-exit(r10)
            M.p.n(r11, r0)
            if (r5 == 0) goto Le
            goto L74
        L6e:
            r13 = move-exception
            goto L72
        L70:
            monitor-exit(r4)     // Catch: java.lang.Throwable -> L6e
            throw r13     // Catch: java.lang.Throwable -> L6e
        L72:
            monitor-exit(r10)
            throw r13
        L74:
            int r14 = r0.size()
            int r3 = r3 - r14
            if (r3 <= 0) goto L88
            M.t r14 = r13.f1369d
            int r14 = r14.e()
            r13.f = r14
            int r14 = r13.f1371g
            int r14 = r14 - r3
            r13.f1371g = r14
        L88:
            if (r3 <= 0) goto L8b
            goto L8c
        L8b:
            r8 = r9
        L8c:
            return r8
        L8d:
            r13 = move-exception
            monitor-exit(r4)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: M.D.retainAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        u.a(i2, this.f1371g);
        a();
        int i3 = i2 + this.f1370e;
        t tVar = this.f1369d;
        Object obj2 = tVar.set(i3, obj);
        this.f = tVar.e();
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return this.f1371g;
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        if (!(i2 >= 0 && i2 <= i3 && i3 <= this.f1371g)) {
            C0006d.M("fromIndex or toIndex are out of bounds");
            throw null;
        }
        a();
        int i4 = this.f1370e;
        return new D(this.f1369d, i2 + i4, i3 + i4);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return w1.h.a(this);
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        a();
        w1.r rVar = new w1.r();
        rVar.f5163d = i2 - 1;
        return new C(rVar, this);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return w1.h.b(this, objArr);
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        a();
        int i3 = i2 + this.f1370e;
        t tVar = this.f1369d;
        boolean zAddAll = tVar.addAll(i3, collection);
        if (zAddAll) {
            this.f1371g = collection.size() + this.f1371g;
            this.f = tVar.e();
        }
        return zAddAll;
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        a();
        int i3 = this.f1370e + i2;
        t tVar = this.f1369d;
        Object objRemove = tVar.remove(i3);
        this.f1371g--;
        this.f = tVar.e();
        return objRemove;
    }

    @Override // java.util.List
    public final void add(int i2, Object obj) {
        a();
        int i3 = this.f1370e + i2;
        t tVar = this.f1369d;
        tVar.add(i3, obj);
        this.f1371g++;
        this.f = tVar.e();
    }
}
