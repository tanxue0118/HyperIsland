package V;

import F1.C0068o;
import android.graphics.Path;
import android.graphics.RectF;
import p030m.AbstractC0248g;

/* JADX INFO: loaded from: classes.dex */
public interface D {
    static void a(D d2, U.d dVar) {
        Path.Direction direction;
        C0101h c0101h = (C0101h) d2;
        float f = dVar.f1683a;
        if (!Float.isNaN(f)) {
            float f2 = dVar.f1684b;
            if (!Float.isNaN(f2)) {
                float f3 = dVar.f1685c;
                if (!Float.isNaN(f3)) {
                    float f4 = dVar.f1686d;
                    if (!Float.isNaN(f4)) {
                        if (c0101h.f1760b == null) {
                            c0101h.f1760b = new RectF();
                        }
                        RectF rectF = c0101h.f1760b;
                        w1.i.b(rectF);
                        rectF.set(f, f2, f3, f4);
                        RectF rectF2 = c0101h.f1760b;
                        w1.i.b(rectF2);
                        int iB = AbstractC0248g.b(1);
                        if (iB == 0) {
                            direction = Path.Direction.CCW;
                        } else {
                            if (iB != 1) {
                                throw new C0068o();
                            }
                            direction = Path.Direction.CW;
                        }
                        c0101h.f1759a.addRect(rectF2, direction);
                        return;
                    }
                }
            }
        }
        throw new IllegalStateException("Invalid rectangle, make sure no value is NaN");
    }

    static void b(D d2, U.e eVar) {
        Path.Direction direction;
        C0101h c0101h = (C0101h) d2;
        if (c0101h.f1760b == null) {
            c0101h.f1760b = new RectF();
        }
        RectF rectF = c0101h.f1760b;
        w1.i.b(rectF);
        float f = eVar.f1690d;
        rectF.set(eVar.f1687a, eVar.f1688b, eVar.f1689c, f);
        if (c0101h.f1761c == null) {
            c0101h.f1761c = new float[8];
        }
        float[] fArr = c0101h.f1761c;
        w1.i.b(fArr);
        long j2 = eVar.f1691e;
        fArr[0] = U.a.b(j2);
        fArr[1] = U.a.c(j2);
        long j3 = eVar.f;
        fArr[2] = U.a.b(j3);
        fArr[3] = U.a.c(j3);
        long j4 = eVar.f1692g;
        fArr[4] = U.a.b(j4);
        fArr[5] = U.a.c(j4);
        long j5 = eVar.f1693h;
        fArr[6] = U.a.b(j5);
        fArr[7] = U.a.c(j5);
        RectF rectF2 = c0101h.f1760b;
        w1.i.b(rectF2);
        float[] fArr2 = c0101h.f1761c;
        w1.i.b(fArr2);
        int iB = AbstractC0248g.b(1);
        if (iB == 0) {
            direction = Path.Direction.CCW;
        } else {
            if (iB != 1) {
                throw new C0068o();
            }
            direction = Path.Direction.CW;
        }
        c0101h.f1759a.addRoundRect(rectF2, fArr2, direction);
    }
}
