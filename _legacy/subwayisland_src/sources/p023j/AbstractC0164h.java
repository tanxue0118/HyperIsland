package p023j;

import p028k1.k;

/* JADX INFO: renamed from: j.h, reason: case insensitive filesystem */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0164h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final float[] f2965a;

    static {
        long[] jArr = F.f2944a;
        int iF = F.f(0);
        int iMax = iF > 0 ? Math.max(7, F.e(iF)) : 0;
        if (iMax != 0) {
            jArr = new long[((iMax + 15) & (-8)) >> 3];
            k.g0(jArr);
        }
        int i2 = iMax >> 3;
        long j2 = 255 << ((iMax & 7) << 3);
        jArr[i2] = (jArr[i2] & (~j2)) | j2;
        float[] fArr = new float[iMax];
        f2965a = new float[0];
    }
}
