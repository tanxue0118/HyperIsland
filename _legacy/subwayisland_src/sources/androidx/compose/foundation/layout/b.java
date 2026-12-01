package androidx.compose.foundation.layout;

import O.o;
import p042r.y;

/* JADX INFO: loaded from: classes.dex */
public abstract class b {
    public static final o a(o oVar, y yVar) {
        return oVar.d(new PaddingValuesElement(yVar));
    }

    public static final o b(float f) {
        return new PaddingElement(f, f, f, f);
    }

    public static final o c(o oVar, float f, float f2) {
        return oVar.d(new PaddingElement(f, f2, f, f2));
    }

    public static o d(o oVar, float f, float f2, int i2) {
        if ((i2 & 1) != 0) {
            f = 0;
        }
        if ((i2 & 2) != 0) {
            f2 = 0;
        }
        return c(oVar, f, f2);
    }

    public static final o e(o oVar, float f, float f2, float f3, float f4) {
        return oVar.d(new PaddingElement(f, f2, f3, f4));
    }

    public static o f(o oVar, float f, float f2, float f3, float f4, int i2) {
        if ((i2 & 1) != 0) {
            f = 0;
        }
        if ((i2 & 2) != 0) {
            f2 = 0;
        }
        if ((i2 & 4) != 0) {
            f3 = 0;
        }
        if ((i2 & 8) != 0) {
            f4 = 0;
        }
        return e(oVar, f, f2, f3, f4);
    }

    public static final o g(o oVar) {
        return oVar.d(new IntrinsicWidthElement());
    }
}
