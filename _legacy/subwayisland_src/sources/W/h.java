package W;

/* JADX INFO: loaded from: classes.dex */
public class h {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final c f1879a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final c f1880b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final c f1881c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final float[] f1882d;

    public h(c cVar, c cVar2, c cVar3, float[] fArr) {
        this.f1879a = cVar;
        this.f1880b = cVar2;
        this.f1881c = cVar3;
        this.f1882d = fArr;
    }

    public long a(long j2) {
        float fH = V.q.h(j2);
        float fG = V.q.g(j2);
        float fE = V.q.e(j2);
        float fD = V.q.d(j2);
        c cVar = this.f1880b;
        long jD = cVar.d(fH, fG, fE);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (jD >> 32));
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (jD & 4294967295L));
        float fE2 = cVar.e(fH, fG, fE);
        float[] fArr = this.f1882d;
        if (fArr != null) {
            fIntBitsToFloat *= fArr[0];
            fIntBitsToFloat2 *= fArr[1];
            fE2 *= fArr[2];
        }
        float f = fIntBitsToFloat;
        float f2 = fIntBitsToFloat2;
        return this.f1881c.f(f, f2, fE2, fD, this.f1879a);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public h(c cVar, c cVar2, int i2) {
        long j2 = cVar.f1854b;
        long j3 = b.f1848a;
        c cVarA = b.a(j2, j3) ? k.a(cVar) : cVar;
        c cVarA2 = b.a(cVar2.f1854b, j3) ? k.a(cVar2) : cVar2;
        float[] fArr = null;
        if (i2 == 3) {
            boolean zA = b.a(cVar.f1854b, j3);
            boolean zA2 = b.a(cVar2.f1854b, j3);
            if ((!zA || !zA2) && (zA || zA2)) {
                cVar = zA ? cVar : cVar2;
                float[] fArrA = k.f1888e;
                t tVar = ((r) cVar).f1901d;
                float[] fArrA2 = zA ? tVar.a() : fArrA;
                fArrA = zA2 ? tVar.a() : fArrA;
                fArr = new float[]{fArrA2[0] / fArrA[0], fArrA2[1] / fArrA[1], fArrA2[2] / fArrA[2]};
            }
        }
        this(cVar2, cVarA, cVarA2, fArr);
    }
}
