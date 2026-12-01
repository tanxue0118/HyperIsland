package p012e0;

import F1.C0068o;
import p000a.a;
import p004b0.c;
import p028k1.w;
import p030m.AbstractC0248g;

/* JADX INFO: loaded from: classes.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f2512a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f2513b = 1;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f2514c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a[] f2515d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public int f2516e;
    public final float[] f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public final float[] f2517g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public final float[] f2518h;

    public b() {
        int i2;
        int iB = AbstractC0248g.b(1);
        if (iB == 0) {
            i2 = 3;
        } else {
            if (iB != 1) {
                throw new C0068o();
            }
            i2 = 2;
        }
        this.f2514c = i2;
        this.f2515d = new a[20];
        this.f = new float[20];
        this.f2517g = new float[20];
        this.f2518h = new float[3];
    }

    public final void a(float f, long j2) {
        int i2 = (this.f2516e + 1) % 20;
        this.f2516e = i2;
        a[] aVarArr = this.f2515d;
        a aVar = aVarArr[i2];
        if (aVar != null) {
            aVar.f2510a = j2;
            aVar.f2511b = f;
        } else {
            a aVar2 = new a();
            aVar2.f2510a = j2;
            aVar2.f2511b = f;
            aVarArr[i2] = aVar2;
        }
    }

    public final float b(float f) {
        int i2;
        float[] fArr;
        float[] fArr2;
        boolean z2;
        float f2;
        float fSignum;
        float f3 = 0.0f;
        if (f <= 0.0f) {
            a.T("maximumVelocity should be a positive value. You specified=" + f);
            throw null;
        }
        int i3 = this.f2516e;
        a[] aVarArr = this.f2515d;
        a aVar = aVarArr[i3];
        if (aVar == null) {
            f2 = 0.0f;
        } else {
            int i4 = 0;
            a aVar2 = aVar;
            do {
                a aVar3 = aVarArr[i3];
                boolean z3 = this.f2512a;
                i2 = this.f2513b;
                fArr = this.f;
                fArr2 = this.f2517g;
                if (aVar3 == null) {
                    z2 = z3;
                    break;
                }
                long j2 = aVar.f2510a;
                int i5 = i3;
                long j3 = aVar3.f2510a;
                float f4 = j2 - j3;
                z2 = z3;
                float fAbs = Math.abs(j3 - aVar2.f2510a);
                aVar2 = (i2 == 1 || z2) ? aVar3 : aVar;
                if (f4 > 100.0f || fAbs > 40.0f) {
                    break;
                }
                fArr[i4] = aVar3.f2511b;
                fArr2[i4] = -f4;
                i3 = (i5 == 0 ? 20 : i5) - 1;
                i4++;
            } while (i4 < 20);
            if (i4 >= this.f2514c) {
                int iB = AbstractC0248g.b(i2);
                if (iB == 0) {
                    try {
                        float[] fArr3 = this.f2518h;
                        w.L(fArr2, fArr, i4, fArr3);
                        fSignum = fArr3[1];
                    } catch (IllegalArgumentException unused) {
                        fSignum = 0.0f;
                    }
                } else {
                    if (iB != 1) {
                        throw new C0068o();
                    }
                    int i6 = i4 - 1;
                    float f5 = fArr2[i6];
                    int i7 = i6;
                    float fAbs2 = 0.0f;
                    while (i7 > 0) {
                        int i8 = i7 - 1;
                        float f6 = fArr2[i8];
                        if (f5 != f6) {
                            float f7 = (z2 ? -fArr[i8] : fArr[i7] - fArr[i8]) / (f5 - f6);
                            fAbs2 += Math.abs(f7) * (f7 - (Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2))));
                            if (i7 == i6) {
                                fAbs2 *= 0.5f;
                            }
                        }
                        i7--;
                        f5 = f6;
                    }
                    fSignum = Math.signum(fAbs2) * ((float) Math.sqrt(Math.abs(fAbs2) * 2));
                }
                f2 = fSignum * 1000;
            } else {
                f2 = 0.0f;
            }
            f3 = 0.0f;
        }
        if (f2 == f3 || Float.isNaN(f2)) {
            return f3;
        }
        if (f2 > f3) {
            return c.p(f2, f);
        }
        float f8 = -f;
        return f2 < f8 ? f8 : f2;
    }
}
