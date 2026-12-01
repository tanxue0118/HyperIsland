package H;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f902a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Object f903b;

    public m(n nVar, int i2) {
        this.f903b = nVar;
        this.f902a = i2;
    }

    public void a(long j2) {
        if (b(j2)) {
            return;
        }
        int i2 = this.f902a;
        long[] jArr = (long[]) this.f903b;
        if (i2 >= jArr.length) {
            long[] jArrCopyOf = Arrays.copyOf(jArr, Math.max(i2 + 1, jArr.length * 2));
            w1.i.d(jArrCopyOf, "copyOf(this, newSize)");
            this.f903b = jArrCopyOf;
        }
        ((long[]) this.f903b)[i2] = j2;
        if (i2 >= this.f902a) {
            this.f902a = i2 + 1;
        }
    }

    public boolean b(long j2) {
        int i2 = this.f902a;
        for (int i3 = 0; i3 < i2; i3++) {
            if (((long[]) this.f903b)[i3] == j2) {
                return true;
            }
        }
        return false;
    }

    public void c(int i2) {
        int i3 = this.f902a;
        if (i2 < i3) {
            int i4 = i3 - 1;
            while (i2 < i4) {
                long[] jArr = (long[]) this.f903b;
                int i5 = i2 + 1;
                jArr[i2] = jArr[i5];
                i2 = i5;
            }
            this.f902a--;
        }
    }

    public m(int i2, P0.c[] cVarArr) {
        this.f902a = i2;
        this.f903b = cVarArr;
    }
}
