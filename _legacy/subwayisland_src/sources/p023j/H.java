package p023j;

import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import p026k.a;
import p028k1.k;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public class H {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int[] f2946d = a.f3284a;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public Object[] f2947e = a.f3286c;
    public int f;

    public final int a(Object obj) {
        int i2 = this.f * 2;
        Object[] objArr = this.f2947e;
        if (obj == null) {
            for (int i3 = 1; i3 < i2; i3 += 2) {
                if (objArr[i3] == null) {
                    return i3 >> 1;
                }
            }
            return -1;
        }
        for (int i4 = 1; i4 < i2; i4 += 2) {
            if (obj.equals(objArr[i4])) {
                return i4 >> 1;
            }
        }
        return -1;
    }

    public final int b(int i2, Object obj) {
        int i3 = this.f;
        if (i3 == 0) {
            return -1;
        }
        int iA = a.a(this.f2946d, i3, i2);
        if (iA < 0 || i.a(obj, this.f2947e[iA << 1])) {
            return iA;
        }
        int i4 = iA + 1;
        while (i4 < i3 && this.f2946d[i4] == i2) {
            if (i.a(obj, this.f2947e[i4 << 1])) {
                return i4;
            }
            i4++;
        }
        for (int i5 = iA - 1; i5 >= 0 && this.f2946d[i5] == i2; i5--) {
            if (i.a(obj, this.f2947e[i5 << 1])) {
                return i5;
            }
        }
        return ~i4;
    }

    public final int c(Object obj) {
        return obj == null ? d() : b(obj.hashCode(), obj);
    }

    public final void clear() {
        if (this.f > 0) {
            this.f2946d = a.f3284a;
            this.f2947e = a.f3286c;
            this.f = 0;
        }
        if (this.f > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return c(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return a(obj) >= 0;
    }

    public final int d() {
        int i2 = this.f;
        if (i2 == 0) {
            return -1;
        }
        int iA = a.a(this.f2946d, i2, 0);
        if (iA < 0 || this.f2947e[iA << 1] == null) {
            return iA;
        }
        int i3 = iA + 1;
        while (i3 < i2 && this.f2946d[i3] == 0) {
            if (this.f2947e[i3 << 1] == null) {
                return i3;
            }
            i3++;
        }
        for (int i4 = iA - 1; i4 >= 0 && this.f2946d[i4] == 0; i4--) {
            if (this.f2947e[i4 << 1] == null) {
                return i4;
            }
        }
        return ~i3;
    }

    public final Object e(int i2) {
        boolean z2 = false;
        if (i2 >= 0 && i2 < this.f) {
            z2 = true;
        }
        if (z2) {
            return this.f2947e[i2 << 1];
        }
        a.c("Expected index to be within 0..size()-1, but was " + i2);
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof H) {
                int i2 = this.f;
                if (i2 != ((H) obj).f) {
                    return false;
                }
                H h2 = (H) obj;
                for (int i3 = 0; i3 < i2; i3++) {
                    Object objE = e(i3);
                    Object objH = h(i3);
                    Object obj2 = h2.get(objE);
                    if (objH == null) {
                        if (obj2 != null || !h2.containsKey(objE)) {
                            return false;
                        }
                    } else if (!objH.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            }
            if (!(obj instanceof Map) || this.f != ((Map) obj).size()) {
                return false;
            }
            int i4 = this.f;
            for (int i5 = 0; i5 < i4; i5++) {
                Object objE2 = e(i5);
                Object objH2 = h(i5);
                Object obj3 = ((Map) obj).get(objE2);
                if (objH2 == null) {
                    if (obj3 != null || !((Map) obj).containsKey(objE2)) {
                        return false;
                    }
                } else if (!objH2.equals(obj3)) {
                    return false;
                }
            }
            return true;
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final Object f(int i2) {
        if (!(i2 >= 0 && i2 < this.f)) {
            a.c("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        Object[] objArr = this.f2947e;
        int i3 = i2 << 1;
        Object obj = objArr[i3 + 1];
        int i4 = this.f;
        if (i4 <= 1) {
            clear();
        } else {
            int i5 = i4 - 1;
            int[] iArr = this.f2946d;
            if (iArr.length <= 8 || i4 >= iArr.length / 3) {
                if (i2 < i5) {
                    int i6 = i2 + 1;
                    k.a0(iArr, iArr, i2, i6, i4);
                    Object[] objArr2 = this.f2947e;
                    k.b0(objArr2, objArr2, i3, i6 << 1, i4 << 1);
                }
                Object[] objArr3 = this.f2947e;
                int i7 = i5 << 1;
                objArr3[i7] = null;
                objArr3[i7 + 1] = null;
            } else {
                int i8 = i4 > 8 ? i4 + (i4 >> 1) : 8;
                int[] iArrCopyOf = Arrays.copyOf(iArr, i8);
                i.d(iArrCopyOf, "copyOf(this, newSize)");
                this.f2946d = iArrCopyOf;
                Object[] objArrCopyOf = Arrays.copyOf(this.f2947e, i8 << 1);
                i.d(objArrCopyOf, "copyOf(this, newSize)");
                this.f2947e = objArrCopyOf;
                if (i4 != this.f) {
                    throw new ConcurrentModificationException();
                }
                if (i2 > 0) {
                    k.a0(iArr, this.f2946d, 0, 0, i2);
                    k.b0(objArr, this.f2947e, 0, 0, i3);
                }
                if (i2 < i5) {
                    int i9 = i2 + 1;
                    k.a0(iArr, this.f2946d, i2, i9, i4);
                    k.b0(objArr, this.f2947e, i3, i9 << 1, i4 << 1);
                }
            }
            if (i4 != this.f) {
                throw new ConcurrentModificationException();
            }
            this.f = i5;
        }
        return obj;
    }

    public final Object g(int i2, Object obj) {
        boolean z2 = false;
        if (i2 >= 0 && i2 < this.f) {
            z2 = true;
        }
        if (!z2) {
            a.c("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        int i3 = (i2 << 1) + 1;
        Object[] objArr = this.f2947e;
        Object obj2 = objArr[i3];
        objArr[i3] = obj;
        return obj2;
    }

    public Object get(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return this.f2947e[(iC << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int iC = c(obj);
        return iC >= 0 ? this.f2947e[(iC << 1) + 1] : obj2;
    }

    public final Object h(int i2) {
        boolean z2 = false;
        if (i2 >= 0 && i2 < this.f) {
            z2 = true;
        }
        if (z2) {
            return this.f2947e[(i2 << 1) + 1];
        }
        a.c("Expected index to be within 0..size()-1, but was " + i2);
        throw null;
    }

    public final int hashCode() {
        int[] iArr = this.f2946d;
        Object[] objArr = this.f2947e;
        int i2 = this.f;
        int i3 = 1;
        int i4 = 0;
        int iHashCode = 0;
        while (i4 < i2) {
            Object obj = objArr[i3];
            iHashCode += (obj != null ? obj.hashCode() : 0) ^ iArr[i4];
            i4++;
            i3 += 2;
        }
        return iHashCode;
    }

    public final boolean isEmpty() {
        return this.f <= 0;
    }

    public final Object put(Object obj, Object obj2) {
        int i2 = this.f;
        int iHashCode = obj != null ? obj.hashCode() : 0;
        int iB = obj != null ? b(iHashCode, obj) : d();
        if (iB >= 0) {
            int i3 = (iB << 1) + 1;
            Object[] objArr = this.f2947e;
            Object obj3 = objArr[i3];
            objArr[i3] = obj2;
            return obj3;
        }
        int i4 = ~iB;
        int[] iArr = this.f2946d;
        if (i2 >= iArr.length) {
            int i5 = 8;
            if (i2 >= 8) {
                i5 = (i2 >> 1) + i2;
            } else if (i2 < 4) {
                i5 = 4;
            }
            int[] iArrCopyOf = Arrays.copyOf(iArr, i5);
            i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f2946d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f2947e, i5 << 1);
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f2947e = objArrCopyOf;
            if (i2 != this.f) {
                throw new ConcurrentModificationException();
            }
        }
        if (i4 < i2) {
            int[] iArr2 = this.f2946d;
            int i6 = i4 + 1;
            k.a0(iArr2, iArr2, i6, i4, i2);
            Object[] objArr2 = this.f2947e;
            k.b0(objArr2, objArr2, i6 << 1, i4 << 1, this.f << 1);
        }
        int i7 = this.f;
        if (i2 == i7) {
            int[] iArr3 = this.f2946d;
            if (i4 < iArr3.length) {
                iArr3[i4] = iHashCode;
                Object[] objArr3 = this.f2947e;
                int i8 = i4 << 1;
                objArr3[i8] = obj;
                objArr3[i8 + 1] = obj2;
                this.f = i7 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int iC = c(obj);
        if (iC >= 0) {
            return f(iC);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC >= 0) {
            return g(iC, obj2);
        }
        return null;
    }

    public final int size() {
        return this.f;
    }

    public final String toString() {
        if (isEmpty()) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f * 28);
        sb.append('{');
        int i2 = this.f;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object objE = e(i3);
            if (objE != sb) {
                sb.append(objE);
            } else {
                sb.append("(this Map)");
            }
            sb.append('=');
            Object objH = h(i3);
            if (objH != sb) {
                sb.append(objH);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }

    public final boolean remove(Object obj, Object obj2) {
        int iC = c(obj);
        if (iC < 0 || !i.a(obj2, h(iC))) {
            return false;
        }
        f(iC);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int iC = c(obj);
        if (iC < 0 || !i.a(obj2, h(iC))) {
            return false;
        }
        g(iC, obj3);
        return true;
    }
}
