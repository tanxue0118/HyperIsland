package G;

import C.C0006d;
import java.util.Arrays;
import java.util.ListIterator;
import p028k1.k;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class e extends c {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final Object[] f860d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Object[] f861e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int f862g;

    public e(Object[] objArr, Object[] objArr2, int i2, int i3) {
        this.f860d = objArr;
        this.f861e = objArr2;
        this.f = i2;
        this.f862g = i3;
        if (a() > 32) {
            int length = objArr2.length;
            return;
        }
        C0006d.M("Trie-based persistent vector should have at least 33 elements, got " + a());
        throw null;
    }

    public static Object[] i(Object[] objArr, int i2, int i3, Object obj, A0.i iVar) {
        Object[] objArrCopyOf;
        int iF = p004b0.c.F(i3, i2);
        if (i2 == 0) {
            if (iF == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
            }
            k.b0(objArr, objArrCopyOf, iF + 1, iF, 31);
            iVar.f33e = objArr[31];
            objArrCopyOf[iF] = obj;
            return objArrCopyOf;
        }
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        w1.i.d(objArrCopyOf2, "copyOf(this, newSize)");
        int i4 = i2 - 5;
        Object obj2 = objArr[iF];
        w1.i.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iF] = i((Object[]) obj2, i4, i3, obj, iVar);
        while (true) {
            iF++;
            if (iF >= 32 || objArrCopyOf2[iF] == null) {
                break;
            }
            Object obj3 = objArr[iF];
            w1.i.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf2[iF] = i((Object[]) obj3, i4, 0, iVar.f33e, iVar);
        }
        return objArrCopyOf2;
    }

    public static Object[] k(Object[] objArr, int i2, int i3, A0.i iVar) {
        Object[] objArrK;
        int iF = p004b0.c.F(i3, i2);
        if (i2 == 5) {
            iVar.f33e = objArr[iF];
            objArrK = null;
        } else {
            Object obj = objArr[iF];
            w1.i.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrK = k((Object[]) obj, i2 - 5, i3, iVar);
        }
        if (objArrK == null && iF == 0) {
            return null;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[iF] = objArrK;
        return objArrCopyOf;
    }

    public static Object[] q(Object[] objArr, int i2, int i3, Object obj) {
        int iF = p004b0.c.F(i3, i2);
        Object[] objArrCopyOf = Arrays.copyOf(objArr, 32);
        w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
        if (i2 == 0) {
            objArrCopyOf[iF] = obj;
        } else {
            Object obj2 = objArrCopyOf[iF];
            w1.i.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArrCopyOf[iF] = q((Object[]) obj2, i2 - 5, i3, obj);
        }
        return objArrCopyOf;
    }

    @Override // p028k1.a
    public final int a() {
        return this.f;
    }

    @Override // G.c
    public final c b(int i2, Object obj) {
        int i3 = this.f;
        w.n(i2, i3);
        if (i2 == i3) {
            return c(obj);
        }
        int iP = p();
        Object[] objArr = this.f860d;
        if (i2 >= iP) {
            return j(objArr, i2 - iP, obj);
        }
        A0.i iVar = new A0.i(5, (Object) null);
        return j(i(objArr, this.f862g, i2, obj, iVar), 0, iVar.f33e);
    }

    @Override // G.c
    public final c c(Object obj) {
        int iP = p();
        int i2 = this.f;
        int i3 = i2 - iP;
        Object[] objArr = this.f860d;
        Object[] objArr2 = this.f861e;
        if (i3 >= 32) {
            Object[] objArr3 = new Object[32];
            objArr3[0] = obj;
            return l(objArr, objArr2, objArr3);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i3] = obj;
        return new e(objArr, objArrCopyOf, i2 + 1, this.f862g);
    }

    @Override // G.c
    public final f e() {
        return new f(this, this.f860d, this.f861e, this.f862g);
    }

    @Override // G.c
    public final c f(b bVar) {
        f fVar = new f(this, this.f860d, this.f861e, this.f862g);
        fVar.y(bVar);
        return fVar.c();
    }

    @Override // G.c
    public final c g(int i2) {
        w.m(i2, this.f);
        int iP = p();
        Object[] objArr = this.f860d;
        int i3 = this.f862g;
        if (i2 >= iP) {
            return o(objArr, iP, i3, i2 - iP);
        }
        return o(n(objArr, i3, i2, new A0.i(5, this.f861e[0])), iP, i3, 0);
    }

    @Override // java.util.List
    public final Object get(int i2) {
        Object[] objArr;
        w.m(i2, a());
        if (p() <= i2) {
            objArr = this.f861e;
        } else {
            Object[] objArr2 = this.f860d;
            for (int i3 = this.f862g; i3 > 0; i3 -= 5) {
                Object[] objArr3 = objArr2[p004b0.c.F(i2, i3)];
                w1.i.c(objArr3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArr2 = objArr3;
            }
            objArr = objArr2;
        }
        return objArr[i2 & 31];
    }

    @Override // G.c
    public final c h(int i2, Object obj) {
        int i3 = this.f;
        w.m(i2, i3);
        int iP = p();
        Object[] objArr = this.f860d;
        Object[] objArr2 = this.f861e;
        int i4 = this.f862g;
        if (iP > i2) {
            return new e(q(objArr, i4, i2, obj), objArr2, i3, i4);
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
        objArrCopyOf[i2 & 31] = obj;
        return new e(objArr, objArrCopyOf, i3, i4);
    }

    public final e j(Object[] objArr, int i2, Object obj) {
        int iP = p();
        int i3 = this.f;
        int i4 = i3 - iP;
        Object[] objArr2 = this.f861e;
        Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
        w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
        if (i4 < 32) {
            k.b0(objArr2, objArrCopyOf, i2 + 1, i2, i4);
            objArrCopyOf[i2] = obj;
            return new e(objArr, objArrCopyOf, i3 + 1, this.f862g);
        }
        Object obj2 = objArr2[31];
        k.b0(objArr2, objArrCopyOf, i2 + 1, i2, i4 - 1);
        objArrCopyOf[i2] = obj;
        Object[] objArr3 = new Object[32];
        objArr3[0] = obj2;
        return l(objArr, objArrCopyOf, objArr3);
    }

    public final e l(Object[] objArr, Object[] objArr2, Object[] objArr3) {
        int i2 = this.f;
        int i3 = i2 >> 5;
        int i4 = this.f862g;
        if (i3 <= (1 << i4)) {
            return new e(m(i4, objArr, objArr2), objArr3, i2 + 1, i4);
        }
        Object[] objArr4 = new Object[32];
        objArr4[0] = objArr;
        int i5 = i4 + 5;
        return new e(m(i5, objArr4, objArr2), objArr3, i2 + 1, i5);
    }

    @Override // p028k1.e, java.util.List
    public final ListIterator listIterator(int i2) {
        w.n(i2, this.f);
        return new g(this.f860d, this.f861e, i2, this.f, (this.f862g / 5) + 1);
    }

    public final Object[] m(int i2, Object[] objArr, Object[] objArr2) {
        Object[] objArrCopyOf;
        int iF = p004b0.c.F(a() - 1, i2);
        if (objArr != null) {
            objArrCopyOf = Arrays.copyOf(objArr, 32);
            w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
        } else {
            objArrCopyOf = new Object[32];
        }
        if (i2 == 5) {
            objArrCopyOf[iF] = objArr2;
        } else {
            objArrCopyOf[iF] = m(i2 - 5, (Object[]) objArrCopyOf[iF], objArr2);
        }
        return objArrCopyOf;
    }

    public final Object[] n(Object[] objArr, int i2, int i3, A0.i iVar) {
        Object[] objArrCopyOf;
        int iF = p004b0.c.F(i3, i2);
        if (i2 == 0) {
            if (iF == 0) {
                objArrCopyOf = new Object[32];
            } else {
                objArrCopyOf = Arrays.copyOf(objArr, 32);
                w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
            }
            k.b0(objArr, objArrCopyOf, iF, iF + 1, 32);
            objArrCopyOf[31] = iVar.f33e;
            iVar.f33e = objArr[iF];
            return objArrCopyOf;
        }
        int iF2 = objArr[31] == null ? p004b0.c.F(p() - 1, i2) : 31;
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr, 32);
        w1.i.d(objArrCopyOf2, "copyOf(this, newSize)");
        int i4 = i2 - 5;
        int i5 = iF + 1;
        if (i5 <= iF2) {
            while (true) {
                Object obj = objArrCopyOf2[iF2];
                w1.i.c(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
                objArrCopyOf2[iF2] = n((Object[]) obj, i4, 0, iVar);
                if (iF2 == i5) {
                    break;
                }
                iF2--;
            }
        }
        Object obj2 = objArrCopyOf2[iF];
        w1.i.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        objArrCopyOf2[iF] = n((Object[]) obj2, i4, i3, iVar);
        return objArrCopyOf2;
    }

    public final c o(Object[] objArr, int i2, int i3, int i4) {
        e eVar;
        int i5 = this.f - i2;
        Object obj = null;
        if (i5 != 1) {
            Object[] objArr2 = this.f861e;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, 32);
            w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
            int i6 = i5 - 1;
            if (i4 < i6) {
                k.b0(objArr2, objArrCopyOf, i4, i4 + 1, i5);
            }
            objArrCopyOf[i6] = null;
            return new e(objArr, objArrCopyOf, (i2 + i5) - 1, i3);
        }
        if (i3 == 0) {
            if (objArr.length == 33) {
                objArr = Arrays.copyOf(objArr, 32);
                w1.i.d(objArr, "copyOf(this, newSize)");
            }
            return new i(objArr);
        }
        A0.i iVar = new A0.i(5, obj);
        Object[] objArrK = k(objArr, i3, i2 - 1, iVar);
        w1.i.b(objArrK);
        Object obj2 = iVar.f33e;
        w1.i.c(obj2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
        Object[] objArr3 = (Object[]) obj2;
        if (objArrK[1] == null) {
            Object obj3 = objArrK[0];
            w1.i.c(obj3, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            eVar = new e((Object[]) obj3, objArr3, i2, i3 - 5);
        } else {
            eVar = new e(objArrK, objArr3, i2, i3);
        }
        return eVar;
    }

    public final int p() {
        return (this.f - 1) & (-32);
    }
}
