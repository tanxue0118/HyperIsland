package X;

import A0.i;
import A0.o;
import E0.j;
import F1.C0068o;
import V.AbstractC0106m;
import V.C0099f;
import V.C0103j;
import V.D;
import V.q;
import android.graphics.Paint;

/* JADX INFO: loaded from: classes.dex */
public final class b implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final a f1930d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final o f1931e;
    public C0099f f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public C0099f f1932g;

    public b() {
        E0.c cVar = c.f1933a;
        j jVar = j.f732d;
        e eVar = new e();
        a aVar = new a();
        aVar.f1926a = cVar;
        aVar.f1927b = jVar;
        aVar.f1928c = eVar;
        aVar.f1929d = 0L;
        this.f1930d = aVar;
        o oVar = new o();
        oVar.f42c = this;
        oVar.f40a = new i(14, oVar);
        this.f1931e = oVar;
    }

    public static C0099f b(b bVar, long j2, c cVar, float f, C0103j c0103j, int i2) {
        C0099f c0099fF = bVar.f(cVar);
        if (f != 1.0f) {
            j2 = q.b(q.d(j2) * f, j2);
        }
        if (!q.c(AbstractC0106m.b(c0099fF.f1753a.getColor()), j2)) {
            c0099fF.e(j2);
        }
        if (c0099fF.f1755c != null) {
            c0099fF.g(null);
        }
        if (!w1.i.a(c0099fF.f1756d, c0103j)) {
            c0099fF.f(c0103j);
        }
        if (!AbstractC0106m.l(c0099fF.f1754b, i2)) {
            c0099fF.d(i2);
        }
        if (!c0099fF.f1753a.isFilterBitmap()) {
            c0099fF.f1753a.setFilterBitmap(true);
        }
        return c0099fF;
    }

    @Override // E0.b
    public final float C() {
        return this.f1930d.f1926a.C();
    }

    @Override // X.d
    public final void S(long j2, float f, long j3, float f2, c cVar, C0103j c0103j, int i2) {
        this.f1930d.f1928c.c(f, j3, b(this, j2, cVar, f2, c0103j, i2));
    }

    @Override // E0.b
    public final float c() {
        return this.f1930d.f1926a.c();
    }

    public final C0099f e(AbstractC0106m abstractC0106m, c cVar, float f, C0103j c0103j, int i2, int i3) {
        C0099f c0099fF = f(cVar);
        if (abstractC0106m != null) {
            abstractC0106m.i(f, a(), c0099fF);
        } else {
            if (c0099fF.f1755c != null) {
                c0099fF.g(null);
            }
            long jB = AbstractC0106m.b(c0099fF.f1753a.getColor());
            long j2 = q.f1770b;
            if (!q.c(jB, j2)) {
                c0099fF.e(j2);
            }
            if (c0099fF.f1753a.getAlpha() / 255.0f != f) {
                c0099fF.c(f);
            }
        }
        if (!w1.i.a(c0099fF.f1756d, c0103j)) {
            c0099fF.f(c0103j);
        }
        if (!AbstractC0106m.l(c0099fF.f1754b, i2)) {
            c0099fF.d(i2);
        }
        if (c0099fF.f1753a.isFilterBitmap() != i3) {
            c0099fF.f1753a.setFilterBitmap(true ^ (i3 == 0));
        }
        return c0099fF;
    }

    public final C0099f f(c cVar) {
        if (w1.i.a(cVar, f.f1934b)) {
            C0099f c0099f = this.f;
            if (c0099f != null) {
                return c0099f;
            }
            C0099f c0099fF = AbstractC0106m.f();
            c0099fF.j(0);
            this.f = c0099fF;
            return c0099fF;
        }
        if (!(cVar instanceof g)) {
            throw new C0068o();
        }
        C0099f c0099fF2 = this.f1932g;
        if (c0099fF2 == null) {
            c0099fF2 = AbstractC0106m.f();
            c0099fF2.j(1);
            this.f1932g = c0099fF2;
        }
        Paint paint = c0099fF2.f1753a;
        float strokeWidth = paint.getStrokeWidth();
        g gVar = (g) cVar;
        float f = gVar.f1935b;
        if (strokeWidth != f) {
            c0099fF2.f1753a.setStrokeWidth(f);
        }
        int iA = c0099fF2.a();
        int i2 = gVar.f1937d;
        if (!AbstractC0106m.n(iA, i2)) {
            c0099fF2.h(i2);
        }
        float strokeMiter = paint.getStrokeMiter();
        float f2 = gVar.f1936c;
        if (strokeMiter != f2) {
            c0099fF2.f1753a.setStrokeMiter(f2);
        }
        int iB = c0099fF2.b();
        int i3 = gVar.f1938e;
        if (!AbstractC0106m.o(iB, i3)) {
            c0099fF2.i(i3);
        }
        if (!w1.i.a(null, null)) {
            c0099fF2.f1753a.setPathEffect(null);
        }
        return c0099fF2;
    }

    @Override // X.d
    public final void i(D d2, AbstractC0106m abstractC0106m, float f, c cVar, C0103j c0103j, int i2) {
        this.f1930d.f1928c.l(d2, e(abstractC0106m, cVar, f, c0103j, i2, 1));
    }

    @Override // X.d
    public final void j(long j2, long j3, long j4, float f, int i2, float f2, C0103j c0103j, int i3) {
        V.o oVar = this.f1930d.f1928c;
        C0099f c0099fF = this.f1932g;
        if (c0099fF == null) {
            c0099fF = AbstractC0106m.f();
            c0099fF.j(1);
            this.f1932g = c0099fF;
        }
        C0099f c0099f = c0099fF;
        long jB = f2 == 1.0f ? j2 : q.b(q.d(j2) * f2, j2);
        if (!q.c(AbstractC0106m.b(c0099f.f1753a.getColor()), jB)) {
            c0099f.e(jB);
        }
        if (c0099f.f1755c != null) {
            c0099f.g(null);
        }
        if (!w1.i.a(c0099f.f1756d, c0103j)) {
            c0099f.f(c0103j);
        }
        if (!AbstractC0106m.l(c0099f.f1754b, i3)) {
            c0099f.d(i3);
        }
        Paint paint = c0099f.f1753a;
        if (paint.getStrokeWidth() != f) {
            c0099f.f1753a.setStrokeWidth(f);
        }
        if (paint.getStrokeMiter() != 4.0f) {
            c0099f.f1753a.setStrokeMiter(4.0f);
        }
        if (!AbstractC0106m.n(c0099f.a(), i2)) {
            c0099f.h(i2);
        }
        if (!AbstractC0106m.o(c0099f.b(), 0)) {
            c0099f.i(0);
        }
        if (!w1.i.a(null, null)) {
            c0099f.f1753a.setPathEffect(null);
        }
        if (!paint.isFilterBitmap()) {
            c0099f.f1753a.setFilterBitmap(true);
        }
        oVar.b(j3, j4, c0099f);
    }

    @Override // X.d
    public final void r(long j2, long j3, long j4, float f, c cVar, C0103j c0103j, int i2) {
        this.f1930d.f1928c.q(U.c.d(j3), U.c.e(j3), U.f.d(j4) + U.c.d(j3), U.f.b(j4) + U.c.e(j3), b(this, j2, cVar, f, c0103j, i2));
    }

    @Override // X.d
    public final o x() {
        return this.f1931e;
    }
}
