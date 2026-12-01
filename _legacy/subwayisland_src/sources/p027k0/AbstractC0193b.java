package p027k0;

import w1.i;

/* JADX INFO: renamed from: k0.b, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0193b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public String f3483a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int[] f3484b = new int[2];

    public abstract int[] a(int i2);

    public final int[] b(int i2, int i3) {
        if (i2 < 0 || i3 < 0 || i2 == i3) {
            return null;
        }
        int[] iArr = this.f3484b;
        iArr[0] = i2;
        iArr[1] = i3;
        return iArr;
    }

    public final String c() {
        String str = this.f3483a;
        if (str != null) {
            return str;
        }
        i.i("text");
        throw null;
    }

    public abstract int[] d(int i2);
}
