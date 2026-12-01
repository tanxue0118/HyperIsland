package M;

import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public final class m implements Iterable, x1.a {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public static final m f1411h = new m(0, 0, 0, null);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final long f1412d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final long f1413e;
    public final int f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final int[] f1414g;

    public m(long j2, long j3, int i2, int[] iArr) {
        this.f1412d = j2;
        this.f1413e = j3;
        this.f = i2;
        this.f1414g = iArr;
    }

    public final m a(m mVar) {
        int[] iArr;
        m mVar2 = f1411h;
        if (mVar == mVar2) {
            return this;
        }
        if (this == mVar2) {
            return mVar2;
        }
        int i2 = mVar.f;
        int[] iArr2 = mVar.f1414g;
        long j2 = mVar.f1413e;
        long j3 = mVar.f1412d;
        int i3 = this.f;
        if (i2 == i3 && iArr2 == (iArr = this.f1414g)) {
            return new m(this.f1412d & (~j3), this.f1413e & (~j2), i3, iArr);
        }
        if (iArr2 != null) {
            for (int i4 : iArr2) {
                this = this.b(i4);
            }
        }
        int i5 = mVar.f;
        if (j2 != 0) {
            for (int i6 = 0; i6 < 64; i6++) {
                if (((1 << i6) & j2) != 0) {
                    this = this.b(i6 + i5);
                }
            }
        }
        if (j3 != 0) {
            for (int i7 = 0; i7 < 64; i7++) {
                if (((1 << i7) & j3) != 0) {
                    this = this.b(i7 + 64 + i5);
                }
            }
        }
        return this;
    }

    public final m b(int i2) {
        int[] iArr;
        int iB;
        int i3 = this.f;
        int i4 = i2 - i3;
        if (i4 >= 0 && i4 < 64) {
            long j2 = 1 << i4;
            long j3 = this.f1413e;
            if ((j3 & j2) != 0) {
                return new m(this.f1412d, j3 & (~j2), i3, this.f1414g);
            }
        } else if (i4 >= 64 && i4 < 128) {
            long j4 = 1 << (i4 - 64);
            long j5 = this.f1412d;
            if ((j5 & j4) != 0) {
                return new m((~j4) & j5, this.f1413e, i3, this.f1414g);
            }
        } else if (i4 < 0 && (iArr = this.f1414g) != null && (iB = u.b(iArr, i2)) >= 0) {
            int length = iArr.length;
            int i5 = length - 1;
            if (i5 == 0) {
                return new m(this.f1412d, this.f1413e, this.f, null);
            }
            int[] iArr2 = new int[i5];
            if (iB > 0) {
                p028k1.k.a0(iArr, iArr2, 0, 0, iB);
            }
            if (iB < i5) {
                p028k1.k.a0(iArr, iArr2, iB, iB + 1, length);
            }
            return new m(this.f1412d, this.f1413e, this.f, iArr2);
        }
        return this;
    }

    public final boolean c(int i2) {
        int[] iArr;
        int i3 = i2 - this.f;
        if (i3 >= 0 && i3 < 64) {
            return (this.f1413e & (1 << i3)) != 0;
        }
        if (i3 >= 64 && i3 < 128) {
            return (this.f1412d & (1 << (i3 - 64))) != 0;
        }
        if (i3 <= 0 && (iArr = this.f1414g) != null) {
            return u.b(iArr, i2) >= 0;
        }
        return false;
    }

    public final m d(m mVar) {
        int[] iArr;
        m mVarE = this;
        m mVarE2 = mVar;
        m mVar2 = f1411h;
        if (mVarE2 == mVar2) {
            return mVarE;
        }
        if (mVarE == mVar2) {
            return mVarE2;
        }
        int i2 = mVarE2.f;
        long j2 = mVarE.f1413e;
        long j3 = mVarE.f1412d;
        int[] iArr2 = mVarE2.f1414g;
        long j4 = mVarE2.f1413e;
        long j5 = mVarE2.f1412d;
        int i3 = mVarE.f;
        if (i2 == i3 && iArr2 == (iArr = mVarE.f1414g)) {
            return new m(j3 | j5, j2 | j4, i3, iArr);
        }
        int[] iArr3 = mVarE.f1414g;
        if (iArr3 == null) {
            if (iArr3 != null) {
                for (int i4 : iArr3) {
                    mVarE2 = mVarE2.e(i4);
                }
            }
            int i5 = mVarE.f;
            if (j2 != 0) {
                for (int i6 = 0; i6 < 64; i6++) {
                    if (((1 << i6) & j2) != 0) {
                        mVarE2 = mVarE2.e(i6 + i5);
                    }
                }
            }
            if (j3 != 0) {
                for (int i7 = 0; i7 < 64; i7++) {
                    if (((1 << i7) & j3) != 0) {
                        mVarE2 = mVarE2.e(i7 + 64 + i5);
                    }
                }
            }
            return mVarE2;
        }
        if (iArr2 != null) {
            for (int i8 : iArr2) {
                mVarE = mVarE.e(i8);
            }
        }
        int i9 = mVarE2.f;
        if (j4 != 0) {
            for (int i10 = 0; i10 < 64; i10++) {
                if (((1 << i10) & j4) != 0) {
                    mVarE = mVarE.e(i10 + i9);
                }
            }
        }
        if (j5 == 0) {
            return mVarE;
        }
        for (int i11 = 0; i11 < 64; i11++) {
            if (((1 << i11) & j5) != 0) {
                mVarE = mVarE.e(i11 + 64 + i9);
            }
        }
        return mVarE;
    }

    public final m e(int i2) {
        int i3;
        long j2;
        int i4 = this.f;
        int i5 = i2 - i4;
        long j3 = this.f1413e;
        if (i5 < 0 || i5 >= 64) {
            long j4 = this.f1412d;
            if (i5 < 64 || i5 >= 128) {
                int[] iArr = this.f1414g;
                int i6 = 0;
                if (i5 < 128) {
                    if (iArr == null) {
                        return new m(j4, j3, i4, new int[]{i2});
                    }
                    int iB = u.b(iArr, i2);
                    if (iB < 0) {
                        int i7 = -(iB + 1);
                        int length = iArr.length;
                        int[] iArr2 = new int[length + 1];
                        p028k1.k.a0(iArr, iArr2, 0, 0, i7);
                        p028k1.k.a0(iArr, iArr2, i7 + 1, i7, length);
                        iArr2[i7] = i2;
                        return new m(this.f1412d, this.f1413e, this.f, iArr2);
                    }
                } else if (!c(i2)) {
                    int i8 = ((i2 + 1) / 64) * 64;
                    int i9 = this.f;
                    ArrayList arrayList = null;
                    long j5 = j4;
                    while (true) {
                        if (i9 >= i8) {
                            i3 = i9;
                            j2 = j3;
                            break;
                        }
                        if (j3 != 0) {
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                if (iArr != null) {
                                    for (int i10 : iArr) {
                                        arrayList.add(Integer.valueOf(i10));
                                    }
                                }
                            }
                            for (int i11 = 0; i11 < 64; i11++) {
                                if (((1 << i11) & j3) != 0) {
                                    arrayList.add(Integer.valueOf(i11 + i9));
                                }
                            }
                        }
                        if (j5 == 0) {
                            i3 = i8;
                            j2 = 0;
                            break;
                        }
                        i9 += 64;
                        j3 = j5;
                        j5 = 0;
                    }
                    if (arrayList != null) {
                        iArr = new int[arrayList.size()];
                        Iterator it = arrayList.iterator();
                        while (it.hasNext()) {
                            iArr[i6] = ((Number) it.next()).intValue();
                            i6++;
                        }
                    }
                    return new m(j5, j2, i3, iArr).e(i2);
                }
            } else {
                long j6 = 1 << (i5 - 64);
                if ((j4 & j6) == 0) {
                    return new m(j6 | j4, j3, i4, this.f1414g);
                }
            }
        } else {
            long j7 = 1 << i5;
            if ((j3 & j7) == 0) {
                return new m(this.f1412d, j3 | j7, i4, this.f1414g);
            }
        }
        return this;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return p004b0.c.K(new l(this, null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(p028k1.n.b0(this, 10));
        Iterator it = iterator();
        while (it.hasNext()) {
            arrayList.add(String.valueOf(((Number) it.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append((CharSequence) "");
        int size = arrayList.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            Object obj = arrayList.get(i3);
            i2++;
            if (i2 > 1) {
                sb2.append((CharSequence) ", ");
            }
            if (obj != null ? obj instanceof CharSequence : true) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append((CharSequence) String.valueOf(obj));
            }
        }
        sb2.append((CharSequence) "");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
