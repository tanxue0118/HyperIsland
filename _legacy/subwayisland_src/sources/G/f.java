package G;

import C.C0006d;
import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p028k1.k;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class f extends p028k1.g implements Collection, x1.b {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public c f863d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f864e;
    public Object[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public int f865g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public J.b f866h = new J.b();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public Object[] f867i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    public Object[] f868j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public int f869k;

    public f(c cVar, Object[] objArr, Object[] objArr2, int i2) {
        this.f863d = cVar;
        this.f864e = objArr;
        this.f = objArr2;
        this.f865g = i2;
        this.f867i = objArr;
        this.f868j = objArr2;
        this.f869k = cVar.a();
    }

    public static void d(Object[] objArr, int i2, Iterator it) {
        while (i2 < 32 && it.hasNext()) {
            objArr[i2] = it.next();
            i2++;
        }
    }

    public final Object A(Object[] objArr, int i2, int i3, int i4) {
        int i5 = this.f869k - i2;
        if (i5 == 1) {
            Object obj = this.f868j[0];
            q(objArr, i2, i3);
            return obj;
        }
        Object[] objArr2 = this.f868j;
        Object obj2 = objArr2[i4];
        Object[] objArrK = k(objArr2);
        k.b0(objArr2, objArrK, i4, i4 + 1, i5);
        objArrK[i5 - 1] = null;
        this.f867i = objArr;
        this.f868j = objArrK;
        this.f869k = (i2 + i5) - 1;
        this.f865g = i3;
        return obj2;
    }

    public final int B() {
        int i2 = this.f869k;
        if (i2 <= 32) {
            return 0;
        }
        return (i2 - 1) & (-32);
    }

    public final Object[] C(Object[] objArr, int i2, int i3, Object obj, A0.i iVar) {
        int iF = p004b0.c.F(i3, i2);
        Object[] objArrK = k(objArr);
        if (i2 != 0) {
            Object obj2 = objArrK[iF];
            w1.i.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrK[iF] = C((Object[]) obj2, i2 - 5, i3, obj, iVar);
            return objArrK;
        }
        if (objArrK != objArr) {
            ((AbstractList) this).modCount++;
        }
        iVar.f33e = objArrK[iF];
        objArrK[iF] = obj;
        return objArrK;
    }

    public final void D(Collection collection, int i2, Object[] objArr, int i3, Object[][] objArr2, int i4, Object[] objArr3) {
        Object[] objArrM;
        if (i4 < 1) {
            C0006d.M("requires at least one nullBuffer");
            throw null;
        }
        Object[] objArrK = k(objArr);
        objArr2[0] = objArrK;
        int i5 = i2 & 31;
        int size = ((collection.size() + i2) - 1) & 31;
        int i6 = (i3 - i5) + size;
        if (i6 < 32) {
            k.b0(objArrK, objArr3, size + 1, i5, i3);
        } else {
            int i7 = i6 - 31;
            if (i4 == 1) {
                objArrM = objArrK;
            } else {
                objArrM = m();
                i4--;
                objArr2[i4] = objArrM;
            }
            int i8 = i3 - i7;
            k.b0(objArrK, objArr3, 0, i8, i3);
            k.b0(objArrK, objArrM, size + 1, i5, i8);
            objArr3 = objArrM;
        }
        Iterator it = collection.iterator();
        d(objArrK, i5, it);
        for (int i9 = 1; i9 < i4; i9++) {
            Object[] objArrM2 = m();
            d(objArrM2, 0, it);
            objArr2[i9] = objArrM2;
        }
        d(objArr3, 0, it);
    }

    public final int E() {
        int i2 = this.f869k;
        return i2 <= 32 ? i2 : i2 - ((i2 - 1) & (-32));
    }

    @Override // p028k1.g
    public final int a() {
        return this.f869k;
    }

    @Override // java.util.AbstractList, java.util.List
    public final void add(int i2, Object obj) {
        w.n(i2, a());
        if (i2 == a()) {
            add(obj);
            return;
        }
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i2 >= iB) {
            h(this.f867i, i2 - iB, obj);
            return;
        }
        A0.i iVar = new A0.i(5, (Object) null);
        Object[] objArr = this.f867i;
        w1.i.b(objArr);
        h(g(objArr, this.f865g, i2, obj, iVar), 0, iVar.f33e);
    }

    @Override // java.util.AbstractList, java.util.List
    public final boolean addAll(int i2, Collection collection) {
        Object[] objArrM;
        w.n(i2, this.f869k);
        if (i2 == this.f869k) {
            return addAll(collection);
        }
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int i3 = (i2 >> 5) << 5;
        int size = ((collection.size() + (this.f869k - i3)) - 1) / 32;
        if (size == 0) {
            int i4 = i2 & 31;
            int size2 = ((collection.size() + i2) - 1) & 31;
            Object[] objArr = this.f868j;
            Object[] objArrK = k(objArr);
            k.b0(objArr, objArrK, size2 + 1, i4, E());
            d(objArrK, i4, collection.iterator());
            this.f868j = objArrK;
            this.f869k = collection.size() + this.f869k;
            return true;
        }
        Object[][] objArr2 = new Object[size][];
        int iE = E();
        int size3 = collection.size() + this.f869k;
        if (size3 > 32) {
            size3 -= (size3 - 1) & (-32);
        }
        if (i2 >= B()) {
            objArrM = m();
            D(collection, i2, this.f868j, iE, objArr2, size, objArrM);
        } else if (size3 > iE) {
            int i5 = size3 - iE;
            objArrM = l(this.f868j, i5);
            f(collection, i2, i5, objArr2, size, objArrM);
        } else {
            Object[] objArr3 = this.f868j;
            objArrM = m();
            int i6 = iE - size3;
            k.b0(objArr3, objArrM, 0, i6, iE);
            int i7 = 32 - i6;
            Object[] objArrL = l(this.f868j, i7);
            int i8 = size - 1;
            objArr2[i8] = objArrL;
            f(collection, i2, i7, objArr2, i8, objArrL);
        }
        this.f867i = s(this.f867i, i3, objArr2);
        this.f868j = objArrM;
        this.f869k = collection.size() + this.f869k;
        return true;
    }

    @Override // p028k1.g
    public final Object b(int i2) {
        w.m(i2, a());
        ((AbstractList) this).modCount++;
        int iB = B();
        if (i2 >= iB) {
            return A(this.f867i, iB, this.f865g, i2 - iB);
        }
        A0.i iVar = new A0.i(5, this.f868j[0]);
        Object[] objArr = this.f867i;
        w1.i.b(objArr);
        A(z(objArr, this.f865g, i2, iVar), iB, this.f865g, 0);
        return iVar.f33e;
    }

    public final c c() {
        c eVar;
        Object[] objArr = this.f867i;
        if (objArr == this.f864e && this.f868j == this.f) {
            eVar = this.f863d;
        } else {
            this.f866h = new J.b();
            this.f864e = objArr;
            Object[] objArr2 = this.f868j;
            this.f = objArr2;
            if (objArr != null) {
                eVar = new e(objArr, objArr2, this.f869k, this.f865g);
            } else if (objArr2.length == 0) {
                eVar = i.f874e;
            } else {
                Object[] objArrCopyOf = Arrays.copyOf(this.f868j, this.f869k);
                w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
                eVar = new i(objArrCopyOf);
            }
        }
        this.f863d = eVar;
        return eVar;
    }

    public final int e() {
        return ((AbstractList) this).modCount;
    }

    public final void f(Collection collection, int i2, int i3, Object[][] objArr, int i4, Object[] objArr2) {
        if (this.f867i == null) {
            throw new IllegalStateException("root is null");
        }
        int i5 = i2 >> 5;
        a aVarJ = j(B() >> 5);
        int i6 = i4;
        Object[] objArrL = objArr2;
        while (aVarJ.f856d - 1 != i5) {
            Object[] objArr3 = (Object[]) aVarJ.previous();
            k.b0(objArr3, objArrL, 0, 32 - i3, 32);
            objArrL = l(objArr3, i3);
            i6--;
            objArr[i6] = objArrL;
        }
        Object[] objArr4 = (Object[]) aVarJ.previous();
        int iB = i4 - (((B() >> 5) - 1) - i5);
        if (iB < i4) {
            objArr2 = objArr[iB];
            w1.i.b(objArr2);
        }
        D(collection, i2, objArr4, 32, objArr, iB, objArr2);
    }

    public final Object[] g(Object[] objArr, int i2, int i3, Object obj, A0.i iVar) {
        Object obj2;
        int iF = p004b0.c.F(i3, i2);
        if (i2 == 0) {
            iVar.f33e = objArr[31];
            Object[] objArrK = k(objArr);
            k.b0(objArr, objArrK, iF + 1, iF, 31);
            objArrK[iF] = obj;
            return objArrK;
        }
        Object[] objArrK2 = k(objArr);
        int i4 = i2 - 5;
        Object obj3 = objArrK2[iF];
        w1.i.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrK2[iF] = g((Object[]) obj3, i4, i3, obj, iVar);
        while (true) {
            iF++;
            if (iF >= 32 || (obj2 = objArrK2[iF]) == null) {
                break;
            }
            objArrK2[iF] = g((Object[]) obj2, i4, 0, iVar.f33e, iVar);
        }
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        w.m(i2, a());
        if (B() <= i2) {
            objArr = this.f868j;
        } else {
            Object[] objArr2 = this.f867i;
            w1.i.b(objArr2);
            for (int i3 = this.f865g; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[p004b0.c.F(i2, i3)];
                w1.i.c(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i2 & 31];
    }

    public final void h(Object[] objArr, int i2, Object obj) {
        int iE = E();
        Object[] objArrK = k(this.f868j);
        if (iE < 32) {
            k.b0(this.f868j, objArrK, i2 + 1, i2, iE);
            objArrK[i2] = obj;
            this.f867i = objArr;
            this.f868j = objArrK;
            this.f869k++;
            return;
        }
        Object[] objArr2 = this.f868j;
        Object obj2 = objArr2[31];
        k.b0(objArr2, objArrK, i2 + 1, i2, 31);
        objArrK[i2] = obj;
        t(objArr, objArrK, n(obj2));
    }

    public final boolean i(Object[] objArr) {
        return objArr.length == 33 && objArr[32] == this.f866h;
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return listIterator(0);
    }

    public final a j(int i2) {
        Object[] objArr = this.f867i;
        if (objArr == null) {
            throw new IllegalStateException("Invalid root");
        }
        int iB = B() >> 5;
        w.n(i2, iB);
        int i3 = this.f865g;
        return i3 == 0 ? new d(i2, objArr) : new j(objArr, i2, iB, i3 / 5);
    }

    public final Object[] k(Object[] objArr) {
        if (objArr == null) {
            return m();
        }
        if (i(objArr)) {
            return objArr;
        }
        Object[] objArrM = m();
        int length = objArr.length;
        if (length > 32) {
            length = 32;
        }
        k.d0(objArr, objArrM, 0, length, 6);
        return objArrM;
    }

    public final Object[] l(Object[] objArr, int i2) {
        if (i(objArr)) {
            k.b0(objArr, objArr, i2, 0, 32 - i2);
            return objArr;
        }
        Object[] objArrM = m();
        k.b0(objArr, objArrM, i2, 0, 32 - i2);
        return objArrM;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i2) {
        w.n(i2, this.f869k);
        return new h(this, i2);
    }

    public final Object[] m() {
        Object[] objArr = new Object[33];
        objArr[32] = this.f866h;
        return objArr;
    }

    public final Object[] n(Object obj) {
        Object[] objArr = new Object[33];
        objArr[0] = obj;
        objArr[32] = this.f866h;
        return objArr;
    }

    public final Object[] o(Object[] objArr, int i2, int i3) {
        if (!(i3 >= 0)) {
            C0006d.M("shift should be positive");
            throw null;
        }
        if (i3 == 0) {
            return objArr;
        }
        int iF = p004b0.c.F(i2, i3);
        Object obj = objArr[iF];
        w1.i.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object objO = o((Object[]) obj, i2, i3 - 5);
        if (iF < 31) {
            int i4 = iF + 1;
            if (objArr[i4] != null) {
                if (i(objArr)) {
                    Arrays.fill(objArr, i4, 32, (Object) null);
                }
                Object[] objArrM = m();
                k.b0(objArr, objArrM, 0, 0, i4);
                objArr = objArrM;
            }
        }
        if (objO == objArr[iF]) {
            return objArr;
        }
        Object[] objArrK = k(objArr);
        objArrK[iF] = objO;
        return objArrK;
    }

    public final Object[] p(Object[] objArr, int i2, int i3, A0.i iVar) {
        Object[] objArrP;
        int iF = p004b0.c.F(i3 - 1, i2);
        if (i2 == 5) {
            iVar.f33e = objArr[iF];
            objArrP = null;
        } else {
            Object obj = objArr[iF];
            w1.i.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrP = p((Object[]) obj, i2 - 5, i3, iVar);
        }
        if (objArrP == null && iF == 0) {
            return null;
        }
        Object[] objArrK = k(objArr);
        objArrK[iF] = objArrP;
        return objArrK;
    }

    public final void q(Object[] objArr, int i2, int i3) {
        Object obj = null;
        if (i3 == 0) {
            this.f867i = null;
            if (objArr == null) {
                objArr = new Object[0];
            }
            this.f868j = objArr;
            this.f869k = i2;
            this.f865g = i3;
            return;
        }
        A0.i iVar = new A0.i(5, obj);
        w1.i.b(objArr);
        Object[] objArrP = p(objArr, i3, i2, iVar);
        w1.i.b(objArrP);
        Object obj2 = iVar.f33e;
        w1.i.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        this.f868j = (Object[]) obj2;
        this.f869k = i2;
        if (objArrP[1] == null) {
            this.f867i = (Object[]) objArrP[0];
            this.f865g = i3 - 5;
        } else {
            this.f867i = objArrP;
            this.f865g = i3;
        }
    }

    public final Object[] r(Object[] objArr, int i2, int i3, Iterator it) {
        if (!it.hasNext()) {
            C0006d.M("invalid buffersIterator");
            throw null;
        }
        if (!(i3 >= 0)) {
            C0006d.M("negative shift");
            throw null;
        }
        if (i3 == 0) {
            return (Object[]) it.next();
        }
        Object[] objArrK = k(objArr);
        int iF = p004b0.c.F(i2, i3);
        int i4 = i3 - 5;
        objArrK[iF] = r((Object[]) objArrK[iF], i2, i4, it);
        while (true) {
            iF++;
            if (iF >= 32 || !it.hasNext()) {
                break;
            }
            objArrK[iF] = r((Object[]) objArrK[iF], 0, i4, it);
        }
        return objArrK;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean removeAll(Collection collection) {
        return y(new b(1, collection));
    }

    public final Object[] s(Object[] objArr, int i2, Object[][] objArr2) {
        p028k1.b bVarG = w1.i.g(objArr2);
        int i3 = i2 >> 5;
        int i4 = this.f865g;
        Object[] objArrR = i3 < (1 << i4) ? r(objArr, i2, i4, bVarG) : k(objArr);
        while (bVarG.hasNext()) {
            this.f865g += 5;
            objArrR = n(objArrR);
            int i5 = this.f865g;
            r(objArrR, 1 << i5, i5, bVarG);
        }
        return objArrR;
    }

    @Override // java.util.AbstractList, java.util.List
    public final Object set(int i2, Object obj) {
        w.m(i2, a());
        if (B() > i2) {
            A0.i iVar = new A0.i(5, (Object) null);
            Object[] objArr = this.f867i;
            w1.i.b(objArr);
            this.f867i = C(objArr, this.f865g, i2, obj, iVar);
            return iVar.f33e;
        }
        Object[] objArrK = k(this.f868j);
        if (objArrK != this.f868j) {
            ((AbstractList) this).modCount++;
        }
        int i3 = i2 & 31;
        Object obj2 = objArrK[i3];
        objArrK[i3] = obj;
        this.f868j = objArrK;
        return obj2;
    }

    public final void t(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i2 = this.f869k;
        int i3 = i2 >> 5;
        int i4 = this.f865g;
        if (i3 > (1 << i4)) {
            this.f867i = u(this.f865g + 5, n(objArr), objArr2);
            this.f868j = objArr3;
            this.f865g += 5;
            this.f869k++;
            return;
        }
        if (objArr == null) {
            this.f867i = objArr2;
            this.f868j = objArr3;
            this.f869k = i2 + 1;
        } else {
            this.f867i = u(i4, objArr, objArr2);
            this.f868j = objArr3;
            this.f869k++;
        }
    }

    public final Object[] u(int i2, Object[] objArr, Object[] objArr2) {
        int iF = p004b0.c.F(a() - 1, i2);
        Object[] objArrK = k(objArr);
        if (i2 == 5) {
            objArrK[iF] = objArr2;
        } else {
            objArrK[iF] = u(i2 - 5, (Object[]) objArrK[iF], objArr2);
        }
        return objArrK;
    }

    public final int v(v1.c cVar, Object[] objArr, int i2, int i3, A0.i iVar, ArrayList arrayList, ArrayList arrayList2) {
        if (i(objArr)) {
            arrayList.add(objArr);
        }
        Object obj = iVar.f33e;
        w1.i.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr2 = (Object[]) obj;
        Object[] objArrM = objArr2;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj2 = objArr[i4];
            if (!((Boolean) cVar.j(obj2)).booleanValue()) {
                if (i3 == 32) {
                    objArrM = !arrayList.isEmpty() ? (Object[]) arrayList.remove(arrayList.size() - 1) : m();
                    i3 = 0;
                }
                objArrM[i3] = obj2;
                i3++;
            }
        }
        iVar.f33e = objArrM;
        if (objArr2 != objArrM) {
            arrayList2.add(objArr2);
        }
        return i3;
    }

    public final int w(v1.c cVar, Object[] objArr, int i2, A0.i iVar) {
        Object[] objArrK = objArr;
        int i3 = i2;
        boolean z2 = false;
        for (int i4 = 0; i4 < i2; i4++) {
            Object obj = objArr[i4];
            if (((Boolean) cVar.j(obj)).booleanValue()) {
                if (!z2) {
                    objArrK = k(objArr);
                    z2 = true;
                    i3 = i4;
                }
            } else if (z2) {
                objArrK[i3] = obj;
                i3++;
            }
        }
        iVar.f33e = objArrK;
        return i3;
    }

    public final int x(v1.c cVar, int i2, A0.i iVar) {
        int iW = w(cVar, this.f868j, i2, iVar);
        if (iW == i2) {
            return i2;
        }
        Object obj = iVar.f33e;
        w1.i.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr = (Object[]) obj;
        Arrays.fill(objArr, iW, i2, (Object) null);
        this.f868j = objArr;
        this.f869k -= i2 - iW;
        return iW;
    }

    /* JADX WARN: Code duplicated, block: B:6:0x001b  */
    public final boolean y(v1.c cVar) {
        Object[] objArrR;
        int i2;
        int iE = E();
        Object[] objArrO = null;
        A0.i iVar = new A0.i(5, objArrO);
        boolean z2 = false;
        if (this.f867i != null) {
            a aVarJ = j(0);
            int i3 = 32;
            int iW = 32;
            while (iW == 32 && aVarJ.hasNext()) {
                iW = w(cVar, (Object[]) aVarJ.next(), 32, iVar);
            }
            if (iW == 32) {
                int iX = x(cVar, iE, iVar);
                if (iX == 0) {
                    q(this.f867i, this.f869k, this.f865g);
                }
                if (iX != iE) {
                    z2 = true;
                }
            } else {
                int i4 = (aVarJ.f856d - 1) << 5;
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                int iV = iW;
                while (aVarJ.hasNext()) {
                    iV = v(cVar, (Object[]) aVarJ.next(), 32, iV, iVar, arrayList2, arrayList);
                    i4 = i4;
                    i3 = i3;
                }
                int i5 = i4;
                int iV2 = v(cVar, this.f868j, iE, iV, iVar, arrayList2, arrayList);
                Object obj = iVar.f33e;
                w1.i.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                Object[] objArr = (Object[]) obj;
                Arrays.fill(objArr, iV2, i3, (Object) null);
                if (arrayList.isEmpty()) {
                    objArrR = this.f867i;
                    w1.i.b(objArrR);
                } else {
                    objArrR = r(this.f867i, i5, this.f865g, arrayList.iterator());
                }
                int size = i5 + (arrayList.size() << 5);
                if ((size & 31) != 0) {
                    C0006d.M("invalid size");
                    throw null;
                }
                if (size == 0) {
                    this.f865g = 0;
                } else {
                    int i6 = size - 1;
                    while (true) {
                        i2 = this.f865g;
                        if ((i6 >> i2) != 0) {
                            break;
                        }
                        this.f865g = i2 - 5;
                        Object[] objArr2 = objArrR[0];
                        w1.i.c(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                        objArrR = objArr2;
                    }
                    objArrO = o(objArrR, i6, i2);
                }
                this.f867i = objArrO;
                this.f868j = objArr;
                this.f869k = size + iV2;
                z2 = true;
            }
        } else if (x(cVar, iE, iVar) != iE) {
            z2 = true;
        }
        if (z2) {
            ((AbstractList) this).modCount++;
        }
        return z2;
    }

    public final Object[] z(Object[] objArr, int i2, int i3, A0.i iVar) {
        int iF = p004b0.c.F(i3, i2);
        if (i2 == 0) {
            Object obj = objArr[iF];
            Object[] objArrK = k(objArr);
            k.b0(objArr, objArrK, iF, iF + 1, 32);
            objArrK[31] = iVar.f33e;
            iVar.f33e = obj;
            return objArrK;
        }
        int iF2 = objArr[31] == null ? p004b0.c.F(B() - 1, i2) : 31;
        Object[] objArrK2 = k(objArr);
        int i4 = i2 - 5;
        int i5 = iF + 1;
        if (i5 <= iF2) {
            while (true) {
                Object obj2 = objArrK2[iF2];
                w1.i.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrK2[iF2] = z((Object[]) obj2, i4, 0, iVar);
                if (iF2 == i5) {
                    break;
                }
                iF2--;
            }
        }
        Object obj3 = objArrK2[iF];
        w1.i.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrK2[iF] = z((Object[]) obj3, i4, i3, iVar);
        return objArrK2;
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator() {
        return listIterator(0);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean add(Object obj) {
        ((AbstractList) this).modCount++;
        int iE = E();
        if (iE < 32) {
            Object[] objArrK = k(this.f868j);
            objArrK[iE] = obj;
            this.f868j = objArrK;
            this.f869k = a() + 1;
        } else {
            t(this.f867i, this.f868j, n(obj));
        }
        return true;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        if (collection.isEmpty()) {
            return false;
        }
        ((AbstractList) this).modCount++;
        int iE = E();
        Iterator it = collection.iterator();
        if (32 - iE >= collection.size()) {
            Object[] objArrK = k(this.f868j);
            d(objArrK, iE, it);
            this.f868j = objArrK;
            this.f869k = collection.size() + this.f869k;
        } else {
            int size = ((collection.size() + iE) - 1) / 32;
            Object[][] objArr = new Object[size][];
            Object[] objArrK2 = k(this.f868j);
            d(objArrK2, iE, it);
            objArr[0] = objArrK2;
            for (int i2 = 1; i2 < size; i2++) {
                Object[] objArrM = m();
                d(objArrM, 0, it);
                objArr[i2] = objArrM;
            }
            this.f867i = s(this.f867i, B(), objArr);
            Object[] objArrM2 = m();
            d(objArrM2, 0, it);
            this.f868j = objArrM2;
            this.f869k = collection.size() + this.f869k;
        }
        return true;
    }
}
