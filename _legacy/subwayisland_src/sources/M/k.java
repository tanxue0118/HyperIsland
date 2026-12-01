package M;

import java.io.Serializable;
import java.util.Map;
import p024j0.K;

/* JADX INFO: loaded from: classes.dex */
public final class k implements p018h0.o {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public int f1402d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f1403e;
    public Object f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public Serializable f1404g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public Object f1405h;

    /* JADX WARN: Type inference failed for: r2v9, types: [int[], java.io.Serializable] */
    public int a(int i2) {
        int i3 = this.f1402d + 1;
        int[] iArr = (int[]) this.f;
        int length = iArr.length;
        if (i3 > length) {
            int i4 = length * 2;
            int[] iArr2 = new int[i4];
            ?? r2 = new int[i4];
            p028k1.k.c0(iArr, iArr2, 0, 0, 14);
            p028k1.k.c0((int[]) this.f1404g, r2, 0, 0, 14);
            this.f = iArr2;
            this.f1404g = r2;
        }
        int i5 = this.f1402d;
        this.f1402d = i5 + 1;
        int length2 = ((int[]) this.f1405h).length;
        if (this.f1403e >= length2) {
            int i6 = length2 * 2;
            int[] iArr3 = new int[i6];
            int i7 = 0;
            while (i7 < i6) {
                int i8 = i7 + 1;
                iArr3[i7] = i8;
                i7 = i8;
            }
            p028k1.k.c0((int[]) this.f1405h, iArr3, 0, 0, 14);
            this.f1405h = iArr3;
        }
        int i9 = this.f1403e;
        int[] iArr4 = (int[]) this.f1405h;
        this.f1403e = iArr4[i9];
        int[] iArr5 = (int[]) this.f;
        iArr5[i5] = i2;
        ((int[]) this.f1404g)[i5] = i9;
        iArr4[i9] = i5;
        int i10 = iArr5[i5];
        while (i5 > 0) {
            int i11 = ((i5 + 1) >> 1) - 1;
            if (iArr5[i11] <= i10) {
                break;
            }
            c(i11, i5);
            i5 = i11;
        }
        return i9;
    }

    @Override // p018h0.o
    public Map b() {
        return (Map) this.f;
    }

    public void c(int i2, int i3) {
        int[] iArr = (int[]) this.f;
        int[] iArr2 = (int[]) this.f1404g;
        int[] iArr3 = (int[]) this.f1405h;
        int i4 = iArr[i2];
        iArr[i2] = iArr[i3];
        iArr[i3] = i4;
        int i5 = iArr2[i2];
        iArr2[i2] = iArr2[i3];
        iArr2[i3] = i5;
        iArr3[iArr2[i2]] = i2;
        iArr3[iArr2[i3]] = i3;
    }

    @Override // p018h0.o
    public v1.c d() {
        return null;
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [v1.c, w1.j] */
    @Override // p018h0.o
    public void f() {
        ((w1.j) this.f1404g).j(((K) this.f1405h).f3116l);
    }

    @Override // p018h0.o
    public int h() {
        return this.f1402d;
    }

    @Override // p018h0.o
    public int k() {
        return this.f1403e;
    }
}
