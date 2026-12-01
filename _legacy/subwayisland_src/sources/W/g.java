package W;

import V.AbstractC0106m;
import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public final class g extends h {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final r f1877e;
    public final r f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f1878g;

    public g(r rVar, r rVar2, int i2) {
        float[] fArrH;
        super(rVar2, rVar, rVar2, null);
        this.f1877e = rVar;
        this.f = rVar2;
        t tVar = rVar2.f1901d;
        t tVar2 = rVar.f1901d;
        boolean zD = k.d(tVar2, tVar);
        float[] fArrH2 = rVar.f1905i;
        float[] fArrG = rVar2.f1906j;
        if (zD) {
            fArrH = k.h(fArrG, fArrH2);
        } else {
            float[] fArrA = tVar2.a();
            t tVar3 = rVar2.f1901d;
            float[] fArrA2 = tVar3.a();
            t tVar4 = k.f1885b;
            boolean zD2 = k.d(tVar2, tVar4);
            float[] fArr = k.f1888e;
            float[] fArr2 = a.f1846b.f1847a;
            if (!zD2) {
                float[] fArrCopyOf = Arrays.copyOf(fArr, 3);
                w1.i.d(fArrCopyOf, "copyOf(this, size)");
                fArrH2 = k.h(k.c(fArr2, fArrA, fArrCopyOf), fArrH2);
            }
            if (!k.d(tVar3, tVar4)) {
                float[] fArrCopyOf2 = Arrays.copyOf(fArr, 3);
                w1.i.d(fArrCopyOf2, "copyOf(this, size)");
                fArrG = k.g(k.h(k.c(fArr2, fArrA2, fArrCopyOf2), rVar2.f1905i));
            }
            fArrH = k.h(fArrG, i2 == 3 ? k.i(new float[]{fArrA[0] / fArrA2[0], fArrA[1] / fArrA2[1], fArrA[2] / fArrA2[2]}, fArrH2) : fArrH2);
        }
        this.f1878g = fArrH;
    }

    @Override // W.h
    public final long a(long j2) {
        float fH = V.q.h(j2);
        float fG = V.q.g(j2);
        float fE = V.q.e(j2);
        float fD = V.q.d(j2);
        n nVar = this.f1877e.f1912p;
        float fA = (float) nVar.a(fH);
        float fA2 = (float) nVar.a(fG);
        float fA3 = (float) nVar.a(fE);
        float[] fArr = this.f1878g;
        float f = (fArr[6] * fA3) + (fArr[3] * fA2) + (fArr[0] * fA);
        float f2 = (fArr[7] * fA3) + (fArr[4] * fA2) + (fArr[1] * fA);
        float f3 = (fArr[8] * fA3) + (fArr[5] * fA2) + (fArr[2] * fA);
        r rVar = this.f;
        float fA4 = (float) rVar.f1909m.a(f);
        n nVar2 = rVar.f1909m;
        return AbstractC0106m.a(fA4, (float) nVar2.a(f2), (float) nVar2.a(f3), fD, rVar);
    }
}
