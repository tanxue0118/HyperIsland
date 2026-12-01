package p023j;

import java.util.Arrays;
import p026k.a;
import p028k1.k;
import w1.i;

/* JADX INFO: loaded from: classes.dex */
public final class o implements Cloneable {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public /* synthetic */ boolean f2972d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public /* synthetic */ long[] f2973e;
    public /* synthetic */ Object[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public /* synthetic */ int f2974g;

    public o(int i2) {
        if (i2 == 0) {
            this.f2973e = a.f3285b;
            this.f = a.f3286c;
            return;
        }
        int i3 = i2 * 8;
        for (int i4 = 4; i4 < 32; i4++) {
            int i5 = (1 << i4) - 12;
            if (i3 <= i5) {
                i3 = i5;
                break;
            }
        }
        int i6 = i3 / 8;
        this.f2973e = new long[i6];
        this.f = new Object[i6];
    }

    public final long a(int i2) {
        if (!(i2 >= 0 && i2 < this.f2974g)) {
            a.c("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        if (this.f2972d) {
            int i3 = this.f2974g;
            long[] jArr = this.f2973e;
            Object[] objArr = this.f;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != p.f2975a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f2972d = false;
            this.f2974g = i4;
        }
        return this.f2973e[i2];
    }

    public final void b(long j2, Object obj) {
        int iB = a.b(this.f2973e, this.f2974g, j2);
        if (iB >= 0) {
            this.f[iB] = obj;
            return;
        }
        int i2 = ~iB;
        int i3 = this.f2974g;
        Object obj2 = p.f2975a;
        if (i2 < i3) {
            Object[] objArr = this.f;
            if (objArr[i2] == obj2) {
                this.f2973e[i2] = j2;
                objArr[i2] = obj;
                return;
            }
        }
        if (this.f2972d) {
            long[] jArr = this.f2973e;
            if (i3 >= jArr.length) {
                Object[] objArr2 = this.f;
                int i4 = 0;
                for (int i5 = 0; i5 < i3; i5++) {
                    Object obj3 = objArr2[i5];
                    if (obj3 != obj2) {
                        if (i5 != i4) {
                            jArr[i4] = jArr[i5];
                            objArr2[i4] = obj3;
                            objArr2[i5] = null;
                        }
                        i4++;
                    }
                }
                this.f2972d = false;
                this.f2974g = i4;
                i2 = ~a.b(this.f2973e, i4, j2);
            }
        }
        int i6 = this.f2974g;
        if (i6 >= this.f2973e.length) {
            int i7 = (i6 + 1) * 8;
            for (int i8 = 4; i8 < 32; i8++) {
                int i9 = (1 << i8) - 12;
                if (i7 <= i9) {
                    i7 = i9;
                    break;
                }
            }
            int i10 = i7 / 8;
            long[] jArrCopyOf = Arrays.copyOf(this.f2973e, i10);
            i.d(jArrCopyOf, "copyOf(this, newSize)");
            this.f2973e = jArrCopyOf;
            Object[] objArrCopyOf = Arrays.copyOf(this.f, i10);
            i.d(objArrCopyOf, "copyOf(this, newSize)");
            this.f = objArrCopyOf;
        }
        int i11 = this.f2974g - i2;
        if (i11 != 0) {
            long[] jArr2 = this.f2973e;
            int i12 = i2 + 1;
            i.e(jArr2, "<this>");
            System.arraycopy(jArr2, i2, jArr2, i12, i11);
            Object[] objArr3 = this.f;
            k.b0(objArr3, objArr3, i12, i2, this.f2974g);
        }
        this.f2973e[i2] = j2;
        this.f[i2] = obj;
        this.f2974g++;
    }

    public final int c() {
        if (this.f2972d) {
            int i2 = this.f2974g;
            long[] jArr = this.f2973e;
            Object[] objArr = this.f;
            int i3 = 0;
            for (int i4 = 0; i4 < i2; i4++) {
                Object obj = objArr[i4];
                if (obj != p.f2975a) {
                    if (i4 != i3) {
                        jArr[i3] = jArr[i4];
                        objArr[i3] = obj;
                        objArr[i4] = null;
                    }
                    i3++;
                }
            }
            this.f2972d = false;
            this.f2974g = i3;
        }
        return this.f2974g;
    }

    public final Object clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        i.c(objClone, "null cannot be cast to non-null type androidx.collection.LongSparseArray<E of androidx.collection.LongSparseArray>");
        o oVar = (o) objClone;
        oVar.f2973e = (long[]) this.f2973e.clone();
        oVar.f = (Object[]) this.f.clone();
        return oVar;
    }

    public final Object d(int i2) {
        if (!(i2 >= 0 && i2 < this.f2974g)) {
            a.c("Expected index to be within 0..size()-1, but was " + i2);
            throw null;
        }
        if (this.f2972d) {
            int i3 = this.f2974g;
            long[] jArr = this.f2973e;
            Object[] objArr = this.f;
            int i4 = 0;
            for (int i5 = 0; i5 < i3; i5++) {
                Object obj = objArr[i5];
                if (obj != p.f2975a) {
                    if (i5 != i4) {
                        jArr[i4] = jArr[i5];
                        objArr[i4] = obj;
                        objArr[i5] = null;
                    }
                    i4++;
                }
            }
            this.f2972d = false;
            this.f2974g = i4;
        }
        return this.f[i2];
    }

    public final String toString() {
        if (c() <= 0) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder(this.f2974g * 28);
        sb.append('{');
        int i2 = this.f2974g;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            sb.append(a(i3));
            sb.append('=');
            Object objD = d(i3);
            if (objD != sb) {
                sb.append(objD);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String string = sb.toString();
        i.d(string, "StringBuilder(capacity).…builderAction).toString()");
        return string;
    }
}
