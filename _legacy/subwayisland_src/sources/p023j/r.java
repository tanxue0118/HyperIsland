package p023j;

import B1.d;
import java.util.Arrays;
import p004b0.c;
import p028k1.k;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int[] f2983a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f2984b;

    public r(int i2) {
        this.f2983a = i2 == 0 ? k.f2968a : new int[i2];
    }

    public final void a(int i2) {
        int i3 = this.f2984b + 1;
        int[] iArr = this.f2983a;
        if (iArr.length < i3) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, Math.max(i3, (iArr.length * 3) / 2));
            i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f2983a = iArrCopyOf;
        }
        int[] iArr2 = this.f2983a;
        int i4 = this.f2984b;
        iArr2[i4] = i2;
        this.f2984b = i4 + 1;
    }

    public final int b(int i2) {
        if (i2 >= 0 && i2 < this.f2984b) {
            return this.f2983a[i2];
        }
        StringBuilder sb = new StringBuilder("Index ");
        sb.append(i2);
        sb.append(" must be in 0..");
        sb.append(this.f2984b - 1);
        throw new IndexOutOfBoundsException(sb.toString());
    }

    public final int c(int i2) {
        int i3;
        if (i2 < 0 || i2 >= (i3 = this.f2984b)) {
            StringBuilder sb = new StringBuilder("Index ");
            sb.append(i2);
            sb.append(" must be in 0..");
            sb.append(this.f2984b - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
        int[] iArr = this.f2983a;
        int i4 = iArr[i2];
        if (i2 != i3 - 1) {
            k.a0(iArr, iArr, i2, i2 + 1, i3);
        }
        this.f2984b--;
        return i4;
    }

    public final void d(int i2, int i3) {
        if (i2 >= 0 && i2 < this.f2984b) {
            int[] iArr = this.f2983a;
            int i4 = iArr[i2];
            iArr[i2] = i3;
        } else {
            StringBuilder sb = new StringBuilder("set index ");
            sb.append(i2);
            sb.append(" must be between 0 .. ");
            sb.append(this.f2984b - 1);
            throw new IndexOutOfBoundsException(sb.toString());
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof r) {
            r rVar = (r) obj;
            int i2 = rVar.f2984b;
            int i3 = this.f2984b;
            if (i2 == i3) {
                int[] iArr = this.f2983a;
                int[] iArr2 = rVar.f2983a;
                d dVarV = c.V(0, i3);
                int i4 = dVarV.f261d;
                int i5 = dVarV.f262e;
                if (i4 > i5) {
                    return true;
                }
                while (iArr[i4] == iArr2[i4]) {
                    if (i4 == i5) {
                        return true;
                    }
                    i4++;
                }
                return false;
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.f2983a;
        int i2 = this.f2984b;
        int iHashCode = 0;
        for (int i3 = 0; i3 < i2; i3++) {
            iHashCode += Integer.hashCode(iArr[i3]) * 31;
        }
        return iHashCode;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append((CharSequence) "[");
        int[] iArr = this.f2983a;
        int i2 = this.f2984b;
        for (int i3 = 0; i3 < i2; i3++) {
            int i4 = iArr[i3];
            if (i3 == -1) {
                sb.append((CharSequence) "...");
                String string = sb.toString();
                i.d(string, "StringBuilder().apply(builderAction).toString()");
                return string;
            }
            if (i3 != 0) {
                sb.append((CharSequence) ", ");
            }
            sb.append(i4);
        }
        sb.append((CharSequence) "]");
        String string2 = sb.toString();
        i.d(string2, "StringBuilder().apply(builderAction).toString()");
        return string2;
    }

    public /* synthetic */ r() {
        this(16);
    }
}
