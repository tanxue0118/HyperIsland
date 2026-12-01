package H;

import C.C0005c0;
import C.C0006d;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class n {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final n f904e = new n(0, 0, new Object[0], null);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f905a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f906b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final J.b f907c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Object[] f908d;

    public n(int i2, int i3, Object[] objArr, J.b bVar) {
        this.f905a = i2;
        this.f906b = i3;
        this.f907c = bVar;
        this.f908d = objArr;
    }

    public static n j(int i2, Object obj, Object obj2, int i3, Object obj3, Object obj4, int i4, J.b bVar) {
        if (i4 > 30) {
            return new n(0, 0, new Object[]{obj, obj2, obj3, obj4}, bVar);
        }
        int iG = p004b0.c.G(i2, i4);
        int iG2 = p004b0.c.G(i3, i4);
        if (iG != iG2) {
            return new n((1 << iG) | (1 << iG2), 0, iG < iG2 ? new Object[]{obj, obj2, obj3, obj4} : new Object[]{obj3, obj4, obj, obj2}, bVar);
        }
        return new n(0, 1 << iG, new Object[]{j(i2, obj, obj2, i3, obj3, obj4, i4 + 5, bVar)}, bVar);
    }

    public final Object[] a(int i2, int i3, int i4, Object obj, Object obj2, int i5, J.b bVar) {
        Object obj3 = this.f908d[i2];
        n nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, x(i2), i4, obj, obj2, i5 + 5, bVar);
        int iT = t(i3);
        int i6 = iT + 1;
        Object[] objArr = this.f908d;
        Object[] objArr2 = new Object[objArr.length - 1];
        p028k1.k.d0(objArr, objArr2, 0, i2, 6);
        p028k1.k.b0(objArr, objArr2, i2, i2 + 2, i6);
        objArr2[iT - 1] = nVarJ;
        p028k1.k.b0(objArr, objArr2, iT, i6, objArr.length);
        return objArr2;
    }

    public final int b() {
        if (this.f906b == 0) {
            return this.f908d.length / 2;
        }
        int iBitCount = Integer.bitCount(this.f905a);
        int length = this.f908d.length;
        for (int i2 = iBitCount * 2; i2 < length; i2++) {
            iBitCount += s(i2).b();
        }
        return iBitCount;
    }

    public final boolean c(Object obj) {
        B1.b bVarR = p004b0.c.R(p004b0.c.V(0, this.f908d.length));
        int i2 = bVarR.f261d;
        int i3 = bVarR.f262e;
        int i4 = bVarR.f;
        if ((i4 > 0 && i2 <= i3) || (i4 < 0 && i3 <= i2)) {
            while (!w1.i.a(obj, this.f908d[i2])) {
                if (i2 != i3) {
                    i2 += i4;
                }
            }
            return true;
        }
        return false;
    }

    public final boolean d(int i2, int i3, Object obj) {
        int iG = 1 << p004b0.c.G(i2, i3);
        if (h(iG)) {
            return w1.i.a(obj, this.f908d[f(iG)]);
        }
        if (!i(iG)) {
            return false;
        }
        n nVarS = s(t(iG));
        return i3 == 30 ? nVarS.c(obj) : nVarS.d(i2, i3 + 5, obj);
    }

    public final boolean e(n nVar) {
        if (this == nVar) {
            return true;
        }
        if (this.f906b != nVar.f906b || this.f905a != nVar.f905a) {
            return false;
        }
        int length = this.f908d.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.f908d[i2] != nVar.f908d[i2]) {
                return false;
            }
        }
        return true;
    }

    public final int f(int i2) {
        return Integer.bitCount(this.f905a & (i2 - 1)) * 2;
    }

    public final Object g(int i2, int i3, Object obj) {
        int iG = 1 << p004b0.c.G(i2, i3);
        if (h(iG)) {
            int iF = f(iG);
            if (w1.i.a(obj, this.f908d[iF])) {
                return x(iF);
            }
            return null;
        }
        if (!i(iG)) {
            return null;
        }
        n nVarS = s(t(iG));
        if (i3 != 30) {
            return nVarS.g(i2, i3 + 5, obj);
        }
        B1.b bVarR = p004b0.c.R(p004b0.c.V(0, nVarS.f908d.length));
        int i4 = bVarR.f261d;
        int i5 = bVarR.f262e;
        int i6 = bVarR.f;
        if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
            return null;
        }
        while (!w1.i.a(obj, nVarS.f908d[i4])) {
            if (i4 == i5) {
                return null;
            }
            i4 += i6;
        }
        return nVarS.x(i4);
    }

    public final boolean h(int i2) {
        return (this.f905a & i2) != 0;
    }

    public final boolean i(int i2) {
        return (this.f906b & i2) != 0;
    }

    public final n k(int i2, K.c cVar) {
        cVar.getClass();
        cVar.e(cVar.f1292h - 1);
        cVar.f = x(i2);
        Object[] objArr = this.f908d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f907c != cVar.f1289d) {
            return new n(0, 0, p004b0.c.k(objArr, i2), cVar.f1289d);
        }
        this.f908d = p004b0.c.k(objArr, i2);
        return this;
    }

    public final n l(int i2, Object obj, Object obj2, int i3, K.c cVar) {
        n nVarL;
        int iG = 1 << p004b0.c.G(i2, i3);
        boolean zH = h(iG);
        J.b bVar = this.f907c;
        if (zH) {
            int iF = f(iG);
            if (!w1.i.a(obj, this.f908d[iF])) {
                cVar.getClass();
                cVar.e(cVar.f1292h + 1);
                J.b bVar2 = cVar.f1289d;
                if (bVar != bVar2) {
                    return new n(this.f905a ^ iG, this.f906b | iG, a(iF, iG, i2, obj, obj2, i3, bVar2), bVar2);
                }
                this.f908d = a(iF, iG, i2, obj, obj2, i3, bVar2);
                this.f905a ^= iG;
                this.f906b |= iG;
                return this;
            }
            cVar.f = x(iF);
            if (x(iF) == obj2) {
                return this;
            }
            if (bVar == cVar.f1289d) {
                this.f908d[iF + 1] = obj2;
                return this;
            }
            cVar.f1291g++;
            Object[] objArr = this.f908d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            w1.i.d(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new n(this.f905a, this.f906b, objArrCopyOf, cVar.f1289d);
        }
        if (!i(iG)) {
            cVar.getClass();
            cVar.e(cVar.f1292h + 1);
            J.b bVar3 = cVar.f1289d;
            int iF2 = f(iG);
            if (bVar != bVar3) {
                return new n(this.f905a | iG, this.f906b, p004b0.c.i(this.f908d, iF2, obj, obj2), bVar3);
            }
            this.f908d = p004b0.c.i(this.f908d, iF2, obj, obj2);
            this.f905a |= iG;
            return this;
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            B1.b bVarR = p004b0.c.R(p004b0.c.V(0, nVarS.f908d.length));
            int i4 = bVarR.f261d;
            int i5 = bVarR.f262e;
            int i6 = bVarR.f;
            if ((i6 <= 0 || i4 > i5) && (i6 >= 0 || i5 > i4)) {
                cVar.getClass();
                cVar.e(cVar.f1292h + 1);
                nVarL = new n(0, 0, p004b0.c.i(nVarS.f908d, 0, obj, obj2), cVar.f1289d);
            } else {
                while (true) {
                    if (!w1.i.a(obj, nVarS.f908d[i4])) {
                        if (i4 == i5) {
                            break;
                        }
                        i4 += i6;
                    } else {
                        cVar.f = nVarS.x(i4);
                        if (nVarS.f907c == cVar.f1289d) {
                            nVarS.f908d[i4 + 1] = obj2;
                            nVarL = nVarS;
                        } else {
                            cVar.f1291g++;
                            Object[] objArr2 = nVarS.f908d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            w1.i.d(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i4 + 1] = obj2;
                            nVarL = new n(0, 0, objArrCopyOf2, cVar.f1289d);
                        }
                    }
                }
                cVar.getClass();
                cVar.e(cVar.f1292h + 1);
                nVarL = new n(0, 0, p004b0.c.i(nVarS.f908d, 0, obj, obj2), cVar.f1289d);
            }
        } else {
            nVarL = nVarS.l(i2, obj, obj2, i3 + 5, cVar);
        }
        return nVarS == nVarL ? this : r(iT, nVarL, cVar.f1289d);
    }

    public final n m(n nVar, int i2, J.a aVar, K.c cVar) {
        n nVar2;
        Object[] objArr;
        int i3;
        n nVarJ;
        if (this == nVar) {
            aVar.f1208a += b();
            return this;
        }
        int i4 = 0;
        if (i2 > 30) {
            J.b bVar = cVar.f1289d;
            int i5 = nVar.f906b;
            Object[] objArr2 = this.f908d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length + nVar.f908d.length);
            w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
            int length = this.f908d.length;
            B1.b bVarR = p004b0.c.R(p004b0.c.V(0, nVar.f908d.length));
            int i6 = bVarR.f261d;
            int i7 = bVarR.f262e;
            int i8 = bVarR.f;
            if ((i8 > 0 && i6 <= i7) || (i8 < 0 && i7 <= i6)) {
                while (true) {
                    if (c(nVar.f908d[i6])) {
                        aVar.f1208a++;
                    } else {
                        Object[] objArr3 = nVar.f908d;
                        objArrCopyOf[length] = objArr3[i6];
                        objArrCopyOf[length + 1] = objArr3[i6 + 1];
                        length += 2;
                    }
                    if (i6 == i7) {
                        break;
                    }
                    i6 += i8;
                }
            }
            if (length == this.f908d.length) {
                return this;
            }
            if (length == nVar.f908d.length) {
                return nVar;
            }
            if (length == objArrCopyOf.length) {
                return new n(0, 0, objArrCopyOf, bVar);
            }
            Object[] objArrCopyOf2 = Arrays.copyOf(objArrCopyOf, length);
            w1.i.d(objArrCopyOf2, "copyOf(this, newSize)");
            return new n(0, 0, objArrCopyOf2, bVar);
        }
        int i9 = this.f906b | nVar.f906b;
        int i10 = this.f905a;
        int i11 = nVar.f905a;
        int i12 = (i10 ^ i11) & (~i9);
        int i13 = i10 & i11;
        int i14 = i12;
        while (i13 != 0) {
            int iLowestOneBit = Integer.lowestOneBit(i13);
            if (w1.i.a(this.f908d[f(iLowestOneBit)], nVar.f908d[nVar.f(iLowestOneBit)])) {
                i14 |= iLowestOneBit;
            } else {
                i9 |= iLowestOneBit;
            }
            i13 ^= iLowestOneBit;
        }
        if (!((i9 & i14) == 0)) {
            C0006d.N("Check failed.");
            throw null;
        }
        if (w1.i.a(this.f907c, cVar.f1289d) && this.f905a == i14 && this.f906b == i9) {
            nVar2 = this;
        } else {
            nVar2 = new n(i14, i9, new Object[Integer.bitCount(i9) + (Integer.bitCount(i14) * 2)], null);
        }
        int i15 = i9;
        int i16 = 0;
        while (i15 != 0) {
            int iLowestOneBit2 = Integer.lowestOneBit(i15);
            Object[] objArr4 = nVar2.f908d;
            int length2 = (objArr4.length - 1) - i16;
            if (i(iLowestOneBit2)) {
                nVarJ = s(t(iLowestOneBit2));
                if (nVar.i(iLowestOneBit2)) {
                    nVarJ = nVarJ.m(nVar.s(nVar.t(iLowestOneBit2)), i2 + 5, aVar, cVar);
                } else if (nVar.h(iLowestOneBit2)) {
                    int iF = nVar.f(iLowestOneBit2);
                    Object obj = nVar.f908d[iF];
                    Object objX = nVar.x(iF);
                    int i17 = cVar.f1292h;
                    objArr = objArr4;
                    nVarJ = nVarJ.l(obj != null ? obj.hashCode() : i4, obj, objX, i2 + 5, cVar);
                    if (cVar.f1292h == i17) {
                        aVar.f1208a++;
                    }
                    i3 = iLowestOneBit2;
                }
                objArr = objArr4;
                i3 = iLowestOneBit2;
            } else {
                objArr = objArr4;
                i3 = iLowestOneBit2;
                if (nVar.i(i3)) {
                    nVarJ = nVar.s(nVar.t(i3));
                    if (h(i3)) {
                        int iF2 = f(i3);
                        Object obj2 = this.f908d[iF2];
                        int i18 = i2 + 5;
                        if (nVarJ.d(obj2 != null ? obj2.hashCode() : 0, i18, obj2)) {
                            aVar.f1208a++;
                        } else {
                            nVarJ = nVarJ.l(obj2 != null ? obj2.hashCode() : 0, obj2, x(iF2), i18, cVar);
                        }
                    }
                } else {
                    int iF3 = f(i3);
                    Object obj3 = this.f908d[iF3];
                    Object objX2 = x(iF3);
                    int iF4 = nVar.f(i3);
                    Object obj4 = nVar.f908d[iF4];
                    nVarJ = j(obj3 != null ? obj3.hashCode() : 0, obj3, objX2, obj4 != null ? obj4.hashCode() : 0, obj4, nVar.x(iF4), i2 + 5, cVar.f1289d);
                }
            }
            objArr[length2] = nVarJ;
            i16++;
            i15 ^= i3;
            i4 = 0;
        }
        int i19 = 0;
        while (i14 != 0) {
            int iLowestOneBit3 = Integer.lowestOneBit(i14);
            int i20 = i19 * 2;
            if (nVar.h(iLowestOneBit3)) {
                int iF5 = nVar.f(iLowestOneBit3);
                Object[] objArr5 = nVar2.f908d;
                objArr5[i20] = nVar.f908d[iF5];
                objArr5[i20 + 1] = nVar.x(iF5);
                if (h(iLowestOneBit3)) {
                    aVar.f1208a++;
                }
            } else {
                int iF6 = f(iLowestOneBit3);
                Object[] objArr6 = nVar2.f908d;
                objArr6[i20] = this.f908d[iF6];
                objArr6[i20 + 1] = x(iF6);
            }
            i19++;
            i14 ^= iLowestOneBit3;
        }
        if (e(nVar2)) {
            return this;
        }
        return nVar.e(nVar2) ? nVar : nVar2;
    }

    public final n n(int i2, Object obj, int i3, K.c cVar) {
        n nVarN;
        int iG = 1 << p004b0.c.G(i2, i3);
        if (h(iG)) {
            int iF = f(iG);
            return w1.i.a(obj, this.f908d[iF]) ? p(iF, iG, cVar) : this;
        }
        if (!i(iG)) {
            return this;
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            B1.b bVarR = p004b0.c.R(p004b0.c.V(0, nVarS.f908d.length));
            int i4 = bVarR.f261d;
            int i5 = bVarR.f262e;
            int i6 = bVarR.f;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!w1.i.a(obj, nVarS.f908d[i4])) {
                        if (i4 == i5) {
                            nVarN = nVarS;
                            break;
                        }
                        i4 += i6;
                    } else {
                        nVarN = nVarS.k(i4, cVar);
                        break;
                    }
                }
            } else {
                nVarN = nVarS;
                break;
            }
        } else {
            nVarN = nVarS.n(i2, obj, i3 + 5, cVar);
        }
        return q(nVarS, nVarN, iT, iG, cVar.f1289d);
    }

    public final n o(int i2, Object obj, Object obj2, int i3, K.c cVar) {
        n nVarO;
        int iG = 1 << p004b0.c.G(i2, i3);
        if (h(iG)) {
            int iF = f(iG);
            return (w1.i.a(obj, this.f908d[iF]) && w1.i.a(obj2, x(iF))) ? p(iF, iG, cVar) : this;
        }
        if (!i(iG)) {
            return this;
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            B1.b bVarR = p004b0.c.R(p004b0.c.V(0, nVarS.f908d.length));
            int i4 = bVarR.f261d;
            int i5 = bVarR.f262e;
            int i6 = bVarR.f;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!w1.i.a(obj, nVarS.f908d[i4]) || !w1.i.a(obj2, nVarS.x(i4))) {
                        if (i4 == i5) {
                            nVarO = nVarS;
                            break;
                        }
                        i4 += i6;
                    } else {
                        nVarO = nVarS.k(i4, cVar);
                        break;
                    }
                }
            } else {
                nVarO = nVarS;
                break;
            }
        } else {
            nVarO = nVarS.o(i2, obj, obj2, i3 + 5, cVar);
        }
        return q(nVarS, nVarO, iT, iG, cVar.f1289d);
    }

    public final n p(int i2, int i3, K.c cVar) {
        cVar.getClass();
        cVar.e(cVar.f1292h - 1);
        cVar.f = x(i2);
        Object[] objArr = this.f908d;
        if (objArr.length == 2) {
            return null;
        }
        if (this.f907c != cVar.f1289d) {
            return new n(i3 ^ this.f905a, this.f906b, p004b0.c.k(objArr, i2), cVar.f1289d);
        }
        this.f908d = p004b0.c.k(objArr, i2);
        this.f905a ^= i3;
        return this;
    }

    public final n q(n nVar, n nVar2, int i2, int i3, J.b bVar) {
        J.b bVar2 = this.f907c;
        if (nVar2 != null) {
            return (bVar2 == bVar || nVar != nVar2) ? r(i2, nVar2, bVar) : this;
        }
        Object[] objArr = this.f908d;
        if (objArr.length == 1) {
            return null;
        }
        if (bVar2 != bVar) {
            return new n(this.f905a, this.f906b ^ i3, p004b0.c.l(objArr, i2), bVar);
        }
        this.f908d = p004b0.c.l(objArr, i2);
        this.f906b ^= i3;
        return this;
    }

    public final n r(int i2, n nVar, J.b bVar) {
        Object[] objArr = this.f908d;
        if (objArr.length == 1 && nVar.f908d.length == 2 && nVar.f906b == 0) {
            nVar.f905a = this.f906b;
            return nVar;
        }
        if (this.f907c == bVar) {
            objArr[i2] = nVar;
            return this;
        }
        Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
        w1.i.d(objArrCopyOf, "copyOf(this, size)");
        objArrCopyOf[i2] = nVar;
        return new n(this.f905a, this.f906b, objArrCopyOf, bVar);
    }

    public final n s(int i2) {
        Object obj = this.f908d[i2];
        w1.i.c(obj, "null cannot be cast to non-null type androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode<K of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode, V of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableMap.TrieNode>");
        return (n) obj;
    }

    public final int t(int i2) {
        return (this.f908d.length - 1) - Integer.bitCount(this.f906b & (i2 - 1));
    }

    public final m u(int i2, int i3, Object obj, Object obj2) {
        m mVarU;
        int iG = 1 << p004b0.c.G(i2, i3);
        if (h(iG)) {
            int iF = f(iG);
            if (!w1.i.a(obj, this.f908d[iF])) {
                return new m(new n(this.f905a ^ iG, this.f906b | iG, a(iF, iG, i2, obj, obj2, i3, null), null), 1);
            }
            if (x(iF) == obj2) {
                return null;
            }
            Object[] objArr = this.f908d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr, objArr.length);
            w1.i.d(objArrCopyOf, "copyOf(this, size)");
            objArrCopyOf[iF + 1] = obj2;
            return new m(new n(this.f905a, this.f906b, objArrCopyOf, null), 0);
        }
        if (!i(iG)) {
            return new m(new n(this.f905a | iG, this.f906b, p004b0.c.i(this.f908d, f(iG), obj, obj2), null), 1);
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            B1.b bVarR = p004b0.c.R(p004b0.c.V(0, nVarS.f908d.length));
            int i4 = bVarR.f261d;
            int i5 = bVarR.f262e;
            int i6 = bVarR.f;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!w1.i.a(obj, nVarS.f908d[i4])) {
                        if (i4 == i5) {
                            mVarU = new m(new n(0, 0, p004b0.c.i(nVarS.f908d, 0, obj, obj2), null), 1);
                            break;
                        }
                        i4 += i6;
                    } else {
                        if (obj2 != nVarS.x(i4)) {
                            Object[] objArr2 = nVarS.f908d;
                            Object[] objArrCopyOf2 = Arrays.copyOf(objArr2, objArr2.length);
                            w1.i.d(objArrCopyOf2, "copyOf(this, size)");
                            objArrCopyOf2[i4 + 1] = obj2;
                            mVarU = new m(new n(0, 0, objArrCopyOf2, null), 0);
                            break;
                        }
                        mVarU = null;
                        break;
                    }
                }
            } else {
                mVarU = new m(new n(0, 0, p004b0.c.i(nVarS.f908d, 0, obj, obj2), null), 1);
                break;
            }
            if (mVarU == null) {
                return null;
            }
        } else {
            mVarU = nVarS.u(i2, i3 + 5, obj, obj2);
            if (mVarU == null) {
                return null;
            }
        }
        mVarU.f903b = w(iT, iG, (n) mVarU.f903b);
        return mVarU;
    }

    public final n v(int i2, C0005c0 c0005c0, int i3) {
        n nVarV;
        int iG = 1 << p004b0.c.G(i2, i3);
        if (h(iG)) {
            int iF = f(iG);
            if (!w1.i.a(c0005c0, this.f908d[iF])) {
                return this;
            }
            Object[] objArr = this.f908d;
            if (objArr.length == 2) {
                return null;
            }
            return new n(this.f905a ^ iG, this.f906b, p004b0.c.k(objArr, iF), null);
        }
        if (!i(iG)) {
            return this;
        }
        int iT = t(iG);
        n nVarS = s(iT);
        if (i3 == 30) {
            B1.b bVarR = p004b0.c.R(p004b0.c.V(0, nVarS.f908d.length));
            int i4 = bVarR.f261d;
            int i5 = bVarR.f262e;
            int i6 = bVarR.f;
            if ((i6 > 0 && i4 <= i5) || (i6 < 0 && i5 <= i4)) {
                while (true) {
                    if (!w1.i.a(c0005c0, nVarS.f908d[i4])) {
                        if (i4 == i5) {
                            nVarV = nVarS;
                            break;
                        }
                        i4 += i6;
                    } else {
                        Object[] objArr2 = nVarS.f908d;
                        if (objArr2.length != 2) {
                            nVarV = new n(0, 0, p004b0.c.k(objArr2, i4), null);
                            break;
                        }
                        nVarV = null;
                        break;
                    }
                }
            } else {
                nVarV = nVarS;
                break;
            }
        } else {
            nVarV = nVarS.v(i2, c0005c0, i3 + 5);
        }
        if (nVarV != null) {
            return nVarS != nVarV ? w(iT, iG, nVarV) : this;
        }
        Object[] objArr3 = this.f908d;
        if (objArr3.length == 1) {
            return null;
        }
        return new n(this.f905a, this.f906b ^ iG, p004b0.c.l(objArr3, iT), null);
    }

    public final n w(int i2, int i3, n nVar) {
        Object[] objArr = nVar.f908d;
        if (objArr.length != 2 || nVar.f906b != 0) {
            Object[] objArr2 = this.f908d;
            Object[] objArrCopyOf = Arrays.copyOf(objArr2, objArr2.length);
            w1.i.d(objArrCopyOf, "copyOf(this, newSize)");
            objArrCopyOf[i2] = nVar;
            return new n(this.f905a, this.f906b, objArrCopyOf, null);
        }
        if (this.f908d.length == 1) {
            nVar.f905a = this.f906b;
            return nVar;
        }
        int iF = f(i3);
        Object[] objArr3 = this.f908d;
        Object obj = objArr[0];
        Object obj2 = objArr[1];
        Object[] objArrCopyOf2 = Arrays.copyOf(objArr3, objArr3.length + 1);
        w1.i.d(objArrCopyOf2, "copyOf(this, newSize)");
        p028k1.k.b0(objArrCopyOf2, objArrCopyOf2, i2 + 2, i2 + 1, objArr3.length);
        p028k1.k.b0(objArrCopyOf2, objArrCopyOf2, iF + 2, iF, i2);
        objArrCopyOf2[iF] = obj;
        objArrCopyOf2[iF + 1] = obj2;
        return new n(this.f905a ^ i3, this.f906b ^ i3, objArrCopyOf2, null);
    }

    public final Object x(int i2) {
        return this.f908d[i2 + 1];
    }
}
