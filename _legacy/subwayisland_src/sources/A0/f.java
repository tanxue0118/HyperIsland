package A0;

import C.C0006d;
import C.L;
import V.AbstractC0106m;
import V.C0099f;
import V.G;
import V.H;
import V.K;
import android.graphics.Paint;
import android.graphics.Shader;
import android.text.TextPaint;
import p028k1.w;

/* JADX INFO: loaded from: classes.dex */
public final class f extends TextPaint {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public C0099f f22a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public D0.h f23b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f24c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public H f25d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public AbstractC0106m f26e;
    public L f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public U.f f27g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public X.c f28h;

    public final C0099f a() {
        C0099f c0099f = this.f22a;
        if (c0099f != null) {
            return c0099f;
        }
        C0099f c0099f2 = new C0099f(this);
        this.f22a = c0099f2;
        return c0099f2;
    }

    public final void b(int i2) {
        if (AbstractC0106m.l(i2, this.f24c)) {
            return;
        }
        a().d(i2);
        this.f24c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0038  */
    /* JADX WARN: Code duplicated, block: B:19:0x0041  */
    /* JADX WARN: Code duplicated, block: B:21:0x0044  */
    public final void c(AbstractC0106m abstractC0106m, long j2, float f) {
        if (abstractC0106m == null) {
            this.f = null;
            this.f26e = null;
            this.f27g = null;
            setShader(null);
            return;
        }
        if (abstractC0106m instanceof K) {
            d(w.K(f, ((K) abstractC0106m).f1742b));
            return;
        }
        if (abstractC0106m instanceof G) {
            if (w1.i.a(this.f26e, abstractC0106m)) {
                U.f fVar = this.f27g;
                if (!(fVar == null ? false : U.f.a(fVar.f1694a, j2))) {
                    if (j2 != 9205357640488583168L) {
                        this.f26e = abstractC0106m;
                        this.f27g = new U.f(j2);
                        this.f = C0006d.y(new e(abstractC0106m, j2, 0));
                    }
                }
            } else {
                if (j2 != 9205357640488583168L) {
                    this.f26e = abstractC0106m;
                    this.f27g = new U.f(j2);
                    this.f = C0006d.y(new e(abstractC0106m, j2, 0));
                }
            }
            C0099f c0099fA = a();
            L l2 = this.f;
            c0099fA.g(l2 != null ? (Shader) l2.getValue() : null);
            l.b(this, f);
        }
    }

    public final void d(long j2) {
        if (j2 != 16) {
            setColor(AbstractC0106m.z(j2));
            this.f = null;
            this.f26e = null;
            this.f27g = null;
            setShader(null);
        }
    }

    public final void e(X.c cVar) {
        if (cVar == null || w1.i.a(this.f28h, cVar)) {
            return;
        }
        this.f28h = cVar;
        if (cVar.equals(X.f.f1934b)) {
            setStyle(Paint.Style.FILL);
            return;
        }
        if (cVar instanceof X.g) {
            a().j(1);
            X.g gVar = (X.g) cVar;
            a().f1753a.setStrokeWidth(gVar.f1935b);
            a().f1753a.setStrokeMiter(gVar.f1936c);
            a().i(gVar.f1938e);
            a().h(gVar.f1937d);
            a().f1753a.setPathEffect(null);
        }
    }

    public final void f(H h2) {
        if (h2 == null || w1.i.a(this.f25d, h2)) {
            return;
        }
        this.f25d = h2;
        if (h2.equals(H.f1721d)) {
            clearShadowLayer();
            return;
        }
        H h3 = this.f25d;
        float f = h3.f1724c;
        if (f == 0.0f) {
            f = Float.MIN_VALUE;
        }
        setShadowLayer(f, U.c.d(h3.f1723b), U.c.e(this.f25d.f1723b), AbstractC0106m.z(this.f25d.f1722a));
    }

    public final void g(D0.h hVar) {
        if (hVar == null || w1.i.a(this.f23b, hVar)) {
            return;
        }
        this.f23b = hVar;
        int i2 = hVar.f666a;
        setUnderlineText((i2 | 1) == i2);
        D0.h hVar2 = this.f23b;
        hVar2.getClass();
        int i3 = hVar2.f666a;
        setStrikeThruText((i3 | 2) == i3);
    }
}
