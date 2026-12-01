package V;

import android.graphics.Shader;

/* JADX INFO: loaded from: classes.dex */
public abstract class G extends AbstractC0106m {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public Shader f1719b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public long f1720c = 9205357640488583168L;

    public abstract Shader D(long j2);

    @Override // V.AbstractC0106m
    public final void i(float f, long j2, C0099f c0099f) {
        Shader shaderD = this.f1719b;
        if (shaderD == null || !U.f.a(this.f1720c, j2)) {
            if (U.f.e(j2)) {
                shaderD = null;
                this.f1719b = null;
                this.f1720c = 9205357640488583168L;
            } else {
                shaderD = D(j2);
                this.f1719b = shaderD;
                this.f1720c = j2;
            }
        }
        long jB = AbstractC0106m.b(c0099f.f1753a.getColor());
        long j3 = q.f1770b;
        if (!q.c(jB, j3)) {
            c0099f.e(j3);
        }
        if (!w1.i.a(c0099f.f1755c, shaderD)) {
            c0099f.g(shaderD);
        }
        if (c0099f.f1753a.getAlpha() / 255.0f == f) {
            return;
        }
        c0099f.c(f);
    }
}
