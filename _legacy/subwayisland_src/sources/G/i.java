package G;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.ListIterator;
import p028k1.k;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class i extends c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final i f874e = new i(new Object[0]);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f875d;

    public i(Object[] objArr) {
        this.f875d = objArr;
    }

    @Override // p028k1.a
    public final int a() {
        return this.f875d.length;
    }

    @Override // G.c
    public final c b(int i2, Object obj) {
        Object[] objArr = this.f875d;
        w.n(i2, objArr.length);
        if (i2 == objArr.length) {
            return c(obj);
        }
        if (objArr.length < 32) {
            Object[] objArr2 = new Object[objArr.length + 1];
            k.d0(objArr, objArr2, 0, i2, 6);
            k.b0(objArr, objArr2, i2 + 1, i2, objArr.length);
            objArr2[i2] = obj;
            return new i(objArr2);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        w1.i.d(objArrCopyOf, "copyOf(this, size)");
        k.b0(objArr, objArrCopyOf, i2 + 1, i2, objArr.length - 1);
        objArrCopyOf[i2] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = objArr[31];
        return new e(objArrCopyOf, objArr3, objArr.length + 1, 0);
    }

    @Override // G.c
    public final c c(Object obj) {
        Object[] objArr = this.f875d;
        if (objArr.length >= 32) {
            Object[] objArr2 = new Object[32];
            objArr2[0] = obj;
            return new e(objArr, objArr2, objArr.length + 1, 0);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length + 1);
        w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[objArr.length] = obj;
        return new i(objArrCopyOf);
    }

    @Override // G.c
    public final c d(Collection collection) {
        Object[] objArr = this.f875d;
        if (collection.size() + objArr.length > 32) {
            f fVarE = e();
            fVarE.addAll(collection);
            return fVarE.c();
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, collection.size() + objArr.length);
        w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
        int length = objArr.length;
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            objArrCopyOf[length] = it.next();
            length++;
        }
        return new i(objArrCopyOf);
    }

    @Override // G.c
    public final f e() {
        return new f(this, null, this.f875d, 0);
    }

    @Override // G.c
    public final c f(b bVar) {
        Object[] objArr = this.f875d;
        int length = objArr.length;
        int length2 = objArr.length;
        Object[] objArrCopyOf = objArr;
        boolean z2 = false;
        for (int i2 = 0; i2 < length2; i2++) {
            Object obj = objArr[i2];
            if (((Boolean) bVar.j(obj)).booleanValue()) {
                if (!z2) {
                    objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
                    w1.i.d(objArrCopyOf, "copyOf(this, size)");
                    z2 = true;
                    length = i2;
                }
            } else if (z2) {
                objArrCopyOf[length] = obj;
                length++;
            }
        }
        if (length == objArr.length) {
            return this;
        }
        return length == 0 ? f874e : new i(k.e0(objArrCopyOf, 0, length));
    }

    @Override // G.c
    public final c g(int i2) {
        Object[] objArr = this.f875d;
        w.m(i2, objArr.length);
        if (objArr.length == 1) {
            return f874e;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length - 1);
        w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
        k.b0(objArr, objArrCopyOf, i2, i2 + 1, objArr.length);
        return new i(objArrCopyOf);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        w.m(i2, a());
        return this.f875d[i2];
    }

    @Override // G.c
    public final c h(int i2, Object obj) {
        Object[] objArr = this.f875d;
        w.m(i2, objArr.length);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        w1.i.d(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i2] = obj;
        return new i(objArrCopyOf);
    }

    @Override // p028k1.e, java.util.List
    public final int indexOf(Object obj) {
        return k.i0(this.f875d, obj);
    }

    @Override // p028k1.e, java.util.List
    public final int lastIndexOf(Object obj) {
        Object[] objArr = this.f875d;
        w1.i.e(objArr, "<this>");
        if (obj == null) {
            int length = objArr.length - 1;
            if (length < 0) {
                return -1;
            }
            while (true) {
                int i2 = length - 1;
                if (objArr[length] == null) {
                    return length;
                }
                if (i2 < 0) {
                    return -1;
                }
                length = i2;
            }
        } else {
            int length2 = objArr.length - 1;
            if (length2 < 0) {
                return -1;
            }
            while (true) {
                int i3 = length2 - 1;
                if (obj.equals(objArr[length2])) {
                    return length2;
                }
                if (i3 < 0) {
                    return -1;
                }
                length2 = i3;
            }
        }
    }

    @Override // p028k1.e, java.util.List
    public final ListIterator listIterator(int i2) {
        Object[] objArr = this.f875d;
        w.n(i2, objArr.length);
        return new d(objArr, i2, objArr.length);
    }
}
