package p028k1;

import java.util.Arrays;
import p000a.a;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public abstract class k extends a {
    /* JADX WARN: Code duplicated, block: B:10:0x0015 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:14:? A[RETURN, SYNTHETIC] */
    public static boolean Z(char[] cArr, char c2) {
        i.e(cArr, "<this>");
        int length = cArr.length;
        int i2 = 0;
        while (i2 < length) {
            if (c2 == cArr[i2]) {
                if (i2 >= 0) {
                    return true;
                }
                return false;
            }
            i2++;
        }
        i2 = -1;
        if (i2 >= 0) {
            return true;
        }
        return false;
    }

    public static void a0(int[] iArr, int[] iArr2, int i2, int i3, int i4) {
        i.e(iArr, "<this>");
        i.e(iArr2, "destination");
        System.arraycopy(iArr, i3, iArr2, i2, i4 - i3);
    }

    public static void b0(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        i.e(objArr, "<this>");
        i.e(objArr2, "destination");
        System.arraycopy(objArr, i3, objArr2, i2, i4 - i3);
    }

    public static /* synthetic */ void c0(int[] iArr, int[] iArr2, int i2, int i3, int i4) {
        if ((i4 & 2) != 0) {
            i2 = 0;
        }
        if ((i4 & 8) != 0) {
            i3 = iArr.length;
        }
        a0(iArr, iArr2, i2, 0, i3);
    }

    public static /* synthetic */ void d0(Object[] objArr, Object[] objArr2, int i2, int i3, int i4) {
        if ((i4 & 4) != 0) {
            i2 = 0;
        }
        b0(objArr, objArr2, 0, i2, i3);
    }

    public static Object[] e0(Object[] objArr, int i2, int i3) {
        i.e(objArr, "<this>");
        int length = objArr.length;
        if (i3 <= length) {
            Object[] objArrCopyOfRange = Arrays.copyOfRange(objArr, i2, i3);
            i.d(objArrCopyOfRange, "copyOfRange(...)");
            return objArrCopyOfRange;
        }
        throw new IndexOutOfBoundsException("toIndex (" + i3 + ") is greater than size (" + length + ").");
    }

    public static void f0(Object[] objArr, int i2, int i3) {
        i.e(objArr, "<this>");
        Arrays.fill(objArr, i2, i3, (Object) null);
    }

    public static void g0(long[] jArr) {
        int length = jArr.length;
        i.e(jArr, "<this>");
        Arrays.fill(jArr, 0, length, -9187201950435737472L);
    }

    public static Object h0(Object[] objArr, int i2) {
        i.e(objArr, "<this>");
        if (i2 < 0 || i2 >= objArr.length) {
            return null;
        }
        return objArr[i2];
    }

    public static int i0(Object[] objArr, Object obj) {
        i.e(objArr, "<this>");
        int i2 = 0;
        if (obj == null) {
            int length = objArr.length;
            while (i2 < length) {
                if (objArr[i2] == null) {
                    return i2;
                }
                i2++;
            }
            return -1;
        }
        int length2 = objArr.length;
        while (i2 < length2) {
            if (obj.equals(objArr[i2])) {
                return i2;
            }
            i2++;
        }
        return -1;
    }
}
