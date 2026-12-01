package M;

import C.C0006d;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: loaded from: classes.dex */
public final class t implements z, List, RandomAccess, x1.c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public r f1432d;

    @Override // M.z
    public final void a(B b2) {
        b2.f1366b = this.f1432d;
        this.f1432d = (r) b2;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean add(java.lang.Object r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = M.u.f1433a
            monitor-enter(r0)
            M.r r1 = r9.f1432d     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L5c
            M.B r1 = M.p.i(r1)     // Catch: java.lang.Throwable -> L5c
            M.r r1 = (M.r) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f1429d     // Catch: java.lang.Throwable -> L5c
            G.c r1 = r1.f1428c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            w1.i.b(r1)
            G.c r3 = r1.c(r10)
            boolean r1 = r3.equals(r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            M.r r1 = r9.f1432d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r1, r5)
            java.lang.Object r5 = M.p.f1419b
            monitor-enter(r5)
            M.h r6 = M.p.k()     // Catch: java.lang.Throwable -> L56
            M.B r1 = M.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            M.r r1 = (M.r) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f1429d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f1428c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f1430e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f1430e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f1429d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r9 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            M.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r9 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r9     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r9
        L5c:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: M.t.add(java.lang.Object):boolean");
    }

    @Override // java.util.List
    public final boolean addAll(int i2, Collection collection) {
        return f(new s(i2, collection));
    }

    @Override // M.z
    public final B b() {
        return this.f1432d;
    }

    @Override // java.util.List, java.util.Collection
    public final void clear() {
        h hVarK;
        r rVar = this.f1432d;
        w1.i.c(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        synchronized (p.f1419b) {
            hVarK = p.k();
            r rVar2 = (r) p.w(rVar, this, hVarK);
            synchronized (u.f1433a) {
                rVar2.f1428c = G.i.f874e;
                rVar2.f1429d++;
                rVar2.f1430e++;
            }
        }
        p.n(hVarK, this);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean contains(Object obj) {
        return d().f1428c.contains(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean containsAll(Collection collection) {
        return d().f1428c.containsAll(collection);
    }

    public final r d() {
        r rVar = this.f1432d;
        w1.i.c(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return (r) p.t(rVar, this);
    }

    public final int e() {
        r rVar = this.f1432d;
        w1.i.c(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return ((r) p.i(rVar)).f1430e;
    }

    public final boolean f(v1.c cVar) {
        int i2;
        G.c cVar2;
        Object objJ;
        h hVarK;
        boolean z2;
        do {
            Object obj = u.f1433a;
            synchronized (obj) {
                r rVar = this.f1432d;
                w1.i.c(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) p.i(rVar);
                i2 = rVar2.f1429d;
                cVar2 = rVar2.f1428c;
            }
            w1.i.b(cVar2);
            G.f fVarE = cVar2.e();
            objJ = cVar.j(fVarE);
            G.c cVarC = fVarE.c();
            if (w1.i.a(cVarC, cVar2)) {
                break;
            }
            r rVar3 = this.f1432d;
            w1.i.c(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (p.f1419b) {
                hVarK = p.k();
                r rVar4 = (r) p.w(rVar3, this, hVarK);
                synchronized (obj) {
                    int i3 = rVar4.f1429d;
                    if (i3 == i2) {
                        rVar4.f1428c = cVarC;
                        rVar4.f1429d = i3 + 1;
                        z2 = true;
                        rVar4.f1430e++;
                    } else {
                        z2 = false;
                    }
                }
            }
            p.n(hVarK, this);
        } while (!z2);
        return ((Boolean) objJ).booleanValue();
    }

    @Override // java.util.List
    public final Object get(int i2) {
        return d().f1428c.get(i2);
    }

    @Override // java.util.List
    public final int indexOf(Object obj) {
        return d().f1428c.indexOf(obj);
    }

    @Override // java.util.List, java.util.Collection
    public final boolean isEmpty() {
        return d().f1428c.isEmpty();
    }

    @Override // java.util.List, java.util.Collection, java.lang.Iterable
    public final Iterator iterator() {
        return listIterator();
    }

    @Override // java.util.List
    public final int lastIndexOf(Object obj) {
        return d().f1428c.lastIndexOf(obj);
    }

    @Override // java.util.List
    public final ListIterator listIterator() {
        return new y(this, 0);
    }

    @Override // java.util.List
    public final Object remove(int i2) {
        int i3;
        G.c cVar;
        h hVarK;
        boolean z2;
        Object obj = get(i2);
        do {
            Object obj2 = u.f1433a;
            synchronized (obj2) {
                r rVar = this.f1432d;
                w1.i.c(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) p.i(rVar);
                i3 = rVar2.f1429d;
                cVar = rVar2.f1428c;
            }
            w1.i.b(cVar);
            G.c cVarG = cVar.g(i2);
            if (w1.i.a(cVarG, cVar)) {
                break;
            }
            r rVar3 = this.f1432d;
            w1.i.c(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (p.f1419b) {
                hVarK = p.k();
                r rVar4 = (r) p.w(rVar3, this, hVarK);
                synchronized (obj2) {
                    int i4 = rVar4.f1429d;
                    if (i4 == i3) {
                        rVar4.f1428c = cVarG;
                        z2 = true;
                        rVar4.f1430e++;
                        rVar4.f1429d = i4 + 1;
                    } else {
                        z2 = false;
                    }
                }
            }
            p.n(hVarK, this);
        } while (!z2);
        return obj;
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x005c */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean removeAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = M.u.f1433a
            monitor-enter(r0)
            M.r r1 = r9.f1432d     // Catch: java.lang.Throwable -> L62
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L62
            M.B r1 = M.p.i(r1)     // Catch: java.lang.Throwable -> L62
            M.r r1 = (M.r) r1     // Catch: java.lang.Throwable -> L62
            int r2 = r1.f1429d     // Catch: java.lang.Throwable -> L62
            G.c r1 = r1.f1428c     // Catch: java.lang.Throwable -> L62
            monitor-exit(r0)
            w1.i.b(r1)
            G.b r3 = new G.b
            r4 = 0
            r3.<init>(r4, r10)
            G.c r3 = r1.f(r3)
            boolean r1 = w1.i.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L2a
            goto L5b
        L2a:
            M.r r1 = r9.f1432d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r1, r5)
            java.lang.Object r5 = M.p.f1419b
            monitor-enter(r5)
            M.h r6 = M.p.k()     // Catch: java.lang.Throwable -> L5c
            M.B r1 = M.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L5c
            M.r r1 = (M.r) r1     // Catch: java.lang.Throwable -> L5c
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L5c
            int r7 = r1.f1429d     // Catch: java.lang.Throwable -> L51
            r8 = 1
            if (r7 != r2) goto L53
            r1.f1428c = r3     // Catch: java.lang.Throwable -> L51
            int r2 = r1.f1430e     // Catch: java.lang.Throwable -> L51
            int r2 = r2 + r8
            r1.f1430e = r2     // Catch: java.lang.Throwable -> L51
            int r7 = r7 + 1
            r1.f1429d = r7     // Catch: java.lang.Throwable -> L51
            r4 = r8
            goto L53
        L51:
            r9 = move-exception
            goto L5e
        L53:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r5)
            M.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L5b:
            return r4
        L5c:
            r9 = move-exception
            goto L60
        L5e:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L5c
            throw r9     // Catch: java.lang.Throwable -> L5c
        L60:
            monitor-exit(r5)
            throw r9
        L62:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: M.t.removeAll(java.util.Collection):boolean");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean retainAll(Collection collection) {
        return f(new G.b(2, collection));
    }

    @Override // java.util.List
    public final Object set(int i2, Object obj) {
        int i3;
        G.c cVar;
        h hVarK;
        boolean z2;
        Object obj2 = get(i2);
        do {
            Object obj3 = u.f1433a;
            synchronized (obj3) {
                r rVar = this.f1432d;
                w1.i.c(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) p.i(rVar);
                i3 = rVar2.f1429d;
                cVar = rVar2.f1428c;
            }
            w1.i.b(cVar);
            G.c cVarH = cVar.h(i2, obj);
            if (cVarH.equals(cVar)) {
                break;
            }
            r rVar3 = this.f1432d;
            w1.i.c(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (p.f1419b) {
                hVarK = p.k();
                r rVar4 = (r) p.w(rVar3, this, hVarK);
                synchronized (obj3) {
                    int i4 = rVar4.f1429d;
                    if (i4 == i3) {
                        rVar4.f1428c = cVarH;
                        rVar4.f1429d = i4 + 1;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
            }
            p.n(hVarK, this);
        } while (!z2);
        return obj2;
    }

    @Override // java.util.List, java.util.Collection
    public final int size() {
        return d().f1428c.a();
    }

    @Override // java.util.List
    public final List subList(int i2, int i3) {
        if (i2 >= 0 && i2 <= i3 && i3 <= size()) {
            return new D(this, i2, i3);
        }
        C0006d.M("fromIndex or toIndex are out of bounds");
        throw null;
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray() {
        return w1.h.a(this);
    }

    public final String toString() {
        r rVar = this.f1432d;
        w1.i.c(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
        return "SnapshotStateList(value=" + ((r) p.i(rVar)).f1428c + ")@" + hashCode();
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0056 */
    @Override // java.util.List, java.util.Collection
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean addAll(java.util.Collection r10) {
        /*
            r9 = this;
        L0:
            java.lang.Object r0 = M.u.f1433a
            monitor-enter(r0)
            M.r r1 = r9.f1432d     // Catch: java.lang.Throwable -> L5c
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L5c
            M.B r1 = M.p.i(r1)     // Catch: java.lang.Throwable -> L5c
            M.r r1 = (M.r) r1     // Catch: java.lang.Throwable -> L5c
            int r2 = r1.f1429d     // Catch: java.lang.Throwable -> L5c
            G.c r1 = r1.f1428c     // Catch: java.lang.Throwable -> L5c
            monitor-exit(r0)
            w1.i.b(r1)
            G.c r3 = r1.d(r10)
            boolean r1 = w1.i.a(r3, r1)
            r4 = 0
            if (r1 == 0) goto L24
            goto L55
        L24:
            M.r r1 = r9.f1432d
            java.lang.String r5 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r1, r5)
            java.lang.Object r5 = M.p.f1419b
            monitor-enter(r5)
            M.h r6 = M.p.k()     // Catch: java.lang.Throwable -> L56
            M.B r1 = M.p.w(r1, r9, r6)     // Catch: java.lang.Throwable -> L56
            M.r r1 = (M.r) r1     // Catch: java.lang.Throwable -> L56
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L56
            int r7 = r1.f1429d     // Catch: java.lang.Throwable -> L4b
            r8 = 1
            if (r7 != r2) goto L4d
            r1.f1428c = r3     // Catch: java.lang.Throwable -> L4b
            int r2 = r1.f1430e     // Catch: java.lang.Throwable -> L4b
            int r2 = r2 + r8
            r1.f1430e = r2     // Catch: java.lang.Throwable -> L4b
            int r7 = r7 + 1
            r1.f1429d = r7     // Catch: java.lang.Throwable -> L4b
            r4 = r8
            goto L4d
        L4b:
            r9 = move-exception
            goto L58
        L4d:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            monitor-exit(r5)
            M.p.n(r6, r9)
            if (r4 == 0) goto L0
            r4 = r8
        L55:
            return r4
        L56:
            r9 = move-exception
            goto L5a
        L58:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L56
            throw r9     // Catch: java.lang.Throwable -> L56
        L5a:
            monitor-exit(r5)
            throw r9
        L5c:
            r9 = move-exception
            monitor-exit(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: M.t.addAll(java.util.Collection):boolean");
    }

    @Override // java.util.List
    public final ListIterator listIterator(int i2) {
        return new y(this, i2);
    }

    @Override // java.util.List, java.util.Collection
    public final Object[] toArray(Object[] objArr) {
        return w1.h.b(this, objArr);
    }

    /* JADX WARN: Bottom block not found for handler: all -> 0x0054 */
    @Override // java.util.List
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void add(int r8, java.lang.Object r9) {
        /*
            r7 = this;
        L0:
            java.lang.Object r0 = M.u.f1433a
            monitor-enter(r0)
            M.r r1 = r7.f1432d     // Catch: java.lang.Throwable -> L5a
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r1, r2)     // Catch: java.lang.Throwable -> L5a
            M.B r1 = M.p.i(r1)     // Catch: java.lang.Throwable -> L5a
            M.r r1 = (M.r) r1     // Catch: java.lang.Throwable -> L5a
            int r2 = r1.f1429d     // Catch: java.lang.Throwable -> L5a
            G.c r1 = r1.f1428c     // Catch: java.lang.Throwable -> L5a
            monitor-exit(r0)
            w1.i.b(r1)
            G.c r3 = r1.b(r8, r9)
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L23
            goto L53
        L23:
            M.r r1 = r7.f1432d
            java.lang.String r4 = "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>"
            w1.i.c(r1, r4)
            java.lang.Object r4 = M.p.f1419b
            monitor-enter(r4)
            M.h r5 = M.p.k()     // Catch: java.lang.Throwable -> L54
            M.B r1 = M.p.w(r1, r7, r5)     // Catch: java.lang.Throwable -> L54
            M.r r1 = (M.r) r1     // Catch: java.lang.Throwable -> L54
            monitor-enter(r0)     // Catch: java.lang.Throwable -> L54
            int r6 = r1.f1429d     // Catch: java.lang.Throwable -> L49
            if (r6 != r2) goto L4b
            r1.f1428c = r3     // Catch: java.lang.Throwable -> L49
            int r2 = r1.f1430e     // Catch: java.lang.Throwable -> L49
            r3 = 1
            int r2 = r2 + r3
            r1.f1430e = r2     // Catch: java.lang.Throwable -> L49
            int r6 = r6 + 1
            r1.f1429d = r6     // Catch: java.lang.Throwable -> L49
            goto L4c
        L49:
            r7 = move-exception
            goto L56
        L4b:
            r3 = 0
        L4c:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            monitor-exit(r4)
            M.p.n(r5, r7)
            if (r3 == 0) goto L0
        L53:
            return
        L54:
            r7 = move-exception
            goto L58
        L56:
            monitor-exit(r0)     // Catch: java.lang.Throwable -> L54
            throw r7     // Catch: java.lang.Throwable -> L54
        L58:
            monitor-exit(r4)
            throw r7
        L5a:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: M.t.add(int, java.lang.Object):void");
    }

    @Override // java.util.List, java.util.Collection
    public final boolean remove(Object obj) {
        int i2;
        G.c cVar;
        boolean z2;
        h hVarK;
        do {
            Object obj2 = u.f1433a;
            synchronized (obj2) {
                r rVar = this.f1432d;
                w1.i.c(rVar, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
                r rVar2 = (r) p.i(rVar);
                i2 = rVar2.f1429d;
                cVar = rVar2.f1428c;
            }
            w1.i.b(cVar);
            int iIndexOf = cVar.indexOf(obj);
            G.c cVarG = iIndexOf != -1 ? cVar.g(iIndexOf) : cVar;
            z2 = false;
            if (w1.i.a(cVarG, cVar)) {
                return false;
            }
            r rVar3 = this.f1432d;
            w1.i.c(rVar3, "null cannot be cast to non-null type androidx.compose.runtime.snapshots.SnapshotStateList.StateListStateRecord<T of androidx.compose.runtime.snapshots.SnapshotStateList>");
            synchronized (p.f1419b) {
                try {
                    hVarK = p.k();
                    r rVar4 = (r) p.w(rVar3, this, hVarK);
                    synchronized (obj2) {
                        try {
                            int i3 = rVar4.f1429d;
                            if (i3 == i2) {
                                rVar4.f1428c = cVarG;
                                rVar4.f1430e++;
                                rVar4.f1429d = i3 + 1;
                                z2 = true;
                            }
                        } catch (Throwable th) {
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            p.n(hVarK, this);
        } while (!z2);
        return true;
    }
}
