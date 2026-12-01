package p023j;

import java.util.Arrays;
import p026k.a;
import p028k1.k;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class I implements Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ int[] f2948d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object[] f2949e;
    public /* synthetic */ int f;

    public I() {
        int i2;
        int i3 = 4;
        while (true) {
            i2 = 40;
            if (i3 >= 32) {
                break;
            }
            int i4 = (1 << i3) - 12;
            if (40 <= i4) {
                i2 = i4;
                break;
            }
            i3++;
        }
        int i5 = i2 / 4;
        this.f2948d = new int[i5];
        this.f2949e = new Object[i5];
    }

    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public final I clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        i.c(objClone, "null cannot be cast to non-null type androidx.collection.SparseArrayCompat<E of androidx.collection.SparseArrayCompat>");
        I i2 = (I) objClone;
        i2.f2948d = (int[]) this.f2948d.clone();
        i2.f2949e = (Object[]) this.f2949e.clone();
        return i2;
    }

    public final boolean b(int i2) {
        return a.a(this.f2948d, this.f, i2) >= 0;
    }

    public final Object c(int i2) {
        Object obj;
        int iA = a.a(this.f2948d, this.f, i2);
        if (iA < 0 || (obj = this.f2949e[iA]) == p.f2977c) {
            return null;
        }
        return obj;
    }

    public final void d(int i2, Object obj) {
        int iA = a.a(this.f2948d, this.f, i2);
        if (iA >= 0) {
            this.f2949e[iA] = obj;
            return;
        }
        int i3 = ~iA;
        int i4 = this.f;
        if (i3 < i4) {
            Object[] objArr = this.f2949e;
            if (objArr[i3] == p.f2977c) {
                this.f2948d[i3] = i2;
                objArr[i3] = obj;
                return;
            }
        }
        if (i4 >= this.f2948d.length) {
            int i5 = (i4 + 1) * 4;
            for (int i6 = 4; i6 < 32; i6++) {
                int i7 = (1 << i6) - 12;
                if (i5 <= i7) {
                    i5 = i7;
                    break;
                }
            }
            int i8 = i5 / 4;
            int[] iArrCopyOf = Arrays.copyOf(this.f2948d, i8);
            i.d(iArrCopyOf, "copyOf(this, newSize)");
            this.f2948d = iArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f2949e, i8);
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f2949e = objArrCopyOf;
        }
        int i9 = this.f;
        if (i9 - i3 != 0) {
            int[] iArr = this.f2948d;
            int i10 = i3 + 1;
            k.a0(iArr, iArr, i10, i3, i9);
            Object[] objArr2 = this.f2949e;
            k.b0(objArr2, objArr2, i10, i3, this.f);
        }
        this.f2948d[i3] = i2;
        this.f2949e[i3] = obj;
        this.f++;
    }

    public final String toString() {
        int i2 = this.f;
        if (i2 <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(i2 * 28);
        sb.append('{');
        int i3 = this.f;
        for (int i4 = 0; i4 < i3; i4++) {
            if (i4 > 0) {
                sb.append(", ");
            }
            sb.append(this.f2948d[i4]);
            sb.append('=');
            Object obj = this.f2949e[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        i.d(string, "buffer.toString()");
        return string;
    }
}
