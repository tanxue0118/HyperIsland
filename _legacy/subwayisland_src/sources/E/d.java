package E;

import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.RandomAccess;
import p028k1.k;
import p028k1.m;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class d implements RandomAccess {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f706d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public a f707e;
    public int f = 0;

    public d(Object[] objArr) {
        this.f706d = objArr;
    }

    public final void a(int i2, Object obj) {
        i(this.f + 1);
        Object[] objArr = this.f706d;
        int i3 = this.f;
        if (i2 != i3) {
            k.b0(objArr, objArr, i2 + 1, i2, i3);
        }
        objArr[i2] = obj;
        this.f++;
    }

    public final void b(Object obj) {
        i(this.f + 1);
        Object[] objArr = this.f706d;
        int i2 = this.f;
        objArr[i2] = obj;
        this.f = i2 + 1;
    }

    public final void c(int i2, d dVar) {
        if (dVar.j()) {
            return;
        }
        i(this.f + dVar.f);
        Object[] objArr = this.f706d;
        int i3 = this.f;
        if (i2 != i3) {
            k.b0(objArr, objArr, dVar.f + i2, i2, i3);
        }
        k.b0(dVar.f706d, objArr, i2, 0, dVar.f);
        this.f += dVar.f;
    }

    public final void d(int i2, List list) {
        if (list.isEmpty()) {
            return;
        }
        i(list.size() + this.f);
        Object[] objArr = this.f706d;
        if (i2 != this.f) {
            k.b0(objArr, objArr, list.size() + i2, i2, this.f);
        }
        int size = list.size();
        for (int i3 = 0; i3 < size; i3++) {
            objArr[i2 + i3] = list.get(i3);
        }
        this.f = list.size() + this.f;
    }

    public final boolean e(int i2, Collection collection) {
        int i3 = 0;
        if (collection.isEmpty()) {
            return false;
        }
        i(collection.size() + this.f);
        Object[] objArr = this.f706d;
        if (i2 != this.f) {
            k.b0(objArr, objArr, collection.size() + i2, i2, this.f);
        }
        for (Object obj : collection) {
            int i4 = i3 + 1;
            if (i3 < 0) {
                m.a0();
                throw null;
            }
            objArr[i3 + i2] = obj;
            i3 = i4;
        }
        this.f = collection.size() + this.f;
        return true;
    }

    public final List f() {
        a aVar = this.f707e;
        if (aVar != null) {
            return aVar;
        }
        a aVar2 = new a(this);
        this.f707e = aVar2;
        return aVar2;
    }

    public final void g() {
        Object[] objArr = this.f706d;
        int i2 = this.f;
        while (true) {
            i2--;
            if (-1 >= i2) {
                this.f = 0;
                return;
            }
            objArr[i2] = null;
        }
    }

    public final boolean h(Object obj) {
        int i2 = this.f - 1;
        if (i2 >= 0) {
            for (int i3 = 0; !i.a(this.f706d[i3], obj); i3++) {
                if (i3 != i2) {
                }
            }
            return true;
        }
        return false;
    }

    public final void i(int i2) {
        Object[] objArr = this.f706d;
        if (objArr.length < i2) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, Math.max(i2, objArr.length * 2));
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f706d = objArrCopyOf;
        }
    }

    public final boolean j() {
        return this.f == 0;
    }

    public final boolean k() {
        return this.f != 0;
    }

    public final boolean l(Object obj) {
        int i2;
        int i3 = this.f;
        if (i3 <= 0) {
            i2 = -1;
            break;
        }
        Object[] objArr = this.f706d;
        i2 = 0;
        while (!i.a(obj, objArr[i2])) {
            i2++;
            if (i2 >= i3) {
                i2 = -1;
                break;
            }
        }
        if (i2 < 0) {
            return false;
        }
        m(i2);
        return true;
    }

    public final Object m(int i2) {
        Object[] objArr = this.f706d;
        Object obj = objArr[i2];
        int i3 = this.f;
        if (i2 != i3 - 1) {
            k.b0(objArr, objArr, i2, i2 + 1, i3);
        }
        int i4 = this.f - 1;
        this.f = i4;
        objArr[i4] = null;
        return obj;
    }

    public final void n(int i2, int i3) {
        if (i3 > i2) {
            int i4 = this.f;
            if (i3 < i4) {
                Object[] objArr = this.f706d;
                k.b0(objArr, objArr, i2, i3, i4);
            }
            int i5 = this.f;
            int i6 = i5 - (i3 - i2);
            int i7 = i5 - 1;
            if (i6 <= i7) {
                int i8 = i6;
                while (true) {
                    this.f706d[i8] = null;
                    if (i8 == i7) {
                        break;
                    } else {
                        i8++;
                    }
                }
            }
            this.f = i6;
        }
    }

    public final void o(Comparator comparator) {
        Arrays.sort(this.f706d, 0, this.f, comparator);
    }
}
