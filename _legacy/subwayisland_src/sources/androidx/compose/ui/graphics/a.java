package androidx.compose.ui.graphics;

import O.o;
import V.AbstractC0106m;
import V.I;
import V.M;
import V.w;

/* JADX INFO: loaded from: classes.dex */
public abstract class a {
    public static o a(o oVar, float f, float f2, I i2, boolean z2, int i3) {
        float f3 = (i3 & 4) != 0 ? 1.0f : f;
        float f4 = (i3 & 32) != 0 ? 0.0f : f2;
        long j2 = M.f1744a;
        I i4 = (i3 & 2048) != 0 ? AbstractC0106m.f1767a : i2;
        boolean z3 = (i3 & 4096) != 0 ? false : z2;
        long j3 = w.f1782a;
        return oVar.d(new GraphicsLayerElement(1.0f, 1.0f, f3, 0.0f, 0.0f, f4, 0.0f, 0.0f, 0.0f, 8.0f, j2, i4, z3, j3, j3, 0));
    }
}
